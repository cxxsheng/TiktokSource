package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.AbstractC2274651Dts;
import X.C0GP6;
import X.C0GPK;
import X.C0GU4;
import X.C0GWT;
import X.C2268221DjV;
import X.C419150GOw;
import X.C419160GOx;
import X.C421730GYu;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC419090GOq;
import X.InterfaceC419100GOr;
import X.InterfaceC419110GOs;
import X.InterfaceC420390GTq;
import X.InterfaceC680210QfQ;
import X.InterfaceC688480Qsl;
import android.app.Activity;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public final class AIProfilePortraitHomepageUIComponent extends UIStateComponent<InterfaceC419110GOs, C0GP6, C0GPK> implements InterfaceC419110GOs, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final LifecycleCoroutineScope l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12255m;
    public final Lazy n;
    public final Function0<C0GP6> o;
    public final Function0<C0GPK> p;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GP6> getDefaultStates() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GPK> getSceneActions() {
        return this.p;
    }

    public final Activity getActivity() {
        return (Activity) this.g.getValue(this, q[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f12255m.getValue().getClass();
    }

    public final InterfaceC420390GTq s0() {
        return (InterfaceC420390GTq) this.j.getValue(this, q[6]);
    }

    public final C419160GOx t0() {
        return (C419160GOx) this.f.getValue(this, q[2]);
    }

    public final InterfaceC419100GOr u0() {
        return (InterfaceC419100GOr) this.i.getValue(this, q[5]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        u0().Wq().observe(this, new C421730GYu(new ALambdaS893S0100000_9(this, 419)));
        u0().NQ0().observe(this, new C421730GYu(new ALambdaS893S0100000_9(this, 421)));
        u0().T3().observe(this, new C421730GYu(new ALambdaS893S0100000_9(this, 423)));
        u0().getRecordList().observe(this, new C421730GYu(new ALambdaS893S0100000_9(this, 425)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "aiProfilePortraitConfig", "getAiProfilePortraitConfig()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/model/AIProfilePortraitConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "aiProfilePortraitMob", "getAiProfilePortraitMob()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/model/AIProfilePortraitMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "activityDelegate", "getActivityDelegate()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "aiProfilePortraitRootApi", "getAiProfilePortraitRootApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/component/AIProfilePortraitRootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "aiProfilePortraitInspireApi", "getAiProfilePortraitInspireApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireLogicComponentApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AIProfilePortraitHomepageUIComponent.class, "aiProfilePortraitArchivesUIApi", "getAiProfilePortraitArchivesUIApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/component/AIProfilePortraitArchivesUIApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.InterfaceC419110GOs
    public final void LJJLIIIIJ(boolean z) throws Resources.NotFoundException {
        if (!this.b.isAdded((Scene) this.n.getValue())) {
            C2268221DjV.LIZ().LJJJJLI().updateInspireRepo((C0GWT) this.f12255m.getValue());
            this.b.add(this.c, (Scene) this.n.getValue(), "Homepage");
            BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new AIProfilePortraitHomepageUIComponent$mobEnterHomepage$1(this, null), 3, null).invokeOnCompletion(new ALambdaS893S0100000_9(this, 417));
        } else {
            C2268221DjV.LIZ().LJJJJLI().updateInspireRepo((C0GWT) this.f12255m.getValue());
            this.b.show((Scene) this.n.getValue());
        }
    }

    public AIProfilePortraitHomepageUIComponent(int i, ObjectContainer diContainer, C0GU4 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = i;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, C419150GOw.class);
        this.f = C680170QfM.LIZ(diContainer, C419160GOx.class);
        this.g = C680170QfM.LIZ(diContainer, Activity.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC419100GOr.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC420390GTq.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC419090GOq.class);
        this.l = LifecycleKt.getCoroutineScope(getLifecycle());
        this.f12255m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 154));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 155));
        this.o = new ALambdaS840S0100000_9(this, 153);
        this.p = new ALambdaS840S0100000_9(this, 164);
    }
}
