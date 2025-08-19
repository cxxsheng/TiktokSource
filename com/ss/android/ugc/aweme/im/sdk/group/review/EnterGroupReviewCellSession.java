package com.ss.android.ugc.aweme.im.sdk.group.review;

import X.AbstractC1859050yMu;
import X.C1740710vI2;
import X.C1754740vef;
import X.C1858640yMF;
import android.app.Activity;
import android.content.Context;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewCellSession;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EnterGroupReviewCellSession extends AbstractC1859050yMu {

    @SerializedName("review_unread_count")
    public int q;

    @SerializedName("prompt_unread_count")
    public int r;

    @Override // X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "enter_group_review_cell_session_id_1";
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 32;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: X.0yRa
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i == 5) {
                            this.LIZ.getClass();
                            EnterGroupReviewCellSession.LJJJJZ(context);
                            return;
                        }
                        return;
                    }
                    if (C1754050vdY.LJ().LIZ.getBoolean("has_unread_prompt", false)) {
                        IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        this.LIZ.LJJII();
                        iGroupServiceLIZLLL.LJJIJIL((Activity) context, null, "message");
                        return;
                    }
                    IGroupService iGroupServiceLIZLLL2 = C1754270vdu.LIZLLL();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    this.LIZ.LJJII();
                    iGroupServiceLIZLLL2.LJJIJIL((Activity) context, null, "message");
                    return;
                }
                EnterGroupReviewCellSession enterGroupReviewCellSession = this.LIZ;
                Intrinsics.checkNotNull(context);
                enterGroupReviewCellSession.getClass();
                C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                String string = context.getString(R.string.__res_0x7f113e4e);
                ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(enterGroupReviewCellSession, context, 97);
                c1866560yZ1.getClass();
                C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, string, true, aLambdaS561S0200000_36);
                C1866560yZ1.LJI(ActivityStack.getTopActivity());
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJIIZ() {
        LJJJJI(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114986));
        LJJIL(AppImageUri.parse(R.drawable.im_enter_group_review_icon));
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJJJLL(int i) {
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILIIL) {
            super.LJJJJLL(0);
        } else {
            super.LJJJJLL(0);
        }
    }

    public static void LJJJJZ(Context context) {
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("EnterGroupReviewCellSession_deleteSession", true);
        C1754740vef c1754740vef = C1754740vef.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(traceLog, 520);
        c1754740vef.getClass();
        C1754740vef.LIZLLL(context, null, null, 3, aLambdaS867S0100000_36);
    }
}
