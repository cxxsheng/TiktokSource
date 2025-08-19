package com.ss.android.ugc.aweme.c2recommend.floatplayer.component;

import X.C0ME3;
import X.C1229730hzs;
import X.C1682640tmN;
import X.C1682660tmP;
import X.C1B8J;
import X.C1BBG;
import X.C1BBR;
import X.C1BI0;
import X.C1BN0;
import X.C383230Eta;
import X.InterfaceC1234520i7b;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.component.FloatPlayerComponent;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.model.HideReason;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.FloatWindowRootModule;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class FloatPlayerComponent extends C1B8J {
    public ViewGroup e;
    public C1682640tmN f;
    public Aweme g;
    public boolean i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8835m;
    public final QUIManager b = new QUIManager();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 167));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 166));
    public boolean h = true;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 165));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 261));
    public long l = -1;

    public final C1BI0 LJJIIJZLJL() {
        return (C1BI0) this.c.getValue();
    }

    public final boolean LJJIIZI() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && LJIILIIL().getFragment().isResumed()) {
            return true;
        }
        return false;
    }

    public final void LJJIJ(String str) {
        Aweme aweme;
        C1682640tmN c1682640tmN = this.f;
        if (c1682640tmN != null && (aweme = c1682640tmN.LIZ) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1BBR.LIZIZ(eventMapBuilderNewBuilder, C1BBR.LJI(LJIILIIL()));
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("report_reason", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("square_window_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.floatplayer.component.FloatPlayerComponent", "com.ss.android.ugc.aweme.c2recommend.floatplayer.component.FloatPlayerComponent", "mobWindowShow", "(Ljava/lang/String;)V", "0");
        }
    }

    public final void LJJIJIIJI(String str) {
        C1682640tmN c1682640tmN;
        Aweme aweme;
        if (this.l > 0 && (c1682640tmN = this.f) != null && (aweme = c1682640tmN.LIZ) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1BBR.LIZIZ(eventMapBuilderNewBuilder, C1BBR.LJI(LJIILIIL()));
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("report_reason", str);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.l);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("square_window_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.floatplayer.component.FloatPlayerComponent", "com.ss.android.ugc.aweme.c2recommend.floatplayer.component.FloatPlayerComponent", "mobWindowStayTime", "(Ljava/lang/String;)V", "0");
            this.l = -1L;
        }
    }

    public final void hide(String str) throws JSONException {
        Aweme aweme;
        LJJIIJZLJL().d.setValue(null);
        if (this.f != null && !this.h) {
            if (str != null) {
                LJJIJIIJI(str);
            }
            C1682660tmP value = LJJIIJZLJL().b.getValue();
            if (value != null && value.LIZ) {
                MutableLiveData<C1682660tmP> mutableLiveData = LJJIIJZLJL().b;
                C1682640tmN c1682640tmN = this.f;
                if (c1682640tmN != null) {
                    aweme = c1682640tmN.LIZ;
                } else {
                    aweme = null;
                }
                mutableLiveData.setValue(new C1682660tmP(false, aweme, null));
            }
            if (this.g != null) {
                this.b.unbind(FloatWindowRootModule.class);
                this.g = null;
            }
            LJJIIJZLJL().b.setValue(null);
            LJJIIJZLJL().c.setValue(null);
            ViewGroup viewGroup = this.e;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("windowContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            this.h = true;
            this.f = null;
            this.f8835m = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r7 != false) goto L22;
     */
    @Override // X.C1B8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.h
            if (r0 != 0) goto L7a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onVisibilityChanged---visible: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", isPlaying:"
            r1.append(r0)
            X.1BI0 r0 = r6.LJJIIJZLJL()
            androidx.lifecycle.MutableLiveData<X.0tmP> r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            X.0tmP r0 = (X.C1682660tmP) r0
            r3 = 0
            if (r0 == 0) goto L80
            boolean r0 = r0.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L2a:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0tmN r0 = r6.f
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L7d
            boolean r0 = r0.LIZIZ
            if (r0 != 0) goto L7d
            if (r7 == 0) goto L82
            boolean r0 = r6.LJJIIZI()
            if (r0 == 0) goto L68
            X.1BI0 r0 = r6.LJJIIJZLJL()
            androidx.lifecycle.MutableLiveData<X.0tmP> r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            X.0tmP r0 = (X.C1682660tmP) r0
            if (r0 == 0) goto L68
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L68
            X.1BI0 r0 = r6.LJJIIJZLJL()
            androidx.lifecycle.MutableLiveData<X.0tmP> r2 = r0.b
            X.0tmP r1 = new X.0tmP
            X.0tmN r0 = r6.f
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
        L62:
            r1.<init>(r4, r0, r3)
            r2.setValue(r1)
        L68:
            boolean r0 = r6.f8835m
            if (r0 != 0) goto L7a
            long r3 = r6.l
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L7a
            long r0 = java.lang.System.currentTimeMillis()
            r6.l = r0
        L7a:
            return
        L7b:
            r0 = r3
            goto L62
        L7d:
            if (r7 == 0) goto La8
            goto L68
        L80:
            r0 = r3
            goto L2a
        L82:
            X.1BI0 r0 = r6.LJJIIJZLJL()
            androidx.lifecycle.MutableLiveData<X.0tmP> r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            X.0tmP r0 = (X.C1682660tmP) r0
            if (r0 == 0) goto La8
            boolean r0 = r0.LIZ
            if (r0 != r4) goto La8
            X.1BI0 r0 = r6.LJJIIJZLJL()
            androidx.lifecycle.MutableLiveData<X.0tmP> r2 = r0.b
            X.0tmP r1 = new X.0tmP
            X.0tmN r0 = r6.f
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
        La2:
            r1.<init>(r5, r0, r3)
            r2.setValue(r1)
        La8:
            java.lang.String r0 = "leave_square"
            r6.LJJIJIIJI(r0)
            return
        Lae:
            r0 = r3
            goto La2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.floatplayer.component.FloatPlayerComponent.LJJIIJ(boolean):void");
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cw0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        QUIManager qUIManager = this.b;
        FloatWindowRootModule floatWindowRootModule = new FloatWindowRootModule(LJIILIIL());
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("windowContainer");
            viewGroup = null;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(floatWindowRootModule, context, LJIILIIL().getFragment(), false);
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("windowContainer");
            viewGroup2 = null;
        }
        viewGroup2.addView(this.b.rootView());
        FragmentActivity fragmentActivityRequireActivity = LJIILIIL().getFragment().requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BHy
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) throws JSONException {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_square") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                        final FloatPlayerComponent floatPlayerComponent = this.a;
                        if (floatPlayerComponent.f != null) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tmV
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Boolean boolValueOf;
                                    Aweme aweme;
                                    Aweme aweme2;
                                    IFeedViewHolder iFeedViewHolderHK;
                                    int currentVideoPosition;
                                    C1657820t8L c1657820t8LBh0;
                                    FloatPlayerComponent floatPlayerComponent2 = floatPlayerComponent;
                                    C1682640tmN c1682640tmN = floatPlayerComponent2.f;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("playData---isForcePause: ");
                                    Aweme aweme3 = null;
                                    iCommonHorizonView = null;
                                    ICommonHorizonView iCommonHorizonView = null;
                                    if (c1682640tmN != null) {
                                        boolValueOf = Boolean.valueOf(c1682640tmN.LIZIZ);
                                    } else {
                                        boolValueOf = null;
                                    }
                                    sb.append(boolValueOf);
                                    StringBuilderCache.release(sb);
                                    if (c1682640tmN != null && floatPlayerComponent2.LJJIIZI()) {
                                        MutableLiveData<C1682640tmN> mutableLiveData = floatPlayerComponent2.LJJIIJZLJL().c;
                                        C1682640tmN c1682640tmN2 = floatPlayerComponent2.f;
                                        if (c1682640tmN2 != null) {
                                            aweme = c1682640tmN2.LIZ;
                                        } else {
                                            aweme = null;
                                        }
                                        int iQP = 0;
                                        if (C21629519e6.LJJJIL(aweme)) {
                                            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) floatPlayerComponent2.d.getValue();
                                            if (interfaceC1682730tmW != null && (iFeedViewHolderHK = interfaceC1682730tmW.HK()) != null) {
                                                IFeedSlidesPhotosVM feedSlidesPhotosVM = iFeedViewHolderHK.getFeedSlidesPhotosVM();
                                                if (feedSlidesPhotosVM != null && (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null) {
                                                    currentVideoPosition = (int) iCommonHorizonView.getCurrentVideoPosition();
                                                } else {
                                                    currentVideoPosition = 0;
                                                }
                                                c1682640tmN.LJ = currentVideoPosition;
                                                if (iCommonHorizonView != null) {
                                                    iCommonHorizonView.isMusicBeatsDrive();
                                                }
                                            }
                                            InterfaceC1682730tmW interfaceC1682730tmW2 = (InterfaceC1682730tmW) floatPlayerComponent2.d.getValue();
                                            if (interfaceC1682730tmW2 != null) {
                                                iQP = interfaceC1682730tmW2.Hh1();
                                            }
                                            c1682640tmN.LIZLLL = iQP;
                                        } else {
                                            C1682640tmN c1682640tmN3 = floatPlayerComponent2.f;
                                            if (c1682640tmN3 != null) {
                                                aweme2 = c1682640tmN3.LIZ;
                                            } else {
                                                aweme2 = null;
                                            }
                                            if (C21629519e6.LJJLIIJ(aweme2)) {
                                                InterfaceC1682730tmW interfaceC1682730tmW3 = (InterfaceC1682730tmW) floatPlayerComponent2.d.getValue();
                                                if (interfaceC1682730tmW3 != null) {
                                                    C1682640tmN c1682640tmN4 = floatPlayerComponent2.f;
                                                    if (c1682640tmN4 != null) {
                                                        aweme3 = c1682640tmN4.LIZ;
                                                    }
                                                    iQP = interfaceC1682730tmW3.qP(aweme3);
                                                }
                                                c1682640tmN.LIZLLL = iQP;
                                            }
                                        }
                                        mutableLiveData.setValue(c1682640tmN);
                                    }
                                }
                            });
                            this.a.LJJIIJZLJL().a.setValue(null);
                            String str = C1693360u3f.LIZ;
                            C1682640tmN c1682640tmN = this.a.f;
                            Intrinsics.checkNotNull(c1682640tmN);
                            C1693360u3f.LJ = c1682640tmN.LIZ.getAid();
                            return;
                        }
                        if (!floatPlayerComponent.i) {
                            return;
                        }
                        floatPlayerComponent.LJIILIIL().M70(new C2206571BHo(false, HideReason.FloatWindow), IDispatcher.EventType.NONE);
                        this.a.i = false;
                        return;
                    }
                    if (!Intrinsics.areEqual(tabId, "homepage_hot") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        return;
                    }
                    this.a.hide("leave_square");
                }
            }, "homepage_hot_container");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.1BHT
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (!Intrinsics.areEqual(tabId, "homepage_home")) {
                        this.a.LJJIIJ(false);
                    }
                }
            }, "root");
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1BBG.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, NitaOptAB.OPEN_ALL));
        LJJIIJZLJL().a.observe(fragmentActivityRequireActivity, new C383230Eta(new ALambdaS930S0100000_46(this, 128)));
        LJJIIJZLJL().e.observe(fragmentActivityRequireActivity, new C383230Eta(new ALambdaS518S0200000_46(this, fragmentActivityRequireActivity, 24)));
        LJJIIJZLJL().f.observe(fragmentActivityRequireActivity, new C383230Eta(new ALambdaS518S0200000_46(this, fragmentActivityRequireActivity, 25)));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 129));
        LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new FloatPlayerComponent$observePreviewState$1(this, null));
        LJJIIJZLJL().g.observeForever(new C383230Eta(new ALambdaS930S0100000_46(this, 130)));
    }
}
