package com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus;

import X.C0K0S;
import X.C1729700v0H;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleOfflineNotificationServiceLogic extends OfflineNotificationServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final SingleSessionInfo d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        LJIIZILJ();
    }

    public final void LJIIZILJ() {
        String tempTitle;
        BaseOfflineNotificationManager baseOfflineNotificationManager = this.c;
        if (baseOfflineNotificationManager != null) {
            IMUser fromUser = this.d.getFromUser();
            if (fromUser == null || (tempTitle = C1729700v0H.LJJ(fromUser)) == null) {
                tempTitle = this.d.getTempTitle();
            }
            baseOfflineNotificationManager.LIZLLL = tempTitle;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleOfflineNotificationServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleOfflineNotificationServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void observerDataAfterBootFinish() {
        ReadOnlyProperty readOnlyProperty = this.e;
        KProperty<?>[] kPropertyArr = g;
        ((ConversationInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0S(new ALambdaS918S0100000_34(this, 378)));
        ((AbsUserInfoServiceLogic) this.f.getValue(this, kPropertyArr[1])).LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 41));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIIZILJ();
        ReadOnlyProperty readOnlyProperty = this.e;
        KProperty<?>[] kPropertyArr = g;
        ((ConversationInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0S(new ALambdaS918S0100000_34(this, 379)));
        ((AbsUserInfoServiceLogic) this.f.getValue(this, kPropertyArr[1])).LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 42));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleOfflineNotificationServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.d = (SingleSessionInfo) sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
    }
}
