package com.ss.android.ugc.aweme.wavepublish.normal;

import X.AbstractC745160T4t;
import X.C0T5N;
import X.C0T6T;
import X.C745140T4r;
import X.C771520U8d;
import X.InterfaceC744940T3x;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OldPublishPerformanceTea extends C0T6T {
    public InterfaceC744940T3x LJ;
    public C0T5N LJFF;
    public C745140T4r LJI;
    public PublishModel LJII;

    public OldPublishPerformanceTea() {
        super(null, null, 3);
    }

    public static int LJFF(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.valueOf(Intrinsics.areEqual(obj, "PUBLISH")))) {
            return 71;
        }
        if (obj == PublishNodeTag.COMPILE) {
            return 11;
        }
        if (obj == PublishNodeTag.UPLOAD) {
            return 31;
        }
        if (obj == PublishNodeTag.AUTH_KEY) {
            return 21;
        }
        if (obj == PublishNodeTag.CREATE_AWEME) {
            return 41;
        }
        if (obj == PublishNodeTag.COVER_CROP_UPLOAD) {
            return 51;
        }
        if (obj == PublishNodeTag.COVER_TEXT_UPLOAD) {
            return 61;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cb, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d3, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
     */
    @Override // X.C0T6T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.Object r6, X.C0T42 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "sourceTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0T5N r0 = r5.LJFF
            if (r0 != 0) goto La7
            java.util.List<java.lang.Object> r0 = r7.LIZ
            java.util.Iterator r2 = r0.iterator()
        L14:
            boolean r0 = r2.hasNext()
            r4 = 0
            if (r0 == 0) goto Lb9
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C0T41
            if (r0 == 0) goto L14
        L23:
            boolean r0 = r1 instanceof X.C0T41
            if (r0 != 0) goto L28
            r1 = r4
        L28:
            X.0T41 r1 = (X.C0T41) r1
            if (r1 == 0) goto Lb6
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r3 = r1.LIZ
        L2e:
            java.util.List<java.lang.Object> r0 = r7.LIZ
            java.util.Iterator r2 = r0.iterator()
        L34:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C744950T3y
            if (r0 == 0) goto L34
        L42:
            boolean r0 = r1 instanceof X.C744950T3y
            if (r0 != 0) goto L47
            r1 = r4
        L47:
            X.0T3y r1 = (X.C744950T3y) r1
            if (r1 == 0) goto L4d
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4 = r1.LIZ
        L4d:
            X.0TEP r1 = new X.0TEP
            r1.<init>(r3, r4)
            r0 = 0
            X.0T3x r0 = r1.LIZIZ(r0)
            r5.LJ = r0
            java.util.List<java.lang.Object> r0 = r7.LIZ
            java.util.Iterator r2 = r0.iterator()
        L5f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.publish.PublishModel
            if (r0 == 0) goto L5f
            if (r1 == 0) goto Lcc
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r1 = (com.ss.android.ugc.aweme.shortvideo.publish.PublishModel) r1
            r5.LJII = r1
            java.util.List<java.lang.Object> r0 = r7.LIZ
            java.util.Iterator r2 = r0.iterator()
        L79:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C0T5N
            if (r0 == 0) goto L79
            if (r1 == 0) goto Lc4
            X.0T5N r1 = (X.C0T5N) r1
            r5.LJFF = r1
            java.util.List<java.lang.Object> r0 = r7.LIZ
            java.util.Iterator r2 = r0.iterator()
        L93:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C745140T4r
            if (r0 == 0) goto L93
            if (r1 == 0) goto Lbc
            X.0T4r r1 = (X.C745140T4r) r1
            r5.LJI = r1
        La7:
            kotlin.jvm.internal.ALambdaS491S0200000_18 r1 = new kotlin.jvm.internal.ALambdaS491S0200000_18
            r0 = 279(0x117, float:3.91E-43)
            r1.<init>(r5, r6, r0)
            java.lang.String r0 = "parallel_publish_result"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        Lb4:
            r1 = r4
            goto L42
        Lb6:
            r3 = r4
            goto L2e
        Lb9:
            r1 = r4
            goto L23
        Lbc:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId"
            r1.<init>(r0)
            throw r1
        Lc4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter"
            r1.<init>(r0)
            throw r1
        Lcc:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.normal.OldPublishPerformanceTea.LIZLLL(java.lang.Object, X.0T42):void");
    }

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        CreativeMonitorExperiment.LJII("parallel_publish_result", new ALambdaS241S0300000_18(this, sourceTag, cause, 135));
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        CreativeMonitorExperiment.LJII("parallel_publish_result", new ALambdaS50S1300000_18(this, sourceTag, error, C771520U8d.LIZ(error.getT()), 8));
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        CreativeMonitorExperiment.LJII("parallel_publish_result", new ALambdaS241S0300000_18(this, sourceTag, obj, 136));
    }
}
