package com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans;

import X.C0XNL;
import X.C10MP;
import X.C1254790ieI;
import X.C1707880uR5;
import X.C1745320vPT;
import X.C1831510xeU;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C555540Ljp;
import X.C555550Ljq;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS171S0100000_34;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.model.FansGroupLikeListResponse;
import com.ss.android.ugc.aweme.im.business.group.view.BaseRoundCornerBottomSheetDialog;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class DiggListBottomDialog extends BaseRoundCornerBottomSheetDialog implements InterfaceC1512505pI {
    public static final C10MP Companion = new Object() { // from class: X.10MP
    };
    public final FragmentActivity activity;
    public final Lazy adapter$delegate;
    public final Lazy groupId$delegate;
    public final DiggInfoTransComponent infoTransComponent;
    public final String messageId;
    public final Lazy respLiveData$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1ae7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.group.view.BaseRoundCornerBottomSheetDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        getRespLiveData().removeObservers(this.infoTransComponent);
        super.dismiss();
    }

    public final C555540Ljp getAdapter() {
        return (C555540Ljp) this.adapter$delegate.getValue();
    }

    public final long getGroupId() {
        return ((Number) this.groupId$delegate.getValue()).longValue();
    }

    public final MutableLiveData<FansGroupLikeListResponse> getRespLiveData() {
        return (MutableLiveData) this.respLiveData$delegate.getValue();
    }

    public final long getCursor() {
        FansGroupLikeListResponse value = getRespLiveData().getValue();
        if (value != null) {
            return value.LJJLIIIJLJLI();
        }
        return 0L;
    }

    public final void loadData() {
        request(true);
        C1707880uR5.LJFF(findViewById(R.id.osb));
        C1707880uR5.LIZLLL(findViewById(R.id.or0));
        C1707880uR5.LIZLLL(findViewById(R.id.content));
        ((DmtStatusView) findViewById(R.id.osb)).showLoading();
        ((TextView) findViewById(R.id.or8)).setText("加载中，请稍等");
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        FansGroupLikeListResponse value = getRespLiveData().getValue();
        if (value != null && !value.getHasMore()) {
            TimonTransmit.android_view_View_post(findViewById(R.id.or7), new Runnable() { // from class: X.10MO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getAdapter().resetLoadMoreState();
                    this.a.getAdapter().LLLLJI();
                }
            });
        } else {
            getAdapter().showLoadMoreLoading();
            request(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.group.view.BaseRoundCornerBottomSheetDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.ct__res_0x7f0a16be);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        ((RecyclerView) findViewById(R.id.or7)).setLayoutManager(new WrapLinearLayoutManager(this.activity, 1));
        getAdapter().o = this;
        getAdapter().setShowFooter(true);
        ((RecyclerView) findViewById(R.id.or7)).setAdapter(getAdapter());
        getRespLiveData().observe(this.infoTransComponent, new AObjectS171S0100000_34(this, 95));
        C1707880uR5.LIZLLL(findViewById(R.id.cq0));
        C1707880uR5.LJFF(findViewById(R.id.cev));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cev), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans.DiggListBottomDialog.initView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                final String strLJJLIIIJLLLLLLLZ;
                long jLongValue;
                DiggListBottomDialog diggListBottomDialog = DiggListBottomDialog.this;
                final DiggInfoTransComponent diggInfoTransComponent = diggListBottomDialog.infoTransComponent;
                String msgId = diggListBottomDialog.messageId;
                FansGroupLikeListResponse value = diggListBottomDialog.getRespLiveData().getValue();
                String simpleName = null;
                if (value != null) {
                    strLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
                } else {
                    strLJJLIIIJLLLLLLLZ = null;
                }
                final ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(DiggListBottomDialog.this, 613);
                diggInfoTransComponent.getClass();
                Intrinsics.checkNotNullParameter(msgId, "msgId");
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(msgId);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                messageOperatorImplLIZ.LJFF(jLongValue, diggInfoTransComponent.LJIJ(), new IRequestListener<Message>() { // from class: X.0uji
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        diggInfoTransComponent.LJIJI(null, strLJJLIIIJLLLLLLLZ, aLambdaS865S0100000_34);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        diggInfoTransComponent.LJIJI(message, strLJJLIIIJLLLLLLLZ, aLambdaS865S0100000_34);
                    }
                });
                HashMap map = new HashMap();
                map.put("click_type", "urge_for_like");
                C1866710yZG.LJFF("group_like_card_click", map);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.com7.likeinfotans.DiggListBottomDialog$initView$2", "com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initStatusView();
        request(true);
    }

    private final void initStatusView() {
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.activity);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        dmtDefaultView.onColorModeChange(1);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZJ("");
        builder.LJFF("暂时还没有群成员点赞");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840be));
        dmtDefaultView.setStatus(builder.build());
        builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
        ((DmtStatusView) findViewById(R.id.osb)).setBuilder(builderCreateDefaultBuilder);
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(getContext(), null);
        dmtDefaultView2.onColorModeChange(1);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        builder2.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context2, R.drawable.__res_0x7f0840bf));
        dmtDefaultView2.setStatus(builder2.build());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView2);
        ((DmtStatusView) findViewById(R.id.osb)).setBuilder(builderCreateDefaultBuilder);
        ((DmtStatusView) findViewById(R.id.osb)).setForceLightTheme(Boolean.TRUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.or0), new ACListenerS40S0100000_2(this, 2459));
    }

    public final void refresh() {
        List<C555550Ljq> arrayList;
        Integer numValueOf;
        FansGroupLikeListResponse value = getRespLiveData().getValue();
        if (value == null || (arrayList = value.getUserList()) == null) {
            arrayList = new ArrayList<>();
        }
        StringBuilder sb = StringBuilderCache.get();
        FansGroupLikeListResponse value2 = getRespLiveData().getValue();
        if (value2 != null) {
            numValueOf = Integer.valueOf(value2.getTotal());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("人为你的新作品点赞");
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "";
        }
        getAdapter().setData(arrayList);
        getAdapter().LLLLL();
        if (arrayList.isEmpty()) {
            C1707880uR5.LJFF(findViewById(R.id.osb));
            C1707880uR5.LIZLLL(findViewById(R.id.content));
            ((DmtStatusView) findViewById(R.id.osb)).reset();
            ((DmtStatusView) findViewById(R.id.osb)).showEmpty();
            ((TextView) findViewById(R.id.or8)).setText("");
            return;
        }
        C1707880uR5.LIZLLL(findViewById(R.id.osb));
        C1707880uR5.LJFF(findViewById(R.id.content));
        ((TextView) findViewById(R.id.or8)).setText(strRelease);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseRoundCornerBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseRoundCornerBottomSheetDialog);
        C1254790ieI.LIZ(baseRoundCornerBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog) {
        Intrinsics.checkNotNull(baseRoundCornerBottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseRoundCornerBottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseRoundCornerBottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseRoundCornerBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseRoundCornerBottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, baseRoundCornerBottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseRoundCornerBottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseRoundCornerBottomSheetDialog);
        if (baseRoundCornerBottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseRoundCornerBottomSheetDialog instanceof BottomSheetDialog) || (baseRoundCornerBottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseRoundCornerBottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseRoundCornerBottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseRoundCornerBottomSheetDialog);
    }

    public final void onError(String str) {
        C1707880uR5.LJFF(findViewById(R.id.osb));
        C1707880uR5.LIZLLL(findViewById(R.id.content));
        ((DmtStatusView) findViewById(R.id.osb)).showError(false);
        TextView textView = (TextView) findViewById(R.id.or8);
        if (str == null) {
            str = "加载失败，请刷新重试";
        }
        textView.setText(str);
        C1707880uR5.LJFF(findViewById(R.id.or0));
    }

    public final void request(boolean z) {
        RequestControl.ControlType controlType;
        if (z) {
            controlType = RequestControl.ControlType.CancelLast;
        } else {
            controlType = RequestControl.ControlType.CancelThis;
        }
        Observable<FansGroupLikeListResponse> observableGroupRecentItemDigList = ChatRoomApiUtil.LIZ.groupRecentItemDigList(getGroupId(), getCursor(), this.messageId);
        final FragmentActivity fragmentActivity = this.activity;
        C1831510xeU.LIZJ(observableGroupRecentItemDigList, new ApiObserver<FansGroupLikeListResponse>(fragmentActivity) { // from class: X.0v0a
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(FansGroupLikeListResponse fansGroupLikeListResponse) {
                this.d.getRespLiveData().postValue(fansGroupLikeListResponse);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                this.d.onError(null);
            }
        }, new RequestControl("groupRecentItemDigList", controlType));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_root_components_likeinfotans_DiggListBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseRoundCornerBottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseRoundCornerBottomSheetDialog instanceof Dialog) && baseRoundCornerBottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseRoundCornerBottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseRoundCornerBottomSheetDialog instanceof Dialog) && baseRoundCornerBottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseRoundCornerBottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseRoundCornerBottomSheetDialog instanceof Dialog) && baseRoundCornerBottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseRoundCornerBottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseRoundCornerBottomSheetDialog instanceof Dialog) && baseRoundCornerBottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseRoundCornerBottomSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggListBottomDialog(FragmentActivity activity, DiggInfoTransComponent infoTransComponent, String messageId) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infoTransComponent, "infoTransComponent");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.activity = activity;
        this.infoTransComponent = infoTransComponent;
        this.messageId = messageId;
        this.respLiveData$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(369));
        this.groupId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 612));
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 611));
    }
}
