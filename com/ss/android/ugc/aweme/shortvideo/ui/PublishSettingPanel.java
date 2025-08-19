package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C05U6;
import X.C0TE1;
import X.C0TH7;
import X.C2256591DDy;
import X.C746740TAv;
import X.C747090TCe;
import X.InterfaceC2256521DDr;
import X.InterfaceC747050TCa;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.FriendsDailyEnableShowAdvanceSetting;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class PublishSettingPanel extends BottomSheetDialogFragment implements InterfaceC2256521DDr {
    public static final C0TE1 Companion = new C0TE1();
    public C747090TCe adapter;
    public ImageView backView;
    public boolean closeBeforeDialog;
    public boolean hasMobDeclareShow;
    public boolean hasPermission;
    public boolean hasSaveLocalIntent;
    public boolean isFromEditPage;
    public int lastDialogHeight;
    public PopupWindow.OnDismissListener onClickCancelListener;
    public RecyclerView recyclerView;
    public View rootView;
    public BaseShortVideoContext shortVideoContext;
    public View topBar;
    public C0TH7 videoPublishFragment;
    public List<C746740TAv> publishSettingList = new ArrayList();
    public String enterType = "direct_click";

    @JvmStatic
    public static final PublishSettingPanel show(FragmentManager fragmentManager, List<C746740TAv> list, String str, boolean z, int i, BaseShortVideoContext baseShortVideoContext, PopupWindow.OnDismissListener onDismissListener) {
        Companion.getClass();
        return C0TE1.LIZ(fragmentManager, list, str, z, i, baseShortVideoContext, onDismissListener);
    }

    public final boolean getHasMobDeclareShow() {
        return this.hasMobDeclareShow;
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return PrivacyPermissionService.LIZIZ.publishAdvancedSettingsExperimentUseNewSettingStyle();
    }

    public final void update() {
        C747090TCe c747090TCe = this.adapter;
        if (c747090TCe != null) {
            c747090TCe.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view;
        if (PrivacyPermissionService.LIZIZ.publishAdvancedSettingsExperimentUseNewSettingStyle() && (view = this.topBar) != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, null, null, false, false, false, false, false, false, 4094);
    }

    public final boolean needHideBackIcon() {
        if (((Boolean) FriendsDailyEnableShowAdvanceSetting.LIZ.getValue()).booleanValue() && this.isFromEditPage) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        super.onStop();
        if (this.isFromEditPage && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
    }

    private final int findSaveLocalIndex() {
        int i = 0;
        for (Object obj : this.publishSettingList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C746740TAv) obj).LIZ != PublishSettingType.SAVE_LOCAL) {
                i = i2;
            } else {
                return i;
            }
        }
        return -1;
    }

    private final void mobPublishDeclareShow() {
        String str;
        if (this.hasMobDeclareShow) {
            return;
        }
        for (Object obj : this.publishSettingList) {
            if (((C746740TAv) obj).LIZ.ordinal() != PublishSettingType.PAID_TO_WATCH.ordinal()) {
                if (obj != null) {
                    if (this.isFromEditPage) {
                        str = "video_edit_page_high";
                    } else {
                        str = "video_post_page_high";
                    }
                    CreativeMonitorExperiment.LJII("post_user_declaration_option", new ALambdaS69S1000000_18(str, 6));
                    this.hasMobDeclareShow = true;
                    return;
                }
                return;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new Runnable() { // from class: X.0TE2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight();
                    PublishSettingPanel publishSettingPanel = this;
                    int i = publishSettingPanel.lastDialogHeight;
                    if (i > height) {
                        publishSettingPanel.setPeekHeight(i);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        boolean z;
        int iFindSaveLocalIndex;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        super.onResume();
        if (this.hasPermission) {
            return;
        }
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, getActivity())) {
            z = false;
        } else {
            z = true;
        }
        this.hasPermission = z;
        if (z && this.hasSaveLocalIntent && (iFindSaveLocalIndex = findSaveLocalIndex()) != -1 && (recyclerView = this.recyclerView) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindSaveLocalIndex)) != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            view.callOnClick();
        }
        if (this.hasSaveLocalIntent) {
            this.hasSaveLocalIntent = false;
        }
    }

    public final void setHasMobDeclareShow(boolean z) {
        this.hasMobDeclareShow = z;
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    public final void asyncUpdateList(List<C746740TAv> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<C746740TAv> listFilterList = filterList(this.isFromEditPage, list);
        this.publishSettingList = listFilterList;
        C747090TCe c747090TCe = this.adapter;
        if (c747090TCe != null) {
            Intrinsics.checkNotNullParameter(listFilterList, "<set-?>");
            c747090TCe.a = listFilterList;
            if (listFilterList.size() > 1) {
                c747090TCe.notifyItemRangeChanged(c747090TCe.a.size() - 2, 2);
            } else {
                c747090TCe.notifyDataSetChanged();
            }
        }
        mobPublishDeclareShow();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z = true;
        setStyle(0, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1204e0, true));
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, getActivity())) {
            z = false;
        }
        this.hasPermission = z;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        PopupWindow.OnDismissListener onDismissListener;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            super.onDismiss(dialog);
            if (!this.closeBeforeDialog && (onDismissListener = this.onClickCancelListener) != null) {
                onDismissListener.onDismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.pub24", "odis", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    public final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        String string;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById.getContext();
            if (context == null || (string = context.getString(R.string.__res_0x7f11234f)) == null) {
                Context context2 = viewFindViewById.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f11234f);
                } else {
                    string = null;
                }
            }
            viewFindViewById.setContentDescription(string);
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3953));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0TE3
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return false;
                }
            });
        }
    }

    public final void onSettingsChanged(C746740TAv publishSettingModel) {
        Unit unit;
        Intrinsics.checkNotNullParameter(publishSettingModel, "publishSettingModel");
        int iIndexOf = this.publishSettingList.indexOf(publishSettingModel);
        if (iIndexOf >= 0 && iIndexOf < this.publishSettingList.size()) {
            try {
                C746740TAv c746740TAv = this.publishSettingList.get(iIndexOf);
                String str = publishSettingModel.LIZIZ;
                c746740TAv.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c746740TAv.LIZIZ = str;
                String str2 = publishSettingModel.LIZJ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c746740TAv.LIZJ = str2;
                C747090TCe c747090TCe = this.adapter;
                if (c747090TCe != null) {
                    c747090TCe.notifyItemChanged(iIndexOf);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.pub24", "oset1cha1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final List<C746740TAv> filterList(boolean z, List<C746740TAv> list) {
        if (z) {
            BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
            if (baseShortVideoContext != null && VideoPublishEditModelExtKt.LJIIIIZZ(baseShortVideoContext)) {
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PublishSettingType.PAID_TO_WATCH.ordinal()), Integer.valueOf(PublishSettingType.NEW_DUET.ordinal()), Integer.valueOf(PublishSettingType.SHARE_TO_DAILY.ordinal()), Integer.valueOf(PublishSettingType.ALLOW_DOWNLOAD.ordinal()), Integer.valueOf(PublishSettingType.PUBLICATION_EXAMINE.ordinal())});
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!listListOf.contains(Integer.valueOf(((C746740TAv) obj).LIZ.ordinal()))) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((C746740TAv) obj2).LIZ.ordinal() != PublishSettingType.PAID_TO_WATCH.ordinal()) {
                    arrayList2.add(obj2);
                }
            }
            return CollectionsKt___CollectionsKt.toList(arrayList2);
        }
        return list;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.publishSettingList.isEmpty()) {
            dismissAllowingStateLoss();
            return;
        }
        this.backView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmi);
        this.topBar = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4m);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8p_res_0x7f0a05c0);
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        this.adapter = new C747090TCe(this.publishSettingList, this.isFromEditPage, this.shortVideoContext, new InterfaceC747050TCa() { // from class: X.0TE4
            @Override // X.InterfaceC747050TCa
            public final void onClick() {
                this.LIZ.hasSaveLocalIntent = true;
            }
        }, getActivity());
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(this.adapter);
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            if (this.publishSettingList.size() > 7) {
                layoutParams.height = (int) UIUtils.dip2Px(getContext(), 422.0f);
            } else if (this.publishSettingList.size() <= 4) {
                layoutParams.height = (int) UIUtils.dip2Px(getContext(), 290.0f);
                recyclerView.setPadding(0, 0, 0, 0);
            } else {
                layoutParams.height = -2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
        }
        if (this.isFromEditPage && !needHideBackIcon()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8r_res_0x7f0a05c2).setVisibility(0);
            ImageView imageView = this.backView;
            if (imageView != null) {
                imageView.setVisibility(0);
                C05U6.LIZ(imageView);
            }
        }
        ImageView imageView2 = this.backView;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
            C05U6.LIZ(imageView2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8r_res_0x7f0a05c2).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8q_res_0x7f0a05c1).setVisibility(0);
        ImageView imageView3 = this.backView;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 3954));
        }
        CreativeMonitorExperiment.LJII("publish_advanced_setteings_page_show", new ALambdaS902S0100000_18(this, 205));
        mobPublishDeclareShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c10, viewGroup, false);
    }
}
