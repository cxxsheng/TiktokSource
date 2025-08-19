package com.ss.android.ugc.asve.wrap.model;

import X.C0R95;
import X.C1760270vna;
import X.InterfaceC699930RQu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes30.dex */
public final class InfiniRecordData implements IRecordData {
    public static final Companion LJII;
    public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
    public final C0R95 LIZ;
    public final List<InfiniRecordSegmentData> LIZIZ;
    public final boolean LIZJ;
    public final List<InfiniRecordSegmentData> LIZLLL;
    public final C1760270vna LJ;
    public final C1760270vna LJFF;
    public final C1760270vna LJI;

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final boolean checkValidator() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniRecordData)) {
            return false;
        }
        InfiniRecordData infiniRecordData = (InfiniRecordData) obj;
        return Intrinsics.areEqual(this.LIZ, infiniRecordData.LIZ) && Intrinsics.areEqual(this.LIZIZ, infiniRecordData.LIZIZ) && this.LIZJ == infiniRecordData.LIZJ;
    }

    public final int hashCode() {
        C0R95 c0r95 = this.LIZ;
        int iHashCode = (c0r95 == null ? 0 : c0r95.hashCode()) * 31;
        List<InfiniRecordSegmentData> list = this.LIZIZ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniRecordData(recordDraft=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(", isMuted=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final String getConcatAudio() {
        return (String) this.LJI.getValue(this, LJIIIIZZ[2]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final String getConcatVideo() {
        return (String) this.LJFF.getValue(this, LJIIIIZZ[1]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final Boolean getUseMusic() {
        return (Boolean) this.LJ.getValue(this, LJIIIIZZ[0]);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final List<IRecordSegmentData> getSegmentList() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordDraftOpti#open record draft opti# :open record draft opti: getSegmentList, size=");
        sb.append(((ArrayList) this.LIZLLL).size());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return this.LIZLLL;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(InfiniRecordData.class, "useMusic", "getUseMusic()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(InfiniRecordData.class, "concatVideo", "getConcatVideo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(InfiniRecordData.class, "concatAudio", "getConcatAudio()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LJIIIIZZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LJII = new Companion();
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final void setConcatAudio(String str) {
        this.LJI.setValue(this, LJIIIIZZ[2], str);
    }

    @Override // com.ss.android.ugc.asve.wrap.model.IRecordData
    public final void setConcatVideo(String str) {
        this.LJFF.setValue(this, LJIIIIZZ[1], str);
    }

    /* loaded from: classes9.dex */
    public static final class Companion {
        public final C0R95 convertVERecordDraft(List<InfiniRecordSegmentData> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            C0R95 c0r95 = new C0R95();
            c0r95.LIZ = new ArrayList();
            c0r95.LIZIZ = new ArrayList();
            c0r95.LIZJ = new ArrayList();
            for (InfiniRecordSegmentData infiniRecordSegmentData : list) {
                c0r95.LIZ.add(infiniRecordSegmentData.getInfiniVideoPath());
                String infiniAudioPath = infiniRecordSegmentData.getInfiniAudioPath();
                if (infiniAudioPath != null && infiniAudioPath.length() != 0) {
                    c0r95.LIZIZ.add(infiniRecordSegmentData.getInfiniAudioPath());
                }
                c0r95.LIZJ.add(Integer.valueOf((int) infiniRecordSegmentData.getDuration()));
            }
            return c0r95;
        }

        public final List<InfiniRecordSegmentData> convertDataList(C0R95 c0r95, boolean z) {
            List<String> list;
            String str;
            ArrayList arrayList = new ArrayList();
            if (c0r95 != null && (list = c0r95.LIZ) != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) obj;
                    Intrinsics.checkNotNull(str2);
                    if (z) {
                        str = "";
                    } else {
                        List<String> list2 = c0r95.LIZIZ;
                        if (list2 != null) {
                            str = (String) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                        } else {
                            str = null;
                        }
                    }
                    arrayList.add(new InfiniRecordSegmentData(str2, str, c0r95.LIZJ.get(i).intValue()));
                    i = i2;
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InfiniRecordData(X.C0R95 r4, java.util.List<com.ss.android.ugc.asve.wrap.model.InfiniRecordSegmentData> r5, boolean r6) {
        /*
            r3 = this;
            r3.<init>()
            r3.LIZ = r4
            r3.LIZIZ = r5
            r3.LIZJ = r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.LIZLLL = r1
            if (r4 == 0) goto L1d
            if (r5 != 0) goto L49
            com.ss.android.ugc.asve.wrap.model.InfiniRecordData$Companion r0 = com.ss.android.ugc.asve.wrap.model.InfiniRecordData.LJII
            java.util.List r0 = r0.convertDataList(r4, r6)
            r1.addAll(r0)
        L1d:
            if (r5 == 0) goto L22
            r1.addAll(r5)
        L22:
            X.02S5 r1 = new X.02S5
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0)
            java.lang.String r2 = "RecordDraftOpti#open record draft opti#"
            X.0vna r0 = X.C1760260vnZ.LIZ(r1, r2)
            r3.LJ = r0
            X.02S5 r0 = new X.02S5
            r1 = 0
            r0.<init>(r1)
            X.0vna r0 = X.C1760260vnZ.LIZ(r0, r2)
            r3.LJFF = r0
            X.02S5 r0 = new X.02S5
            r0.<init>(r1)
            X.0vna r0 = X.C1760260vnZ.LIZ(r0, r2)
            r3.LJI = r0
            return
        L49:
            X.0RQu r1 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.String r0 = "RecordDraftOpti#open record draft opti# :params error !!!, please not all null."
            r1.e(r0)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.wrap.model.InfiniRecordData.<init>(X.0R95, java.util.List, boolean):void");
    }
}
