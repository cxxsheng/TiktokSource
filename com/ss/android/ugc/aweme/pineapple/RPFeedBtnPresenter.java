package com.ss.android.ugc.aweme.pineapple;

import X.C03WC;
import X.C1074300dxB;
import X.C1655810t56;
import X.C19423810sD;
import X.C1D91;
import X.C1D92;
import X.C1D93;
import X.C2255231D8s;
import X.C412070Fz0;
import X.C510600JtX;
import X.C774750UKo;
import X.C788780Uq9;
import X.C818150VwQ;
import X.C901003Xh;
import Y.AActionS422S0200000_48;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import Y.AObjectS183S0100000_48;
import Y.AObserverS274S0100000_48;
import Y.ARunnableS360S0100000_24;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.flower.packet.BtnStateConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pineapple.RPStorageRepo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class RPFeedBtnPresenter extends C818150VwQ {
    public Disposable h;
    public boolean k;
    public boolean n;
    public boolean o;
    public Boolean p;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 390));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 388));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 501));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 391));
    public final long e = RPBtnSettings.LIZ().getDelay();
    public final long f = RPBtnSettings.LIZ().getMinVideoLength();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS879S0100000_48(this, 387));
    public final CompositeDisposable i = new CompositeDisposable();
    public final AtomicBoolean j = new AtomicBoolean(false);
    public RPType l = RPType.NIL;

    /* renamed from: m, reason: collision with root package name */
    public int f11585m = Integer.MIN_VALUE;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 652));

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        EventBusWrapper.unregister(this);
    }

    public final RoundCornerFrameLayout T() {
        return (RoundCornerFrameLayout) this.c.getValue();
    }

    public final boolean U() {
        return RelationRPServiceImpl.LIZ.LJIIIZ(this.videoItemParams.getAweme());
    }

    public final boolean W() {
        Number numberValueOf;
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null) {
            return false;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            numberValueOf = Integer.valueOf(video.getVideoLength());
        } else {
            numberValueOf = 0L;
        }
        long jLongValue = numberValueOf.longValue();
        if (this.e <= 0 || jLongValue < this.f || Intrinsics.areEqual(this.videoItemParams.getEventType(), "chat") || !AccountProxyService.userService().isLogin() || Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        return true;
    }

    public final void V(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_");
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void Y(boolean z) {
        RoundCornerFrameLayout roundCornerFrameLayoutT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageChange ");
        sb.append(z);
        V(StringBuilderCache.release(sb));
        if (z) {
            if (U()) {
                V("onCurrentHolderSelect");
                Aweme aweme = this.videoItemParams.getAweme();
                if (aweme != null) {
                    if (this.k && aweme.isStory()) {
                        V("onCurrentHolderSelect isPageSelectAlreadyConsumed, skip");
                    } else if (!Z(false) && (roundCornerFrameLayoutT = T()) != null && roundCornerFrameLayoutT.getVisibility() == 0) {
                        X("not anim mode");
                    }
                }
            }
        } else {
            V("clearDataOnPageSelect");
            this.i.clear();
            ((C1D92) this.g.getValue()).LIZ();
        }
        this.k = z;
    }

    public final void b0(int i) {
        String aid;
        RoundCornerFrameLayout roundCornerFrameLayoutT = T();
        if (roundCornerFrameLayoutT == null) {
            return;
        }
        if (i == 1) {
            RoundCornerFrameLayout roundCornerFrameLayoutT2 = T();
            if (roundCornerFrameLayoutT2 != null) {
                roundCornerFrameLayoutT2.setVisibility(8);
            }
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C1D92 c1d92 = (C1D92) this.g.getValue();
            c1d92.getClass();
            Disposable disposable = c1d92.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = Completable.complete().delay(c1d92.LIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AActionS422S0200000_48(roundCornerFrameLayoutT, c1d92, aid, 1), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(495), 72));
            c1d92.LIZJ = disposableSubscribe;
            if (disposableSubscribe != null) {
                C03WC.LIZ(disposableSubscribe, this.i);
                return;
            }
            return;
        }
        RoundCornerFrameLayout roundCornerFrameLayoutT3 = T();
        if (roundCornerFrameLayoutT3 != null) {
            roundCornerFrameLayoutT3.setVisibility(0);
        }
        X("anim mode but no anim");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiggEvent(C788780Uq9 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            String str = event.LIZ;
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                V("onVideoEvent digg");
                if (U()) {
                    RoundCornerFrameLayout roundCornerFrameLayoutT = T();
                    if (roundCornerFrameLayoutT != null && roundCornerFrameLayoutT.getVisibility() == 0) {
                        return;
                    }
                    C1D92 c1d92 = (C1D92) this.g.getValue();
                    RoundCornerFrameLayout roundCornerFrameLayoutT2 = T();
                    Aweme aweme2 = this.videoItemParams.getAweme();
                    if (aweme2 != null) {
                        aweme2.getAid();
                    }
                    Animator animator = c1d92.LIZIZ;
                    if ((animator != null && animator.isRunning()) || roundCornerFrameLayoutT2 == null) {
                        return;
                    }
                    Disposable disposable = c1d92.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    c1d92.LIZIZ(roundCornerFrameLayoutT2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(java.lang.String r6) {
        /*
            r5 = this;
            kotlin.Lazy r0 = r5.q
            java.lang.Object r2 = r0.getValue()
            X.0LPL r2 = (X.C0LPL) r2
            r4 = 1
            if (r2 == 0) goto L69
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L19
            java.lang.String r1 = r0.getAid()
            if (r1 != 0) goto L1b
        L19:
            java.lang.String r1 = ""
        L1b:
            r2.Yk1(r1)
            java.lang.String r0 = r2.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            r2.b = r1
            if (r0 != 0) goto L69
            r4 = 0
        L2b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "feed_"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L67
            java.lang.String r0 = r0.getAid()
        L40:
            r1.append(r0)
            java.lang.String r0 = ", onBtnRealShow, "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", realMob:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            Y.ACallableS434S0100000_48 r1 = new Y.ACallableS434S0100000_48
            r0 = 13
            r1.<init>(r5, r0)
            bolts.Task.callInBackground(r1)
            return
        L67:
            r0 = 0
            goto L40
        L69:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            java.lang.String r2 = r0.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.param.FeedParam r1 = r0.LJJ()
            int r0 = r5.f11585m
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C19424010sF.LIZ(r4, r3, r2, r1, r0)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pineapple.RPFeedBtnPresenter.X(java.lang.String):void");
    }

    public final boolean Z(boolean z) {
        Observable observableObserveOn;
        if (!W()) {
            V("don't need needMoveShowAnim, skip refreshBtnStateOnHolderVisible");
            return false;
        }
        V("refreshBtnStateOnHolderVisible");
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null) {
            return false;
        }
        int iLIZIZ = C2255231D8s.LIZIZ(aweme.getAid());
        if (iLIZIZ == 0) {
            final String aid = aweme.getAid();
            if (!AccountProxyService.userService().isLogin()) {
                observableObserveOn = Observable.just(1).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            } else {
                final Observable observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.1D8x
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return Integer.valueOf(C412070Fz0.LIZLLL(RPStorageRepo.LIZ(), aid, 1));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
                if (C412070Fz0.LIZIZ(RPStorageRepo.LIZ())) {
                    observableObserveOn = observableFromCallable.observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                } else {
                    observableObserveOn = Observable.fromCallable(new Callable() { // from class: X.1D8y
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            RPStorageRepo.LIZ().LIZJ();
                            return Unit.INSTANCE;
                        }
                    }).flatMap(new AFunctionS479S0100000_48((Function1) new Function1<Unit, ObservableSource<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.pineapple.RPStorageHelper$queryPacketBtnStateAsync$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ ObservableSource<? extends Integer> invoke(Unit unit) {
                            Unit it = unit;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return observableFromCallable;
                        }
                    }, 24)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                }
            }
            C03WC.LIZ(observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 302), 70), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(498), 70)), this.i);
        } else {
            if (iLIZIZ == 1) {
                b0(iLIZIZ);
                return true;
            }
            if (iLIZIZ == 2 && !z) {
                b0(iLIZIZ);
                return true;
            }
        }
        return true;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        LifecycleOwner lifecycleOwner;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        if (!this.j.get()) {
            Context context = getView().getContext();
            if ((context instanceof FragmentActivity) && (lifecycleOwner = (ComponentActivity) context) != null) {
                LifecycleOwner lifecycleOwner2 = this.videoItemParams.feedItemFragment;
                if (lifecycleOwner2 != null) {
                    lifecycleOwner = lifecycleOwner2;
                }
                this.j.set(true);
                ThreadUtils.runOnUiThread(new ARunnableS360S0100000_24(new C1074300dxB(lifecycleOwner, new ALambdaS879S0100000_48(this, 389)), 11));
                C1D91 c1d91 = new C1D91();
                c1d91.LIZ = lifecycleOwner;
                RelationRPServiceImpl.LIZ.LJIIJ(c1d91).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 299), 70), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(496), 70));
            }
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.b.observe(fragment, new AObserverS274S0100000_48(this, 25));
        ((C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment)).s.observe(fragment, new AObjectS183S0100000_48(this, 60));
        feedItemFragmentVM.L4.observe(fragment, new AObserverS274S0100000_48(this, 26));
        feedItemFragmentVM.K4.observe(fragment, new AObserverS274S0100000_48(this, 27));
        feedItemFragmentVM.Q5.observe(fragment, new C510600JtX(new ALambdaS932S0100000_48(this, 300)));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onBindSafe(qModel);
        EventBusWrapper.register(this);
        String aid = null;
        if (!this.n) {
            this.n = true;
            ViewExtentionKt.LIZ(getView());
            ViewExtensionFunctionsKt.onDebounceClick(700L, getView(), new ALambdaS932S0100000_48(this, 298));
            RoundCornerFrameLayout roundCornerFrameLayoutT = T();
            if (roundCornerFrameLayoutT != null) {
                roundCornerFrameLayoutT.setRadius(C901003Xh.LIZ(6.0f));
            }
            int height = RPBtnSettings.LIZ().getHeight();
            if (height > 0) {
                RoundCornerFrameLayout roundCornerFrameLayoutT2 = T();
                if (roundCornerFrameLayoutT2 != null) {
                    layoutParams = roundCornerFrameLayoutT2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.height = UnitUtils.dp2px(height);
                    RoundCornerFrameLayout roundCornerFrameLayoutT3 = T();
                    if (roundCornerFrameLayoutT3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundCornerFrameLayoutT3, marginLayoutParams);
                    }
                }
            }
            int fontSize = RPBtnSettings.LIZ().getFontSize();
            if (fontSize > 0 && (textView = (TextView) this.a.getValue()) != null) {
                textView.setTextSize(1, fontSize);
            }
        }
        Aweme aweme = this.videoItemParams.getAweme();
        RelationRPServiceImpl relationRPServiceImpl = RelationRPServiceImpl.LIZ;
        RPType rPTypeLJIIL = relationRPServiceImpl.LJIIL(aweme);
        this.l = rPTypeLJIIL;
        if (RPType.NIL == rPTypeLJIIL) {
            return;
        }
        C19423810sD c19423810sD = new C19423810sD(aweme);
        C1D93 c1d93LJ = relationRPServiceImpl.LJ(c19423810sD);
        if (c1d93LJ != null) {
            a0(c1d93LJ.LIZIZ);
        } else {
            a0(0);
            C03WC.LIZ(relationRPServiceImpl.LIZJ(c19423810sD).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 301), 70), new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(497), 70)), this.i);
        }
        if (W()) {
            if (aweme != null) {
                aid = aweme.getAid();
            }
            int iLIZIZ = C2255231D8s.LIZIZ(aid);
            if (iLIZIZ != 0 && iLIZIZ != 1) {
                RoundCornerFrameLayout roundCornerFrameLayoutT4 = T();
                if (roundCornerFrameLayoutT4 != null) {
                    roundCornerFrameLayoutT4.setVisibility(0);
                    return;
                }
                return;
            }
            RoundCornerFrameLayout roundCornerFrameLayoutT5 = T();
            if (roundCornerFrameLayoutT5 == null) {
                return;
            }
            roundCornerFrameLayoutT5.setVisibility(8);
            return;
        }
        RoundCornerFrameLayout roundCornerFrameLayoutT6 = T();
        if (roundCornerFrameLayoutT6 == null) {
            return;
        }
        roundCornerFrameLayoutT6.setVisibility(0);
    }

    public final void a0(int i) {
        Pair pair;
        boolean z;
        String text;
        this.f11585m = i;
        Lazy lazy = RPBtnSettings.LIZ;
        RPType type = this.l;
        Intrinsics.checkNotNullParameter(type, "type");
        if (i != 1) {
            if (i != 4) {
                if (i != 5) {
                    if (C774750UKo.LIZ[type.ordinal()] == 1) {
                        BtnStateConfig notOpenStateSelf = RPBtnSettings.LIZ().getNotOpenStateSelf();
                        BtnStateConfig notOpenStateSelf2 = RPBtnSettings.LIZJ.getNotOpenStateSelf();
                        if (notOpenStateSelf2 == null) {
                            notOpenStateSelf2 = new BtnStateConfig();
                        }
                        pair = TuplesKt.to(notOpenStateSelf, notOpenStateSelf2);
                    } else {
                        BtnStateConfig notOpenState = RPBtnSettings.LIZ().getNotOpenState();
                        BtnStateConfig notOpenState2 = RPBtnSettings.LIZJ.getNotOpenState();
                        if (notOpenState2 == null) {
                            notOpenState2 = new BtnStateConfig();
                        }
                        pair = TuplesKt.to(notOpenState, notOpenState2);
                    }
                } else {
                    BtnStateConfig expiredState = RPBtnSettings.LIZ().getExpiredState();
                    BtnStateConfig expiredState2 = RPBtnSettings.LIZJ.getExpiredState();
                    if (expiredState2 == null) {
                        expiredState2 = new BtnStateConfig();
                    }
                    pair = TuplesKt.to(expiredState, expiredState2);
                }
            } else {
                BtnStateConfig exhaustedState = RPBtnSettings.LIZ().getExhaustedState();
                BtnStateConfig exhaustedState2 = RPBtnSettings.LIZJ.getExhaustedState();
                if (exhaustedState2 == null) {
                    exhaustedState2 = new BtnStateConfig();
                }
                pair = TuplesKt.to(exhaustedState, exhaustedState2);
            }
        } else {
            BtnStateConfig openedState = RPBtnSettings.LIZ().getOpenedState();
            BtnStateConfig openedState2 = RPBtnSettings.LIZJ.getOpenedState();
            if (openedState2 == null) {
                openedState2 = new BtnStateConfig();
            }
            pair = TuplesKt.to(openedState, openedState2);
        }
        BtnStateConfig btnStateConfig = (BtnStateConfig) pair.getFirst();
        if (btnStateConfig == null) {
            btnStateConfig = (BtnStateConfig) pair.getSecond();
        } else {
            String text2 = btnStateConfig.getText();
            if (text2 == null || text2.length() == 0) {
                btnStateConfig.setText(((BtnStateConfig) pair.getSecond()).getText());
            }
        }
        TextView textView = (TextView) this.a.getValue();
        if (textView != null) {
            String text3 = btnStateConfig.getText();
            if (text3 != null && text3.length() != 0) {
                text = btnStateConfig.getText();
            } else {
                text = "领小游戏分享红包";
            }
            textView.setText(text);
        }
        View view = (View) this.b.getValue();
        if (view != null) {
            ViewExtentionKt.LIZIZ(view, btnStateConfig.getNeedIcon());
        }
        if (btnStateConfig.getNeedIcon()) {
            String iconUrl = btnStateConfig.getIconUrl();
            if (iconUrl != null && !StringsKt__StringsKt.isBlank(iconUrl)) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.b.getValue();
                if (simpleDraweeView != null) {
                    simpleDraweeView.setImageURI(iconUrl);
                }
            } else {
                SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) this.b.getValue();
                if (simpleDraweeView2 != null) {
                    simpleDraweeView2.setActualImageResource(R.drawable.__res_0x7f08529f);
                }
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().appContext(), R.color.__res_0x7f0616c1);
        String bgColor = btnStateConfig.getBgColor();
        if (bgColor != null && bgColor.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnStateConfig.getBgColor());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin1.rpf", "swbtdis1sta1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        View view2 = (View) this.d.getValue();
        if (view2 != null) {
            view2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().appContext(), R.color.ConstTextInverse);
        String textColor = btnStateConfig.getTextColor();
        if (textColor != null && textColor.length() != 0) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnStateConfig.getTextColor());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pin1.rpf", "swbtdis1sta1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TextView textView2 = (TextView) this.a.getValue();
        if (textView2 != null) {
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        }
    }
}
