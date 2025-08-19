package com.ss.android.ugc.aweme.tools.cutsamemv.detail;

import X.C0XNL;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C420420GTt;
import X.C423120Gbj;
import X.C424420Gdp;
import X.C430240GnD;
import X.C432630Gr4;
import X.C433100Grp;
import X.C433130Grs;
import X.C739390Ssg;
import X.C765500Tth;
import X.InterfaceC432780GrJ;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.CollectionDelegate;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class CollectionDelegate {
    public final View LIZ;
    public final View LIZIZ;
    public final NewMvItem LIZJ;
    public final String LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final NewMvItem LJIIJ;

    public final void LIZ(boolean z) {
        if (z) {
            TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0Grq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(true);
                    final CollectionDelegate collectionDelegate = this.a;
                    TimonTransmit.android_view_View_postDelayed(collectionDelegate.LIZIZ, new Runnable() { // from class: X.0Grr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CollectionDelegate collectionDelegate2 = collectionDelegate;
                            if (collectionDelegate2.LJIIIZ) {
                                collectionDelegate2.LIZLLL(true);
                            }
                        }
                    }, 150L);
                }
            }, 50L);
        } else {
            LIZLLL(false);
        }
    }

    public final void LIZLLL(boolean z) {
        int i;
        View view = this.LIZIZ;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view2 = this.LIZ;
        if (z) {
            i2 = 8;
        }
        view2.setVisibility(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Function1<? super Boolean, Unit> function1) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        if (!C433130Grs.LIZ(C765500Tth.LIZIZ())) {
            CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), C739390Ssg.LIZJ(R.string.__res_0x7f116154));
            function1.invoke(Boolean.FALSE);
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            Context context = this.LIZIZ.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            CreativeLoginDSLKt.LIZIZ(CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(context, (String) null, (String) null, 14)), new ALambdaS832S0100000_1(function1, (Function1<? super Boolean, Unit>) 422)), new ALambdaS832S0100000_1(function1, (Function1<? super Boolean, Unit>) 423));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            function1.invoke(Boolean.TRUE);
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    public final void LIZIZ(final boolean z) {
        String str;
        MvApi mvApiLIZ;
        Observable<C423120Gbj> observableCollectTemplate;
        Observable<C423120Gbj> observableSubscribeOn;
        Observable<C423120Gbj> observableObserveOn;
        String str2;
        String str3;
        NewMvItem template = this.LJIIJ;
        String str4 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(template, "template");
        if (z) {
            str = "favourite_mv";
        } else {
            str = "cancel_favourite_mv";
        }
        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ != null) {
            Pair[] pairArr = new Pair[10];
            pairArr[0] = new Pair("enter_from", "mv_tab");
            if (template.isCutsame()) {
                str2 = "jianying_mv";
            } else {
                str2 = "mv";
            }
            pairArr[1] = new Pair("content_type", str2);
            pairArr[2] = TuplesKt.to("mv_recommend", ProfileManager.VERSION);
            pairArr[3] = TuplesKt.to("mv_type", template.mvTypeStr());
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            pairArr[4] = TuplesKt.to("mv_source", str4);
            if (template.isJianying()) {
                str3 = "jianying_mv_id";
            } else {
                str3 = "mv_id";
            }
            pairArr[5] = TuplesKt.to(str3, String.valueOf(template.getId()));
            String lokiId = template.getLokiId();
            if (lokiId == null) {
                lokiId = "";
            }
            pairArr[6] = TuplesKt.to("mv_loki_id", lokiId);
            pairArr[7] = TuplesKt.to("prop_req_id", template.getMvRequestId());
            String str6 = C424420Gdp.LIZ.LIZIZ;
            if (str6 != null) {
                str5 = str6;
            }
            pairArr[8] = TuplesKt.to("creation_id", str5);
            pairArr[9] = TuplesKt.to("from_group_id", C1289670jYY.LIZIZ());
            interfaceC432780GrJ.LJFF(str, MapsKt__MapsKt.mapOf(pairArr), true);
        }
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = false;
        LIZ(z);
        if (this.LJIIJ.getType() == 14) {
            C2268221DjV.LIZ().LJJIJIIJIL().collectPixelPlasticTemplate(String.valueOf(this.LJIIJ.getId()), 4, z, new ALambdaS80S0110000_9(this, z, 27), new ALambdaS80S0110000_9(this, z, 28));
            return;
        }
        final NewMvItem item = this.LJIIJ;
        final ALambdaS80S0110000_9 aLambdaS80S0110000_9 = new ALambdaS80S0110000_9(this, z, 29);
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC432780GrJ interfaceC432780GrJ2 = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ2 == null || (mvApiLIZ = interfaceC432780GrJ2.LIZ()) == null || (observableCollectTemplate = mvApiLIZ.collectTemplate(item.getId(), item.getType(), z ? 1 : 0)) == null || (observableSubscribeOn = observableCollectTemplate.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
            return;
        }
        observableObserveOn.subscribe(new Observer<C423120Gbj>() { // from class: X.0GoK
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
                aLambdaS80S0110000_9.invoke(Boolean.FALSE);
                TemplateMonitor.LIZLLL(false, -1, String.valueOf(item.getId()), e.toString(), "", item.getType(), z);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C423120Gbj c423120Gbj) {
                C423120Gbj t2 = c423120Gbj;
                Intrinsics.checkNotNullParameter(t2, "t");
                String imprId = null;
                if (t2.LIZJ() == 0) {
                    boolean z2 = z;
                    C433100Grp.LIZ(item.getId(), z);
                    item.setCollect(z);
                    aLambdaS80S0110000_9.invoke(Boolean.TRUE);
                    TemplateMonitor.LIZLLL(true, 0, String.valueOf(item.getId()), "", "", item.getType(), z);
                    EventBus.getDefault().post(new TemplateCollectEvent(z, item));
                    return;
                }
                aLambdaS80S0110000_9.invoke(Boolean.FALSE);
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), t2.LIZLLL());
                String strValueOf = String.valueOf(item.getId());
                int type = item.getType();
                boolean z3 = z;
                Integer numValueOf = Integer.valueOf(t2.LIZJ());
                String strLIZLLL = t2.LIZLLL();
                LogPb logPbLIZIZ = t2.LIZIZ();
                if (logPbLIZIZ != null) {
                    imprId = logPbLIZIZ.getImprId();
                }
                TemplateMonitor.LIZLLL(false, numValueOf, strValueOf, strLIZLLL, imprId, type, z3);
            }
        });
    }

    public CollectionDelegate(View unCollectIv, View collectedIv, NewMvItem item, String str, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(unCollectIv, "unCollectIv");
        Intrinsics.checkNotNullParameter(collectedIv, "collectedIv");
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = unCollectIv;
        this.LIZIZ = collectedIv;
        this.LIZJ = item;
        this.LIZLLL = str;
        this.LJ = function0;
        this.LJFF = function02;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(644));
        this.LJI = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(643));
        this.LJII = lazy2;
        this.LJIIJ = item;
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 50.0f, 50.0f);
        scaleAnimation.setDuration(150L);
        scaleAnimation.setFillAfter(true);
        ((AnimationSet) lazy.getValue()).addAnimation(alphaAnimation);
        ((AnimationSet) lazy.getValue()).addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(150L);
        alphaAnimation2.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.7f, 1.0f, 0.7f, 1.0f, 50.0f, 50.0f);
        scaleAnimation2.setDuration(150L);
        scaleAnimation2.setFillAfter(true);
        ((AnimationSet) lazy2.getValue()).addAnimation(alphaAnimation2);
        ((AnimationSet) lazy2.getValue()).addAnimation(scaleAnimation2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(unCollectIv, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.detail.CollectionDelegate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                CollectionDelegate collectionDelegate = CollectionDelegate.this;
                collectionDelegate.LIZJ(new ALambdaS886S0100000_2(collectionDelegate, 390));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.CollectionDelegate$1", "com_ss_android_ugc_aweme_tools_cutsamemv_detail_CollectionDelegate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(collectedIv, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.detail.CollectionDelegate.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                CollectionDelegate collectionDelegate = CollectionDelegate.this;
                collectionDelegate.LIZJ(new ALambdaS886S0100000_2(collectionDelegate, 391));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.CollectionDelegate$2", "com_ss_android_ugc_aweme_tools_cutsamemv_detail_CollectionDelegate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(this, 696);
        LongSparseArray<Boolean> longSparseArray = C433100Grp.LIZIZ;
        if (longSparseArray != null && longSparseArray.get(item.getId()) != null) {
            LongSparseArray<Boolean> longSparseArray2 = C433100Grp.LIZIZ;
            Intrinsics.checkNotNull(longSparseArray2);
            Boolean bool = longSparseArray2.get(item.getId());
            Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
            aLambdaS893S0100000_9.invoke(bool);
            return;
        }
        aLambdaS893S0100000_9.invoke(Boolean.valueOf(item.getCollect()));
    }
}
