package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant;

import X.C1713140uZZ;
import X.C1713150uZa;
import X.C1713250uZk;
import X.C1713270uZm;
import X.C1713360uZv;
import X.C1713370uZw;
import X.C1717500ugb;
import X.C1723450uqC;
import X.C20459814uv;
import X.C2285708qi;
import X.InterfaceC1734660v8H;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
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
public final class SmartAssistantSuggestMsgLogic extends PriorityOptionalLogic<C1713140uZZ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1713270uZm Companion;
    public final String TAG;
    public final Conversation conversation;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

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

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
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
        setState(AFLambdaS392S0000000_34.get$arr$(38));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observePanelChange();
        EventBusWrapper.register(this);
    }

    private final IMUser getToIMUser() {
        MutableLiveData<IMUser> mutableLiveDataLJIILLIIL;
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (mutableLiveDataLJIILLIIL = userInfoServiceLogic.LJIILLIIL()) != null) {
            return mutableLiveDataLJIILLIIL.getValue();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public boolean isDataValid() {
        List<SuggestMsg> list;
        C1713140uZZ c1713140uZZ = (C1713140uZZ) getState();
        if (c1713140uZZ == null || (list = c1713140uZZ.b) == null || list.isEmpty()) {
            return false;
        }
        return isInputPanelStatusValid();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uZm] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SmartAssistantSuggestMsgLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SmartAssistantSuggestMsgLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SmartAssistantSuggestMsgLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SmartAssistantSuggestMsgLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0uZm
        };
    }

    private final void observePanelChange() {
        LiveData liveDataLIZIZ;
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uZl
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
            if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantSuggestMsgLogic.observePanelChange.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C1717500ugb) obj).LJ);
                }
            })) != null) {
                liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285708qi(new ALambdaS918S0100000_34(this, 149)));
                return;
            }
            return;
        }
        getInputApi().getInputStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2285708qi(new ALambdaS918S0100000_34(this, 150)));
    }

    public final boolean isInputPanelStatusValid() {
        Pair pair;
        Integer numValueOf;
        int length;
        C1717500ugb value;
        String str;
        C1717500ugb value2;
        int panelType = getPanelApi().getPanelType();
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
        if (panelType != -1) {
            return false;
        }
        if ((num != null && num.intValue() == 5) || iIntValue != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public C1713140uZZ copyStateForVisible(C1713150uZa visibleState) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        return C1713140uZZ.LIZ(getRequireState(), visibleState, null, null, false, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartAssistantSuggestMsgLogic(InjectionAware injectionAware) {
        super(injectionAware, false, false);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.TAG = "SmartAssistantLogic";
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateEvent(C1713250uZk event) {
        String localKV;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZJ;
        Long longOrNull = null;
        if (str != null) {
            IMUser toIMUser = getToIMUser();
            if (toIMUser != null) {
                uid = toIMUser.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(str, uid)) {
                return;
            }
        }
        Long l = event.LIZIZ;
        if (l != null && l.longValue() != 0) {
            if (!event.LIZLLL) {
                Conversation conversation = this.conversation;
                if (conversation != null && (localKV = conversation.getLocalKV("last_smart_assistant_recommend_id")) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(localKV);
                }
                if (Intrinsics.areEqual(longOrNull, event.LIZIZ)) {
                    return;
                }
            }
            Conversation conversation2 = this.conversation;
            if (conversation2 != null) {
                ConversationExtKt.LLLII(conversation2, "last_smart_assistant_recommend_id", String.valueOf(event.LIZIZ), true);
            }
        }
        if (!isInputPanelStatusValid()) {
            clearData();
        } else {
            setState(new ALambdaS918S0100000_34(event, 151));
            requestCheckPriority();
        }
    }

    public final void onClickSuggestMsg(SuggestMsg suggestMsg, Long l) {
        long jLongValue;
        String uid;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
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
        hide();
        IMUser toIMUser = getToIMUser();
        if (toIMUser != null && (uid = toIMUser.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C20459814uv.LIZIZ(suggestMsg, "quote", jLongValue, l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reportItemShow(SuggestMsg suggestMsg, Long l) {
        String uid;
        Long lValueOf;
        boolean z;
        String uid2;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        C1713360uZv c1713360uZv = SmartAssistantCombinedLogic.Companion;
        IMUser toIMUser = getToIMUser();
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        C1713140uZZ c1713140uZZ = (C1713140uZZ) getState();
        if (c1713140uZZ != null && c1713140uZZ.d) {
            z = true;
        } else {
            z = false;
        }
        c1713360uZv.getClass();
        C1713360uZv.LIZJ("suggest_msg", uid, lValueOf, z, suggestMsg, l);
        IMUser toIMUser2 = getToIMUser();
        if (toIMUser2 != null) {
            uid2 = toIMUser2.getUid();
        } else {
            uid2 = null;
        }
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII2 != null) {
            lValueOf2 = Long.valueOf(conversationLJII2.getConversationShortId());
        } else {
            lValueOf2 = null;
        }
        C1713370uZw.LJ(uid2, lValueOf2, suggestMsg, null, "reduce");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reportItemClick(SuggestMsg suggestMsg, Long l) {
        String uid;
        Long lValueOf;
        boolean z;
        String uid2;
        Long lValueOf2;
        boolean z2;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        C1713360uZv c1713360uZv = SmartAssistantCombinedLogic.Companion;
        IMUser toIMUser = getToIMUser();
        if (toIMUser != null) {
            uid = toIMUser.getUid();
        } else {
            uid = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        C1713140uZZ c1713140uZZ = (C1713140uZZ) getState();
        if (c1713140uZZ != null && c1713140uZZ.d) {
            z = true;
        } else {
            z = false;
        }
        c1713360uZv.getClass();
        C1713360uZv.LIZ("suggest_msg", uid, lValueOf, z, suggestMsg, l, null);
        IMUser toIMUser2 = getToIMUser();
        if (toIMUser2 != null) {
            uid2 = toIMUser2.getUid();
        } else {
            uid2 = null;
        }
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII2 != null) {
            lValueOf2 = Long.valueOf(conversationLJII2.getConversationShortId());
        } else {
            lValueOf2 = null;
        }
        C1713140uZZ c1713140uZZ2 = (C1713140uZZ) getState();
        if (c1713140uZZ2 != null && c1713140uZZ2.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1713370uZw.LIZJ("suggest_msg", uid2, lValueOf2, z2, suggestMsg, l, null, "reduce");
    }
}
