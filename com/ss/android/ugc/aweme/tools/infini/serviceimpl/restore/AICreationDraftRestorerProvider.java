package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationDraftRestorerProvider implements IDraftRestorerProvider {
    public static AICreationDraftRestorerProvider LIZJ() {
        return new AICreationDraftRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "AICreationDraftRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(final C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C0GJT(params) { // from class: X.0GJQ
            @Override // X.C0GJT
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C0GJT
            public final void LIZJ(CreationData creationData, DraftRestorerFrom from) {
                Intrinsics.checkNotNullParameter(from, "from");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
            }

            /* JADX WARN: Code restructure failed: missing block: B:213:0x0442, code lost:
            
                if (r1.LIZLLL(r3, r25.LIZ.LIZIZ) == false) goto L214;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x0156, code lost:
            
                if (kotlin.collections.CollectionsKt___CollectionsKt.contains(r6, r0) != false) goto L68;
             */
            @Override // X.C0GJT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r26) {
                /*
                    Method dump skipped, instructions count: 1156
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0GJQ.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):void");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.C0GJR r5) {
        /*
            r4 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r1 = r5.LIZIZ
            boolean r0 = r1.LLJILLL()
            r3 = 1
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r0 = r1.LJJLIIIIJ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r1 = r1.LJJLIIIIJ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r1
            java.util.List r1 = r1.getPackData()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L47
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L47
        L32:
            r3 = 0
        L33:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AICreationDraftRestorer filter: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C417920GKd.LIZJ(r0)
            return r3
        L47:
            java.util.Iterator r2 = r1.iterator()
        L4b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIL(r1)
            if (r0 != 0) goto L63
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLIIIJL(r1)
            if (r0 == 0) goto L4b
        L63:
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r5.LIZIZ
            boolean r0 = X.C417460GIj.LIZ(r0)
            if (r0 == 0) goto L32
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.AICreationDraftRestorerProvider.LIZIZ(X.0GJR):boolean");
    }
}
