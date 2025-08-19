package com.ss.android.ugc.aweme.live.goodsshelves.ui;

import X.C01JR;
import X.C0BUG;
import X.C0NTU;
import X.C1008860cFd;
import X.C1311404xx;
import X.C1510750pJ8;
import X.C1510810pJE;
import X.C1511290pK0;
import X.C1511530pKO;
import X.C1919610zwa;
import X.C1AJW;
import X.C1EBU;
import X.C1FZO;
import X.C1G04;
import X.C1GAC;
import X.C1GFV;
import X.C1GS9;
import X.C20300514Oq;
import X.C21285618Bn;
import X.C2204708de;
import X.C2238841CdD;
import X.C2321061FmX;
import X.C2321091Fma;
import X.C2321261Fmr;
import X.C2321471FnC;
import X.C2321491FnE;
import X.C2322381Fof;
import X.C2340401Gcd;
import X.C2340511Gco;
import X.C2340801GdH;
import X.C2341731Gem;
import X.C2341811Geu;
import X.C2341931Gf6;
import X.C2342251Gfc;
import X.C2342271Gfe;
import X.C2342311Gfi;
import X.C2342331Gfk;
import X.C2342481Gfz;
import X.C2342721GgN;
import X.C2343121Gh1;
import X.C2343131Gh2;
import X.C239400pR;
import X.C3290019h;
import X.C857530Xdk;
import X.C934570aJo;
import X.C964060b5N;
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
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.TopBrandLynxViewManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.view.BottomSheetBehavior;
import com.ss.android.ugc.aweme.live.view.RadiusFrameLayout;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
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
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class GoodsShelvesDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C2340511Gco Companion = new C2340511Gco();
    public String anchorProductId;
    public BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
    public CoordinatorLayout coordinatorLayout;
    public C1GS9 couponMigrationInfo;
    public int foldStatus;
    public FrameLayout goodsShelvesBrandContainer;
    public RadiusFrameLayout goodsShelvesContainer;
    public GoodsShelvesContentFragment goodsShelvesContentFragment;
    public boolean hasAnimationDone;
    public boolean hasRendered;
    public boolean hasSetProductCount;
    public boolean isDestroyed;
    public ImageView ivAnchorFirst;
    public C2342251Gfc liveLifeLynxTracker;
    public final Lazy mGoodsShelvesViewModel$delegate;
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    public View rootView;
    public final Lazy topBrandLynxViewManager$delegate;
    public final String uniqueKey;

    public static /* synthetic */ void getMGoodsShelvesViewModel$annotations() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/goodsshelves/ui/GoodsShelvesDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GoodsShelvesDialogFragment";
    }

    public final void dismissPage() {
        dismissAllowingStateLoss();
    }

    public final C1GS9 getCouponMigrationInfo() {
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
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.M = false;
        }
    }

    private final void handlePadAndFold() {
        final Context context;
        if (!C1G04.LIZLLL() || (context = getContext()) == null) {
            return;
        }
        refreshPadAndFoldSize();
        this.foldStatus = C1G04.LIZIZ(context);
        BreakPointConfig breakPointConfig = new BreakPointConfig(this.rootView);
        breakPointConfig.setOrientation(1);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1Gg1
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                this.a.refreshPadAndFoldSize();
                int i = C1G04.LIZ;
                if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && this.a.foldStatus != C1G04.LIZIZ(context)) {
                    this.a.foldStatus = C1G04.LIZIZ(context);
                    Fragment fragmentFindFragmentByTag = this.a.getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
                    if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
                        ((GoodsShelvesContentFragment) fragmentFindFragmentByTag).u.vV();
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
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1Z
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
                        java.lang.String r3 = "c.s.a.u.aw.l.goo1.ui.GoodsShelvesDialogFragment$setStatusBarTransparent$1"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_live_goodsshelves_ui_GoodsShelvesDialogFragment$setStatusBarTransparent$1__onPreDraw$___twin___"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                        r6 = 0
                        java.lang.Class<X.0e1Z> r0 = X.ViewTreeObserverOnPreDrawListenerC1077020e1Z.class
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
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC1077020e1Z.onPreDraw():boolean");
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
            iLiveLocalLifeService.attachWindow(activity, "com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment", window, null);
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
            iLiveLocalLifeService.detachWindow(activity, "com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment", window);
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
            C2321491FnE c2321491FnE = (C2321491FnE) lynxTopBarCreator.LIZ;
            if (c2321491FnE != null) {
                c2321491FnE.onEvent("closeLifeShelf", null);
            }
            C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_close"));
            goodsShelvesContentFragment.BV(false);
        }
        C2321491FnE c2321491FnE2 = getTopBrandLynxViewManager().LJI;
        if (c2321491FnE2 != null) {
            c2321491FnE2.onEvent("closeLifeShelf", null);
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
            if (C964060b5N.LIZIZ()) {
                iLJIIL = C2343121Gh1.LJIILIIL();
            } else {
                iLJIIL = C2343121Gh1.LJIIL();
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
        bottomSheetBehavior.setPeekHeight(C2343121Gh1.LJIILIIL());
        if (C964060b5N.LIZIZ()) {
            bottomSheetBehavior.A = false;
        }
        bottomSheetBehavior.f11067t = new C1EBU() { // from class: X.1Gfg
            @Override // X.C1EBU
            public final void LIZ(View bottomSheet) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.C1EBU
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
                        C1GS9 couponMigrationInfo = this.LIZ.getCouponMigrationInfo();
                        if (couponMigrationInfo != null) {
                            couponMigrationInfo.LJFF = false;
                        }
                        MsgCenter msgCenter = MsgCenter.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("current_screen_mode", "0");
                        msgCenter.LJFF(new C2236861Ca1("live_life_half_screen_mode_changed", linkedHashMap, null, 4));
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LIZ.getUniqueKey());
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeViewModelLIZ.M = false;
                        }
                        C2340801GdH.LIZ(3, 1, this.LIZ.getUniqueKey(), true);
                        if (!C964060b5N.LIZIZ()) {
                            return;
                        }
                        CoordinatorLayout coordinatorLayout2 = this.LIZ.coordinatorLayout;
                        if (coordinatorLayout2 != null && (layoutParams3 = coordinatorLayout2.getLayoutParams()) != null) {
                            layoutParams3.height = C2343121Gh1.LJIILIIL();
                        }
                        CoordinatorLayout coordinatorLayout3 = this.LIZ.coordinatorLayout;
                        if (coordinatorLayout3 == null) {
                            return;
                        }
                        coordinatorLayout3.requestLayout();
                        return;
                    }
                    C1GS9 couponMigrationInfo2 = this.LIZ.getCouponMigrationInfo();
                    if (couponMigrationInfo2 != null) {
                        couponMigrationInfo2.LJFF = true;
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.LIZ.getUniqueKey());
                    if (liveLocalLifeViewModelLIZ2 != null) {
                        liveLocalLifeViewModelLIZ2.M = true;
                    }
                    C2340801GdH.LIZ(2, 1, this.LIZ.getUniqueKey(), true);
                    MsgCenter msgCenter2 = MsgCenter.a;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("current_screen_mode", ProfileManager.VERSION);
                    msgCenter2.LJFF(new C2236861Ca1("live_life_half_screen_mode_changed", linkedHashMap2, null, 4));
                    return;
                }
                MsgCenter msgCenter3 = MsgCenter.a;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("current_screen_mode", "2");
                msgCenter3.LJFF(new C2236861Ca1("live_life_half_screen_mode_changed", linkedHashMap3, null, 4));
            }
        };
        this.bottomSheetBehavior = bottomSheetBehavior;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams2).setBehavior(this.bottomSheetBehavior);
    }

    private final C2342251Gfc getLynxTracker() {
        C2321471FnC c2321471FnCHl1;
        C2321491FnE c2321491FnE;
        boolean zAreEqual;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1();
        } else {
            c2321471FnCHl1 = null;
        }
        Context contextLIZ = C21285618Bn.LIZ(this.uniqueKey);
        if (contextLIZ == null) {
            contextLIZ = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (C3290019h.LIZ()) {
            C1GS9 c1gs9 = this.couponMigrationInfo;
            if (c1gs9 != null) {
                zAreEqual = Intrinsics.areEqual((Object) c1gs9.LIZIZ, (Object) 1);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                if (c2321471FnCHl1 == null || (c2321491FnE = c2321471FnCHl1.LIZ(contextLIZ)) == null || c2321491FnE.getLoadStatus() != 2) {
                    c2321491FnE = new C2321491FnE(6, contextLIZ, this.uniqueKey);
                    C2321491FnE.LIZ(c2321491FnE, C2342311Gfi.LJIIIZ(), null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                }
            } else {
                c2321491FnE = new C2321491FnE(6, contextLIZ, this.uniqueKey);
                C2321491FnE.LIZ(c2321491FnE, C2342311Gfi.LJIIIZ(), null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
            }
        } else if (c2321471FnCHl1 != null) {
            c2321491FnE = c2321471FnCHl1.LIZLLL(contextLIZ);
            if (c2321471FnCHl1.LJI) {
                c2321491FnE = new C2321491FnE(6, contextLIZ, this.uniqueKey);
            } else {
                c2321471FnCHl1.LJI = true;
            }
        } else {
            c2321491FnE = new C2321491FnE(6, contextLIZ, this.uniqueKey);
        }
        return new C2342251Gfc(c2321491FnE, this.uniqueKey);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        IStreamAutoAdapterService iStreamAutoAdapterService;
        super.onDestroy();
        this.isDestroyed = true;
        this.hasSetProductCount = false;
        EventBusWrapper.unregister(this);
        if (C239400pR.LIZ() && !C1G04.LIZLLL() && (iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class)) != null) {
            LivePanelEvent livePanelEvent = new LivePanelEvent();
            livePanelEvent.LIZ(LivePanelType.LOCAL_LIFE_LIST);
            getContext();
            livePanelEvent.LIZJ = C2343121Gh1.LJIILLIIL();
            livePanelEvent.LIZIZ = "close";
            iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
        }
        C934570aJo.LIZ();
        LiveLocalLifeGoodsDisplayService.LIZ.clearCurrentDisplayingGoods();
        if (!this.hasRendered) {
            C2340401Gcd.LIZIZ("live_life_performance_break", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", "live_shelf")), true);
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
        C2321491FnE c2321491FnELIZLLL;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Boolean> mutableLiveData;
        String str;
        String str2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2321471FnC c2321471FnCHl1;
        C2321471FnC c2321471FnCHl12;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
        if (isAdded()) {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
            if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
                GoodsShelvesContentFragment goodsShelvesContentFragment = (GoodsShelvesContentFragment) fragmentFindFragmentByTag;
                if (goodsShelvesContentFragment.d.b.getValue() == null) {
                    C2343131Gh2.LJIILJJIL("205");
                }
                if (goodsShelvesContentFragment.vV() > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.uniqueKey);
                    if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ2.dl1(C1GAC.LIZ(this.couponMigrationInfo))) != null) {
                        j = liveGoodsShelvesViewModelDl12.r;
                    } else {
                        j = 0;
                    }
                    long j2 = jCurrentTimeMillis - j;
                    C2342251Gfc c2342251Gfc = this.liveLifeLynxTracker;
                    Map<String, Object> extraLog = null;
                    if (c2342251Gfc == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveLifeLynxTracker");
                        c2342251Gfc = null;
                    }
                    C2342271Gfe.LJ(j2, "exit", c2342251Gfc);
                    C2342251Gfc c2342251Gfc2 = this.liveLifeLynxTracker;
                    if (c2342251Gfc2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveLifeLynxTracker");
                        c2342251Gfc2 = null;
                    }
                    boolean zLIZ = c2342251Gfc2.LIZ(null, "closeLifeShelf");
                    c2342251Gfc2.LIZJ = false;
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(c2342251Gfc2.LIZIZ);
                    if (liveLocalLifeViewModelLIZ3 != null && (c2321471FnCHl12 = liveLocalLifeViewModelLIZ3.hl1()) != null) {
                        Context context = c2342251Gfc2.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c2321491FnELIZLLL = c2321471FnCHl12.LIZLLL(context);
                    } else {
                        c2321491FnELIZLLL = null;
                    }
                    if (Intrinsics.areEqual(c2321491FnELIZLLL, c2342251Gfc2.LIZ) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(c2342251Gfc2.LIZIZ)) != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
                        c2321471FnCHl1.LJI = false;
                    }
                    if (!zLIZ) {
                        int iWV = goodsShelvesContentFragment.u.wV();
                        LiveLocalLifeGoodsDisplayService liveLocalLifeGoodsDisplayService = LiveLocalLifeGoodsDisplayService.LIZ;
                        int currentDisplayedGoodsSize = liveLocalLifeGoodsDisplayService.getCurrentDisplayedGoodsSize();
                        int iVV = goodsShelvesContentFragment.vV();
                        int mpDisplayedGoods = liveLocalLifeGoodsDisplayService.getMpDisplayedGoods();
                        int takeoutDisplayedGoods = liveLocalLifeGoodsDisplayService.getTakeoutDisplayedGoods();
                        int mpTakeoutDisplayedGoods = liveLocalLifeGoodsDisplayService.getMpTakeoutDisplayedGoods();
                        C1GS9 c1gs9 = this.couponMigrationInfo;
                        if (c1gs9 != null) {
                            str = c1gs9.LIZ;
                            str2 = c1gs9.LIZLLL;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        LiveGoodsShelvesResponse liveGoodsShelvesResponse = goodsShelvesContentFragment.f11039m;
                        if (liveGoodsShelvesResponse != null) {
                            extraLog = liveGoodsShelvesResponse.getExtraLog();
                        }
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("depth", String.valueOf(iWV)), TuplesKt.to("max_depth", String.valueOf(currentDisplayedGoodsSize)), TuplesKt.to("goods_num", String.valueOf(iVV)), TuplesKt.to("mp_depth", String.valueOf(mpDisplayedGoods)), TuplesKt.to("mp_takeout_depth", String.valueOf(mpTakeoutDisplayedGoods)), TuplesKt.to("takeout_depth", String.valueOf(takeoutDisplayedGoods)), TuplesKt.to("recommend_product_num", "0"), TuplesKt.to("product_num_json", liveLocalLifeGoodsDisplayService.getProductNumJson()), TuplesKt.to("page_source", str), TuplesKt.to("shelf_from_position", str2));
                        if (extraLog != null) {
                            for (Map.Entry<String, Object> entry : extraLog.entrySet()) {
                                mapMutableMapOf.put(entry.getKey(), entry.getValue().toString());
                            }
                        }
                        C2340401Gcd.LIZ("live_life_shelf_depth", mapMutableMapOf, true);
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(this.uniqueKey);
                    if (liveLocalLifeViewModelLIZ4 != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ4.dl1(C1GAC.LIZ(this.couponMigrationInfo))) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.j) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            }
        }
    }

    public final void refreshPadAndFoldSize() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        C2321471FnC c2321471FnCHl1;
        GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
        GoodsShelfCardPreloadManager.LynxCachedViewInfo lynxCachedViewInfo;
        Context context = getContext();
        if (context == null) {
            return;
        }
        C0BUG.LIZJ();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ.jl1()) != null && (lynxCachedViewInfo = goodsShelfCardPreloadManagerJl1.LIZIZ) != null) {
            Iterator<T> it = lynxCachedViewInfo.LIZIZ().iterator();
            while (it.hasNext()) {
                ((C2321261Fmr) it.next()).getLynxView().LJ();
            }
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ2.hl1()) != null) {
            C2321491FnE c2321491FnE = c2321471FnCHl1.LIZIZ;
            if (c2321491FnE != null) {
                c2321491FnE.LJ();
            }
            Iterator<C2321491FnE> it2 = c2321471FnCHl1.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().LJ();
            }
            Iterator<C2321491FnE> it3 = c2321471FnCHl1.LJFF.iterator();
            while (it3.hasNext()) {
                it3.next().LJ();
            }
            C2321491FnE c2321491FnE2 = c2321471FnCHl1.LIZLLL;
            if (c2321491FnE2 != null) {
                c2321491FnE2.LJ();
            }
            C2321491FnE c2321491FnE3 = c2321471FnCHl1.LJ;
            if (c2321491FnE3 != null) {
                c2321491FnE3.LJ();
            }
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("live_goods_shelves_content_fragment");
        if (fragmentFindFragmentByTag instanceof GoodsShelvesContentFragment) {
            Iterator<T> it4 = ((GoodsShelvesContentFragment) fragmentFindFragmentByTag).d.bl1().iterator();
            while (it4.hasNext()) {
                ((C2321491FnE) it4.next()).LJ();
            }
        }
        int i2 = C1G04.LIZ;
        if (C1G04.LJ(context)) {
            i = C1G04.LIZJ;
        } else {
            i = 0;
        }
        FrameLayout frameLayout = this.goodsShelvesBrandContainer;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.width = C1G04.LIZ(context);
        }
        CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
        if (coordinatorLayout != null) {
            coordinatorLayout.getLayoutParams().width = C1G04.LIZ(context);
            ViewExtensionFunctionsKt.setMargin(coordinatorLayout, 0, 0, i, i);
        }
        ImageView imageView = this.ivAnchorFirst;
        if (imageView != null) {
            if (!C1G04.LJ(context)) {
                i = 0;
            }
            ViewExtensionFunctionsKt.setMargin(imageView, 0, 0, C1FZO.LIZJ(10) + i, C1FZO.LIZJ(73) + i);
        }
        RadiusFrameLayout radiusFrameLayout = this.goodsShelvesContainer;
        if (radiusFrameLayout != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float fLIZIZ = C1FZO.LIZIZ(12);
            if (C1G04.LJ(context)) {
                gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ});
                radiusFrameLayout.LIZ(fLIZIZ, fLIZIZ);
            } else {
                gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f});
                radiusFrameLayout.LIZ(0.0f, 0.0f);
            }
            radiusFrameLayout.setBackground(gradientDrawable);
        }
    }

    public final void setCouponMigrationInfo(C1GS9 c1gs9) {
        this.couponMigrationInfo = c1gs9;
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
        this.topBrandLynxViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 286));
        this.mGoodsShelvesViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 167));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        MutableLiveData<C1510810pJE> mutableLiveData;
        GoodsShelvesContentFragment goodsShelvesContentFragment;
        super.onActivityCreated(bundle);
        setStatusBarTransparent();
        GoodsShelvesContentFragment goodsShelvesContentFragment2 = this.goodsShelvesContentFragment;
        if (goodsShelvesContentFragment2 != null) {
            goodsShelvesContentFragment2.u.xV(this.anchorProductId);
        }
        this.anchorProductId = null;
        if (isAdded() && (goodsShelvesContentFragment = this.goodsShelvesContentFragment) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.j7c, goodsShelvesContentFragment, "live_goods_shelves_content_fragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveData = liveLocalLifeViewModelLIZ.i) != null) {
            mutableLiveData.observe(this, new C1311404xx(new ALambdaS915S0100000_31(this, 181)));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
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
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05bG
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
    public final void onSwitchHalfScreenModeEvent(C1510750pJ8 event) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(event, "event");
        C1GS9 c1gs9 = this.couponMigrationInfo;
        if (c1gs9 != null && Intrinsics.areEqual(c1gs9.LIZIZ, Integer.valueOf(event.LIZIZ))) {
            if (Intrinsics.areEqual(event.LIZ, ProfileManager.VERSION)) {
                if (C964060b5N.LIZIZ()) {
                    CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
                    if (coordinatorLayout != null && (layoutParams = coordinatorLayout.getLayoutParams()) != null) {
                        layoutParams.height = C2343121Gh1.LJIIL();
                    }
                    CoordinatorLayout coordinatorLayout2 = this.coordinatorLayout;
                    if (coordinatorLayout2 != null) {
                        coordinatorLayout2.requestLayout();
                    }
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1EBd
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
        if (!this.hasSetProductCount) {
            try {
                if (ABManager.getInstance().getIntValue(true, "locallife_shelf_screen_experiment", 31744, 0) == 2) {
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
                        iLJIILIIL = C2343121Gh1.LJIIL();
                    } else {
                        iLJIILIIL = C2343121Gh1.LJIILIIL();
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
                    if (coordinatorLayout3 != null) {
                        coordinatorLayout3.requestLayout();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLifeShelfHeightExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Window window;
        int i;
        String str;
        GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
        C2321061FmX c2321061FmX;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        notifyChildOnDismiss();
        sendGoodsShelvesLogOnDismiss();
        super.onDismiss(dialog);
        LiveLocalLifeGoodsDisplayService.LIZ.clearDisplayedGoods();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ.jl1()) != null && (c2321061FmX = goodsShelfCardPreloadManagerJl1.LIZJ) != null && !c2321061FmX.LIZJ.isEmpty()) {
            for (C2321091Fma c2321091Fma : ((LinkedHashMap) c2321061FmX.LIZJ).values()) {
                ViewParent parent = c2321091Fma.LIZJ.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c2321091Fma.LIZJ);
                }
                Nita nita = Nita.INSTANCE;
                String str2 = c2321091Fma.LIZ;
                int i2 = c2321091Fma.LIZIZ;
                View view = c2321091Fma.LIZJ;
                nita.getClass();
                Nita.LJIILLIIL(i2, str2, view);
            }
            ((LinkedHashMap) c2321061FmX.LIZJ).clear();
            C2321061FmX.LIZLLL = false;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.onPreDrawListener);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.uniqueKey);
            if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.M) {
                i = 5;
            } else {
                i = 4;
            }
            C2340801GdH.LIZ(i, 1, this.uniqueKey, false);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.uniqueKey);
            if (liveLocalLifeViewModelLIZ3 != null) {
                str = liveLocalLifeViewModelLIZ3.N;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "lottery_involve_back")) {
                resetBehavior();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page_type", C1GAC.LIZ(this.couponMigrationInfo).toString());
            C2322381Fof.LIZ("shelf_dismiss", linkedHashMap);
            C1GFV.b.LIZIZ = false;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        boolean z;
        String strRelease;
        int iLIZIZ;
        int i;
        C2321471FnC c2321471FnCHl1;
        C2321491FnE c2321491FnE;
        Long aggCardId;
        String idStr;
        String ownerUserIdString;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        int i2;
        Integer numValueOf;
        boolean z2;
        IStrategyService iStrategyService;
        LiveData factor$default;
        Long l;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        C1008860cFd.LJIILL(this, "a2552.b3250", string);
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
        C1GS9 c1gs9 = this.couponMigrationInfo;
        if (c1gs9 != null) {
            if (c1gs9.LJI <= 0) {
                c1gs9.LJI = ShelfDefaultTabManager.LIZIZ();
            }
        } else {
            C1GS9 c1gs92 = new C1GS9();
            if (z) {
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("_auto_draw");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "poi_live_module_auto_draw";
                }
                c1gs92.LIZLLL = strRelease;
            }
            c1gs92.LJI = ShelfDefaultTabManager.LIZIZ();
            this.couponMigrationInfo = c1gs92;
        }
        this.liveLifeLynxTracker = getLynxTracker();
        if (bundle != null) {
            dismissPage();
            return;
        }
        if (C239400pR.LIZ()) {
            setStyle(1, R.style.__res_0x7f120a0b);
            if (!C1G04.LIZLLL()) {
                Bundle arguments4 = getArguments();
                if ((arguments4 != null && arguments4.getBoolean("is_from_preview", false)) || z) {
                    Runnable runnable = new Runnable() { // from class: X.1GbV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IStreamAutoAdapterService iStreamAutoAdapterService;
                            if (!this.a.isDestroyed && (iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class)) != null) {
                                LivePanelEvent livePanelEvent = new LivePanelEvent();
                                GoodsShelvesDialogFragment goodsShelvesDialogFragment = this.a;
                                livePanelEvent.LIZ(LivePanelType.LOCAL_LIFE_LIST);
                                goodsShelvesDialogFragment.getContext();
                                livePanelEvent.LIZJ = C2343121Gh1.LJIILLIIL();
                                livePanelEvent.LIZIZ = "open";
                                iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
                            }
                        }
                    };
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv350", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (ABManager.getInstance().getIntValue(true, "live_goods_detail_stream_auto", 31744, 0) <= 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    long jLongValue = 4000;
                    if (z2 && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_auto_stream_delay_strategy", 4000L, false, false, 12, null)) != null && (l = (Long) factor$default.getValue()) != null) {
                        jLongValue = l.longValue();
                    }
                    ThreadUtils.LIZJ(jLongValue, runnable);
                } else {
                    IStreamAutoAdapterService iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class);
                    if (iStreamAutoAdapterService != null) {
                        LivePanelEvent livePanelEvent = new LivePanelEvent();
                        livePanelEvent.LIZ(LivePanelType.LOCAL_LIFE_LIST);
                        getContext();
                        livePanelEvent.LIZJ = C2343121Gh1.LJIILLIIL();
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
        C1GS9 c1gs93 = this.couponMigrationInfo;
        C2342251Gfc tracker = this.liveLifeLynxTracker;
        if (tracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveLifeLynxTracker");
            tracker = null;
        }
        mGoodsShelvesViewModel.getClass();
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        mGoodsShelvesViewModel.B = tracker;
        if (c1gs93 != null && (i2 = c1gs93.LJI) > 0 && (numValueOf = Integer.valueOf(i2)) != null) {
            iLIZIZ = numValueOf.intValue();
        } else {
            iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        }
        mGoodsShelvesViewModel.K = new C1511290pK0(iLIZIZ, false);
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(mGoodsShelvesViewModel.a);
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mGoodsShelvesViewModel.C) {
            i = 5;
        } else {
            i = 1;
        }
        if (C3290019h.LIZ()) {
            GoodsShelvesRepository goodsShelvesRepository = mGoodsShelvesViewModel.G;
            if (roomLIZLLL != null && (roomLifeGrouponInfo = roomLIZLLL.lifeGrouponInfo) != null) {
                aggCardId = roomLifeGrouponInfo.getAggCardId();
            } else {
                aggCardId = null;
            }
            String strValueOf = String.valueOf(aggCardId);
            String strValueOf2 = String.valueOf(zIsLocationEnabled ? 1 : 0);
            if (roomLIZLLL != null) {
                idStr = roomLIZLLL.getIdStr();
                ownerUserIdString = roomLIZLLL.getOwnerUserIdString();
            } else {
                idStr = null;
                ownerUserIdString = null;
            }
            if (c1gs93 == null) {
                c1gs93 = new C1GS9();
            }
            C2341811Geu c2341811Geu = new C2341811Geu(strValueOf, strValueOf2, idStr, ownerUserIdString, i, iLIZIZ, c1gs93, C1919610zwa.LIZ().LIZLLL(), C1919610zwa.LIZ().LIZ(), linkedHashMap);
            mGoodsShelvesViewModel.f11049J = c2341811Geu;
            goodsShelvesRepository.getClass();
            goodsShelvesRepository.LJII = c2341811Geu;
            C0NTU c0ntu = new C0NTU();
            c0ntu.LIZLLL = false;
            c0ntu.LIZIZ(c2341811Geu.LJIIIIZZ);
            c0ntu.LIZIZ = C1919610zwa.LIZ().LJ();
            c0ntu.LIZJ = 0;
            C1AJW c1ajwLIZ = c0ntu.LIZ();
            Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "build(...)");
            C2341931Gf6 c2341931Gf6 = new C2341931Gf6(goodsShelvesRepository.LIZ, c2341811Geu, goodsShelvesRepository.LJIIIZ, goodsShelvesRepository.LIZIZ);
            goodsShelvesRepository.LJIIIIZZ = c2341931Gf6.LJ;
            LiveData<PagedList<C2342481Gfz>> liveDataLIZ = new LivePagedListBuilder(c2341931Gf6, c1ajwLIZ).LIZ();
            goodsShelvesRepository.LJIIJ = liveDataLIZ;
            Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "apply(...)");
            mGoodsShelvesViewModel.H = liveDataLIZ;
        }
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = mGoodsShelvesViewModel.F;
        C2342251Gfc c2342251Gfc = mGoodsShelvesViewModel.B;
        liveLocalLifeShelfDSLEngine.getClass();
        if (C01JR.LIZ() && context != null && !liveLocalLifeShelfDSLEngine.LIZLLL) {
            if (C3290019h.LIZ()) {
                if (c2342251Gfc != null) {
                    C2321491FnE c2321491FnE2 = c2342251Gfc.LIZ;
                    liveLocalLifeShelfDSLEngine.LIZIZ = c2321491FnE2;
                    if (c2321491FnE2 != null && c2321491FnE2.getLoadStatus() == 2) {
                        ((C1511530pKO) liveLocalLifeShelfDSLEngine.LJ.getValue()).onSuccess();
                    } else {
                        C2321491FnE c2321491FnE3 = new C2321491FnE(6, context, liveLocalLifeShelfDSLEngine.LIZ.a);
                        liveLocalLifeShelfDSLEngine.LIZIZ = c2321491FnE3;
                        c2342251Gfc.LIZ = c2321491FnE3;
                        C2321491FnE c2321491FnE4 = liveLocalLifeShelfDSLEngine.LIZIZ;
                        if (c2321491FnE4 != null) {
                            c2321491FnE4.setListener((C1511530pKO) liveLocalLifeShelfDSLEngine.LJ.getValue());
                        }
                        C2321491FnE c2321491FnE5 = liveLocalLifeShelfDSLEngine.LIZIZ;
                        if (c2321491FnE5 != null) {
                            C2321491FnE.LIZ(c2321491FnE5, C2342311Gfi.LJIIIZ(), null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                        }
                    }
                } else {
                    ALog.i("LiveLocalLifeShelfDSLEngine", "paging load liveLifeLynxTracker is null");
                }
            } else {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveLocalLifeShelfDSLEngine.LIZ.a);
                if (liveLocalLifeViewModelLIZ != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1()) != null && (c2321491FnE = (C2321491FnE) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(c2321471FnCHl1.LIZJ)) != null && c2321491FnE.getLoadStatus() == 2) {
                    liveLocalLifeShelfDSLEngine.LIZIZ = c2321491FnE;
                    ((C1511530pKO) liveLocalLifeShelfDSLEngine.LJ.getValue()).onSuccess();
                } else {
                    C2321491FnE c2321491FnE6 = new C2321491FnE(6, context, liveLocalLifeShelfDSLEngine.LIZ.a);
                    liveLocalLifeShelfDSLEngine.LIZIZ = c2321491FnE6;
                    c2321491FnE6.setListener((C1511530pKO) liveLocalLifeShelfDSLEngine.LJ.getValue());
                    C2321491FnE c2321491FnE7 = liveLocalLifeShelfDSLEngine.LIZIZ;
                    if (c2321491FnE7 != null) {
                        C2321491FnE.LIZ(c2321491FnE7, C2342311Gfi.LJ(), null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                    }
                }
            }
            C2321491FnE c2321491FnE8 = liveLocalLifeShelfDSLEngine.LIZIZ;
            if (c2321491FnE8 != null) {
                liveLocalLifeShelfDSLEngine.LIZ.bl1().add(c2321491FnE8);
            }
        }
        if (C3290019h.LIZ()) {
            GoodsShelvesRepository goodsShelvesRepository2 = mGoodsShelvesViewModel.G;
            LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2 = goodsShelvesRepository2.LIZIZ.F;
            C2341731Gem dataReceiver = goodsShelvesRepository2.LJIIJJI;
            liveLocalLifeShelfDSLEngine2.getClass();
            Intrinsics.checkNotNullParameter(dataReceiver, "dataReceiver");
            if (C01JR.LIZ()) {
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
                C1GS9 c1gs94 = this.couponMigrationInfo;
                goodsShelvesContentFragment3.setCouponMigrationInfo(c1gs94);
                C2204708de c2204708deZV = goodsShelvesContentFragment3.zV();
                c2204708deZV.LIZ.LIZIZ = c1gs94;
                c2204708deZV.LIZIZ.LIZIZ = c1gs94;
                c2204708deZV.LIZJ.LIZIZ = c1gs94;
                c2204708deZV.LIZLLL.getClass();
                ((C2342331Gfk) goodsShelvesContentFragment3.f11040t.getValue()).LIZIZ = c1gs94;
            }
        }
        EventBusWrapper.register(this);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("page_type", C1GAC.LIZ(this.couponMigrationInfo).toString());
        C2322381Fof.LIZ("shelf_show", linkedHashMap2);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        FragmentActivity fragmentActivityLIZIZ = C21285618Bn.LIZIZ();
        if (fragmentActivityLIZIZ != null) {
            LiveLocalLifeUtil.LIZ(fragmentActivityLIZIZ, new ALambdaS174S1200000_50(this, fragmentActivityLIZIZ, str, 17), AFLambdaS349S0000000_51.get$arr$(192));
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.ui.goo43", "sallsta1los", "java/lang/Exception", ProfileManager.VERSION);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void addTopBrandLynxView(LiveGoodsShelvesResponse liveGoodsShelvesResponse, int i) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        Context context;
        C2321491FnE c2321491FnE;
        ViewParent parent;
        ViewGroup viewGroup;
        int size;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        C2321471FnC c2321471FnCHl1;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        C1GS9 c1gs9 = this.couponMigrationInfo;
        if ((c1gs9 == null || !c1gs9.LIZIZ()) && (frameLayout = this.goodsShelvesBrandContainer) != null && (context = getContext()) != null) {
            TopBrandLynxViewManager topBrandLynxViewManager = getTopBrandLynxViewManager();
            topBrandLynxViewManager.getClass();
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(topBrandLynxViewManager.LIZ);
            ViewParent parent2 = null;
            if (liveLocalLifeViewModelLIZ != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
                c2321491FnE = c2321471FnCHl1.LIZIZ(context);
            } else {
                c2321491FnE = new C2321491FnE(14, context, null);
            }
            topBrandLynxViewManager.LJI = c2321491FnE;
            TopBrandLynxViewManager topBrandLynxViewManager2 = getTopBrandLynxViewManager();
            topBrandLynxViewManager2.getClass();
            C2321491FnE c2321491FnE2 = topBrandLynxViewManager2.LJI;
            if (c2321491FnE2 != null) {
                parent = c2321491FnE2.getParent();
            } else {
                parent = null;
            }
            if (!(parent instanceof View) || parent == null || !Intrinsics.areEqual(parent, frameLayout)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                TopBrandLynxViewManager topBrandLynxViewManager3 = getTopBrandLynxViewManager();
                C2321491FnE c2321491FnE3 = topBrandLynxViewManager3.LJI;
                if (c2321491FnE3 != null && c2321491FnE3.getParent() != null) {
                    C2321491FnE c2321491FnE4 = topBrandLynxViewManager3.LJI;
                    if (c2321491FnE4 != null) {
                        parent2 = c2321491FnE4.getParent();
                    }
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, topBrandLynxViewManager3.LJI);
                    }
                }
                frameLayout.addView(c2321491FnE, new FrameLayout.LayoutParams(-1, -2, 80));
            }
            TopBrandLynxViewManager topBrandLynxViewManager4 = getTopBrandLynxViewManager();
            C1GS9 c1gs92 = this.couponMigrationInfo;
            topBrandLynxViewManager4.getClass();
            C2321491FnE c2321491FnE5 = topBrandLynxViewManager4.LJI;
            if (c2321491FnE5 != null) {
                Intrinsics.checkNotNullExpressionValue(c2321491FnE5.getContext(), "getContext(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("track_data", LiveLocalLifeUtil.LJII(topBrandLynxViewManager4.LIZ));
                Map mapLJIILLIIL = C2342311Gfi.LJIILLIIL();
                if (mapLJIILLIIL != null) {
                    linkedHashMap.put("settings", mapLJIILLIIL);
                }
                Gson gson = GsonProvider.CC.get().getGson();
                Map map = (Map) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, MapsKt__MapsKt.mapOf(TuplesKt.to("card_banner", liveGoodsShelvesResponse.getCard_banner()), TuplesKt.to("member_schema", liveGoodsShelvesResponse.getMember_schema()), TuplesKt.to("hide_consult_btn", liveGoodsShelvesResponse.getHide_consult_btn()), TuplesKt.to("agg_card_id", liveGoodsShelvesResponse.getAgg_card_id()))), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TP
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
                linkedHashMap.put("is_location_enabled", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(topBrandLynxViewManager4.LIZ);
                if (liveLocalLifeViewModelLIZ2 == null || (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ2.dl1(1)) == null || (str = liveGoodsShelvesViewModelDl1.z) == null) {
                    str = "";
                }
                linkedHashMap.put("btm_page_id", str);
                String str2 = ProfileManager.VERSION;
                linkedHashMap.put("shelf_id", ProfileManager.VERSION);
                linkedHashMap.put("shelf_height", Integer.valueOf(C1FZO.LJFF(C2343121Gh1.LJIILLIIL())));
                linkedHashMap.put("room_unique_key", topBrandLynxViewManager4.LIZ);
                if (c1gs92 == null || !c1gs92.LJFF) {
                    str2 = "0";
                }
                linkedHashMap.put("current_screen_mode", str2);
                topBrandLynxViewManager4.LIZIZ = linkedHashMap;
                topBrandLynxViewManager4.LIZJ = liveGoodsShelvesResponse.getLynx_topbar_data();
                topBrandLynxViewManager4.LIZLLL = liveGoodsShelvesResponse.getLynxCommonData();
                c2321491FnE5.setListener((C2342721GgN) topBrandLynxViewManager4.LJ.getValue());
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
                C2321491FnE.LIZ(c2321491FnE5, str3, linkedHashMap2, 0, 4);
            }
            if (this.hasAnimationDone) {
                return;
            }
            this.hasAnimationDone = true;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010271);
            Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
            c2321491FnE.startAnimation(animationLoadAnimation);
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
