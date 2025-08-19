package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1748360vUN;
import X.C20548015Lv;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveCommonApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideLocalSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleWidgetGuideDialogServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final SingleSessionInfo c;
    public final C20548015Lv d;
    public final ReadOnlyProperty e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleWidgetGuideDialogServiceLogic.class, "interactiveCommonApi", "getInteractiveCommonApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/fullscreenemoji/InteractiveCommonApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        InteractiveCommonApi interactiveCommonApi;
        LiveData<Boolean> interactiveAnimStatusLiveData;
        super.onCreate();
        if (ABIMWidgetContinuesChat.LIZLLL && !((C1748360vUN) IMContinuesChatPushGuideLocalSetting.LIZIZ.getValue()).LJFF() && (interactiveCommonApi = (InteractiveCommonApi) this.e.getValue(this, f[0])) != null && (interactiveAnimStatusLiveData = interactiveCommonApi.getInteractiveAnimStatusLiveData()) != null) {
            IMExtKt.LJIIJ(interactiveAnimStatusLiveData, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 106));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleWidgetGuideDialogServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.c = (SingleSessionInfo) sessionInfo;
        this.d = new C20548015Lv();
        this.e = getInjectionAware().LJI(this, InteractiveCommonApi.class, null);
    }
}
