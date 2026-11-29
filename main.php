<?php
$exam_scores = [15, 90, 78, 96, 88];

$average_score = array_sum($exam_scores) / count($exam_scores);

echo "The average exam score is: " . $average_score . "\n";
