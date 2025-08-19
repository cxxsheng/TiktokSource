package com.ss.android.ugc.aweme.commercialize.anchor;

import X.AbstractC20837916Zi;
import X.C1018120cUZ;
import X.C1254790ieI;
import X.C16ZU;
import X.C1865307Ce;
import X.C20834716Yc;
import X.C20837616Zf;
import X.C20838516Zo;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS75S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorDotAck;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPanel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.GameInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class AnchorPanel extends BottomSheetDialog {
    public static final C20838516Zo Companion = new Object() { // from class: X.16Zo
    };
    public C1018120cUZ adapter;
    public final List<AbstractC20837916Zi> anchorList;
    public AnchorListTip anchorListTip;
    public View closeView;
    public boolean couponShowHasCheck;
    public View detailView;
    public final LifecycleOwner lifecycleOwner;
    public final Lazy publishAnchorExtensionMobService$delegate;
    public RecyclerView recyclerView;
    public View rootView;
    public DuxTips tipContain;

    private final IPublishAnchorExtensionMobService getPublishAnchorExtensionMobService() {
        return (IPublishAnchorExtensionMobService) this.publishAnchorExtensionMobService$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16Za
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AnchorPanel anchorPanel = this.a;
                Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                anchorPanel.refreshPeekHeight((BottomSheetDialog) dialogInterface);
                this.a.mobShow();
            }
        });
        INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1018120cUZ c1018120cUZ = this.adapter;
        if (c1018120cUZ != null) {
            c1018120cUZ.notifyDataSetChanged();
        }
    }

    public final C16ZU tryGetExtraAnchor() {
        AbstractC20837916Zi abstractC20837916Zi = (AbstractC20837916Zi) CollectionsKt___CollectionsKt.firstOrNull((List) this.anchorList);
        if (abstractC20837916Zi == null || !(abstractC20837916Zi instanceof C16ZU)) {
            abstractC20837916Zi = null;
        }
        if (!(abstractC20837916Zi instanceof C16ZU)) {
            return null;
        }
        return (C16ZU) abstractC20837916Zi;
    }

    public final void tryRemoveExtraAnchor() {
        if (CollectionsKt___CollectionsKt.firstOrNull((List) this.anchorList) instanceof C16ZU) {
            this.anchorList.remove(0);
            C1018120cUZ c1018120cUZ = this.adapter;
            if (c1018120cUZ != null) {
                c1018120cUZ.notifyDataSetChanged();
            }
        }
    }

    public final void mobQuit() {
        AnchorPublishStruct anchorPublishStruct;
        ExtensionMisc extensionMisc;
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService;
        C20837616Zf c20837616Zf = (C20837616Zf) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.anchorList), AFLambdaS401S0000000_42.get$arr$(30)), AFLambdaS401S0000000_42.get$arr$(31)));
        if (c20837616Zf != null && (anchorPublishStruct = c20837616Zf.LIZ) != null && (extensionMisc = anchorPublishStruct.LJIIL) != null && (publishAnchorExtensionMobService = getPublishAnchorExtensionMobService()) != null) {
            publishAnchorExtensionMobService.mobQuitAnchorList(extensionMisc);
        }
    }

    private final void logPanelShowWithCoupon() {
        User curUser;
        if (this.couponShowHasCheck) {
            return;
        }
        this.couponShowHasCheck = true;
        Iterator<T> it = this.anchorList.iterator();
        while (true) {
            String eRoleKey = null;
            if (it.hasNext()) {
                Object next = it.next();
                AbstractC20837916Zi abstractC20837916Zi = (AbstractC20837916Zi) next;
                if ((abstractC20837916Zi instanceof C20837616Zf) && ((C20837616Zf) abstractC20837916Zi).LIZ.getType() == AnchorBusinessType.COUPON.getTYPE()) {
                    if (next == null || (curUser = AccountProxyService.userService().getCurUser()) == null) {
                        return;
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "publish_video");
                    EnterpriseUserInfo enterpriseUserInfo = curUser.getEnterpriseUserInfo();
                    if (enterpriseUserInfo != null) {
                        eRoleKey = enterpriseUserInfo.getERoleKey();
                    }
                    eventMapBuilder.appendParam("identity", eRoleKey);
                    eventMapBuilder.appendParam("is_star", 1 ^ (C20834716Yc.LIZ() ? 1 : 0));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_anchors_with_company_coupon", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.AnchorPanel", "com.ss.android.ugc.aweme.commercialize.anchor.AnchorPanel", "logPanelShowWithCoupon", "()V", "0");
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void refreshListHeight() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (this.anchorList.size() > 7) {
                marginLayoutParams.height = (int) UIUtils.dip2Px(getContext(), 422.0f);
            } else if (this.anchorList.size() <= 4) {
                marginLayoutParams.height = (int) UIUtils.dip2Px(getContext(), 250.0f);
                recyclerView.setPadding(0, 0, 0, 0);
            } else {
                marginLayoutParams.height = -2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Object next;
        super.dismiss();
        if (AnchorDotAck.LIZIZ()) {
            Iterator it = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.anchorList), AFLambdaS401S0000000_42.get$arr$(28)), AFLambdaS401S0000000_42.get$arr$(29)).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C20837616Zf) next).LIZ.getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20837616Zf c20837616Zf = (C20837616Zf) next;
            if (c20837616Zf != null) {
                Keva keva = AnchorDotAck.LIZ;
                int type = c20837616Zf.LIZ.getType();
                String strLIZLLL = c20837616Zf.LIZ.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                AnchorDotAck.LIZ(type, strLIZLLL);
            }
        }
    }

    private final void refreshTipsShow() {
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        AnchorListTip anchorListTip;
        ViewGroup.LayoutParams layoutParams = null;
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen() && ((anchorListTip = this.anchorListTip) == null || !Intrinsics.areEqual(anchorListTip.LIZJ(), Boolean.TRUE))) {
            View view = this.detailView;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.detailView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1658));
            }
            DuxTips duxTips = this.tipContain;
            if (duxTips != null) {
                duxTips.setVisibility(8);
                return;
            }
            return;
        }
        DuxTips duxTips2 = this.tipContain;
        if (duxTips2 != null) {
            duxTips2.setVisibility(0);
        }
        DuxTips duxTips3 = this.tipContain;
        if (duxTips3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTips3, new ACListenerS40S0100000_2(this, 1659));
        }
        AnchorListTip anchorListTip2 = this.anchorListTip;
        if (anchorListTip2 != null) {
            strLIZIZ = anchorListTip2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            DuxTips duxTips4 = this.tipContain;
            if (duxTips4 != null) {
                duxTips4.D1(R.drawable.__res_0x7f082601, null);
            }
            DuxTips duxTips5 = this.tipContain;
            if (duxTips5 != null) {
                AnchorListTip anchorListTip3 = this.anchorListTip;
                if (anchorListTip3 != null) {
                    strLIZIZ3 = anchorListTip3.LIZIZ();
                } else {
                    strLIZIZ3 = null;
                }
                duxTips5.setTipsText(strLIZIZ3);
            }
            DuxTips duxTips6 = this.tipContain;
            if (duxTips6 != null) {
                AnchorListTip anchorListTip4 = this.anchorListTip;
                if (anchorListTip4 != null) {
                    strLIZIZ2 = anchorListTip4.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                duxTips6.setContentDescription(strLIZIZ2);
            }
        }
        if (this.rootView instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.root);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(R.id.anb, 3, R.id._0kz_res_0x7f0aad1f, 4);
            constraintSet.applyTo(constraintLayout);
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams);
            }
        }
        View view3 = this.detailView;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    public final void mobShow() {
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService;
        IPublishAnchorExtensionMobService publishAnchorExtensionMobService2;
        ArrayList arrayList = new ArrayList();
        for (AnchorPublishStruct anchorPublishStruct : SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.anchorList), AFLambdaS401S0000000_42.get$arr$(32)), AFLambdaS401S0000000_42.get$arr$(33))) {
            ExtensionMisc extensionMisc = anchorPublishStruct.LJIIL;
            if (extensionMisc != null && (publishAnchorExtensionMobService2 = getPublishAnchorExtensionMobService()) != null) {
                IPublishAnchorExtensionMobService.DefaultImpls.mobShowSingleAnchorEntrance$default(publishAnchorExtensionMobService2, extensionMisc, Integer.valueOf(anchorPublishStruct.getType()), "label_page", null, 8, null);
            }
            arrayList.add(Integer.valueOf(anchorPublishStruct.getType()));
        }
        for (C16ZU c16zu : SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.anchorList), AFLambdaS387S0000000_29.get$arr$(67)), AFLambdaS401S0000000_42.get$arr$(34))) {
            ExtensionMisc extensionMisc2 = c16zu.LIZJ;
            if (extensionMisc2 != null && (publishAnchorExtensionMobService = getPublishAnchorExtensionMobService()) != null) {
                publishAnchorExtensionMobService.mobShowSingleAnchorEntrance(extensionMisc2, Integer.valueOf(c16zu.LIZ.getBusinessType()), "label_page", c16zu.LIZ.getId());
            }
            arrayList.add(Integer.valueOf(c16zu.LIZ.getBusinessType()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor panel show: ");
        sb.append(arrayList);
        ALog.d("AnchorPanel", StringBuilderCache.release(sb));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public final void refreshPeekHeight(BottomSheetDialog bottomSheetDialog) {
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public final void tryAddExtraAnchor(C16ZU item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.firstOrNull((List) this.anchorList) instanceof C16ZU) {
            this.anchorList.remove(0);
            this.anchorList.add(0, item);
            return;
        }
        this.anchorList.add(0, item);
        C1018120cUZ c1018120cUZ = this.adapter;
        if (c1018120cUZ != null) {
            c1018120cUZ.notifyDataSetChanged();
        }
    }

    public final void tryUpdateExtraAnchor(C16ZU item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.firstOrNull((List) this.anchorList) instanceof C16ZU) {
            this.anchorList.remove(0);
            this.anchorList.add(0, item);
            C1018120cUZ c1018120cUZ = this.adapter;
            if (c1018120cUZ != null) {
                c1018120cUZ.notifyDataSetChanged();
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_anchor_AnchorPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0cUZ, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1eea);
        this.closeView = findViewById(R.id.mra);
        this.detailView = findViewById(R.id.lka);
        this.recyclerView = (RecyclerView) findViewById(R.id.anb);
        this.rootView = findViewById(R.id.root);
        this.tipContain = (DuxTips) findViewById(R.id._0kz_res_0x7f0aad1f);
        refreshListHeight();
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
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
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        final LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        final List<AbstractC20837916Zi> list = this.anchorList;
        ?? r2 = new RecyclerView.Adapter<RecyclerView.ViewHolder>(lifecycleOwner, list) { // from class: X.0cUZ
            public final List<AbstractC20837916Zi> a;
            public final C1018110cUY<List<AbstractC20837916Zi>> b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i < this.a.size()) {
                    return this.b.LIZLLL(i, this.a);
                }
                return super.getItemViewType(i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onAttachedToRecyclerView(RecyclerView recyclerView2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onAttachedToRecyclerView(recyclerView2);
                C1018110cUY<List<AbstractC20837916Zi>> c1018110cUY = this.b;
                if (c1018110cUY.LIZ != null) {
                    for (int i = 0; i < c1018110cUY.LIZ.size(); i++) {
                        if (c1018110cUY.LIZ.valueAt(i) != null) {
                            c1018110cUY.LIZ.valueAt(i).getClass();
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onDetachedFromRecyclerView(RecyclerView recyclerView2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onDetachedFromRecyclerView(recyclerView2);
                C1018110cUY<List<AbstractC20837916Zi>> c1018110cUY = this.b;
                if (c1018110cUY.LIZ != null) {
                    for (int i = 0; i < c1018110cUY.LIZ.size(); i++) {
                        if (c1018110cUY.LIZ.valueAt(i) != null) {
                            c1018110cUY.LIZ.valueAt(i).getClass();
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.b.LJ(i, holder, this.a, C1018110cUY.LIZIZ);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                RecyclerView.ViewHolder viewHolderLJFF = this.b.LJFF(parent, i);
                Intrinsics.checkNotNullExpressionValue(viewHolderLJFF, "onCreateViewHolder(...)");
                return viewHolderLJFF;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(list, "data");
                this.a = list;
                C1018110cUY<List<AbstractC20837916Zi>> c1018110cUY = new C1018110cUY<>();
                this.b = c1018110cUY;
                c1018110cUY.LIZIZ(new AbstractC1018040cUR<List<? extends AbstractC20837916Zi>>(lifecycleOwner) { // from class: X.0lTq
                    public final LifecycleOwner LIZ;

                    {
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        this.LIZ = lifecycleOwner;
                    }

                    @Override // X.AbstractC1018040cUR
                    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ee9, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1359020lMP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    }

                    @Override // X.AbstractC1018040cUR
                    public final boolean LIZ(int i, Object obj) {
                        List items = (List) obj;
                        Intrinsics.checkNotNullParameter(items, "items");
                        return items.get(i) instanceof C16ZU;
                    }

                    @Override // X.AbstractC1018040cUR
                    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
                        List items = (List) obj;
                        Intrinsics.checkNotNullParameter(items, "items");
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        AbstractC20837916Zi abstractC20837916Zi = (AbstractC20837916Zi) items.get(i);
                        if ((holder instanceof C1359020lMP) && (abstractC20837916Zi instanceof C16ZU)) {
                            C1359020lMP c1359020lMP = (C1359020lMP) holder;
                            C16ZU anchorItem = (C16ZU) abstractC20837916Zi;
                            c1359020lMP.getClass();
                            Intrinsics.checkNotNullParameter(anchorItem, "anchorItem");
                            AnchorTransData anchorTransData = anchorItem.LIZ;
                            RemoteImageView remoteImageView = c1359020lMP.b;
                            UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                            if (anchorIcon == null) {
                                anchorIcon = anchorItem.LIZIZ;
                            }
                            FrescoHelper.LJIIJJI(anchorIcon, remoteImageView);
                            if (TextUtils.isEmpty(anchorTransData.getAnchorTag())) {
                                ViewExtensionsKt.makeGone(c1359020lMP.c);
                                ViewExtensionsKt.makeGone(c1359020lMP.d);
                            } else {
                                ViewExtensionsKt.LJIIIIZZ(c1359020lMP.c);
                                ViewExtensionsKt.LJIIIIZZ(c1359020lMP.d);
                                c1359020lMP.c.setText(anchorTransData.getAnchorTag());
                            }
                            c1359020lMP.e.setText(anchorTransData.getTitle());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1359020lMP.itemView, new ACListenerS16S0200000_2(anchorItem, anchorTransData, 1259));
                        }
                    }
                });
                c1018110cUY.LIZIZ(new AbstractC1018040cUR<List<? extends AbstractC20837916Zi>>(lifecycleOwner) { // from class: X.16Z8
                    public final LifecycleOwner LIZ;

                    {
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        this.LIZ = lifecycleOwner;
                    }

                    @Override // X.AbstractC1018040cUR
                    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1eec, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C16ZO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                    }

                    @Override // X.AbstractC1018040cUR
                    public final boolean LIZ(int i, Object obj) {
                        List items = (List) obj;
                        Intrinsics.checkNotNullParameter(items, "items");
                        return items.get(i) instanceof C20837616Zf;
                    }

                    @Override // X.AbstractC1018040cUR
                    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
                        int i2;
                        int i3;
                        int i4;
                        List items = (List) obj;
                        Intrinsics.checkNotNullParameter(items, "items");
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        AbstractC20837916Zi abstractC20837916Zi = (AbstractC20837916Zi) items.get(i);
                        if ((holder instanceof C16ZO) && (abstractC20837916Zi instanceof C20837616Zf)) {
                            C16ZO c16zo = (C16ZO) holder;
                            C20837616Zf anchorItem = (C20837616Zf) abstractC20837916Zi;
                            c16zo.getClass();
                            Intrinsics.checkNotNullParameter(anchorItem, "anchorItem");
                            AnchorPublishStruct anchorPublishStruct = anchorItem.LIZ;
                            DmtTextView dmtTextView = c16zo.e;
                            int i5 = 8;
                            if (anchorPublishStruct.LJIIIZ()) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            dmtTextView.setVisibility(i2);
                            c16zo.e.setText(R.string.__res_0x7f11009e);
                            ImageView imageView = c16zo.h;
                            if (anchorPublishStruct.LJIIJ()) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            imageView.setVisibility(i3);
                            ImageView imageView2 = c16zo.g;
                            if (anchorPublishStruct.LJIIJ()) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            imageView2.setVisibility(i4);
                            c16zo.f.setVisibility(8);
                            c16zo.d.setText("");
                            int type = anchorPublishStruct.getType();
                            AnchorBusinessType anchorBusinessType = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR;
                            if (type == anchorBusinessType.getTYPE()) {
                                boolean zLIZIZ = AnchorDotAck.LIZIZ();
                                ImageView imageView3 = c16zo.i;
                                if (zLIZIZ) {
                                    i5 = 0;
                                }
                                imageView3.setVisibility(i5);
                                if (zLIZIZ) {
                                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                    eventMapBuilder.appendParam("enter_from", "label_panel");
                                    eventMapBuilder.appendParam("position", "add_label");
                                    eventMapBuilder.appendParam("label_business_type", anchorBusinessType.getTYPE());
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("life_publish_reddot_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/commercialize/anchor/AnchorPanelItem$NormalAnchor;)V", "0");
                                }
                                C207688168t c207688168t = new C207688168t("add_label_btn_show");
                                c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStruct, "label_panel"));
                                c207688168t.LIZJ();
                            } else if (anchorPublishStruct.getType() == AnchorBusinessType.QUESTION_ANSWER.getTYPE()) {
                                boolean z = AnchorDotAck.LIZ.getBoolean("question_show_entry_red_dot", true);
                                ImageView imageView4 = c16zo.i;
                                if (z) {
                                    i5 = 0;
                                }
                                imageView4.setVisibility(i5);
                            } else {
                                c16zo.i.setVisibility(8);
                            }
                            if (anchorPublishStruct.LJIIJ()) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
                                eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
                                eventMapBuilderNewBuilder.appendParam("position", "auto_page");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/commercialize/anchor/AnchorPanelItem$NormalAnchor;)V", "0");
                                if (anchorPublishStruct.getType() == AnchorBusinessType.GAME.getTYPE()) {
                                    GameInfo gameInfo = (GameInfo) GsonUtil.fromJson(anchorPublishStruct.LIZLLL(), GameInfo.class);
                                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder2.appendParam("params_for_special", "game_platform");
                                    eventMapBuilderNewBuilder2.appendParam("target_app_id", "2210");
                                    eventMapBuilderNewBuilder2.appendParam("game_name", anchorPublishStruct.getTitle());
                                    eventMapBuilderNewBuilder2.appendParam("game_id", gameInfo.getId());
                                    eventMapBuilderNewBuilder2.appendParam("position", "auto_page");
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_game_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/commercialize/anchor/AnchorPanelItem$NormalAnchor;)V", "0");
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16zo.g, new ACListenerS75S0100000_38(anchorPublishStruct, 40));
                            String strLJ = anchorPublishStruct.LJ();
                            if (strLJ != null) {
                                if (Intrinsics.areEqual("star_order", anchorPublishStruct.LIZJ())) {
                                    c16zo.f.setVisibility(0);
                                    c16zo.f.setText(strLJ);
                                } else {
                                    c16zo.d.setText(strLJ);
                                }
                            }
                            FrescoHelper.LJIIJJI(anchorPublishStruct.LJI(), c16zo.b);
                            c16zo.c.setText(anchorPublishStruct.getTitle());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16zo.itemView, new ACListenerS18S0200000_4(anchorItem, anchorPublishStruct, 364));
                        }
                    }
                });
            }
        };
        this.adapter = r2;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != 0) {
            recyclerView2.setAdapter(r2);
        }
        View view = this.closeView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1657));
        }
        refreshTipsShow();
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.16Zg
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.mobQuit();
            }
        });
        logPanelShowWithCoupon();
    }

    public final void updateData(List<? extends AbstractC20837916Zi> anchorList, AnchorListTip anchorListTip) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        C16ZU c16zuTryGetExtraAnchor = tryGetExtraAnchor();
        this.anchorList.clear();
        this.anchorList.addAll(anchorList);
        if (c16zuTryGetExtraAnchor != null) {
            tryAddExtraAnchor(c16zuTryGetExtraAnchor);
        }
        refreshListHeight();
        C1018120cUZ c1018120cUZ = this.adapter;
        if (c1018120cUZ != null) {
            c1018120cUZ.notifyDataSetChanged();
        }
        this.anchorListTip = anchorListTip;
        refreshTipsShow();
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.16Ze
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnchorPanel anchorPanel = this.a;
                    anchorPanel.refreshPeekHeight(anchorPanel);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPanel(Context context, LifecycleOwner lifecycleOwner, List<AbstractC20837916Zi> anchorList, AnchorListTip anchorListTip) {
        super(context, R.style.__res_0x7f120734);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        this.lifecycleOwner = lifecycleOwner;
        this.anchorList = anchorList;
        this.anchorListTip = anchorListTip;
        this.publishAnchorExtensionMobService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(90));
    }
}
