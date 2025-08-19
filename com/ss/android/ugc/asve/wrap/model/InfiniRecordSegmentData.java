package com.ss.android.ugc.asve.wrap.model;

import X.C1760260vnZ;
import X.C1760280vnb;
import X.C1760290vnc;
import X.C1760300vnd;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.ROTATE_DEGREE;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes30.dex */
public final class InfiniRecordSegmentData implements IRecordSegmentData {
    public static final /* synthetic */ KProperty<Object>[] LJIIJJI;
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public final C1760300vnd LIZLLL;
    public final C1760290vnc LJ;
    public final C1760300vnd LJFF;
    public final C1760300vnd LJI;
    public final C1760300vnd LJII;
    public final C1760300vnd LJIIIIZZ;
    public final C1760300vnd LJIIIZ;
    public final C1760280vnb LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniRecordSegmentData)) {
            return false;
        }
        InfiniRecordSegmentData infiniRecordSegmentData = (InfiniRecordSegmentData) obj;
        return Intrinsics.areEqual(this.LIZ, infiniRecordSegmentData.LIZ) && Intrinsics.areEqual(this.LIZIZ, infiniRecordSegmentData.LIZIZ) && this.LIZJ == infiniRecordSegmentData.LIZJ;
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final ROTATE_DEGREE getRotate() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniRecordSegmentData(infiniVideoPath=");
        sb.append(this.LIZ);
        sb.append(", infiniAudioPath=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDuration() {
        return this.LIZJ;
    }

    public final String getInfiniAudioPath() {
        return this.LIZIZ;
    }

    public final String getInfiniVideoPath() {
        return this.LIZ;
    }

    public InfiniRecordSegmentData() {
        this("", "", 0L);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final String getAudioPath() {
        return (String) this.LJ.getValue(this, LJIIJJI[1]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public String getVideoPath() {
        return (String) this.LIZLLL.getValue(this, LJIIJJI[0]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getAudioLength() {
        return ((Number) this.LJI.getValue(this, LJIIJJI[3])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final float getAudioSpeed() {
        return ((Number) this.LJII.getValue(this, LJIIJJI[4])).floatValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getTrimIn() {
        return ((Number) this.LJIIIZ.getValue(this, LJIIJJI[6])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getTrimOut() {
        return ((Number) this.LJIIJ.getValue(this, LJIIJJI[7])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getVideoLength() {
        return ((Number) this.LJFF.getValue(this, LJIIJJI[2])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final float getVideoSpeed() {
        return ((Number) this.LJIIIIZZ.getValue(this, LJIIJJI[5])).floatValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniRecordSegmentData.class, "videoPath", "getVideoPath()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "audioPath", "getAudioPath()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "videoLength", "getVideoLength()J", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "audioLength", "getAudioLength()J", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "audioSpeed", "getAudioSpeed()F", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "videoSpeed", "getVideoSpeed()F", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "trimIn", "getTrimIn()J", 0);
        Reflection.property1(propertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(InfiniRecordSegmentData.class, "trimOut", "getTrimOut()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "cutTrimIn", "getCutTrimIn()J", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniRecordSegmentData.class, "cutTrimOut", "getCutTrimOut()J", 0);
        Reflection.property1(propertyReference1Impl9);
        LJIIJJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, mutablePropertyReference1Impl, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final void setTrimOut(long j) {
        this.LJIIJ.setValue(this, LJIIJJI[7], Long.valueOf(j));
    }

    public InfiniRecordSegmentData(String infiniVideoPath, String str, long j) {
        Intrinsics.checkNotNullParameter(infiniVideoPath, "infiniVideoPath");
        this.LIZ = infiniVideoPath;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", new ALambdaS866S0100000_35(this, 236));
        this.LJ = new C1760290vnc("RecordDraftOpti#open record draft opti#", new ALambdaS866S0100000_35(this, 232));
        this.LJFF = C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", new ALambdaS866S0100000_35(this, 235));
        this.LJI = C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", new ALambdaS866S0100000_35(this, 231));
        this.LJII = C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", AFLambdaS317S0000000_19.get$arr$(158));
        this.LJIIIIZZ = C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", AFLambdaS317S0000000_19.get$arr$(159));
        this.LJIIIZ = C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", AFLambdaS333S0000000_35.get$arr$(85));
        this.LJIIJ = new C1760280vnb(new ALambdaS919S0100000_35(this, 125), "RecordDraftOpti#open record draft opti#", new ALambdaS866S0100000_35(this, 234));
        C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", AFLambdaS333S0000000_35.get$arr$(84));
        C1760260vnZ.LIZIZ("RecordDraftOpti#open record draft opti#", new ALambdaS866S0100000_35(this, 233));
    }
}
