package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.AbstractC1711206gF;
import X.C18404072p;
import X.InterfaceC1910607Tp;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class PaidReplayCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PaidReplayCameraScene$buildTempWatchConfig$playerTipUiInfo$1$1(Object obj) {
        super(0, obj, PaidReplayCameraScene.class, "onPlayerTipBtnClick", "onPlayerTipBtnClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Integer numValueOf;
        PaidReplayCameraScene paidReplayCameraScene = (PaidReplayCameraScene) this.receiver;
        paidReplayCameraScene.getClass();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("ticket_entrance", "live_machine_try_buyticket_bar");
        pairArr[1] = TuplesKt.to("from_content_type", "live_replay");
        pairArr[2] = TuplesKt.to("buyticket_module_form", "live_machine_try_buyticket_bar");
        ReplayPaidInfo replayPaidInfoLJLJJL = paidReplayCameraScene.LJLJJL();
        if (replayPaidInfoLJLJJL != null) {
            numValueOf = Integer.valueOf(replayPaidInfoLJLJJL.getPaidType());
        } else {
            numValueOf = null;
        }
        pairArr[3] = TuplesKt.to("paid_live_type", String.valueOf(numValueOf));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILLIIL()) {
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            FragmentActivity activityContext = paidReplayCameraScene.a.getPaidScopeDataProvider().getActivityContext();
            Boolean bool = Boolean.FALSE;
            DataCenter dataCenter = paidReplayCameraScene.getDataCenter();
            ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(paidReplayCameraScene, (PaidReplayCameraScene) mapMutableMapOf, (Map<String, String>) 136);
            abstractC1711206gFLIZ.getClass();
            ReplayOrientationControlUIState.LJIILLIIL(activityContext, bool, dataCenter, aLambdaS476S0200000_3);
            return;
        }
        InterfaceC1910607Tp interfaceC1910607Tp = (InterfaceC1910607Tp) paidReplayCameraScene.getAbility(InterfaceC1910607Tp.class);
        if (interfaceC1910607Tp == null) {
            return;
        }
        interfaceC1910607Tp.rk0(mapMutableMapOf, "live_machine_try_buyticket_bar", true, null);
    }
}
