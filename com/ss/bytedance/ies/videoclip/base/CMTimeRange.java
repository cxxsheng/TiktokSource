package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class CMTimeRange implements Cloneable {
    public static CMTimeRange CMTimeRangeInvalid;
    public CMTime duration;
    public CMTime end;
    public CMTime start;

    public CMTime getDuration() {
        return this.duration;
    }

    public CMTime getEnd() {
        return this.end;
    }

    public CMTime getStart() {
        return this.start;
    }

    public long getDurationUs() {
        return this.duration.getTimeUs();
    }

    public long getStartUs() {
        return this.start.getTimeUs();
    }

    static {
        CMTime cMTime = CMTime.CMTimeZero;
        CMTimeRangeInvalid = new CMTimeRange(cMTime, cMTime);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CMTimeRange m1015clone() {
        return new CMTimeRange(this.start, this.duration);
    }

    public long getEndUs() {
        return getStartUs() + getDurationUs();
    }

    public boolean isLegal() {
        if (getStartUs() >= 0 && getDurationUs() > 0) {
            return true;
        }
        return false;
    }

    public String toSimpleString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CMTimeRange{startUs=");
        sb.append(this.start.getTimeUs());
        sb.append(", durationUs=");
        sb.append(this.duration.getTimeUs());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CMTimeRange{start=");
        sb.append(this.start);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", end=");
        sb.append(this.end);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDuration(CMTime cMTime) {
        this.duration = cMTime;
        this.end = this.start.add(cMTime);
    }

    public void setStart(CMTime cMTime) {
        this.start = cMTime;
        this.end = cMTime.add(this.duration);
    }

    public boolean containsTime(CMTime cMTime) {
        if (getStartUs() <= cMTime.getTimeUs() && getEndUs() > cMTime.getTimeUs()) {
            return true;
        }
        return false;
    }

    public boolean containsTimeRange(CMTimeRange cMTimeRange) {
        if (getStartUs() <= cMTimeRange.getStartUs() && getEndUs() >= cMTimeRange.getEndUs()) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CMTimeRange)) {
            return false;
        }
        CMTimeRange cMTimeRange = (CMTimeRange) obj;
        if (!this.start.equals(cMTimeRange.start) || !this.duration.equals(cMTimeRange.duration)) {
            return false;
        }
        return true;
    }

    public CMTimeRange[] split(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            CMTimeRange cMTimeRange = new CMTimeRange(this.start, getDuration().multi(f));
            return new CMTimeRange[]{cMTimeRange, new CMTimeRange(cMTimeRange.getEnd(), getDuration().multi(1.0f - f))};
        }
        return null;
    }

    public CMTimeRange(CMTime cMTime, CMTime cMTime2) {
        this.start = cMTime;
        this.duration = cMTime2;
        this.end = cMTime.add(cMTime2);
    }

    public static CMTimeRange fromMs(long j, long j2) {
        return new CMTimeRange(CMTime.fromMs(j), CMTime.fromMs(j2));
    }

    public static CMTimeRange fromSeconds(float f, float f2) {
        return new CMTimeRange(CMTime.fromSeconds(f), CMTime.fromSeconds(f2));
    }

    public static CMTimeRange fromUs(long j, long j2) {
        return new CMTimeRange(CMTime.fromUs(j), CMTime.fromUs(j2));
    }

    public static CMTimeRange getIntersection(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        if (cMTimeRange != null && cMTimeRange2 != null) {
            CMTimeRange cMTimeRangeM1015clone = cMTimeRange.m1015clone();
            CMTimeRange cMTimeRangeM1015clone2 = cMTimeRange2.m1015clone();
            if (cMTimeRangeM1015clone.getStartUs() > cMTimeRangeM1015clone2.getStartUs()) {
                cMTimeRangeM1015clone2 = cMTimeRangeM1015clone;
                cMTimeRangeM1015clone = cMTimeRangeM1015clone2;
            }
            if (cMTimeRangeM1015clone.getEndUs() > cMTimeRangeM1015clone2.getStartUs() && cMTimeRangeM1015clone.getEndUs() < cMTimeRangeM1015clone2.getEndUs()) {
                return new CMTimeRange(cMTimeRangeM1015clone2.getStart(), cMTimeRangeM1015clone.getEnd().sub(cMTimeRangeM1015clone2.getStart()));
            }
            if (cMTimeRangeM1015clone.getEndUs() >= cMTimeRangeM1015clone2.getEndUs()) {
                return cMTimeRangeM1015clone2;
            }
            if (cMTimeRangeM1015clone.getEndUs() < cMTimeRangeM1015clone2.getStartUs()) {
                return CMTimeRangeInvalid;
            }
            return CMTimeRangeInvalid;
        }
        return CMTimeRangeInvalid;
    }

    public static CMTimeRange[] getUnions(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        CMTimeRange[] cMTimeRangeArr = new CMTimeRange[2];
        if (cMTimeRange == null) {
            cMTimeRangeArr[0] = cMTimeRange2;
        } else {
            if (cMTimeRange2 == null) {
                cMTimeRangeArr[0] = cMTimeRange;
                return cMTimeRangeArr;
            }
            CMTimeRange cMTimeRangeM1015clone = cMTimeRange.m1015clone();
            CMTimeRange cMTimeRangeM1015clone2 = cMTimeRange2.m1015clone();
            if (cMTimeRangeM1015clone.getStartUs() > cMTimeRangeM1015clone2.getStartUs()) {
                cMTimeRangeM1015clone2 = cMTimeRangeM1015clone;
                cMTimeRangeM1015clone = cMTimeRangeM1015clone2;
            }
            cMTimeRangeArr[0] = cMTimeRangeM1015clone;
            if (cMTimeRangeM1015clone.getEndUs() >= cMTimeRangeM1015clone2.getStartUs() && cMTimeRangeM1015clone.getEndUs() < cMTimeRangeM1015clone2.getEndUs()) {
                cMTimeRangeArr[1] = new CMTimeRange(cMTimeRangeM1015clone.getEnd(), cMTimeRangeM1015clone2.getEnd().sub(cMTimeRangeM1015clone.getEnd()));
                return cMTimeRangeArr;
            }
            if (cMTimeRangeM1015clone.getEndUs() >= cMTimeRangeM1015clone2.getEndUs()) {
                cMTimeRangeArr[1] = null;
                return cMTimeRangeArr;
            }
            if (cMTimeRangeM1015clone.getEndUs() < cMTimeRangeM1015clone2.getStartUs()) {
                cMTimeRangeArr[1] = cMTimeRangeM1015clone2;
                return cMTimeRangeArr;
            }
        }
        return cMTimeRangeArr;
    }
}
