package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1710510uVK;
import X.C1721000umF;
import X.C1721120umR;
import X.C1881440yx1;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.FunctionContainerApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatProfileLogical extends BasicRipsLogic<C1721120umR> implements ChatProfileApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1721000umF actionParam;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty functionContainer$delegate;

    public final C1721000umF getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState();
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FunctionContainerApi getFunctionContainer() {
        return (FunctionContainerApi) this.functionContainer$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void updateState() {
        postState(new ALambdaS918S0100000_34(this, 466));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatProfileLogical.class, "functionContainer", "getFunctionContainer()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/container/FunctionContainerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatProfileLogical.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void doLogicAfterFirstFrame() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        updateState();
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881440yx1(new ALambdaS918S0100000_34(this, 464)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        updateState();
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881440yx1(new ALambdaS918S0100000_34(this, 465)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileApi
    public void goChatProfile(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.actionParam.b.invoke(getInjectionAware().get(SessionInfo.class, null), enterMethod, getInjectionAware().get(Activity.class, null), Boolean.valueOf(getFunctionContainer().isCallShow()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatProfileLogical(InjectionAware injectionAware, C1721000umF actionParam) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(actionParam, "actionParam");
        this.actionParam = actionParam;
        this.functionContainer$delegate = getInjectionAware().LJIIIZ(this, FunctionContainerApi.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }
}
