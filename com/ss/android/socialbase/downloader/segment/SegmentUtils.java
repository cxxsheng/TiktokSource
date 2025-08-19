package com.ss.android.socialbase.downloader.segment;

import java.util.List;

/* loaded from: classes35.dex */
public class SegmentUtils {
    public static long getFirstOffset(List<Segment> list) {
        int size = list.size();
        long currentOffsetRead = 0;
        for (int i = 0; i < size; i++) {
            Segment segment = list.get(i);
            if (segment.getStartOffset() > currentOffsetRead) {
                break;
            }
            if (segment.getCurrentOffsetRead() > currentOffsetRead) {
                currentOffsetRead = segment.getCurrentOffsetRead();
            }
        }
        return currentOffsetRead;
    }

    public static long getDownloadedBytes(List<Segment> list) {
        long startOffset;
        long currentOffset;
        long j = 0;
        loop0: while (true) {
            startOffset = -1;
            currentOffset = -1;
            for (Segment segment : list) {
                if (startOffset == -1) {
                    if (segment.getDownloadBytes() > 0) {
                        startOffset = segment.getStartOffset();
                        currentOffset = segment.getCurrentOffset();
                    }
                } else if (segment.getStartOffset() <= currentOffset) {
                    if (segment.getCurrentOffset() > currentOffset) {
                        currentOffset = segment.getCurrentOffset();
                    }
                } else {
                    j += currentOffset - startOffset;
                    if (segment.getDownloadBytes() > 0) {
                        startOffset = segment.getStartOffset();
                        currentOffset = segment.getCurrentOffset();
                    }
                }
            }
        }
        if (startOffset >= 0 && currentOffset > startOffset) {
            return j + (currentOffset - startOffset);
        }
        return j;
    }
}
