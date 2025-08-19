package com.lynx.tasm.behavior.ui.shapes;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.lynx.tasm.utils.LRUHashMap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class LynxOffsetCalculator {
    public static final LRUHashMap<Path, PathLengthCache> lruPathCache = new LRUHashMap<>(10);

    public static class PathLengthCache {
        public List<Float> segmentLengths = new ArrayList();
        public float totalLength;
    }

    public static float[] pointAtProgress(Path path, float f) {
        if (path == null) {
            return new float[]{0.0f, 0.0f, 0.0f};
        }
        float f2 = 0.0f;
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        PathLengthCache pathLengthCache = lruPathCache.get(path);
        if (pathLengthCache == null) {
            pathLengthCache = new PathLengthCache();
            PathMeasure pathMeasure = new PathMeasure(path, false);
            do {
                float length = pathMeasure.getLength();
                pathLengthCache.segmentLengths.add(Float.valueOf(length));
                pathLengthCache.totalLength += length;
            } while (pathMeasure.nextContour());
            lruPathCache.put(path, pathLengthCache);
        }
        float f3 = pathLengthCache.totalLength * fMax;
        int i = 0;
        while (true) {
            if (i < pathLengthCache.segmentLengths.size()) {
                float fFloatValue = pathLengthCache.segmentLengths.get(i).floatValue() + f2;
                if (f3 <= fFloatValue) {
                    break;
                }
                i++;
                f2 = fFloatValue;
            } else {
                i = 0;
                break;
            }
        }
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        for (int i2 = 0; i2 < i; i2++) {
            pathMeasure2.nextContour();
        }
        float f4 = f3 - f2;
        float[] fArr = new float[2];
        pathMeasure2.getPosTan(f4, fArr, new float[2]);
        return new float[]{fArr[0], fArr[1], (float) ((Math.toDegrees(Math.atan2(r1[0], r1[1])) + 360.0d) % 180.0d)};
    }
}
