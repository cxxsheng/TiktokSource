package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1730130v0y;
import X.C1AK7;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ConversationTopBannerConf;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ChatRoomTopBannerServiceLogic extends RipsServiceLogic {
    public static final C1730130v0y g;
    public static final /* synthetic */ KProperty<Object>[] h;
    public static final String i;
    public static final String j;
    public final ReadOnlyProperty c;
    public final SessionInfo d;
    public boolean e;
    public final MutableLiveData<List<ConversationTopBannerConf>> f;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0v0y] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatRoomTopBannerServiceLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
        g = new Object() { // from class: X.0v0y
        };
        i = "mate_apply";
        j = "mate_audit";
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        C1AK7<IMUser> c1ak7LJIJ;
        super.onCreate();
        AbsUserInfoServiceLogic absUserInfoServiceLogic = (AbsUserInfoServiceLogic) this.c.getValue(this, h[0]);
        if (absUserInfoServiceLogic != null && (c1ak7LJIJ = absUserInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 666), 96));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomTopBannerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = new MutableLiveData<>();
    }
}
