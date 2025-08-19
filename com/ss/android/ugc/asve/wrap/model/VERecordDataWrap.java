package com.ss.android.ugc.asve.wrap.model;

import X.C02S5;
import X.C1760260vnZ;
import X.C1760270vna;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VERecordData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes30.dex */
public final class VERecordDataWrap implements IRecordData {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public final VERecordData LIZ;
    public final C1760270vna LIZIZ;
    public final C1760270vna LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VERecordDataWrap) && Intrinsics.areEqual(this.LIZ, ((VERecordDataWrap) obj).LIZ);
    }

    public final int hashCode() {
        VERecordData vERecordData = this.LIZ;
        if (vERecordData == null) {
            return 0;
        }
        return vERecordData.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordDataWrap(veRecordData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VERecordData getVeRecordData() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final boolean checkValidator() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final String getConcatAudio() {
        return (String) this.LIZJ.getValue(this, LIZLLL[1]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final String getConcatVideo() {
        return (String) this.LIZIZ.getValue(this, LIZLLL[0]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final Boolean getUseMusic() {
        VERecordData vERecordData = this.LIZ;
        if (vERecordData != null) {
            return Boolean.valueOf(vERecordData.isUseMusic());
        }
        return null;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(VERecordDataWrap.class, "concatVideo", "getConcatVideo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(VERecordDataWrap.class, "concatAudio", "getConcatAudio()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZLLL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.asve.wrap.model.IRecordSegmentData> getSegmentList() {
        /*
            r4 = this;
            com.ss.android.vesdk.VERecordData r0 = r4.LIZ
            if (r0 == 0) goto L37
            java.util.List r1 = r0.getSegmentData()
            if (r1 == 0) goto L37
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L19:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r1 = r2.next()
            com.ss.android.vesdk.VERecordData$VERecordSegmentData r1 = (com.ss.android.vesdk.VERecordData.VERecordSegmentData) r1
            com.ss.android.ugc.asve.wrap.model.VERecordSegmentDataWrap r0 = new com.ss.android.ugc.asve.wrap.model.VERecordSegmentDataWrap
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0.<init>(r1)
            r3.add(r0)
            goto L19
        L31:
            java.util.List r3 = kotlin.collections.CollectionsKt.toList(r3)
            if (r3 != 0) goto L3b
        L37:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L3b:
            X.0RQu r2 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "RecordDraftOpti#close record draft opti# : getSegmentList, size="
            r1.append(r0)
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.wrap.model.VERecordDataWrap.getSegmentList():java.util.List");
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final void setConcatAudio(String str) {
        this.LIZJ.setValue(this, LIZLLL[1], str);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final void setConcatVideo(String str) {
        this.LIZIZ.setValue(this, LIZLLL[0], str);
    }

    public VERecordDataWrap(VERecordData vERecordData) {
        String str;
        this.LIZ = vERecordData;
        if (vERecordData != null) {
            str = vERecordData.concatVideo;
        } else {
            str = null;
        }
        this.LIZIZ = C1760260vnZ.LIZ(new C02S5(str), "RecordDraftOpti#close record draft opti#");
        this.LIZJ = C1760260vnZ.LIZ(new C02S5(vERecordData != null ? vERecordData.concatAudio : null), "RecordDraftOpti#close record draft opti#");
    }
}
