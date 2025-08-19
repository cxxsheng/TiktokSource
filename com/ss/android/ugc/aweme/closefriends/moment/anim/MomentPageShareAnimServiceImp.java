package com.ss.android.ugc.aweme.closefriends.moment.anim;

import X.C0M3P;
import X.C1404380mXZ;
import X.C1404430mXe;
import X.C2137808Iz;
import X.C2381071I2s;
import X.C2381141I2z;
import X.InterfaceC1404130mXA;
import X.InterfaceC2381021I2n;
import X.InterfaceC2381091I2u;
import X.InterfaceC2381131I2y;
import Y.AConsumerS139S0100000_52;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.Slide;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;
import com.ss.android.ugc.aweme.closefriends.experiment.EnableNewMomentAnim;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS71S0210000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MomentPageShareAnimServiceImp implements IMomentPageShareAnimService {
    public static volatile MomentPageShareAnimServiceImp LJIIIIZZ;
    public InterfaceC2381091I2u LIZJ;
    public InterfaceC2381131I2y LIZLLL;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(117));
    public final Map<IMomentPageShareAnimService.TransitionScene, List<InterfaceC2381021I2n>> LIZIZ = new LinkedHashMap();
    public final MomentPageEventHandler LJ = new MomentPageEventHandler();
    public final C2381071I2s LJFF = new C2381071I2s(this);

    public static MomentPageShareAnimServiceImp LJIIIIZZ() {
        if (LJIIIIZZ == null) {
            synchronized (MomentPageShareAnimServiceImp.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new MomentPageShareAnimServiceImp();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LIZJ() {
        this.LIZLLL = null;
    }

    public final class MomentPageEventHandler implements InterfaceC1404130mXA {
        @Override // X.InterfaceC1404130mXA
        public final void onActivityFinish() {
            InterfaceC2381131I2y interfaceC2381131I2y = MomentPageShareAnimServiceImp.this.LIZLLL;
            if (interfaceC2381131I2y != null) {
                interfaceC2381131I2y.onActivityFinish();
            }
        }

        public MomentPageEventHandler() {
        }

        @Override // X.InterfaceC1404130mXA
        public final void LIZIZ(Activity activity, IMomentPageShareAnimService.TransitionScene transitionScene) throws Throwable {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (EnableNewMomentAnim.LIZ()) {
                MomentPageShareAnimServiceImp momentPageShareAnimServiceImp = MomentPageShareAnimServiceImp.this;
                if (momentPageShareAnimServiceImp.LIZJ != null && ((LinkedHashMap) momentPageShareAnimServiceImp.LIZIZ).get(transitionScene) != null) {
                    MomentPageShareAnimServiceImp.this.LJI = true;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    LIZLLL(activity, curUserId, null, true, transitionScene, 0);
                    return;
                }
            }
            activity.finish();
        }

        @Override // X.InterfaceC1404130mXA
        public final void LIZJ(AppCompatActivity activity, String uid, String str, IMomentPageShareAnimService.TransitionScene landingTo, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(landingTo, "landingTo");
            if (EnableNewMomentAnim.LIZ() && MomentPageShareAnimServiceImp.this.LIZJ != null) {
                int i2 = C1404430mXe.LIZ[landingTo.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3 && i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (MomentPageShareAnimServiceImp.this.LIZLLL == null) {
                        activity.finish();
                        return;
                    }
                } else if (((LinkedHashMap) MomentPageShareAnimServiceImp.this.LIZIZ).get(landingTo) == null) {
                    activity.finish();
                    return;
                }
                MomentPageShareAnimServiceImp.this.LJI = true;
                LIZLLL(activity, uid, str, false, landingTo, i);
                return;
            }
            activity.finish();
        }

        @Override // X.InterfaceC1404130mXA
        public final void LIZ(final AppCompatActivity activity, final boolean z, boolean z2, boolean z3, Pair pair) throws Throwable {
            Completable completableLLD;
            Completable completableSubscribeOn;
            Completable completableTimeout;
            Completable completableObserveOn;
            Completable completableLLD2;
            Completable completableSubscribeOn2;
            Completable completableTimeout2;
            Completable completableObserveOn2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!EnableNewMomentAnim.LIZ() || (!z && !z2)) {
                if (z3) {
                    activity.overridePendingTransition(R.anim.__res_0x7f01023f, 0);
                }
                if (pair != null) {
                    activity.overridePendingTransition(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                }
                InterfaceC2381091I2u interfaceC2381091I2u = MomentPageShareAnimServiceImp.this.LIZJ;
                if (interfaceC2381091I2u != null) {
                    interfaceC2381091I2u.LJJLIIIIJ(true);
                    return;
                }
                return;
            }
            final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp = MomentPageShareAnimServiceImp.this;
            activity.setEnterSharedElementCallback(new SharedElementCallback() { // from class: X.1I2t
                @Override // android.app.SharedElementCallback
                public final void onMapSharedElements(List<String> list, Map<String, View> map) {
                    super.onMapSharedElements(list, map);
                    if (list != null) {
                        list.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"moment_skyline_transitionName_page", "moment_skyline_transitionName_content", "moment_skyline_transitionName_avatar"}));
                    }
                }

                @Override // android.app.SharedElementCallback
                public final void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
                    super.onSharedElementEnd(list, list2, list3);
                    if (!z) {
                        momentPageShareAnimServiceImp.LJFF.LIZ(true, false);
                        InterfaceC2381091I2u interfaceC2381091I2u2 = momentPageShareAnimServiceImp.LIZJ;
                        if (interfaceC2381091I2u2 != null) {
                            interfaceC2381091I2u2.LJJLIIIIJ(true);
                        }
                    }
                }
            });
            if (!z) {
                Window window = activity.getWindow();
                TransitionSet transitionSet = new TransitionSet() { // from class: X.1EAL
                };
                transitionSet.setDuration(0L);
                window.setSharedElementEnterTransition(transitionSet);
                InterfaceC2381091I2u interfaceC2381091I2u2 = MomentPageShareAnimServiceImp.this.LIZJ;
                if (interfaceC2381091I2u2 != null && (completableLLD2 = interfaceC2381091I2u2.LLD()) != null && (completableSubscribeOn2 = completableLLD2.subscribeOn(AndroidSchedulers.mainThread())) != null && (completableTimeout2 = completableSubscribeOn2.timeout(200L, TimeUnit.MILLISECONDS)) != null && (completableObserveOn2 = completableTimeout2.observeOn(AndroidSchedulers.mainThread())) != null) {
                    final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp2 = MomentPageShareAnimServiceImp.this;
                    completableObserveOn2.subscribe(new Action() { // from class: X.1I2x
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                            activity.getWindow().setSharedElementEnterTransition(null);
                            momentPageShareAnimServiceImp2.LJIIIZ(activity);
                        }
                    }, new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(activity, momentPageShareAnimServiceImp2, 18), 16));
                    return;
                }
                return;
            }
            MomentPageShareAnimServiceImp.this.LJI = true;
            ActivityCompat.postponeEnterTransition(activity);
            InterfaceC2381091I2u interfaceC2381091I2u3 = MomentPageShareAnimServiceImp.this.LIZJ;
            if (interfaceC2381091I2u3 == null || (completableLLD = interfaceC2381091I2u3.LLD()) == null || (completableSubscribeOn = completableLLD.subscribeOn(AndroidSchedulers.mainThread())) == null || (completableTimeout = completableSubscribeOn.timeout(200L, TimeUnit.MILLISECONDS)) == null || (completableObserveOn = completableTimeout.observeOn(AndroidSchedulers.mainThread())) == null) {
                return;
            }
            final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp3 = MomentPageShareAnimServiceImp.this;
            completableObserveOn.subscribe(new Action() { // from class: X.1I2r
                @Override // io.reactivex.functions.Action
                public final void run() {
                    momentPageShareAnimServiceImp3.LJFF.LIZJ(true, false);
                    MomentPageShareAnimServiceImp.MomentPageEventHandler momentPageEventHandler = this;
                    Activity activity2 = activity;
                    momentPageEventHandler.getClass();
                    Window window2 = activity2.getWindow();
                    MomentPageShareAnimServiceImp momentPageShareAnimServiceImp4 = MomentPageShareAnimServiceImp.this;
                    momentPageShareAnimServiceImp4.getClass();
                    C2137808Iz c2137808Iz = new C2137808Iz(false);
                    c2137808Iz.setDuration(momentPageShareAnimServiceImp4.LJIIJ());
                    final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp5 = MomentPageShareAnimServiceImp.this;
                    c2137808Iz.addListener(new C0M3P() { // from class: com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp$MomentPageEventHandler$setEnterAnim$1$1
                        @Override // X.C0M3P, android.transition.Transition.TransitionListener
                        public final void onTransitionStart(Transition transition) {
                            momentPageShareAnimServiceImp5.LJFF.LIZ.LJI = true;
                        }

                        @Override // X.C0M3P, android.transition.Transition.TransitionListener
                        public final void onTransitionCancel(Transition transition) {
                            momentPageShareAnimServiceImp5.LJFF.LIZIZ(true, false);
                            InterfaceC2381091I2u interfaceC2381091I2u4 = momentPageShareAnimServiceImp5.LIZJ;
                            if (interfaceC2381091I2u4 != null) {
                                interfaceC2381091I2u4.LJJLJ();
                            }
                        }

                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionEnd(Transition transition) {
                            momentPageShareAnimServiceImp5.LJFF.LIZ(true, false);
                            MomentPageShareAnimServiceImp momentPageShareAnimServiceImp6 = momentPageShareAnimServiceImp5;
                            momentPageShareAnimServiceImp6.LJIIL(1, new ALambdaS883S0100000_52(momentPageShareAnimServiceImp6, 129));
                        }
                    });
                    window2.setSharedElementEnterTransition(c2137808Iz);
                    ActivityCompat.startPostponedEnterTransition(activity);
                }
            }, new AConsumerS139S0100000_52((Function1) new ALambdaS524S0200000_52(activity, momentPageShareAnimServiceImp3, 19), 16));
        }

        public final void LIZLLL(final Activity activity, final String str, final String str2, final boolean z, final IMomentPageShareAnimService.TransitionScene transitionScene, final int i) throws Throwable {
            final InterfaceC2381021I2n interfaceC2381021I2n;
            Completable completableLJJJJIZL;
            Completable completableSubscribeOn;
            Completable completableTimeout;
            Completable completableObserveOn;
            activity.setEnterSharedElementCallback(new SharedElementCallback() { // from class: X.0cow
                @Override // android.app.SharedElementCallback
                public final void onMapSharedElements(List<String> list, Map<String, View> map) {
                    super.onMapSharedElements(list, map);
                    if (list != null) {
                        list.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"moment_skyline_transitionName_page", "moment_skyline_transitionName_content", "moment_skyline_transitionName_avatar"}));
                    }
                }
            });
            List list = (List) ((LinkedHashMap) MomentPageShareAnimServiceImp.this.LIZIZ).get(transitionScene);
            if (list != null) {
                interfaceC2381021I2n = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull(list);
            } else {
                interfaceC2381021I2n = null;
            }
            InterfaceC2381091I2u interfaceC2381091I2u = MomentPageShareAnimServiceImp.this.LIZJ;
            if (interfaceC2381091I2u != null && (completableLJJJJIZL = interfaceC2381091I2u.LJJJJIZL()) != null && (completableSubscribeOn = completableLJJJJIZL.subscribeOn(AndroidSchedulers.mainThread())) != null && (completableTimeout = completableSubscribeOn.timeout(500L, TimeUnit.MILLISECONDS)) != null && (completableObserveOn = completableTimeout.observeOn(AndroidSchedulers.mainThread())) != null) {
                final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp = MomentPageShareAnimServiceImp.this;
                completableObserveOn.subscribe(new Action() { // from class: com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp$MomentPageEventHandler$doExitAnim$dispose$1
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        momentPageShareAnimServiceImp.LJFF.LIZJ(false, z);
                        MomentPageShareAnimServiceImp momentPageShareAnimServiceImp2 = momentPageShareAnimServiceImp;
                        final MomentPageShareAnimServiceImp.MomentPageEventHandler momentPageEventHandler = this;
                        final Activity activity2 = activity;
                        final String str3 = str;
                        final String str4 = str2;
                        final boolean z2 = z;
                        final IMomentPageShareAnimService.TransitionScene transitionScene2 = transitionScene;
                        final int i2 = i;
                        final InterfaceC2381021I2n interfaceC2381021I2n2 = interfaceC2381021I2n;
                        momentPageShareAnimServiceImp2.LJIIL(2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp$MomentPageEventHandler$doExitAnim$dispose$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                final InterfaceC2381021I2n interfaceC2381021I2n3;
                                Transition returnTransition;
                                C1404380mXZ c1404380mXZLJJJLZIJ;
                                String str5;
                                final MomentPageShareAnimServiceImp.MomentPageEventHandler momentPageEventHandler2 = momentPageEventHandler;
                                final Activity activity3 = activity2;
                                final String str6 = str3;
                                final String str7 = str4;
                                final boolean z3 = z2;
                                IMomentPageShareAnimService.TransitionScene transitionScene3 = transitionScene2;
                                final int i3 = i2;
                                final InterfaceC2381021I2n interfaceC2381021I2n4 = interfaceC2381021I2n2;
                                final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp.MomentPageEventHandler.doExitAnim.dispose.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        IMomentPageShareAnimService.TransitionScene transitionSceneLIZ;
                                        String curUserId;
                                        if (i3 == 0) {
                                            MomentPageShareAnimServiceImp.MomentPageEventHandler momentPageEventHandler3 = momentPageEventHandler2;
                                            InterfaceC2381021I2n interfaceC2381021I2n5 = interfaceC2381021I2n4;
                                            boolean z4 = z3;
                                            String curUserId2 = str7;
                                            String str8 = str6;
                                            momentPageEventHandler3.getClass();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("playSkylineAnim skyline: ");
                                            if (interfaceC2381021I2n5 != null) {
                                                transitionSceneLIZ = interfaceC2381021I2n5.LIZ();
                                            } else {
                                                transitionSceneLIZ = null;
                                            }
                                            sb.append(transitionSceneLIZ);
                                            sb.append("  isPublish:");
                                            sb.append(z4);
                                            StringBuilderCache.release(sb);
                                            if (z4) {
                                                if (interfaceC2381021I2n5 != null) {
                                                    interfaceC2381021I2n5.preparePublishAnim();
                                                }
                                                MomentPageShareAnimServiceImp.this.LJII = true;
                                                if (interfaceC2381021I2n5 != null) {
                                                    interfaceC2381021I2n5.playPublishAnimViewAfterShareAnim(0L, 150L, new ALambdaS883S0100000_52(MomentPageShareAnimServiceImp.this, NitaOptAB.OPEN_ALL));
                                                }
                                            } else {
                                                if (interfaceC2381021I2n5 != null) {
                                                    if (curUserId2 == null) {
                                                        curUserId = AccountProxyService.userService().getCurUserId();
                                                    } else {
                                                        curUserId = curUserId2;
                                                    }
                                                    Intrinsics.checkNotNull(curUserId);
                                                    interfaceC2381021I2n5.prepareExitAnim(curUserId, str8);
                                                }
                                                MomentPageShareAnimServiceImp.this.LJII = true;
                                                if (interfaceC2381021I2n5 != null) {
                                                    if (curUserId2 == null) {
                                                        curUserId2 = AccountProxyService.userService().getCurUserId();
                                                    }
                                                    Intrinsics.checkNotNull(curUserId2);
                                                    interfaceC2381021I2n5.playExitAnimViewAfterShareAnim(curUserId2, str8, 0L, 150L, new ALambdaS883S0100000_52(MomentPageShareAnimServiceImp.this, 128));
                                                }
                                            }
                                        }
                                        ActivityCompat.finishAfterTransition(activity3);
                                        return Unit.INSTANCE;
                                    }
                                };
                                if (transitionScene3 == null) {
                                    momentPageEventHandler2.getClass();
                                } else {
                                    Iterator it = ((LinkedHashMap) MomentPageShareAnimServiceImp.this.LIZIZ).entrySet().iterator();
                                    while (it.hasNext()) {
                                        InterfaceC2381021I2n interfaceC2381021I2n5 = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull((List) ((Map.Entry) it.next()).getValue());
                                        if (interfaceC2381021I2n5 != null) {
                                            interfaceC2381021I2n5.resetAllSkylineViewTransitionName("moment_skyline_transitionName_backup");
                                        }
                                    }
                                    final String curUserId = AccountProxyService.userService().getCurUserId();
                                    List list2 = (List) ((LinkedHashMap) MomentPageShareAnimServiceImp.this.LIZIZ).get(transitionScene3);
                                    if (list2 != null) {
                                        interfaceC2381021I2n3 = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull(list2);
                                    } else {
                                        interfaceC2381021I2n3 = null;
                                    }
                                    if (i3 != 1 && i3 != 2) {
                                        if (interfaceC2381021I2n3 != null) {
                                            if (str7 == null) {
                                                str5 = curUserId;
                                            } else {
                                                str5 = str7;
                                            }
                                            Intrinsics.checkNotNull(str5);
                                            final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp3 = MomentPageShareAnimServiceImp.this;
                                            interfaceC2381021I2n3.scrollByUid(str6, str5, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp$MomentPageEventHandler$prepareExitAnim$2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    InterfaceC2381091I2u interfaceC2381091I2u2;
                                                    C1404380mXZ c1404380mXZLJJJLZIJ2;
                                                    View view;
                                                    boolean z4 = false;
                                                    if (z3) {
                                                        InterfaceC2381091I2u interfaceC2381091I2u3 = momentPageShareAnimServiceImp3.LIZJ;
                                                        if (interfaceC2381091I2u3 != null) {
                                                            interfaceC2381091I2u3.LJI();
                                                        }
                                                        InterfaceC2381021I2n interfaceC2381021I2n6 = interfaceC2381021I2n3;
                                                        String str8 = curUserId;
                                                        Intrinsics.checkNotNull(str8);
                                                        interfaceC2381021I2n6.setViewPublishTransitionByUid(str8, "moment_skyline_transitionName_page");
                                                    } else {
                                                        InterfaceC2381091I2u interfaceC2381091I2u4 = momentPageShareAnimServiceImp3.LIZJ;
                                                        if (interfaceC2381091I2u4 != null) {
                                                            interfaceC2381091I2u4.LJLIIL();
                                                        }
                                                        InterfaceC2381021I2n interfaceC2381021I2n7 = interfaceC2381021I2n3;
                                                        String str9 = str7;
                                                        if (str9 == null) {
                                                            str9 = curUserId;
                                                        }
                                                        Intrinsics.checkNotNull(str9);
                                                        boolean viewTransitionNameByUid = interfaceC2381021I2n7.setViewTransitionNameByUid(str9, str6, "moment_skyline_transitionName_avatar", "moment_skyline_transitionName_content", "moment_skyline_transitionName_backup");
                                                        if (viewTransitionNameByUid && (interfaceC2381091I2u2 = momentPageShareAnimServiceImp3.LIZJ) != null && (c1404380mXZLJJJLZIJ2 = interfaceC2381091I2u2.LJJJLZIJ(false)) != null && (view = c1404380mXZLJJJLZIJ2.LIZIZ) != null) {
                                                            view.setTransitionName(null);
                                                        }
                                                        z4 = viewTransitionNameByUid;
                                                    }
                                                    MomentPageShareAnimServiceImp momentPageShareAnimServiceImp4 = momentPageShareAnimServiceImp3;
                                                    momentPageShareAnimServiceImp4.getClass();
                                                    C2137808Iz c2137808Iz = new C2137808Iz(z4);
                                                    c2137808Iz.setDuration(momentPageShareAnimServiceImp4.LJIIJ());
                                                    final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp5 = momentPageShareAnimServiceImp3;
                                                    final boolean z5 = z3;
                                                    c2137808Iz.addListener(new C0M3P() { // from class: X.1I2v
                                                        @Override // X.C0M3P, android.transition.Transition.TransitionListener
                                                        public final void onTransitionCancel(Transition transition) {
                                                            momentPageShareAnimServiceImp5.LJFF.LIZIZ(false, z5);
                                                        }

                                                        @Override // android.transition.Transition.TransitionListener
                                                        public final void onTransitionEnd(Transition transition) {
                                                            momentPageShareAnimServiceImp5.LJFF.LIZ(false, z5);
                                                        }

                                                        @Override // X.C0M3P, android.transition.Transition.TransitionListener
                                                        public final void onTransitionStart(Transition transition) {
                                                            momentPageShareAnimServiceImp5.LJFF.LIZ.LJI = true;
                                                        }
                                                    });
                                                    activity3.getWindow().setSharedElementReturnTransition(c2137808Iz);
                                                    function0.invoke();
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                    } else {
                                        if (Intrinsics.areEqual(str7, str6)) {
                                            Window window = activity3.getWindow();
                                            MomentPageShareAnimServiceImp momentPageShareAnimServiceImp4 = MomentPageShareAnimServiceImp.this;
                                            momentPageShareAnimServiceImp4.getClass();
                                            C2137808Iz c2137808Iz = new C2137808Iz(false);
                                            c2137808Iz.setDuration(momentPageShareAnimServiceImp4.LJIIJ());
                                            window.setSharedElementReturnTransition(c2137808Iz);
                                            returnTransition = activity3.getWindow().getSharedElementReturnTransition();
                                        } else {
                                            InterfaceC2381091I2u interfaceC2381091I2u2 = MomentPageShareAnimServiceImp.this.LIZJ;
                                            if (interfaceC2381091I2u2 != null && (c1404380mXZLJJJLZIJ = interfaceC2381091I2u2.LJJJLZIJ(false)) != null) {
                                                c1404380mXZLJJJLZIJ.LIZ();
                                            }
                                            activity3.getWindow().setReturnTransition(new TransitionSet().addTransition(new Slide(5).setInterpolator(new DecelerateInterpolator())).addTransition(new Fade(2).setInterpolator(new AccelerateInterpolator())).setDuration(MomentPageShareAnimServiceImp.this.LJIIJ()));
                                            returnTransition = activity3.getWindow().getReturnTransition();
                                        }
                                        final MomentPageShareAnimServiceImp momentPageShareAnimServiceImp5 = MomentPageShareAnimServiceImp.this;
                                        returnTransition.addListener(new C0M3P() { // from class: X.1I2w
                                            @Override // X.C0M3P, android.transition.Transition.TransitionListener
                                            public final void onTransitionCancel(Transition transition) {
                                                momentPageShareAnimServiceImp5.LJFF.LIZIZ(false, false);
                                            }

                                            @Override // android.transition.Transition.TransitionListener
                                            public final void onTransitionEnd(Transition transition) {
                                                momentPageShareAnimServiceImp5.LJFF.LIZ(false, false);
                                            }

                                            @Override // X.C0M3P, android.transition.Transition.TransitionListener
                                            public final void onTransitionStart(Transition transition) {
                                                momentPageShareAnimServiceImp5.LJFF.LIZ.LJI = true;
                                            }
                                        });
                                        function0.invoke();
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }, new AConsumerS139S0100000_52((Function1) new ALambdaS71S0210000_52(momentPageShareAnimServiceImp, z, activity, 1), 16));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJFF() {
        InterfaceC2381091I2u interfaceC2381091I2u = this.LIZJ;
        if (interfaceC2381091I2u != null) {
            interfaceC2381091I2u.LJJIII(this.LJ);
        }
        this.LIZJ = null;
    }

    public final long LJIIJ() {
        return ((Number) this.LIZ.getValue()).longValue();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final boolean LJIIJJI() {
        if (!this.LJI && !this.LJII) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJI() {
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(IMomentPageShareAnimService.TransitionScene.IM_SKYLINE);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC2381021I2n) it.next()).playPublishAnimAfterLandingIM();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJ(InterfaceC2381131I2y view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = view;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJII(InterfaceC2381091I2u view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = view;
        view.LJJJIL(this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LIZ(C2381141I2z skyline) {
        Intrinsics.checkNotNullParameter(skyline, "skyline");
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(skyline.LIZ());
        if (list != null) {
            list.remove(skyline);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LIZIZ(C2381141I2z skyline) {
        Intrinsics.checkNotNullParameter(skyline, "skyline");
        Map<IMomentPageShareAnimService.TransitionScene, List<InterfaceC2381021I2n>> map = this.LIZIZ;
        IMomentPageShareAnimService.TransitionScene transitionSceneLIZ = skyline.LIZ();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(transitionSceneLIZ);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(transitionSceneLIZ, arrayList);
        }
        ((List) arrayList).add(skyline);
    }

    public final void LJIIIZ(Activity activity) {
        activity.overridePendingTransition(R.anim.__res_0x7f01023f, 0);
        ActivityCompat.startPostponedEnterTransition(activity);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentPageShareAnimServiceImp_doDefaultAnim");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1I2p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF.LIZ(true, false);
            }
        }, LJIIJ());
    }

    public final void LJIIL(final int i, final Function0<Unit> function0) {
        if (i == 0) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentPageShareAnimServiceImp_waitFrame_handler");
        transmitHandler.post(new Runnable() { // from class: X.1I2o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIL(i - 1, function0);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final Bundle LIZLLL(FragmentActivity activity, View view, View view2, boolean z, int i) {
        InterfaceC2381021I2n interfaceC2381021I2n;
        View publishTransitionView;
        List<View> listEmptyList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            InterfaceC2381021I2n interfaceC2381021I2n2 = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull((List) entry.getValue());
            if (interfaceC2381021I2n2 != null) {
                interfaceC2381021I2n2.resetAllSkylineViewTransitionName("moment_skyline_transitionName_backup");
            }
            InterfaceC2381021I2n interfaceC2381021I2n3 = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull((List) entry.getValue());
            if (interfaceC2381021I2n3 != null) {
                interfaceC2381021I2n3.rePositionAnimSkylineView();
            }
            if (i == 0) {
                InterfaceC2381021I2n interfaceC2381021I2n4 = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull((List) entry.getValue());
                if (interfaceC2381021I2n4 == null || (listEmptyList = interfaceC2381021I2n4.getAllSkylineView()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedHashSet.addAll(listEmptyList);
            }
        }
        if (z) {
            if (view != null) {
                view.setTransitionName("moment_skyline_transitionName_avatar");
                linkedHashSet.add(view);
            }
            if (view2 != null) {
                view2.setTransitionName("moment_skyline_transitionName_content");
                linkedHashSet.add(view2);
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            if (i == 0 && (interfaceC2381021I2n = (InterfaceC2381021I2n) CollectionsKt___CollectionsKt.firstOrNull((List) entry2.getValue())) != null && (publishTransitionView = interfaceC2381021I2n.getPublishTransitionView()) != null) {
                publishTransitionView.setTransitionName("moment_skyline_transitionName_page");
                linkedHashSet.add(publishTransitionView);
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            View view3 = (View) it.next();
            arrayList.add(androidx.core.util.Pair.create(view3, view3.getTransitionName()));
        }
        androidx.core.util.Pair[] pairArr = (androidx.core.util.Pair[]) arrayList.toArray(new androidx.core.util.Pair[0]);
        Bundle bundle = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, (androidx.core.util.Pair[]) Arrays.copyOf(pairArr, pairArr.length)).toBundle();
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }
}
