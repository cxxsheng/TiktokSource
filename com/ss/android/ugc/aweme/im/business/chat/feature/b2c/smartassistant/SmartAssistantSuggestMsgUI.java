package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant;

import X.C0FEA;
import X.C1713140uZZ;
import X.C1713150uZa;
import X.C1717200ug7;
import X.C1720800ulv;
import X.C2274908oy;
import X.C2279631E4o;
import X.C558270LoE;
import X.C558280LoF;
import X.C838250Wnk;
import X.C838290Wno;
import X.InterfaceC1713160uZb;
import X.InterfaceC1728110uxi;
import Y.ACListenerS3S0400000_4;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SmartAssistantSuggestMsgUI extends PriorityOptionalUI<SmartAssistantSuggestMsgLogic, C1713140uZZ> implements SASuggestApi, Handler.Callback {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int MSG_AUTO_HINE;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public RemoteImageView ivItem1;
    public RemoteImageView ivItem2;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Handler mHandler;
    public final ReadOnlyProperty rootApi$delegate;
    public final Lazy sessionInfo$delegate;
    public DuxTextView tvItem1;
    public DuxTextView tvItem2;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_ugc_aweme_im_business_chat_feature_b2c_smartassistant_SmartAssistantSuggestMsgUI_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c7a;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final ChatRoomRootUIApi getRootApi() {
        return (ChatRoomRootUIApi) this.rootApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final SessionInfo getSessionInfo() {
        return (SessionInfo) this.sessionInfo$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713140uZZ initialState() {
        return new C1713140uZZ(new C1713150uZa(false, false), null, null, false);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public InterfaceC1713160uZb onCreateAnim() {
        return new C2279631E4o(getMyView(), getChatScreenSizeLogic());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SASuggestApi
    public void onTouchTap() {
        ((SmartAssistantSuggestMsgLogic) getLogic()).hide();
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void onShow() {
        C1713140uZZ c1713140uZZ = (C1713140uZZ) getUiState().getValue();
        if (c1713140uZZ == null) {
            return;
        }
        bindState(c1713140uZZ);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI, X.InterfaceC2279671E4s
    public void onShowDone() {
        super.onShowDone();
        ListLogicApi listLogicApi = getListLogicApi();
        if (listLogicApi != null) {
            listLogicApi.scrollToBottom("smart_suggest", true, null, -1);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SmartAssistantSuggestMsgUI.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SmartAssistantSuggestMsgUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SmartAssistantSuggestMsgUI.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final void observeChatBgChange() {
        LiveData<C558270LoE> chatBgChange = getRootApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2274908oy(new ALambdaS918S0100000_34(this, 152)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void observeUIState() {
        super.observeUIState();
        RipsLiveDataDslKt.LIZ(getUiState()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2274908oy(new ALambdaS918S0100000_34(this, 153)));
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void initView() {
        getMyView().setBackgroundColor(C558280LoF.LIZIZ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.m7q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.ivItem1 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._2in_res_0x7f0ab967);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.tvItem1 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.m7r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.ivItem2 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._2io_res_0x7f0ab968);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.tvItem2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        observeChatBgChange();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean com_ss_android_ugc_aweme_im_business_chat_feature_b2c_smartassistant_SmartAssistantSuggestMsgUI_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == this.MSG_AUTO_HINE) {
            hide(true);
            ((SmartAssistantSuggestMsgLogic) getLogic()).hide();
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartAssistantSuggestMsgUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.rootApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "SmartAssistantSuggestMsgUI_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.MSG_AUTO_HINE = 1;
        this.sessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 186));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindState(C1713140uZZ c1713140uZZ) {
        List listTake;
        List<SuggestMsg> list = c1713140uZZ.b;
        if (list != null && (listTake = CollectionsKt___CollectionsKt.take(list, 2)) != null && !listTake.isEmpty()) {
            Long l = c1713140uZZ.c;
            RemoteImageView remoteImageView = this.ivItem1;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivItem1");
                remoteImageView = null;
            }
            bindItem(remoteImageView, (SuggestMsg) CollectionsKt___CollectionsKt.getOrNull(listTake, 0), l);
            DuxTextView duxTextView = this.tvItem1;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvItem1");
                duxTextView = null;
            }
            bindItem(duxTextView, (SuggestMsg) CollectionsKt___CollectionsKt.getOrNull(listTake, 0), l);
            RemoteImageView remoteImageView2 = this.ivItem2;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivItem2");
                remoteImageView2 = null;
            }
            bindItem(remoteImageView2, (SuggestMsg) CollectionsKt___CollectionsKt.getOrNull(listTake, 1), l);
            DuxTextView duxTextView2 = this.tvItem2;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvItem2");
                duxTextView2 = null;
            }
            bindItem(duxTextView2, (SuggestMsg) CollectionsKt___CollectionsKt.getOrNull(listTake, 1), l);
            QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
            this.mHandler.sendEmptyMessageDelayed(this.MSG_AUTO_HINE, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            return;
        }
        ((SmartAssistantSuggestMsgLogic) getLogic()).hide();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindItem(com.ss.android.ugc.aweme.base.ui.RemoteImageView r9, com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg r10, java.lang.Long r11) {
        /*
            r8 = this;
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            r5 = r10
            if (r0 == 0) goto L18
            if (r5 == 0) goto L1d
            java.lang.String r2 = r5.layer_icon_dark
        Lb:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r3 = r9
            if (r0 == 0) goto L1f
            r0 = 8
            r3.setVisibility(r0)
            return
        L18:
            if (r5 == 0) goto L1d
            java.lang.String r2 = r5.layer_icon_light
            goto Lb
        L1d:
            r2 = 0
            goto Lb
        L1f:
            X.0Ljf r1 = new X.0Ljf
            r1.<init>(r3)
            java.lang.String r0 = "SmartAssistant"
            r1.LIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r1.LIZ
            r0.LIZLLL = r2
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            if (r5 == 0) goto L3e
            Y.ACListenerS3S0400000_4 r2 = new Y.ACListenerS3S0400000_4
            r7 = 8
            r6 = r11
            r4 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantSuggestMsgUI.bindItem(com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg, java.lang.Long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindItem(DuxTextView duxTextView, SuggestMsg suggestMsg, Long l) {
        String str;
        String str2;
        if (suggestMsg != null && (str = suggestMsg.content) != null) {
            C1720800ulv.LIZIZ(duxTextView);
            duxTextView.setVisibility(0);
            ComponentInfo componentInfo = suggestMsg.component_info;
            if (componentInfo != null && (str2 = componentInfo.content) != null && str2.length() != 0) {
                String strLIZ = C0FEA.LIZ(R.string.__res_0x7f114b14);
                new C1717200ug7(componentInfo);
                Context context = duxTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C838250Wnk c838250WnkLIZJ = C1717200ug7.LIZJ(context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(strLIZ);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c838250WnkLIZJ, spannableString.length() - strLIZ.length(), spannableString.length(), 33);
                duxTextView.setText(spannableString);
                C838290Wno.LIZ(duxTextView, str, strLIZ, c838250WnkLIZJ);
            } else {
                duxTextView.setText(str);
            }
            ((SmartAssistantSuggestMsgLogic) getLogic()).reportItemShow(suggestMsg, l);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS3S0400000_4(duxTextView, this, suggestMsg, l, 9));
            return;
        }
        duxTextView.setVisibility(8);
    }
}
