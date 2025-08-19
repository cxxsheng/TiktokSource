package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import X.C1716090ueK;
import X.C1723450uqC;
import X.C1831020xdh;
import X.InterfaceC1728110uxi;
import X.InterfaceC1831030xdi;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMsgPublishCheckServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public volatile GroupValidateInfoResponse d;
    public volatile boolean e;
    public final List<InterfaceC1831030xdi> f;
    public C1716090ueK g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.d = null;
        ((ArrayList) this.f).clear();
        C1716090ueK c1716090ueK = this.g;
        if (c1716090ueK != null) {
            c1716090ueK.LIZ((Context) getInjectionAware().get(Context.class, null));
        }
    }

    public final void LJIIZILJ() {
        Long lValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
        IMLog2.LJIIJ(iMModuleTag, "preloadPublishInfo start", null);
        if (this.e) {
            IMLog2.LJIIJ(iMModuleTag, "preloadPublishInfo end, isRequesting = true", null);
            return;
        }
        if (this.d != null) {
            this.d = null;
        }
        this.e = true;
        AConsumerS123S0100000_36 aConsumerS123S0100000_36 = new AConsumerS123S0100000_36(this, 12);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        IMMsgPublishApi.LIZ.getClass();
        IMMsgPublishApi value = IMMsgPublishApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        IMMsgPublishApi iMMsgPublishApi = value;
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        iMMsgPublishApi.getGroupValidateInfo(lValueOf, Integer.valueOf(ValidateScene.MSG_PUBLISH.getValue()), null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(aConsumerS123S0100000_36, new AConsumerS123S0100000_36((Function1) AFLambdaS353S0000000_1.get$arr$(306), 13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMsgPublishCheckServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = new ArrayList();
    }

    public final void LJIILLIIL(View loadingRootView, C1831020xdh callback) {
        Intrinsics.checkNotNullParameter(loadingRootView, "loadingRootView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.e && this.d != null) {
            callback.LIZ(this.d);
            return;
        }
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 275);
        if (this.g == null) {
            PopupWindow popupWindowLIZJ = Options.LIZJ(R.layout.__res_0x7f0d1798, (Context) getInjectionAware().get(Context.class, null));
            popupWindowLIZJ.setOutsideTouchable(false);
            popupWindowLIZJ.setFocusable(false);
            C1716090ueK c1716090ueK = new C1716090ueK(popupWindowLIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1716090ueK.LIZLLL, new ACListenerS16S0200000_2(new ACListenerS40S0100000_2(aLambdaS867S0100000_36, 2376), c1716090ueK, 624));
            this.g = c1716090ueK;
        }
        C1716090ueK c1716090ueK2 = this.g;
        if (c1716090ueK2 != null) {
            c1716090ueK2.LIZIZ(loadingRootView);
        }
        if (!this.e) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MSG_PUBLISH, "preloadPublishInfo, from getCacheMsgPublishCheckInfo", null);
            LJIIZILJ();
        }
        ((ArrayList) this.f).add(callback);
    }
}
