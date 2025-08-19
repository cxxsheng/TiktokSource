package com.ss.android.ugc.aweme.im.business.chat.feature.editmsg;

import X.C514580Jzx;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class MsgEditServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final DraftServiceManager e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void observerDataAfterBootFinish() {
        LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIIZILJ();
    }

    public final MessageEditManager LJIILLIIL() {
        return (MessageEditManager) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MsgEditServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MsgEditServiceLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LJIIZILJ() {
        MutableLiveData mutableLiveData;
        ((ChatRoomStateServiceLogic) this.d.getValue(this, g[1])).LJIILLIIL(new AObjectS171S0100000_34(this, 23));
        DraftServiceManager draftServiceManager = this.e;
        if (draftServiceManager != null && (mutableLiveData = draftServiceManager.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514580Jzx(new ALambdaS918S0100000_34(this, 196)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgEditServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ChatRoomStateServiceLogic.class, null);
        this.e = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 234));
    }
}
