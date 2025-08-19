package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NoteDraftRestorerProvider implements IDraftRestorerProvider {
    public static NoteDraftRestorerProvider LIZJ() {
        return new NoteDraftRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "NoteDraftRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(final C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C0GJT(params) { // from class: X.0TUb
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

            @Override // X.C0GJT
            public final void LIZIZ(CreationData creationData) {
                Context context = this.LIZ.LIZ;
                if (creationData == null) {
                    return;
                }
                boolean z = context instanceof Activity;
                if (z && ((Activity) context).isFinishing()) {
                    return;
                }
                String editorPrePage = creationData.getEditorData().getEditorPrePage();
                Intrinsics.checkNotNullParameter(context, "context");
                CreationDataPublishData creationDataPublishDataLIZIZ = C722060SDx.LIZIZ(creationData, null, null, 3);
                OldIntentData oldIntentDataLIZ = C0T5L.LIZ();
                if (editorPrePage == null) {
                    editorPrePage = "draft_box";
                }
                C756900Tfp.LIZ().LJIILJJIL(context, new PublishPageParams(creationDataPublishDataLIZIZ, OldIntentData.LIZ(oldIntentDataLIZ, editorPrePage), StartPublishPageFrom.DRAFT, false));
                if (z) {
                    ((Activity) context).overridePendingTransition(0, 0);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (CreationReviewerExtKt.LLLLZLL(params.LIZIZ) && !CreationReviewerExtKt.LLJLIL(params.LIZIZ)) {
            return true;
        }
        return false;
    }
}
