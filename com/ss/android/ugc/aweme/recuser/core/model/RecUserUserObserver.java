package com.ss.android.ugc.aweme.recuser.core.model;

import X.C08CP;
import X.C08CQ;
import X.C1381970lxQ;
import X.C19311410a5;
import X.C19357610hX;
import X.C556160Lkp;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class RecUserUserObserver implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Function1<String, List<User>> b;
    public final Function1<String, Unit> c;
    public final Function1<List<String>, Unit> d;
    public final Function0<Unit> e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Lazy k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onCreate() {
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener((C1381970lxQ) this.k.getValue());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener((C1381970lxQ) this.k.getValue());
    }

    public final void LIZ() {
        LifecycleOwner lifecycleOwner;
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner3 = this.a;
        if (lifecycleOwner3 != null && (lifecycle = lifecycleOwner3.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS913S0100000_29(this, 482));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJJI(c08cqLIZ, new AObjectS166S0100000_29(this, 198));
        iUserService.LJJJ(c08cqLIZ, new AObjectS166S0100000_29(this, CameraPositionSearchWaitTime.DEFAULT));
        iUserService.LJJIIJ(c08cqLIZ, new AObjectS166S0100000_29(this, 203));
        iUserService.LJIJI(c08cqLIZ, new AObjectS166S0100000_29(this, 204));
        iUserService.LJJIZ(c08cqLIZ, new AObjectS166S0100000_29(this, 202));
        iUserService.LJJJJZ(c08cqLIZ, new AObjectS166S0100000_29(this, 199));
        if (this.h && (lifecycleOwner2 = this.a) != null) {
            EventBusWrapper.safeRegisterOnCreate(this, lifecycleOwner2);
        }
        if (this.i && (lifecycleOwner = this.a) != null) {
            EventBusWrapper.safeRegisterOnCreate(this, lifecycleOwner);
        }
        iUserService.LJIIZILJ(c08cqLIZ, new AObjectS166S0100000_29(this, 201));
    }

    @Subscribe
    public final void onDislikeFollowUnMateEvent(C19357610hX event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        Function1<String, Unit> function1 = this.c;
        User user = event.LIZ;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        function1.invoke(uid);
    }

    @Subscribe
    public final void onApplyMateEvent(ApplyMateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function1<List<String>, Unit> function1 = this.d;
        List<C19311410a5> listLIZ = event.LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            String strLIZLLL = ((C19311410a5) it.next()).LIZLLL();
            if (strLIZLLL != null) {
                arrayList.add(strLIZLLL);
            }
        }
        function1.invoke(arrayList);
    }

    public RecUserUserObserver(LifecycleOwner lifecycleOwner, Function1 targetUserFinder, Function1 onRemoveItemBlock, Function1 batchRemove, Function0 removeAllBlock, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        z3 = (i & 128) != 0 ? false : z3;
        z4 = (i & 256) != 0 ? false : z4;
        z5 = (i & 512) != 0 ? false : z5;
        Intrinsics.checkNotNullParameter(targetUserFinder, "targetUserFinder");
        Intrinsics.checkNotNullParameter(onRemoveItemBlock, "onRemoveItemBlock");
        Intrinsics.checkNotNullParameter(batchRemove, "batchRemove");
        Intrinsics.checkNotNullParameter(removeAllBlock, "removeAllBlock");
        this.a = lifecycleOwner;
        this.b = targetUserFinder;
        this.c = onRemoveItemBlock;
        this.d = batchRemove;
        this.e = removeAllBlock;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 633));
    }
}
