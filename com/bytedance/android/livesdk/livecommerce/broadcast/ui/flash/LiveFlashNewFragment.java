package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash;

import X.C05G3;
import X.C05G4;
import X.C0OP7;
import X.C0OWQ;
import X.C0XNL;
import X.C15WS;
import X.C15YB;
import X.C15YC;
import X.C15YF;
import X.C15YJ;
import X.C15YU;
import X.C15YV;
import X.C15YX;
import X.C15Z0;
import X.C20579215Xv;
import X.C20579615Xz;
import X.C20580915Ym;
import X.C20581015Yn;
import X.C337620D5h;
import X.C625110OXa;
import X.InterfaceC20580815Yl;
import Y.ACListenerS562S0100000_42;
import Y.AObjectS166S0100000_29;
import Y.AObjectS179S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashBrandSearchRepository;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashSearchDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.select.LiveFlashMultiSelectDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.select.LiveFlashSelectDialogFragment;
import com.bytedance.android.livesdk.livecommerce.dialog.ECBottomDialog;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.button.ECButton;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class LiveFlashNewFragment extends ECBaseDialogFragment<LiveFlashViewModel> implements C0OWQ {
    public static final C15YC Companion = new C15YC();
    public ECButton btnCreate;
    public Dialog exitAlertDialog;
    public FlashController flashController;
    public C15YU flashHelper;
    public C15YF flashListAdapter;
    public String imagePath;
    public boolean isLiveEnd;
    public Dialog loadingDialog;
    public Dialog messageDialog;
    public Dialog permissionDialog;
    public RecyclerView rvList;
    public Dialog startFlashDialog;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isNeedBlockBack = true;

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dce;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/ui/flash/LiveFlashNewFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveFlashNewFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C0OP7.LJIIIZ(1);
    }

    public final boolean isShowing() {
        ECBottomDialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        return true;
    }

    private final void startFlash() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.startFlashDialog = C625110OXa.LJFF(activity, 0, R.string.__res_0x7f112841, R.string.__res_0x7f112782, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment$startFlash$1$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    LiveFlashViewModel viewModel = this.a.getViewModel();
                    LiveFlashNewFragment liveFlashNewFragment = this.a;
                    UtilityKotlinExtentionsKt.LIZLLL(viewModel, liveFlashNewFragment.flashHelper, new ALambdaS979S0100000_42(liveFlashNewFragment, 0));
                    dialogInterface.dismiss();
                }
            }, new DialogInterface.OnClickListener() { // from class: X.15YP
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    private final boolean isInputValid() {
        LiveFlashViewModel viewModel;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        List<C20581015Yn> value;
        if (this.flashHelper == null || (viewModel = getViewModel()) == null || (mutableLiveDataBl1 = viewModel.bl1()) == null || (value = mutableLiveDataBl1.getValue()) == null) {
            return false;
        }
        boolean z = true;
        for (Object obj : value) {
            if ((obj instanceof InterfaceC20580815Yl) && ((InterfaceC20580815Yl) obj).LIZ()) {
                z = false;
            }
        }
        if (!z) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (this.isNeedBlockBack && !this.isLiveEnd) {
            this.exitAlertDialog = C625110OXa.LJFF(getContext(), R.string.__res_0x7f112813, R.string.__res_0x7f112814, R.string.__res_0x7f112782, new ACListenerS562S0100000_42(this, 1), new DialogInterface.OnClickListener() { // from class: X.15YN
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
        } else {
            super.dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, X.InterfaceC20601415cf
    public void onLiveEnd() {
        Dialog dialog = this.startFlashDialog;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        Dialog dialog2 = this.loadingDialog;
        if (dialog2 != null && dialog2.isShowing()) {
            dialog2.dismiss();
        }
        Dialog dialog3 = this.exitAlertDialog;
        if (dialog3 != null && dialog3.isShowing()) {
            dialog3.dismiss();
        }
        Dialog dialog4 = this.permissionDialog;
        if (dialog4 != null && dialog4.isShowing()) {
            dialog4.dismiss();
        }
        this.isLiveEnd = true;
        super.onLiveEnd();
    }

    private final void bindViews() {
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        Context context = getContext();
        if (context != null) {
            RecyclerView recyclerView = this.rvList;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
            }
            C15YF c15yf = new C15YF(context, getViewModel());
            this.flashListAdapter = c15yf;
            RecyclerView recyclerView2 = this.rvList;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c15yf);
            }
            LiveFlashViewModel viewModel = getViewModel();
            if (viewModel != null && (mutableLiveDataBl1 = viewModel.bl1()) != null) {
                C15YU c15yu = this.flashHelper;
                List<C20581015Yn> listLIZ = null;
                if (c15yu != null) {
                    listLIZ = c15yu.LIZ(null, null, false);
                }
                mutableLiveDataBl1.setValue(listLIZ);
            }
            updateButtonStateAndText(isInputValid(), C15WS.LIZ(R.string.__res_0x7f11280d, getContext()));
        }
    }

    private final void subscribe() {
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        LiveData liveData4;
        LiveData liveData5;
        LiveData liveData6;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        LiveData liveData7;
        LiveFlashViewModel viewModel = getViewModel();
        if (viewModel != null && (liveData7 = (LiveData) viewModel.E.getValue()) != null) {
            liveData7.observe(this, new AObjectS179S0100000_42(this, 18));
        }
        LiveFlashViewModel viewModel2 = getViewModel();
        if (viewModel2 != null && (mutableLiveDataBl1 = viewModel2.bl1()) != null) {
            mutableLiveDataBl1.observe(this, new AObjectS179S0100000_42(this, 19));
        }
        LiveFlashViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (liveData6 = (LiveData) viewModel3.F.getValue()) != null) {
            liveData6.observe(this, new AObjectS179S0100000_42(this, 20));
        }
        LiveFlashViewModel viewModel4 = getViewModel();
        if (viewModel4 != null && (liveData5 = (LiveData) viewModel4.C.getValue()) != null) {
            liveData5.observe(this, new AObjectS179S0100000_42(this, 21));
        }
        LiveFlashViewModel viewModel5 = getViewModel();
        if (viewModel5 != null && (liveData4 = (LiveData) viewModel5.D.getValue()) != null) {
            liveData4.observe(this, new AObjectS179S0100000_42(this, 22));
        }
        LiveFlashViewModel viewModel6 = getViewModel();
        if (viewModel6 != null && (liveData3 = (LiveData) viewModel6.G.getValue()) != null) {
            liveData3.observe(this, new AObjectS179S0100000_42(this, 23));
        }
        LiveFlashViewModel viewModel7 = getViewModel();
        if (viewModel7 != null && (liveData2 = (LiveData) viewModel7.H.getValue()) != null) {
            liveData2.observe(this, new AObjectS179S0100000_42(this, 24));
        }
        LiveFlashViewModel viewModel8 = getViewModel();
        if (viewModel8 != null && (liveData = (LiveData) viewModel8.I.getValue()) != null) {
            liveData.observe(this, new AObjectS166S0100000_29(this, 21));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void findViews() {
        /*
            r6 = this;
            r0 = 2131374332(0x7f0a30fc, float:1.836878E38)
            android.view.View r2 = r6._$_findCachedViewById(r0)
            com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar r2 = (com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar) r2
            if (r2 == 0) goto L1e
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 807(0x327, float:1.131E-42)
            r1.<init>(r6, r0)
            r2.setLeftIconClickListener(r1)
            Y.ACListenerS51S0100000_14 r1 = new Y.ACListenerS51S0100000_14
            r0 = 4
            r1.<init>(r2, r0)
            r2.setRightTextClickListener(r1)
        L1e:
            android.view.View r1 = r6.mContentView
            r0 = 2131399750(0x7f0a9446, float:1.8420334E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r6.rvList = r0
            android.view.View r1 = r6.mContentView
            r0 = 2131366995(0x7f0a1453, float:1.83539E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.android.ui.ec.widget.button.ECButton r0 = (com.bytedance.android.ui.ec.widget.button.ECButton) r0
            r6.btnCreate = r0
            if (r0 == 0) goto L3d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r6)
        L3d:
            android.content.Context r0 = r6.getContext()
            r5 = 0
            if (r0 == 0) goto L45
            goto L47
        L45:
            r2 = r5
            goto L54
        L47:
            android.content.res.Resources r1 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r0)     // Catch: java.lang.Throwable -> L58
            if (r1 == 0) goto L45
            r0 = 2131233357(0x7f080a4d, float:1.808285E38)
            android.graphics.drawable.Drawable r2 = r1.getDrawable(r0)     // Catch: java.lang.Throwable -> L58
        L54:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L58
            goto L6b
        L58:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.ut.ECLiveResourceUtils"
            java.lang.String r2 = "safeGetResourceDrawable"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L6b:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto L7e
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "ECLiveResourceUtils"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r1.tag(r0)
            java.lang.String r0 = "safeGetResourceDrawable error!!!"
            r1.i(r0)
        L7e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto L85
            r5 = r2
        L85:
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            if (r5 == 0) goto L90
            com.bytedance.android.ui.ec.widget.button.ECButton r0 = r6.btnCreate
            if (r0 == 0) goto L90
            r0.setBackground(r5)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment.findViews():void");
    }

    public final void selectCategory() {
        IAdapterService iAdapterService;
        String str;
        String str2;
        String str3;
        Uri uriBuild = Uri.parse(EComABUtils.getFlashCategoryUrl());
        String strValueOf = String.valueOf((int) (this.mContentView.getHeight() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density));
        if (uriBuild != null && !TextUtils.isEmpty(uriBuild.getQueryParameter("height"))) {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            builderBuildUpon.clearQuery();
            for (String str4 : uriBuild.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str4, "height")) {
                    Iterator<String> it = uriBuild.getQueryParameters(str4).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str4, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str4, strValueOf);
                }
            }
            uriBuild = builderBuildUpon.build();
        }
        String strValueOf2 = String.valueOf(uriBuild);
        String str5 = "";
        if (StringsKt__StringsKt.contains$default((CharSequence) strValueOf2, (CharSequence) "anchor_id_placeholder", false, 2, (Object) null)) {
            LiveFlashViewModel viewModel = getViewModel();
            if (viewModel == null || (str3 = viewModel.j) == null) {
                str3 = "";
            }
            strValueOf2 = StringsKt__StringsJVMKt.replace$default(strValueOf2, "anchor_id_placeholder", str3, false, 4, (Object) null);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strValueOf2, (CharSequence) "categories_placeholder", false, 2, (Object) null)) {
            LiveFlashViewModel viewModel2 = getViewModel();
            if (viewModel2 == null || (str2 = viewModel2.l) == null) {
                str2 = "";
            }
            strValueOf2 = StringsKt__StringsJVMKt.replace$default(strValueOf2, "categories_placeholder", str2, false, 4, (Object) null);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strValueOf2, (CharSequence) "categories_name_placeholder", false, 2, (Object) null)) {
            LiveFlashViewModel viewModel3 = getViewModel();
            if (viewModel3 != null && (str = viewModel3.f6814m) != null) {
                str5 = str;
            }
            strValueOf2 = StringsKt__StringsJVMKt.replace$default(strValueOf2, "categories_name_placeholder", str5, false, 4, (Object) null);
        }
        Context context = getContext();
        if (strValueOf2 != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.handleSchemaWithLive(context, Uri.parse(strValueOf2), false, new Bundle());
        }
    }

    public final void hideDialog(Dialog dialog) {
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    private final void updateListView(Integer num) {
        if (num == null) {
            C15YF c15yf = this.flashListAdapter;
            if (c15yf != null) {
                c15yf.notifyDataSetChanged();
                return;
            }
            return;
        }
        C15YF c15yf2 = this.flashListAdapter;
        if (c15yf2 == null) {
            return;
        }
        c15yf2.notifyItemChanged(num.intValue());
    }

    private final void genBarCode(boolean z) {
        Context context;
        LiveFlashViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.Zk1();
        }
        if (z && (context = getContext()) != null) {
            Dialog dialog = this.loadingDialog;
            if (dialog != null) {
                hideDialog(dialog);
            }
            this.loadingDialog = C0OP7.LJIILL(context, PluginResourcesKt.string(context, R.string.__res_0x7f112833));
        }
    }

    private final void loadProperties(boolean z) {
        String strAl1;
        LiveFlashViewModel viewModel = getViewModel();
        if (viewModel != null && (strAl1 = viewModel.al1()) != null && strAl1.length() > 0) {
            if (z) {
                viewModel.z = false;
            }
            viewModel.cl1(strAl1, viewModel.o, viewModel.s);
            Context context = getContext();
            if (context != null) {
                Dialog dialog = this.loadingDialog;
                if (dialog != null) {
                    hideDialog(dialog);
                }
                this.loadingDialog = C0OP7.LJIILL(context, PluginResourcesKt.string(context, R.string.__res_0x7f112834));
            }
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void showSelect(C15YB c15yb) {
        C20579615Xz c20579615Xz;
        Context context = getContext();
        if (context != null) {
            LiveFlashSelectDialogFragment liveFlashSelectDialogFragment = new LiveFlashSelectDialogFragment();
            String str = c15yb.LIZIZ;
            List<String> listLIZLLL = c15yb.LIZLLL();
            String str2 = c15yb.LJIIIIZZ;
            LiveFlashViewModel viewModel = getViewModel();
            if (viewModel != null) {
                c20579615Xz = viewModel.x;
            } else {
                c20579615Xz = null;
            }
            liveFlashSelectDialogFragment.show(context, str, listLIZLLL, str2, c20579615Xz, new ALambdaS515S0200000_42(c15yb, this, 4));
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C0OP7.LJIIIZ(4);
        Dialog dialog2 = this.startFlashDialog;
        if (dialog2 != null && dialog2.isShowing()) {
            dialog2.dismiss();
        }
        Dialog dialog3 = this.loadingDialog;
        if (dialog3 != null && dialog3.isShowing()) {
            dialog3.dismiss();
        }
        Dialog dialog4 = this.exitAlertDialog;
        if (dialog4 != null && dialog4.isShowing()) {
            dialog4.dismiss();
        }
        Dialog dialog5 = this.messageDialog;
        if (dialog5 != null && dialog5.isShowing()) {
            dialog5.dismiss();
        }
        Dialog dialog6 = this.permissionDialog;
        if (dialog6 != null && dialog6.isShowing()) {
            dialog6.dismiss();
        }
        super.onDismiss(dialog);
    }

    public final void showMultiSelect(C15YB c15yb) {
        String strString;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        C05G4 c05g4 = LiveFlashMultiSelectDialogFragment.Companion;
        Context context = getContext();
        if (context == null || (strString = PluginResourcesKt.string(context, R.string.__res_0x7f112842, c15yb.LIZIZ)) == null) {
            strString = "";
        }
        final List<String> listLIZLLL = c15yb.LIZLLL();
        final List<String> list = c15yb.LJIILL;
        C05G3 c05g3 = new C05G3(listLIZLLL, list) { // from class: X.11Gs
            public final List<String> LIZ;
            public final List<String> LIZIZ;

            @Override // X.C05G3
            public final List<String> LIZ() {
                return this.LIZIZ;
            }

            @Override // X.C05G3
            public final List<String> LIZIZ() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(listLIZLLL, "originDataList");
                Intrinsics.checkNotNullParameter(list, "selectedDataList");
                this.LIZ = listLIZLLL;
                this.LIZIZ = list;
            }
        };
        ALambdaS515S0200000_42 aLambdaS515S0200000_42 = new ALambdaS515S0200000_42(c15yb, this, 2);
        c05g4.getClass();
        LiveFlashMultiSelectDialogFragment liveFlashMultiSelectDialogFragment = new LiveFlashMultiSelectDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title_bar_title", strString);
        liveFlashMultiSelectDialogFragment.setArguments(bundle);
        liveFlashMultiSelectDialogFragment.multiSelectRepository = c05g3;
        liveFlashMultiSelectDialogFragment.callback = aLambdaS515S0200000_42;
        Context context2 = getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            liveFlashMultiSelectDialogFragment.show(supportFragmentManager, "LiveFlashMultiSelectDialogFragment");
        }
    }

    public void com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        LiveFlashViewModel viewModel;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        List<C20581015Yn> value;
        RecyclerView recyclerView;
        InterfaceC20580815Yl interfaceC20580815Yl;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.cgx && (viewModel = getViewModel()) != null && (mutableLiveDataBl1 = viewModel.bl1()) != null && (value = mutableLiveDataBl1.getValue()) != null) {
            if (checkInputValidAndUpdate(true, true)) {
                startFlash();
            } else {
                C15YU c15yu = this.flashHelper;
                if (c15yu != null && (recyclerView = this.rvList) != null) {
                    Iterator<T> it = value.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Object obj = (C20581015Yn) next;
                        if ((obj instanceof InterfaceC20580815Yl) && (interfaceC20580815Yl = (InterfaceC20580815Yl) obj) != null && interfaceC20580815Yl.LIZ()) {
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                            if (linearLayoutManager != null && (i < linearLayoutManager.findFirstCompletelyVisibleItemPosition() || i > linearLayoutManager.findLastCompletelyVisibleItemPosition())) {
                                recyclerView.smoothScrollToPosition(i);
                            }
                            C0OP7.LJIILLIIL(recyclerView.getContext(), ((InterfaceC20580815Yl) obj).LIZIZ(c15yu.LIZ));
                        } else {
                            i = i2;
                        }
                    }
                }
            }
        }
        super.onClick(view);
    }

    public final void showEdit(C20581015Yn c20581015Yn) {
        InputArgs inputArgs;
        String strString;
        String strString2;
        if (c20581015Yn instanceof C15YB) {
            C15YB c15yb = (C15YB) c20581015Yn;
            inputArgs = new InputArgs(c15yb.LIZJ(getContext()), c15yb.LJIIIIZZ, null, c15yb.LJIIL, c15yb.LIZIZ, c15yb.LJIIJ, c15yb.LJIIJJI, c15yb.LJIIIZ, null);
        } else {
            Integer numValueOf = null;
            if (c20581015Yn instanceof C15YJ) {
                int iLIZJ = C15YV.LIZJ();
                C15YJ c15yj = (C15YJ) c20581015Yn;
                String str = c15yj.LIZJ;
                if (str != null) {
                    numValueOf = Integer.valueOf(str.length());
                }
                int iLJFF = iLIZJ - C337620D5h.LJFF(0, numValueOf);
                String str2 = "";
                if (iLJFF <= 0) {
                    Context context = getContext();
                    Context context2 = getContext();
                    if (context2 != null && (strString2 = PluginResourcesKt.string(context2, R.string.__res_0x7f112850, Integer.valueOf(C15YV.LIZJ()))) != null) {
                        str2 = strString2;
                    }
                    C0OP7.LJIILLIIL(context, str2);
                    return;
                }
                Context context3 = getContext();
                if (context3 != null && (strString = PluginResourcesKt.string(context3, R.string.__res_0x7f11282d, Integer.valueOf(C15YV.LIZLLL()), Integer.valueOf(C15YV.LIZJ()))) != null) {
                    str2 = strString;
                }
                inputArgs = new InputArgs(str2, c15yj.LIZLLL, c15yj.LIZJ, 2, c15yj.LIZIZ, iLJFF, Integer.MIN_VALUE, new C15Z0() { // from class: X.15YE
                    @Override // X.C15Z0
                    public final String LIZ(int i, String label) {
                        String strString3;
                        Intrinsics.checkNotNullParameter(label, "label");
                        Context context4 = this.LIZ.getContext();
                        if (context4 == null || (strString3 = PluginResourcesKt.string(context4, R.string.__res_0x7f11282d, Integer.valueOf(C15YV.LIZLLL()), Integer.valueOf(C15YV.LIZJ()))) == null) {
                            return "";
                        }
                        return strString3;
                    }
                }, null);
            } else {
                return;
            }
        }
        Context context4 = getContext();
        if (context4 != null) {
            C20580915Ym c20580915Ym = LiveFlashEditDialog.Companion;
            ALambdaS515S0200000_42 aLambdaS515S0200000_42 = new ALambdaS515S0200000_42(c20581015Yn, this, 1);
            c20580915Ym.getClass();
            LiveFlashEditDialog liveFlashEditDialog = new LiveFlashEditDialog();
            liveFlashEditDialog.inputArgs = inputArgs;
            liveFlashEditDialog.show(context4, aLambdaS515S0200000_42);
        }
    }

    public final void showQuery(C15YB c15yb) {
        String strString;
        String strString2;
        String strAl1;
        String str;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        C20579215Xv c20579215Xv = LiveFlashSearchDialogFragment.Companion;
        Context context = getContext();
        String str2 = "";
        if (context == null || (strString = PluginResourcesKt.string(context, R.string.__res_0x7f11280c)) == null) {
            strString = "";
        }
        Context context2 = getContext();
        if (context2 == null || (strString2 = PluginResourcesKt.string(context2, R.string.__res_0x7f11280b)) == null) {
            strString2 = "";
        }
        C15YX c15yx = c15yb.LJII;
        LiveFlashViewModel viewModel = getViewModel();
        if (viewModel == null || (strAl1 = viewModel.al1()) == null) {
            strAl1 = "";
        }
        LiveFlashViewModel viewModel2 = getViewModel();
        if (viewModel2 == null || (str = viewModel2.o) == null) {
            str = "";
        }
        String str3 = c15yb.LJIIIIZZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c15yb.LJIILJJIL;
        if (str4 != null) {
            str2 = str4;
        }
        LiveFlashBrandSearchRepository liveFlashBrandSearchRepository = new LiveFlashBrandSearchRepository(c15yx, strAl1, str, str3, str2);
        ALambdaS515S0200000_42 aLambdaS515S0200000_42 = new ALambdaS515S0200000_42(c15yb, this, 3);
        c20579215Xv.getClass();
        LiveFlashSearchDialogFragment liveFlashSearchDialogFragment = new LiveFlashSearchDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title_bar_title", strString);
        bundle.putString("search_hint", strString2);
        liveFlashSearchDialogFragment.setArguments(bundle);
        liveFlashSearchDialogFragment.searchRepository = liveFlashBrandSearchRepository;
        liveFlashSearchDialogFragment.callback = aLambdaS515S0200000_42;
        Context context3 = getContext();
        if ((context3 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context3) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            liveFlashSearchDialogFragment.show(supportFragmentManager, "LiveFlashSearchDialogFragment");
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        LiveFlashViewModel viewModel;
        C20579615Xz c20579615Xz;
        Bundle arguments;
        Map<String, ? extends List<String>> map;
        String str;
        boolean zBooleanValue;
        int iIntValue;
        super.onActivityCreated(bundle);
        ECBottomDialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0m03
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
                        this.a.dismiss();
                        return true;
                    }
                    return false;
                }
            });
        }
        LiveFlashViewModel viewModel2 = getViewModel();
        if (viewModel2 != null && (arguments = getArguments()) != null) {
            String string = arguments.getString("args_broadcast_id");
            arguments.getString("args_broadcast_sec_id");
            String string2 = arguments.getString("args_room_id");
            String string3 = arguments.getString("args_target_id");
            String string4 = arguments.getString("args_category_name");
            String string5 = arguments.getString("args_category_id");
            long j = arguments.getLong("click_time");
            String string6 = arguments.getString("args_shop_id");
            Serializable serializable = arguments.getSerializable("args_properties");
            if (serializable instanceof Map) {
                map = (Map) serializable;
            } else {
                map = null;
            }
            String string7 = arguments.getString("args_target_name");
            Boolean boolValueOf = Boolean.valueOf(arguments.getBoolean("args_need_barcode"));
            Integer numValueOf = Integer.valueOf(arguments.getInt("args_barcode_state"));
            FlashController flashController = this.flashController;
            if (flashController == null) {
                flashController = ControllerCenter.LJII(null, null);
            }
            Intrinsics.checkNotNullParameter(flashController, "flashController");
            viewModel2.j = string;
            viewModel2.k = string2;
            viewModel2.s = string3;
            viewModel2.l = string5;
            viewModel2.f6814m = string4;
            viewModel2.n = j;
            viewModel2.o = string6;
            viewModel2.p = map;
            viewModel2.f6815t = string7;
            String str2 = viewModel2.s;
            if (str2 != null && str2.length() != 0) {
                str = "buynow_part";
            } else {
                str = "buynow_all";
            }
            viewModel2.x = new C20579615Xz(string, string2, str);
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
            viewModel2.q = zBooleanValue;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            viewModel2.r = iIntValue;
            if (!ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                flashController = ControllerCenter.LJII(string2, null);
            }
            viewModel2.u = flashController;
        }
        UtilityKotlinExtentionsKt.LJ(getContext(), getViewModel(), this.imagePath, new ALambdaS1026S0100000_42(this, 0));
        LiveFlashViewModel viewModel3 = getViewModel();
        if (viewModel3 != null && (c20579615Xz = viewModel3.x) != null) {
            final String str3 = c20579615Xz.LIZ;
            final String str4 = c20579615Xz.LIZIZ;
            final String str5 = c20579615Xz.LIZJ;
            new ECEventV3(str3, str4, str5) { // from class: X.15Xr
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("livesdk_create_product_buynow_show");
                    Intrinsics.checkNotNullParameter(str5, "productType");
                    LIZLLL("anchor_id", str3);
                    LIZLLL("room_id", str4);
                    LIZLLL("live_product_type", str5);
                }
            }.LJII();
        }
        bindViews();
        subscribe();
        loadProperties(true);
        LiveFlashViewModel viewModel4 = getViewModel();
        if (viewModel4 != null && viewModel4.q && (viewModel = getViewModel()) != null && viewModel.r == 1) {
            genBarCode$default(this, false, 1, null);
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveFlashNewFragment liveFlashNewFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveFlashNewFragment, view);
        } else {
            OperateMonitor.onClick(view, liveFlashNewFragment.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveFlashNewFragment, view);
        }
    }

    @Override // X.C0OWQ
    public void setCategory(String str, String str2) {
        LiveFlashViewModel viewModel = getViewModel();
        if (viewModel != null) {
            if (!Intrinsics.areEqual(str2, viewModel.l)) {
                viewModel.v = true;
            }
            viewModel.f6814m = str;
            viewModel.l = str2;
        }
        loadProperties(false);
        checkInputValidAndUpdate(false, true);
    }

    @Override // X.C0OWQ
    public void show(Context context, String str) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        this.imagePath = str;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            show(supportFragmentManager, "LiveFlashFragment");
        }
    }

    public final void updateButtonStateAndText(boolean z, String str) {
        ECButton eCButton;
        ECButton eCButton2 = this.btnCreate;
        if (eCButton2 != null) {
            eCButton2.setEnabled(z);
        }
        if (str != null && (eCButton = this.btnCreate) != null) {
            eCButton.setText(str);
        }
    }

    public final boolean checkInputValidAndUpdate(boolean z, boolean z2) {
        LiveFlashViewModel viewModel;
        boolean zIsInputValid = isInputValid();
        updateButtonStateAndText(zIsInputValid, C15WS.LIZ(R.string.__res_0x7f11280d, getContext()));
        if (!z && (viewModel = getViewModel()) != null && !viewModel.w) {
            return true;
        }
        LiveFlashViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.w = !zIsInputValid;
        }
        if (z2) {
            updateListView$default(this, null, 1, null);
        }
        return zIsInputValid;
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveFlashNewFragment liveFlashNewFragment, View view) {
        String simpleName;
        liveFlashNewFragment.com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveFlashNewFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.LiveFlashNewFragment", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_LiveFlashNewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static /* synthetic */ void genBarCode$default(LiveFlashNewFragment liveFlashNewFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        liveFlashNewFragment.genBarCode(z);
    }

    public static /* synthetic */ void updateListView$default(LiveFlashNewFragment liveFlashNewFragment, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        liveFlashNewFragment.updateListView(num);
    }

    public final Dialog showMessageDialog(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        ECAlertDialog eCAlertDialog = new ECAlertDialog(context);
        eCAlertDialog.setTitle(str);
        eCAlertDialog.setCancelable(false);
        eCAlertDialog.setCanceledOnTouchOutside(false);
        eCAlertDialog.setMessage(str2);
        eCAlertDialog.setPositiveButton(str3, new DialogInterface.OnClickListener() { // from class: X.15YO
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        eCAlertDialog.hideNegativeButton();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
        return eCAlertDialog;
    }
}
