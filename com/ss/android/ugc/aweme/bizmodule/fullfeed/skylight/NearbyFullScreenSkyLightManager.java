package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight;

import X.AbstractC999390c0M;
import X.C992410bp6;
import X.C999260c09;
import X.C999310c0E;
import X.C999370c0K;
import X.C999380c0L;
import X.InterfaceC983800bbD;
import X.InterfaceC988050bi4;
import X.InterfaceC999480c0V;
import X.InterfaceC999700c0r;
import X.InterfaceC999890c1A;
import X.ViewTreeObserverOnGlobalLayoutListenerC999750c0w;
import Y.AComparatorS76S0000000_23;
import Y.AObjectS161S0100000_23;
import Y.AObjectS79S0200000_23;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card.CardContainerManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.ss.android.ugc.aweme.base.livedata.LiveDataBus;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.bizmodule.common.moving.NearbyGrouponTabMovingReminderComponent;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondLynxCard;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.lynxDiamonds.NearbySkylightLynxModule;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkylightContainLinearLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFullScreenSkyLightManager {
    public static final /* synthetic */ int LJIL = 0;
    public final LifecycleOwner LIZ;
    public final C999310c0E LIZIZ;
    public final NearbyHalfDialogManager LIZJ;
    public final InterfaceC983800bbD LIZLLL;
    public ViewGroup LJ;
    public ViewGroup LJFF;
    public NearbySkyLightTouchEventFrameLayout LJI;
    public View LJII;
    public SmartImageView LJIIIIZZ;
    public SmartImageView LJIIIZ;
    public final C999380c0L LJIIJ;
    public String LJIIJJI;
    public View LJIIL;
    public InterfaceC999480c0V LJIILIIL;
    public NearbySkylightDiamondPresenterV2 LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public C999370c0K<C992410bp6> LJIJJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC999750c0w LJIJJLI;

    public final void LIZ() {
        this.LIZIZ.b1.setValue(1);
        this.LIZIZ.P0.setValue(new C999260c09(3, 3));
        LiveDataBus liveDataBus = LiveDataBus.get();
        liveDataBus.getClass();
        liveDataBus.with("hide_toast_view", Object.class).setValue(0);
        NearbyGrouponTabMovingReminderComponent.w = Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r13) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager.LIZLLL(com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse):void");
    }

    public final boolean LIZJ(Fragment fragment, NearbySettingResponse nearbySettingResponse) {
        String imprId;
        List<NearbyDiamondCell> list;
        List<NearbyDiamondLynxCard> list2;
        NearbyDiamondGlobalReportParams nearbyDiamondGlobalReportParams;
        String str;
        boolean z;
        InterfaceC999700c0r<C992410bp6> interfaceC999700c0r;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        LogPbBean logPbBean;
        boolean z2 = false;
        this.LIZIZ.W = false;
        if (nearbySettingResponse != null && nearbySettingResponse.diamondDsl != null) {
            SharkMobHelper.LJ("rcvd_dsl", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sdk_version", "0.0.3")));
        }
        C992410bp6 c992410bp6 = new C992410bp6(this.LIZ);
        if (nearbySettingResponse != null && (logPbBean = nearbySettingResponse.logPb) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        c992410bp6.LIZIZ = imprId;
        c992410bp6.LJ = fragment;
        if (nearbySettingResponse != null) {
            list = nearbySettingResponse.diamond;
        } else {
            list = null;
        }
        c992410bp6.LIZ(list);
        if (nearbySettingResponse != null) {
            list2 = nearbySettingResponse.mLynxDiamonds;
        } else {
            list2 = null;
        }
        c992410bp6.LJI = list2;
        c992410bp6.LIZJ = this.LJIJ;
        if (nearbySettingResponse != null) {
            nearbyDiamondGlobalReportParams = nearbySettingResponse.globalReportParams;
        } else {
            nearbyDiamondGlobalReportParams = null;
        }
        c992410bp6.LJIIIIZZ = nearbyDiamondGlobalReportParams;
        if (nearbySettingResponse != null) {
            str = nearbySettingResponse.diamondDsl;
        } else {
            str = null;
        }
        c992410bp6.LJII = str;
        if (nearbySettingResponse != null && nearbySettingResponse.isCache) {
            z = true;
        } else {
            z = false;
        }
        c992410bp6.LIZLLL = z;
        C999370c0K<C992410bp6> c999370c0K = this.LJIJJ;
        if (c999370c0K != null) {
            c999370c0K.LIZJ.clear();
            int size = c999370c0K.LIZIZ.size();
            for (int i = 0; i < size; i++) {
                ArrayList<AbstractC999390c0M<C992410bp6>> arrayListValueAt = c999370c0K.LIZIZ.valueAt(i);
                if (arrayListValueAt != null && arrayListValueAt.size() != 0) {
                    Iterator<AbstractC999390c0M<C992410bp6>> it = arrayListValueAt.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    boolean z3 = false;
                    while (it.hasNext()) {
                        AbstractC999390c0M<C992410bp6> next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        AbstractC999390c0M<C992410bp6> abstractC999390c0M = next;
                        if (!z3 && abstractC999390c0M.LIZJ(c992410bp6)) {
                            c999370c0K.LIZJ.add(abstractC999390c0M);
                            z3 = true;
                        } else if (abstractC999390c0M.LIZJ) {
                            View view = abstractC999390c0M.LIZIZ;
                            if (view != null) {
                                ViewParent parent = view.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                                }
                            }
                            InterfaceC999700c0r<C992410bp6> interfaceC999700c0r2 = abstractC999390c0M.LIZ;
                            if (interfaceC999700c0r2 != null) {
                                interfaceC999700c0r2.destroy();
                            }
                            abstractC999390c0M.LIZIZ = null;
                            abstractC999390c0M.LIZ = null;
                            abstractC999390c0M.LIZJ = false;
                        }
                    }
                }
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(c999370c0K.LIZJ, new AComparatorS76S0000000_23(5));
            ViewGroup viewGroup3 = c999370c0K.LIZ;
            if (viewGroup3 != null && c999370c0K.LIZJ.size() > 0) {
                Iterator<AbstractC999390c0M<C992410bp6>> it2 = c999370c0K.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    AbstractC999390c0M<C992410bp6> next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    AbstractC999390c0M<C992410bp6> abstractC999390c0M2 = next2;
                    if (!abstractC999390c0M2.LIZJ) {
                        Context context = viewGroup3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (!abstractC999390c0M2.LIZJ) {
                            abstractC999390c0M2.LIZIZ = abstractC999390c0M2.LIZIZ(context);
                            NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2LIZ = abstractC999390c0M2.LIZ();
                            abstractC999390c0M2.LIZ = nearbySkylightDiamondPresenterV2LIZ;
                            View view2 = abstractC999390c0M2.LIZIZ;
                            if (view2 != null && nearbySkylightDiamondPresenterV2LIZ != null && !nearbySkylightDiamondPresenterV2LIZ.LIZJ) {
                                nearbySkylightDiamondPresenterV2LIZ.LIZ(view2);
                            }
                            abstractC999390c0M2.LIZJ = true;
                        }
                    }
                    View view3 = abstractC999390c0M2.LIZIZ;
                    if (view3 != null) {
                        ViewParent parent2 = view3.getParent();
                        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view3);
                        }
                    }
                    View view4 = abstractC999390c0M2.LIZIZ;
                    if (view4 != null) {
                        viewGroup3.addView(view4, new ViewGroup.LayoutParams(-1, -2));
                    }
                    InterfaceC999700c0r<C992410bp6> interfaceC999700c0r3 = abstractC999390c0M2.LIZ;
                    if (interfaceC999700c0r3 != null && interfaceC999700c0r3.hasInit() && (interfaceC999700c0r = abstractC999390c0M2.LIZ) != null) {
                        interfaceC999700c0r.LIZIZ(c992410bp6);
                    }
                }
            }
        }
        C999310c0E c999310c0E = this.LIZIZ;
        if (this.LJIJJ != null && (!r0.LIZJ.isEmpty())) {
            z2 = true;
        }
        c999310c0E.W = z2;
        this.LIZIZ.f2779X = System.currentTimeMillis();
        return this.LIZIZ.W;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(androidx.fragment.app.Fragment r14, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager.LJ(androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse):void");
    }

    public final void LIZIZ(Context context, InterfaceC999480c0V nearbySkyLightFragment, Fragment fragment) throws Resources.NotFoundException {
        int iDp2px;
        int statusBarHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbySkyLightFragment, "nearbySkyLightFragment");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewGroup viewGroupLJJJJI = nearbySkyLightFragment.LJJJJI();
        ViewTreeObserver viewTreeObserver = viewGroupLJJJJI.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LJIJJLI);
        }
        ViewGroup.LayoutParams layoutParams = viewGroupLJJJJI.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = marginLayoutParams.topMargin;
        if (BaseMainPageExperimentHelper.LIZJ()) {
            iDp2px = UnitUtils.dp2px(42.0d);
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        } else {
            iDp2px = UnitUtils.dp2px(59.0d);
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        }
        marginLayoutParams.topMargin = i + iDp2px + statusBarHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJJJJI, marginLayoutParams);
        if (viewGroupLJJJJI instanceof NearbySkylightContainLinearLayout) {
            ((NearbySkylightContainLinearLayout) viewGroupLJJJJI).setGestureCallback(new InterfaceC999890c1A() { // from class: X.0c0v
                @Override // X.InterfaceC999890c1A
                public final void LIZ() {
                    ViewGroup viewGroup = this.LIZ.LJ;
                    if (viewGroup != null && viewGroup.getMeasuredHeight() > 0) {
                        this.LIZ.LIZ();
                    }
                }
            });
        }
        this.LJ = viewGroupLJJJJI;
        this.LJFF = nearbySkyLightFragment.LJJJJZ();
        this.LJIILIIL = nearbySkyLightFragment;
        this.LJII = nearbySkyLightFragment.LJIIL();
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayoutLJIIZILJ = nearbySkyLightFragment.LJIIZILJ();
        this.LJI = nearbySkyLightTouchEventFrameLayoutLJIIZILJ;
        if (nearbySkyLightTouchEventFrameLayoutLJIIZILJ != null) {
            nearbySkyLightTouchEventFrameLayoutLJIIZILJ.setCallBack(new ALambdaS854S0100000_23(this, 289));
        }
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = this.LJI;
        if (nearbySkyLightTouchEventFrameLayout != null) {
            nearbySkyLightTouchEventFrameLayout.setSkylightViewModel(this.LIZIZ);
        }
        this.LJIIIIZZ = nearbySkyLightFragment.LJLIL();
        this.LJIIIZ = nearbySkyLightFragment.LJJLIIJ();
        this.LJIIL = nearbySkyLightFragment.LJJLIIIJILLIZJL();
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            C999370c0K<C992410bp6> c999370c0K = new C999370c0K<>();
            this.LJIJJ = c999370c0K;
            c999370c0K.LIZ = viewGroup;
            C999370c0K<C992410bp6> c999370c0K2 = this.LJIJJ;
            if (c999370c0K2 != null) {
                NearbySkylightLynxModule nearbySkylightLynxModule = new NearbySkylightLynxModule(this.LIZJ, this.LIZLLL);
                this.LJIILJJIL = (NearbySkylightDiamondPresenterV2) nearbySkylightLynxModule.LJI.getValue();
                ArrayList<AbstractC999390c0M<C992410bp6>> arrayList = c999370c0K2.LIZIZ.get(1);
                nearbySkylightLynxModule.LIZLLL = 1;
                if (arrayList == null) {
                    ArrayList<AbstractC999390c0M<C992410bp6>> arrayList2 = new ArrayList<>();
                    arrayList2.add(nearbySkylightLynxModule);
                    c999370c0K2.LIZIZ.put(1, arrayList2);
                } else {
                    arrayList.add(nearbySkylightLynxModule);
                }
            }
        }
        this.LIZIZ.u1.observe(this.LIZ, new AObjectS161S0100000_23(this, 48));
        this.LIZIZ.g.observe(this.LIZ, new Observer() { // from class: X.0bjI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String str;
                InterfaceC989700bkj interfaceC989700bkj;
                NearbySettingResponse nearbySettingResponse = (NearbySettingResponse) obj;
                if (nearbySettingResponse != null && (str = nearbySettingResponse.diamondCardDsl) != null) {
                    C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
                    CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(NearbyPageType.TAB_NEARBY);
                    if (cardContainerManagerLIZ != null && (interfaceC989700bkj = cardContainerManagerLIZ.LIZ.get(1)) != null) {
                        interfaceC989700bkj.LIZ(str);
                    }
                }
            }
        });
        this.LIZIZ.f.observe(this.LIZ, new AObjectS79S0200000_23(this, fragment, 0));
        this.LIZIZ.u1.observe(this.LIZ, new AObjectS161S0100000_23(this, 47));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0c0w] */
    public NearbyFullScreenSkyLightManager(LifecycleOwner lifecycleOwner, C999310c0E mSkylightViewModel, NearbyHalfDialogManager halfDialogManager, InterfaceC988050bi4 nearbyContext) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mSkylightViewModel, "mSkylightViewModel");
        Intrinsics.checkNotNullParameter(halfDialogManager, "halfDialogManager");
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = mSkylightViewModel;
        this.LIZJ = halfDialogManager;
        this.LIZLLL = nearbyContext;
        this.LJIIJ = new C999380c0L(this);
        this.LJIILLIIL = true;
        this.LJIJ = true;
        this.LJIJJLI = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0c0w
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewGroup viewGroup = this.a.LJ;
                if (viewGroup != null) {
                    int height = viewGroup.getHeight();
                    NearbyFullScreenSkyLightManager nearbyFullScreenSkyLightManager = this.a;
                    if (nearbyFullScreenSkyLightManager.LJIIZILJ != height) {
                        nearbyFullScreenSkyLightManager.LJIIZILJ = height;
                    }
                }
            }
        };
    }
}
