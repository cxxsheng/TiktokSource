package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob;

import X.C098S;
import X.C0LTM;
import X.C0ME3;
import X.C0MEN;
import X.C0MEW;
import X.C1229610hzg;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1230080i0R;
import X.C1230330i0q;
import X.C1231650i2y;
import X.C1231890i3M;
import X.C1B63;
import X.C1B8J;
import X.C1B8N;
import X.C1BBI;
import X.C1BBR;
import X.C1BBY;
import X.C1BCK;
import X.C1BCM;
import X.C1BCP;
import X.C1BCR;
import X.C1BCY;
import X.C20294814Ml;
import X.C2204091B8a;
import X.C2204121B8d;
import X.C2204461B9l;
import X.C2204891BBc;
import X.C569010MDg;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$C2CardShowType;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.ClientShowV2Type;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.CardShowMobVM;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class MobComponent extends C1B8J implements C1BBY {
    public C1BCP f;
    public C1231650i2y i;
    public ActivityStack.OnAppBackGroundListener k;

    /* renamed from: m, reason: collision with root package name */
    public int f8811m;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 239));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 236));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 90));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, ReportExperiment.MASK_REPORT));
    public C1230080i0R g = new C1230080i0R(null, 3);
    public final C1BCR h = new C1BCR();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 238));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 237));

    @SettingsKey("fix_c2_exit_dual_scene_duration")
    /* loaded from: classes40.dex */
    public static final class FixC2ExitDualSceneDuration {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(254));
    }

    @Override // X.C1BBY
    public final C1BCP LIZJ() {
        return this.f;
    }

    @Override // X.C1BBY
    public final C20294814Ml LIZ() {
        return (C20294814Ml) this.j.getValue();
    }

    public final C2PreviewViewModel LJJIJ() {
        return (C2PreviewViewModel) this.c.getValue();
    }

    public final CardShowMobVM LJJIJIIJI() {
        return (CardShowMobVM) this.b.getValue();
    }

    public final C0MEN LJJIJIIJIL() {
        return (C0MEN) this.d.getValue();
    }

    @Override // X.C1BBY
    public final String getEventType() {
        return LJIILIIL().getScene().getValue();
    }

    @Override // X.C1B8J
    public final void LJJII() {
        LJJIJIIJI();
        if (!Intrinsics.areEqual(ActivityStack.getTopActivity(), LJIILIIL().getFragment().getActivity()) && Intrinsics.areEqual(LJJIJIIJIL().d.getValue(), Boolean.TRUE)) {
            LJJIJIIJI().Yk1();
        }
    }

    public MobComponent() {
        String str = null;
        this.f = new C1BCP(str, "click_xtab", str, 13);
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        Lifecycle lifecycle;
        EventBusWrapper.register(this);
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver((LifecycleObserver) this.l.getValue());
        }
        C1231650i2y c1231650i2y = this.i;
        if (c1231650i2y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobConfig");
            c1231650i2y = null;
        }
        if (c1231650i2y.d && this.k == null) {
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.1BCO
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() {
                    if (Intrinsics.areEqual(this.a.LJJIJIIJIL().d.getValue(), Boolean.TRUE)) {
                        MobComponent mobComponent = this.a;
                        mobComponent.g.LIZIZ = "background";
                        mobComponent.LJJIIJZLJL();
                        this.a.LJJIIZI(ClientShowV2Type.BACKGROUND);
                    }
                }

                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                    if (Intrinsics.areEqual(this.a.LJJIJIIJIL().d.getValue(), Boolean.TRUE)) {
                        this.a.h.LJFF = System.currentTimeMillis();
                        this.a.h.LJ = System.currentTimeMillis();
                    }
                }
            };
            this.k = onAppBackGroundListener;
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C0LTM.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 118));
    }

    public final void LJJIJL() {
        if (this.h.LJFF < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1BCR c1bcr = this.h;
        long j = jCurrentTimeMillis - c1bcr.LJFF;
        c1bcr.LJI = j;
        C1231650i2y c1231650i2y = this.i;
        if (c1231650i2y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobConfig");
            c1231650i2y = null;
        }
        if (!c1231650i2y.f) {
            return;
        }
        C1BBY pageMobInfo = C1BBR.LJI(LJIILIIL());
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        C1BBR.LIZIZ(eventMapBuilder, pageMobInfo);
        eventMapBuilder.appendParam("duration", j);
        eventMapBuilder.appendParam("is_dual", ProfileManager.VERSION);
        eventMapBuilder.appendParam("ignore_lancet", Boolean.TRUE);
        C1BBR.LIZLLL(eventMapBuilder, pageMobInfo);
        eventMapBuilder.appendParam(pageMobInfo.LIZ().LIZ(C2MobEventName.STAY_TIME, new C2204891BBc(j)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobStayTime", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;J)V", ProfileManager.VERSION);
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        Lifecycle lifecycle;
        EventBusWrapper.unregister(this);
        ActivityStack.removeAppBackGroundListener(this.k);
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver((LifecycleObserver) this.l.getValue());
        }
        this.k = null;
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = LJIILIIL().getScene().getValue();
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2VariableStore.LIZ.remove(eventType);
    }

    public final void LJJIIJZLJL() {
        long jCurrentTimeMillis;
        if (LJIILIIL().getArguments().LIZJ.LJ("exit_dual_scene", C1BBR.LJI(LJIILIIL()))) {
            return;
        }
        if (((Boolean) FixC2ExitDualSceneDuration.LIZ.getValue()).booleanValue()) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.h.LJ;
        } else {
            jCurrentTimeMillis = this.h.LJI;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZIZ(eventMapBuilderNewBuilder, C1BBR.LJI(LJIILIIL()));
        eventMapBuilderNewBuilder.appendParam("exit_method", this.g.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        C1BBR.LIZLLL(eventMapBuilderNewBuilder, C1BBR.LJI(LJIILIIL()));
        eventMapBuilderNewBuilder.appendParam(LIZ().LIZ(C2MobEventName.EXIT_DUAL_SCENE, null));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_dual_scene", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent", "c2MobExitDualScene", "()V", "0");
    }

    @Override // X.C1B8J
    public final void onResume() {
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        C1BCY c1bcy;
        String strLIZJ;
        if (Intrinsics.areEqual(LJJIJIIJIL().d.getValue(), Boolean.TRUE) && ((C2204121B8d) this.e.getValue()).LIZ == null) {
            CardShowMobVM cardShowMobVMLJJIJIIJI = LJJIJIIJI();
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            cardShowMobVMLJJIJIIJI.getClass();
            if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
                for (OIDisplayListener oIDisplayListener : listLJI) {
                    if ((oIDisplayListener instanceof C1BCY) && (c1bcy = (C1BCY) oIDisplayListener) != null && (strLIZJ = C1231890i3M.LIZJ(c1bcy.getAweme())) != null && strLIZJ.length() > 0 && !cardShowMobVMLJJIJIIJI.Zk1().contains(strLIZJ)) {
                        Aweme aweme = c1bcy.getAweme();
                        if (aweme != null) {
                            C1BCM.LJIJI(aweme, Constants$C2CardShowType.DETAIL_PAGE_RETURN.getType());
                        }
                        C1BCK.LJIIIZ(c1bcy);
                        cardShowMobVMLJJIJIIJI.Zk1().add(strLIZJ);
                    }
                    if ((oIDisplayListener instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) oIDisplayListener) != null) {
                        final C1BBI c1bbiLJFF = C1BBR.LJFF(c2FeedBaseViewHolder.h);
                        String strLIZJ2 = C1231890i3M.LIZJ(c1bbiLJFF.LIZ);
                        if (strLIZJ2 != null && strLIZJ2.length() > 0 && !cardShowMobVMLJJIJIIJI.Zk1().contains(strLIZJ2)) {
                            Aweme aweme2 = c1bbiLJFF.LIZ;
                            if (aweme2 != null) {
                                C1BCM.LJIJI(aweme2, Constants$C2CardShowType.DETAIL_PAGE_RETURN.getType());
                            }
                            final C2204461B9l c2204461B9l = (C2204461B9l) c2FeedBaseViewHolder.h.LJIJ().LJII(C2204461B9l.class);
                            C0ME3 c0me3LJIL = c2FeedBaseViewHolder.h.LJIL();
                            if (c0me3LJIL.getArguments().LIZJ.b) {
                                C1B8N.LIZ(c0me3LJIL, new Runnable() { // from class: X.1BCV
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MobEventsKt.LJIIIZ(c1bbiLJFF, c2204461B9l, true);
                                    }
                                });
                            } else {
                                MobEventsKt.LJIIIZ(c1bbiLJFF, c2204461B9l, true);
                            }
                            cardShowMobVMLJJIJIIJI.Zk1().add(strLIZJ2);
                        }
                    }
                }
            }
        }
    }

    public final void LJJIJIL() {
        List<C2ItemViewHolder> listLJI;
        C1BCY c1bcy;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        Aweme aweme;
        Aweme aweme2;
        boolean zBooleanValue;
        Boolean boolValueOf;
        Aweme aweme3;
        boolean zBooleanValue2;
        if (!LJIILIIL().getFragment().isAdded()) {
            return;
        }
        if ((this.f8811m == 1 && LJJIJIIJI().Zk1().size() > 0) || ((C2204121B8d) this.e.getValue()).LIZ != null) {
            return;
        }
        LJJIJIIJI().Yk1();
        CardShowMobVM cardShowMobVMLJJIJIIJI = LJJIJIIJI();
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        cardShowMobVMLJJIJIIJI.getClass();
        if (c1b63 == null || (listLJI = c1b63.LJI()) == null) {
            return;
        }
        for (OIDisplayListener oIDisplayListener : listLJI) {
            Boolean boolValueOf2 = null;
            if (oIDisplayListener instanceof C1BCY) {
                c1bcy = (C1BCY) oIDisplayListener;
            } else {
                c1bcy = null;
            }
            if (c1bcy != null) {
                Aweme aweme4 = c1bcy.getAweme();
                if (aweme4 != null) {
                    Boolean bool = (Boolean) aweme4.getOtherParam("IS_WAIT_FEED_CLIENT_SHOW");
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    boolValueOf = Boolean.valueOf(zBooleanValue2);
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZ(boolValueOf)) {
                    Aweme aweme5 = c1bcy.getAweme();
                    if (aweme5 != null) {
                        C1BCM.LJIJI(aweme5, Constants$C2CardShowType.RETURN_DUAL_SCENE.getType());
                    }
                } else {
                    Aweme aweme6 = c1bcy.getAweme();
                    if (aweme6 != null) {
                        C1BCM.LJJIIJZLJL(aweme6, false);
                    }
                }
                Aweme aweme7 = c1bcy.getAweme();
                if (aweme7 != null && !C1BCM.LJIILL(aweme7) && (aweme3 = c1bcy.getAweme()) != null && !C1BCM.LJIJ(aweme3)) {
                    C1BCK.LJIIIZ(c1bcy);
                }
            }
            if ((oIDisplayListener instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) oIDisplayListener) != null) {
                final C1BBI c1bbiLJFF = C1BBR.LJFF(c2FeedBaseViewHolder.h);
                Aweme aweme8 = c1bbiLJFF.LIZ;
                if (aweme8 != null) {
                    Boolean bool2 = (Boolean) aweme8.getOtherParam("IS_WAIT_FEED_CLIENT_SHOW");
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    boolValueOf2 = Boolean.valueOf(zBooleanValue);
                }
                if (C098S.LIZ(boolValueOf2)) {
                    Aweme aweme9 = c1bbiLJFF.LIZ;
                    if (aweme9 != null) {
                        C1BCM.LJIJI(aweme9, Constants$C2CardShowType.RETURN_DUAL_SCENE.getType());
                    }
                } else {
                    Aweme aweme10 = c1bbiLJFF.LIZ;
                    if (aweme10 != null) {
                        C1BCM.LJJIIJZLJL(aweme10, false);
                    }
                }
                final C2204461B9l c2204461B9l = (C2204461B9l) c2FeedBaseViewHolder.h.LJIJ().LJII(C2204461B9l.class);
                Aweme aweme11 = c1bbiLJFF.LIZ;
                if ((aweme11 != null && !C1BCM.LJIILL(aweme11) && (aweme2 = c1bbiLJFF.LIZ) != null && !C1BCM.LJIJ(aweme2)) || ((aweme = c1bbiLJFF.LIZ) != null && aweme.isC2RecallCard)) {
                    C0ME3 c0me3LJIL = c2FeedBaseViewHolder.h.LJIL();
                    if (c0me3LJIL.getArguments().LIZJ.b) {
                        C1B8N.LIZ(c0me3LJIL, new Runnable() { // from class: X.1BCU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                MobEventsKt.LJIIIZ(c1bbiLJFF, c2204461B9l, true);
                            }
                        });
                    } else {
                        MobEventsKt.LJIIIZ(c1bbiLJFF, c2204461B9l, true);
                    }
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.i = arguments.LIZJ;
        LJIILIIL().LIZLLL(this.g);
    }

    public final void LJJIIZI(ClientShowV2Type showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        CardShowMobVM cardShowMobVMLJJIJIIJI = LJJIJIIJI();
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        cardShowMobVMLJJIJIIJI.getClass();
        CardShowMobVM.bl1(c1b63, showType);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1BCR c1bcr = this.h;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1bcr.LIZ) {
            c1bcr.LIZIZ = jCurrentTimeMillis;
        }
        this.h.LJ = System.currentTimeMillis();
    }

    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229680hzn.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 113));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 114));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C2204091B8a.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 115));
        LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 116));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C569010MDg.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 88));
        int i = C0MEW.LIZ[LJIILIIL().getScene().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            C0ME3 c0me3LJIILIIL5 = LJIILIIL();
            c0me3LJIILIIL5.WE0(Reflection.getOrCreateKotlinClass(C1230330i0q.class), c0me3LJIILIIL5.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 117));
        }
        C0ME3 c0me3LJIILIIL6 = LJIILIIL();
        c0me3LJIILIIL6.WE0(Reflection.getOrCreateKotlinClass(C1229610hzg.class), c0me3LJIILIIL6.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 112));
    }
}
