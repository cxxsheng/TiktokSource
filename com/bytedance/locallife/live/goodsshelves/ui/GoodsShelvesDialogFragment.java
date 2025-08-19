package com.bytedance.locallife.live.goodsshelves.ui;

import X.AnonymousClass0290;
import X.C0NTU;
import X.C1015650cQa;
import X.C1510820pJF;
import X.C1511140pJl;
import X.C1511280pJz;
import X.C1511300pK1;
import X.C1511540pKP;
import X.C1555340qT3;
import X.C1919640zwd;
import X.C1919680zwh;
import X.C1AJW;
import X.C1EBY;
import X.C1G03;
import X.C1GFQ;
import X.C1GSS;
import X.C1GT9;
import X.C207611165u;
import X.C2234608iT;
import X.C2321151Fmg;
import X.C2321161Fmh;
import X.C2321301Fmv;
import X.C2321321Fmx;
import X.C2321541FnJ;
import X.C2322351Foc;
import X.C2339871Gbm;
import X.C2340411Gce;
import X.C2340481Gcl;
import X.C2340501Gcn;
import X.C2340571Gcu;
import X.C2340791GdG;
import X.C2341531GeS;
import X.C2341721Gel;
import X.C2341801Get;
import X.C2341921Gf5;
import X.C2342221GfZ;
import X.C2342261Gfd;
import X.C2342301Gfh;
import X.C2342321Gfj;
import X.C2342471Gfy;
import X.C2342711GgM;
import X.C2343111Gh0;
import X.C5816028l;
import X.C5826028v;
import X.C5828028x;
import X.C921903cE;
import X.C952350amU;
import Y.AObserverS261S0100000_31;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.PagedList;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.manager.TopBrandLynxViewManager;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.bytedance.locallife.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.view.BottomSheetBehavior;
import com.bytedance.locallife.live.view.RadiusFrameLayout;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class GoodsShelvesDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C2340501Gcn Companion = new C2340501Gcn();
    public String anchorProductId;
    public BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
    public CoordinatorLayout coordinatorLayout;
    public C1GSS couponMigrationInfo;
    public int foldStatus;
    public FrameLayout goodsShelvesBrandContainer;
    public RadiusFrameLayout goodsShelvesContainer;
    public GoodsShelvesContentFragment goodsShelvesContentFragment;
    public boolean hasAnimationDone;
    public boolean hasRendered;
    public boolean hasSetProductCount;
    public boolean isDestroyed;
    public ImageView ivAnchorFirst;
    public C2342221GfZ liveLifeLynxTracker;
    public final Lazy mGoodsShelvesViewModel$delegate;
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    public View rootView;
    public final Lazy topBrandLynxViewManager$delegate;
    public final String uniqueKey;

    public static /* synthetic */ void getMGoodsShelvesViewModel$annotations() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/live/goodsshelves/ui/GoodsShelvesDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GoodsShelvesDialogFragment";
    }

    public final void dismissPage() {
        dismissAllowingStateLoss();
    }

    public final C1GSS getCouponMigrationInfo() {
        return this.couponMigrationInfo;
    }

    public final boolean getHasRendered() {
        return this.hasRendered;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public GoodsShelvesDialogFragment() {
        this("");
    }

    private final LiveGoodsShelvesViewModel getMGoodsShelvesViewModel() {
        return (LiveGoodsShelvesViewModel) this.mGoodsShelvesViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!isAdded()) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    public final int getListTab() {
        GoodsShelvesContentFragment goodsShelvesContentFragment = this.goodsShelvesContentFragment;
        if (goodsShelvesContentFragment != null) {
            return goodsShelvesContentFragment.u.getListTab();
        }
        return 1;
    }

    public final TopBrandLynxViewManager getTopBrandLynxViewManager() {
        return (TopBrandLynxViewManager) this.topBrandLynxViewManager$delegate.getValue();
    }

    public final void resetBehavior() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.M = false;
        }
    }

    private final void handlePadAndFold() {
        final Context context;
        if (!C1G03.LIZLLL() || (context = getContext()) == null) {
            return;
        }
        refreshPadAndFoldSize();
        this.foldStatus = C1G03.LIZIZ(context);
        BreakPointConfig breakPointConfig = new BreakPointConfig(this.rootView);
        breakPointConfig.setOrientation(1);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1Gg0
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                this.a.refreshPadAndFoldSize();
                int i = C1G03.LIZ;
                if (HostServiceUtilsKt.LJIJ().isFoldDevice() && this.a.foldStatus != C1G03.LIZIZ(context)) {
                    this.a.foldStatus = C1G03.LIZIZ(context);
                    Fragment fragmentFindFragmentByTag = this.a.getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
                    if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
                        ((GoodsShelvesContentFragment) fragmentFindFragmentByTag).u.wV();
                    }
                }
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
    }

    private final void setStatusBarTransparent() {
        final Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1X
                public View a;

                /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x0014, B:8:0x0018, B:10:0x001e, B:12:0x0023, B:13:0x0027, B:15:0x002b, B:17:0x002f, B:18:0x0033, B:20:0x0040, B:22:0x0044), top: B:35:0x0001 }] */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onPreDraw() {
                    /*
                        r7 = this;
                        r4 = 0
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r0 != 0) goto L14
                        android.view.Window r0 = r1     // Catch: java.lang.Exception -> L50
                        android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)     // Catch: java.lang.Exception -> L50
                        r0 = 16908335(0x102002f, float:2.387736E-38)
                        android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Exception -> L50
                        r7.a = r0     // Catch: java.lang.Exception -> L50
                    L14:
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L4c
                        android.graphics.drawable.Drawable r0 = r0.getBackground()     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L40
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        r1 = 0
                        if (r0 == 0) goto L3e
                        android.graphics.drawable.Drawable r0 = r0.getBackground()     // Catch: java.lang.Exception -> L50
                    L27:
                        boolean r0 = r0 instanceof android.graphics.drawable.ColorDrawable     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L40
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L33
                        android.graphics.drawable.Drawable r1 = r0.getBackground()     // Catch: java.lang.Exception -> L50
                    L33:
                        java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L50
                        android.graphics.drawable.ColorDrawable r1 = (android.graphics.drawable.ColorDrawable) r1     // Catch: java.lang.Exception -> L50
                        r1.setColor(r4)     // Catch: java.lang.Exception -> L50
                        goto L4c
                    L3e:
                        r0 = r1
                        goto L27
                    L40:
                        android.view.View r1 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r1 == 0) goto L4c
                        android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable     // Catch: java.lang.Exception -> L50
                        r0.<init>(r4)     // Catch: java.lang.Exception -> L50
                        r1.setBackground(r0)     // Catch: java.lang.Exception -> L50
                    L4c:
                        r6 = 1
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r4
                        return r6
                    L50:
                        r5 = move-exception
                        java.lang.String r3 = "c.b.lo.l.goo1.ui.GoodsShelvesDialogFragment$setStatusBarTransparent$1"
                        java.lang.String r2 = "com_bytedance_locallife_live_goodsshelves_ui_GoodsShelvesDialogFragment$setStatusBarTransparent$1__onPreDraw$___twin___"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                        r6 = 0
                        java.lang.Class<X.0e1X> r0 = X.ViewTreeObserverOnPreDrawListenerC1077000e1X.class
                        java.lang.String r0 = r0.getName()
                        java.lang.String r3 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.checkClassName(r0)
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r5 = "predraw false "
                        r0.append(r5)
                        r0.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                        android.os.Trace.beginSection(r0)
                        int r0 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount
                        int r0 = r0 + 1
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r0
                        X.0XNK r2 = X.C0XNK.LJII
                        java.lang.String r0 = "false"
                        java.lang.String[] r1 = new java.lang.String[]{r0}
                        java.lang.String r0 = "onPreDraw"
                        r2.LJIILIIL(r0, r4, r1)
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0.append(r5)
                        r0.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                        java.lang.String r2 = "OnPreDrawLancet"
                        com.ss.android.agilelogger.ALog.e(r2, r0)
                        boolean r0 = X.C1077710e2g.LIZ()
                        if (r0 == 0) goto Ld5
                        int r1 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount
                        int r0 = X.C1077710e2g.LIZ
                        if (r1 < r0) goto Ld5
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r4
                        int r1 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.reportCount
                        int r0 = r1 + 1
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.reportCount = r0
                        int r0 = r1 % 240
                        if (r0 != 0) goto Ld5
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "OnPreDrawLancet "
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.crash.Ensure.ensureNotReachHere(r0)
                        com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger r1 = com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger.LIZ
                        java.lang.Throwable r0 = new java.lang.Throwable
                        r0.<init>()
                        r1.e(r2, r3, r0)
                    Ld5:
                        android.os.Trace.endSection()
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC1077000e1X.onPreDraw():boolean");
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this.onPreDrawListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        ILiveLocalLifeService iLiveLocalLifeService;
        Window window;
        super.onStart();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            FragmentActivity activity = getActivity();
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            iLiveLocalLifeService.attachWindow(activity, "com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment", window, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        ILiveLocalLifeService iLiveLocalLifeService;
        Window window;
        super.onStop();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            FragmentActivity activity = getActivity();
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            iLiveLocalLifeService.detachWindow(activity, "com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment", window);
        }
    }

    private final void notifyChildOnDismiss() {
        if (!isAdded()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
        if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
            GoodsShelvesContentFragment goodsShelvesContentFragment = (GoodsShelvesContentFragment) fragmentFindFragmentByTag;
            LynxTopBarCreator lynxTopBarCreator = goodsShelvesContentFragment.zV().LIZ;
            lynxTopBarCreator.getClass();
            C2321541FnJ c2321541FnJ = (C2321541FnJ) lynxTopBarCreator.LIZ;
            if (c2321541FnJ != null) {
                c2321541FnJ.onEvent("closeLifeShelf", null);
            }
            HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_close");
            goodsShelvesContentFragment.d.G.LJIIIZ.LIZLLL();
            goodsShelvesContentFragment.BV(false);
        }
        C2321541FnJ c2321541FnJ2 = getTopBrandLynxViewManager().LJI;
        if (c2321541FnJ2 != null) {
            c2321541FnJ2.onEvent("closeLifeShelf", null);
        }
    }

    public final void setBehavior() {
        CoordinatorLayout coordinatorLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        int iLJIIL;
        View view = this.rootView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e78);
        } else {
            coordinatorLayout = null;
        }
        this.coordinatorLayout = coordinatorLayout;
        if (coordinatorLayout != null && (layoutParams = coordinatorLayout.getLayoutParams()) != null) {
            if (C1919680zwh.LIZJ()) {
                iLJIIL = C2343111Gh0.LJIILIIL();
            } else {
                iLJIIL = C2343111Gh0.LJIIL();
            }
            layoutParams.height = iLJIIL;
        }
        View view2 = this.rootView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j7d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = new BottomSheetBehavior<>();
        bottomSheetBehavior.j = true;
        bottomSheetBehavior.k = false;
        bottomSheetBehavior.setState(4);
        bottomSheetBehavior.setPeekHeight(C2343111Gh0.LJIILIIL());
        if (C1919680zwh.LIZJ()) {
            bottomSheetBehavior.A = false;
        }
        bottomSheetBehavior.f8015t = new C1EBY() { // from class: X.1Gff
            @Override // X.C1EBY
            public final void LIZ(View bottomSheet) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.C1EBY
            public final void LIZIZ(View bottomSheet, int i) {
                ViewGroup.LayoutParams layoutParams3;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.LIZ.dismissPage();
                                return;
                            }
                            return;
                        }
                        C1GSS couponMigrationInfo = this.LIZ.getCouponMigrationInfo();
                        if (couponMigrationInfo != null) {
                            couponMigrationInfo.LJFF = false;
                        }
                        MsgCenter msgCenter = MsgCenter.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("current_screen_mode", "0");
                        msgCenter.LJFF(new C2236851Ca0("live_life_half_screen_mode_changed", linkedHashMap, null, 4));
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ.getUniqueKey());
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeViewModelLIZ.M = false;
                        }
                        C2340791GdG.LIZ(3, 1, this.LIZ.getUniqueKey(), true);
                        if (!C1919680zwh.LIZJ()) {
                            return;
                        }
                        CoordinatorLayout coordinatorLayout2 = this.LIZ.coordinatorLayout;
                        if (coordinatorLayout2 != null && (layoutParams3 = coordinatorLayout2.getLayoutParams()) != null) {
                            layoutParams3.height = C2343111Gh0.LJIILIIL();
                        }
                        CoordinatorLayout coordinatorLayout3 = this.LIZ.coordinatorLayout;
                        if (coordinatorLayout3 == null) {
                            return;
                        }
                        coordinatorLayout3.requestLayout();
                        return;
                    }
                    C1GSS couponMigrationInfo2 = this.LIZ.getCouponMigrationInfo();
                    if (couponMigrationInfo2 != null) {
                        couponMigrationInfo2.LJFF = true;
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZ.getUniqueKey());
                    if (liveLocalLifeViewModelLIZ2 != null) {
                        liveLocalLifeViewModelLIZ2.M = true;
                    }
                    C2340791GdG.LIZ(2, 1, this.LIZ.getUniqueKey(), true);
                    MsgCenter msgCenter2 = MsgCenter.a;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("current_screen_mode", ProfileManager.VERSION);
                    msgCenter2.LJFF(new C2236851Ca0("live_life_half_screen_mode_changed", linkedHashMap2, null, 4));
                    return;
                }
                MsgCenter msgCenter3 = MsgCenter.a;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("current_screen_mode", "2");
                msgCenter3.LJFF(new C2236851Ca0("live_life_half_screen_mode_changed", linkedHashMap3, null, 4));
            }
        };
        this.bottomSheetBehavior = bottomSheetBehavior;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams2).setBehavior(this.bottomSheetBehavior);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C2342221GfZ getLynxTracker() {
        /*
            r7 = this;
            java.lang.String r0 = r7.uniqueKey
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = X.C1511300pK1.LIZ(r0)
            r4 = 0
            if (r0 == 0) goto L96
            X.1GeS r6 = r0.hl1()
        Ld:
            java.lang.String r0 = r7.uniqueKey
            androidx.fragment.app.FragmentActivity r5 = X.C2339871Gbm.LIZ(r0)
            if (r5 != 0) goto L19
            android.content.Context r5 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LIZ()
        L19:
            boolean r0 = X.C5828028x.LIZ()
            r1 = 6
            r3 = 1
            if (r0 == 0) goto L79
            X.1GSS r0 = r7.couponMigrationInfo
            if (r0 == 0) goto L77
            java.lang.Number r2 = r0.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
        L2f:
            r3 = 2
            if (r0 == 0) goto L64
            if (r6 == 0) goto L51
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.CopyOnWriteArrayList<X.1FnJ> r0 = r6.LJFF
            java.lang.Object r2 = kotlin.collections.CollectionsKt.removeFirstOrNull(r0)
            X.1FnJ r2 = (X.C2321541FnJ) r2
            if (r2 == 0) goto L51
            int r0 = r2.getLoadStatus()
            if (r0 != r3) goto L51
        L49:
            X.1GfZ r1 = new X.1GfZ
            java.lang.String r0 = r7.uniqueKey
            r1.<init>(r2, r0)
            return r1
        L51:
            X.1FnJ r2 = new X.1FnJ
            java.lang.String r0 = r7.uniqueKey
            r2.<init>(r1, r5, r0)
            java.lang.String r1 = X.C2342301Gfh.LJII()
            int r0 = com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT.LIZ()
            X.C2321541FnJ.LIZ(r2, r1, r4, r0, r3)
            goto L49
        L64:
            X.1FnJ r2 = new X.1FnJ
            java.lang.String r0 = r7.uniqueKey
            r2.<init>(r1, r5, r0)
            java.lang.String r1 = X.C2342301Gfh.LJII()
            int r0 = com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT.LIZ()
            X.C2321541FnJ.LIZ(r2, r1, r4, r0, r3)
            goto L49
        L77:
            r0 = 0
            goto L2f
        L79:
            if (r6 == 0) goto L8e
            X.1FnJ r2 = r6.LIZJ(r5)
            boolean r0 = r6.LJI
            if (r0 != r3) goto L8b
            X.1FnJ r2 = new X.1FnJ
            java.lang.String r0 = r7.uniqueKey
            r2.<init>(r1, r5, r0)
            goto L49
        L8b:
            r6.LJI = r3
            goto L49
        L8e:
            X.1FnJ r2 = new X.1FnJ
            java.lang.String r0 = r7.uniqueKey
            r2.<init>(r1, r5, r0)
            goto L49
        L96:
            r6 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment.getLynxTracker():X.1GfZ");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        IStreamAutoAdapterService iStreamAutoAdapterService;
        super.onDestroy();
        this.isDestroyed = true;
        this.hasSetProductCount = false;
        C207611165u.LIZJ(this);
        if (C5816028l.LIZ() && !C1G03.LIZLLL() && (iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class)) != null) {
            LivePanelEvent livePanelEvent = new LivePanelEvent();
            livePanelEvent.LIZ(LivePanelType.LOCAL_LIFE_LIST);
            getContext();
            livePanelEvent.LIZJ = C2343111Gh0.LJIILLIIL();
            livePanelEvent.LIZIZ = "close";
            iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
        }
        C2340571Gcu.LIZ();
        LiveLocalLifeGoodsDisplayService.LIZ.clearCurrentDisplayingGoods();
        if (!this.hasRendered) {
            C2340411Gce.LIZIZ("live_life_performance_break", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", "live_shelf")), true);
        }
        Event event = new Event("event_live_maybe_exit_to_preview", System.currentTimeMillis(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "open_shelf");
        event.setMapParams(linkedHashMap);
        EventCenter.enqueueEvent(event);
        GoodsShelvesContentFragment goodsShelvesContentFragment = this.goodsShelvesContentFragment;
        if (goodsShelvesContentFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(goodsShelvesContentFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.couponMigrationInfo = null;
        this.onPreDrawListener = null;
        this.anchorProductId = null;
        this.hasRendered = false;
    }

    private final void sendGoodsShelvesLogOnDismiss() {
        long j;
        C2321541FnJ c2321541FnJLIZJ;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Boolean> mutableLiveData;
        String str;
        String str2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341531GeS c2341531GeSHl1;
        C2341531GeS c2341531GeSHl12;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
        if (isAdded()) {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
            if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
                GoodsShelvesContentFragment goodsShelvesContentFragment = (GoodsShelvesContentFragment) fragmentFindFragmentByTag;
                if (goodsShelvesContentFragment.d.b.getValue() == null) {
                    LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog("205");
                }
                if (goodsShelvesContentFragment.vV() > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.uniqueKey);
                    if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ2.dl1(C1GT9.LIZ(this.couponMigrationInfo))) != null) {
                        j = liveGoodsShelvesViewModelDl12.r;
                    } else {
                        j = 0;
                    }
                    long j2 = jCurrentTimeMillis - j;
                    C2342221GfZ c2342221GfZ = this.liveLifeLynxTracker;
                    Map<String, Object> extraLog = null;
                    if (c2342221GfZ == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveLifeLynxTracker");
                        c2342221GfZ = null;
                    }
                    C2342261Gfd.LJ(j2, "exit", c2342221GfZ);
                    C2342221GfZ c2342221GfZ2 = this.liveLifeLynxTracker;
                    if (c2342221GfZ2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveLifeLynxTracker");
                        c2342221GfZ2 = null;
                    }
                    boolean zLIZ = c2342221GfZ2.LIZ(null, "closeLifeShelf");
                    c2342221GfZ2.LIZJ = false;
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(c2342221GfZ2.LIZIZ);
                    if (liveLocalLifeViewModelLIZ3 != null && (c2341531GeSHl12 = liveLocalLifeViewModelLIZ3.hl1()) != null) {
                        Context context = c2342221GfZ2.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "trackerView.context");
                        c2321541FnJLIZJ = c2341531GeSHl12.LIZJ(context);
                    } else {
                        c2321541FnJLIZJ = null;
                    }
                    if (Intrinsics.areEqual(c2321541FnJLIZJ, c2342221GfZ2.LIZ) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(c2342221GfZ2.LIZIZ)) != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
                        c2341531GeSHl1.LJI = false;
                    }
                    if (!zLIZ) {
                        int iXV = goodsShelvesContentFragment.u.xV();
                        LiveLocalLifeGoodsDisplayService liveLocalLifeGoodsDisplayService = LiveLocalLifeGoodsDisplayService.LIZ;
                        int currentDisplayedGoodsSize = liveLocalLifeGoodsDisplayService.getCurrentDisplayedGoodsSize();
                        int iVV = goodsShelvesContentFragment.vV();
                        int mpDisplayedGoods = liveLocalLifeGoodsDisplayService.getMpDisplayedGoods();
                        int takeoutDisplayedGoods = liveLocalLifeGoodsDisplayService.getTakeoutDisplayedGoods();
                        int mpTakeoutDisplayedGoods = liveLocalLifeGoodsDisplayService.getMpTakeoutDisplayedGoods();
                        C1GSS c1gss = this.couponMigrationInfo;
                        if (c1gss != null) {
                            str = c1gss.LIZ;
                            str2 = c1gss.LIZLLL;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        LiveGoodsShelvesResponse liveGoodsShelvesResponse = goodsShelvesContentFragment.f8004m;
                        if (liveGoodsShelvesResponse != null) {
                            extraLog = liveGoodsShelvesResponse.getExtraLog();
                        }
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("depth", String.valueOf(iXV)), TuplesKt.to("max_depth", String.valueOf(currentDisplayedGoodsSize)), TuplesKt.to("goods_num", String.valueOf(iVV)), TuplesKt.to("mp_depth", String.valueOf(mpDisplayedGoods)), TuplesKt.to("mp_takeout_depth", String.valueOf(mpTakeoutDisplayedGoods)), TuplesKt.to("takeout_depth", String.valueOf(takeoutDisplayedGoods)), TuplesKt.to("recommend_product_num", "0"), TuplesKt.to("product_num_json", liveLocalLifeGoodsDisplayService.getProductNumJson()), TuplesKt.to("page_source", str), TuplesKt.to("shelf_from_position", str2));
                        if (extraLog != null) {
                            for (Map.Entry<String, Object> entry : extraLog.entrySet()) {
                                mapMutableMapOf.put(entry.getKey(), entry.getValue().toString());
                            }
                        }
                        C2340411Gce.LIZ("live_life_shelf_depth", mapMutableMapOf, true);
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.uniqueKey);
                    if (liveLocalLifeViewModelLIZ4 != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ4.dl1(C1GT9.LIZ(this.couponMigrationInfo))) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.j) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            }
        }
    }

    public final void refreshPadAndFoldSize() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        C2341531GeS c2341531GeSHl1;
        GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
        GoodsShelfCardPreloadManager.LynxCachedViewInfo lynxCachedViewInfo;
        Context context = getContext();
        if (context == null) {
            return;
        }
        C1555340qT3.LIZJ();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ.jl1()) != null && (lynxCachedViewInfo = goodsShelfCardPreloadManagerJl1.LIZIZ) != null) {
            Iterator<T> it = lynxCachedViewInfo.LIZIZ().iterator();
            while (it.hasNext()) {
                ((C2321301Fmv) it.next()).getLynxView().LJ();
            }
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ2.hl1()) != null) {
            C2321541FnJ c2321541FnJ = c2341531GeSHl1.LIZIZ;
            if (c2321541FnJ != null) {
                c2321541FnJ.LJ();
            }
            Iterator<C2321541FnJ> it2 = c2341531GeSHl1.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().LJ();
            }
            Iterator<C2321541FnJ> it3 = c2341531GeSHl1.LJFF.iterator();
            while (it3.hasNext()) {
                it3.next().LJ();
            }
            C2321541FnJ c2321541FnJ2 = c2341531GeSHl1.LIZLLL;
            if (c2321541FnJ2 != null) {
                c2321541FnJ2.LJ();
            }
            C2321541FnJ c2321541FnJ3 = c2341531GeSHl1.LJ;
            if (c2321541FnJ3 != null) {
                c2321541FnJ3.LJ();
            }
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
        if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
            Iterator<T> it4 = ((GoodsShelvesContentFragment) fragmentFindFragmentByTag).d.bl1().iterator();
            while (it4.hasNext()) {
                ((C2321541FnJ) it4.next()).LJ();
            }
        }
        int i2 = C1G03.LIZ;
        if (C1G03.LJ(context)) {
            i = C1G03.LIZJ;
        } else {
            i = 0;
        }
        FrameLayout frameLayout = this.goodsShelvesBrandContainer;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.width = C1G03.LIZ(context);
        }
        CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
        if (coordinatorLayout != null) {
            coordinatorLayout.getLayoutParams().width = C1G03.LIZ(context);
            C921903cE.LIZ(coordinatorLayout, i, i);
        }
        ImageView imageView = this.ivAnchorFirst;
        if (imageView != null) {
            if (!C1G03.LJ(context)) {
                i = 0;
            }
            C921903cE.LIZ(imageView, C2321321Fmx.LIZJ(10) + i, C2321321Fmx.LIZJ(73) + i);
        }
        RadiusFrameLayout radiusFrameLayout = this.goodsShelvesContainer;
        if (radiusFrameLayout != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float fLIZIZ = C2321321Fmx.LIZIZ(12);
            if (C1G03.LJ(context)) {
                gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ});
                radiusFrameLayout.LIZ(fLIZIZ, fLIZIZ);
            } else {
                gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f});
                radiusFrameLayout.LIZ(0.0f, 0.0f);
            }
            radiusFrameLayout.setBackground(gradientDrawable);
        }
    }

    public final void setCouponMigrationInfo(C1GSS c1gss) {
        this.couponMigrationInfo = c1gss;
    }

    public final void setHasRendered(boolean z) {
        this.hasRendered = z;
    }

    public final void setLastVisibleProductPosition(int i) {
        int i2;
        ImageView imageView = this.ivAnchorFirst;
        if (imageView != null) {
            if (i >= 9) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public GoodsShelvesDialogFragment(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.uniqueKey = uniqueKey;
        this.topBrandLynxViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 198));
        this.mGoodsShelvesViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 99));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        MutableLiveData<C1510820pJF> mutableLiveData;
        GoodsShelvesContentFragment goodsShelvesContentFragment;
        super.onActivityCreated(bundle);
        setStatusBarTransparent();
        GoodsShelvesContentFragment goodsShelvesContentFragment2 = this.goodsShelvesContentFragment;
        if (goodsShelvesContentFragment2 != null) {
            goodsShelvesContentFragment2.u.zV(this.anchorProductId);
        }
        this.anchorProductId = null;
        if (isAdded() && (goodsShelvesContentFragment = this.goodsShelvesContentFragment) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.j7c, goodsShelvesContentFragment, "live_goods_shelves_content_fragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveData = liveLocalLifeViewModelLIZ.i) != null) {
            mutableLiveData.observe(this, new AObserverS261S0100000_31(this, 16));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        this.isDestroyed = false;
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setSoftInputMode(48);
            int i = Build.VERSION.SDK_INT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
            if (i > 29) {
                WindowInsetsController insetsController = window.getInsetsController();
                if (insetsController != null) {
                    insetsController.setSystemBarsAppearance(16, 16);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 16);
            }
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05b2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                if (i2 == 4 && keyEvent.getAction() == 0 && this.a.getChildFragmentManager().getBackStackEntryCount() > 0) {
                    FragmentManager childFragmentManager = this.a.getChildFragmentManager();
                    if (childFragmentManager != null) {
                        childFragmentManager.popBackStack();
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    @Subscribe
    public final void onSwitchHalfScreenModeEvent(C1511140pJl event) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(event, "event");
        C1GSS c1gss = this.couponMigrationInfo;
        if (c1gss != null && Intrinsics.areEqual(c1gss.LIZIZ, Integer.valueOf(event.LIZIZ))) {
            if (Intrinsics.areEqual(event.LIZ, ProfileManager.VERSION)) {
                if (C1919680zwh.LIZJ()) {
                    CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
                    if (coordinatorLayout != null && (layoutParams = coordinatorLayout.getLayoutParams()) != null) {
                        layoutParams.height = C2343111Gh0.LJIIL();
                    }
                    CoordinatorLayout coordinatorLayout2 = this.coordinatorLayout;
                    if (coordinatorLayout2 != null) {
                        coordinatorLayout2.requestLayout();
                    }
                }
                C952350amU.LIZLLL(new Runnable() { // from class: X.1EBZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a.bottomSheetBehavior;
                        if (bottomSheetBehavior != null) {
                            bottomSheetBehavior.setState(3);
                        }
                    }
                });
                return;
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                return;
            }
            bottomSheetBehavior.setState(4);
        }
    }

    public final void setProductCount(int i) {
        int iLJIILIIL;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        boolean z;
        if (!this.hasSetProductCount && C1919680zwh.LIZ() == 2) {
            this.hasSetProductCount = true;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior != null) {
                if (i > 4) {
                    z = true;
                } else {
                    z = false;
                }
                bottomSheetBehavior.A = z;
            }
            if (i > 4) {
                iLJIILIIL = C2343111Gh0.LJIIL();
            } else {
                iLJIILIIL = C2343111Gh0.LJIILIIL();
            }
            CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
            if (coordinatorLayout != null && (layoutParams2 = coordinatorLayout.getLayoutParams()) != null && layoutParams2.height == iLJIILIIL) {
                return;
            }
            CoordinatorLayout coordinatorLayout2 = this.coordinatorLayout;
            if (coordinatorLayout2 != null && (layoutParams = coordinatorLayout2.getLayoutParams()) != null) {
                layoutParams.height = iLJIILIIL;
            }
            CoordinatorLayout coordinatorLayout3 = this.coordinatorLayout;
            if (coordinatorLayout3 == null) {
                return;
            }
            coordinatorLayout3.requestLayout();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Window window;
        int i;
        GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
        C2321161Fmh c2321161Fmh;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        notifyChildOnDismiss();
        sendGoodsShelvesLogOnDismiss();
        super.onDismiss(dialog);
        LiveLocalLifeGoodsDisplayService.LIZ.clearDisplayedGoods();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ.jl1()) != null && (c2321161Fmh = goodsShelfCardPreloadManagerJl1.LIZJ) != null && !c2321161Fmh.LIZJ.isEmpty()) {
            for (C2321151Fmg c2321151Fmg : ((LinkedHashMap) c2321161Fmh.LIZJ).values()) {
                ViewParent parent = c2321151Fmg.LIZJ.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c2321151Fmg.LIZJ);
                }
                HostServiceUtilsKt.LJJIL().LIZLLL(c2321151Fmg.LIZIZ, c2321151Fmg.LIZ, c2321151Fmg.LIZJ);
            }
            ((LinkedHashMap) c2321161Fmh.LIZJ).clear();
            C2321161Fmh.LIZLLL = false;
        }
        Dialog dialog2 = getDialog();
        String str = null;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.onPreDrawListener);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.uniqueKey);
            if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.M) {
                i = 5;
            } else {
                i = 4;
            }
            C2340791GdG.LIZ(i, 1, this.uniqueKey, false);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.uniqueKey);
            if (liveLocalLifeViewModelLIZ3 != null) {
                str = liveLocalLifeViewModelLIZ3.N;
            }
            if (!Intrinsics.areEqual(str, "lottery_involve_back")) {
                resetBehavior();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page_type", C1GT9.LIZ(this.couponMigrationInfo).toString());
            C2322351Foc.LIZ("shelf_dismiss", linkedHashMap);
            C1GFQ.b.LIZIZ = false;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        boolean z;
        String strRelease;
        int iLIZIZ;
        int i;
        C2341531GeS c2341531GeSHl1;
        C2321541FnJ c2321541FnJ;
        Long aggCardId;
        String idStr;
        String ownerUserIdString;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        int i2;
        Integer numValueOf;
        boolean z2;
        Long l;
        LiveData factor$default;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        C1015650cQa.LJIIIIZZ("a2552.b3250", string, this, null);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("auto_open_shelf", false);
        } else {
            z = false;
        }
        Bundle arguments3 = getArguments();
        String str = "";
        if (arguments3 != null && (string2 = arguments3.getString("shelf_from_position", "")) != null) {
            str = string2;
        }
        C1GSS c1gss = this.couponMigrationInfo;
        if (c1gss != null) {
            if (c1gss.LJI <= 0) {
                c1gss.LJI = ShelfDefaultTabManager.LIZIZ();
            }
        } else {
            C1GSS c1gss2 = new C1GSS();
            if (z) {
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("_auto_draw");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "poi_live_module_auto_draw";
                }
                c1gss2.LIZLLL = strRelease;
            }
            c1gss2.LJI = ShelfDefaultTabManager.LIZIZ();
            this.couponMigrationInfo = c1gss2;
        }
        this.liveLifeLynxTracker = getLynxTracker();
        if (bundle != null) {
            dismissPage();
            return;
        }
        if (C5816028l.LIZ()) {
            setStyle(1, R.style.__res_0x7f120a0b);
            if (!C1G03.LIZLLL()) {
                Bundle arguments4 = getArguments();
                if ((arguments4 != null && arguments4.getBoolean("is_from_preview", false)) || z) {
                    Runnable runnable = new Runnable() { // from class: X.1GbU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IStreamAutoAdapterService iStreamAutoAdapterService;
                            if (!this.a.isDestroyed && (iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class)) != null) {
                                LivePanelEvent livePanelEvent = new LivePanelEvent();
                                GoodsShelvesDialogFragment goodsShelvesDialogFragment = this.a;
                                livePanelEvent.LIZ(LivePanelType.LOCAL_LIFE_LIST);
                                goodsShelvesDialogFragment.getContext();
                                livePanelEvent.LIZJ = C2343111Gh0.LJIILLIIL();
                                livePanelEvent.LIZIZ = "open";
                                iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
                            }
                        }
                    };
                    if (C5826028v.LIZ() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long jLongValue = 4000;
                    if (z2) {
                        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                        if (iStrategyService == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_auto_stream_delay_strategy", 4000L, false, false, 12, null)) == null || (l = (Long) factor$default.getValue()) == null) {
                            l = 4000L;
                        }
                        jLongValue = l.longValue();
                    }
                    C952350amU.LIZJ(runnable, jLongValue);
                } else {
                    IStreamAutoAdapterService iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class);
                    if (iStreamAutoAdapterService != null) {
                        LivePanelEvent livePanelEvent = new LivePanelEvent();
                        livePanelEvent.LIZ(LivePanelType.LOCAL_LIFE_LIST);
                        getContext();
                        livePanelEvent.LIZJ = C2343111Gh0.LJIILLIIL();
                        livePanelEvent.LIZIZ = "open";
                        iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
                    }
                }
            }
        } else {
            setStyle(1, R.style.__res_0x7f120a0a);
        }
        LiveGoodsShelvesViewModel mGoodsShelvesViewModel = getMGoodsShelvesViewModel();
        Context context = getContext();
        C1GSS c1gss3 = this.couponMigrationInfo;
        C2342221GfZ tracker = this.liveLifeLynxTracker;
        if (tracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveLifeLynxTracker");
            tracker = null;
        }
        mGoodsShelvesViewModel.getClass();
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        mGoodsShelvesViewModel.B = tracker;
        if (c1gss3 != null && (i2 = c1gss3.LJI) > 0 && (numValueOf = Integer.valueOf(i2)) != null) {
            iLIZIZ = numValueOf.intValue();
        } else {
            iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        }
        mGoodsShelvesViewModel.K = new C1511280pJz(iLIZIZ, false);
        Room roomLIZJ = C2340481Gcl.LIZJ(mGoodsShelvesViewModel.a);
        boolean zIsLocationEnabled = LiveLifeSaaSUtil.LJFF().isLocationEnabled();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mGoodsShelvesViewModel.C) {
            i = 5;
        } else {
            i = 1;
        }
        if (C5828028x.LIZ()) {
            GoodsShelvesRepository goodsShelvesRepository = mGoodsShelvesViewModel.G;
            if (roomLIZJ != null && (roomLifeGrouponInfo = roomLIZJ.lifeGrouponInfo) != null) {
                aggCardId = roomLifeGrouponInfo.getAggCardId();
            } else {
                aggCardId = null;
            }
            String strValueOf = String.valueOf(aggCardId);
            String strValueOf2 = String.valueOf(zIsLocationEnabled ? 1 : 0);
            if (roomLIZJ != null) {
                idStr = roomLIZJ.getIdStr();
                ownerUserIdString = roomLIZJ.getOwnerUserIdString();
            } else {
                idStr = null;
                ownerUserIdString = null;
            }
            if (c1gss3 == null) {
                c1gss3 = new C1GSS();
            }
            C2341801Get c2341801Get = new C2341801Get(strValueOf, strValueOf2, idStr, ownerUserIdString, i, iLIZIZ, c1gss3, C1919640zwd.LIZ().LIZLLL(), C1919640zwd.LIZ().LIZ(), linkedHashMap);
            mGoodsShelvesViewModel.f8010J = c2341801Get;
            goodsShelvesRepository.getClass();
            goodsShelvesRepository.LJII = c2341801Get;
            C0NTU c0ntu = new C0NTU();
            c0ntu.LIZLLL = false;
            c0ntu.LIZIZ(c2341801Get.LJIIIIZZ);
            c0ntu.LIZIZ = C1919640zwd.LIZ().LJ();
            c0ntu.LIZJ = 0;
            C1AJW c1ajwLIZ = c0ntu.LIZ();
            Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "Builder()\n            .s…载的数量\n            .build()");
            C2341921Gf5 c2341921Gf5 = new C2341921Gf5(goodsShelvesRepository.LIZ, c2341801Get, goodsShelvesRepository.LJIIIZ, goodsShelvesRepository.LIZIZ);
            goodsShelvesRepository.LJIIIIZZ = c2341921Gf5.LJ;
            LiveData<PagedList<C2342471Gfy>> liveDataLIZ = new LivePagedListBuilder(c2341921Gf5, c1ajwLIZ).LIZ();
            goodsShelvesRepository.LJIIJ = liveDataLIZ;
            Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "LivePagedListBuilder(\n  …rentList = this\n        }");
            mGoodsShelvesViewModel.H = liveDataLIZ;
        }
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = mGoodsShelvesViewModel.F;
        C2342221GfZ c2342221GfZ = mGoodsShelvesViewModel.B;
        liveLocalLifeShelfDSLEngine.getClass();
        if (AnonymousClass0290.LIZ() && context != null && !liveLocalLifeShelfDSLEngine.LIZLLL) {
            if (C5828028x.LIZ()) {
                if (c2342221GfZ != null) {
                    C2321541FnJ c2321541FnJ2 = c2342221GfZ.LIZ;
                    liveLocalLifeShelfDSLEngine.LIZIZ = c2321541FnJ2;
                    if (c2321541FnJ2 != null && c2321541FnJ2.getLoadStatus() == 2) {
                        ((C1511540pKP) liveLocalLifeShelfDSLEngine.LJ.getValue()).onSuccess();
                    } else {
                        C2321541FnJ c2321541FnJ3 = new C2321541FnJ(6, context, liveLocalLifeShelfDSLEngine.LIZ.a);
                        liveLocalLifeShelfDSLEngine.LIZIZ = c2321541FnJ3;
                        c2342221GfZ.LIZ = c2321541FnJ3;
                        C2321541FnJ c2321541FnJ4 = liveLocalLifeShelfDSLEngine.LIZIZ;
                        if (c2321541FnJ4 != null) {
                            c2321541FnJ4.setListener((C1511540pKP) liveLocalLifeShelfDSLEngine.LJ.getValue());
                        }
                        C2321541FnJ c2321541FnJ5 = liveLocalLifeShelfDSLEngine.LIZIZ;
                        if (c2321541FnJ5 != null) {
                            C2321541FnJ.LIZ(c2321541FnJ5, C2342301Gfh.LJII(), null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                        }
                    }
                } else {
                    LiveLifeSaaSUtil.LJ().i("LiveLocalLifeShelfDSLEngine", "paging load liveLifeLynxTracker is null");
                }
            } else {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveLocalLifeShelfDSLEngine.LIZ.a);
                if (liveLocalLifeViewModelLIZ != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ.hl1()) != null && (c2321541FnJ = (C2321541FnJ) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(c2341531GeSHl1.LIZJ)) != null && c2321541FnJ.getLoadStatus() == 2) {
                    liveLocalLifeShelfDSLEngine.LIZIZ = c2321541FnJ;
                    ((C1511540pKP) liveLocalLifeShelfDSLEngine.LJ.getValue()).onSuccess();
                } else {
                    C2321541FnJ c2321541FnJ6 = new C2321541FnJ(6, context, liveLocalLifeShelfDSLEngine.LIZ.a);
                    liveLocalLifeShelfDSLEngine.LIZIZ = c2321541FnJ6;
                    c2321541FnJ6.setListener((C1511540pKP) liveLocalLifeShelfDSLEngine.LJ.getValue());
                    C2321541FnJ c2321541FnJ7 = liveLocalLifeShelfDSLEngine.LIZIZ;
                    if (c2321541FnJ7 != null) {
                        C2321541FnJ.LIZ(c2321541FnJ7, C2342301Gfh.LIZJ(), null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                    }
                }
            }
            C2321541FnJ c2321541FnJ8 = liveLocalLifeShelfDSLEngine.LIZIZ;
            if (c2321541FnJ8 != null) {
                liveLocalLifeShelfDSLEngine.LIZ.bl1().add(c2321541FnJ8);
            }
        }
        if (C5828028x.LIZ()) {
            GoodsShelvesRepository goodsShelvesRepository2 = mGoodsShelvesViewModel.G;
            LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2 = goodsShelvesRepository2.LIZIZ.F;
            C2341721Gel dataReceiver = goodsShelvesRepository2.LJIIJJI;
            liveLocalLifeShelfDSLEngine2.getClass();
            Intrinsics.checkNotNullParameter(dataReceiver, "dataReceiver");
            if (AnonymousClass0290.LIZ()) {
                liveLocalLifeShelfDSLEngine2.LJIIL.add(dataReceiver);
            }
        }
        GoodsShelvesContentFragment goodsShelvesContentFragment = this.goodsShelvesContentFragment;
        if (goodsShelvesContentFragment == null) {
            Bundle arguments5 = getArguments();
            String uniqueKey = this.uniqueKey;
            LiveGoodsShelvesViewModel goodsShelvesViewModel = getMGoodsShelvesViewModel();
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(goodsShelvesViewModel, "goodsShelvesViewModel");
            GoodsShelvesContentFragment goodsShelvesContentFragment2 = new GoodsShelvesContentFragment(uniqueKey, goodsShelvesViewModel);
            if (arguments5 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putAll(arguments5);
                goodsShelvesContentFragment2.setArguments(bundle2);
            }
            goodsShelvesContentFragment2.setCouponMigrationInfo(this.couponMigrationInfo);
            this.goodsShelvesContentFragment = goodsShelvesContentFragment2;
        } else {
            goodsShelvesContentFragment.setArguments(getArguments());
            GoodsShelvesContentFragment goodsShelvesContentFragment3 = this.goodsShelvesContentFragment;
            if (goodsShelvesContentFragment3 != null) {
                C1GSS c1gss4 = this.couponMigrationInfo;
                goodsShelvesContentFragment3.setCouponMigrationInfo(c1gss4);
                C2234608iT c2234608iTZV = goodsShelvesContentFragment3.zV();
                c2234608iTZV.LIZ.LIZIZ = c1gss4;
                c2234608iTZV.LIZIZ.LIZIZ = c1gss4;
                c2234608iTZV.LIZJ.LIZIZ = c1gss4;
                c2234608iTZV.LIZLLL.getClass();
                ((C2342321Gfj) goodsShelvesContentFragment3.f8005t.getValue()).LIZIZ = c1gss4;
            }
        }
        C207611165u.LIZIZ(this);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("page_type", C1GT9.LIZ(this.couponMigrationInfo).toString());
        C2322351Foc.LIZ("shelf_show", linkedHashMap2);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (LiveLifeSaaSUtil.LJIIIIZZ()) {
            Lazy lazy = ToastUtils.LIZ;
            ToastUtils.LIZ(LiveLifeSaaSUtil.LIZ(), "saas货架打开", 0);
        }
        FragmentActivity fragmentActivityLIZIZ = C2339871Gbm.LIZIZ();
        if (fragmentActivityLIZIZ != null) {
            C2340481Gcl.LIZ(fragmentActivityLIZIZ, new ALambdaS174S1200000_50(this, fragmentActivityLIZIZ, str, 14), AFLambdaS349S0000000_51.get$arr$(142));
        }
    }

    public final void showAllowStateLoss(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Class superclass = GoodsShelvesDialogFragment.class.getSuperclass().getSuperclass();
            Field declaredField = superclass.getDeclaredField("mDismissed");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.FALSE);
            Field declaredField2 = superclass.getDeclaredField("mShownByMe");
            declaredField2.setAccessible(true);
            declaredField2.set(this, Boolean.TRUE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.ui.goo43", "sallsta1los", "java/lang/Exception", ProfileManager.VERSION);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "manager.beginTransaction()");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void addTopBrandLynxView(LiveGoodsShelvesResponse liveGoodsShelvesResponse, int i) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        Context context;
        C2321541FnJ c2321541FnJ;
        ViewParent parent;
        ViewGroup viewGroup;
        int size;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        C2341531GeS c2341531GeSHl1;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        C1GSS c1gss = this.couponMigrationInfo;
        if ((c1gss == null || !c1gss.LIZIZ()) && (frameLayout = this.goodsShelvesBrandContainer) != null && (context = getContext()) != null) {
            TopBrandLynxViewManager topBrandLynxViewManager = getTopBrandLynxViewManager();
            topBrandLynxViewManager.getClass();
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(topBrandLynxViewManager.LIZ);
            ViewParent parent2 = null;
            if (liveLocalLifeViewModelLIZ != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
                c2321541FnJ = c2341531GeSHl1.LIZ(context);
            } else {
                c2321541FnJ = new C2321541FnJ(14, context, null);
            }
            topBrandLynxViewManager.LJI = c2321541FnJ;
            TopBrandLynxViewManager topBrandLynxViewManager2 = getTopBrandLynxViewManager();
            topBrandLynxViewManager2.getClass();
            C2321541FnJ c2321541FnJ2 = topBrandLynxViewManager2.LJI;
            if (c2321541FnJ2 != null) {
                parent = c2321541FnJ2.getParent();
            } else {
                parent = null;
            }
            if (!(parent instanceof View) || parent == null || !Intrinsics.areEqual(parent, frameLayout)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                TopBrandLynxViewManager topBrandLynxViewManager3 = getTopBrandLynxViewManager();
                C2321541FnJ c2321541FnJ3 = topBrandLynxViewManager3.LJI;
                if (c2321541FnJ3 != null && c2321541FnJ3.getParent() != null) {
                    C2321541FnJ c2321541FnJ4 = topBrandLynxViewManager3.LJI;
                    if (c2321541FnJ4 != null) {
                        parent2 = c2321541FnJ4.getParent();
                    }
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, topBrandLynxViewManager3.LJI);
                    }
                }
                frameLayout.addView(c2321541FnJ, new FrameLayout.LayoutParams(-1, -2, 80));
            }
            TopBrandLynxViewManager topBrandLynxViewManager4 = getTopBrandLynxViewManager();
            C1GSS c1gss2 = this.couponMigrationInfo;
            topBrandLynxViewManager4.getClass();
            C2321541FnJ c2321541FnJ5 = topBrandLynxViewManager4.LJI;
            if (c2321541FnJ5 != null) {
                Intrinsics.checkNotNullExpressionValue(c2321541FnJ5.getContext(), "view.context");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("track_data", C2340481Gcl.LJFF(topBrandLynxViewManager4.LIZ));
                Map mapLJIIJ = C2342301Gfh.LJIIJ();
                if (mapLJIIJ != null) {
                    linkedHashMap.put("settings", mapLJIIJ);
                }
                Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
                Map map = (Map) GsonProtectorUtils.fromJson(gsonLIZJ, GsonProtectorUtils.toJson(gsonLIZJ, MapsKt__MapsKt.mapOf(TuplesKt.to("card_banner", liveGoodsShelvesResponse.getCard_banner()), TuplesKt.to("member_schema", liveGoodsShelvesResponse.getMember_schema()), TuplesKt.to("hide_consult_btn", liveGoodsShelvesResponse.getHide_consult_btn()), TuplesKt.to("agg_card_id", liveGoodsShelvesResponse.getAgg_card_id()))), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T0
                }.getType());
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                linkedHashMap.put("page_type", 1);
                List<LiveGoodsShelvesCard> card_list = liveGoodsShelvesResponse.getCard_list();
                if (card_list != null) {
                    size = card_list.size();
                } else {
                    size = 0;
                }
                linkedHashMap.put("card_count", Integer.valueOf(size));
                linkedHashMap.put("shelf_action_type", Integer.valueOf(i));
                linkedHashMap.put("shelf_data_type", Integer.valueOf(liveGoodsShelvesResponse.getDataType()));
                linkedHashMap.put("is_location_enabled", Integer.valueOf(LiveLifeSaaSUtil.LJFF().isLocationEnabled() ? 1 : 0));
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(topBrandLynxViewManager4.LIZ);
                if (liveLocalLifeViewModelLIZ2 == null || (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ2.dl1(1)) == null || (str = liveGoodsShelvesViewModelDl1.z) == null) {
                    str = "";
                }
                linkedHashMap.put("btm_page_id", str);
                String str2 = ProfileManager.VERSION;
                linkedHashMap.put("shelf_id", ProfileManager.VERSION);
                linkedHashMap.put("shelf_height", Integer.valueOf(C2321321Fmx.LJFF(C2343111Gh0.LJIILLIIL())));
                linkedHashMap.put("room_unique_key", topBrandLynxViewManager4.LIZ);
                if (c1gss2 == null || !c1gss2.LJFF) {
                    str2 = "0";
                }
                linkedHashMap.put("current_screen_mode", str2);
                topBrandLynxViewManager4.LIZIZ = linkedHashMap;
                topBrandLynxViewManager4.LIZJ = liveGoodsShelvesResponse.getLynx_topbar_data();
                topBrandLynxViewManager4.LIZLLL = liveGoodsShelvesResponse.getLynxCommonData();
                c2321541FnJ5.setListener((C2342711GgM) topBrandLynxViewManager4.LJ.getValue());
                String str3 = topBrandLynxViewManager4.LJFF;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Map<String, Object> map2 = topBrandLynxViewManager4.LIZIZ;
                if (map2 != null) {
                    linkedHashMap2.put("native_data", map2);
                }
                Map<String, ? extends Object> map3 = topBrandLynxViewManager4.LIZJ;
                if (map3 != null) {
                    linkedHashMap2.put("server_data", map3);
                }
                Map<String, ? extends Object> map4 = topBrandLynxViewManager4.LIZLLL;
                if (map4 != null) {
                    linkedHashMap2.put("lynx_common_data", map4);
                }
                C2321541FnJ.LIZ(c2321541FnJ5, str3, linkedHashMap2, 0, 4);
            }
            if (this.hasAnimationDone) {
                return;
            }
            this.hasAnimationDone = true;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010271);
            Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(it, R.anim.poi_topbrand_fade_in)");
            c2321541FnJ.startAnimation(animationLoadAnimation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
