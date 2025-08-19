package com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl;

import X.C1718830uik;
import X.C1719190ujK;
import X.C1750190vXK;
import X.C1866710yZG;
import X.C2287108qw;
import X.InterfaceC1714660uc1;
import X.InterfaceC1734660v8H;
import Y.ACallableS421S0100000_34;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlSwitchTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.SimplePriorityLogic;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SendMsgNlSwitchTipsLogic extends SimplePriorityLogic<C1719190ujK> implements InterfaceC1714660uc1, SendMsgNlTipsApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1718830uik Companion;
    public final ReadOnlyProperty businessServiceLogic$delegate;
    public boolean canShow;
    public boolean hasClose;
    public final ReadOnlyProperty panelApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return true;
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void newMessageArrive(List list, int i) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onDelMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onLoadOlderMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onLoading() {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onRecallMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onSendMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void onUpdateMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public /* bridge */ /* synthetic */ void queryMessage(List list, String str) {
    }

    @Override // com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        return this.canShow;
    }

    private final ChatBusinessServiceLogic getBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.businessServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void close() {
        this.hasClose = true;
        this.canShow = false;
        requestCheckPriority();
    }

    public final void mobShow() {
        C1866710yZG.LJFF("chat_enter_to_send_banner_show", getCommonParams());
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(108));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(109));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlTipsApi
    public void onSendMsg() {
        C1719190ujK c1719190ujK = (C1719190ujK) getState();
        if (c1719190ujK != null && c1719190ujK.a) {
            close();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SendMsgNlSwitchTipsLogic.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SendMsgNlSwitchTipsLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new C1718830uik();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ujJ
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                C1719190ujK c1719190ujK;
                SendMsgNlSwitchTipsLogic sendMsgNlSwitchTipsLogic = this.a;
                if (sendMsgNlSwitchTipsLogic.hasClose) {
                    return;
                }
                if (i == -2 && (c1719190ujK = (C1719190ujK) sendMsgNlSwitchTipsLogic.getState()) != null && !c1719190ujK.a) {
                    SendMsgNlSwitchTipsLogic sendMsgNlSwitchTipsLogic2 = this.a;
                    sendMsgNlSwitchTipsLogic2.canShow = true;
                    sendMsgNlSwitchTipsLogic2.requestCheckPriority();
                    return;
                }
                C1719190ujK c1719190ujK2 = (C1719190ujK) this.a.getState();
                if (c1719190ujK2 == null || !c1719190ujK2.a) {
                    return;
                }
                SendMsgNlSwitchTipsLogic sendMsgNlSwitchTipsLogic3 = this.a;
                sendMsgNlSwitchTipsLogic3.canShow = false;
                sendMsgNlSwitchTipsLogic3.requestCheckPriority();
            }
        });
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        ChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveData = businessServiceLogic.c) != null) {
            mutableLiveData.observe(lifecycleOwner, new C2287108qw(new ALambdaS918S0100000_34(this, 426)));
        }
    }

    public final void recordHasShow() {
        Single.fromCallable(new ACallableS421S0100000_34(this, 24)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.08mV
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }
        });
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setSendMsgNlTipsHasShow(true);
    }

    private final Map<String, String> getCommonParams() {
        String str;
        String str2;
        HashMap map = new HashMap();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo.getLoadingByHalfScreen()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        map.put("enter_from", str);
        if (sessionInfo.isSingleChat()) {
            str2 = "private";
        } else if (!sessionInfo.isGroupChat() && !sessionInfo.isThreadChat()) {
            str2 = "other";
        } else {
            str2 = "group";
        }
        map.put("chat_type", str2);
        map.put("conversation_id", sessionInfo.getConversationId());
        if (sessionInfo.isSingleChat()) {
            String singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
            if (singleChatFromUserId == null) {
                singleChatFromUserId = "";
            }
            map.put("to_user_id", singleChatFromUserId);
        }
        return map;
    }

    public final void gotoSettingPage(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentBuildIntent = SmartRouter.buildRoute(context, "aweme://setting/chat").buildIntent();
        intentBuildIntent.putExtra("enter_from", "sendMsgNlTips");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intentBuildIntent, 100121012);
        close();
    }

    public final void mobClick(String buttonName) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Map<String, String> commonParams = getCommonParams();
        if (TypeIntrinsics.isMutableMap(commonParams)) {
            commonParams.put("button_name", buttonName);
        }
        C1866710yZG.LJFF("chat_enter_to_send_banner_click", commonParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMsgNlSwitchTipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.businessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }
}
