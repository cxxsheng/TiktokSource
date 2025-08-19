package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant;

import X.C0FQE;
import X.C1713150uZa;
import X.C1713180uZd;
import X.C1713300uZp;
import X.C1713310uZq;
import X.C1713360uZv;
import X.C1713370uZw;
import X.C1717500ugb;
import X.C1723450uqC;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1866710yZG;
import X.C20459814uv;
import X.C2285608qh;
import X.C558860LpB;
import X.InterfaceC1709990uUU;
import X.InterfaceC1717710ugw;
import X.InterfaceC1734660v8H;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.QuickReplyUpstreamDelaySettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class SmartAssistantCombinedLogic extends PriorityOptionalLogic<C1713180uZd> implements SmartAssistantCombinedApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1713360uZv Companion;
    public final String TAG;
    public final Conversation conversation;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public String lastSuggestQuickString;
    public final Handler mHandler;
    public final ReadOnlyProperty panelApi$delegate;
    public C1713310uZq pendingReportInput;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @JvmStatic
    public static final void reportItemClick(String str, String str2, Long l, boolean z, SuggestMsg suggestMsg, Long l2, RecommendQuickReply recommendQuickReply) {
        Companion.getClass();
        C1713360uZv.LIZ(str, str2, l, z, suggestMsg, l2, recommendQuickReply);
    }

    @JvmStatic
    public static final void reportSuggestMsgItemShow(String str, String str2, Long l, boolean z, SuggestMsg suggestMsg, Long l2) {
        Companion.getClass();
        C1713360uZv.LIZJ(str, str2, l, z, suggestMsg, l2);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public boolean isEnable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public String getTAG() {
        return this.TAG;
    }

    public final void hide() {
        clearData();
        requestCheckPriority();
    }

    public final void reportItemClick() {
        reportItemClick(null, null, null);
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void clearData() {
        setState(AFLambdaS392S0000000_34.get$arr$(37));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
    }

    private final IMUser getToIMUser() {
        MutableLiveData<IMUser> mutableLiveDataLJIILLIIL;
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (mutableLiveDataLJIILLIIL = userInfoServiceLogic.LJIILLIIL()) != null) {
            return mutableLiveDataLJIILLIIL.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observePanelChange();
        addTextChangeListener();
        EventBusWrapper.register(this);
        this.mHandler.sendEmptyMessage(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedApi
    public void reportQuickReplyItemsShow() {
        List<RecommendQuickReply> list;
        RecommendQuickReply recommendQuickReply;
        C1713180uZd c1713180uZd = (C1713180uZd) getState();
        if (c1713180uZd != null && (list = c1713180uZd.d) != null && (recommendQuickReply = (RecommendQuickReply) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            reportQuickReplyItemShow(recommendQuickReply);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public boolean isDataValid() {
        List<RecommendQuickReply> list;
        C1713180uZd c1713180uZd = (C1713180uZd) getState();
        if (c1713180uZd == null) {
            return false;
        }
        List<SuggestMsg> list2 = c1713180uZd.b;
        if ((list2 == null || list2.isEmpty()) && ((list = c1713180uZd.d) == null || list.isEmpty())) {
            return false;
        }
        return isInputPanelStatusValid();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SmartAssistantCombinedLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SmartAssistantCombinedLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SmartAssistantCombinedLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SmartAssistantCombinedLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new C1713360uZv();
    }

    private final void addTextChangeListener() {
        LiveData liveDataLIZIZ;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic.addTextChangeListener.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1717500ugb) obj).LIZ;
                }
            })) != null) {
                liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285608qh(new ALambdaS918S0100000_34(this, 144)));
                return;
            }
            return;
        }
        getInputApi().addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0uZn
            @Override // X.InterfaceC1717710ugw
            public final boolean Ye() {
                return false;
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // X.InterfaceC1717710ugw
            /* renamed from: if, reason: not valid java name */
            public final void mo21if() {
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // X.InterfaceC1717710ugw
            public final boolean wL() {
                return true;
            }

            @Override // X.InterfaceC1717710ugw
            public final String wj() {
                return "SmartAssistantCombinedLogic";
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Long longOrNull;
                String string;
                if (StringUtilKt.isNotNullOrEmpty(this.a.lastSuggestQuickString) && (editable == null || editable.length() == 0 || Intrinsics.areEqual(this.a.lastSuggestQuickString, editable.toString()))) {
                    return;
                }
                SmartAssistantCombinedLogic smartAssistantCombinedLogic = this.a;
                smartAssistantCombinedLogic.lastSuggestQuickString = null;
                String singleChatFromUserId = smartAssistantCombinedLogic.sessionInfo.getSingleChatFromUserId();
                if (singleChatFromUserId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(singleChatFromUserId)) != null) {
                    if (editable == null || (string = editable.toString()) == null) {
                        string = "";
                    }
                    if (((Number) QuickReplyUpstreamDelaySettings.LIZ.getValue()).longValue() > 0) {
                        this.a.pendingReportInput = new C1713310uZq(string, longOrNull.longValue());
                        return;
                    } else {
                        C20459814uv.LIZ(longOrNull.longValue(), string);
                        return;
                    }
                }
                IMLog.LIZJ("targetUid=null");
            }
        });
    }

    private final void observePanelChange() {
        LiveData liveDataLIZIZ;
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uZr
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (!this.a.isInputPanelStatusValid()) {
                    this.a.clearData();
                }
                this.a.requestCheckPriority();
            }
        });
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic.observePanelChange.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C1717500ugb) obj).LJ);
                }
            })) != null) {
                liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285608qh(new ALambdaS918S0100000_34(this, 145)));
                return;
            }
            return;
        }
        getInputApi().getInputStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285608qh(new ALambdaS918S0100000_34(this, 146)));
    }

    public final boolean isInputPanelStatusValid() {
        Pair pair;
        Integer numValueOf;
        int length;
        C1717500ugb value;
        String str;
        C1717500ugb value2;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (value2 = exposureState.getValue()) != null) {
                numValueOf = Integer.valueOf(value2.LJ);
            } else {
                numValueOf = null;
            }
            LiveData<C1717500ugb> exposureState2 = getDrawerApi().getExposureState();
            if (exposureState2 != null && (value = exposureState2.getValue()) != null && (str = value.LIZ) != null) {
                length = str.length();
            } else {
                length = 0;
            }
            pair = new Pair(numValueOf, Integer.valueOf(length));
        } else {
            pair = new Pair(getInputApi().getInputStatus().getValue(), Integer.valueOf(getInputApi().getEditTextLength()));
        }
        Integer num = (Integer) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (num != null && num.intValue() == 5) {
            return false;
        }
        int panelType = getPanelApi().getPanelType();
        if ((panelType != -2 && panelType != -1) || iIntValue <= 0) {
            return false;
        }
        return true;
    }

    public final void reportItemClick(SuggestMsg suggestMsg) {
        reportItemClick(suggestMsg, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public C1713180uZd copyStateForVisible(C1713150uZa visibleState) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        return C1713180uZd.LIZ(getRequireState(), visibleState, null, null, null, null, 30);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartAssistantCombinedLogic(InjectionAware injectionAware) {
        super(injectionAware, false, false);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.TAG = "QuickReplyLogic";
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0uZo
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i != 1) {
                    if (i == 2) {
                        this.r.hide();
                        return;
                    }
                    return;
                }
                QmiHandler.removeMessages2(this, 1);
                sendEmptyMessageDelayed(1, ((Number) QuickReplyUpstreamDelaySettings.LIZ.getValue()).longValue());
                SmartAssistantCombinedLogic smartAssistantCombinedLogic = this.r;
                C1713310uZq c1713310uZq = smartAssistantCombinedLogic.pendingReportInput;
                if (c1713310uZq == null) {
                    return;
                }
                C20459814uv.LIZ(c1713310uZq.LIZIZ, c1713310uZq.LIZ);
                smartAssistantCombinedLogic.pendingReportInput = null;
            }
        };
        QmiHandler.setName2(transmitHandler, "SmartAssistantCombinedLogic_<init>");
        this.mHandler = transmitHandler;
    }

    private final void reportQuickReplyItemShow(RecommendQuickReply recommendQuickReply) {
        String uid;
        String string;
        String str;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
        IMUser toIMUser = getToIMUser();
        String string2 = null;
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        pairArr[1] = TuplesKt.to("to_user_id", uid);
        Long l = recommendQuickReply.source;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "2")) {
            str = "keyword_reply";
        } else {
            str = "quick_reply";
        }
        pairArr[2] = TuplesKt.to("suggest_source", str);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            string2 = Long.valueOf(conversationLJII.getConversationShortId()).toString();
        }
        pairArr[3] = TuplesKt.to("conv_short_id", string2);
        C1866710yZG.LJFF("chat_quick_suggest_item_show_click", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void onClickQuickReply(RecommendQuickReply quickReply) {
        String uid;
        Intrinsics.checkNotNullParameter(quickReply, "quickReply");
        this.lastSuggestQuickString = quickReply.content;
        Long lValueOf = null;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getDrawerApi().clearInputMayHint(null);
            DraftServiceManager draftServiceManager = this.draftApi;
            if (draftServiceManager != null) {
                draftServiceManager.clear();
            }
            getDrawerApi().addQuickReply(quickReply);
        } else {
            getInputApi().clearText();
            getInputApi().addQuickReply(quickReply);
        }
        reportItemClick(null, null, quickReply);
        reportQuickReplyItemsShow();
        hide();
        IMUser toIMUser = getToIMUser();
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        }
        C1713370uZw.LIZJ("combined", uid, lValueOf, true, null, null, quickReply, "full");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateEvent(C1713300uZp event) {
        Conversation conversation;
        Intrinsics.checkNotNullParameter(event, "event");
        String singleChatFromUserId = this.sessionInfo.getSingleChatFromUserId();
        String str = event.LIZJ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(singleChatFromUserId, event.LIZJ)) {
            if (!isInputPanelStatusValid() || (event.LIZ.isEmpty() && event.LIZLLL.isEmpty())) {
                clearData();
                return;
            }
            Long l = event.LIZIZ;
            if (l != null && l.longValue() != 0 && (conversation = this.conversation) != null) {
                ConversationExtKt.LLLII(conversation, "last_smart_assistant_recommend_id", String.valueOf(event.LIZIZ), true);
            }
            setState(new ALambdaS507S0200000_34(event, this, 24));
            if (!isShowing()) {
                requestCheckPriority();
            }
            if (isDataValid()) {
                QmiHandler.removeMessages2(this.mHandler, 2);
                this.mHandler.sendEmptyMessageDelayed(2, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventToUserId=");
        sb.append(event.LIZJ);
        sb.append(", currentToUserId=");
        sb.append(singleChatFromUserId);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public final void reportItemClick(SuggestMsg suggestMsg, Long l) {
        reportItemClick(suggestMsg, l, null);
    }

    public final void reportItemShow(SuggestMsg suggestMsg, RecommendQuickReply recommendQuickReply) {
        String uid;
        IMUser toIMUser = getToIMUser();
        Long lValueOf = null;
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        }
        C1713370uZw.LJ(uid, lValueOf, suggestMsg, recommendQuickReply, "full");
    }

    public final void reportSuggestMsgItemShow(SuggestMsg suggestMsg, Long l) {
        String uid;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        C1713360uZv c1713360uZv = Companion;
        IMUser toIMUser = getToIMUser();
        Long lValueOf = null;
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        }
        c1713360uZv.getClass();
        C1713360uZv.LIZJ("combined", uid, lValueOf, true, suggestMsg, l);
    }

    public final void onClickSuggestMsg(SuggestMsg suggestMsg, Long l) {
        long jLongValue;
        String uid;
        String uid2;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        this.lastSuggestQuickString = suggestMsg.content;
        Long lValueOf = null;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getDrawerApi().clearInputMayHint(null);
            DraftServiceManager draftServiceManager = this.draftApi;
            if (draftServiceManager != null) {
                draftServiceManager.clear();
            }
            getDrawerApi().addSuggestMsg(suggestMsg, l);
        } else {
            getInputApi().clearText();
            getInputApi().addSuggestMsg(suggestMsg, l);
        }
        IMUser toIMUser = getToIMUser();
        if (toIMUser != null && (uid2 = toIMUser.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C20459814uv.LIZIZ(suggestMsg, "quote", jLongValue, l);
        reportItemClick(suggestMsg, l, null);
        hide();
        IMUser toIMUser2 = getToIMUser();
        if (toIMUser2 != null) {
            uid = toIMUser2.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        }
        C1713370uZw.LIZJ("combined", uid, lValueOf, true, suggestMsg, l, null, "full");
    }

    public final void reportItemClick(SuggestMsg suggestMsg, Long l, RecommendQuickReply recommendQuickReply) {
        String uid;
        C1713360uZv c1713360uZv = Companion;
        IMUser toIMUser = getToIMUser();
        Long lValueOf = null;
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        }
        c1713360uZv.getClass();
        C1713360uZv.LIZ("combined", uid, lValueOf, true, suggestMsg, l, recommendQuickReply);
    }

    @JvmStatic
    public static final void reportItemClick(String panelType, String str, Long l, boolean z) {
        C1713360uZv c1713360uZv = Companion;
        c1713360uZv.getClass();
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        c1713360uZv.getClass();
        C1713360uZv.LIZ(panelType, str, l, z, null, null, null);
    }

    @JvmStatic
    public static final void reportItemClick(String panelType, String str, Long l, boolean z, SuggestMsg suggestMsg) {
        C1713360uZv c1713360uZv = Companion;
        c1713360uZv.getClass();
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        c1713360uZv.getClass();
        C1713360uZv.LIZ(panelType, str, l, z, suggestMsg, null, null);
    }

    @JvmStatic
    public static final void reportItemClick(String panelType, String str, Long l, boolean z, SuggestMsg suggestMsg, Long l2) {
        C1713360uZv c1713360uZv = Companion;
        c1713360uZv.getClass();
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        c1713360uZv.getClass();
        C1713360uZv.LIZ(panelType, str, l, z, suggestMsg, l2, null);
    }

    @JvmStatic
    public static final void sendSuggestMsg(final Context context, final String conversationId, final SuggestMsg suggestMsg, String method, String str, String str2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        Intrinsics.checkNotNullParameter(method, "method");
        String str3 = suggestMsg.content;
        if (str3 != null && str3.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1713370uZw.LIZ(linkedHashMap, suggestMsg, null, null, method, str, str2);
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
            c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(str3));
            c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
            c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uUR
                @Override // X.InterfaceC1709990uUU
                public final /* synthetic */ void LIZIZ(Conversation conversation, com.bytedance.im.core.model.Message message, IMError iMError) {
                }

                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                }

                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZLLL(Conversation conversation, com.bytedance.im.core.model.Message message) {
                }

                @Override // X.InterfaceC1709990uUU
                public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                }

                @Override // X.InterfaceC1709990uUU
                public final void LIZ(Conversation conversation, com.bytedance.im.core.model.Message message) {
                    String str4;
                    ComponentInfo componentInfo = suggestMsg.component_info;
                    if (componentInfo != null && (str4 = componentInfo.content) != null && str4.length() != 0) {
                        C1713370uZw.LJFF(context, conversationId, componentInfo);
                    }
                }
            });
        }
    }
}
