package com.ss.android.ugc.aweme.specact.mesentra;

import X.C1140990fgk;
import X.C1149970fvE;
import X.C1259590im2;
import X.C1ATV;
import X.C1ATZ;
import X.C1FOJ;
import X.C2184131ATg;
import X.C2184141ATh;
import X.C2184181ATl;
import X.C651002Zd;
import X.InterfaceC1140980fgj;
import X.InterfaceC20638115ia;
import X.InterfaceC2184161ATj;
import X.RunnableC2184091ATc;
import X.RunnableC2184151ATi;
import Y.ACallableS432S0100000_46;
import Y.AOSubscribeS29S1000000_6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.RedPointOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.specact.experiment.FestivalCodeOptimize;
import com.ss.android.ugc.aweme.specact.legacy.ISpecActService;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MessageEntranceManager implements ISpecActService {
    public static volatile C2184181ATl LJIILIIL;
    public InterfaceC20638115ia LIZ;
    public volatile C1ATV LIZIZ;
    public View LIZJ;
    public volatile C2184181ATl[] LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public InterfaceC2184161ATj LJIIIIZZ;
    public C2184131ATg LJIIIZ;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(548));
    public final C2184141ATh LJIIJ = new C1ATZ() { // from class: X.1ATh
        @Override // X.C1ATZ
        public final void LIZJ() {
            if (!this.LIZ.LJI) {
                this.LIZ.getClass();
            }
            this.LIZ.LJI = true;
        }

        @Override // X.C1ATZ
        public final void LIZ() {
            if (this.LIZ.LJFF) {
                View view = this.LIZ.LIZJ;
                if (view != null) {
                    C1149970fvE.LJIIIIZZ(view);
                }
                this.LIZ.LJFF = false;
            }
            this.LIZ.LJI = false;
            this.LIZ.getClass();
            this.LIZ.getClass();
            MessageEntranceManager.LJIIZILJ(150);
        }

        @Override // X.C1ATZ
        public final void LIZIZ() {
            this.LIZ.getClass();
            MessageEntranceManager.LJIIZILJ(50);
            if (!this.LIZ.LJFF) {
                View view = this.LIZ.LIZJ;
                if (view != null) {
                    C1149970fvE.LJ(view);
                }
                this.LIZ.LJFF = true;
            }
            this.LIZ.LJI = false;
            this.LIZ.getClass();
        }
    };
    public final RunnableC2184151ATi LJIIJJI = new Runnable() { // from class: X.1ATi
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC20638115ia interfaceC20638115ia = this.a.LIZ;
            if (interfaceC20638115ia != null) {
                interfaceC20638115ia.LIZJ();
            }
        }
    };
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 981));

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final boolean LIZLLL(FragmentActivity fragmentActivity, Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJII(InterfaceC1140980fgj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final C1FOJ LJIIIIZZ(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIIZ(C1140990fgk[] c1140990fgkArr) {
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIJ(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LIZIZ() {
        View view = this.LIZJ;
        if (view != null) {
            C1149970fvE.LJIIIIZZ(view);
        }
        InterfaceC20638115ia interfaceC20638115ia = this.LIZ;
        if (interfaceC20638115ia != null) {
            interfaceC20638115ia.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIILIIL() {
        InterfaceC20638115ia interfaceC20638115ia;
        if (LJIJJLI() && (interfaceC20638115ia = this.LIZ) != null) {
            interfaceC20638115ia.LJI();
        }
    }

    public final void LJJ() {
        if (FestivalCodeOptimize.LIZ()) {
            Task.callInBackground(new ACallableS432S0100000_46(this, 3));
        } else {
            RedPointOptExperiment.LIZIZ(new Runnable() { // from class: X.1ATe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zLJIJJLI = this.a.LJIJJLI();
                    InterfaceC20638115ia interfaceC20638115ia = this.a.LIZ;
                    if (interfaceC20638115ia != null) {
                        interfaceC20638115ia.setPullExtendEnabled(zLJIJJLI);
                    }
                    InterfaceC2184161ATj interfaceC2184161ATj = this.a.LJIIIIZZ;
                    if (interfaceC2184161ATj != null) {
                        interfaceC2184161ATj.LIZIZ(zLJIJJLI);
                    }
                    if (zLJIJJLI) {
                        this.a.LJJI();
                    }
                }
            });
        }
    }

    public static boolean LJIILL() {
        Long lValueOf;
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        C2184181ATl c2184181ATl = LJIILIIL;
        Long lValueOf2 = null;
        if (c2184181ATl != null) {
            lValueOf = Long.valueOf(c2184181ATl.LJII());
        } else {
            lValueOf = null;
        }
        C2184181ATl c2184181ATl2 = LJIILIIL;
        if (c2184181ATl2 != null) {
            lValueOf2 = Long.valueOf(c2184181ATl2.LIZLLL());
        }
        return iSpecActUtilLIZIZ.LIZ(lValueOf, lValueOf2, "消息页入口");
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LIZ() {
        IMLog.i("ImLog_Perf", "MessageEntranceManager preload start");
        this.LJII.getValue().hashCode();
        this.LJIIL.getValue().hashCode();
        this.LIZIZ = LJIILLIIL();
        IMLog.i("ImLog_Perf", "MessageEntranceManager preload end");
    }

    public final C1ATV LJIILLIIL() {
        C2184181ATl c2184181ATl = LJIILIIL;
        if (c2184181ATl != null && C1149970fvE.LJFF(c2184181ATl.LIZ(), c2184181ATl.LJFF(), c2184181ATl.LIZIZ(), c2184181ATl.LJIIIZ())) {
            C1ATV c1atv = new C1ATV(c2184181ATl);
            C2184141ATh listener = this.LJIIJ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c1atv.w).add(listener);
            return c1atv;
        }
        return null;
    }

    public final boolean LJIJJLI() {
        String strLJFF;
        if (!LJIILL()) {
            return false;
        }
        String[] strArr = new String[2];
        C2184181ATl c2184181ATl = LJIILIIL;
        String strLJ = null;
        if (c2184181ATl != null) {
            strLJFF = c2184181ATl.LJFF();
        } else {
            strLJFF = null;
        }
        strArr[0] = strLJFF;
        C2184181ATl c2184181ATl2 = LJIILIIL;
        if (c2184181ATl2 != null) {
            strLJ = c2184181ATl2.LJ();
        }
        strArr[1] = strLJ;
        if (!C1149970fvE.LJFF(strArr) || !this.LJ) {
            return false;
        }
        return true;
    }

    public final void LJIL() {
        String strLIZ;
        if (FestivalCodeOptimize.LIZ()) {
            Task.callInBackground(new ACallableS432S0100000_46(this, 2));
            return;
        }
        if (!LJIJJ(LJIILIIL)) {
            return;
        }
        InterfaceC20638115ia interfaceC20638115ia = this.LIZ;
        if (interfaceC20638115ia != null) {
            interfaceC20638115ia.LJFF();
        }
        C2184181ATl c2184181ATl = LJIILIIL;
        if (c2184181ATl != null) {
            strLIZ = c2184181ATl.LIZ();
        } else {
            strLIZ = null;
        }
        LJIJI(strLIZ);
    }

    public final void LJJI() {
        C1ATV c1atv;
        ViewGroup.LayoutParams layoutParams;
        if (MessageEntranceAbManager.LIZ() == 3 && !LJIJJ(LJIILIIL) && (c1atv = this.LIZIZ) != null) {
            String text = (String) MessageEntranceGuideWordsSettings.LIZ.getValue();
            Intrinsics.checkNotNullParameter(text, "text");
            if (!c1atv.f4576m) {
                View view = c1atv.l;
                if ((view != null && view.getVisibility() == 0) || text.length() <= 0) {
                    return;
                }
                View view2 = c1atv.k;
                Context context = null;
                if (view2 != null) {
                    layoutParams = view2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    View view3 = c1atv.k;
                    if (view3 != null) {
                        context = view3.getContext();
                    }
                    layoutParams2.topMargin = (int) UIUtils.dip2Px(context, 8.0f);
                    View view4 = c1atv.k;
                    if (view4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                    }
                }
                View view5 = c1atv.l;
                if (!(view5 instanceof TextView)) {
                    return;
                }
                TextView textView = (TextView) view5;
                textView.setText(text);
                textView.setVisibility(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LIZJ(LifecycleOwner mainPageFragment) {
        Intrinsics.checkNotNullParameter(mainPageFragment, "mainPageFragment");
        mainPageFragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1ATf
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                MessageEntranceManager messageEntranceManager = this.a;
                messageEntranceManager.LIZ = null;
                C1ATV c1atv = messageEntranceManager.LIZIZ;
                if (c1atv != null) {
                    c1atv.g = null;
                }
                messageEntranceManager.LIZJ = null;
                messageEntranceManager.LIZIZ = null;
                messageEntranceManager.LJIIIIZZ = null;
                C2184131ATg c2184131ATg = messageEntranceManager.LJIIIZ;
                if (c2184131ATg != null) {
                    c2184131ATg.LIZ();
                }
                messageEntranceManager.LJIIIZ = null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJ(PullExtendLayout pullExtendLayout) {
        Intrinsics.checkNotNullParameter(pullExtendLayout, "pullExtendLayout");
        this.LIZ = pullExtendLayout;
        if (LJIILIIL != null) {
            RedPointOptExperiment.LIZIZ(new RunnableC2184091ATc(this));
            LJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJFF(View mainBottomTab) {
        C1ATV c1atv;
        Intrinsics.checkNotNullParameter(mainBottomTab, "mainBottomTab");
        this.LIZJ = mainBottomTab;
        if (this.LIZIZ != null && (c1atv = this.LIZIZ) != null) {
            c1atv.g = mainBottomTab;
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJI(C2184181ATl[] c2184181ATlArr) {
        this.LIZLLL = c2184181ATlArr;
        if (LJIILIIL != null) {
            RedPointOptExperiment.LIZIZ(new RunnableC2184091ATc(this));
            LJJ();
        }
        CrashlyticsWrapper.log("festival_message", "injectLatestActivitySetting");
        LJIILJJIL(this, true, null, 2);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIJJI(LifecycleOwner messageFragment) {
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        messageFragment.getLifecycle().addObserver((LifecycleObserver) this.LJIIL.getValue());
    }

    public final boolean LJIJJ(C2184181ATl c2184181ATl) {
        if (!LJIILL() || c2184181ATl == null || c2184181ATl.LIZ() == null || c2184181ATl.LIZJ()) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(((Keva) this.LJII.getValue()).getStringArray("mes_entra_guide_showed_id_list", new String[0]), "getStringArray(...)");
        return !ArraysKt___ArraysKt.contains(r1, c2184181ATl.LIZ());
    }

    public static void LJIIZILJ(int i) {
        Unit unit;
        try {
            C2184181ATl c2184181ATl = LJIILIIL;
            if (c2184181ATl != null) {
                if (StringUtilsKt.isNonNullOrEmpty(c2184181ATl.LJIIJ())) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(c2184181ATl.LJII())));
                    C1259590im2.LIZJ(c2184181ATl.LJIIJ(), BusinessTokenType.SPEC_MSG, i, jsonObject);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.mes4.mes25", "rslatok", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIL(InterfaceC2184161ATj messageTabView) {
        InterfaceC2184161ATj interfaceC2184161ATj;
        Intrinsics.checkNotNullParameter(messageTabView, "messageTabView");
        this.LJIIIIZZ = messageTabView;
        messageTabView.LJ(this.LJIIJJI);
        if (MessageEntranceAbManager.LIZ() != 2 && MessageEntranceAbManager.LIZ() != 4) {
            if (MessageEntranceAbManager.LIZ() == 5 && (interfaceC2184161ATj = this.LJIIIIZZ) != null) {
                interfaceC2184161ATj.LIZLLL();
            }
        } else {
            InterfaceC2184161ATj interfaceC2184161ATj2 = this.LJIIIIZZ;
            if (interfaceC2184161ATj2 != null) {
                interfaceC2184161ATj2.LIZ();
            }
        }
        boolean zLJIJJLI = LJIJJLI();
        InterfaceC2184161ATj interfaceC2184161ATj3 = this.LJIIIIZZ;
        if (interfaceC2184161ATj3 != null) {
            interfaceC2184161ATj3.LIZIZ(zLJIJJLI);
        }
        if (zLJIJJLI) {
            LJJI();
        }
    }

    public final void LJIJI(String str) {
        if (str == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_type", "first");
        eventMapBuilderNewBuilder.appendParam("activity_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("entrance_from_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager", "com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager", "setCurrentActivityGuideShowed", "(Ljava/lang/String;)V", "0");
        String[] stringArray = ((Keva) this.LJII.getValue()).getStringArray("mes_entra_guide_showed_id_list", new String[0]);
        Intrinsics.checkNotNull(stringArray);
        if (!ArraysKt___ArraysKt.contains(stringArray, str)) {
            ArrayList arrayList = new ArrayList();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
            arrayList.add(str);
            ((Keva) this.LJII.getValue()).storeStringArray("mes_entra_guide_showed_id_list", (String[]) arrayList.toArray(new String[0]));
        }
    }

    public final void LJIJ(C2184181ATl c2184181ATl, Function0<Unit> function0) {
        String strLJFF;
        LJIILIIL = c2184181ATl;
        this.LJ = false;
        if (c2184181ATl == null) {
            CrashlyticsWrapper.log("festival_message", "current massage config is null");
            LJJ();
            return;
        }
        String strLJ = c2184181ATl.LJ();
        if ((strLJ == null || strLJ.length() == 0) && ((strLJFF = c2184181ATl.LJFF()) == null || strLJFF.length() == 0)) {
            C651002Zd.LIZ("schema_empty", c2184181ATl.LIZ(), null);
        }
        RedPointOptExperiment.LIZIZ(new RunnableC2184091ATc(this));
        String strLIZIZ = c2184181ATl.LIZIZ();
        String strLJIIIZ = c2184181ATl.LJIIIZ();
        final ALambdaS319S0300000_46 aLambdaS319S0300000_46 = new ALambdaS319S0300000_46(this, (MessageEntranceManager) c2184181ATl, (C2184181ATl) function0, (Function0<Unit>) 18);
        final ALambdaS518S0200000_46 aLambdaS518S0200000_46 = new ALambdaS518S0200000_46(this, c2184181ATl, 157);
        Observable observableCreate = Observable.create(new AOSubscribeS29S1000000_6(strLIZIZ, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS29S1000000_6(strLJIIIZ, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Observable.zip(observableCreate, observableCreate2, new BiFunction() { // from class: X.06t5
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                String t1 = (String) obj;
                String t2 = (String) obj2;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(t1);
                sb.append(t2);
                return StringBuilderCache.release(sb);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<String>() { // from class: X.02Kz
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                aLambdaS518S0200000_46.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(String t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                aLambdaS319S0300000_46.invoke();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b6  */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.1ATg, X.1ATm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(final com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager r22, boolean r23, kotlin.jvm.functions.Function0 r24, int r25) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager.LJIILJJIL(com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager, boolean, kotlin.jvm.functions.Function0, int):void");
    }
}
