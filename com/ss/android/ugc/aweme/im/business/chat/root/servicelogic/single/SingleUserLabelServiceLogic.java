package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single;

import X.C0K1C;
import X.InterfaceC1728110uxi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.UserLabelInfoViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleUserLabelServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] j;
    public UserLabelInfoViewModel c;
    public final ReadOnlyProperty d;
    public boolean e;
    public Observer<IMUser> f;
    public Observer<Message> g;
    public Observer<String> h;
    public Observer<Boolean> i;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleUserLabelServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        super.onCreate();
        this.c = (UserLabelInfoViewModel) ViewModelProviders.of((Fragment) getInjectionAware().get(Fragment.class, null)).get(UserLabelInfoViewModel.class);
        AbsUserInfoServiceLogic absUserInfoServiceLogic = (AbsUserInfoServiceLogic) this.d.getValue(this, j[0]);
        if (absUserInfoServiceLogic != null && (mutableLiveDataLJIIZILJ = absUserInfoServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1C(new ALambdaS918S0100000_34(this, 686)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleUserLabelServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.d = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
    }

    public final void LJIILLIIL(Observer<Boolean> observer) {
        UserLabelInfoViewModel userLabelInfoViewModel;
        LiveData liveData;
        this.i = observer;
        if (this.e && observer != null && (userLabelInfoViewModel = this.c) != null && (liveData = (LiveData) userLabelInfoViewModel.c.getValue()) != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Observer<Boolean> observer2 = this.i;
            Intrinsics.checkNotNull(observer2);
            liveData.observe(lifecycleOwner, observer2);
        }
    }

    public final void LJIIZILJ(Observer<Message> observer) {
        UserLabelInfoViewModel userLabelInfoViewModel;
        MutableLiveData<Message> mutableLiveData;
        this.g = observer;
        if (this.e && observer != null && (userLabelInfoViewModel = this.c) != null && (mutableLiveData = userLabelInfoViewModel.d) != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Observer<Message> observer2 = this.g;
            Intrinsics.checkNotNull(observer2);
            mutableLiveData.observe(lifecycleOwner, observer2);
        }
    }

    public final void LJIJ(Observer<String> observer) {
        UserLabelInfoViewModel userLabelInfoViewModel;
        LiveData liveData;
        this.h = observer;
        if (this.e && observer != null && (userLabelInfoViewModel = this.c) != null && (liveData = (LiveData) userLabelInfoViewModel.a.getValue()) != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Observer<String> observer2 = this.h;
            Intrinsics.checkNotNull(observer2);
            liveData.observe(lifecycleOwner, observer2);
        }
    }

    public final void LJIJI(Observer<IMUser> observer) {
        UserLabelInfoViewModel userLabelInfoViewModel;
        LiveData liveData;
        this.f = observer;
        if (this.e && observer != null && (userLabelInfoViewModel = this.c) != null && (liveData = (LiveData) userLabelInfoViewModel.b.getValue()) != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Observer<IMUser> observer2 = this.f;
            Intrinsics.checkNotNull(observer2);
            liveData.observe(lifecycleOwner, observer2);
        }
    }
}
