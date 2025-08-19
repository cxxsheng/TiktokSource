package com.ss.android.ugc.aweme.hotspot.list;

import X.C1254790ieI;
import X.C1313860kBZ;
import X.C1319950kLO;
import X.C14HE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C920003bv;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class BaseHotSpotListDialog extends BottomSheetDialog {
    public static final C1313860kBZ Companion = new Object() { // from class: X.0kBZ
    };
    public final int dialogContextType;
    public final C1319950kLO hotSpotListAdapter;
    public RecyclerView listView;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public View rootView;
    public float slide;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d15e0;
    }

    /* renamed from: switch, reason: not valid java name */
    public void mo852switch(HotSearchItem item, String visibleId) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(visibleId, "visibleId");
    }

    public final int getDialogContextType() {
        return this.dialogContextType;
    }

    public final C1319950kLO getHotSpotListAdapter() {
        return this.hotSpotListAdapter;
    }

    public final BottomSheetBehavior<FrameLayout> getMBehavior() {
        return this.mBehavior;
    }

    public final float getSlide() {
        return this.slide;
    }

    public final RecyclerView getListView() {
        RecyclerView recyclerView = this.listView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listView");
        return null;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final double calculateDialogHeight() {
        double d;
        double d2;
        int screenHeight = UIUtils.getScreenHeight(getContext());
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            d = screenHeight;
            d2 = 0.843d;
        } else {
            d = screenHeight;
            d2 = 0.835d;
        }
        return d * d2;
    }

    public int getDialogHeight() {
        return UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
    }

    public void init() {
        int dialogHeight = getDialogHeight();
        Window window = getWindow();
        if (window != null) {
            if (dialogHeight == 0) {
                dialogHeight = -1;
            }
            window.setLayout(-1, dialogHeight);
            window.setGravity(80);
            Window window2 = getWindow();
            Intrinsics.checkNotNull(window2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.gravity = 80;
            Window window3 = getWindow();
            Intrinsics.checkNotNull(window3);
            window3.setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
    }

    public void initView() {
        View viewFindViewById = findViewById(R.id.comment_layout);
        Intrinsics.checkNotNull(viewFindViewById);
        setRootView(viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.rou);
        Intrinsics.checkNotNull(viewFindViewById2);
        setListView((RecyclerView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.back_btn);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 2337));
        }
        getListView().setLayoutManager(new WrapLinearLayoutManager(getContext(), 1));
        getListView().setAdapter(this.hotSpotListAdapter);
        C1319950kLO c1319950kLO = this.hotSpotListAdapter;
        RecyclerView.LayoutManager layoutManager = getListView().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        c1319950kLO.getClass();
        Intrinsics.checkNotNullParameter(layoutManager, "<set-?>");
        getListView().setEdgeEffectFactory(new RecyclerView.EdgeEffectFactory() { // from class: X.0kBa
            @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
            public final EdgeEffect createEdgeEffect(RecyclerView view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                EdgeEffect edgeEffect = new EdgeEffect(view.getContext());
                edgeEffect.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getRootView().getResources(), R.color.__res_0x7f060133));
                return edgeEffect;
            }
        });
        if (this.dialogContextType != 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ku__res_0x7f0a49c1);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = getRootView().getLayoutParams();
            layoutParams2.height = (int) calculateDialogHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getRootView(), layoutParams2);
        }
        TimonTransmit.android_view_View_post(getRootView(), new Runnable() { // from class: X.0kBW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById4 = this.a.findViewById(R.id.ehu);
                Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
                final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById4);
                this.a.setMBehavior(bottomSheetBehaviorFrom);
                bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById4.getHeight());
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                final BaseHotSpotListDialog baseHotSpotListDialog = this.a;
                bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0kBX
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View p0, float f) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        baseHotSpotListDialog.setSlide(f);
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View p0, int i) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        if (i == 2) {
                            if (baseHotSpotListDialog.getSlide() > -0.2f) {
                                bottomSheetBehaviorFrom.setState(3);
                            } else {
                                baseHotSpotListDialog.dismiss();
                            }
                        }
                    }
                });
            }
        });
    }

    public final void setMBehavior(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    public final void setSlide(float f) {
        this.slide = f;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setListView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.listView = recyclerView;
    }

    public final void setRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        initView();
        init();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_BaseHotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHotSpotListDialog(Context context, int i) {
        super(context, R.style.__res_0x7f12091a);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dialogContextType = i;
        this.hotSpotListAdapter = new C1319950kLO(this);
    }

    public final void scrollTo(String str, String str2, final boolean z) {
        String str3;
        CopyOnWriteArrayList<HotSearchItem> relatedWords;
        Iterator<? extends HotSearchItem> it = this.hotSpotListAdapter.b.iterator();
        int i = 0;
        final int i2 = 0;
        while (true) {
            int i3 = -1;
            if (it.hasNext()) {
                String word = it.next().getWord();
                if (TextUtils.isEmpty(str2)) {
                    str3 = str;
                } else {
                    str3 = str2;
                }
                if (TextUtils.equals(word, str3)) {
                    if (i2 >= 0) {
                        this.hotSpotListAdapter.b.get(i2).setShowRelatedWords(true);
                        final Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = (int) UIUtils.dip2Px(getContext(), 180.0f);
                        if (!TextUtils.isEmpty(str2) && (relatedWords = this.hotSpotListAdapter.b.get(i2).getRelatedWords()) != null) {
                            Iterator<HotSearchItem> it2 = relatedWords.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                if (TextUtils.equals(it2.next().getWord(), str)) {
                                    i3 = i;
                                    break;
                                }
                                i++;
                            }
                            Integer numValueOf = Integer.valueOf(i3);
                            if (numValueOf != null && numValueOf.intValue() > 2) {
                                intRef.element -= (numValueOf.intValue() - 1) * ((int) UIUtils.dip2Px(getContext(), 75.0f));
                            }
                        }
                        Task.call(new Callable() { // from class: X.0kBV
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                RecyclerView listView = this.a.getListView();
                                final BaseHotSpotListDialog baseHotSpotListDialog = this.a;
                                final int i4 = i2;
                                final Ref.IntRef intRef2 = intRef;
                                TimonTransmit.android_view_View_post(listView, new Runnable() { // from class: X.0kBY
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        RecyclerView.LayoutManager layoutManager = baseHotSpotListDialog.getListView().getLayoutManager();
                                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i4, intRef2.element);
                                    }
                                });
                                if (z) {
                                    this.a.getHotSpotListAdapter().notifyDataSetChanged();
                                }
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public static /* synthetic */ void switch$default(BaseHotSpotListDialog baseHotSpotListDialog, HotSearchItem hotSearchItem, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "";
            }
            baseHotSpotListDialog.mo852switch(hotSearchItem, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switch");
    }

    public static /* synthetic */ void scrollTo$default(BaseHotSpotListDialog baseHotSpotListDialog, String str, String str2, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            baseHotSpotListDialog.scrollTo(str, str2, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollTo");
    }
}
