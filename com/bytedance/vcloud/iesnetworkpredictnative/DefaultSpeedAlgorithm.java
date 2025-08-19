package com.bytedance.vcloud.iesnetworkpredictnative;

import com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager;
import java.util.Arrays;
import java.util.Queue;

/* loaded from: classes36.dex */
public class DefaultSpeedAlgorithm implements NetworkSpeedManager.SpeedAlgorithm {
    public double speed = -1.0d;

    @Override // com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager.SpeedAlgorithm
    public double getSpeed(Queue<SpeedRecord> queue, SpeedRecord[] speedRecordArr) {
        return calculate(queue, speedRecordArr);
    }

    @Override // com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager.SpeedAlgorithm
    public double calculate(Queue<SpeedRecord> queue, SpeedRecord[] speedRecordArr) {
        if (queue.size() < 1) {
            return -1.0d;
        }
        queue.toArray(speedRecordArr);
        int i = 0;
        Arrays.sort(speedRecordArr, 0, queue.size());
        int size = queue.size();
        double weight = 0.0d;
        for (int i2 = 0; i2 < size; i2++) {
            weight += speedRecordArr[i2].getWeight();
        }
        double weight2 = weight / 2.0d;
        while (true) {
            if (i >= size) {
                break;
            }
            weight2 -= speedRecordArr[i].getWeight();
            if (weight2 <= 0.0d) {
                double speed = speedRecordArr[i].getSpeed();
                if (speed >= 0.0d) {
                    this.speed = speed;
                    return speed;
                }
            } else {
                i++;
            }
        }
        throw new IllegalArgumentException();
    }
}
