package com.ss.android.ugc.aweme.teen.detailfeed.hotspot.list;

import X.C1254790ieI;
import X.C1298460jmj;
import X.C1311970k8W;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C305130Bqu;
import X.C305150Bqw;
import X.C305200Br1;
import X.InterfaceC305140Bqv;
import X.InterfaceC305170Bqy;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeenHotSpotListDialog extends BottomSheetDialog {
    public Activity activity;
    public BottomSheetBehavior<FrameLayout> behavior;
    public List<TeenHotSpot> dataList;
    public int dialogHeight;
    public final InterfaceC305140Bqv dialogInterface;
    public final boolean firstShow;
    public C305130Bqu hotSpotListDependency;
    public long lastShowTimestamp;
    public boolean listCanScroll;
    public TeenHotSpot playingHotSpot;

    public final boolean getFirstShow() {
        return this.firstShow;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("hotspot_panel_show");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() throws Resources.NotFoundException {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        setPeekHeight();
        if (!this.firstShow) {
            scrollToPlayingIndex();
        }
    }

    private final void initData() {
        this.dataList = CollectionsKt___CollectionsKt.toList(this.dialogInterface.PK());
        this.playingHotSpot = this.dialogInterface.v2();
    }

    private final void setPeekHeight() {
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        this.behavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setPeekHeight(this.dialogHeight);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.dialogInterface.onDialogShow();
    }

    private final void mobPageShow() {
        this.lastShowTimestamp = SystemClock.elapsedRealtime();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("topic_cnt", this.dataList.size());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("teen_trending_list_show", mapBuilder);
    }

    private final void initView() {
        final C305150Bqw c305150Bqw = new C305150Bqw();
        C305130Bqu c305130Bqu = this.hotSpotListDependency;
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = c305150Bqw.LIZ;
        Intrinsics.checkNotNull(c305130Bqu, "null cannot be cast to non-null type kotlin.Any");
        concurrentHashMap.put(InterfaceC305170Bqy.class, c305130Bqu);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this.activity);
        wrapLinearLayoutManager.setOrientation(1);
        ((RecyclerView) findViewById(R.id.rou)).setLayoutManager(wrapLinearLayoutManager);
        final List<TeenHotSpot> list = this.dataList;
        final boolean z = this.listCanScroll;
        ((RecyclerView) findViewById(R.id.rou)).setAdapter(new RecyclerView.Adapter<C305200Br1>(c305150Bqw, list, z) { // from class: X.0Bqz
            public final C305150Bqw a;
            public final List<TeenHotSpot> b;
            public final boolean c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                if (this.c) {
                    return this.b.size() + 1;
                }
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i < this.b.size()) {
                    return 1;
                }
                return 2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == 1) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d364e, parent, false);
                    C305150Bqw c305150Bqw2 = this.a;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C305190Br0(c305150Bqw2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d364d, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C305200Br1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0Br2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                TeenHotSpot teenHotSpotV2;
                C305200Br1 holder = (C305200Br1) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (i < this.b.size()) {
                    C305190Br0 c305190Br0 = (C305190Br0) holder;
                    TeenHotSpot hotSpot = this.b.get(i);
                    c305190Br0.getClass();
                    Intrinsics.checkNotNullParameter(hotSpot, "hotSpot");
                    c305190Br0.b = hotSpot;
                    C305150Bqw c305150Bqw2 = c305190Br0.a;
                    c305150Bqw2.getClass();
                    Object obj = c305150Bqw2.LIZ.get(InterfaceC305170Bqy.class);
                    String hotId = null;
                    if (obj == null) {
                        obj = null;
                    }
                    InterfaceC305170Bqy interfaceC305170Bqy = (InterfaceC305170Bqy) obj;
                    if (interfaceC305170Bqy != null) {
                        teenHotSpotV2 = interfaceC305170Bqy.v2();
                    } else {
                        teenHotSpotV2 = null;
                    }
                    String hotId2 = hotSpot.getHotId();
                    if (teenHotSpotV2 != null) {
                        hotId = teenHotSpotV2.getHotId();
                    }
                    if (TextUtils.equals(hotId2, hotId)) {
                        c305190Br0.itemView.setBackgroundResource(R.color.__res_0x7f061b2a);
                    } else {
                        c305190Br0.itemView.setBackgroundColor(0);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(hotSpot.getCoverUrlModel()));
                    lightenImageRequestBuilderLoad.callerId("TeenHotSpotListVH");
                    lightenImageRequestBuilderLoad.into(c305190Br0.c);
                    lightenImageRequestBuilderLoad.display();
                    c305190Br0.d.setText(hotSpot.getTitle());
                    String strLIZ = C874400YBv.LIZ(hotSpot.getWatchCount());
                    DmtTextView dmtTextView = c305190Br0.e;
                    if (dmtTextView != null) {
                        dmtTextView.setText(c305190Br0.itemView.getContext().getString(R.string.__res_0x7f118897, strLIZ));
                    }
                    C305190Br0.h2(hotSpot, "teen_trending_topic_show");
                }
            }

            {
                Intrinsics.checkNotNullParameter(c305150Bqw, "dependencyCenter");
                Intrinsics.checkNotNullParameter(list, "dataList");
                this.a = c305150Bqw;
                this.b = list;
                this.c = z;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.close), new ACListenerS40S0100000_2(this, 4123));
    }

    private final void initWindow() {
        this.dialogHeight = getDialogHeight(this.dataList.size());
        if (!this.listCanScroll) {
            findViewById(R.id.b3q).setVisibility(8);
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, this.dialogHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            setCanceledOnTouchOutside(true);
        }
    }

    private final void scrollToPlayingIndex() throws Resources.NotFoundException {
        if (!this.listCanScroll) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (Object obj : this.dataList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String hotId = ((TeenHotSpot) obj).getHotId();
            TeenHotSpot teenHotSpot = this.playingHotSpot;
            if (teenHotSpot == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playingHotSpot");
                teenHotSpot = null;
            }
            if (TextUtils.equals(hotId, teenHotSpot.getHotId())) {
                i = i2;
            }
            i2 = i3;
        }
        if (i == 0) {
            return;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a9d);
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) findViewById(R.id.rou)).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, dimensionPixelSize);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d363c);
        initData();
        initWindow();
        initView();
        mobPageShow();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LIZ("hotspot_panel_show");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_hotspot_list_TeenHotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    private final int getDialogHeight(int i) throws Resources.NotFoundException {
        int screenHeight = (int) (UIUtils.getScreenHeight(getContext()) * 0.75d);
        int navigationBarHeight = ScreenUtils.getNavigationBarHeight(getContext());
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a9d);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a9c);
        if ((screenHeight - dimensionPixelSize2) / dimensionPixelSize < i) {
            this.listCanScroll = true;
            return screenHeight + navigationBarHeight;
        }
        return (i * dimensionPixelSize) + dimensionPixelSize2 + navigationBarHeight;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Bqu] */
    public TeenHotSpotListDialog(Activity activity, InterfaceC305140Bqv dialogInterface, boolean z) {
        super(activity, R.style.__res_0x7f120b36);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        this.activity = activity;
        this.dialogInterface = dialogInterface;
        this.firstShow = z;
        this.dataList = CollectionsKt__CollectionsKt.emptyList();
        this.hotSpotListDependency = new InterfaceC305170Bqy() { // from class: X.0Bqu
            @Override // X.InterfaceC305170Bqy
            public final TeenHotSpot v2() {
                TeenHotSpot teenHotSpot = this.LIZ.playingHotSpot;
                if (teenHotSpot == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playingHotSpot");
                    return null;
                }
                return teenHotSpot;
            }

            @Override // X.InterfaceC305170Bqy
            public final void LIZ(TeenHotSpot hotSpot) {
                Intrinsics.checkNotNullParameter(hotSpot, "hotSpot");
                this.LIZ.dialogInterface.oi(hotSpot);
                this.LIZ.dismiss();
            }
        };
    }
}
