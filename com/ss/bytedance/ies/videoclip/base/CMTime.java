package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class CMTime implements Cloneable {
    public final float time;
    public final int timeScale;
    public final long timeUs;
    public final long value;
    public static final CMTime CMTimeZero = new CMTime(0, 600);
    public static final CMTime CMTimeOne = new CMTime(600, 600);
    public static final CMTime CMTimeInvalid = new CMTime(Long.MIN_VALUE, 600, -1.0f, -1);

    public int getTimeScale() {
        return this.timeScale;
    }

    public float getTimeSeconds() {
        return this.time;
    }

    public long getTimeUs() {
        return this.timeUs;
    }

    public long getValue() {
        return this.value;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CMTime m1014clone() {
        return new CMTime(this.value, this.timeScale, this.time, this.timeUs);
    }

    public CMTime() {
        this(0L, 600);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[value = ");
        sb.append(this.value);
        sb.append(" timeScale = ");
        sb.append(this.timeScale);
        sb.append(" timeUs = ");
        sb.append(this.timeUs);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public CMTime(long j) {
        this(j, 600);
    }

    public static CMTime fromSeconds(float f) {
        return new CMTime(f);
    }

    public CMTime limitMax(CMTime cMTime) {
        if (bigThan(cMTime)) {
            return cMTime;
        }
        return this;
    }

    public CMTime limitMin(CMTime cMTime) {
        if (smallThan(cMTime)) {
            return cMTime;
        }
        return this;
    }

    public CMTime(float f) {
        this((long) (f * 600.0f), 600);
    }

    public static CMTime fromMs(long j) {
        return new CMTime((j * 1.0f) / 1000.0f);
    }

    public static CMTime fromUs(long j) {
        return new CMTime((j * 1.0f) / 1000000.0f);
    }

    public boolean bigThan(CMTime cMTime) {
        if (getTimeUs() > cMTime.getTimeUs()) {
            return true;
        }
        return false;
    }

    public boolean equalsTo(CMTime cMTime) {
        if (getTimeUs() == cMTime.getTimeUs()) {
            return true;
        }
        return false;
    }

    public boolean smallThan(CMTime cMTime) {
        if (getTimeUs() < cMTime.getTimeUs()) {
            return true;
        }
        return false;
    }

    public int compare(CMTime cMTime) {
        long timeUs = getTimeUs() - cMTime.getTimeUs();
        if (timeUs > 0) {
            return 1;
        }
        if (timeUs == 0) {
            return 0;
        }
        return -1;
    }

    public CMTime divide(float f) {
        CMTime cMTime = CMTimeInvalid;
        if (this == cMTime) {
            return cMTime;
        }
        return new CMTime((long) (getValue() / f), this.timeScale);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CMTime)) {
            return false;
        }
        CMTime cMTime = (CMTime) obj;
        if (this.value != cMTime.value || this.timeScale != cMTime.timeScale) {
            return false;
        }
        return true;
    }

    public CMTime multi(float f) {
        CMTime cMTime = CMTimeInvalid;
        if (this == cMTime) {
            return cMTime;
        }
        return new CMTime((long) (getValue() * f), this.timeScale);
    }

    public CMTime divide(CMTime cMTime) {
        CMTime cMTimeConvertTimeScale;
        int i = this.timeScale;
        int i2 = cMTime.timeScale;
        if (i < i2) {
            cMTimeConvertTimeScale = convertTimeScale(this, i2);
        } else {
            if (i > i2) {
                cMTime = convertTimeScale(cMTime, i);
            }
            i2 = i;
            cMTimeConvertTimeScale = this;
        }
        return new CMTime(cMTimeConvertTimeScale.getValue() / cMTime.getValue(), i2);
    }

    public CMTime multi(CMTime cMTime) {
        CMTime cMTimeConvertTimeScale;
        int i = this.timeScale;
        int i2 = cMTime.timeScale;
        if (i < i2) {
            cMTimeConvertTimeScale = convertTimeScale(this, i2);
        } else {
            if (i > i2) {
                cMTime = convertTimeScale(cMTime, i);
            }
            i2 = i;
            cMTimeConvertTimeScale = this;
        }
        return new CMTime(cMTimeConvertTimeScale.value * cMTime.value, i2);
    }

    public CMTime add(long j) {
        if (this == CMTimeInvalid) {
            return m1014clone();
        }
        return new CMTime(getValue() + ((j * this.timeScale) / TimeUnit.SECONDS.toMicros(1L)), this.timeScale);
    }

    public CMTime sub(CMTime cMTime) {
        CMTime cMTimeConvertTimeScale;
        CMTime cMTime2 = CMTimeInvalid;
        if (this == cMTime2) {
            return new CMTime(-cMTime.getValue());
        }
        if (cMTime == cMTime2) {
            return m1014clone();
        }
        int i = this.timeScale;
        int i2 = cMTime.timeScale;
        if (i < i2) {
            cMTimeConvertTimeScale = convertTimeScale(this, i2);
        } else {
            if (i > i2) {
                cMTime = convertTimeScale(cMTime, i);
            }
            i2 = i;
            cMTimeConvertTimeScale = this;
        }
        return new CMTime(cMTimeConvertTimeScale.getValue() - cMTime.getValue(), i2);
    }

    public CMTime add(CMTime cMTime) {
        CMTime cMTimeConvertTimeScale;
        CMTime cMTime2 = CMTimeInvalid;
        if (this == cMTime2) {
            return cMTime.m1014clone();
        }
        if (cMTime == cMTime2) {
            return m1014clone();
        }
        int i = this.timeScale;
        int i2 = cMTime.timeScale;
        if (i < i2) {
            cMTimeConvertTimeScale = convertTimeScale(this, i2);
        } else {
            if (i > i2) {
                cMTime = convertTimeScale(cMTime, i);
            }
            i2 = i;
            cMTimeConvertTimeScale = this;
        }
        return new CMTime(cMTimeConvertTimeScale.getValue() + cMTime.getValue(), i2);
    }

    public static CMTime max(CMTime cMTime, CMTime cMTime2) {
        if (cMTime.bigThan(cMTime2)) {
            return cMTime;
        }
        return cMTime2;
    }

    public static CMTime min(CMTime cMTime, CMTime cMTime2) {
        if (cMTime.smallThan(cMTime2)) {
            return cMTime;
        }
        return cMTime2;
    }

    public CMTime(long j, int i) {
        this.value = j;
        this.timeScale = i;
        this.time = (j * 1.0f) / i;
        this.timeUs = (j * 1000000) / i;
    }

    public static CMTime add(CMTime cMTime, CMTime cMTime2) {
        CMTime cMTime3 = CMTimeInvalid;
        if (cMTime == cMTime3) {
            return cMTime2.m1014clone();
        }
        if (cMTime2 == cMTime3) {
            return cMTime.m1014clone();
        }
        return new CMTime(cMTime.getValue() + convertTimeScale(cMTime2, cMTime.timeScale).getValue(), cMTime.timeScale);
    }

    public static CMTime convertTimeScale(CMTime cMTime, int i) {
        CMTime cMTime2 = CMTimeInvalid;
        if (cMTime == cMTime2) {
            return cMTime2;
        }
        if (cMTime == CMTimeZero) {
            return new CMTime(0L, i);
        }
        return new CMTime((cMTime.getValue() * i) / cMTime.getTimeScale(), i);
    }

    public static CMTime sub(CMTime cMTime, CMTime cMTime2) {
        CMTime cMTime3 = CMTimeInvalid;
        if (cMTime == cMTime3) {
            return new CMTime(-cMTime2.getValue());
        }
        if (cMTime2 == cMTime3) {
            return cMTime.m1014clone();
        }
        return new CMTime(cMTime.getValue() - convertTimeScale(cMTime2, cMTime.timeScale).getValue(), cMTime.timeScale);
    }

    public CMTime(long j, int i, float f, long j2) {
        this.value = j;
        this.timeUs = j2;
        this.time = f;
        this.timeScale = i;
    }
}
