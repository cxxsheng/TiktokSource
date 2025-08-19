package com.ss.android.ugc.pendant_base.watch_video_task;

import X.AbstractC1130440fPj;
import X.C1114080ezL;
import X.C1126400fJD;
import X.C1127330fKi;
import X.C1129430fO6;
import X.C1129690fOW;
import X.C1129790fOg;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133020fTt;
import X.C1133030fTu;
import X.C1133220fUD;
import X.C1133630fUs;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C1135040fX9;
import X.C1135050fXA;
import X.C1135060fXB;
import X.C1135180fXN;
import X.C1135250fXU;
import X.C1135350fXe;
import X.C1135400fXj;
import X.C1135610fY4;
import X.C1894850zIe;
import X.C1894860zIf;
import X.C1ILL;
import X.C537801wT;
import X.C817760Vvn;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126510fJO;
import X.InterfaceC1128660fMr;
import X.InterfaceC1129480fOB;
import X.InterfaceC1129700fOX;
import X.InterfaceC1131930fS8;
import X.InterfaceC1132230fSc;
import X.InterfaceC1135330fXc;
import X.InterfaceC1135480fXr;
import X.InterfaceC1136760fZv;
import Y.ACallableS412S0100000_25;
import Y.AConsumerS112S0100000_25;
import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.timer.CountDownTimerV2;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class WatchVideoTaskComponent extends AbsBlockComponent<C1135250fXU> implements InterfaceC1131930fS8 {
    public static final /* synthetic */ int v = 0;
    public String c;
    public C1135060fXB d;
    public C1127330fKi e;
    public InterfaceC1132230fSc f;
    public Long g;
    public Long h;
    public boolean i;
    public int j;
    public boolean k;
    public C1133030fTu l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14077m;
    public C1894850zIe n;
    public C1894860zIf o;
    public boolean p;
    public Long q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final C1135350fXe f14078t;
    public final C1135040fX9 u;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "watch_video";
    }

    @Override // X.InterfaceC1131930fS8
    public final boolean LJIJJLI() {
        return this.k;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    @Override // X.InterfaceC1131930fS8
    public final boolean LLLIIIL() {
        return this.r;
    }

    @Override // X.InterfaceC1131930fS8
    public final void LIZJ() {
        if (!this.k) {
            LLZZZZ(true);
        }
    }

    public final void a() {
        C537801wT.LIZIZ(new Runnable() { // from class: X.0fXT
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = true;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C1135250fXU c1135250fXULLLLL = this.a.LLLLL(false);
                List<C1135250fXU> listLLLLLIL = this.a.LLLLLIL();
                if (listLLLLLIL != null) {
                    boolean z2 = this.b;
                    for (final C1135250fXU c1135250fXU : listLLLLLIL) {
                        if (Intrinsics.areEqual(c1135250fXU, c1135250fXULLLLL) && z2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1135250fXU.e = null;
                        View view = c1135250fXU.c;
                        if (view != null && view.getVisibility() == 0) {
                            if (z) {
                                Animator animator = c1135250fXU.f;
                                if (animator != null) {
                                    animator.cancel();
                                }
                                Animator animator2 = c1135250fXU.g;
                                if (animator2 != null) {
                                    animator2.cancel();
                                }
                                c1135250fXU.f = null;
                                c1135250fXU.g = null;
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(c1135250fXU, 40));
                                valueAnimatorOfFloat.setDuration(333L);
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playSequentially(valueAnimatorOfFloat);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fXW
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        View view2 = c1135250fXU.c;
                                        if (view2 != null) {
                                            view2.setVisibility(8);
                                        }
                                        LottieAnimationView lottieAnimationView = c1135250fXU.d;
                                        if (lottieAnimationView != null) {
                                            lottieAnimationView.clearAnimation();
                                        }
                                    }
                                });
                                animatorSet.start();
                                c1135250fXU.g = animatorSet;
                            } else {
                                View view2 = c1135250fXU.c;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                LottieAnimationView lottieAnimationView = c1135250fXU.d;
                                if (lottieAnimationView != null) {
                                    lottieAnimationView.clearAnimation();
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    public final void LLZZJLIL() {
        ALog.i("WatchVideoTaskComponent", "onFinishTask");
        this.d = null;
        this.e = null;
        this.g = null;
        this.h = null;
        this.i = false;
        CountDownTimerV2 countDownTimerV2 = C1135610fY4.LIZ;
        if (countDownTimerV2 != null) {
            countDownTimerV2.stop();
        }
        C1135610fY4.LIZ = null;
        InterfaceC1135330fXc interfaceC1135330fXc = (InterfaceC1135330fXc) this.a.query(InterfaceC1135330fXc.class);
        if (interfaceC1135330fXc != null) {
            interfaceC1135330fXc.LLJI(this.f14078t);
        }
        this.l = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLZLLLL() {
        /*
            r7 = this;
            X.0fXN r2 = r7.LLLLLL()
            r4 = 0
            if (r2 == 0) goto L48
            long r0 = r2.LIZIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        Ld:
            r7.q = r0
            if (r2 == 0) goto L45
            long r2 = r2.LIZJ
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r7.g = r0
            r7.h = r0
            r3 = 0
            if (r0 == 0) goto L46
            long r5 = r0.longValue()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r5 = r5 / r0
            r0 = 60
            long r0 = (long) r0
            long r5 = r5 / r0
            long r5 = r5 / r0
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L46
            r0 = 1
        L35:
            r7.i = r0
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r7.LLZZLLIL(r0, r4, r3)
        L45:
            return
        L46:
            r0 = 0
            goto L35
        L48:
            r0 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent.LLZLLLL():void");
    }

    public final void d() {
        Long lLJ;
        C1135050fXA c1135050fXALIZ;
        if (LLLLLL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try start watch video task, nodeId=");
            C1135060fXB c1135060fXB = this.d;
            if (c1135060fXB != null && (c1135050fXALIZ = c1135060fXB.LIZ()) != null) {
                lLJ = c1135050fXALIZ.LJ();
            } else {
                lLJ = null;
            }
            sb.append(lLJ);
            ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
            Long l = this.g;
            if (l != null) {
                long jLongValue = l.longValue();
                C1135040fX9 listener = this.u;
                Intrinsics.checkNotNullParameter(listener, "listener");
                CountDownTimerV2 countDownTimerV2 = C1135610fY4.LIZ;
                if (countDownTimerV2 != null) {
                    countDownTimerV2.stop();
                }
                C1135610fY4.LIZ = null;
                CountDownTimerV2 countDownTimerV22 = new CountDownTimerV2(1.0f, jLongValue, 1000L, listener);
                C1135610fY4.LIZ = countDownTimerV22;
                countDownTimerV22.LJII();
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS856S0100000_25(this, 495));
            }
        }
    }

    public final C1135180fXN LLLLLL() {
        long jLongValue;
        long jLongValue2;
        boolean booleanValue;
        C1135050fXA c1135050fXALIZ;
        Long lLIZJ;
        C1135050fXA c1135050fXALIZ2;
        C1135050fXA c1135050fXALIZ3;
        Long lLJ;
        String strLIZLLL = null;
        if (!LLZZ(this.d)) {
            return null;
        }
        C1135060fXB c1135060fXB = this.d;
        if (c1135060fXB != null && (c1135050fXALIZ3 = c1135060fXB.LIZ()) != null && (lLJ = c1135050fXALIZ3.LJ()) != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 0;
        }
        C1135060fXB c1135060fXB2 = this.d;
        if (c1135060fXB2 != null && (c1135050fXALIZ2 = c1135060fXB2.LIZ()) != null) {
            strLIZLLL = c1135050fXALIZ2.LIZLLL();
        }
        C1135060fXB c1135060fXB3 = this.d;
        if (c1135060fXB3 != null && (c1135050fXALIZ = c1135060fXB3.LIZ()) != null && (lLIZJ = c1135050fXALIZ.LIZJ()) != null) {
            jLongValue2 = lLIZJ.longValue();
        } else {
            jLongValue2 = 0;
        }
        Keva keva = C1135400fXj.LIZ;
        Long lValueOf = Long.valueOf(jLongValue);
        if (lValueOf != null) {
            try {
                try {
                    booleanValue = SettingsManager.getInstance().getBooleanValue("high_vv_watch_video_settings", true);
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen.wat3.vid60", "gvita", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getVideoTask error, ");
                    sb.append(e.getMessage());
                    ALog.e("VideoTaskCacheHelper", StringBuilderCache.release(sb));
                    return new C1135180fXN(strLIZLLL, jLongValue, jLongValue2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.wat3.wat20", "enaopt3", "java/lang/Exception", ProfileManager.VERSION);
                booleanValue = true;
            }
            String uid = AccountProxyService.userService().getCurUserId();
            try {
                long jLongValue3 = lValueOf.longValue();
                Intrinsics.checkNotNull(uid);
                Intrinsics.checkNotNullParameter(uid, "uid");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(jLongValue3);
                sb2.append('_');
                sb2.append(uid);
                String strRelease = StringBuilderCache.release(sb2);
                Keva keva2 = C1135400fXj.LIZ;
                String string = keva2.getString(strRelease, "");
                Intrinsics.checkNotNull(string);
                if (string.length() > 0) {
                    C1135180fXN c1135180fXN = (C1135180fXN) C1135400fXj.LIZIZ.fromJson(string, C1135180fXN.class);
                    if (booleanValue) {
                        keva2.erase(strRelease);
                    }
                    if (c1135180fXN != null) {
                        return c1135180fXN;
                    }
                } else if (booleanValue) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("_next_token");
                    String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append("_next_finish_times");
                    String strRelease3 = StringBuilderCache.release(sb4);
                    String string2 = keva2.getString(strRelease2, "");
                    long j = keva2.getLong(strRelease3, 0L);
                    Intrinsics.checkNotNull(string2);
                    if (string2.length() > 0) {
                        return new C1135180fXN(string2, lValueOf.longValue(), j);
                    }
                }
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.wat3.vid60", "gvita", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("getVideoTask error, ");
                sb5.append(e.getMessage());
                ALog.e("VideoTaskCacheHelper", StringBuilderCache.release(sb5));
                return new C1135180fXN(strLIZLLL, jLongValue, jLongValue2);
            }
        }
        return new C1135180fXN(strLIZLLL, jLongValue, jLongValue2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0fXe] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0fX9] */
    public WatchVideoTaskComponent(C1126400fJD pContext_) {
        String curUserId;
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        if (AccountProxyService.userService().isLogin()) {
            curUserId = AccountProxyService.userService().getCurUserId();
        } else {
            curUserId = null;
        }
        this.c = curUserId;
        this.g = 0L;
        this.h = 0L;
        new AtomicLong(0L);
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 335), 173), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(LivePhotoEditExperiments.DEFAULT), 173));
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent.1
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "WatchVideoTaskComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                String uid;
                String uid2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLogin:");
                String uid3 = null;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                sb.append(uid);
                ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
                WatchVideoTaskComponent watchVideoTaskComponent = WatchVideoTaskComponent.this;
                String str = watchVideoTaskComponent.c;
                if (str != null) {
                    if (user != null) {
                        uid2 = user.getUid();
                    } else {
                        uid2 = null;
                    }
                    if (!Intrinsics.areEqual(str, uid2)) {
                        watchVideoTaskComponent.LLZZLLIL(str, null, false);
                    }
                }
                WatchVideoTaskComponent watchVideoTaskComponent2 = WatchVideoTaskComponent.this;
                if (user != null) {
                    uid3 = user.getUid();
                }
                watchVideoTaskComponent2.c = uid3;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLogout:");
                sb.append(user.getUid());
                ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
                WatchVideoTaskComponent watchVideoTaskComponent = WatchVideoTaskComponent.this;
                String str = watchVideoTaskComponent.c;
                C1132990fTq c1132990fTqLIZIZ = null;
                if (str != null) {
                    watchVideoTaskComponent.LLZZLLIL(str, null, false);
                }
                WatchVideoTaskComponent watchVideoTaskComponent2 = WatchVideoTaskComponent.this;
                watchVideoTaskComponent2.c = null;
                C1135060fXB c1135060fXB = watchVideoTaskComponent2.d;
                if (c1135060fXB != null) {
                    c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
                }
                watchVideoTaskComponent2.LLZ(c1132990fTqLIZIZ, new ALambdaS856S0100000_25(WatchVideoTaskComponent.this, 488));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                C1132990fTq c1132990fTqLIZIZ;
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserSwitched, oldUser:");
                sb.append(oldUser.getUid());
                sb.append(", newUser:");
                sb.append(newUser.getUid());
                ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
                String uid = oldUser.getUid();
                if (uid != null) {
                    WatchVideoTaskComponent.this.LLZZLLIL(uid, null, false);
                }
                WatchVideoTaskComponent.this.c = newUser.getUid();
                WatchVideoTaskComponent watchVideoTaskComponent = WatchVideoTaskComponent.this;
                C1135060fXB c1135060fXB = watchVideoTaskComponent.d;
                if (c1135060fXB != null) {
                    c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
                } else {
                    c1132990fTqLIZIZ = null;
                }
                watchVideoTaskComponent.LLZ(c1132990fTqLIZIZ, new ALambdaS856S0100000_25(WatchVideoTaskComponent.this, 489));
            }
        });
        this.f14078t = new InterfaceC1135480fXr() { // from class: X.0fXe
            @Override // X.InterfaceC1135480fXr
            public final void onPause() {
                CountDownTimerV2 countDownTimerV2 = C1135610fY4.LIZ;
                if (countDownTimerV2 != null) {
                    countDownTimerV2.LJ();
                }
            }

            @Override // X.InterfaceC1135480fXr
            public final void onStart() {
                CountDownTimerV2 countDownTimerV2 = C1135610fY4.LIZ;
                if (countDownTimerV2 != null) {
                    countDownTimerV2.LJFF();
                }
            }
        };
        this.u = new C1ILL() { // from class: X.0fX9
            @Override // X.C1ILL
            public final void onPause() {
            }

            @Override // X.C1ILL
            public final void onStopped() {
            }

            @Override // X.C1ILL
            public final void onStart() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timer start counting, initMillsLeftFinishTime:");
                sb.append(this.LIZ.g);
                ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
            }

            @Override // X.C1ILL
            public final void onFinish() {
                C1132990fTq c1132990fTqLIZIZ;
                C1135050fXA c1135050fXALIZ;
                WatchVideoTaskComponent watchVideoTaskComponent = this.LIZ;
                C1135060fXB c1135060fXB = watchVideoTaskComponent.d;
                Long lLIZJ = null;
                if (c1135060fXB != null) {
                    c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
                } else {
                    c1132990fTqLIZIZ = null;
                }
                watchVideoTaskComponent.LLZ(c1132990fTqLIZIZ, null);
                this.LIZ.a();
                this.LIZ.b(LiveAudienceAvatarConfig.DEFAULT, 0L, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timer counting is finish, nextCycleTime:");
                C1135060fXB c1135060fXB2 = this.LIZ.d;
                if (c1135060fXB2 != null && (c1135050fXALIZ = c1135060fXB2.LIZ()) != null) {
                    lLIZJ = c1135050fXALIZ.LIZJ();
                }
                sb.append(lLIZJ);
                ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
            }

            @Override // X.C1ILL
            public final void onTick(long j) {
                C1135050fXA c1135050fXALIZ;
                Integer numLIZIZ;
                this.LIZ.h = Long.valueOf(j);
                C1135060fXB c1135060fXB = this.LIZ.d;
                if (c1135060fXB != null && (c1135050fXALIZ = c1135060fXB.LIZ()) != null && (numLIZIZ = c1135050fXALIZ.LIZIZ()) != null) {
                    WatchVideoTaskComponent watchVideoTaskComponent = this.LIZ;
                    long j2 = j / 1000;
                    if (j2 % numLIZIZ.intValue() == watchVideoTaskComponent.s && j2 != 0) {
                        watchVideoTaskComponent.b("sync_progress", Long.valueOf(j), false);
                    }
                }
                this.LIZ.e(Long.valueOf(j));
                Task.callInBackground(new ACallableS412S0100000_25(this.LIZ, 44));
            }
        };
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1135060fXB c1135060fXBLIZJ;
        C1132990fTq c1132990fTqLIZIZ;
        C1132990fTq c1132990fTqLIZIZ2;
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        C1133630fUs c1133630fUsLJIIL;
        this.f = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        C1133030fTu c1133030fTuLJFF = null;
        if (c1133650fUu != null && (c1133630fUsLJIIL = c1133650fUu.LJIIL()) != null) {
            c1135060fXBLIZJ = c1133630fUsLJIIL.LIZJ();
        } else {
            c1135060fXBLIZJ = null;
        }
        this.d = c1135060fXBLIZJ;
        if (c1135060fXBLIZJ != null) {
            c1132990fTqLIZIZ = c1135060fXBLIZJ.LIZIZ();
        } else {
            c1132990fTqLIZIZ = null;
        }
        C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTqLIZIZ, null, true);
        if (c1127330fKiLJ != null) {
            c1127330fKiLJ.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("countdown_status_type", "count_down"));
        } else {
            c1127330fKiLJ = null;
        }
        this.e = c1127330fKiLJ;
        C1135060fXB c1135060fXB = this.d;
        if (c1135060fXB != null && (c1132990fTqLIZIZ2 = c1135060fXB.LIZIZ()) != null && (c1133000fTrLJ = c1132990fTqLIZIZ2.LJ()) != null && (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) != null) {
            c1133030fTuLJFF = c1133020fTtLJFF.LJFF();
        }
        this.l = c1133030fTuLJFF;
        if (FloatViewActiveStatusManager.a.LJJIJL()) {
            LLZZZZ(false);
        }
    }

    public final void LLZZZZ(boolean z) {
        C1135050fXA c1135050fXALIZ;
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        IVideoPendant iVideoPendantLIZIZ2;
        if (LLZZ(this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startTaskWhenCold, byActive:");
            sb.append(z);
            ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
            this.k = true;
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII2.LIZIZ()) != null) {
                iVideoPendantLIZIZ2.stopPendantCount();
                iVideoPendantLIZIZ2.updateProgress(0.0f);
            }
            final C1133030fTu c1133030fTu = this.l;
            C537801wT.LIZIZ(new Runnable() { // from class: X.0fXD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C1133030fTu c1133030fTu2;
                    final C1135250fXU c1135250fXULLLLL = this.a.LLLLL(false);
                    if (c1135250fXULLLLL != null && (c1133030fTu2 = c1133030fTu) != null && c1133030fTu2.LJ()) {
                        LottieAnimationView lottieAnimationView = c1135250fXULLLLL.d;
                        if (!Intrinsics.areEqual(c1135250fXULLLLL.e, c1133030fTu2.LJI())) {
                            c1135250fXULLLLL.e = c1133030fTu2.LJI();
                            if (lottieAnimationView != null) {
                                Context context = c1135250fXULLLLL.a.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                c1133030fTu2.LJFF(context, "watch_video_task_bg_lottie", lottieAnimationView, new InterfaceC1130430fPi() { // from class: X.0fXk
                                    @Override // X.InterfaceC1130430fPi
                                    public final void invoke(boolean z2) {
                                        if (z2) {
                                            c1135250fXULLLLL.e = c1133030fTu2.LJI();
                                        } else {
                                            c1135250fXULLLLL.e = null;
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            });
            Task.callInBackground(new ACallableS412S0100000_25(this, 40));
        }
        C1135060fXB c1135060fXB = this.d;
        if (c1135060fXB != null && (c1135050fXALIZ = c1135060fXB.LIZ()) != null && Intrinsics.areEqual(c1135050fXALIZ.LIZ(), Boolean.FALSE) && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.stopPendantCount();
            iVideoPendantLIZIZ.updateProgress(0.0f);
            this.r = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LLZZ(X.C1135060fXB r11) {
        /*
            r6 = 0
            if (r11 == 0) goto L5c
            java.lang.Integer r8 = r11.LIZJ()
            X.0fXA r0 = r11.LIZ()
            if (r0 == 0) goto L5d
            java.lang.Long r7 = r0.LJ()
        L11:
            X.0fXA r0 = r11.LIZ()
            if (r0 == 0) goto L1b
            java.lang.String r6 = r0.LIZLLL()
        L1b:
            r9 = 0
            if (r11 == 0) goto L59
            X.0fXA r0 = r11.LIZ()
            if (r0 == 0) goto L59
            java.lang.Long r0 = r0.LIZJ()
            if (r0 == 0) goto L59
            long r2 = r0.longValue()
        L2f:
            r5 = 0
            if (r11 == 0) goto L57
            X.0fXA r0 = r11.LIZ()
            if (r0 == 0) goto L57
            java.lang.Boolean r0 = r0.LIZ()
            if (r0 == 0) goto L57
            boolean r4 = r0.booleanValue()
        L42:
            if (r8 == 0) goto L61
            int r1 = r8.intValue()
            r0 = 2
            if (r1 != r0) goto L61
            if (r7 == 0) goto L61
            if (r6 == 0) goto L61
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 <= 0) goto L61
            if (r4 == 0) goto L61
            r5 = 1
            return r5
        L57:
            r4 = 0
            goto L42
        L59:
            r2 = 0
            goto L2f
        L5c:
            r8 = r6
        L5d:
            r7 = r6
            if (r11 == 0) goto L1b
            goto L11
        L61:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pendantTask is not valid, taskType:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " nodeId:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " nextToken:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " nextCycleTime:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " hasNext:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "WatchVideoTaskComponent"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent.LLZZ(X.0fXB):boolean");
    }

    public final void e(Long l) {
        String strRelease;
        if (l != null) {
            long jLongValue = l.longValue() / 1000;
            long j = 60;
            long j2 = jLongValue % j;
            long j3 = jLongValue / j;
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 % j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String str3 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 / j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            if (this.i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append(':');
                sb.append(str2);
                sb.append(':');
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(':');
                sb2.append(str);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (strRelease != null) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS201S1100000_25(this, strRelease, 23));
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new C1135250fXU(pendant, bContext);
    }

    public final void LLZ(C1132990fTq c1132990fTq, Function0<Unit> function0) {
        if (c1132990fTq != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS299S0300000_25(c1132990fTq, (C1132990fTq) this, (WatchVideoTaskComponent) function0, (Function0<Unit>) 18));
        }
    }

    public final void LLZZLLIL(String uid, String str, boolean z) {
        C1135180fXN c1135180fXNLLLLLL = LLLLLL();
        if (c1135180fXNLLLLLL != null) {
            if (z) {
                c1135180fXNLLLLLL.LIZ = str;
            }
            Long l = this.h;
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 1000) {
                    c1135180fXNLLLLLL.LIZJ = jLongValue / 1000;
                    Keva keva = C1135400fXj.LIZ;
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    try {
                        long j = c1135180fXNLLLLLL.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(j);
                        sb.append('_');
                        sb.append(uid);
                        String strRelease = StringBuilderCache.release(sb);
                        try {
                            if (!SettingsManager.getInstance().getBooleanValue("high_vv_watch_video_settings", true)) {
                                C1135400fXj.LIZ.storeString(strRelease, C1135400fXj.LIZIZ.toJson(c1135180fXNLLLLLL));
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.wat3.wat20", "enaopt3", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        String str2 = strRelease + "_next_token";
                        String str3 = strRelease + "_next_finish_times";
                        Keva keva2 = C1135400fXj.LIZ;
                        String str4 = c1135180fXNLLLLLL.LIZ;
                        if (str4 == null) {
                            str4 = "";
                        }
                        keva2.storeString(str2, str4);
                        keva2.storeLong(str3, c1135180fXNLLLLLL.LIZJ);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.wat3.vid60", "sata", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("VideoTaskCacheHelper", "saveTask error: " + e2.getMessage());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent$submitTask$1] */
    public final void b(final String str, final Long l, final boolean z) {
        long jLongValue;
        long jLongValue2;
        String strLIZLLL;
        VideoCountPresenter videoCountPresenter;
        C1129430fO6 c1129430fO6;
        InterfaceC1129480fOB interfaceC1129480fOB;
        C1135050fXA c1135050fXALIZ;
        C1135050fXA c1135050fXALIZ2;
        Long lLIZJ;
        C1135050fXA c1135050fXALIZ3;
        Long lLIZJ2;
        C1135060fXB c1135060fXB = this.d;
        long jLongValue3 = 0;
        if (c1135060fXB != null && (c1135050fXALIZ3 = c1135060fXB.LIZ()) != null && (lLIZJ2 = c1135050fXALIZ3.LIZJ()) != null) {
            jLongValue = lLIZJ2.longValue();
        } else {
            jLongValue = 0;
        }
        if (l != null) {
            jLongValue2 = l.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j = jLongValue - (jLongValue2 / 1000);
        if (j <= 0) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        C1135060fXB c1135060fXB2 = this.d;
        if (c1135060fXB2 != null && (c1135050fXALIZ2 = c1135060fXB2.LIZ()) != null && (lLIZJ = c1135050fXALIZ2.LIZJ()) != null) {
            jLongValue3 = lLIZJ.longValue();
        }
        jsonObject.addProperty("total_time", Long.valueOf(jLongValue3));
        jsonObject.addProperty("current_time", Long.valueOf(j));
        C1135060fXB c1135060fXB3 = this.d;
        if (c1135060fXB3 == null || (c1135050fXALIZ = c1135060fXB3.LIZ()) == null || (strLIZLLL = c1135050fXALIZ.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        jsonObject.addProperty("token", strLIZLLL);
        jsonObject.addProperty("force_refresh", Integer.valueOf(z ? 1 : 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to submitTask, enterFrom:");
        sb.append(str);
        sb.append(" retryTimes:");
        sb.append(this.j);
        sb.append(", currentTime:");
        sb.append(j);
        sb.append(", forceRefresh:");
        sb.append(z);
        ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
        IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchVideo");
        if ((iPendantLIZ instanceof VideoCountPresenter) && (videoCountPresenter = (VideoCountPresenter) iPendantLIZ) != null && (c1129430fO6 = videoCountPresenter.p) != null && (interfaceC1129480fOB = c1129430fO6.LIZLLL) != 0) {
            interfaceC1129480fOB.LJI(new InterfaceC1129700fOX() { // from class: com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent$submitTask$1
                @Override // X.InterfaceC1129700fOX
                public final void LLLLJ(Throwable t2, DoneReadAwardType awardType) {
                    InterfaceC1126510fJO topView;
                    InterfaceC1128660fMr interfaceC1128660fMr;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Intrinsics.checkNotNullParameter(awardType, "awardType");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("submitTask fail, enterFrom:");
                    sb2.append(str);
                    sb2.append(", error:");
                    sb2.append(t2.getMessage());
                    ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb2));
                    if (!Intrinsics.areEqual(str, "sync_progress")) {
                        WatchVideoTaskComponent watchVideoTaskComponent = this.a;
                        if (watchVideoTaskComponent.j < 1) {
                            watchVideoTaskComponent.b("retry", l, z);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onResultFailed, finishTask, enterFrom:");
                            sb3.append(str);
                            ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb3));
                            this.a.LLZZJLIL();
                            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.a.query(InterfaceC1126420fJF.class);
                            if (interfaceC1126420fJF != null) {
                                topView = interfaceC1126420fJF.getTopView();
                            } else {
                                topView = null;
                            }
                            if (topView instanceof InterfaceC1128660fMr) {
                                interfaceC1128660fMr = (InterfaceC1128660fMr) topView;
                            } else {
                                interfaceC1128660fMr = null;
                            }
                            C1129690fOW c1129690fOW = new C1129690fOW(0);
                            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b3c);
                            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                            C1129790fOg c1129790fOg = new C1129790fOg(true, true, null, strLJFF, c1129690fOW, null, 153);
                            if (interfaceC1128660fMr != null) {
                                interfaceC1128660fMr.LLIFFJFJJ(c1129790fOg, null);
                            }
                        }
                        this.a.j++;
                    }
                }

                @Override // X.InterfaceC1129700fOX
                public final void LLLLLL(Object response, DoneReadAwardType awardType) {
                    C1133640fUt c1133640fUt;
                    Long lLJ;
                    C1133630fUs c1133630fUsLJIIJ;
                    C1135060fXB c1135060fXBLIZJ;
                    C1135060fXB c1135060fXBLIZJ2;
                    C1132990fTq c1132990fTqLIZIZ;
                    C1135060fXB c1135060fXBLIZJ3;
                    C1135050fXA c1135050fXALIZ4;
                    C1133630fUs c1133630fUsLJIIJ2;
                    C1133630fUs c1133630fUsLJIIJ3;
                    C1135060fXB c1135060fXBLIZJ4;
                    C1135050fXA c1135050fXALIZ5;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(awardType, "awardType");
                    this.a.j = 0;
                    C1132990fTq c1132990fTqLIZIZ2 = null;
                    C1132990fTq c1132990fTqLIZIZ3 = null;
                    strLIZLLL = null;
                    String strLIZLLL2 = null;
                    C1127330fKi c1127330fKi = null;
                    if (response instanceof C1133640fUt) {
                        c1133640fUt = (C1133640fUt) response;
                    } else {
                        c1133640fUt = null;
                    }
                    if (!Intrinsics.areEqual(str, "sync_progress")) {
                        WatchVideoTaskComponent watchVideoTaskComponent = this.a;
                        C1135060fXB c1135060fXB4 = watchVideoTaskComponent.d;
                        if (c1135060fXB4 != null) {
                            c1132990fTqLIZIZ3 = c1135060fXB4.LIZIZ();
                        }
                        watchVideoTaskComponent.LLZ(c1132990fTqLIZIZ3, new ALambdaS550S0200000_25(this.a, c1133640fUt, 98));
                        return;
                    }
                    Long l2 = this.a.q;
                    if (c1133640fUt != null && (c1133630fUsLJIIJ3 = c1133640fUt.LJIIJ()) != null && (c1135060fXBLIZJ4 = c1133630fUsLJIIJ3.LIZJ()) != null && (c1135050fXALIZ5 = c1135060fXBLIZJ4.LIZ()) != null) {
                        lLJ = c1135050fXALIZ5.LJ();
                    } else {
                        lLJ = null;
                    }
                    if (Intrinsics.areEqual(l2, lLJ)) {
                        WatchVideoTaskComponent watchVideoTaskComponent2 = this.a;
                        if (c1133640fUt != null && (c1133630fUsLJIIJ2 = c1133640fUt.LJIIJ()) != null) {
                            c1135060fXBLIZJ3 = c1133630fUsLJIIJ2.LIZJ();
                        } else {
                            c1135060fXBLIZJ3 = null;
                        }
                        watchVideoTaskComponent2.d = c1135060fXBLIZJ3;
                        WatchVideoTaskComponent watchVideoTaskComponent3 = this.a;
                        C1135060fXB c1135060fXB5 = watchVideoTaskComponent3.d;
                        if (c1135060fXB5 != null && (c1135050fXALIZ4 = c1135060fXB5.LIZ()) != null) {
                            strLIZLLL2 = c1135050fXALIZ4.LIZLLL();
                        }
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNull(curUserId);
                        watchVideoTaskComponent3.LLZZLLIL(curUserId, strLIZLLL2, true);
                        return;
                    }
                    if (c1133640fUt != null && (c1133630fUsLJIIJ = c1133640fUt.LJIIJ()) != null && (c1135060fXBLIZJ = c1133630fUsLJIIJ.LIZJ()) != null && c1135060fXBLIZJ.LIZ() != null) {
                        this.a.LLZZJLIL();
                        WatchVideoTaskComponent watchVideoTaskComponent4 = this.a;
                        C1133630fUs c1133630fUsLJIIJ4 = c1133640fUt.LJIIJ();
                        if (c1133630fUsLJIIJ4 != null) {
                            c1135060fXBLIZJ2 = c1133630fUsLJIIJ4.LIZJ();
                        } else {
                            c1135060fXBLIZJ2 = null;
                        }
                        watchVideoTaskComponent4.d = c1135060fXBLIZJ2;
                        WatchVideoTaskComponent watchVideoTaskComponent5 = this.a;
                        C1135060fXB c1135060fXB6 = watchVideoTaskComponent5.d;
                        if (c1135060fXB6 != null) {
                            c1132990fTqLIZIZ = c1135060fXB6.LIZIZ();
                        } else {
                            c1132990fTqLIZIZ = null;
                        }
                        C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTqLIZIZ, null, true);
                        if (c1127330fKiLJ != null) {
                            c1127330fKiLJ.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("countdown_status_type", "count_down"));
                            c1127330fKi = c1127330fKiLJ;
                        }
                        watchVideoTaskComponent5.e = c1127330fKi;
                        Task.callInBackground(new ACallableS412S0100000_25(this.a, 41));
                        return;
                    }
                    WatchVideoTaskComponent watchVideoTaskComponent6 = this.a;
                    C1135060fXB c1135060fXB7 = watchVideoTaskComponent6.d;
                    if (c1135060fXB7 != null) {
                        c1132990fTqLIZIZ2 = c1135060fXB7.LIZIZ();
                    }
                    watchVideoTaskComponent6.LLZ(c1132990fTqLIZIZ2, new ALambdaS856S0100000_25(this.a, 493));
                }
            }, jsonObject);
        }
    }

    public final void c(C1132990fTq c1132990fTq, String str, Function0<Unit> function0) {
        String type;
        String str2;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try Show Guide, enterFrom:");
            sb.append(str);
            ALog.i("WatchVideoTaskComponent", StringBuilderCache.release(sb));
            if (c1132990fTq != null) {
                C1133220fUD c1133220fUDLJII = C1132830fTa.LJII(c1132990fTq);
                if (c1133220fUDLJII != null) {
                    type = NormalizedExtendData.ExtendType.GUIDE.getType();
                } else {
                    type = NormalizedExtendData.ExtendType.NORMAL.getType();
                }
                NormalizedExtendData normalizedExtendDataLIZ = C1132830fTa.LIZ(c1132990fTq, type, 1);
                NormalizedExtendData normalizedExtendData = null;
                if (normalizedExtendDataLIZ == null) {
                    normalizedExtendDataLIZ = null;
                } else {
                    normalizedExtendDataLIZ.LJFF = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("countdown_status_type", "stage_reward"));
                }
                NormalizedExtendData normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTq, null, true);
                if (normalizedExtendDataLJI != null) {
                    Keva keva = C1135400fXj.LIZ;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("last_show_time_");
                    sb2.append(curUserId);
                    boolean z = !DateUtils.LJI(C1135400fXj.LIZ.getLong(StringBuilderCache.release(sb2), 0L), C1114080ezL.LIZ());
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("countdown_status_type", "stage_pre_view");
                    if (z) {
                        str2 = "first";
                    } else {
                        str2 = "not_first";
                    }
                    pairArr[1] = TuplesKt.to("countdown_stage_pre_view_type", str2);
                    normalizedExtendDataLJI.LJFF = MapsKt__MapsKt.mutableMapOf(pairArr);
                    normalizedExtendData = normalizedExtendDataLJI;
                }
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS144S0400000_25(c1133220fUDLJII, (C1133220fUD) this, (WatchVideoTaskComponent) normalizedExtendDataLIZ, (NormalizedExtendData) new ALambdaS144S0400000_25(this, (WatchVideoTaskComponent) c1132990fTq, (C1132990fTq) normalizedExtendData, (NormalizedExtendData) function0, (Function0<Unit>) 11), (Function0<Unit>) 10));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.wat3.wat16", "trsgu", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryShowGuide error: ");
            sb3.append(e.getMessage());
            ALog.e("WatchVideoTaskComponent", StringBuilderCache.release(sb3));
        }
    }
}
