package com.ss.android.ugc.aweme.im.business.chat.feature.stranger;

import X.C1710510uVK;
import X.C1720200ukx;
import X.C1723450uqC;
import X.C1847910y4w;
import X.InterfaceC1728110uxi;
import X.InterfaceC1851250yAK;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleStrangerApiServiceLogic extends RipsServiceLogic implements StrangerServiceApi {
    public static final /* synthetic */ KProperty<Object>[] i;
    public AObjectS171S0100000_34 c;
    public final SessionInfo d;
    public final ReadOnlyProperty e;
    public AObjectS171S0100000_34 f;
    public Conversation g;
    public final MutableLiveData<Boolean> h;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi
    public final /* bridge */ /* synthetic */ LiveData isStrangerHideAcb() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerServiceApi
    public final LiveData isStrangerHideChannel() {
        return this.h;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleStrangerApiServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        AObjectS171S0100000_34 aObjectS171S0100000_34 = this.c;
        if (aObjectS171S0100000_34 != null) {
            PlatformAbility.LIZIZ.getAwemeUser().LIZIZ(aObjectS171S0100000_34);
        }
    }

    public final void LJIILLIIL() {
        MutableLiveData<Boolean> mutableLiveData;
        IMUser singleChatFromUser;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.d.getConversationId());
        this.g = conversationLJII;
        SessionInfo sessionInfo = this.d;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && !C1847910y4w.LIZIZ(singleChatFromUser) && (conversationLJII == null || !ConversationExtKt.LLJJIJI(conversationLJII))) {
            singleChatFromUser.getFollowStatus();
        }
        boolean zLJIIZILJ = LJIIZILJ(this.d);
        MutableLiveData<Boolean> mutableLiveData2 = this.h;
        if ((mutableLiveData2 == null || !Intrinsics.areEqual(Boolean.valueOf(zLJIIZILJ), mutableLiveData2.getValue())) && (mutableLiveData = this.h) != null) {
            mutableLiveData.setValue(Boolean.valueOf(zLJIIZILJ));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        Conversation conversation;
        super.onCreate();
        if (C1720200ukx.LIZIZ) {
            InterfaceC1851250yAK awemeUser = PlatformAbility.LIZIZ.getAwemeUser();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            AObjectS171S0100000_34 aObjectS171S0100000_34 = new AObjectS171S0100000_34(this, 51);
            this.c = aObjectS171S0100000_34;
            awemeUser.LJIIIZ(lifecycleOwner, aObjectS171S0100000_34);
            Conversation conversation2 = this.g;
            if (conversation2 == null || conversation2.isTemp() || ((conversation = this.g) != null && conversation.isWaitingInfo())) {
                MutableLiveData<C1710510uVK> mutableLiveData = ((ConversationInfoServiceLogic) this.e.getValue(this, i[0])).h;
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
                AObjectS171S0100000_34 aObjectS171S0100000_342 = new AObjectS171S0100000_34(this, 50);
                this.f = aObjectS171S0100000_342;
                mutableLiveData.observe(lifecycleOwner2, aObjectS171S0100000_342);
            }
        }
    }

    public static boolean LJIIZILJ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        if (singleChatFromUser == null || C1847910y4w.LIZIZ(singleChatFromUser) || singleChatFromUser.getFollowStatus() == 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleStrangerApiServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.g = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.h = C1720200ukx.LIZIZ ? new MutableLiveData<>(Boolean.valueOf(LJIIZILJ(sessionInfo))) : null;
    }
}
