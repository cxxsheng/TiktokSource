package com.bytedance.android.shopping.store.tabkit;

import X.AbstractC601490Nbk;
import X.AbstractC603760NfP;
import X.C048J;
import X.C0B4Z;
import X.C0BG7;
import X.C337620D5h;
import X.C590950Mzq;
import X.C590960Mzr;
import X.C596470NKw;
import X.C598070NRa;
import X.C601480Nbj;
import X.C601510Nbm;
import X.C603250Nea;
import X.C603260Neb;
import X.C603270Nec;
import X.C603290Nee;
import X.C603310Neg;
import X.C603340Nej;
import X.C603350Nek;
import X.C603380Nen;
import X.C603390Neo;
import X.C603400Nep;
import X.C603440Net;
import X.C603490Ney;
import X.C603600Nf9;
import X.C603720NfL;
import X.C603740NfN;
import X.C603810NfU;
import X.C603820NfV;
import X.C603830NfW;
import X.C603840NfX;
import X.C603850NfY;
import X.C603860NfZ;
import X.C603970Nfk;
import X.C603980Nfl;
import X.C604010Nfo;
import X.C604030Nfq;
import X.C604070Nfu;
import X.C610960Nr1;
import X.InterfaceC603750NfO;
import X.InterfaceC603960Nfj;
import X.InterfaceC604270NgE;
import X.RunnableC603930Nfg;
import Y.ACListenerS3S1200000_6;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.ec.host.api.contact.IECContactService;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt$toBaseMetricEvent2$1;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt$toBaseMetricEvent2$3;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.android.shopping.store.tabkit.bridge.Result;
import com.bytedance.android.shopping.store.tabkit.events.ClickTopEvent;
import com.bytedance.android.shopping.store.tabkit.events.EcomStayTimeEvent;
import com.bytedance.android.shopping.store.tabkit.events.PageViewEvent;
import com.bytedance.android.shopping.store.tabkit.events.TabKitEventContext;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.android.shopping.store.tabkit.view.ECTabKitView;
import com.bytedance.android.shopping.store.tabkit.view.MixTabLayout;
import com.bytedance.android.shopping.store.tabkit.view.RightItemView;
import com.bytedance.android.shopping.store.tabkit.view.ScrollableViewPager;
import com.bytedance.android.shopping.store.tabkit.view.TabKitMainContainerView;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class TabKitPresenter extends QFragmentPresenter implements InterfaceC604270NgE, InterfaceC603960Nfj, ByteXGenericLifecycleObserver {
    public final LinkedList<View> A;
    public boolean B;
    public boolean C;
    public final IECContactService D;
    public final InterfaceC603750NfO a;
    public ScrollableViewPager b;
    public boolean c;
    public ECTabLayout d;
    public MixTabLayout e;
    public MixTabLayout f;
    public RightItemView g;
    public View h;
    public ECDraweeView i;
    public View j;
    public StatusView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f7279m;
    public boolean n;
    public C590950Mzq o;
    public ConstraintLayout p;
    public ECDraweeView q;
    public TabKitMainContainerView r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7280t;
    public final Lazy u;
    public final C603380Nen v;
    public final TransmitHandler w;
    public final RunnableC603930Nfg x;
    public boolean y;
    public final C603440Net z;

    @Override // X.InterfaceC603960Nfj
    public final void LJLIIIL(ScrollableViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final C603250Nea LLJLILLLLZIIL() {
        return this.a.uH();
    }

    @Override // X.InterfaceC604270NgE
    public final void LLILL() {
        QmiHandler.removeCallbacks2(this.w, this.x);
        this.y = false;
    }

    public final ECTabLayout LLJLIL() {
        ECTabLayout nativeTabLayout;
        MixTabLayout mixTabLayout = this.e;
        if (mixTabLayout == null || (nativeTabLayout = mixTabLayout.getNativeTabLayout()) == null) {
            return this.d;
        }
        return nativeTabLayout;
    }

    @Override // X.InterfaceC604270NgE
    public final int LLJJI() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.a) != null && (value = mutableLiveData.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ArrayList<ECLynxCard> arrayList;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (arrayList = c603250NeaLLJLILLLLZIIL.o) != null) {
            Iterator<ECLynxCard> it = arrayList.iterator();
            while (it.hasNext()) {
                ECLynxCard next = it.next();
                next.sendEventByJSON("H5_visibilityChange", new JSONObject().put("visible", false));
                next.sendEventByJSON("pageVisibilityChange", new JSONObject().put("visible", false));
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        ArrayList<ECLynxCard> arrayList;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (arrayList = c603250NeaLLJLILLLLZIIL.o) != null) {
            Iterator<ECLynxCard> it = arrayList.iterator();
            while (it.hasNext()) {
                ECLynxCard next = it.next();
                next.sendEventByJSON("H5_visibilityChange", new JSONObject().put("visible", true));
                next.sendEventByJSON("pageVisibilityChange", new JSONObject().put("visible", true));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Long l;
        LLJLILLLLZIIL();
        QmiHandler.removeCallbacks2(this.w, this.x);
        this.y = false;
        LLL();
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (l = c603250NeaLLJLILLLLZIIL.E) != null) {
            C603290Nee.LJ.remove(Long.valueOf(l.longValue()));
        }
    }

    public final void LLL() {
        Long l;
        TabKitEventContext tabKitEventContext;
        C603390Neo c603390Neo;
        Map<String, String> mapLJII;
        C603390Neo c603390Neo2;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (l = c603250NeaLLJLILLLLZIIL.n) != null) {
            long jLongValue = l.longValue();
            EcomStayTimeEvent ecomStayTimeEvent = new EcomStayTimeEvent();
            if (((Boolean) this.f7280t.getValue()).booleanValue()) {
                C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL2 != null) {
                    c603390Neo2 = c603250NeaLLJLILLLLZIIL2.f1875m;
                } else {
                    c603390Neo2 = null;
                }
                ecomStayTimeEvent.appendParam(LLJL(c603390Neo2));
            }
            ecomStayTimeEvent.setDuration(String.valueOf(System.currentTimeMillis() - jLongValue));
            C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL3 != null && (c603390Neo = c603250NeaLLJLILLLLZIIL3.f1875m) != null && (mapLJII = c603390Neo.LJII()) != null) {
                ecomStayTimeEvent.appendParam(mapLJII);
            }
            BaseEventContext[] baseEventContextArr = new BaseEventContext[1];
            C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL4 != null) {
                tabKitEventContext = c603250NeaLLJLILLLLZIIL4.i;
            } else {
                tabKitEventContext = null;
            }
            baseEventContextArr[0] = tabKitEventContext;
            ecomStayTimeEvent.with(baseEventContextArr);
            ecomStayTimeEvent.post(null, null);
        }
    }

    public final void LLLII() {
        MutableLiveData<C598070NRa> mutableLiveData;
        C598070NRa value;
        C603390Neo c603390Neo;
        C603740NfN c603740NfNLJIIIIZZ;
        Boolean bool;
        Integer value2;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.k) != null && (value = mutableLiveData.getValue()) != null && (c603390Neo = value.LIZ) != null) {
            C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL2 != null) {
                Boolean value3 = c603250NeaLLJLILLLLZIIL2.y.getValue();
                Boolean bool2 = Boolean.FALSE;
                if (Intrinsics.areEqual(value3, bool2) || (c603740NfNLJIIIIZZ = c603390Neo.LJIIIIZZ()) == null || !Intrinsics.areEqual(c603740NfNLJIIIIZZ.LIZ(), bool2) || (((bool = c603250NeaLLJLILLLLZIIL2.f1876t.get(c603390Neo)) != null && !bool.booleanValue()) || (value2 = c603250NeaLLJLILLLLZIIL2.a.getValue()) == null || value2.intValue() != 0)) {
                    View view = this.j;
                    if (view == null) {
                        return;
                    }
                    view.setVisibility(8);
                    return;
                }
            }
            View view2 = this.j;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    public final void LLLIIIIL() {
        C603250Nea c603250NeaLLJLILLLLZIIL;
        MutableLiveData<C603390Neo> mutableLiveData;
        C603390Neo value;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        TabKitMainContainerView tabKitMainContainerView;
        ECTabLayout eCTabLayoutLLJLIL = LLJLIL();
        if (eCTabLayoutLLJLIL != null && (c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL()) != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.j) != null && (value = mutableLiveData.getValue()) != null) {
            ScrollableViewPager scrollableViewPagerLIZ = this.b;
            if (scrollableViewPagerLIZ == null && ((tabKitMainContainerView = this.r) == null || (scrollableViewPagerLIZ = tabKitMainContainerView.LIZ(value.LJIIZILJ.getFirst().intValue())) == null)) {
                return;
            }
            C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL2 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL2.C) != null && (value2 = mutableLiveData2.getValue()) != null && value2.intValue() == 1) {
                eCTabLayoutLLJLIL.setupWithViewPager(null);
            } else {
                eCTabLayoutLLJLIL.setupWithViewPager(scrollableViewPagerLIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFZ() {
        /*
            r10 = this;
            int r1 = X.C0NLE.LIZ()
            r0 = 1
            if (r1 <= r0) goto L1e
            X.0Nea r0 = r10.LLJLILLLLZIIL()
            if (r0 == 0) goto L1e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.A
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            return
        L1e:
            X.0Nea r0 = r10.LLJLILLLLZIIL()
            if (r0 == 0) goto L35
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.z
            if (r0 == 0) goto L35
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L35
            return
        L35:
            X.0Nea r0 = r10.LLJLILLLLZIIL()
            r3 = 0
            if (r0 == 0) goto L84
            androidx.lifecycle.MutableLiveData<X.0Neo> r0 = r0.j
            if (r0 == 0) goto L84
            java.lang.Object r0 = r0.getValue()
            X.0Neo r0 = (X.C603390Neo) r0
            if (r0 == 0) goto L84
            X.0Nf8 r2 = r0.LIZJ()
            if (r2 == 0) goto L85
            X.0Nea r0 = r10.LLJLILLLLZIIL()
            X.0Nf7 r1 = com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILL(r2, r0)
        L56:
            com.bytedance.android.shopping.store.tabkit.view.MixTabLayout r0 = r10.f
            if (r0 == 0) goto L74
            com.bytedance.android.ui.base.widget.tablayout.ECTabLayout r4 = r0.getNativeTabLayout()
            if (r4 == 0) goto L74
            if (r2 == 0) goto L82
            X.0Nea r0 = r10.LLJLILLLLZIIL()
            X.0Nf7 r5 = com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILL(r2, r0)
        L6a:
            r6 = 0
            com.bytedance.android.shopping.store.tabkit.view.MixTabLayout r7 = r10.f
            android.view.View r8 = r10.h
            com.bytedance.android.shopping.store.tabkit.view.RightItemView r9 = r10.g
            com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIJJLI(r4, r5, r6, r7, r8, r9)
        L74:
            com.bytedance.android.shopping.store.tabkit.view.MixTabLayout r0 = r10.f
            if (r0 == 0) goto L81
            if (r1 == 0) goto L7e
            java.lang.Integer r3 = r1.LIZJ()
        L7e:
            com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILLIIL(r0, r3)
        L81:
            return
        L82:
            r5 = r3
            goto L6a
        L84:
            r2 = r3
        L85:
            r1 = r3
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitPresenter.LLLFZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIII() {
        /*
            r5 = this;
            X.0Nea r0 = r5.LLJLILLLLZIIL()
            r2 = 1
            if (r0 == 0) goto Lc
            boolean r0 = r0.x
            if (r0 != r2) goto Lc
            return
        Lc:
            X.0NfO r1 = r5.a
            boolean r0 = r1 instanceof X.AbstractC603220NeX
            r4 = 0
            if (r0 == 0) goto L72
            X.0NeX r1 = (X.AbstractC603220NeX) r1
            if (r1 == 0) goto L72
            android.view.Window r0 = r1.d
            if (r0 == 0) goto L72
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r3 == 0) goto L72
            X.0Nea r0 = r5.LLJLILLLLZIIL()
            if (r0 == 0) goto L2b
            com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams r4 = r0.hl1()
        L2b:
            X.0Nea r0 = r5.LLJLILLLLZIIL()
            if (r0 == 0) goto L76
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L76
            int r0 = r0.intValue()
            if (r0 != r2) goto L76
        L43:
            if (r4 == 0) goto L73
            java.lang.Integer r0 = r4.getSplitRadius()
            if (r0 == 0) goto L73
            int r0 = r0.intValue()
        L4f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C357840Dtj.LIZIZ(r0)
            float r2 = (float) r0
        L58:
            r0 = 2131374881(0x7f0a3321, float:1.8369894E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r0 == 0) goto L72
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.ui.base.widget.round.BackgroundDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.ui.base.widget.round.BackgroundDrawable r1 = (com.bytedance.android.ui.base.widget.round.BackgroundDrawable) r1
            r1.setCornerRadiusTL(r2)
            r1.setCornerRadiusTR(r2)
        L72:
            return
        L73:
            r0 = 12
            goto L4f
        L76:
            X.0Nea r0 = r5.LLJLILLLLZIIL()
            r2 = 0
            if (r0 == 0) goto L43
            androidx.lifecycle.MutableLiveData<java.lang.Float> r0 = r0.f
            if (r0 == 0) goto L43
            java.lang.Object r0 = r0.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L43
            float r1 = r0.floatValue()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L58
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitPresenter.LLLIIII():void");
    }

    public final void LLLIIIL() {
        ECTabLayout eCTabLayoutLLJLIL;
        C603250Nea c603250NeaLLJLILLLLZIIL;
        MutableLiveData<C603390Neo> mutableLiveData;
        C603390Neo value;
        TabKitMainContainerView tabKitMainContainerView;
        TabKitMainContainerView tabKitMainContainerView2;
        boolean z;
        boolean z2;
        ArrayList<C0BG7> arrayList;
        ITabKitComponentFactory iTabKitComponentFactory;
        MutableLiveData<Boolean> mutableLiveData2;
        C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
        if ((c603250NeaLLJLILLLLZIIL2 == null || (mutableLiveData2 = c603250NeaLLJLILLLLZIIL2.y) == null || !Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.FALSE)) && (eCTabLayoutLLJLIL = LLJLIL()) != null && (c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL()) != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.j) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.LJI()) {
                eCTabLayoutLLJLIL.setVisibility(0);
                LinkedList<View> linkedList = this.A;
                List<ECTabLayout.Tab> listLJIIIZ = ExtensionsKt.LJIIIZ(eCTabLayoutLLJLIL);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((ArrayList) listLJIIIZ).iterator();
                while (it.hasNext()) {
                    View customView = ((ECTabLayout.Tab) it.next()).getCustomView();
                    if (customView != null) {
                        arrayList2.add(customView);
                    }
                }
                linkedList.addAll(arrayList2);
                eCTabLayoutLLJLIL.removeAllTabs();
                List<C603390Neo> listLJIIL = value.LJIIL();
                if (listLJIIL != null) {
                    int i = 0;
                    for (Object obj : listLJIIL) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C603390Neo c603390Neo = (C603390Neo) obj;
                        Integer num = value.LJIJ;
                        if (num != null && i == num.intValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ECTabLayout.Tab tabNewTab = eCTabLayoutLLJLIL.newTab();
                        View viewPoll = this.A.poll();
                        if (viewPoll == null) {
                            C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL3 != null && (iTabKitComponentFactory = c603250NeaLLJLILLLLZIIL3.G) != null) {
                                Context context = eCTabLayoutLLJLIL.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                viewPoll = iTabKitComponentFactory.createTopTabItemView(context);
                            } else {
                                viewPoll = null;
                            }
                        }
                        tabNewTab.setCustomView(viewPoll);
                        View customView2 = tabNewTab.getCustomView();
                        Intrinsics.checkNotNull(customView2, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.view.TopTabItemView");
                        AbstractC601490Nbk abstractC601490Nbk = (AbstractC601490Nbk) customView2;
                        abstractC601490Nbk.setTab(c603390Neo);
                        abstractC601490Nbk.setSelected(z);
                        C603250Nea viewModel = abstractC601490Nbk.getViewModel();
                        if (viewModel != null && viewModel.isFullScreen()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        abstractC601490Nbk.setFullScreenState(z2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abstractC601490Nbk, new LinearLayout.LayoutParams(-2, -1));
                        C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL4 != null && (arrayList = c603250NeaLLJLILLLLZIIL4.K) != null) {
                            Iterator<C0BG7> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                it2.next().LJJLJ(c603390Neo);
                            }
                        }
                        eCTabLayoutLLJLIL.addTab(tabNewTab, z);
                        i = i2;
                    }
                }
            } else {
                eCTabLayoutLLJLIL.setVisibility(8);
            }
            if (this.c) {
                if (!this.B) {
                    ScrollableViewPager scrollableViewPagerLIZ = this.b;
                    if (scrollableViewPagerLIZ != null || ((tabKitMainContainerView2 = this.r) != null && (scrollableViewPagerLIZ = tabKitMainContainerView2.LIZ(value.LJIIZILJ.getFirst().intValue())) != null)) {
                        eCTabLayoutLLJLIL.setupWithViewPager(scrollableViewPagerLIZ);
                    }
                    LLLIIIIL();
                    this.B = true;
                    return;
                }
                return;
            }
            ScrollableViewPager scrollableViewPagerLIZ2 = this.b;
            if (scrollableViewPagerLIZ2 != null || ((tabKitMainContainerView = this.r) != null && (scrollableViewPagerLIZ2 = tabKitMainContainerView.LIZ(value.LJIIZILJ.getFirst().intValue())) != null)) {
                eCTabLayoutLLJLIL.setupWithViewPager(scrollableViewPagerLIZ2);
            }
            LLLIIIIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0174 A[PHI: r6
      0x0174: PHI (r6v1 X.0Nf7) = (r6v0 X.0Nf7), (r6v5 X.0Nf7) binds: [B:95:0x0170, B:26:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIL() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitPresenter.LLLIIL():void");
    }

    @Override // X.InterfaceC604270NgE
    public final void LLFF(C603490Ney response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null) {
            c603250NeaLLJLILLLLZIIL.nl1();
        }
        C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL2 != null) {
            c603250NeaLLJLILLLLZIIL2.ol1(response);
        }
    }

    @Override // X.InterfaceC604270NgE
    public final Result LJLJL(int i) {
        C603390Neo c603390NeoIl1;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (c603390NeoIl1 = c603250NeaLLJLILLLLZIIL.il1(Integer.valueOf(i))) != null) {
            LLLFFI(c603390NeoIl1, "default");
            Result result = new Result();
            result.setSuccess(true);
            return result;
        }
        Result result2 = new Result();
        result2.setSuccess(false);
        result2.setErrorMsg("target tab not found");
        return result2;
    }

    @Override // X.InterfaceC604270NgE
    public final Object LJLLI(String key) {
        C603270Nec c603270Nec;
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (c603270Nec = c603250NeaLLJLILLLLZIIL.d) != null) {
            MutableLiveData<Object> mutableLiveData = c603270Nec.LIZIZ.get(key);
            if (mutableLiveData == null || (value = mutableLiveData.getValue()) == null) {
                return new Object();
            }
            return value;
        }
        return new Object();
    }

    @Override // X.InterfaceC604270NgE
    public final void LLIIIJ(final String key) {
        final C603270Nec c603270Nec;
        Intrinsics.checkNotNullParameter(key, "key");
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (c603270Nec = c603250NeaLLJLILLLLZIIL.d) != null) {
            LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            MutableLiveData<Object> mutableLiveData = c603270Nec.LIZIZ.get(key);
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData<>();
                c603270Nec.LIZIZ.put(key, mutableLiveData);
            }
            final Object value = mutableLiveData.getValue();
            mutableLiveData.observe(lifecycleOwner, new Observer<Object>(value, c603270Nec, key) { // from class: X.0NfI
                public Object a;
                public final /* synthetic */ C603270Nec b;
                public final /* synthetic */ String c;

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object newValue) throws JSONException {
                    Intrinsics.checkNotNullParameter(newValue, "newValue");
                    C603260Neb c603260Neb = this.b.LIZ.q;
                    String key2 = this.c;
                    Object obj = this.a;
                    c603260Neb.getClass();
                    Intrinsics.checkNotNullParameter(key2, "key");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", key2);
                    jSONObject.put("old_value", obj);
                    jSONObject.put("new_value", newValue);
                    c603260Neb.LIZ("ecTabKit.observedValueDidChange", jSONObject);
                    this.a = newValue;
                }

                {
                    this.b = c603270Nec;
                    this.c = key;
                    this.a = value;
                }
            });
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void closePopup(String str) {
        HashMap<String, ArrayList<C596470NKw>> map;
        ArrayList<C596470NKw> arrayList;
        C603250Nea c603250NeaUH = this.a.uH();
        if (c603250NeaUH != null && (map = c603250NeaUH.f1874J) != null && (arrayList = map.get(str)) != null) {
            Iterator<C596470NKw> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Nen] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Nfg] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Net] */
    public TabKitPresenter(InterfaceC603750NfO tabKitFragment) {
        super((Fragment) tabKitFragment);
        Intrinsics.checkNotNullParameter(tabKitFragment, "tabKitFragment");
        this.a = tabKitFragment;
        this.f7280t = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(437));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(438));
        this.v = new ECTabLayout.OnTabSelectedListener() { // from class: X.0Nen
            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(ECTabLayout.Tab tab) {
                this.a.LLLFF(tab);
            }

            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(ECTabLayout.Tab tab) {
                C601510Nbm c601510Nbm;
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.a.getClass();
                View customView = tab.getCustomView();
                if ((customView instanceof C601480Nbj) && (c601510Nbm = (C601510Nbm) customView) != null) {
                    c601510Nbm.setSelected(false);
                }
            }

            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(ECTabLayout.Tab tab) {
                MutableLiveData<C598070NRa> mutableLiveData;
                C598070NRa value;
                C603390Neo c603390Neo;
                C604030Nfq c604030NfqLIZ;
                C603840NfX c603840NfXLIZ;
                List<C603720NfL> listLIZ;
                String str;
                TabKitEventContext tabKitEventContext;
                C603390Neo c603390Neo2;
                Map<String, String> mapLJII;
                Intrinsics.checkNotNullParameter(tab, "tab");
                C603250Nea c603250NeaLLJLILLLLZIIL = this.a.LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.k) != null && (value = mutableLiveData.getValue()) != null && (c603390Neo = value.LIZ) != null && (c604030NfqLIZ = c603390Neo.LIZ()) != null && (c603840NfXLIZ = c604030NfqLIZ.LIZ()) != null && (listLIZ = c603840NfXLIZ.LIZ()) != null) {
                    TabKitPresenter tabKitPresenter = this.a;
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        ExtensionsKt$toBaseMetricEvent2$3 extensionsKt$toBaseMetricEvent2$3LJIJ = ExtensionsKt.LJIJ(tabKitPresenter.LLJJL((C603720NfL) it.next(), c603390Neo), c603390Neo);
                        if (extensionsKt$toBaseMetricEvent2$3LJIJ != null) {
                            C603250Nea c603250NeaLLJLILLLLZIIL2 = tabKitPresenter.LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL2 != null && (c603390Neo2 = c603250NeaLLJLILLLLZIIL2.f1875m) != null && (mapLJII = c603390Neo2.LJII()) != null) {
                                str = mapLJII.get("main_tab");
                            } else {
                                str = null;
                            }
                            extensionsKt$toBaseMetricEvent2$3LJIJ.appendParam("main_tab", str);
                            BaseEventContext[] baseEventContextArr = new BaseEventContext[1];
                            C603250Nea c603250NeaLLJLILLLLZIIL3 = tabKitPresenter.LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL3 != null) {
                                tabKitEventContext = c603250NeaLLJLILLLLZIIL3.i;
                            } else {
                                tabKitEventContext = null;
                            }
                            baseEventContextArr[0] = tabKitEventContext;
                            extensionsKt$toBaseMetricEvent2$3LJIJ.with(baseEventContextArr);
                            extensionsKt$toBaseMetricEvent2$3LJIJ.post(null, null);
                        }
                    }
                }
            }

            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(ECTabLayout.Tab tab, boolean z) throws JSONException {
                C601510Nbm c601510Nbm;
                C603390Neo c603390Neo;
                C603390Neo c603390NeoLIZLLL;
                C603260Neb c603260Neb;
                C603840NfX c603840NfXLIZ;
                List<C603720NfL> listLIZ;
                String str;
                TabKitEventContext tabKitEventContext;
                C603390Neo c603390Neo2;
                Map<String, String> mapLJII;
                Intrinsics.checkNotNullParameter(tab, "tab");
                TabKitPresenter tabKitPresenter = this.a;
                tabKitPresenter.getClass();
                if (z) {
                    View customView = tab.getCustomView();
                    if ((customView instanceof C601480Nbj) && (c601510Nbm = (C601510Nbm) customView) != null) {
                        c601510Nbm.LIZIZ(true, true);
                        int position = tab.getPosition();
                        C603250Nea c603250NeaLLJLILLLLZIIL = tabKitPresenter.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL != null && (c603390Neo = (C603390Neo) CollectionsKt___CollectionsKt.getOrNull(c603250NeaLLJLILLLLZIIL.gl1(), position)) != null) {
                            if (c603390Neo.LJI()) {
                                c603390NeoLIZLLL = c603390Neo.LIZLLL();
                                if (c603390NeoLIZLLL == null) {
                                    return;
                                }
                            } else {
                                c603390NeoLIZLLL = c603390Neo;
                            }
                            tabKitPresenter.LLLFFI(c603390NeoLIZLLL, "bottom_tab_click");
                            C604030Nfq c604030NfqLIZ = c603390Neo.LIZ();
                            if (c604030NfqLIZ != null && (c603840NfXLIZ = c604030NfqLIZ.LIZ()) != null && (listLIZ = c603840NfXLIZ.LIZ()) != null) {
                                Iterator<T> it = listLIZ.iterator();
                                while (it.hasNext()) {
                                    ExtensionsKt$toBaseMetricEvent2$3 extensionsKt$toBaseMetricEvent2$3LJIJ = ExtensionsKt.LJIJ(tabKitPresenter.LLJJL((C603720NfL) it.next(), c603390NeoLIZLLL), c603390NeoLIZLLL);
                                    if (extensionsKt$toBaseMetricEvent2$3LJIJ != null) {
                                        C603250Nea c603250NeaLLJLILLLLZIIL2 = tabKitPresenter.LLJLILLLLZIIL();
                                        if (c603250NeaLLJLILLLLZIIL2 != null && (c603390Neo2 = c603250NeaLLJLILLLLZIIL2.f1875m) != null && (mapLJII = c603390Neo2.LJII()) != null) {
                                            str = mapLJII.get("main_tab");
                                        } else {
                                            str = null;
                                        }
                                        extensionsKt$toBaseMetricEvent2$3LJIJ.appendParam("main_tab", str);
                                        BaseEventContext[] baseEventContextArr = new BaseEventContext[1];
                                        C603250Nea c603250NeaLLJLILLLLZIIL3 = tabKitPresenter.LLJLILLLLZIIL();
                                        if (c603250NeaLLJLILLLLZIIL3 != null) {
                                            tabKitEventContext = c603250NeaLLJLILLLLZIIL3.i;
                                        } else {
                                            tabKitEventContext = null;
                                        }
                                        baseEventContextArr[0] = tabKitEventContext;
                                        extensionsKt$toBaseMetricEvent2$3LJIJ.with(baseEventContextArr);
                                        extensionsKt$toBaseMetricEvent2$3LJIJ.post(null, null);
                                    }
                                }
                            }
                            C603250Nea c603250NeaLLJLILLLLZIIL4 = tabKitPresenter.LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL4 == null || (c603260Neb = c603250NeaLLJLILLLLZIIL4.q) == null) {
                                return;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tab_id", c603390Neo.LJIILIIL());
                            jSONObject.put("tab_item", c603390Neo.LJIJI);
                            c603260Neb.LIZ("ecTabKit.bottomTabItemDidClick", jSONObject);
                        }
                    }
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "TabKitPresenter_<init>_handler");
        this.w = transmitHandler;
        this.x = new Runnable() { // from class: X.0Nfg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.finish();
            }
        };
        this.z = new ECTabLayout.OnTabSelectedListener() { // from class: X.0Net
            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(ECTabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(ECTabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(ECTabLayout.Tab tab) {
                this.a.LLLFF(tab);
            }

            @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(ECTabLayout.Tab tab, boolean z) throws JSONException {
                C603250Nea c603250NeaLLJLILLLLZIIL;
                MutableLiveData<C603390Neo> mutableLiveData;
                C603390Neo value;
                List<C603390Neo> listLJIIL;
                int position;
                String str;
                TabKitEventContext tabKitEventContext;
                C603260Neb c603260Neb;
                C601510Nbm c601510Nbm;
                C603390Neo c603390Neo;
                Map<String, String> mapLJII;
                if (z && (c603250NeaLLJLILLLLZIIL = this.a.LLJLILLLLZIIL()) != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.j) != null && (value = mutableLiveData.getValue()) != null && (listLJIIL = value.LJIIL()) != null) {
                    if (tab != null) {
                        position = tab.getPosition();
                    } else {
                        position = 0;
                    }
                    C603390Neo c603390Neo2 = listLJIIL.get(position);
                    if (c603390Neo2 != null) {
                        ClickTopEvent clickTopEvent = new ClickTopEvent();
                        TabKitPresenter tabKitPresenter = this.a;
                        Map<String, String> mapLJII2 = c603390Neo2.LJII();
                        if (mapLJII2 != null) {
                            clickTopEvent.appendParam(mapLJII2);
                        }
                        C603250Nea c603250NeaLLJLILLLLZIIL2 = tabKitPresenter.LLJLILLLLZIIL();
                        View customView = null;
                        if (c603250NeaLLJLILLLLZIIL2 != null && (c603390Neo = c603250NeaLLJLILLLLZIIL2.f1875m) != null && (mapLJII = c603390Neo.LJII()) != null) {
                            str = mapLJII.get("main_tab");
                        } else {
                            str = null;
                        }
                        clickTopEvent.setMainTab(str);
                        BaseEventContext[] baseEventContextArr = new BaseEventContext[1];
                        C603250Nea c603250NeaLLJLILLLLZIIL3 = this.a.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL3 != null) {
                            tabKitEventContext = c603250NeaLLJLILLLLZIIL3.i;
                        } else {
                            tabKitEventContext = null;
                        }
                        baseEventContextArr[0] = tabKitEventContext;
                        clickTopEvent.with(baseEventContextArr);
                        clickTopEvent.post(null, null);
                        this.a.LLLFFI(c603390Neo2, "top_tab_click");
                        if (tab != null) {
                            customView = tab.getCustomView();
                        }
                        if ((customView instanceof AbstractC601490Nbk) && (c601510Nbm = (C601510Nbm) customView) != null) {
                            c601510Nbm.LIZIZ(true, true);
                        }
                        C603250Nea c603250NeaLLJLILLLLZIIL4 = this.a.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL4 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL4.q) != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tab_id", c603390Neo2.LJIILIIL());
                            jSONObject.put("tab_item", c603390Neo2.LJIJI);
                            c603260Neb.LIZ("ecTabKit.topTabItemDidClick", jSONObject);
                        }
                    }
                }
            }
        };
        this.A = new LinkedList<>();
        this.D = ECBaseHostService.INSTANCE.getIECContactService();
    }

    public final void LLJZIJLIL(C603490Ney c603490Ney) {
        boolean zAreEqual;
        C603830NfW c603830NfWLIZIZ;
        MutableLiveData<Boolean> mutableLiveData;
        ECTabLayout eCTabLayoutLLJLIL = LLJLIL();
        if (eCTabLayoutLLJLIL == null) {
            return;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.y) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            eCTabLayoutLLJLIL.setTabMode(0);
            MixTabLayout mixTabLayout = this.e;
            if (mixTabLayout != null) {
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout);
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout.b);
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(mixTabLayout.c);
                MixTabLayout mixTabLayout2 = this.e;
                if (mixTabLayout2 != null) {
                    mixTabLayout2.setDefaultStyle(true);
                }
            }
            eCTabLayoutLLJLIL.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Ned
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) throws JSONException {
                    MutableLiveData<C603390Neo> mutableLiveData2;
                    C603390Neo value;
                    List<C603390Neo> listLJIIL;
                    C603260Neb c603260Neb;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C603250Nea c603250NeaLLJLILLLLZIIL2 = this.a.LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL2 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL2.j) != null && (value = mutableLiveData2.getValue()) != null && (listLJIIL = value.LJIIL()) != null) {
                        TabKitPresenter tabKitPresenter = this.a;
                        for (C603390Neo c603390Neo : listLJIIL) {
                            C603250Nea c603250NeaLLJLILLLLZIIL3 = tabKitPresenter.LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL3 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL3.q) != null) {
                                c603260Neb.LIZIZ(c603390Neo);
                            }
                        }
                    }
                }
            });
            eCTabLayoutLLJLIL.addOnTabSelectedListener(this.z);
        } else {
            C603970Nfk c603970NfkLJIIJ = c603490Ney.LJIIJ();
            if (c603970NfkLJIIJ == null) {
                return;
            } else {
                LLJZ(c603970NfkLJIIJ, this.e, true);
            }
        }
        C603740NfN c603740NfNLJFF = c603490Ney.LJFF();
        if (c603740NfNLJFF != null) {
            c603830NfWLIZIZ = c603740NfNLJFF.LIZIZ();
        } else {
            c603830NfWLIZIZ = null;
        }
        ExtensionsKt.LJIJI(c603830NfWLIZIZ, this.i);
    }

    public final void LLLFF(ECTabLayout.Tab tab) {
        C603250Nea c603250NeaLLJLILLLLZIIL;
        C603390Neo c603390NeoLIZLLL;
        Integer numLJIILIIL;
        C603290Nee c603290Nee;
        C603290Nee c603290Nee2;
        TabkitFirstFramePref tabkitFirstFramePref;
        C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL2 != null && (c603290Nee2 = c603250NeaLLJLILLLLZIIL2.D) != null && (tabkitFirstFramePref = c603290Nee2.LIZIZ) != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePref, "t_tab_click_time", null, 2, null);
        }
        if (tab != null && (c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL()) != null && (c603390NeoLIZLLL = (C603390Neo) CollectionsKt___CollectionsKt.getOrNull(c603250NeaLLJLILLLLZIIL.gl1(), tab.getPosition())) != null) {
            if ((!c603390NeoLIZLLL.LJI() || (c603390NeoLIZLLL = c603390NeoLIZLLL.LIZLLL()) != null) && (numLJIILIIL = c603390NeoLIZLLL.LJIILIIL()) != null) {
                int iIntValue = numLJIILIIL.intValue();
                C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL3 != null && (c603290Nee = c603250NeaLLJLILLLLZIIL3.D) != null) {
                    TabkitFramePref.recordTime$default(c603290Nee.LIZJ(iIntValue), "t_tab_click_time", null, 2, null);
                }
            }
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void LLIFFJFJJ(int i) {
        MixTabLayout mixTabLayout;
        int id;
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout == null || (mixTabLayout = this.e) == null) {
            return;
        }
        TabKitMainContainerView tabKitMainContainerView = this.r;
        if (tabKitMainContainerView != null) {
            id = tabKitMainContainerView.getId();
        } else {
            ScrollableViewPager scrollableViewPager = this.b;
            if (scrollableViewPager != null) {
                id = scrollableViewPager.getId();
            } else {
                return;
            }
        }
        MixTabLayout mixTabLayout2 = this.f;
        if (mixTabLayout2 == null) {
            return;
        }
        ConstraintSet constraintSet = new ConstraintSet();
        int id2 = mixTabLayout.getId();
        constraintSet.connect(id2, 1, 0, 1);
        constraintSet.connect(id2, 2, 0, 2);
        constraintSet.connect(id2, 3, 0, 3);
        constraintSet.LJIIZILJ(id2, mixTabLayout.getVisibility());
        constraintSet.constrainHeight(id2, -2);
        int id3 = mixTabLayout2.getId();
        constraintSet.connect(id3, 1, 0, 1);
        constraintSet.connect(id3, 2, 0, 2);
        constraintSet.constrainHeight(id3, -2);
        constraintSet.connect(id3, 4, 0, 4);
        constraintSet.LJIIZILJ(id3, mixTabLayout2.getVisibility());
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        constraintSet.connect(id, 1, 0, 1);
                        constraintSet.connect(id, 2, 0, 2);
                        constraintSet.connect(id, 3, id2, 4);
                        constraintSet.connect(id, 4, id3, 3);
                    }
                } else {
                    constraintSet.connect(id, 1, 0, 1);
                    constraintSet.connect(id, 2, 0, 2);
                    constraintSet.connect(id, 3, id2, 4);
                    constraintSet.connect(id, 4, 0, 4);
                }
            } else {
                constraintSet.connect(id, 1, 0, 1);
                constraintSet.connect(id, 2, 0, 2);
                constraintSet.connect(id, 3, 0, 3);
                constraintSet.connect(id, 4, id3, 3);
            }
        } else {
            constraintSet.connect(id, 1, 0, 1);
            constraintSet.connect(id, 2, 0, 2);
            constraintSet.connect(id, 3, 0, 3);
            constraintSet.connect(id, 4, 0, 4);
        }
        constraintSet.applyTo(constraintLayout);
    }

    @Override // X.InterfaceC604270NgE
    public final void LLJJJ(long j) {
        int iIntValue;
        C603860NfZ c603860NfZ;
        C603980Nfl c603980Nfl;
        C603860NfZ c603860NfZ2;
        C603980Nfl c603980Nfl2;
        Long lValueOf;
        C603260Neb c603260Neb;
        MutableLiveData<C598070NRa> mutableLiveData;
        C598070NRa value;
        C603390Neo c603390Neo;
        Integer numLJIILIIL;
        if (this.y) {
            return;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.k) != null && (value = mutableLiveData.getValue()) != null && (c603390Neo = value.LIZ) != null && (numLJIILIIL = c603390Neo.LJIILIIL()) != null) {
            iIntValue = numLJIILIIL.intValue();
        } else {
            iIntValue = 0;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
        long jLongValue = 0;
        if (c603250NeaLLJLILLLLZIIL2 != null && (c603860NfZ = c603250NeaLLJLILLLLZIIL2.c) != null && (((iIntValue != 0 && (c603980Nfl = c603860NfZ.LIZIZ.get(iIntValue)) != null) || (c603980Nfl = c603860NfZ.LIZ) != null) && j != -1 && c603980Nfl.LIZ)) {
            long j2 = c603980Nfl.LIZJ;
            if (j2 == 0 || (j2 & j) == j) {
                C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL3 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL3.q) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("tab_id", iIntValue);
                    jSONObject.put("action", j);
                    c603260Neb.LIZ("ecTabKit.closeActionDidIntercept", jSONObject);
                }
                this.y = true;
                TransmitHandler transmitHandler = this.w;
                RunnableC603930Nfg runnableC603930Nfg = this.x;
                C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL4 != null && (c603860NfZ2 = c603250NeaLLJLILLLLZIIL4.c) != null && (((iIntValue != 0 && (c603980Nfl2 = c603860NfZ2.LIZIZ.get(iIntValue)) != null) || (c603980Nfl2 = c603860NfZ2.LIZ) != null) && (lValueOf = Long.valueOf(c603980Nfl2.LIZIZ)) != null)) {
                    jLongValue = lValueOf.longValue();
                }
                transmitHandler.postDelayed(runnableC603930Nfg, jLongValue);
                return;
            }
        }
        this.a.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LLJL(X.C603390Neo r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L12
            java.util.Map r1 = r7.LJII()
            if (r1 == 0) goto L12
            java.lang.String r0 = "btm"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L13
        L12:
            r3 = r5
        L13:
            X.0NfO r0 = r6.a     // Catch: java.lang.Throwable -> L82
            X.0Nea r2 = r0.uH()     // Catch: java.lang.Throwable -> L82
            if (r2 == 0) goto L78
            androidx.lifecycle.MutableLiveData<X.0NRa> r0 = r2.k     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L82
            X.0NRa r0 = (X.C598070NRa) r0     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L2f
            X.0Neo r1 = r0.LIZ     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L2f
            r0 = 1
            com.bytedance.android.shopping.store.tabkit.TabKitTabFragment r0 = r2.kl1(r1, r0)     // Catch: java.lang.Throwable -> L82
            goto L30
        L2f:
            r0 = r5
        L30:
            if (r0 == 0) goto L78
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r0)     // Catch: java.lang.Throwable -> L82
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE     // Catch: java.lang.Throwable -> L82
            if (r3 != 0) goto L3c
            java.lang.String r3 = ""
        L3c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L82
            java.util.Map r1 = r0.createReportParams(r3, r1)     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L82
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L82
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L82
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> L82
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L82
        L54:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L82
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L82
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L82
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L76
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L82
        L6e:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r1)     // Catch: java.lang.Throwable -> L82
            r4.add(r0)     // Catch: java.lang.Throwable -> L82
            goto L54
        L76:
            r1 = r5
            goto L6e
        L78:
            r1 = r5
            goto L7e
        L7a:
            java.util.Map r1 = kotlin.collections.MapsKt.toMap(r4)     // Catch: java.lang.Throwable -> L82
        L7e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L82
            goto L95
        L82:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sto.tab1.tab17"
            java.lang.String r0 = "gbtmp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L95:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L9c
            r5 = r1
        L9c:
            java.util.Map r5 = (java.util.Map) r5
            if (r5 != 0) goto La4
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
        La4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitPresenter.LLJL(X.0Neo):java.util.Map");
    }

    @Override // X.InterfaceC604270NgE
    public final void LLJJJJJIL(C603820NfV popupDynamicConfig) {
        String strZk1;
        float fIntValue;
        String strLIZ;
        HashMap<String, String> paramsMap;
        int iIntValue;
        C603250Nea c603250NeaUH;
        HashMap<String, ArrayList<C596470NKw>> map;
        Intrinsics.checkNotNullParameter(popupDynamicConfig, "popupDynamicConfig");
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null) {
            strZk1 = c603250NeaLLJLILLLLZIIL.Zk1(popupDynamicConfig.LIZ());
        } else {
            strZk1 = null;
        }
        popupDynamicConfig.LIZLLL(strZk1);
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C596470NKw c596470NKw = new C596470NKw(context);
        InterfaceC603750NfO tabKitFragment = this.a;
        Intrinsics.checkNotNullParameter(tabKitFragment, "tabKitFragment");
        FrameLayout frameLayout = tabKitFragment.g5().s;
        if (frameLayout != null) {
            c596470NKw.b = tabKitFragment;
            c596470NKw.c = popupDynamicConfig;
            C048J.LIZ(frameLayout, c596470NKw);
            Integer numLIZJ = popupDynamicConfig.LIZJ();
            if (numLIZJ != null) {
                fIntValue = numLIZJ.intValue();
            } else {
                fIntValue = 0.0f;
            }
            ViewCompat.setZ(c596470NKw, fIntValue);
            C603250Nea c603250NeaUH2 = tabKitFragment.uH();
            if (c603250NeaUH2 != null && (strLIZ = popupDynamicConfig.LIZ()) != null) {
                C603260Neb c603260Neb = c603250NeaUH2.q;
                c603260Neb.getClass();
                c603260Neb.LIZ("ecTabKit.popupDidShow", ECHybridGsonUtilKt.toJSONObject(popupDynamicConfig));
                TabKitRouterParams tabKitRouterParamsHl1 = c603250NeaUH2.hl1();
                if (tabKitRouterParamsHl1 != null) {
                    paramsMap = tabKitRouterParamsHl1.getParamsMap();
                } else {
                    paramsMap = null;
                }
                if (!(paramsMap instanceof Map)) {
                    paramsMap = null;
                }
                JSONObject jSONObject = new JSONObject(paramsMap);
                HashMap map2 = new HashMap();
                map2.put("frame_data", GsonProtectorUtils.toJson(new Gson(), c603250NeaUH2.b.getValue()));
                map2.put("tab_data", GsonProtectorUtils.toJson(new Gson(), c603250NeaUH2.el1()));
                map2.put("router_params", jSONObject);
                Integer value = c603250NeaUH2.a.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                map2.put("screen_state", Integer.valueOf(iIntValue));
                map2.put("popup", ECHybridGsonUtilKt.toJSONString(popupDynamicConfig));
                HashMap map3 = new HashMap();
                map3.put("meta_info", map2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Function1<C603390Neo, AbstractC603760NfP>> it = c603250NeaUH2.r.LIZIZ.iterator();
                while (it.hasNext()) {
                    AbstractC603760NfP abstractC603760NfPInvoke = it.next().invoke(null);
                    linkedHashMap.put(abstractC603760NfPInvoke.getName(), C603850NfY.LIZ(abstractC603760NfPInvoke));
                }
                ECLynxCard eCLynxCard = c596470NKw.a;
                Context context2 = c596470NKw.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context2, strLIZ, c596470NKw);
                builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                builder.ecBridgeMap(linkedHashMap);
                builder.appendInitData(map3);
                builder.ecGlobalProps(map3);
                builder.lifecycle(c596470NKw);
                eCLynxCard.load(builder.build());
                c603250NeaUH2.o.add(c596470NKw.a);
                String strLIZIZ = popupDynamicConfig.LIZIZ();
                if (strLIZIZ != null && (c603250NeaUH = tabKitFragment.uH()) != null && (map = c603250NeaUH.f1874J) != null) {
                    if (map.get(strLIZIZ) == null) {
                        map.put(strLIZIZ, new ArrayList<>());
                    }
                    ArrayList<C596470NKw> arrayList = map.get(strLIZIZ);
                    if (arrayList != null) {
                        arrayList.add(c596470NKw);
                    }
                }
            }
        }
    }

    public final void LLLI(C603740NfN c603740NfN) throws JSONException {
        MutableLiveData<Boolean> mutableLiveData;
        C603390Neo c603390Neo;
        List<C603810NfU> listLIZJ;
        C603840NfX c603840NfXLIZ;
        HashMap<String, Boolean> map;
        C603840NfX c603840NfXLIZ2;
        List<C603720NfL> listLIZJ2;
        C603260Neb c603260Neb;
        HashMap<String, Boolean> map2;
        MutableLiveData<C598070NRa> mutableLiveData2;
        C598070NRa value;
        List<C603810NfU> listLIZJ3;
        C603830NfW c603830NfWLIZIZ;
        C603830NfW c603830NfWLIZIZ2;
        MutableLiveData<C603490Ney> mutableLiveData3;
        C603490Ney value2;
        C603740NfN c603740NfNLJFF;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.y) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LLLII();
            ECDraweeView eCDraweeView = this.i;
            if (eCDraweeView != null) {
                if (c603740NfN == null || (c603830NfWLIZIZ2 = c603740NfN.LIZIZ()) == null) {
                    C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL2 != null && (mutableLiveData3 = c603250NeaLLJLILLLLZIIL2.b) != null && (value2 = mutableLiveData3.getValue()) != null && (c603740NfNLJFF = value2.LJFF()) != null) {
                        c603830NfWLIZIZ2 = c603740NfNLJFF.LIZIZ();
                    } else {
                        c603830NfWLIZIZ2 = null;
                    }
                }
                ExtensionsKt.LIZJ(c603830NfWLIZIZ2, eCDraweeView);
                ExtensionsKt.LJIJI(c603830NfWLIZIZ2, eCDraweeView);
            }
            RightItemView rightItemView = this.g;
            if (rightItemView != null) {
                if (c603740NfN != null) {
                    listLIZJ3 = c603740NfN.LIZJ();
                    c603830NfWLIZIZ = c603740NfN.LIZIZ();
                } else {
                    listLIZJ3 = null;
                    c603830NfWLIZIZ = null;
                }
                rightItemView.LIZ(listLIZJ3, c603830NfWLIZIZ);
            }
            RightItemView rightItemView2 = this.g;
            if (rightItemView2 != null) {
                rightItemView2.setOnItemClickListener(new C0B4Z() { // from class: X.0Nes
                    @Override // X.C0B4Z
                    public final void LIZ(View view, C603810NfU navItem) throws JSONException {
                        C603390Neo c603390Neo2;
                        C603840NfX c603840NfXLIZ3;
                        List<C603720NfL> listLIZ;
                        C603260Neb c603260Neb2;
                        MutableLiveData<C598070NRa> mutableLiveData4;
                        C598070NRa value3;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(navItem, "navItem");
                        C603250Nea c603250NeaLLJLILLLLZIIL3 = this.LIZ.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL3 != null && (mutableLiveData4 = c603250NeaLLJLILLLLZIIL3.k) != null && (value3 = mutableLiveData4.getValue()) != null) {
                            c603390Neo2 = value3.LIZ;
                        } else {
                            c603390Neo2 = null;
                        }
                        ECRouterService.INSTANCE.openSchema(view.getContext(), navItem.LIZIZ());
                        C603250Nea c603250NeaLLJLILLLLZIIL4 = this.LIZ.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL4 != null && (c603260Neb2 = c603250NeaLLJLILLLLZIIL4.q) != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("item_name", navItem.LIZLLL());
                            jSONObject.put("nav_item", navItem.LJFF);
                            c603260Neb2.LIZ("ecTabKit.navItemDidClick", jSONObject);
                        }
                        C604030Nfq c604030NfqLIZ = navItem.LIZ();
                        if (c604030NfqLIZ != null && (c603840NfXLIZ3 = c604030NfqLIZ.LIZ()) != null && (listLIZ = c603840NfXLIZ3.LIZ()) != null) {
                            TabKitPresenter tabKitPresenter = this.LIZ;
                            Iterator<T> it = listLIZ.iterator();
                            while (it.hasNext()) {
                                ExtensionsKt$toBaseMetricEvent2$1 extensionsKt$toBaseMetricEvent2$1LJIIZILJ = ExtensionsKt.LJIIZILJ(tabKitPresenter.LLJJL((C603720NfL) it.next(), c603390Neo2), c603390Neo2, c603840NfXLIZ3);
                                if (extensionsKt$toBaseMetricEvent2$1LJIIZILJ != null) {
                                    extensionsKt$toBaseMetricEvent2$1LJIIZILJ.post(null, null);
                                }
                            }
                        }
                    }
                });
            }
            C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL3 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL3.k) != null && (value = mutableLiveData2.getValue()) != null) {
                c603390Neo = value.LIZ;
            } else {
                c603390Neo = null;
            }
            if (c603740NfN != null && (listLIZJ = c603740NfN.LIZJ()) != null) {
                for (C603810NfU c603810NfU : listLIZJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nav_item_");
                    sb.append(c603810NfU.LIZLLL());
                    String strRelease = StringBuilderCache.release(sb);
                    C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL4 == null || (map2 = c603250NeaLLJLILLLLZIIL4.s) == null || !Intrinsics.areEqual(map2.get(strRelease), Boolean.TRUE)) {
                        C603250Nea c603250NeaLLJLILLLLZIIL5 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL5 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL5.q) != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("item_name", c603810NfU.LIZLLL());
                            jSONObject.put("nav_item", c603810NfU.LJFF);
                            c603260Neb.LIZ("ecTabKit.navItemDidShow", jSONObject);
                        }
                        C604030Nfq c604030NfqLIZ = c603810NfU.LIZ();
                        if (c604030NfqLIZ != null) {
                            c603840NfXLIZ = c604030NfqLIZ.LIZ();
                        } else {
                            c603840NfXLIZ = null;
                        }
                        C604030Nfq c604030NfqLIZ2 = c603810NfU.LIZ();
                        if (c604030NfqLIZ2 != null && (c603840NfXLIZ2 = c604030NfqLIZ2.LIZ()) != null && (listLIZJ2 = c603840NfXLIZ2.LIZJ()) != null) {
                            Iterator<T> it = listLIZJ2.iterator();
                            while (it.hasNext()) {
                                ExtensionsKt$toBaseMetricEvent2$1 extensionsKt$toBaseMetricEvent2$1LJIIZILJ = ExtensionsKt.LJIIZILJ((C603720NfL) it.next(), c603390Neo, c603840NfXLIZ);
                                if (extensionsKt$toBaseMetricEvent2$1LJIIZILJ != null) {
                                    extensionsKt$toBaseMetricEvent2$1LJIIZILJ.post(null, null);
                                }
                            }
                        }
                        C603250Nea c603250NeaLLJLILLLLZIIL6 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL6 != null && (map = c603250NeaLLJLILLLLZIIL6.s) != null) {
                            map.put(strRelease, Boolean.TRUE);
                        }
                    }
                }
            }
        }
        LLLII();
    }

    public final void LLJLLL(C603490Ney c603490Ney) {
        MutableLiveData<Boolean> mutableLiveData;
        ECTabLayout nativeTabLayout;
        ArrayList<C0BG7> arrayList;
        C603840NfX c603840NfXLIZ;
        List<C603720NfL> listLIZJ;
        TabKitEventContext tabKitEventContext;
        C603260Neb c603260Neb;
        C603260Neb c603260Neb2;
        MutableLiveData<C603390Neo> mutableLiveData2;
        C603390Neo value;
        Pair<Integer, Integer> pair;
        ViewGroup viewGroup;
        ITabKitComponentFactory iTabKitComponentFactory;
        boolean z;
        String strLJ;
        MixTabLayout mixTabLayout = this.f;
        if (mixTabLayout != null) {
            mixTabLayout.setVisibility(0);
        }
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.z) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            MixTabLayout mixTabLayout2 = this.f;
            if (mixTabLayout2 != null && (nativeTabLayout = mixTabLayout2.getNativeTabLayout()) != null) {
                MixTabLayout mixTabLayout3 = this.f;
                if (mixTabLayout3 != null) {
                    com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout3);
                    com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout3.b);
                    com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(mixTabLayout3.c);
                }
                MixTabLayout mixTabLayout4 = this.f;
                if (mixTabLayout4 != null) {
                    mixTabLayout4.setDefaultStyle(false);
                }
                nativeTabLayout.removeAllTabs();
                nativeTabLayout.removeOnTabSelectedListener(this.v);
                nativeTabLayout.addOnTabSelectedListener(this.v);
                List<C603390Neo> listLJIIIZ = c603490Ney.LJIIIZ();
                if (listLJIIIZ != null) {
                    int i = 0;
                    for (Object obj : listLJIIIZ) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C603390Neo c603390Neo = (C603390Neo) obj;
                        ECTabLayout.Tab tabNewTab = nativeTabLayout.newTab();
                        Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab(...)");
                        C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL2 != null && (iTabKitComponentFactory = c603250NeaLLJLILLLLZIIL2.G) != null) {
                            Context context = getView().getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C601480Nbj c601480NbjCreateBottomTabItemView = iTabKitComponentFactory.createBottomTabItemView(context);
                            if (c601480NbjCreateBottomTabItemView != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c601480NbjCreateBottomTabItemView, new ViewGroup.LayoutParams(-1, -1));
                                c601480NbjCreateBottomTabItemView.setTab(c603390Neo);
                                c601480NbjCreateBottomTabItemView.setSelected(false);
                                C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
                                if (c603250NeaLLJLILLLLZIIL3 != null && c603250NeaLLJLILLLLZIIL3.isFullScreen()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c601480NbjCreateBottomTabItemView.setFullScreenState(z);
                                tabNewTab.setCustomView(c601480NbjCreateBottomTabItemView);
                                ECTabLayout.TabView tabView = tabNewTab.view;
                                if ((tabView instanceof ViewGroup) && tabView != null) {
                                    tabView.setClipToPadding(false);
                                    tabView.setClipChildren(false);
                                }
                                nativeTabLayout.addTab(tabNewTab, false);
                                C603310Neg c603310NegLJFF = c603390Neo.LJFF();
                                if (c603310NegLJFF != null && (strLJ = c603310NegLJFF.LJ()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c601480NbjCreateBottomTabItemView, new ACListenerS3S1200000_6(this, c603390Neo, strLJ, 5));
                                }
                                ECTabLayout.TabView tabView2 = tabNewTab.view;
                                if ((tabView2 instanceof View) && tabView2 != null) {
                                    tabView2.setEnabled(!Intrinsics.areEqual(c603390Neo.LJIIZILJ(), Boolean.TRUE));
                                }
                                i = i2;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                View childAt = nativeTabLayout.getChildAt(0);
                if ((childAt instanceof ViewGroup) && (viewGroup = (ViewGroup) childAt) != null) {
                    viewGroup.setClipToPadding(false);
                    viewGroup.setClipChildren(false);
                }
                C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL4 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL4.j) != null && (value = mutableLiveData2.getValue()) != null && (pair = value.LJIIZILJ) != null) {
                    nativeTabLayout.selectTab(pair.getFirst().intValue());
                }
                LLLFZ();
                List<C603390Neo> listLJIIIZ2 = c603490Ney.LJIIIZ();
                if (listLJIIIZ2 != null) {
                    int i3 = 0;
                    for (Object obj2 : listLJIIIZ2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C603390Neo tab = (C603390Neo) obj2;
                        C603250Nea c603250NeaLLJLILLLLZIIL5 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL5 != null && (c603260Neb2 = c603250NeaLLJLILLLLZIIL5.q) != null) {
                            c603260Neb2.LIZIZ(tab);
                        }
                        C603250Nea c603250NeaLLJLILLLLZIIL6 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL6 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL6.q) != null) {
                            Intrinsics.checkNotNullParameter(tab, "tab");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tab_id", tab.LJIILIIL());
                            jSONObject.put("tab_item", tab.LJIJI);
                            c603260Neb.LIZ("ecTabKit.bottomTabItemDidShow", jSONObject);
                        }
                        C604030Nfq c604030NfqLIZ = tab.LIZ();
                        if (c604030NfqLIZ != null && (c603840NfXLIZ = c604030NfqLIZ.LIZ()) != null && (listLIZJ = c603840NfXLIZ.LIZJ()) != null) {
                            Iterator<T> it = listLIZJ.iterator();
                            while (it.hasNext()) {
                                ExtensionsKt$toBaseMetricEvent2$3 extensionsKt$toBaseMetricEvent2$3LJIJ = ExtensionsKt.LJIJ((C603720NfL) it.next(), tab);
                                if (extensionsKt$toBaseMetricEvent2$3LJIJ != null) {
                                    BaseEventContext[] baseEventContextArr = new BaseEventContext[1];
                                    C603250Nea c603250NeaLLJLILLLLZIIL7 = LLJLILLLLZIIL();
                                    if (c603250NeaLLJLILLLLZIIL7 != null) {
                                        tabKitEventContext = c603250NeaLLJLILLLLZIIL7.i;
                                    } else {
                                        tabKitEventContext = null;
                                    }
                                    baseEventContextArr[0] = tabKitEventContext;
                                    extensionsKt$toBaseMetricEvent2$3LJIJ.with(baseEventContextArr);
                                    extensionsKt$toBaseMetricEvent2$3LJIJ.post(null, null);
                                }
                            }
                        }
                        i3 = i4;
                    }
                }
                Iterator it2 = ((ArrayList) ExtensionsKt.LJIIIZ(nativeTabLayout)).iterator();
                while (it2.hasNext()) {
                    ECTabLayout.Tab tab2 = (ECTabLayout.Tab) it2.next();
                    C603250Nea c603250NeaLLJLILLLLZIIL8 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL8 != null && (arrayList = c603250NeaLLJLILLLLZIIL8.K) != null) {
                        Iterator<C0BG7> it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            C0BG7 next = it3.next();
                            View customView = tab2.getCustomView();
                            Intrinsics.checkNotNull(customView, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.view.BaseTabItemView");
                            C603390Neo tab3 = ((C601510Nbm) customView).getTab();
                            if (tab3 != null) {
                                tab2.isSelected();
                                next.LLLZIL(tab3);
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        C603970Nfk c603970NfkLIZJ = c603490Ney.LIZJ();
        if (c603970NfkLIZJ == null) {
            return;
        }
        LLJZ(c603970NfkLIZJ, this.f, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:241:0x053c  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @Override // X.InterfaceC604270NgE
    public final void a2(int i, boolean z) {
        TabKitRouterParams tabKitRouterParamsHl1;
        Integer pageModal;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (tabKitRouterParamsHl1 = c603250NeaLLJLILLLLZIIL.hl1()) != null && (pageModal = tabKitRouterParamsHl1.getPageModal()) != null && pageModal.intValue() == 1) {
            this.a.a2(i, z);
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void LJLJLLL(Object value, String key) {
        C603270Nec c603270Nec;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (c603270Nec = c603250NeaLLJLILLLLZIIL.d) != null) {
            MutableLiveData<Object> mutableLiveData = c603270Nec.LIZIZ.get(key);
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData<>();
                c603270Nec.LIZIZ.put(key, mutableLiveData);
            }
            mutableLiveData.setValue(value);
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void LLJI(ECBaseBridgeMethod.IReturn iReturn, JSONObject params) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Object obj = this.a;
        if ((obj instanceof Fragment) && (fragment = (Fragment) obj) != null) {
            boolean z = true;
            if (params.optInt("skipPermissionRequest") != 1) {
                z = false;
            }
            IECContactService iECContactService = this.D;
            if (iECContactService != null) {
                iECContactService.requestPermission(fragment, z, iReturn);
            }
        }
    }

    public final C603720NfL LLJJL(C603720NfL c603720NfL, C603390Neo c603390Neo) {
        Object objCreateFailure;
        if (!((Boolean) this.f7280t.getValue()).booleanValue()) {
            return c603720NfL;
        }
        try {
            objCreateFailure = ExtensionsKt.LIZLLL(c603720NfL, LLJL(c603390Neo));
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.tab17", "apbtmp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C603720NfL c603720NfL2 = (C603720NfL) objCreateFailure;
        if (c603720NfL2 != null) {
            return c603720NfL2;
        }
        return c603720NfL;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    @Override // X.InterfaceC603960Nfj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(com.bytedance.android.shopping.store.tabkit.view.ScrollableViewPager r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "viewPager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9.b
            if (r0 == 0) goto Lae
            boolean r0 = r8.c
            r3 = 0
            r7 = 0
            if (r0 == 0) goto Ld9
            X.0Nea r0 = r8.LLJLILLLLZIIL()
            if (r0 == 0) goto Lf9
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            androidx.lifecycle.MutableLiveData<X.0Ney> r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            X.0Ney r0 = (X.C603490Ney) r0
            if (r0 == 0) goto Lf9
            java.util.List r0 = r0.LJIIIZ()
            if (r0 == 0) goto Lf9
            java.util.Iterator r5 = r0.iterator()
            r2 = 0
        L2e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lf9
            java.lang.Object r4 = r5.next()
            X.0Neo r4 = (X.C603390Neo) r4
            boolean r0 = r4.LJI()
            if (r0 != 0) goto Lb7
            if (r6 == 0) goto Lb3
            int r0 = r6.intValue()
            if (r2 != r0) goto Lb3
        L48:
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "顶底tab切换"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "滑动选中的tab_id="
            r1.<init>(r0)
            java.lang.Integer r0 = r4.LJIILIIL()
            r1.append(r0)
            java.lang.String r0 = ",对应的index="
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = r1.toString()
            r2.d(r0)
            java.lang.String r0 = "slide"
            r8.LLLFFI(r4, r0)
            com.bytedance.android.shopping.store.brandmall.events.EcomPageCrossSlideEvent r2 = new com.bytedance.android.shopping.store.brandmall.events.EcomPageCrossSlideEvent
            r2.<init>()
            java.util.Map r0 = r4.LJII()
            if (r0 == 0) goto L80
            r2.appendParam(r0)
        L80:
            X.0Nea r0 = r8.LLJLILLLLZIIL()
            java.lang.String r1 = "main_tab"
            if (r0 == 0) goto Lb1
            X.0Neo r0 = r0.f1875m
            if (r0 == 0) goto Lb1
            java.util.Map r0 = r0.LJII()
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
        L98:
            r2.appendParam(r1, r0)
            r0 = 1
            com.bytedance.android.ec.core.event.BaseEventContext[] r1 = new com.bytedance.android.ec.core.event.BaseEventContext[r0]
            X.0Nea r0 = r8.LLJLILLLLZIIL()
            if (r0 == 0) goto Laf
            com.bytedance.android.shopping.store.tabkit.events.TabKitEventContext r0 = r0.i
        La6:
            r1[r7] = r0
            r2.with(r1)
            r2.post(r3, r3)
        Lae:
            return
        Laf:
            r0 = r3
            goto La6
        Lb1:
            r0 = r3
            goto L98
        Lb3:
            int r2 = r2 + 1
            goto L2e
        Lb7:
            java.util.List r0 = r4.LJIIL()
            if (r0 == 0) goto L2e
            java.util.Iterator r1 = r0.iterator()
        Lc1:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r4 = r1.next()
            X.0Neo r4 = (X.C603390Neo) r4
            if (r6 == 0) goto Ld6
            int r0 = r6.intValue()
            if (r2 != r0) goto Ld6
            goto Lf7
        Ld6:
            int r2 = r2 + 1
            goto Lc1
        Ld9:
            X.0Nea r0 = r8.LLJLILLLLZIIL()
            if (r0 == 0) goto Lf9
            androidx.lifecycle.MutableLiveData<X.0Neo> r0 = r0.j
            if (r0 == 0) goto Lf9
            java.lang.Object r0 = r0.getValue()
            X.0Neo r0 = (X.C603390Neo) r0
            if (r0 == 0) goto Lf9
            java.util.List r0 = r0.LJIIL()
            if (r0 == 0) goto Lf9
            java.lang.Object r4 = r0.get(r10)
            X.0Neo r4 = (X.C603390Neo) r4
        Lf7:
            if (r4 != 0) goto L48
        Lf9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitPresenter.LJJIIZI(com.bytedance.android.shopping.store.tabkit.view.ScrollableViewPager, int):void");
    }

    public final void LLLFFI(C603390Neo c603390Neo, String str) {
        C603390Neo c603390NeoLIZLLL;
        C603390Neo c603390Neo2;
        C603390Neo value;
        C603250Nea c603250NeaLLJLILLLLZIIL;
        String string;
        TabKitEventContext tabKitEventContext;
        Integer numFl1;
        TabKitRouterParams tabKitRouterParamsHl1;
        int i;
        MutableLiveData<C598070NRa> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MixTabLayout mixTabLayout;
        C590960Mzr hybridTabLayout;
        MutableLiveData<Boolean> mutableLiveData3;
        MixTabLayout mixTabLayout2;
        C590960Mzr hybridTabLayout2;
        Integer numLIZ;
        C603260Neb c603260Neb;
        String strLIZIZ;
        String strLIZ;
        C603390Neo c603390Neo3;
        ScrollableViewPager scrollableViewPager;
        String strLIZIZ2;
        ECTabLayout nativeTabLayout;
        Integer second;
        C603250Nea c603250NeaLLJLILLLLZIIL2;
        int i2;
        List<C603390Neo> listLJIIIZ;
        PagerAdapter adapter;
        C610960Nr1 c610960Nr1;
        MutableLiveData<C603490Ney> mutableLiveData4;
        C603490Ney value2;
        TabKitTabFragment tabKitTabFragmentKl1;
        TabKitTabFragment tabKitTabFragmentKl12;
        PagerAdapter adapter2;
        C610960Nr1 c610960Nr12;
        C603250Nea c603250NeaLLJLILLLLZIIL3;
        MutableLiveData<C603390Neo> mutableLiveData5;
        C603390Neo value3;
        TabKitTabFragment tabKitTabFragmentKl13;
        TabKitTabFragment tabKitTabFragmentKl14;
        MutableLiveData<C603390Neo> mutableLiveData6;
        MutableLiveData<C603390Neo> mutableLiveData7;
        MutableLiveData<C598070NRa> mutableLiveData8;
        C603390Neo c603390Neo4;
        MutableLiveData<C598070NRa> mutableLiveData9;
        C598070NRa value4;
        MutableLiveData<C598070NRa> mutableLiveData10;
        C598070NRa value5;
        List<C603390Neo> listLJIIL;
        if (c603390Neo.LJI()) {
            c603390NeoLIZLLL = c603390Neo.LIZLLL();
            if (c603390NeoLIZLLL == null && ((listLJIIL = c603390Neo.LJIIL()) == null || (c603390NeoLIZLLL = (C603390Neo) CollectionsKt___CollectionsKt.first((List) listLJIIL)) == null)) {
                return;
            }
        } else {
            c603390NeoLIZLLL = c603390Neo;
        }
        C603390Neo c603390Neo5 = c603390Neo.LJIILLIIL;
        int iHashCode = 0;
        if (c603390Neo5 == null) {
            c603390Neo5 = c603390Neo;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL4 != null && (mutableLiveData10 = c603250NeaLLJLILLLLZIIL4.k) != null && (value5 = mutableLiveData10.getValue()) != null) {
            c603390Neo2 = value5.LIZ;
        } else {
            c603390Neo2 = null;
        }
        if (Intrinsics.areEqual(c603390NeoLIZLLL, c603390Neo2)) {
            ECLogService.INSTANCE.tag("ECTabKitDebug").i("TabKitPresenter select same tab");
            return;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL5 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL5 != null) {
            C603250Nea c603250NeaLLJLILLLLZIIL6 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL6 != null && (mutableLiveData9 = c603250NeaLLJLILLLLZIIL6.k) != null && (value4 = mutableLiveData9.getValue()) != null) {
                c603390Neo4 = value4.LIZ;
            } else {
                c603390Neo4 = null;
            }
            c603250NeaLLJLILLLLZIIL5.f1875m = c603390Neo4;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL7 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL7 != null && (mutableLiveData8 = c603250NeaLLJLILLLLZIIL7.k) != null) {
            mutableLiveData8.setValue(new C598070NRa(c603390NeoLIZLLL, str));
        }
        TabKitMainContainerView tabKitMainContainerView = this.r;
        if (tabKitMainContainerView != null) {
            tabKitMainContainerView.setCurrentTab(c603390NeoLIZLLL);
        }
        Pair<Integer, Integer> pair = c603390NeoLIZLLL.LJIIZILJ;
        c603390Neo5.LJIJ = pair.getSecond();
        C603250Nea c603250NeaLLJLILLLLZIIL8 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL8 != null && (mutableLiveData7 = c603250NeaLLJLILLLLZIIL8.j) != null) {
            value = mutableLiveData7.getValue();
        } else {
            value = null;
        }
        boolean z = !Intrinsics.areEqual(value, c603390Neo5);
        if (z) {
            C603250Nea c603250NeaLLJLILLLLZIIL9 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL9 != null && (mutableLiveData6 = c603250NeaLLJLILLLLZIIL9.j) != null) {
                mutableLiveData6.setValue(c603390Neo5);
            }
            if (!this.c) {
                ScrollableViewPager scrollableViewPager2 = this.b;
                if (scrollableViewPager2 != null) {
                    adapter2 = scrollableViewPager2.getAdapter();
                } else {
                    adapter2 = null;
                }
                if ((adapter2 instanceof C610960Nr1) && (c610960Nr12 = (C610960Nr1) adapter2) != null && (c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL()) != null && (mutableLiveData5 = c603250NeaLLJLILLLLZIIL3.j) != null && (value3 = mutableLiveData5.getValue()) != null) {
                    LinkedList<TabKitTabFragment> linkedList = c610960Nr12.a;
                    linkedList.clear();
                    if (!value3.LJI()) {
                        C603250Nea c603250NeaLLJLILLLLZIIL10 = LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL10 != null && (tabKitTabFragmentKl14 = c603250NeaLLJLILLLLZIIL10.kl1(value3, true)) != null) {
                            linkedList.add(tabKitTabFragmentKl14);
                        }
                    } else {
                        List<C603390Neo> listLJIIL2 = value3.LJIIL();
                        if (listLJIIL2 != null) {
                            for (C603390Neo c603390Neo6 : listLJIIL2) {
                                C603250Nea c603250NeaLLJLILLLLZIIL11 = LLJLILLLLZIIL();
                                if (c603250NeaLLJLILLLLZIIL11 != null && (tabKitTabFragmentKl13 = c603250NeaLLJLILLLLZIIL11.kl1(c603390Neo6, true)) != null) {
                                    linkedList.add(tabKitTabFragmentKl13);
                                }
                            }
                        }
                    }
                    c610960Nr12.notifyDataSetChanged();
                }
            }
        }
        if (this.c) {
            if (!this.C) {
                ScrollableViewPager scrollableViewPager3 = this.b;
                if (scrollableViewPager3 != null) {
                    adapter = scrollableViewPager3.getAdapter();
                } else {
                    adapter = null;
                }
                if ((adapter instanceof C610960Nr1) && (c610960Nr1 = (C610960Nr1) adapter) != null) {
                    LinkedList<TabKitTabFragment> linkedList2 = c610960Nr1.a;
                    linkedList2.clear();
                    C603250Nea c603250NeaLLJLILLLLZIIL12 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL12 != null && (mutableLiveData4 = c603250NeaLLJLILLLLZIIL12.b) != null && (value2 = mutableLiveData4.getValue()) != null) {
                        List<C603390Neo> listLJIIIZ2 = value2.LJIIIZ();
                        if (listLJIIIZ2 != null) {
                            for (C603390Neo c603390Neo7 : listLJIIIZ2) {
                                if (!c603390Neo7.LJI()) {
                                    C603250Nea c603250NeaLLJLILLLLZIIL13 = LLJLILLLLZIIL();
                                    if (c603250NeaLLJLILLLLZIIL13 != null && (tabKitTabFragmentKl1 = c603250NeaLLJLILLLLZIIL13.kl1(c603390Neo7, true)) != null) {
                                        linkedList2.add(tabKitTabFragmentKl1);
                                    }
                                } else {
                                    List<C603390Neo> listLJIIL3 = c603390Neo7.LJIIL();
                                    if (listLJIIL3 != null) {
                                        for (C603390Neo c603390Neo8 : listLJIIL3) {
                                            C603250Nea c603250NeaLLJLILLLLZIIL14 = LLJLILLLLZIIL();
                                            if (c603250NeaLLJLILLLLZIIL14 != null && (tabKitTabFragmentKl12 = c603250NeaLLJLILLLLZIIL14.kl1(c603390Neo8, true)) != null) {
                                                linkedList2.add(tabKitTabFragmentKl12);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        this.C = true;
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("顶底tab切换");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fragments.size=");
                        sb.append(linkedList2.size());
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        c610960Nr1.notifyDataSetChanged();
                    }
                }
            }
            if (!Intrinsics.areEqual(str, "slide") && (c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL()) != null) {
                Integer numLJIILIIL = c603390NeoLIZLLL.LJIILIIL();
                C603490Ney value6 = c603250NeaLLJLILLLLZIIL2.b.getValue();
                if (value6 != null && (listLJIIIZ = value6.LJIIIZ()) != null) {
                    i2 = 0;
                    loop3: for (C603390Neo c603390Neo9 : listLJIIIZ) {
                        if (!c603390Neo9.LJI()) {
                            if (Intrinsics.areEqual(c603390Neo9.LJIILIIL(), numLJIILIIL)) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            List<C603390Neo> listLJIIL4 = c603390Neo9.LJIIL();
                            if (listLJIIL4 != null) {
                                Iterator<T> it = listLJIIL4.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.areEqual(((C603390Neo) it.next()).LJIILIIL(), numLJIILIIL)) {
                                        break loop3;
                                    } else {
                                        i2++;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    i2 = 0;
                }
                i2++;
                int iIntValue = Integer.valueOf(i2).intValue();
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("顶底tab切换");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("action=");
                sb2.append(str);
                sb2.append(",选中的tab_id=");
                sb2.append(c603390NeoLIZLLL.LJIILIIL());
                sb2.append(",对应的index=");
                sb2.append(iIntValue);
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                ScrollableViewPager scrollableViewPager4 = this.b;
                if (scrollableViewPager4 != null) {
                    scrollableViewPager4.setCurrentItem(iIntValue, false);
                }
            }
        }
        if (!this.c && (second = pair.getSecond()) != null) {
            int iIntValue2 = second.intValue();
            ScrollableViewPager scrollableViewPager5 = this.b;
            if (scrollableViewPager5 != null) {
                scrollableViewPager5.setCurrentItem(iIntValue2, false);
            }
        }
        if (z) {
            LLLIIIL();
        }
        MixTabLayout mixTabLayout3 = this.f;
        if (mixTabLayout3 != null && (nativeTabLayout = mixTabLayout3.getNativeTabLayout()) != null) {
            nativeTabLayout.selectTab(pair.getFirst().intValue());
        }
        LLLFZ();
        C603310Neg c603310NegLJFF = c603390NeoLIZLLL.LJFF();
        if (c603310NegLJFF != null && (strLIZIZ2 = c603310NegLJFF.LIZIZ()) != null && C337620D5h.LIZJ(strLIZIZ2)) {
            this.a.Oe(!Intrinsics.areEqual(Uri.parse(strLIZIZ2).getQueryParameter("status_bar_color"), "white"));
        }
        LLLII();
        LLLI(c603390NeoLIZLLL.LJIIIIZZ());
        if (c603390Neo5.LJI()) {
            LLLIIL();
            if (!this.n && (scrollableViewPager = this.b) != null) {
                scrollableViewPager.setScrollable(!ExtensionsKt.LJIIL(c603390NeoLIZLLL));
            }
        }
        C603250Nea c603250NeaLLJLILLLLZIIL15 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL15 != null && c603250NeaLLJLILLLLZIIL15.f1875m != null) {
            C603250Nea c603250NeaLLJLILLLLZIIL16 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL16 != null) {
                c603390Neo3 = c603250NeaLLJLILLLLZIIL16.f1875m;
            } else {
                c603390Neo3 = null;
            }
            if (!Intrinsics.areEqual(c603390NeoLIZLLL, c603390Neo3)) {
                LLL();
            }
        } else {
            C603250Nea c603250NeaLLJLILLLLZIIL17 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL17 != null) {
                c603250NeaLLJLILLLLZIIL17.n = Long.valueOf(System.currentTimeMillis());
            }
        }
        C603310Neg c603310NegLJFF2 = c603390Neo.LJFF();
        if ((c603310NegLJFF2 == null || (strLIZIZ = c603310NegLJFF2.LIZIZ()) == null || (strLIZ = C603600Nf9.LIZ(strLIZIZ)) == null || !(!StringsKt__StringsKt.isBlank(strLIZ)) || C603400Nep.LIZJ(C603400Nep.LIZLLL().LIZJ(), C603400Nep.LJFF().LIZJ(), strLIZ) <= 0) && ((c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL()) == null || (tabKitRouterParamsHl1 = c603250NeaLLJLILLLLZIIL.hl1()) == null || !tabKitRouterParamsHl1.getSingleTabMode() || !((Boolean) this.u.getValue()).booleanValue())) {
            PageViewEvent pageViewEvent = new PageViewEvent();
            if (((Boolean) this.f7280t.getValue()).booleanValue()) {
                pageViewEvent.appendParam(LLJL(c603390NeoLIZLLL));
            }
            Map<String, String> mapLJII = c603390NeoLIZLLL.LJII();
            if (mapLJII != null) {
                pageViewEvent.appendParam(mapLJII);
            }
            pageViewEvent.setEnterType(str);
            C603250Nea c603250NeaLLJLILLLLZIIL18 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL18 == null || (numFl1 = c603250NeaLLJLILLLLZIIL18.fl1()) == null || (string = numFl1.toString()) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            pageViewEvent.setAnchorTabId(string);
            BaseEventContext[] baseEventContextArr = new BaseEventContext[1];
            C603250Nea c603250NeaLLJLILLLLZIIL19 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL19 != null) {
                tabKitEventContext = c603250NeaLLJLILLLLZIIL19.i;
            } else {
                tabKitEventContext = null;
            }
            baseEventContextArr[0] = tabKitEventContext;
            pageViewEvent.with(baseEventContextArr);
            pageViewEvent.post(null, null);
        }
        C603250Nea c603250NeaLLJLILLLLZIIL20 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL20 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL20.q) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tab_id", c603390NeoLIZLLL.LJIILIIL());
            jSONObject.put("tab_item", c603390NeoLIZLLL.LJIJI);
            c603260Neb.LIZ("ecTabKit.tabDidChange", jSONObject);
        }
        C604010Nfo c604010NfoLJIIJ = c603390Neo.LJIIJ();
        if (c604010NfoLJIIJ != null && (numLIZ = c604010NfoLJIIJ.LIZ()) != null && numLIZ.intValue() == 2) {
            i = R.drawable.__res_0x7f085721;
        } else {
            i = R.drawable.__res_0x7f085722;
        }
        View view = this.l;
        if (view != null) {
            view.setBackgroundResource(i);
        }
        C603250Nea c603250NeaLLJLILLLLZIIL21 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL21 != null && (mutableLiveData3 = c603250NeaLLJLILLLLZIIL21.y) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.FALSE) && (mixTabLayout2 = this.e) != null && (hybridTabLayout2 = mixTabLayout2.getHybridTabLayout()) != null) {
            hybridTabLayout2.LIZ(c603390Neo5, c603390NeoLIZLLL);
        }
        C603250Nea c603250NeaLLJLILLLLZIIL22 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL22 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL22.z) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.FALSE) && (mixTabLayout = this.f) != null && (hybridTabLayout = mixTabLayout.getHybridTabLayout()) != null) {
            hybridTabLayout.LIZ(c603390Neo5, c603390NeoLIZLLL);
        }
        C603250Nea c603250NeaLLJLILLLLZIIL23 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL23 != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL23.l) != null) {
            mutableLiveData.setValue(new C598070NRa(c603390NeoLIZLLL, str));
        }
        ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("红人店tab问题");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("顶tab:");
        sb3.append(c603390NeoLIZLLL.LJIILIIL());
        sb3.append(",viewModel:");
        C603250Nea c603250NeaLLJLILLLLZIIL24 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL24 != null) {
            iHashCode = c603250NeaLLJLILLLLZIIL24.hashCode();
        }
        sb3.append(iHashCode);
        eCLoggerTag3.d(StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC603960Nfj
    public final void LJJIIJ(ScrollableViewPager viewPager, int i, int i2) {
        int size;
        ECTabKitView tabKitView;
        C590960Mzr hybridTabLayout;
        ECTabKitView tabKitView2;
        C590960Mzr hybridTabLayout2;
        ECTabKitView tabKitView3;
        MutableLiveData<C603390Neo> mutableLiveData;
        C603390Neo value;
        List<C603390Neo> listLJIIL;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL.j) != null && (value = mutableLiveData.getValue()) != null && (listLJIIL = value.LJIIL()) != null) {
            size = listLJIIL.size();
        } else {
            size = 0;
        }
        int width = viewPager.getWidth();
        if (size > 1) {
            int i3 = (size - 1) * width;
            int i4 = (i * width) + i2;
            MixTabLayout mixTabLayout = this.e;
            if (mixTabLayout != null && (hybridTabLayout2 = mixTabLayout.getHybridTabLayout()) != null && (tabKitView3 = hybridTabLayout2.getTabKitView()) != null) {
                tabKitView3.onTabContainerScrollChange(i4, i3);
            }
            MixTabLayout mixTabLayout2 = this.f;
            if (mixTabLayout2 != null && (hybridTabLayout = mixTabLayout2.getHybridTabLayout()) != null && (tabKitView2 = hybridTabLayout.getTabKitView()) != null) {
                tabKitView2.onTabContainerScrollChange(i4, i3);
            }
            C590950Mzq c590950Mzq = this.o;
            if (c590950Mzq != null && (tabKitView = c590950Mzq.getTabKitView()) != null) {
                tabKitView.onTabContainerScrollChange(i4, i3);
            }
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void LJLLILLLL(int i, String str, JSONObject jSONObject) {
        C603390Neo c603390NeoIl1;
        String strLIZIZ;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        String strZk1;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (c603390NeoIl1 = c603250NeaLLJLILLLLZIIL.il1(Integer.valueOf(i))) != null) {
            if (C337620D5h.LIZJ(str)) {
                C603310Neg c603310NegLJFF = c603390NeoIl1.LJFF();
                if (c603310NegLJFF != null) {
                    C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL2 != null) {
                        strZk1 = c603250NeaLLJLILLLLZIIL2.Zk1(str);
                    } else {
                        strZk1 = null;
                    }
                    c603310NegLJFF.LJFF(strZk1);
                    return;
                }
                return;
            }
            C603310Neg c603310NegLJFF2 = c603390NeoIl1.LJFF();
            if (c603310NegLJFF2 == null || (strLIZIZ = c603310NegLJFF2.LIZIZ()) == null) {
                return;
            }
            Uri uri = Uri.parse(strLIZIZ);
            ArrayList arrayList = new ArrayList(uri.getQueryParameterNames());
            if (jSONObject != null && (itKeys2 = jSONObject.keys()) != null) {
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    if (arrayList.contains(next)) {
                        arrayList.remove(next);
                    }
                }
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next2 = itKeys.next();
                    builderBuildUpon.appendQueryParameter(next2, jSONObject.optString(next2));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
            C603310Neg c603310NegLJFF3 = c603390NeoIl1.LJFF();
            if (c603310NegLJFF3 == null) {
                return;
            }
            c603310NegLJFF3.LJFF(builderBuildUpon.build().toString());
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void LLIIJLIL(int i, final boolean z, boolean z2) throws JSONException {
        MutableLiveData<C598070NRa> mutableLiveData;
        C598070NRa value;
        C603390Neo c603390Neo;
        MutableLiveData<Boolean> mutableLiveData2;
        HashMap<C603390Neo, Boolean> map;
        boolean z3;
        float f;
        C603260Neb c603260Neb;
        HashMap<C603390Neo, C604070Nfu> map2;
        MutableLiveData<Integer> mutableLiveData3;
        Integer value2;
        MutableLiveData<Integer> mutableLiveData4;
        Integer value3;
        MutableLiveData<Boolean> mutableLiveData5;
        TabKitTabFragment tabKitTabFragmentKl1;
        C603340Nej c603340Nej;
        C603250Nea c603250NeaLLJLILLLLZIIL;
        MutableLiveData<Boolean> mutableLiveData6;
        C603250Nea c603250NeaLLJLILLLLZIIL2 = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL2 != null && (mutableLiveData = c603250NeaLLJLILLLLZIIL2.k) != null && (value = mutableLiveData.getValue()) != null && (c603390Neo = value.LIZ) != null) {
            final View titleContainer = null;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 && (c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL()) != null && (mutableLiveData6 = c603250NeaLLJLILLLLZIIL.z) != null && Intrinsics.areEqual(mutableLiveData6.getValue(), Boolean.TRUE)) {
                        titleContainer = this.f;
                    }
                } else {
                    C603250Nea c603250NeaLLJLILLLLZIIL3 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL3 != null && (mutableLiveData5 = c603250NeaLLJLILLLLZIIL3.y) != null && Intrinsics.areEqual(mutableLiveData5.getValue(), Boolean.TRUE)) {
                        if (c603390Neo.LJIILLIIL != null) {
                            titleContainer = this.e;
                        } else {
                            C603250Nea c603250NeaLLJLILLLLZIIL4 = LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL4 != null) {
                                tabKitTabFragmentKl1 = c603250NeaLLJLILLLLZIIL4.kl1(c603390Neo, true);
                            } else {
                                tabKitTabFragmentKl1 = null;
                            }
                            if (tabKitTabFragmentKl1 instanceof TabKitHybridTabFragment) {
                                titleContainer = ((TabKitHybridTabFragment) tabKitTabFragmentKl1).z;
                            } else if ((tabKitTabFragmentKl1 instanceof C603350Nek) && (c603340Nej = ((C603350Nek) tabKitTabFragmentKl1).g) != null) {
                                titleContainer = c603340Nej.getTitleContainer();
                            }
                        }
                    }
                    C603250Nea c603250NeaLLJLILLLLZIIL5 = LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL5 != null && (map2 = c603250NeaLLJLILLLLZIIL5.u) != null) {
                        C604070Nfu c604070Nfu = map2.get(c603390Neo);
                        if (c604070Nfu == null) {
                            C604070Nfu c604070Nfu2 = new C604070Nfu();
                            C603250Nea c603250NeaLLJLILLLLZIIL6 = LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL6 != null && (mutableLiveData4 = c603250NeaLLJLILLLLZIIL6.a) != null && (value3 = mutableLiveData4.getValue()) != null && value3.intValue() == 1) {
                                c604070Nfu2.LIZ = Boolean.valueOf(z);
                            } else {
                                c604070Nfu2.LIZIZ = Boolean.valueOf(z);
                            }
                            map2.put(c603390Neo, c604070Nfu2);
                        } else {
                            C603250Nea c603250NeaLLJLILLLLZIIL7 = LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL7 != null && (mutableLiveData3 = c603250NeaLLJLILLLLZIIL7.a) != null && (value2 = mutableLiveData3.getValue()) != null && value2.intValue() == 1) {
                                c604070Nfu.LIZ = Boolean.valueOf(z);
                            } else {
                                c604070Nfu.LIZIZ = Boolean.valueOf(z);
                            }
                        }
                    }
                }
            } else {
                C603250Nea c603250NeaLLJLILLLLZIIL8 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL8 != null && (map = c603250NeaLLJLILLLLZIIL8.f1876t) != null) {
                    map.remove(c603390Neo);
                    map.put(c603390Neo, Boolean.valueOf(z));
                }
                C603250Nea c603250NeaLLJLILLLLZIIL9 = LLJLILLLLZIIL();
                if (c603250NeaLLJLILLLLZIIL9 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL9.y) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                    titleContainer = this.j;
                }
            }
            C603250Nea c603250NeaLLJLILLLLZIIL10 = LLJLILLLLZIIL();
            if (c603250NeaLLJLILLLLZIIL10 != null && (c603260Neb = c603250NeaLLJLILLLLZIIL10.q) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("component", i);
                jSONObject.put("visibility", z);
                jSONObject.put("animated", z2);
                c603260Neb.LIZ("ecTabKit.componentVisibilityDidChange", jSONObject);
            }
            if (titleContainer == null) {
                return;
            }
            if (z2) {
                if (titleContainer.getVisibility() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 != z) {
                    float[] fArr = new float[2];
                    float f2 = 0.0f;
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    fArr[0] = f;
                    if (z) {
                        f2 = 1.0f;
                    }
                    fArr[1] = f2;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(titleContainer, "alpha", fArr);
                    objectAnimatorOfFloat.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03Z2
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (!z) {
                                titleContainer.setVisibility(8);
                                titleContainer.setAlpha(1.0f);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (z) {
                                titleContainer.setAlpha(0.0f);
                                titleContainer.setVisibility(0);
                            }
                        }
                    });
                    objectAnimatorOfFloat.start();
                    return;
                }
            }
            if (z) {
                titleContainer.setVisibility(0);
            } else {
                titleContainer.setVisibility(8);
            }
        }
    }

    public final void LLJZ(C603970Nfk tabBarDynamicConfig, final MixTabLayout mixTabLayout, final boolean z) {
        C590960Mzr hybridTabLayout;
        int iIntValue;
        HashMap<String, String> paramsMap;
        Integer intOrNull;
        if (mixTabLayout != null) {
            hybridTabLayout = mixTabLayout.getHybridTabLayout();
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout);
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout.c);
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(mixTabLayout.b);
        } else {
            hybridTabLayout = null;
        }
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null) {
            if (hybridTabLayout != null) {
                Intrinsics.checkNotNullParameter(tabBarDynamicConfig, "tabBarDynamicConfig");
                ViewGroup.LayoutParams layoutParams = hybridTabLayout.getLayoutParams();
                String strLIZIZ = tabBarDynamicConfig.LIZIZ();
                int iIntValue2 = 0;
                if (strLIZIZ != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZIZ)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                layoutParams.height = iIntValue;
                String strLIZ = tabBarDynamicConfig.LIZ();
                if (strLIZ != null) {
                    TabKitRouterParams tabKitRouterParamsHl1 = c603250NeaLLJLILLLLZIIL.hl1();
                    if (tabKitRouterParamsHl1 != null) {
                        paramsMap = tabKitRouterParamsHl1.getParamsMap();
                    } else {
                        paramsMap = null;
                    }
                    if (!(paramsMap instanceof Map)) {
                        paramsMap = null;
                    }
                    JSONObject jSONObject = new JSONObject(paramsMap);
                    HashMap<String, Object> map = hybridTabLayout.c;
                    map.put("bottom_tab_data", GsonProtectorUtils.toJson(new Gson(), c603250NeaLLJLILLLLZIIL.dl1()));
                    map.put("frame_data", GsonProtectorUtils.toJson(new Gson(), c603250NeaLLJLILLLLZIIL.b.getValue()));
                    map.put("tab_data", GsonProtectorUtils.toJson(new Gson(), c603250NeaLLJLILLLLZIIL.el1()));
                    map.put("router_params", jSONObject);
                    Integer value = c603250NeaLLJLILLLLZIIL.a.getValue();
                    if (value != null) {
                        iIntValue2 = value.intValue();
                    }
                    map.put("screen_state", Integer.valueOf(iIntValue2));
                    HashMap<String, Object> map2 = hybridTabLayout.d;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<Function1<C603390Neo, AbstractC603760NfP>> it = c603250NeaLLJLILLLLZIIL.r.LIZIZ.iterator();
                    while (it.hasNext()) {
                        AbstractC603760NfP abstractC603760NfPInvoke = it.next().invoke(null);
                        linkedHashMap.put(abstractC603760NfPInvoke.getName(), C603850NfY.LIZ(abstractC603760NfPInvoke));
                    }
                    ECLynxCard eCLynxCard = hybridTabLayout.a;
                    Context context = hybridTabLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, strLIZ, hybridTabLayout);
                    builder.ecBridgeMap(linkedHashMap);
                    builder.appendInitData(map2);
                    builder.ecGlobalProps(map2);
                    builder.lifecycle(hybridTabLayout);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Behavior() { // from class: X.0NfR
                        @Override // com.lynx.tasm.behavior.Behavior
                        public final LynxUI<?> createUI(LynxContext lynxContext) {
                            return new ECTabKitView(lynxContext);
                        }
                    });
                    builder.addConsumerBehavior(arrayList);
                    eCLynxCard.load(builder.build());
                    c603250NeaLLJLILLLLZIIL.o.add(hybridTabLayout.a);
                }
            } else {
                return;
            }
        } else if (hybridTabLayout == null) {
            return;
        }
        ArrayList<IECLynxCardLifeCycle> listener = hybridTabLayout.getListener();
        if (listener != null) {
            listener.add(new IECLynxCardLifeCycle() { // from class: X.0NKy
                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRealSuccess() {
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onDestroy() {
                    IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onFirstScreen() {
                    IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadStart() {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadSuccess() {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRuntimeReady() {
                    IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void createViewDuration(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onCreateKitViewEnd(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onPreCreateView(boolean z2) {
                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onReceivedError(LynxServiceError lynxServiceError) {
                    IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetup(Map<String, ? extends Object> map3) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map3);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void useCache(String str) {
                    IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTransDataTime(long j, long j2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) throws JSONException {
                    MutableLiveData<C603490Ney> mutableLiveData;
                    C603490Ney value2;
                    MutableLiveData<Boolean> mutableLiveData2;
                    MutableLiveData<C603490Ney> mutableLiveData3;
                    C603490Ney value3;
                    C603740NfN c603740NfNLJIIIIZZ;
                    MutableLiveData<C598070NRa> mutableLiveData4;
                    C598070NRa value4;
                    C603390Neo c603390Neo;
                    MutableLiveData<Boolean> mutableLiveData5;
                    Intrinsics.checkNotNullParameter(type, "type");
                    MixTabLayout mixTabLayout2 = mixTabLayout;
                    mixTabLayout2.getClass();
                    com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout2);
                    com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout2.b);
                    com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(mixTabLayout2.c);
                    if (z) {
                        C603250Nea c603250NeaLLJLILLLLZIIL2 = this.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL2 != null && (mutableLiveData5 = c603250NeaLLJLILLLLZIIL2.y) != null) {
                            mutableLiveData5.setValue(Boolean.TRUE);
                        }
                        C603250Nea c603250NeaLLJLILLLLZIIL3 = this.LLJLILLLLZIIL();
                        if (c603250NeaLLJLILLLLZIIL3 != null && (mutableLiveData3 = c603250NeaLLJLILLLLZIIL3.b) != null && (value3 = mutableLiveData3.getValue()) != null) {
                            TabKitPresenter tabKitPresenter = this;
                            tabKitPresenter.LLJZIJLIL(value3);
                            C603250Nea c603250NeaLLJLILLLLZIIL4 = tabKitPresenter.LLJLILLLLZIIL();
                            if (c603250NeaLLJLILLLLZIIL4 != null && (mutableLiveData4 = c603250NeaLLJLILLLLZIIL4.k) != null && (value4 = mutableLiveData4.getValue()) != null && (c603390Neo = value4.LIZ) != null) {
                                c603740NfNLJIIIIZZ = c603390Neo.LJIIIIZZ();
                            } else {
                                c603740NfNLJIIIIZZ = null;
                            }
                            tabKitPresenter.LLLI(c603740NfNLJIIIIZZ);
                            tabKitPresenter.LLLIIIL();
                        }
                        this.LLLIIL();
                        return;
                    }
                    C603250Nea c603250NeaLLJLILLLLZIIL5 = this.LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL5 != null && (mutableLiveData2 = c603250NeaLLJLILLLLZIIL5.z) != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                    C603250Nea c603250NeaLLJLILLLLZIIL6 = this.LLJLILLLLZIIL();
                    if (c603250NeaLLJLILLLLZIIL6 == null || (mutableLiveData = c603250NeaLLJLILLLLZIIL6.b) == null || (value2 = mutableLiveData.getValue()) == null) {
                        return;
                    }
                    this.LLJLLL(value2);
                }
            });
        }
    }

    @Override // X.InterfaceC604270NgE
    public final void LLILLJJLI(int i, long j, long j2, boolean z) {
        C603860NfZ c603860NfZ;
        C603980Nfl c603980Nfl;
        C603250Nea c603250NeaLLJLILLLLZIIL = LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (c603860NfZ = c603250NeaLLJLILLLLZIIL.c) != null) {
            if (i == 0) {
                c603980Nfl = c603860NfZ.LIZ;
            } else {
                c603980Nfl = c603860NfZ.LIZIZ.get(i);
                if (c603980Nfl == null) {
                    c603980Nfl = new C603980Nfl(0);
                    c603860NfZ.LIZIZ.put(i, c603980Nfl);
                }
            }
            c603980Nfl.LIZ = z;
            c603980Nfl.LIZIZ = j;
            c603980Nfl.LIZJ = j2;
        }
    }
}
