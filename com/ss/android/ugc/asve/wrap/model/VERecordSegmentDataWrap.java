package com.ss.android.ugc.asve.wrap.model;

import X.C1760260vnZ;
import X.C1760280vnb;
import X.C1760290vnc;
import X.C1760300vnd;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VERecordData;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes30.dex */
public final class VERecordSegmentDataWrap implements IRecordSegmentData {
    public static final /* synthetic */ KProperty<Object>[] LJIIJ;
    public final VERecordData.VERecordSegmentData LIZ;
    public final C1760300vnd LIZIZ;
    public final C1760290vnc LIZJ;
    public final C1760300vnd LIZLLL;
    public final C1760300vnd LJ;
    public final C1760300vnd LJFF;
    public final C1760300vnd LJI;
    public final C1760290vnc LJII;
    public final C1760300vnd LJIIIIZZ;
    public final C1760280vnb LJIIIZ;

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final String getAudioPath() {
        return (String) this.LIZJ.getValue(this, LJIIJ[1]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final ROTATE_DEGREE getRotate() {
        return (ROTATE_DEGREE) this.LJII.getValue(this, LJIIJ[6]);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VERecordSegmentDataWrap:%s", this.LIZ);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getAudioLength() {
        return ((Number) this.LJ.getValue(this, LJIIJ[3])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final float getAudioSpeed() {
        return ((Number) this.LJFF.getValue(this, LJIIJ[4])).floatValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getTrimIn() {
        return ((Number) this.LJIIIIZZ.getValue(this, LJIIJ[7])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getTrimOut() {
        return ((Number) this.LJIIIZ.getValue(this, LJIIJ[8])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final long getVideoLength() {
        return ((Number) this.LIZLLL.getValue(this, LJIIJ[2])).longValue();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final String getVideoPath() {
        Object value = this.LIZIZ.getValue(this, LJIIJ[0]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final float getVideoSpeed() {
        return ((Number) this.LJI.getValue(this, LJIIJ[5])).floatValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "videoPath", "getVideoPath()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "audioPath", "getAudioPath()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "videoLength", "getVideoLength()J", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "audioLength", "getAudioLength()J", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "audioSpeed", "getAudioSpeed()F", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "videoSpeed", "getVideoSpeed()F", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "rotate", "getRotate()Lcom/ss/android/vesdk/ROTATE_DEGREE;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "trimIn", "getTrimIn()J", 0);
        Reflection.property1(propertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(VERecordSegmentDataWrap.class, "trimOut", "getTrimOut()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "cutTrimIn", "getCutTrimIn()J", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(VERecordSegmentDataWrap.class, "cutTrimOut", "getCutTrimOut()J", 0);
        Reflection.property1(propertyReference1Impl10);
        LJIIJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, mutablePropertyReference1Impl, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordSegmentData
    public final void setTrimOut(long j) {
        this.LJIIIZ.setValue(this, LJIIJ[8], Long.valueOf(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VERecordSegmentDataWrap)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((VERecordSegmentDataWrap) obj).LIZ}, new Object[]{this.LIZ});
    }

    public VERecordSegmentDataWrap(VERecordData.VERecordSegmentData veRecordSegmentData) {
        Intrinsics.checkNotNullParameter(veRecordSegmentData, "veRecordSegmentData");
        this.LIZ = veRecordSegmentData;
        this.LIZIZ = C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 246));
        this.LIZJ = new C1760290vnc("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 238));
        this.LIZLLL = C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 245));
        this.LJ = C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 237));
        this.LJFF = C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 239));
        this.LJI = C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 247));
        this.LJII = new C1760290vnc("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 242));
        this.LJIIIIZZ = C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 243));
        this.LJIIIZ = new C1760280vnb(new ALambdaS919S0100000_35(this, 126), "RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 244));
        C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, ReportExperiment.MASK_REPORT));
        C1760260vnZ.LIZIZ("RecordDraftOpti#close record draft opti#", new ALambdaS866S0100000_35(this, 241));
    }
}
