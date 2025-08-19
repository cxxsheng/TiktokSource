package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.localmsg;

import X.C09DI;
import X.C0K08;
import X.C0K49;
import X.C1710500uVJ;
import X.C1716270uec;
import X.C1725600utf;
import X.C1725640utj;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperSingleChat;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupLocalMessageLogic extends LocalMessageLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatBusinessServiceLogic$delegate;
    public final ReadOnlyProperty conversationQueryServiceLogic$delegate;
    public final ReadOnlyProperty groupMemberServiceLogic$delegate;
    public final Lazy initHelper$delegate;
    public final C1725600utf initHelperGroupChat;

    private final ChatBusinessServiceLogic getChatBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.chatBusinessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final GroupConversationQueryServiceLogic getConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.conversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final GroupMemberServiceLogic getGroupMemberServiceLogic() {
        return (GroupMemberServiceLogic) this.groupMemberServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic
    public LocalMessageMangerInitHelperSingleChat getInitHelper() {
        return (LocalMessageMangerInitHelperSingleChat) this.initHelper$delegate.getValue();
    }

    public final void onGetInfoResponse() {
        C1725600utf c1725600utf = this.initHelperGroupChat;
        if (!c1725600utf.LJIIIIZZ) {
            c1725600utf.LJIIIIZZ = true;
            c1725600utf.LIZIZ();
        }
    }

    public final void onUserActiveStatusFetched() {
        C1725600utf c1725600utf = this.initHelperGroupChat;
        if (!c1725600utf.LJIIJ) {
            c1725600utf.LJIIJ = true;
            c1725600utf.LIZIZ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupLocalMessageLogic.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupLocalMessageLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupLocalMessageLogic.class, "groupMemberServiceLogic", "getGroupMemberServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupMemberServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<InfoOtherResponse> mutableLiveData2;
        MutableLiveData<C1710500uVJ> mutableLiveData3;
        super.onCreate();
        setSubscribe(Observable.combineLatest(getHelperReady(), getChildrenReady(), new C0K49(AFLambdaS432S0000000_19.get$arr$(13))).filter(new C1725640utj(AFLambdaS392S0000000_34.get$arr$(66))).take(1L).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 241), 34)));
        GroupConversationQueryServiceLogic conversationQueryServiceLogic = getConversationQueryServiceLogic();
        if (conversationQueryServiceLogic != null && (mutableLiveData3 = conversationQueryServiceLogic.d) != null) {
            mutableLiveData3.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K08(new ALambdaS918S0100000_34(this, 242)));
        }
        ChatBusinessServiceLogic chatBusinessServiceLogic = getChatBusinessServiceLogic();
        if (chatBusinessServiceLogic != null && (mutableLiveData2 = chatBusinessServiceLogic.c) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K08(new ALambdaS918S0100000_34(this, 243)));
        }
        GroupMemberServiceLogic groupMemberServiceLogic = getGroupMemberServiceLogic();
        if (groupMemberServiceLogic != null && (mutableLiveData = groupMemberServiceLogic.g) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K08(new ALambdaS918S0100000_34(this, 244)));
        }
    }

    public final void onSuccess(Conversation conversation) {
        C1725600utf c1725600utf = this.initHelperGroupChat;
        if (!c1725600utf.LJIIIZ) {
            c1725600utf.LJIIIZ = true;
            c1725600utf.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupLocalMessageLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.chatBusinessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.groupMemberServiceLogic$delegate = getInjectionAware().LJI(this, GroupMemberServiceLogic.class, null);
        this.initHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 261));
        LocalMessageMangerInitHelperSingleChat initHelper = getInitHelper();
        Intrinsics.checkNotNull(initHelper, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperGroupChat");
        this.initHelperGroupChat = (C1725600utf) initHelper;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            Disposable subscribe = getSubscribe();
            if (subscribe != null) {
                subscribe.dispose();
                return;
            }
            return;
        }
        setSubscribe(Observable.combineLatest(getHelperReady(), getChildrenReady(), new C0K49(AFLambdaS432S0000000_19.get$arr$(14))).filter(new C1725640utj(AFLambdaS392S0000000_34.get$arr$(67))).take(1L).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 245), 34)));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic
    public C09DI getLocalCardRequestParams(Context context, Conversation conversation, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return new C1716270uec(getResponse(), conversation, context, sessionInfo);
    }
}
