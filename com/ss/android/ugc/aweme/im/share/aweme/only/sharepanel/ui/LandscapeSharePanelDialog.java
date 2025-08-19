package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui;

import X.AbstractC1844090xym;
import X.C1034450cuu;
import X.C1066630dko;
import X.C1082370eAC;
import X.C1082380eAD;
import X.C1082390eAE;
import X.C1082400eAF;
import X.C1082440eAJ;
import X.C1082460eAL;
import X.C1082470eAM;
import X.C1089740eM5;
import X.C1089860eMH;
import X.C1846420y2X;
import X.C1846430y2Y;
import X.C1848560y5z;
import X.C858520XfL;
import X.InterfaceC1034380cun;
import Y.ACListenerS61S0100000_24;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LandscapeSharePanelDialog extends SharePanelDialog {
    public final int DIALOG_WIDTH;
    public boolean mCancelable;
    public boolean mCanceledOnTouchOutside;
    public boolean showPostscript;

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public String btm() {
        return "a1128.b843995";
    }

    private final void hideSystemUi() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5894);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutside) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(R.attr.windowCloseOnTouchOutside)}));
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        return this.mCanceledOnTouchOutside;
    }

    private final void clipWindowAndHideTouchOutsideWhenNeeded() {
        SharePackage sharePackage;
        Bundle extras;
        hideSystemUi();
        C1089860eMH sharePanelConfig = getSharePanelConfig();
        if (sharePanelConfig != null && (sharePackage = sharePanelConfig.LIZIZ) != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("need_clip_window")) {
            Window window = getWindow();
            if (window != null) {
                window.setLayout(this.DIALOG_WIDTH, -1);
                window.setGravity(80);
                window.getAttributes().gravity = 8388613;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            }
            setCancelable(false);
            View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public C1846430y2Y initPostScriptConfig() {
        C1846420y2X c1846420y2X = new C1846420y2X();
        c1846420y2X.LIZ = getPostScriptContainer();
        c1846420y2X.LIZJ = getSharePackage();
        c1846420y2X.LIZIZ = getFragment();
        c1846420y2X.LIZLLL = false;
        c1846420y2X.LJ = false;
        c1846420y2X.LJIIIIZZ = true;
        c1846420y2X.LJIIJ = getSharePanelConfig().LJ;
        c1846420y2X.LJIJI = getSharePanelConfig().LJIIIZ;
        c1846420y2X.LJIL = getSharePanelConfig().LJJII;
        c1846420y2X.LJIJJ = getSharePanelConfig().LIZ;
        c1846420y2X.LJIIIZ = new AbstractC1844090xym() { // from class: X.0eMM
            @Override // X.AbstractC1844090xym
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1844090xym
            public final void LJFF(int i, boolean z, boolean z2) {
            }

            @Override // X.AbstractC1844090xym
            public final void LIZJ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                this.LIZ.dismiss();
            }

            @Override // X.AbstractC1844090xym
            public final void LJ(boolean z) {
                float f;
                int i;
                ViewGroup postScriptContainer = this.LIZ.getPostScriptContainer();
                if (postScriptContainer != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    postScriptContainer.setVisibility(i);
                }
                RecyclerView firstLineFunctionRv = this.LIZ.getFirstLineFunctionRv();
                float f2 = 0.3f;
                if (firstLineFunctionRv != null) {
                    if (z) {
                        f = 0.3f;
                    } else {
                        f = 1.0f;
                    }
                    firstLineFunctionRv.setAlpha(f);
                }
                RecyclerView secondLineFunctionRv = this.LIZ.getSecondLineFunctionRv();
                if (secondLineFunctionRv != null) {
                    if (!z) {
                        f2 = 1.0f;
                    }
                    secondLineFunctionRv.setAlpha(f2);
                }
                RecyclerView firstLineFunctionRv2 = this.LIZ.getFirstLineFunctionRv();
                if (firstLineFunctionRv2 != null) {
                    firstLineFunctionRv2.setEnabled(!z);
                }
                RecyclerView secondLineFunctionRv2 = this.LIZ.getSecondLineFunctionRv();
                if (secondLineFunctionRv2 != null) {
                    secondLineFunctionRv2.setEnabled(!z);
                }
                RecyclerView firstLineFunctionRv3 = this.LIZ.getFirstLineFunctionRv();
                if (firstLineFunctionRv3 != null) {
                    firstLineFunctionRv3.setClickable(!z);
                }
                RecyclerView secondLineFunctionRv3 = this.LIZ.getSecondLineFunctionRv();
                if (secondLineFunctionRv3 != null) {
                    secondLineFunctionRv3.setClickable(!z);
                }
                this.LIZ.showPostscript = z;
            }
        };
        return c1846420y2X.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public C1082370eAC initContactListConfig() throws Resources.NotFoundException {
        C1082440eAJ c1082440eAJ = new C1082440eAJ();
        c1082440eAJ.LIZ = getContactListContainer();
        c1082440eAJ.LIZLLL = getSharePackage();
        c1082440eAJ.LJIIZILJ = true;
        c1082440eAJ.LIZIZ = getFragment();
        c1082440eAJ.LJJI = true;
        c1082440eAJ.LJIIIZ = getSharePanelConfig().LJ;
        c1082440eAJ.LJIIL = getSharePanelConfig().LIZ;
        c1082440eAJ.LJIILJJIL = new C1082380eAD(10, 12, 10, 16);
        C1082400eAF c1082400eAF = new C1082400eAF();
        c1082400eAF.LIZIZ = true;
        c1082400eAF.LJ = new C1082380eAD(16, 12, 12, 12);
        c1082400eAF.LIZLLL = 17.0f;
        getSharePanelConfig().getClass();
        c1082400eAF.LJFF = null;
        C1082390eAE params = c1082400eAF.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        c1082440eAJ.LJII = params;
        C1082470eAM c1082470eAM = new C1082470eAM();
        c1082470eAM.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f0610f2);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f0610f2);
        C1082460eAL c1082460eAL = new C1082460eAL();
        c1082460eAL.LIZ = c1082470eAM.LIZ;
        c1082460eAL.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        c1082440eAJ.LJIJI = c1082460eAL;
        c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0eMD
            @Override // X.InterfaceC1034380cun
            public final void LIZ(List<IMContact> list) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZIZ(IMContact iMContact, boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LJFF(IMContact iMContact, String str) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onCancelClick() {
            }

            @Override // X.InterfaceC1034380cun
            public final void onScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZLLL(boolean z) {
                boolean z2;
                if (z) {
                    IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                    SharePackage sharePackage = this.LIZ.getSharePackage();
                    C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(this.LIZ.getFragment());
                    if (c1034450cuuLIZ != null && !c1034450cuuLIZ.g) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iShareFeedServiceLJJI.LJIIJ("show", "friend", sharePackage, z2);
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
            }

            @Override // X.InterfaceC1034380cun
            public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                boolean z;
                IImShareCallback iImShareCallback;
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                SharePackage sharePackage = this.LIZ.getSharePackage();
                C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(this.LIZ.getFragment());
                if (c1034450cuuLIZ != null && !c1034450cuuLIZ.g) {
                    z = true;
                } else {
                    z = false;
                }
                iShareFeedServiceLJJI.LJIIJ("click", "friend", sharePackage, z);
                SharePackage sharePackage2 = this.LIZ.getSharePanelConfig().LIZIZ;
                if (sharePackage2 != null && (iImShareCallback = this.LIZ.getSharePanelConfig().LJ) != null) {
                    iImShareCallback.onChannelShare(itemType.getKey(), sharePackage2);
                }
                if (C1081650e92.LIZ(itemType)) {
                    this.LIZ.dismiss();
                }
            }
        };
        return c1082440eAJ.LIZ();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapSlideslipLayout(i, null, null));
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog
    public void addPanelShowEvent(String panelName) {
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(getFragment());
        if (c1034450cuuLIZ != null) {
            c1034450cuuLIZ.h = "landscape_panel";
        }
        C1089740eM5 sharePanelViewModel = getSharePanelViewModel();
        if (sharePanelViewModel != null) {
            sharePanelViewModel.b = "landscape_panel";
        }
        SharePackage sharePackage = getSharePanelConfig().LIZIZ;
        if (sharePackage != null) {
            new C1848560y5z(sharePackage, "landscape_panel").report();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapSlideslipLayout(0, view, null));
    }

    @Override // com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ConstraintLayout constraintLayout;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 512, 512);
            window.setLayout(-1, -1);
            window.setWindowAnimations(com.ss.android.ugc.aweme.R.style.__res_0x7f120a87);
            window.requestFeature(1);
        }
        C1089740eM5 sharePanelViewModel = getSharePanelViewModel();
        if (sharePanelViewModel != null) {
            sharePanelViewModel.b = "share_3row_panel";
        }
        super.onCreate(bundle);
        View dialogRootView = getDialogRootView();
        if (dialogRootView != null && (layoutParams2 = dialogRootView.getLayoutParams()) != null) {
            layoutParams2.width = this.DIALOG_WIDTH;
        }
        View dialogRootView2 = getDialogRootView();
        if (dialogRootView2 != null && (layoutParams = dialogRootView2.getLayoutParams()) != null) {
            layoutParams.height = -1;
        }
        View dialogRootView3 = getDialogRootView();
        if (dialogRootView3 != null) {
            dialogRootView3.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.im_share_landscape_dialog_bg);
        }
        View dialogRootView4 = getDialogRootView();
        if (dialogRootView4 instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) dialogRootView4;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(com.ss.android.ugc.aweme.R.id.s2v, 3, 0, 3);
            constraintSet.applyTo(constraintLayout);
        }
        ConstraintLayout panelListContainer = getPanelListContainer();
        if (panelListContainer != null) {
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(panelListContainer);
            constraintSet2.clear(com.ss.android.ugc.aweme.R.id.postscript_container, 3);
            constraintSet2.connect(com.ss.android.ugc.aweme.R.id.postscript_container, 4, 0, 4);
            constraintSet2.applyTo(panelListContainer);
        }
        View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id.ehu);
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setHideable(false);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BCj
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 1) {
                        bottomSheetBehaviorFrom.setState(3);
                    }
                }
            });
        }
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundDrawable(new ColorDrawable(0));
        }
        clipWindowAndHideTouchOutsideWhenNeeded();
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0eMa
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                View viewFindViewById2 = this.a.findViewById(com.ss.android.ugc.aweme.R.id.container);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setPadding(0, 0, 0, 0);
                }
            }
        });
        RecyclerView firstLineFunctionRv = getFirstLineFunctionRv();
        if (firstLineFunctionRv != null) {
            firstLineFunctionRv.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.LandscapeSharePanelDialog.onCreate.6
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return !LandscapeSharePanelDialog.this.showPostscript;
                }
            });
        }
        RecyclerView secondLineFunctionRv = getSecondLineFunctionRv();
        if (secondLineFunctionRv != null) {
            secondLineFunctionRv.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.LandscapeSharePanelDialog.onCreate.7
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return !LandscapeSharePanelDialog.this.showPostscript;
                }
            });
        }
        RecyclerView firstLineFunctionRv2 = getFirstLineFunctionRv();
        if (firstLineFunctionRv2 != null) {
            firstLineFunctionRv2.addOnItemTouchListener(new C858520XfL() { // from class: X.0eMc
                @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    return this.a.showPostscript;
                }
            });
        }
        RecyclerView secondLineFunctionRv2 = getSecondLineFunctionRv();
        if (secondLineFunctionRv2 != null) {
            secondLineFunctionRv2.addOnItemTouchListener(new C858520XfL() { // from class: X.0eMd
                @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    return this.a.showPostscript;
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapSlideslipLayout(0, view, layoutParams));
    }

    private final View wrapSlideslipLayout(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d20f6, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.jjy);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (i != 0) {
            if (view == null) {
                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
            }
        } else if (view == null) {
            view = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.container);
        if (layoutParams != null) {
            viewGroup2.addView(view, layoutParams);
        } else {
            viewGroup2.addView(view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185), new ACListenerS61S0100000_24(this, 102));
        ViewCompat.setAccessibilityDelegate(viewGroup2, new AccessibilityDelegateCompat() { // from class: X.0qOL
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a.mCancelable) {
                    info.addAction(1048576);
                    info.setDismissable(true);
                } else {
                    info.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 == 1048576 && this.a.mCancelable) {
                    return true;
                }
                return super.performAccessibilityAction(host, i2, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new View.OnTouchListener() { // from class: X.0eMi
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeSharePanelDialog(Fragment fragment, C1089860eMH sharePanelConfig, Context context, int i) {
        super(fragment, sharePanelConfig, context, i);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharePanelConfig, "sharePanelConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.DIALOG_WIDTH = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
