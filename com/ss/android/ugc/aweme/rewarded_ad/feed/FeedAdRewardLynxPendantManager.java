package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C08OV;
import X.C1223610hq0;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19AD;
import X.C19AG;
import X.C19AK;
import X.C19AT;
import X.C19AV;
import X.C21537019Af;
import X.C412490Fzg;
import X.C929260aBF;
import X.InterfaceC1141280fhD;
import X.InterfaceC1223620hq1;
import X.InterfaceC21537519Ak;
import Y.AObjectS181S0100000_44;
import Y.AObjectS95S0200000_44;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.FeedAdRewardComponentData;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantGuideView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS67S0100100_44;
import kotlin.jvm.internal.ALambdaS67S0210000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedAdRewardLynxPendantManager implements C19AG, InterfaceC1141280fhD {
    public final Aweme a;
    public final InspireInfo b;
    public final ViewGroup c;
    public final Fragment d;
    public final boolean e;
    public final FeedAdRewardPendantShowStyle f;
    public final TransmitHandler g;
    public FeedAdRewardPendantGuideView h;
    public AObjectS95S0200000_44 i;
    public AObjectS181S0100000_44 j;
    public C19AT k;

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() {
    }

    public final Activity LIZLLL() {
        Context context = this.c.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    public final void LJ() {
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<C929260aBF> c1673830tYA;
        AObjectS95S0200000_44 aObjectS95S0200000_44 = this.i;
        if (aObjectS95S0200000_44 != null && (c1673740tY1LIZ = C08OV.LIZ(this.d, 6)) != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
            c1673830tYA.removeObserver(aObjectS95S0200000_44);
        }
        this.i = null;
    }

    @Override // X.C19AG
    public final void release() {
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<C929260aBF> c1673830tYA;
        FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.h;
        if (feedAdRewardPendantGuideView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, feedAdRewardPendantGuideView);
            feedAdRewardPendantGuideView.setCallback(null);
        }
        this.h = null;
        int i = FeedAdRewardLynxPendant.j;
        FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
        if (feedAdRewardLynxPendantLIZ != null) {
            C19AT c19at = this.k;
            if (c19at != null) {
                feedAdRewardLynxPendantLIZ.i.remove(c19at);
            }
            feedAdRewardLynxPendantLIZ.setVisibility(8);
        }
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        LJ();
        AObjectS181S0100000_44 aObjectS181S0100000_44 = this.j;
        if (aObjectS181S0100000_44 != null && (c1673740tY1LIZ = C08OV.LIZ(this.d, 6)) != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
            c1673830tYA.removeObserver(aObjectS181S0100000_44);
        }
        this.j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.19AT, java.lang.Object] */
    public final void LJFF(Function0<Unit> function0) {
        C1673830tYA<C929260aBF> c1673830tYA;
        int i = FeedAdRewardLynxPendant.j;
        final FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
        if (feedAdRewardLynxPendantLIZ == null) {
            return;
        }
        ?? r1 = new InterfaceC1223620hq1() { // from class: X.19AT
            @Override // X.InterfaceC1223620hq1
            public final void LIZ(int i2) throws JSONException {
                boolean z;
                FeedAdRewardLynxPendant feedAdRewardLynxPendant = feedAdRewardLynxPendantLIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("awemeId", this.a.getAid());
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.putOpt("visible", Boolean.valueOf(z));
                feedAdRewardLynxPendant.LIZLLL("inspire.feedAdRewardPendantOnVisibilityChange", jSONObject);
            }
        };
        feedAdRewardLynxPendantLIZ.i.add(r1);
        this.k = r1;
        feedAdRewardLynxPendantLIZ.setVisibility(0);
        function0.invoke();
        AdLogService.LJI().onAdEventWithRefer("draw_ad", "othershow", AwemeRawAdExtensions.LIZIZ(this.a), "pendant_feed_inspire").LJIIIZ();
        AObjectS181S0100000_44 aObjectS181S0100000_44 = new AObjectS181S0100000_44(this, 230);
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.d, 6);
        if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
            c1673830tYA.observe(this.d, aObjectS181S0100000_44, false);
        }
        this.j = aObjectS181S0100000_44;
    }

    @Override // X.C19AG
    public final void LIZIZ(final Function0<Unit> startTimer) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1673830tYA<C929260aBF> c1673830tYA;
        Intrinsics.checkNotNullParameter(startTimer, "startTimer");
        int i = FeedAdRewardLynxPendant.j;
        C19AD.LIZ(C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k));
        if (C19AK.LIZ() && this.f == FeedAdRewardPendantShowStyle.SHOW_GUIDE) {
            FeedAdRewardPendantGuideView feedAdRewardPendantGuideViewLIZ = C19AV.LIZ(this.b.getStyleType(), this.c.getContext());
            if (feedAdRewardPendantGuideViewLIZ != null) {
                this.h = feedAdRewardPendantGuideViewLIZ;
                FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
                if (feedAdRewardLynxPendantLIZ != null) {
                    ViewGroup.LayoutParams layoutParams = feedAdRewardLynxPendantLIZ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.h;
                    if (feedAdRewardPendantGuideView != null) {
                        feedAdRewardPendantGuideView.LIZ(new C21537019Af(layoutParams2.leftMargin, layoutParams2.topMargin, this.b.getInspireTime(), this.b.getInspireNum(), this.b.getStyleType(), this.b.getMaskGuideText(), this.b.getMaskGuideSubText()));
                    }
                    AObjectS95S0200000_44 aObjectS95S0200000_44 = new AObjectS95S0200000_44(this, startTimer, 17);
                    C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.d, 6);
                    if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
                        c1673830tYA.observe(this.d, aObjectS95S0200000_44, false);
                    }
                    this.i = aObjectS95S0200000_44;
                    FeedAdRewardPendantGuideView feedAdRewardPendantGuideView2 = this.h;
                    if (feedAdRewardPendantGuideView2 != null) {
                        feedAdRewardPendantGuideView2.setCallback(new InterfaceC21537519Ak() { // from class: X.19AP
                            @Override // X.InterfaceC21537519Ak
                            public final void LIZIZ() {
                                this.LIZ.LJ();
                                this.LIZ.LJFF(startTimer);
                            }

                            @Override // X.InterfaceC21537519Ak
                            public final void LIZ() {
                                FeedAdRewardLynxPendantManager feedAdRewardLynxPendantManager = this.LIZ;
                                FeedAdRewardPendantGuideView feedAdRewardPendantGuideView3 = feedAdRewardLynxPendantManager.h;
                                if (feedAdRewardPendantGuideView3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(feedAdRewardLynxPendantManager.c, feedAdRewardPendantGuideView3);
                                    feedAdRewardPendantGuideView3.setCallback(null);
                                }
                                feedAdRewardLynxPendantManager.h = null;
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
        }
        LJFF(startTimer);
    }

    @Override // X.C19AG
    public final void LIZJ(boolean z, C412490Fzg c412490Fzg) {
        ALambdaS67S0210000_44 aLambdaS67S0210000_44 = new ALambdaS67S0210000_44(this, z, c412490Fzg, 2);
        Activity topActivity = ActivityStack.getTopActivity();
        if (Intrinsics.areEqual(LIZLLL(), topActivity)) {
            int i = FeedAdRewardLynxPendant.j;
            FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
            if (feedAdRewardLynxPendantLIZ != null) {
                aLambdaS67S0210000_44.invoke(feedAdRewardLynxPendantLIZ);
                return;
            }
            return;
        }
        int i2 = FeedAdRewardLynxPendant.j;
        FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ2 = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
        if (feedAdRewardLynxPendantLIZ2 != null) {
            aLambdaS67S0210000_44.invoke(feedAdRewardLynxPendantLIZ2);
        }
        FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ3 = C1223610hq0.LIZ(topActivity, R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
        if (feedAdRewardLynxPendantLIZ3 == null) {
            return;
        }
        aLambdaS67S0210000_44.invoke(feedAdRewardLynxPendantLIZ3);
    }

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f, long j) {
        ALambdaS67S0100100_44 aLambdaS67S0100100_44 = new ALambdaS67S0100100_44(this, j, 6);
        Activity topActivity = ActivityStack.getTopActivity();
        if (Intrinsics.areEqual(LIZLLL(), topActivity)) {
            int i = FeedAdRewardLynxPendant.j;
            FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
            if (feedAdRewardLynxPendantLIZ != null) {
                aLambdaS67S0100100_44.invoke(feedAdRewardLynxPendantLIZ);
                return;
            }
            return;
        }
        int i2 = FeedAdRewardLynxPendant.j;
        FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ2 = C1223610hq0.LIZ(LIZLLL(), R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
        if (feedAdRewardLynxPendantLIZ2 != null) {
            aLambdaS67S0100100_44.invoke(feedAdRewardLynxPendantLIZ2);
        }
        FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ3 = C1223610hq0.LIZ(topActivity, R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
        if (feedAdRewardLynxPendantLIZ3 == null) {
            return;
        }
        aLambdaS67S0100100_44.invoke(feedAdRewardLynxPendantLIZ3);
    }

    @Override // X.C19AG
    public final void LIZ(final Activity activity, final Function0<Unit> startTimer, final Function0<Unit> stopTimer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startTimer, "startTimer");
        Intrinsics.checkNotNullParameter(stopTimer, "stopTimer");
        this.g.postDelayed(new Runnable() { // from class: X.19AF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                int i = FeedAdRewardLynxPendant.j;
                FeedAdRewardLynxPendant feedAdRewardLynxPendantLIZ = C1223610hq0.LIZ(activity, R.id.idh, FeedAdRewardLynxPendant.j, FeedAdRewardLynxPendant.k);
                if (feedAdRewardLynxPendantLIZ == null) {
                    return;
                }
                feedAdRewardLynxPendantLIZ.LIZ(this.b.getTemplateUrl());
                FeedAdRewardLynxPendantManager feedAdRewardLynxPendantManager = this;
                Aweme aweme = feedAdRewardLynxPendantManager.a;
                FeedAdRewardComponentData componentData = feedAdRewardLynxPendantManager.b.getComponentData();
                String json = null;
                if (componentData != null) {
                    json = componentData.toJson();
                }
                feedAdRewardLynxPendantLIZ.LIZIZ(aweme, json);
                feedAdRewardLynxPendantLIZ.LIZJ(this.a, true);
                feedAdRewardLynxPendantLIZ.setVisibility(0);
                ComponentCallbacks2 componentCallbacks2 = activity;
                if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    final Function0<Unit> function0 = startTimer;
                    final Function0<Unit> function02 = stopTimer;
                    final Activity activity2 = activity;
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03VV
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
                            ComponentCallbacks2 componentCallbacks22 = activity2;
                            if ((componentCallbacks22 instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) componentCallbacks22) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                                lifecycle2.removeObserver(this);
                            }
                        }
                    });
                }
            }
        }, 500L);
    }

    public FeedAdRewardLynxPendantManager(Aweme aweme, InspireInfo inspireInfo, ViewGroup rootView, Fragment fragment, boolean z, FeedAdRewardPendantShowStyle pendantShowStyle) {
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
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedAdRewardLynxPendantManager_<init>_handler");
        this.g = transmitHandler;
    }
}
