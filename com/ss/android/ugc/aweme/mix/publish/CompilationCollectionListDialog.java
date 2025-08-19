package com.ss.android.ugc.aweme.mix.publish;

import X.AnonymousClass0958;
import X.C094Z;
import X.C10Z3;
import X.C1501905na;
import X.C1700060uET;
import X.C1EDE;
import X.C20840716aA;
import X.C20841216aF;
import X.C20842216aP;
import X.C20842316aQ;
import X.C3116012p;
import X.C553640Lgl;
import X.C979103lS;
import X.InterfaceC20843616ad;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS0S0312000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.CollectionListFragment;
import com.ss.android.ugc.aweme.mix.publish.CompilationCollectionListDialog;
import com.ss.android.ugc.aweme.mix.publish.ui.CollectionListViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class CompilationCollectionListDialog extends BottomSheetDialogFragment {
    public static final C20842216aP Companion = new C20842216aP();
    public static int collapsedMargin;
    public static int createCompilationBtnHeight;
    public static int expandedHeight;
    public AddCompilationViewModel addCompilationViewModel;
    public Aweme aweme;
    public LinearLayout bottomCreateMixBar;
    public FrameLayout collectionListContainer;
    public CollectionListFragment collectionListFragment;
    public DuxButton createCompilationBtn;
    public RelativeLayout.LayoutParams createCompilationBtnLP;
    public BottomSheetBehavior<View> duxBottomSheetBehavior;
    public String enterFrom;
    public Map<String, String> extraMap;
    public C1700060uET feedBottomBarVM;
    public C20842316aQ listener = new InterfaceC20843616ad() { // from class: X.16aQ
        @Override // X.InterfaceC20843616ad
        public final void LIZ(View view, MixStruct mix, boolean z) {
            NextLiveData<Unit> nextLiveData;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mix, "mix");
            String str = this.LIZ.enterFrom;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = mix.mixId;
            if (str3 != null) {
                str2 = str3;
            }
            C20840716aA.LIZJ(str, str2);
            if (!z) {
                AddCompilationViewModel addCompilationViewModel = this.LIZ.addCompilationViewModel;
                if (addCompilationViewModel != null) {
                    addCompilationViewModel.e = mix;
                    CompilationCollectionListFlow compilationCollectionListFlow = addCompilationViewModel.g;
                    if (compilationCollectionListFlow != null) {
                        compilationCollectionListFlow.Gl1(mix);
                    }
                }
                AddCompilationViewModel addCompilationViewModel2 = this.LIZ.addCompilationViewModel;
                if (addCompilationViewModel2 != null && (nextLiveData = addCompilationViewModel2.h) != null) {
                    nextLiveData.setValue(Unit.INSTANCE);
                }
                if (C20841216aF.LIZ(this.LIZ.enterFrom)) {
                    CompilationCollectionListDialog compilationCollectionListDialog = this.LIZ;
                    Aweme aweme = compilationCollectionListDialog.aweme;
                    if (aweme != null) {
                        compilationCollectionListDialog.addOrMoveMix(aweme, mix);
                    }
                } else {
                    Context context = this.LIZ.getContext();
                    if (context != null) {
                        DuxToast.showText(context, "加入合集成功");
                    }
                }
            }
            this.LIZ.dismissAllowingStateLoss();
        }
    };

    @JvmStatic
    public static final CompilationCollectionListDialog show(FragmentManager fragmentManager, String str, Aweme aweme, Map<String, String> map) {
        Companion.getClass();
        return C20842216aP.LIZ(fragmentManager, str, aweme, map);
    }

    private final void initFragment() {
        showListFragment();
    }

    private final boolean enableCreateCompilationInPublish() {
        if (C3116012p.LIZ && !Intrinsics.areEqual("long_press_panel", this.enterFrom) && !Intrinsics.areEqual("drawer_panel", this.enterFrom)) {
            return true;
        }
        return false;
    }

    private final void initViewModel() {
        AddCompilationViewModel addCompilationViewModel;
        C1700060uET c1700060uET;
        FragmentActivity activity = getActivity();
        MixStruct mixInfo = null;
        if (activity != null) {
            addCompilationViewModel = (AddCompilationViewModel) ViewModelProviders.of(activity).get(AddCompilationViewModel.class);
        } else {
            addCompilationViewModel = null;
        }
        this.addCompilationViewModel = addCompilationViewModel;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            c1700060uET = (C1700060uET) ViewModelProviders.of(activity2).get(C1700060uET.class);
        } else {
            c1700060uET = null;
        }
        this.feedBottomBarVM = c1700060uET;
        AddCompilationViewModel addCompilationViewModel2 = this.addCompilationViewModel;
        if (addCompilationViewModel2 != null) {
            Aweme aweme = this.aweme;
            if (aweme != null) {
                mixInfo = aweme.getMixInfo();
            }
            addCompilationViewModel2.e = mixInfo;
        }
    }

    private final void showListFragment() {
        CollectionListFragment collectionListFragment;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("collection_list_fragment");
        if (!(fragmentFindFragmentByTag instanceof CollectionListFragment) || (collectionListFragment = (CollectionListFragment) fragmentFindFragmentByTag) == null) {
            C20842316aQ listener = this.listener;
            String str = this.enterFrom;
            Aweme aweme = this.aweme;
            Intrinsics.checkNotNullParameter(listener, "listener");
            collectionListFragment = new CollectionListFragment();
            collectionListFragment.d = listener;
            collectionListFragment.c = str;
            collectionListFragment.h = aweme;
            collectionListFragment.j = false;
            collectionListFragment.setArguments(new Bundle());
        }
        this.collectionListFragment = collectionListFragment;
        showOrReplaceFragment(collectionListFragment, "collection_list_fragment");
    }

    public final void clickCreateCompilationBtn() {
        boolean z;
        String aid;
        String strLIZ;
        String strLIZ2;
        String str;
        String strLIZ3;
        String strLIZ4;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        Context context = getContext();
        if (context != null) {
            String str2 = this.enterFrom;
            if (str2 != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJ(str2, mapEmptyMap, true);
            }
            AddCompilationViewModel addCompilationViewModel = this.addCompilationViewModel;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() != 0) {
                z = false;
            } else {
                z = true;
            }
            String strLJI = C10Z3.LIZ().LJI();
            if (strLJI != null && strLJI.length() > 0 && 1 != 0 && strLJI != null) {
                Aweme aweme = this.aweme;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                String strLIZ5 = AnonymousClass0958.LIZ(strLJI, "group_id", aid);
                if (strLIZ5 != null && (strLIZ = AnonymousClass0958.LIZ(strLIZ5, "user_id", AccountProxyService.userService().getCurUserId())) != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "enter_from", this.enterFrom)) != null) {
                    if (z) {
                        str = "default";
                    } else {
                        str = "click_create_btn";
                    }
                    String strLIZ6 = AnonymousClass0958.LIZ(strLIZ2, "enter_method", str);
                    if (strLIZ6 != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ6, "create_source", "4")) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "create_type", "build")) != null) {
                        SmartRouter.buildRoute(context, strLIZ4).open();
                    }
                }
            }
        }
        dismissAllowingStateLoss();
    }

    public final void onBottomBarClick() {
        boolean z;
        String strLIZ;
        String strLIZ2;
        String str;
        String strLIZ3;
        String strLIZ4;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        Context context = getContext();
        if (context != null) {
            String str2 = this.enterFrom;
            if (str2 != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJ(str2, mapEmptyMap, true);
            }
            AddCompilationViewModel addCompilationViewModel = this.addCompilationViewModel;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() != 0) {
                z = false;
            } else {
                z = true;
            }
            String strLIZ5 = C10Z3.LIZ().LIZ();
            if (strLIZ5 != null && strLIZ5.length() > 0) {
                String aid = null;
                if (1 != 0 && strLIZ5 != null) {
                    Aweme aweme = this.aweme;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    String strLIZ6 = AnonymousClass0958.LIZ(strLIZ5, "group_id", aid);
                    if (strLIZ6 != null && (strLIZ = AnonymousClass0958.LIZ(strLIZ6, "user_id", AccountProxyService.userService().getCurUserId())) != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "enter_from", this.enterFrom)) != null) {
                        if (z) {
                            str = "default";
                        } else {
                            str = "click_create_btn";
                        }
                        String strLIZ7 = AnonymousClass0958.LIZ(strLIZ2, "enter_method", str);
                        if (strLIZ7 != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ7, "create_source", "8")) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "create_type", "build")) != null) {
                            SmartRouter.buildRoute(context, strLIZ4).open();
                        }
                    }
                }
            }
        }
        dismissAllowingStateLoss();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.google.android.material.bottomsheet.BottomSheetBehavior] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        FrameLayout frameLayout;
        CoordinatorLayout.LayoutParams layoutParams;
        AddCompilationViewModel addCompilationViewModel;
        NextLiveData<Boolean> nextLiveData;
        BottomSheetBehavior<View> bottomSheetBehavior;
        super.onStart();
        int i = getResources().getDisplayMetrics().heightPixels;
        Dialog dialog = getDialog();
        if (dialog != null) {
            frameLayout = (FrameLayout) dialog.findViewById(R.id.ehu);
        } else {
            frameLayout = null;
        }
        Intrinsics.checkNotNull(frameLayout);
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean zEnableCreateCompilationInPublish = enableCreateCompilationInPublish();
        int i2 = (int) (i * 0.6d);
        if (zEnableCreateCompilationInPublish) {
            BottomSheetBehavior<View> bottomSheetBehavior2 = new BottomSheetBehavior<>();
            bottomSheetBehavior2.l = true;
            bottomSheetBehavior2.setPeekHeight(i2);
            this.duxBottomSheetBehavior = bottomSheetBehavior2;
            if (layoutParams != null) {
                layoutParams.setBehavior(bottomSheetBehavior2);
            }
        } else {
            ?? From = com.google.android.material.bottomsheet.BottomSheetBehavior.from(frameLayout);
            objectRef.element = From;
            if (From != 0) {
                From.setPeekHeight(i2);
            }
        }
        frameLayout.getLayoutParams().height = i2;
        if (C20841216aF.LIZ(this.enterFrom)) {
            Aweme aweme = this.aweme;
            if (aweme != null && aweme.getMixInfo() != null) {
                LinearLayout linearLayout = this.bottomCreateMixBar;
                if (linearLayout != null) {
                    ViewExtensionsKt.makeGone(linearLayout);
                }
            } else {
                LinearLayout linearLayout2 = this.bottomCreateMixBar;
                if (linearLayout2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(linearLayout2);
                }
                FrameLayout frameLayout2 = this.collectionListContainer;
                if (frameLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.bottomMargin = C1501905na.LIZIZ(72);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams4);
                }
            }
        } else {
            LinearLayout linearLayout3 = this.bottomCreateMixBar;
            if (linearLayout3 != null) {
                ViewExtensionsKt.makeGone(linearLayout3);
            }
            FragmentActivity activity = getActivity();
            if (activity != null && (addCompilationViewModel = this.addCompilationViewModel) != null && (nextLiveData = addCompilationViewModel.i) != null) {
                C979103lS.LIZ(nextLiveData, activity, new AObjectS0S0312000_42(frameLayout, i, zEnableCreateCompilationInPublish, this, i2, objectRef, 0));
            }
        }
        if (zEnableCreateCompilationInPublish && (bottomSheetBehavior = this.duxBottomSheetBehavior) != null) {
            bottomSheetBehavior.LJFF(new C1EDE() { // from class: X.16aR
                @Override // X.C1EDE
                public final void LIZLLL(View bottomSheet, int i3) {
                    boolean z;
                    Dialog dialog2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i3 == 5 && (dialog2 = this.a.getDialog()) != null) {
                        dialog2.cancel();
                    }
                    BottomSheetBehavior<View> bottomSheetBehavior3 = this.a.duxBottomSheetBehavior;
                    if (bottomSheetBehavior3 != null) {
                        if (i3 != 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bottomSheetBehavior3.f7510m = z;
                    }
                }

                @Override // X.C1EDE
                public final void LIZJ(View bottomSheet, float f) {
                    Boolean value;
                    NextLiveData<Boolean> nextLiveData2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    AddCompilationViewModel addCompilationViewModel2 = this.a.addCompilationViewModel;
                    if (addCompilationViewModel2 != null && (nextLiveData2 = addCompilationViewModel2.i) != null) {
                        value = nextLiveData2.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                        if (f > 0.0f) {
                            RelativeLayout.LayoutParams layoutParams5 = this.a.createCompilationBtnLP;
                            if (layoutParams5 != null) {
                                int i3 = CompilationCollectionListDialog.expandedHeight - CompilationCollectionListDialog.createCompilationBtnHeight;
                                layoutParams5.topMargin = (int) (((i3 - r0) * f) + CompilationCollectionListDialog.collapsedMargin);
                            }
                        } else {
                            RelativeLayout.LayoutParams layoutParams6 = this.a.createCompilationBtnLP;
                            if (layoutParams6 != null) {
                                layoutParams6.topMargin = CompilationCollectionListDialog.collapsedMargin;
                            }
                        }
                        CompilationCollectionListDialog compilationCollectionListDialog = this.a;
                        DuxButton duxButton = compilationCollectionListDialog.createCompilationBtn;
                        if (duxButton != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton, compilationCollectionListDialog.createCompilationBtnLP);
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1206f5);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        boolean z = CollectionListViewHolder.n;
        CollectionListViewHolder.n = false;
    }

    private final void initViews(View view) {
        if (C20841216aF.LIZ(this.enterFrom)) {
            this.collectionListContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5p);
            this.bottomCreateMixBar = linearLayout;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 3163));
            }
            String str = this.enterFrom;
            if (str != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJI(str, mapEmptyMap, true);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (enableCreateCompilationInPublish()) {
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16aT
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    CompilationCollectionListDialog compilationCollectionListDialog = this.a;
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    compilationCollectionListDialog.initCreateCompilationBtn((BottomSheetDialog) dialogInterface);
                }
            });
            return dialogOnCreateDialog;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16aS
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                View view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                CollectionListFragment collectionListFragment = this.a.collectionListFragment;
                if (collectionListFragment != null && (view = collectionListFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6x)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = 0;
                        marginLayoutParams2 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
                }
            }
        });
        return dialogOnCreateDialog;
    }

    public final void initCreateCompilationBtn(BottomSheetDialog bottomSheetDialog) {
        View viewFindViewById;
        CollectionListFragment collectionListFragment;
        View view;
        DuxButton duxButton;
        ViewGroup.LayoutParams layoutParams;
        int peekHeight;
        if (bottomSheetDialog != null && (viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu)) != null && (collectionListFragment = this.collectionListFragment) != null && (view = collectionListFragment.getView()) != null && (duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cgw)) != null) {
            this.createCompilationBtn = duxButton;
            C094Z.LIZLLL(duxButton, 15.0f, 1.15f, 1.3f);
            DuxButton duxButton2 = this.createCompilationBtn;
            int height = 0;
            if (duxButton2 != null) {
                duxButton2.setVisibility(0);
            }
            DuxButton duxButton3 = this.createCompilationBtn;
            if (duxButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS40S0100000_2(this, 3162));
            }
            DuxButton duxButton4 = this.createCompilationBtn;
            RelativeLayout.LayoutParams layoutParams2 = null;
            if (duxButton4 != null) {
                layoutParams = duxButton4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            }
            this.createCompilationBtnLP = layoutParams2;
            if (layoutParams2 != null) {
                height = layoutParams2.height;
            } else {
                DuxButton duxButton5 = this.createCompilationBtn;
                if (duxButton5 != null) {
                    height = duxButton5.getHeight();
                }
            }
            createCompilationBtnHeight = height + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            expandedHeight = viewFindViewById.getLayoutParams().height;
            if (enableCreateCompilationInPublish()) {
                BottomSheetBehavior<View> bottomSheetBehavior = this.duxBottomSheetBehavior;
                if (bottomSheetBehavior != null) {
                    if (bottomSheetBehavior.f) {
                        peekHeight = -1;
                    } else {
                        peekHeight = bottomSheetBehavior.e;
                    }
                } else {
                    AhaUtil.Companion.getClass();
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById.getContext(), "getContext(...)");
                    peekHeight = (int) (C553640Lgl.LIZ(r1) * 0.6d);
                }
            } else {
                peekHeight = com.google.android.material.bottomsheet.BottomSheetBehavior.from(viewFindViewById).getPeekHeight();
            }
            int i = peekHeight - createCompilationBtnHeight;
            collapsedMargin = i;
            RelativeLayout.LayoutParams layoutParams3 = this.createCompilationBtnLP;
            if (layoutParams3 != null) {
                layoutParams3.topMargin = i;
            }
            DuxButton duxButton6 = this.createCompilationBtn;
            if (duxButton6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton6, layoutParams3);
            }
            String str = this.enterFrom;
            if (str != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJI(str, mapEmptyMap, true);
            }
        }
    }

    private final void hideFragment(FragmentTransaction fragmentTransaction, Fragment fragment) {
        if (fragment != null) {
            fragmentTransaction.hide(fragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        initFragment();
        initViews(view);
    }

    private final void showOrReplaceFragment(Fragment fragment, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (Intrinsics.areEqual(str, "collection_list_fragment")) {
            if (fragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, str);
            }
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public final void addOrMoveMix(Aweme aweme, MixStruct mixStruct) {
        User curUser;
        Integer numValueOf;
        String aid = aweme.getAid();
        String str = mixStruct.mixId;
        if (aid != null && str != null && (curUser = AccountProxyService.userService().getCurUser()) != null && (numValueOf = Integer.valueOf(curUser.getMixCount())) != null && numValueOf.intValue() > 0) {
            String str2 = "";
            if (aweme.getMixInfo() == null) {
                AddCompilationViewModel addCompilationViewModel = this.addCompilationViewModel;
                if (addCompilationViewModel != null) {
                    C1700060uET c1700060uET = this.feedBottomBarVM;
                    String str3 = this.enterFrom;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    addCompilationViewModel.Yk1(c1700060uET, aweme, aid, str, 0, str2);
                    return;
                }
                return;
            }
            AddCompilationViewModel addCompilationViewModel2 = this.addCompilationViewModel;
            if (addCompilationViewModel2 == null) {
                return;
            }
            C1700060uET c1700060uET2 = this.feedBottomBarVM;
            String str4 = this.enterFrom;
            if (str4 != null) {
                str2 = str4;
            }
            addCompilationViewModel2.Yk1(c1700060uET2, aweme, aid, str, 1, str2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a0e, viewGroup, false);
    }
}
