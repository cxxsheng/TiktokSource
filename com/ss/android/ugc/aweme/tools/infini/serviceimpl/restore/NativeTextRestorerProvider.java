package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import com.ss.android.ugc.aweme.setting.EnableNativeTextUpgrade;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.OriginTextModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NativeTextRestorerProvider implements IDraftRestorerProvider {
    public static NativeTextRestorerProvider LIZJ() {
        return new NativeTextRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "NativeTextRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(final C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C0GJT(params) { // from class: X.0TXB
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

            /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0205  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0228  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0263  */
            @Override // X.C0GJT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r24) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 638
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0TXB.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        OriginTextModel originTextModel;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ.LJJIJ().getOriginTextModel() == null) {
            return false;
        }
        AwemeDraftModel awemeDraftModelLJJIJ = params.LIZIZ.LJJIJ();
        if ((awemeDraftModelLJJIJ != null && (originTextModel = awemeDraftModelLJJIJ.getOriginTextModel()) != null && Intrinsics.areEqual(Boolean.TRUE, originTextModel.isAiText())) || !EnableNativeTextUpgrade.enable()) {
            return false;
        }
        return true;
    }
}
