package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1856120yIB;
import X.C20553215Nv;
import X.C928630aAE;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class SingleObserveUserUpdateServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final SessionInfo c;
    public final SingleSessionInfo d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleObserveUserUpdateServiceLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleObserveUserUpdateServiceLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleObserveUserUpdateServiceLogic.class, "followBarApi", "getFollowBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/follow/FollowTopBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LJIILLIIL() {
        IMUser fromUser = this.d.getFromUser();
        if (fromUser != null && fromUser.getFollowStatus() == 2) {
            return;
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.c.getChatType()))) {
            ((InputDrawerApi) this.f.getValue(this, h[1])).checkAudioForbidden();
        } else {
            ((InputApi) this.e.getValue(this, h[0])).refreshIfNeed();
        }
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public final void onUserFollowEvent(C1856120yIB c1856120yIB) {
        if (c1856120yIB != null) {
            LJIILLIIL();
            if (this.d.isSingleChat()) {
                C20553215Nv.LIZIZ.LJJIJLIJ(this.d.getConversationId(), new ALambdaS918S0100000_34(this, 673));
            }
            ((FollowTopBarApi) this.g.getValue(this, h[2])).refreshFollowBar();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleObserveUserUpdateServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.d = (SingleSessionInfo) sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.f = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.g = getInjectionAware().LJIIIZ(this, FollowTopBarApi.class, null);
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public final void onUserFollowEvent(C928630aAE c928630aAE) {
        Object obj;
        if (c928630aAE != null && (obj = c928630aAE.LIZIZ) != null && (obj instanceof User)) {
            String uid = ((User) obj).getUid();
            IMUser fromUser = this.d.getFromUser();
            String uid2 = null;
            if (fromUser != null) {
                uid2 = fromUser.getUid();
            }
            if (Intrinsics.areEqual(uid, uid2)) {
                LJIILLIIL();
                if (this.d.isSingleChat()) {
                    C20553215Nv.LIZIZ.LJJIJLIJ(this.d.getConversationId(), new ALambdaS918S0100000_34(this, 673));
                }
            }
        }
    }
}
