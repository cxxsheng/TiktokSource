package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C08OV;
import X.C1130850fQO;
import X.C1131490fRQ;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19AG;
import X.C19AK;
import X.C19AV;
import X.C21398218ht;
import X.C21537019Af;
import X.C412490Fzg;
import X.C929260aBF;
import X.C958803iB;
import X.C969303js;
import X.C996003oB;
import X.InterfaceC1141280fhD;
import X.InterfaceC21537519Ak;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS95S0200000_44;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardNativePendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantGuideView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IEcomPendant;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.MainPendantStyle;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedAdRewardNativePendantManager implements C19AG, InterfaceC1141280fhD {
    public final Aweme a;
    public final InspireInfo b;
    public final ViewGroup c;
    public final Fragment d;
    public final boolean e;
    public final FeedAdRewardPendantShowStyle f;
    public final IEcomPendant g;
    public FeedAdRewardPendantGuideView h;
    public final TransmitHandler i;
    public AObjectS95S0200000_44 j;

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() {
    }

    public final Activity LIZLLL() {
        Context context = this.c.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    public final void LJFF() {
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<C929260aBF> c1673830tYA;
        AObjectS95S0200000_44 aObjectS95S0200000_44 = this.j;
        if (aObjectS95S0200000_44 != null && (c1673740tY1LIZ = C08OV.LIZ(this.d, 6)) != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
            c1673830tYA.removeObserver(aObjectS95S0200000_44);
        }
        this.j = null;
    }

    public final void LJ() {
        C1130850fQO c1130850fQOLJFF;
        IEcomPendant iEcomPendant;
        IEcomPendant iEcomPendant2 = this.g;
        if (iEcomPendant2 != null) {
            iEcomPendant2.LIZJ(MainPendantStyle.WATCH_VIDEO, LIZLLL());
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null && !Intrinsics.areEqual(topActivity, LIZLLL()) && (topActivity instanceof FragmentActivity) && (iEcomPendant = this.g) != null) {
            iEcomPendant.LJIIIZ(topActivity);
        }
        IEcomPendant iEcomPendant3 = this.g;
        if (iEcomPendant3 != null && (c1130850fQOLJFF = iEcomPendant3.LJFF()) != null) {
            c1130850fQOLJFF.LJIILL = null;
        }
    }

    @Override // X.C19AG
    public final void release() {
        FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.h;
        if (feedAdRewardPendantGuideView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, feedAdRewardPendantGuideView);
            feedAdRewardPendantGuideView.setCallback(null);
        }
        this.h = null;
        LJ();
        IEcomPendant iEcomPendant = this.g;
        if (iEcomPendant != null) {
            iEcomPendant.release();
        }
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
        LJFF();
    }

    @Override // X.C19AG
    public final void LIZIZ(final Function0<Unit> startTimer) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1673830tYA<C929260aBF> c1673830tYA;
        Intrinsics.checkNotNullParameter(startTimer, "startTimer");
        if (C19AK.LIZ() && this.f == FeedAdRewardPendantShowStyle.SHOW_GUIDE) {
            FeedAdRewardPendantGuideView feedAdRewardPendantGuideViewLIZ = C19AV.LIZ(this.b.getStyleType(), this.c.getContext());
            if (feedAdRewardPendantGuideViewLIZ != null) {
                this.h = feedAdRewardPendantGuideViewLIZ;
                IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
                FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.h;
                if (feedAdRewardPendantGuideView != null) {
                    feedAdRewardPendantGuideView.LIZ(new C21537019Af(iPendantConfigLIZ.getCenterX(), iPendantConfigLIZ.getCenterY(), this.b.getInspireTime(), this.b.getInspireNum(), this.b.getStyleType(), this.b.getMaskGuideText(), this.b.getMaskGuideSubText()));
                }
                AObjectS95S0200000_44 aObjectS95S0200000_44 = new AObjectS95S0200000_44(this, startTimer, 19);
                this.j = aObjectS95S0200000_44;
                C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.d, 6);
                if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
                    c1673830tYA.observe(this.d, aObjectS95S0200000_44, false);
                }
                FeedAdRewardPendantGuideView feedAdRewardPendantGuideView2 = this.h;
                if (feedAdRewardPendantGuideView2 != null) {
                    feedAdRewardPendantGuideView2.setCallback(new InterfaceC21537519Ak() { // from class: X.19AQ
                        @Override // X.InterfaceC21537519Ak
                        public final void LIZIZ() {
                            this.LIZ.LJFF();
                            this.LIZ.LJI(startTimer);
                        }

                        @Override // X.InterfaceC21537519Ak
                        public final void LIZ() {
                            FeedAdRewardNativePendantManager feedAdRewardNativePendantManager = this.LIZ;
                            FeedAdRewardPendantGuideView feedAdRewardPendantGuideView3 = feedAdRewardNativePendantManager.h;
                            if (feedAdRewardPendantGuideView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(feedAdRewardNativePendantManager.c, feedAdRewardPendantGuideView3);
                                feedAdRewardPendantGuideView3.setCallback(null);
                            }
                            feedAdRewardNativePendantManager.h = null;
                        }

                        @Override // X.InterfaceC21537519Ak
                        public final void onShow() {
                            AdLogService.LJI().onAdEventWithRefer("draw_ad", "othershow", AwemeRawAdExtensions.LIZIZ(this.LIZ.a), "easteregg_feed_inspire").LJIIIZ();
                        }
                    });
                }
                if (this.e) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.i1c);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.pr2);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                ViewGroup viewGroup = this.c;
                viewGroup.addView(this.h, viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) + 1, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
        }
        if (!C1131490fRQ.LIZIZ()) {
            LJI(startTimer);
        } else {
            this.i.postDelayed(new Runnable() { // from class: X.19AX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI(startTimer);
                }
            }, 2000L);
        }
    }

    public final void LJI(Function0<Unit> function0) {
        IEcomPendant iEcomPendant;
        C1130850fQO c1130850fQOLJFF;
        MutableLiveData<FeedAdRewardNativePendantV2State> mutableLiveData;
        IEcomPendant iEcomPendant2 = this.g;
        if (iEcomPendant2 != null) {
            iEcomPendant2.LIZJ(MainPendantStyle.ECOM, LIZLLL());
        }
        LruCache<Integer, WeakReference<C996003oB>> lruCache = C996003oB.f;
        Iterator it = ((ArrayList) C958803iB.LIZIZ()).iterator();
        while (it.hasNext()) {
            C996003oB c996003oB = (C996003oB) it.next();
            if (c996003oB != null) {
                MutableLiveData<InspireInfo> mutableLiveData2 = c996003oB.a;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(this.b);
                }
                MutableLiveData<FeedAdRewardPendantShowStyle> mutableLiveData3 = c996003oB.b;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.postValue(this.f);
                }
            }
        }
        if (this.b.getStyleType() == 3) {
            IEcomPendant iEcomPendant3 = this.g;
            if (iEcomPendant3 != null) {
                iEcomPendant3.LJIIJJI(IEcomPendant.ExtendAreaUIStyle.V2);
            }
            IEcomPendant iEcomPendant4 = this.g;
            if (iEcomPendant4 != null) {
                String str = String.format(C21398218ht.LIZ(this.b.getPendantMainText(), "看%d秒本视频"), Arrays.copyOf(new Object[]{Integer.valueOf(this.b.getInspireTime())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = String.format(C21398218ht.LIZ(this.b.getPendantSubText(), "可得%d金币"), Arrays.copyOf(new Object[]{Integer.valueOf(this.b.getInspireNum())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                iEcomPendant4.LJI(str, str2, this.b.getPendantExtendShowSeconds(), false);
            }
            LruCache<Integer, WeakReference<C996003oB>> lruCache2 = C996003oB.f;
            Iterator it2 = ((ArrayList) C958803iB.LIZIZ()).iterator();
            while (it2.hasNext()) {
                C996003oB c996003oB2 = (C996003oB) it2.next();
                if (c996003oB2 != null && (mutableLiveData = c996003oB2.e) != null) {
                    mutableLiveData.postValue(FeedAdRewardNativePendantV2State.START);
                }
            }
        } else {
            IEcomPendant iEcomPendant5 = this.g;
            if (iEcomPendant5 != null) {
                iEcomPendant5.LJIIJJI(IEcomPendant.ExtendAreaUIStyle.V1);
            }
            IEcomPendant iEcomPendant6 = this.g;
            if (iEcomPendant6 != null) {
                String pendantMainText = this.b.getPendantMainText();
                String string = LIZLLL().getString(R.string.__res_0x7f112f56, Integer.valueOf(this.b.getInspireTime()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strLIZ = C21398218ht.LIZ(pendantMainText, string);
                String pendantSubText = this.b.getPendantSubText();
                String string2 = LIZLLL().getString(R.string.__res_0x7f112f55);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                iEcomPendant6.LJI(strLIZ, C21398218ht.LIZ(pendantSubText, string2), 3, false);
            }
        }
        IEcomPendant iEcomPendant7 = this.g;
        if (iEcomPendant7 != null) {
            iEcomPendant7.LIZLLL("");
        }
        String pendantOpenUrl = this.b.getPendantOpenUrl();
        if (pendantOpenUrl != null && pendantOpenUrl.length() != 0 && (iEcomPendant = this.g) != null && (c1130850fQOLJFF = iEcomPendant.LJFF()) != null) {
            c1130850fQOLJFF.LJIILL = new ACListenerS57S0100000_20(this, 150);
        }
        function0.invoke();
        AdLogService.LJI().onAdEventWithRefer("draw_ad", "othershow", AwemeRawAdExtensions.LIZIZ(this.a), "pendant_feed_inspire").LJIIIZ();
    }

    @Override // X.C19AG
    public final void LIZJ(boolean z, C412490Fzg c412490Fzg) {
        MutableLiveData<FeedAdRewardNativePendantV2State> mutableLiveData;
        MutableLiveData<C412490Fzg> mutableLiveData2;
        if (z && c412490Fzg != null) {
            LruCache<Integer, WeakReference<C996003oB>> lruCache = C996003oB.f;
            Iterator it = ((ArrayList) C958803iB.LIZIZ()).iterator();
            while (it.hasNext()) {
                C996003oB c996003oB = (C996003oB) it.next();
                if (c996003oB != null && (mutableLiveData2 = c996003oB.d) != null) {
                    mutableLiveData2.postValue(c412490Fzg);
                }
            }
            if (this.b.getStyleType() == 3) {
                IEcomPendant iEcomPendant = this.g;
                if (iEcomPendant != null) {
                    String str = String.format(C21398218ht.LIZ(this.b.getPendantExtendFinishText(), "+%d金币已到账"), Arrays.copyOf(new Object[]{Integer.valueOf(c412490Fzg.LIZ())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    iEcomPendant.LJI(str, C21398218ht.LIZ(this.b.getPendantExtendFinishSubText(), "继续上滑看更多视频"), this.b.getPendantExtendShowSeconds(), false);
                }
                this.i.postDelayed(new Runnable() { // from class: X.19AZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ();
                    }
                }, this.b.getPendantExtendShowSeconds() * 1000);
                LruCache<Integer, WeakReference<C996003oB>> lruCache2 = C996003oB.f;
                Iterator it2 = ((ArrayList) C958803iB.LIZIZ()).iterator();
                while (it2.hasNext()) {
                    C996003oB c996003oB2 = (C996003oB) it2.next();
                    if (c996003oB2 != null && (mutableLiveData = c996003oB2.e) != null) {
                        mutableLiveData.postValue(FeedAdRewardNativePendantV2State.FINISH);
                    }
                }
                return;
            }
            IEcomPendant iEcomPendant2 = this.g;
            if (iEcomPendant2 != null) {
                String string = LIZLLL().getString(R.string.__res_0x7f112f58);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = LIZLLL().getString(R.string.__res_0x7f112f57);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                iEcomPendant2.LJI(string, string2, 3, false);
            }
            this.i.postDelayed(new Runnable() { // from class: X.19Aa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            }, PageSessionHandleDelay.DEFAULT);
            return;
        }
        this.i.post(new Runnable() { // from class: X.19AY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        });
    }

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f, long j) {
        FeedAdRewardNativePendantV2State value;
        MutableLiveData<FeedAdRewardNativePendantV2State> mutableLiveData;
        MutableLiveData<FeedAdRewardNativePendantV2State> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveDataLJIIJ;
        MutableLiveData<C969303js> mutableLiveData3;
        LruCache<Integer, WeakReference<C996003oB>> lruCache = C996003oB.f;
        Iterator it = ((ArrayList) C958803iB.LIZIZ()).iterator();
        while (it.hasNext()) {
            C996003oB c996003oB = (C996003oB) it.next();
            if (c996003oB != null && (mutableLiveData3 = c996003oB.c) != null) {
                mutableLiveData3.postValue(new C969303js(j, f));
            }
        }
        if (this.b.getStyleType() == 3) {
            IEcomPendant iEcomPendant = this.g;
            if ((iEcomPendant == null || (mutableLiveDataLJIIJ = iEcomPendant.LJIIJ()) == null || !Intrinsics.areEqual(mutableLiveDataLJIIJ.getValue(), Boolean.TRUE)) && j >= 1000) {
                LruCache<Integer, WeakReference<C996003oB>> lruCache2 = C996003oB.f;
                Iterator it2 = ((ArrayList) C958803iB.LIZIZ()).iterator();
                while (it2.hasNext()) {
                    C996003oB c996003oB2 = (C996003oB) it2.next();
                    if (c996003oB2 != null && (mutableLiveData2 = c996003oB2.e) != null) {
                        value = mutableLiveData2.getValue();
                    } else {
                        value = null;
                    }
                    FeedAdRewardNativePendantV2State feedAdRewardNativePendantV2State = FeedAdRewardNativePendantV2State.IN_PROGRESS;
                    if (value != feedAdRewardNativePendantV2State && c996003oB2 != null && (mutableLiveData = c996003oB2.e) != null) {
                        mutableLiveData.postValue(feedAdRewardNativePendantV2State);
                    }
                }
                return;
            }
            IEcomPendant iEcomPendant2 = this.g;
            if (iEcomPendant2 != null) {
                String str = String.format(C21398218ht.LIZ(this.b.getPendantMainText(), "看%d秒本视频"), Arrays.copyOf(new Object[]{Long.valueOf(this.b.getInspireTime() - (j / 1000))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = String.format(C21398218ht.LIZ(this.b.getPendantSubText(), "可得%d金币"), Arrays.copyOf(new Object[]{Integer.valueOf(this.b.getInspireNum())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                iEcomPendant2.LJIIIIZZ(str, str2, IEcomPendant.ExtendAreaTextUpdateAnimationType.DIRECTLY);
                return;
            }
            return;
        }
        IEcomPendant iEcomPendant3 = this.g;
        if (iEcomPendant3 != null) {
            iEcomPendant3.setProgress(f);
        }
    }

    @Override // X.C19AG
    public final void LIZ(final Activity activity, final Function0<Unit> startTimer, final Function0<Unit> stopTimer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startTimer, "startTimer");
        Intrinsics.checkNotNullParameter(stopTimer, "stopTimer");
        this.i.postDelayed(new Runnable() { // from class: X.03o9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivity;
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                IEcomPendant iEcomPendant = this.g;
                if (iEcomPendant != null) {
                    iEcomPendant.show(activity);
                }
                LruCache<Integer, WeakReference<C996003oB>> lruCache = C996003oB.f;
                Activity activity2 = activity;
                if (activity2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity2;
                } else {
                    fragmentActivity = null;
                }
                C996003oB c996003oBLIZ = C958803iB.LIZ(fragmentActivity);
                if (c996003oBLIZ != null) {
                    c996003oBLIZ.a.postValue(this.b);
                }
                ComponentCallbacks2 componentCallbacks2 = activity;
                if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    final Function0<Unit> function0 = startTimer;
                    final Function0<Unit> function02 = stopTimer;
                    final Activity activity3 = activity;
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03VW
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_RESUME) {
                                onResume();
                            } else if (event == Lifecycle.Event.ON_PAUSE) {
                                onPause();
                            } else if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                        public final void onPause() {
                            function02.invoke();
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                        public final void onResume() {
                            function0.invoke();
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            LifecycleOwner lifecycleOwner2;
                            Lifecycle lifecycle2;
                            ComponentCallbacks2 componentCallbacks22 = activity3;
                            if ((componentCallbacks22 instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) componentCallbacks22) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                                lifecycle2.removeObserver(this);
                            }
                        }
                    });
                }
            }
        }, 500L);
    }

    public FeedAdRewardNativePendantManager(Aweme aweme, InspireInfo inspireInfo, ViewGroup rootView, Fragment fragment, boolean z, FeedAdRewardPendantShowStyle pendantShowStyle) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(inspireInfo, "inspireInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pendantShowStyle, "pendantShowStyle");
        this.a = aweme;
        this.b = inspireInfo;
        this.c = rootView;
        this.d = fragment;
        this.e = z;
        this.f = pendantShowStyle;
        IEcomPendant iEcomPendantLJIIL = EcomPendantImpl.LJIIL();
        if (iEcomPendantLJIIL != null) {
            if (!iEcomPendantLJIIL.isInitialized()) {
                iEcomPendantLJIIL.LJII(AFLambdaS297S0000000_1.get$arr$(800));
            }
        } else {
            iEcomPendantLJIIL = null;
        }
        this.g = iEcomPendantLJIIL;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedAdRewardNativePendantManager_<init>_handler");
        this.i = transmitHandler;
    }
}
