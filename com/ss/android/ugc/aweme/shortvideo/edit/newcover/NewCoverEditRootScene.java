package com.ss.android.ugc.aweme.shortvideo.edit.newcover;

import X.AbstractActivityC765790TuA;
import X.AbstractC765770Tu8;
import X.AbstractC765870TuI;
import X.C0S1E;
import X.C0S1H;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680170QfM;
import X.C765800TuB;
import X.InterfaceC765860TuH;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.aweme.shortvideo.newcover.VideoPublishCoverEditData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class NewCoverEditRootScene extends AbstractC765870TuI {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public C0S1E g;
    public InterfaceC765860TuH h;
    public AbstractActivityC765790TuA i;
    public final Lazy j;
    public final Lazy k;

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0S1E c0s1e;
        C0S1H c0s1h;
        LifecycleRegistry lifecycleRegistry;
        AbstractActivityC765790TuA abstractActivityC765790TuA = this.i;
        Lifecycle lifecycle = null;
        if (abstractActivityC765790TuA != null) {
            lifecycle = abstractActivityC765790TuA.getLifecycle();
        }
        if ((lifecycle instanceof LifecycleRegistry) && (lifecycleRegistry = (LifecycleRegistry) lifecycle) != null) {
            lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
        }
        if (!((AbstractC765770Tu8) this.b.getValue(this, l[0])).LIZ() && (c0s1e = this.g) != null && (c0s1h = c0s1e.LJIJJ) != null) {
            c0s1h.LJIILL();
        }
        C0S1E c0s1e2 = this.g;
        if (c0s1e2 != null) {
            c0s1e2.LJ();
        }
        super.onDestroyView();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewCoverEditRootScene.class, "config", "getConfig()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/Config;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewCoverEditRootScene.class, "newCoverEditContext", "getNewCoverEditContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/NewCoverEditContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewCoverEditRootScene.class, "newCoverMob", "getNewCoverMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewCoverEditRootScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/newcover/ICoverEditData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(NewCoverEditRootScene.class, "params", "getParams()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCoverEditRootScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = C680170QfM.LIZ(this.a, AbstractC765770Tu8.class);
        this.c = C680170QfM.LIZ(this.a, C765800TuB.class);
        this.d = C680170QfM.LIZ(this.a, NewCoverMob.class);
        this.e = C680170QfM.LIZ(this.a, ICoverEditData.class);
        this.f = C680170QfM.LIZ(this.a, NCChooseEditActivityParams.class);
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(398));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 45));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        AbstractActivityC765790TuA abstractActivityC765790TuA;
        C0S1E c0s1eLIZ;
        C0S1E c0s1e;
        LifecycleRegistry lifecycleRegistry;
        AbstractActivityC765790TuA abstractActivityC765790TuA2;
        InterfaceC765860TuH interfaceC765860TuH;
        super.onCreate(bundle);
        C2317371Fga.LJ();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = l;
        this.h = C2268221DjV.LIZ().LJIIJJI().LJJIFFI(c680150QfK.getValue(this, kPropertyArr[3]) instanceof InfiniCoverEditData);
        Activity activity = getActivity();
        Lifecycle lifecycle = null;
        if (activity instanceof AbstractActivityC765790TuA) {
            abstractActivityC765790TuA = (AbstractActivityC765790TuA) activity;
        } else {
            abstractActivityC765790TuA = null;
        }
        this.i = abstractActivityC765790TuA;
        ICoverEditData iCoverEditData = (ICoverEditData) this.e.getValue(this, kPropertyArr[3]);
        if (iCoverEditData != null && (abstractActivityC765790TuA2 = this.i) != null) {
            if (iCoverEditData instanceof InfiniCoverEditData) {
                InfiniCoverEditData infiniCoverEditData = (InfiniCoverEditData) iCoverEditData;
                infiniCoverEditData.getCreationData().getCoverPublishModel().setFromReedit(infiniCoverEditData.isReeditAfterPublish());
                InterfaceC765860TuH interfaceC765860TuH2 = this.h;
                if (interfaceC765860TuH2 != null) {
                    interfaceC765860TuH2.LIZIZ(abstractActivityC765790TuA2, abstractActivityC765790TuA2, infiniCoverEditData.getCreationData(), ((NCChooseEditActivityParams) this.f.getValue(this, kPropertyArr[4])).getPackIndex());
                }
            } else if ((iCoverEditData instanceof VideoPublishCoverEditData) && (interfaceC765860TuH = this.h) != null) {
                interfaceC765860TuH.LJ(abstractActivityC765790TuA2, abstractActivityC765790TuA2, ((VideoPublishCoverEditData) iCoverEditData).getModel());
            }
        }
        InterfaceC765860TuH interfaceC765860TuH3 = this.h;
        if (interfaceC765860TuH3 != null) {
            c0s1eLIZ = interfaceC765860TuH3.LIZ();
        } else {
            c0s1eLIZ = null;
        }
        this.g = c0s1eLIZ;
        AbstractActivityC765790TuA abstractActivityC765790TuA3 = this.i;
        if (abstractActivityC765790TuA3 != null) {
            lifecycle = abstractActivityC765790TuA3.getLifecycle();
        }
        if ((lifecycle instanceof LifecycleRegistry) && (lifecycleRegistry = (LifecycleRegistry) lifecycle) != null) {
            lifecycleRegistry.markState(Lifecycle.State.STARTED);
        }
        AbstractActivityC765790TuA abstractActivityC765790TuA4 = this.i;
        if (abstractActivityC765790TuA4 != null && (c0s1e = this.g) != null) {
            c0s1e.LIZJ(abstractActivityC765790TuA4, abstractActivityC765790TuA4, new SurfaceView(abstractActivityC765790TuA4));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS902S0100000_18(this, 104), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS902S0100000_18(this, 105));
    }

    @Override // X.AbstractC765870TuI, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0132, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
