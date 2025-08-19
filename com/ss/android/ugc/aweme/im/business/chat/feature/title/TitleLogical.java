package com.ss.android.ugc.aweme.im.business.chat.feature.title;

import X.AbstractC1721230umc;
import X.C0UUS;
import X.C1721250ume;
import X.C1722330uoO;
import X.C1881430yx0;
import X.C1AK7;
import X.C558270LoE;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class TitleLogical extends NestedRipsLogic<C0UUS> implements SingleTitleLogicApi, TitleLogicApi, TitleController {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final MutableSharedFlow<C1721250ume> activeStatusEvent;
    public final MutableLiveData<C1721250ume> activeStatusEventLiveData;
    public final ReadOnlyProperty chatAvatarApi$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final MutableStateFlow<Boolean> customBackground;
    public final MutableSharedFlow<Boolean> markHideIncentiveEvent;
    public final SessionInfo sessionInfo;
    public final MutableStateFlow<AbstractC1721230umc> titleScene;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController
    public MutableSharedFlow<C1721250ume> getActiveStatusEvent() {
        return this.activeStatusEvent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController
    public MutableLiveData<C1721250ume> getActiveStatusEventLiveData() {
        return this.activeStatusEventLiveData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController
    public MutableStateFlow<Boolean> getCustomBackground() {
        return this.customBackground;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController
    public MutableSharedFlow<Boolean> getMarkHideIncentiveEvent() {
        return this.markHideIncentiveEvent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController
    public MutableStateFlow<AbstractC1721230umc> getTitleScene() {
        return this.titleScene;
    }

    private final ChatAvatarApi getChatAvatarApi() {
        return (ChatAvatarApi) this.chatAvatarApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.SingleTitleLogicApi
    public boolean getUserOnlineDotShow() {
        return getChatAvatarApi().isOnlineDotShowing();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogicApi
    public Long getShowLastActiveTime() {
        C1721250ume c1721250ume = (C1721250ume) CollectionsKt___CollectionsKt.firstOrNull((List) getActiveStatusEvent().getReplayCache());
        if (c1721250ume != null) {
            return c1721250ume.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        Long l;
        super.onResume();
        C1721250ume c1721250ume = (C1721250ume) CollectionsKt___CollectionsKt.firstOrNull((List) getActiveStatusEvent().getReplayCache());
        if (c1721250ume != null && (l = c1721250ume.LIZ) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                getActiveStatusEvent().tryEmit(new C1721250ume(Long.valueOf(jLongValue), false));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSetFullScreen() {
        /*
            r5 = this;
            kotlinx.coroutines.flow.MutableStateFlow r4 = r5.getTitleScene()
            kotlinx.coroutines.flow.MutableStateFlow r0 = r5.getTitleScene()
            java.lang.Object r1 = r0.getValue()
            X.0umc r1 = (X.AbstractC1721230umc) r1
            X.0umb r3 = new X.0umb
            boolean r0 = r1 instanceof X.C1721220umb
            if (r0 == 0) goto L27
            X.0umb r1 = (X.C1721220umb) r1
        L16:
            r2 = 0
            if (r1 == 0) goto L25
            boolean r1 = r1.LIZIZ
            r0 = 1
            if (r1 != r0) goto L25
        L1e:
            r3.<init>(r2, r0)
            r4.setValue(r3)
            return
        L25:
            r0 = 0
            goto L1e
        L27:
            r1 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogical.onSetFullScreen():void");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TitleLogical.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TitleLogical.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TitleLogical.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TitleLogical.class, "chatAvatarApi", "getChatAvatarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/component/ChatAvatarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        AbsUserInfoServiceLogic userInfoServiceLogic;
        C1AK7<IMUser> c1ak7LJIJ;
        LiveData<C558270LoE> chatBgChange;
        super.onCreate();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 54));
        }
        if (!this.sessionInfo.getFromHalfScreen() && (chatBgChange = getChatRoomRootUIApi().getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881430yx0(new ALambdaS918S0100000_34(this, 443)));
        }
        if (this.sessionInfo.isSingleChat() && (userInfoServiceLogic = getUserInfoServiceLogic()) != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 444), 55));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogicApi
    public void markHideIncentiveProgress(boolean z) {
        getMarkHideIncentiveEvent().tryEmit(Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.chatAvatarApi$delegate = getInjectionAware().LJIIIZ(this, ChatAvatarApi.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.titleScene = StateFlowKt.MutableStateFlow(getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene"));
        this.customBackground = StateFlowKt.MutableStateFlow(Boolean.valueOf(C1722330uoO.LIZ(Boolean.valueOf(sessionInfo.getFromHalfScreen()), sessionInfo.getConversationId())));
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        this.activeStatusEvent = SharedFlowKt.MutableSharedFlow(1, 1, bufferOverflow);
        this.activeStatusEventLiveData = new MutableLiveData<>();
        this.markHideIncentiveEvent = SharedFlowKt.MutableSharedFlow(1, 1, bufferOverflow);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.SingleTitleLogicApi
    public void updateTitleActiveStatus(Long l, boolean z) {
        getActiveStatusEvent().tryEmit(new C1721250ume(l, z));
        getActiveStatusEventLiveData().postValue(new C1721250ume(l, z));
    }
}
