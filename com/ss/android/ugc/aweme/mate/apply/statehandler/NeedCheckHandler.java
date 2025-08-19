package com.ss.android.ugc.aweme.mate.apply.statehandler;

import X.C0WV9;
import X.C19311510a6;
import X.C194924117v;
import X.C194925117w;
import X.C194928117z;
import X.C1DCZ;
import X.C378970Emi;
import X.InterfaceC19311910aA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NeedCheckHandler implements IMateApplyStateHandler {
    public final int LIZIZ;
    public final C194928117z LIZJ;

    @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
    public final int getStatus() {
        return this.LIZIZ;
    }

    public NeedCheckHandler() {
        int value = MateApplyStatusEnum.MATE_APPLY_NEED_CHECK.getValue();
        this.LIZIZ = value;
        this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), true, 17, R.color.ConstTextInverse, Integer.valueOf(R.drawable.__res_0x7f082134), true, null);
    }

    @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
    public final C194928117z LIZ(C378970Emi mateApplyInfo) {
        Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NeedCheckHandler.getRightAreaUIState called with mateApplyInfo: ");
        sb.append(mateApplyInfo);
        RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
    public final void LIZIZ(C194925117w param) {
        String uid;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "friend_application_list");
        eventMapBuilderNewBuilder.appendParam("to_status", "add_pass");
        eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_familiar");
        User userLJIIIIZZ = param.LIZ.LJIIIIZZ();
        if (userLJIIIIZZ != null) {
            uid = userLJIIIIZZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.statehandler.NeedCheckHandler", "com.ss.android.ugc.aweme.mate.apply.statehandler.NeedCheckHandler", "onCellShow", "(Lcom/ss/android/ugc/aweme/mate/apply/statehandler/OnCellShowParam;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
    public final void LIZJ(final C194924117v param) {
        String uid;
        String uid2;
        Intrinsics.checkNotNullParameter(param, "param");
        User userLJIIIIZZ = param.LIZIZ.LJIIIIZZ();
        if (userLJIIIIZZ == null || (uid = userLJIIIIZZ.getUid()) == null) {
            return;
        }
        C19311510a6 c19311510a6 = new C19311510a6(uid);
        c19311510a6.LIZIZ = userLJIIIIZZ;
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LJI = "friend_application_list";
        addMateExtraParams.LJIIIIZZ = "friend_application_list";
        addMateExtraParams.LJIIJ = "homepage_familiar";
        C1DCZ.LIZIZ.LIZJ().LIZ();
        MateOperator.LIZ.LIZ(C0WV9.LIZ(param.LIZ.getContext()), addMateExtraParams, c19311510a6, null, new InterfaceC19311910aA<AddMateResponse>() { // from class: X.117u
            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
                RelationLog.i("Social_Friends_IMateApplyStateHandler", "NeedCheckHandler.onClickRightBtn.onRequestStart");
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NeedCheckHandler.onClickRightBtn.onRequestFailed: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                RelationLog.LIZ("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NeedCheckHandler.onClickRightBtn.onRequestSuccess response: ");
                sb.append(operateMateResponse);
                RelationLog.i("Social_Friends_IMateApplyStateHandler", StringBuilderCache.release(sb));
                C194924117v c194924117v = param;
                IMateApplyStateHandlerKt.LIZIZ(new C194925117w(c194924117v.LIZIZ, c194924117v.LIZJ));
            }
        });
        IMateApplyStateHandlerKt.LIZJ(param.LIZIZ.LJFF(), param.LIZJ, AFLambdaS360S0000000_8.get$arr$(261));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "friend_application_list");
        eventMapBuilderNewBuilder.appendParam("to_status", "add_pass");
        eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_familiar");
        User userLJIIIIZZ2 = param.LIZIZ.LJIIIIZZ();
        if (userLJIIIIZZ2 != null) {
            uid2 = userLJIIIIZZ2.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.statehandler.NeedCheckHandler", "com.ss.android.ugc.aweme.mate.apply.statehandler.NeedCheckHandler", "onClickRightBtn", "(Lcom/ss/android/ugc/aweme/mate/apply/statehandler/OnClickRightBtnParam;)V", "0");
    }
}
