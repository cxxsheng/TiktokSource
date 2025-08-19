package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.AbstractC1837100xnV;
import X.C01G4;
import X.C0FQE;
import X.C0K1V;
import X.C1435805cv;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1831510xeU;
import X.C1835430xko;
import X.C1835810xlQ;
import X.C1836400xmN;
import X.C1836790xn0;
import X.C1836850xn6;
import X.C1837050xnQ;
import X.C1837150xna;
import X.C1837170xnc;
import X.C1837180xnd;
import X.C1837200xnf;
import X.C1837460xo5;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2018707ok;
import X.C20433414qf;
import X.C522410KUa;
import X.C579200Mgt;
import X.InterfaceC1836980xnJ;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS73S0100000_36;
import Y.AObjectS326S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.group.api.exp.ImJoinGroupReportSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.join.api.JoinApi;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.FansGroupReserveResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupOwnerInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.group.impl.common.exp.AddGroupShieldToastSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImGroupAvatarOptimize;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public abstract class IMEnterGroupDialog extends BaseEnterGroupDialogFragment {
    public static final C1837200xnf Companion = new Object() { // from class: X.0xnf
    };
    public DuxTextView confirmBtn;
    public ViewGroup contentLayout;
    public ViewGroup contentLayoutType1;
    public C1837050xnQ dialogParams;
    public C1836850xn6 enterGroupDelegate;
    public boolean hasUploadFirstFrame;
    public boolean hasUploadQuit;
    public RemoteImageView imGroupAvatarIv;
    public DuxTextView imGroupDescTv;
    public ConstraintLayout imGroupLimitInfoLayout;
    public RecyclerView imGroupLimitRv;
    public DuxTextView imGroupLimitTitleTv;
    public DuxTextView imGroupMemberTv;
    public DuxTextView imGroupNameTv;
    public AvatarImageView imGroupOwnerIv;
    public ConstraintLayout imGroupOwnerLayout;
    public DuxTextView imGroupOwnerName;
    public ImageView imGroupReportIv;
    public boolean joinGroupSuccess;
    public final C1837180xnd jsEventSubscriber;
    public PopupToast loadingToast;
    public DuxPopover popover;
    public Long startTime;
    public View statusBgView;
    public DmtStatusView statusView;
    public final Handler uiHandler;
    public AbstractC1837100xnV viewModel;
    public final Lazy groupLimitAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 320));
    public boolean isFirstDialogShow = true;
    public C1837170xnc joinGroupProcessData = new C1837170xnc(0);
    public String panelUUid = "";
    public String groupAnswer = "";

    public abstract int getDialogType();

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.BaseEnterGroupDialogFragment
    public int getResId() {
        return R.layout.__res_0x7f0d178a;
    }

    public String getSceneType() {
        return "group_panel";
    }

    public abstract void initViewModel();

    public void onStartChatFailed(C1835810xlQ error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public void setDefaultButtonText() {
    }

    public abstract void setDefaultUIWhenLoading();

    public boolean shouldDismissAfterCallStartChat() {
        return true;
    }

    public final DuxTextView getConfirmBtn() {
        return this.confirmBtn;
    }

    public final C1837050xnQ getDialogParams() {
        return this.dialogParams;
    }

    public final C1836850xn6 getEnterGroupDelegate() {
        return this.enterGroupDelegate;
    }

    public final boolean getJoinGroupSuccess() {
        return this.joinGroupSuccess;
    }

    public final AbstractC1837100xnV getViewModel() {
        return this.viewModel;
    }

    private final C1837150xna getGroupLimitAdapter() {
        return (C1837150xna) this.groupLimitAdapter$delegate.getValue();
    }

    public final GroupVerifyInfo getVmGroupVerifyInfo() {
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null) {
            return abstractC1837100xnV.D;
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventCenter.unregisterJsEventSubscriber("subscription.jonivip", this.jsEventSubscriber);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        QmiHandler.removeCallbacksAndMessages2(this.uiHandler, null);
        monitorPanelFirstFrame$default(this, ProfileManager.VERSION, null, null, null, null, 30, null);
        monitorGroupPanelQuit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        RecyclerView recyclerView;
        super.onDestroy();
        dismissAllowingStateLoss();
        if (C01G4.LIZ(10) && (recyclerView = this.imGroupLimitRv) != null) {
            recyclerView.setAdapter(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0xnd] */
    public IMEnterGroupDialog() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0xnZ
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Function2<? super Integer, ? super String, Unit> function2;
                C1837050xnQ dialogParams;
                Function1<? super IMError, Unit> function1;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 100) {
                    IMLog.i("IMEnterGroupDialog", "uiHandler is timeout: showToast(操作失败)");
                    C1866710yZG.onEventV3("ENTER_GROUP_CARD_TIMEOUT");
                    IMEnterGroupDialog.monitorPanelFirstFrame$default(this.r, null, null, ProfileManager.VERSION, null, null, 27, null);
                    C1837050xnQ dialogParams2 = this.r.getDialogParams();
                    if (dialogParams2 != null && !dialogParams2.LJJIIZ) {
                        C1745020vOz.LJII(this.r.getContext(), R.string.__res_0x7f1145f0, 0, 12);
                    }
                    C1837050xnQ dialogParams3 = this.r.getDialogParams();
                    if (dialogParams3 != null && dialogParams3.LJJIJIL && (dialogParams = this.r.getDialogParams()) != null && (function1 = dialogParams.LJIJJLI) != null) {
                        IMError iMError = IMError.LIZIZ().LIZ;
                        iMError.LIZ = -1014;
                        iMError.LJ = "timeout";
                        function1.invoke(iMError);
                    }
                    IMEnterGroupDialog iMEnterGroupDialog = this.r;
                    C1837170xnc c1837170xnc = iMEnterGroupDialog.joinGroupProcessData;
                    c1837170xnc.LIZ = "verify_time_out";
                    c1837170xnc.LIZJ = "-1000";
                    iMEnterGroupDialog.dismissAllowingStateLoss();
                    C1837050xnQ dialogParams4 = this.r.getDialogParams();
                    if (dialogParams4 != null && (function2 = dialogParams4.LJJIJL) != null) {
                        function2.invoke(-1000, "verify time out");
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "IMEnterGroupDialog_<init>");
        this.uiHandler = transmitHandler;
        this.jsEventSubscriber = new JsEventSubscriber() { // from class: X.0xnd
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                AbstractC1837100xnV viewModel = this.a.getViewModel();
                if (viewModel != null) {
                    viewModel.ql1(true, false);
                }
            }
        };
    }

    private final void initClickListener() {
        DuxTextView duxTextView = this.confirmBtn;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS73S0100000_36(this, 27));
        }
        ConstraintLayout constraintLayout = this.imGroupOwnerLayout;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS73S0100000_36(this, 28));
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0xnS
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Function0<Unit> function0;
                    C1837050xnQ dialogParams = this.a.getDialogParams();
                    if (dialogParams != null && (function0 = dialogParams.LJJIJIIJIL) != null) {
                        function0.invoke();
                    }
                }
            });
        }
        ImageView imageView = this.imGroupReportIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 172));
        }
    }

    private final boolean isShareVideoScene() {
        String str;
        int type;
        GroupVerifyInfo.PopupViewData popupViewData;
        C1837050xnQ c1837050xnQ = this.dialogParams;
        if (c1837050xnQ != null) {
            str = c1837050xnQ.LJJII;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "aweme_im_create_video_share")) {
            return false;
        }
        GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
        if (vmGroupVerifyInfo != null && (popupViewData = vmGroupVerifyInfo.getPopupViewData()) != null) {
            type = popupViewData.getType();
        } else {
            type = 0;
        }
        if (type != GroupVerifyInfo.PopupViewData.PopupViewType.DEFAULT.getValue()) {
            return false;
        }
        return true;
    }

    public final String joinGroupMethod() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null && (mutableLiveData = abstractC1837100xnV.E) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.intValue() == 7826) {
                return "apply_with_question";
            }
            if (value.intValue() == 1) {
                return "direct_join";
            }
            if (value.intValue() == 9) {
                return "apply";
            }
            return "";
        }
        return "";
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        AbstractC1837100xnV abstractC1837100xnV;
        Integer num;
        super.onResume();
        getGroupLimitAdapter().notifyDataSetChanged();
        C1837050xnQ c1837050xnQ = this.dialogParams;
        if ((c1837050xnQ != null && (num = c1837050xnQ.LIZJ) != null && num.intValue() == 35) || (abstractC1837100xnV = this.viewModel) == null) {
            return;
        }
        abstractC1837100xnV.ql1(true, false);
    }

    private final void initLiveDataObserver() {
        FragmentActivity fragmentActivityLIZIZ;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5;
        Context context = getContext();
        if (context != null && (fragmentActivityLIZIZ = C1837460xo5.LIZIZ(context)) != null) {
            AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
            if (abstractC1837100xnV != null && (mutableLiveData5 = abstractC1837100xnV.E) != null) {
                mutableLiveData5.observe(fragmentActivityLIZIZ, new C0K1V(new ALambdaS920S0100000_36(this, 185)));
            }
            AbstractC1837100xnV abstractC1837100xnV2 = this.viewModel;
            if (abstractC1837100xnV2 != null && (mutableLiveData4 = abstractC1837100xnV2.F) != null) {
                mutableLiveData4.observe(fragmentActivityLIZIZ, new C0K1V(new ALambdaS896S0100000_12(this, 408)));
            }
            AbstractC1837100xnV abstractC1837100xnV3 = this.viewModel;
            if (abstractC1837100xnV3 != null && (mutableLiveData3 = abstractC1837100xnV3.H) != null) {
                mutableLiveData3.observe(fragmentActivityLIZIZ, new C0K1V(new ALambdaS920S0100000_36(this, 186)));
            }
            AbstractC1837100xnV abstractC1837100xnV4 = this.viewModel;
            if (abstractC1837100xnV4 != null && (mutableLiveData2 = abstractC1837100xnV4.f3805J) != null) {
                mutableLiveData2.observe(fragmentActivityLIZIZ, new C0K1V(new ALambdaS920S0100000_36(this, 187)));
            }
            AbstractC1837100xnV abstractC1837100xnV5 = this.viewModel;
            if (abstractC1837100xnV5 != null && (mutableLiveData = abstractC1837100xnV5.G) != null) {
                mutableLiveData.observe(fragmentActivityLIZIZ, new C0K1V(new ALambdaS920S0100000_36(this, 188)));
            }
        }
    }

    private final void updateTitleMemberCount() {
        GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
        String string = null;
        Integer groupMemberCount = null;
        if (vmGroupVerifyInfo != null && vmGroupVerifyInfo.getGroupMemberCount() != null) {
            Context context = getContext();
            if (context != null) {
                Object[] objArr = new Object[1];
                GroupVerifyInfo vmGroupVerifyInfo2 = getVmGroupVerifyInfo();
                if (vmGroupVerifyInfo2 != null) {
                    groupMemberCount = vmGroupVerifyInfo2.getGroupMemberCount();
                }
                objArr[0] = groupMemberCount;
                string = context.getString(R.string.__res_0x7f11414f, objArr);
            }
            DuxTextView duxTextView = this.imGroupMemberTv;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.imGroupMemberTv;
            if (duxTextView2 != null) {
                duxTextView2.setText(string);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.imGroupMemberTv;
        if (duxTextView3 == null) {
            return;
        }
        duxTextView3.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.dux.popover.DuxPopover] */
    public final DuxPopover initPopupWindow() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
        builder.setUseDefaultView(false);
        builder.LJJIIJZLJL = true;
        builder.LJFF = true;
        builder.setNeedShadow(true);
        builder.showAsDropDown(true);
        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060265);
        AhaUtil.Companion.getClass();
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012b));
        DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(activity);
        builder2.LJII = true;
        builder2.LJ = Boolean.TRUE;
        builder2.LIZIZ(activity.getString(R.string.__res_0x7f1141db), Integer.valueOf(R.drawable.__res_0x7f083012), new ALambdaS509S0200000_36(this, (IMEnterGroupDialog) objectRef, (Ref.ObjectRef<DuxPopover>) 31));
        builder.setView(builder2.LIZJ());
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.setEnableAutoDismiss(false);
        ((PopupWindow) objectRef.element).setOutsideTouchable(true);
        ((PopupWindow) objectRef.element).setFocusable(true);
        return (DuxPopover) objectRef.element;
    }

    public final void updateDialogWithDataSuccess() {
        ViewGroup viewGroup;
        CharSequence text;
        String conversationId;
        updateGroupVerifyInfoWithCode(true);
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        String string = null;
        if (abstractC1837100xnV != null) {
            GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo != null) {
                conversationId = vmGroupVerifyInfo.getConversationId();
            } else {
                conversationId = null;
            }
            abstractC1837100xnV.a = conversationId;
        }
        ViewGroup viewGroup2 = this.contentLayout;
        if ((viewGroup2 == null || viewGroup2.getVisibility() != 0) && (viewGroup = this.contentLayout) != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.contentLayoutType1;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        updateAvatarInfo();
        refreshGroupInfoView();
        if (this.isFirstDialogShow) {
            AbstractC1837100xnV abstractC1837100xnV2 = this.viewModel;
            if (abstractC1837100xnV2 != null) {
                DuxTextView duxTextView = this.confirmBtn;
                if (duxTextView != null && (text = duxTextView.getText()) != null) {
                    string = text.toString();
                }
                abstractC1837100xnV2.pl1(string);
            }
            AbstractC1837100xnV abstractC1837100xnV3 = this.viewModel;
            if (abstractC1837100xnV3 != null) {
                abstractC1837100xnV3.ll1();
            }
            this.isFirstDialogShow = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void monitorGroupPanelQuit() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog.monitorGroupPanelQuit():void");
    }

    private final void refreshGroupInfoView() {
        String conversationId;
        String groupName;
        String name;
        String groupDesc;
        String desc;
        String strLIZJ;
        GroupOwnerInfo groupOwner;
        String str;
        ConversationCoreInfo coreInfo;
        ConversationCoreInfo coreInfo2;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
        CharSequence text = null;
        if (vmGroupVerifyInfo != null) {
            conversationId = vmGroupVerifyInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        DuxTextView duxTextView = this.imGroupNameTv;
        GroupVerifyInfo vmGroupVerifyInfo2 = getVmGroupVerifyInfo();
        if (vmGroupVerifyInfo2 != null) {
            groupName = vmGroupVerifyInfo2.getGroupName();
        } else {
            groupName = null;
        }
        if (conversationLJII != null && (coreInfo2 = conversationLJII.getCoreInfo()) != null) {
            name = coreInfo2.getName();
        } else {
            name = null;
        }
        adjustText(duxTextView, groupName, name);
        DuxTextView duxTextView2 = this.imGroupDescTv;
        GroupVerifyInfo vmGroupVerifyInfo3 = getVmGroupVerifyInfo();
        if (vmGroupVerifyInfo3 != null) {
            groupDesc = vmGroupVerifyInfo3.getGroupDesc();
        } else {
            groupDesc = null;
        }
        if (conversationLJII == null || (coreInfo = conversationLJII.getCoreInfo()) == null || (desc = coreInfo.getDesc()) == null) {
            desc = "";
        }
        adjustText(duxTextView2, groupDesc, desc);
        DuxTextView duxTextView3 = this.imGroupOwnerName;
        GroupVerifyInfo vmGroupVerifyInfo4 = getVmGroupVerifyInfo();
        if (vmGroupVerifyInfo4 != null && (groupOwner = vmGroupVerifyInfo4.getGroupOwner()) != null) {
            AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
            if (abstractC1837100xnV != null) {
                str = abstractC1837100xnV.a;
            } else {
                str = null;
            }
            strLIZJ = C579200Mgt.LIZJ("contact.name.join", groupOwner.getOwnerUid(), groupOwner.getOwnerSecUid(), groupOwner.getOwnerName(), str, null, 32);
        } else {
            strLIZJ = null;
        }
        adjustText(duxTextView3, strLIZJ, "");
        updateTitleMemberCount();
        ConstraintLayout constraintLayout = this.imGroupOwnerLayout;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("群主，");
        DuxTextView duxTextView4 = this.imGroupOwnerName;
        if (duxTextView4 != null) {
            text = duxTextView4.getText();
        }
        sb.append((Object) text);
        C1435805cv.LIZIZ(constraintLayout, StringBuilderCache.release(sb));
        updateLimit();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateLimit() {
        /*
            r7 = this;
            X.0xnV r4 = r7.viewModel
            r2 = 1
            r3 = 0
            if (r4 == 0) goto L51
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo r0 = r4.D
            if (r0 == 0) goto L3b
            java.util.List r5 = r0.getEntryLimit()
            if (r5 == 0) goto L3b
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L3b
            r4.s = r3
            java.util.Iterator r1 = r5.iterator()
        L1c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.service.model.EntryInfo r0 = (com.ss.android.ugc.aweme.im.service.model.EntryInfo) r0
            java.lang.Integer r0 = r0.getStatus()
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            if (r0 != r2) goto L1c
            int r0 = r4.s
            int r0 = r0 + 1
            r4.s = r0
            goto L1c
        L3b:
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.f3806m = r0
            goto L51
        L43:
            int r1 = r4.s
            int r0 = r5.size()
            if (r1 != r0) goto Lb6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L4f:
            r4.f3806m = r0
        L51:
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo r0 = r7.getVmGroupVerifyInfo()
            if (r0 == 0) goto Lac
            java.util.List r6 = r0.getEntryLimit()
            if (r6 == 0) goto Lac
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto Lac
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.imGroupLimitInfoLayout
            if (r0 == 0) goto L6a
            r0.setVisibility(r3)
        L6a:
            com.bytedance.dux.text.DuxTextView r5 = r7.imGroupLimitTitleTv
            if (r5 == 0) goto L99
            android.content.Context r4 = r7.getContext()
            if (r4 == 0) goto La9
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            X.0xnV r0 = r7.viewModel
            if (r0 == 0) goto La7
            int r0 = r0.s
        L7d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r3] = r0
            int r0 = r6.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r2] = r0
            r0 = 2131837184(0x7f114100, float:1.9307556E38)
            java.lang.String r0 = r4.getString(r0, r1)
            if (r0 == 0) goto La9
        L96:
            r5.setText(r0)
        L99:
            X.0xna r0 = r7.getGroupLimitAdapter()
            r0.b = r6
            X.0xna r0 = r7.getGroupLimitAdapter()
            r0.notifyDataSetChanged()
        La6:
            return
        La7:
            r0 = 0
            goto L7d
        La9:
            java.lang.String r0 = ""
            goto L96
        Lac:
            androidx.constraintlayout.widget.ConstraintLayout r1 = r7.imGroupLimitInfoLayout
            if (r1 == 0) goto La6
            r0 = 8
            r1.setVisibility(r0)
            return
        Lb6:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog.updateLimit():void");
    }

    public final void updateDialogWithDataFail() throws Resources.NotFoundException {
        String str;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Function2<? super Integer, ? super String, Unit> function2;
        int i;
        String str2;
        updateGroupVerifyInfoWithCode(false);
        ViewGroup viewGroup = this.contentLayout;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            return;
        }
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        String string = null;
        if (abstractC1837100xnV != null) {
            str = abstractC1837100xnV.B;
        } else {
            str = null;
        }
        String str3 = "";
        if (!TextUtils.isEmpty(str)) {
            Context context = getContext();
            AbstractC1837100xnV abstractC1837100xnV2 = this.viewModel;
            if (abstractC1837100xnV2 != null) {
                string = abstractC1837100xnV2.B;
            }
            C1745020vOz.LJIIIIZZ(context, string, 0, 12);
        } else {
            Context context2 = getContext();
            C1836850xn6 c1836850xn6 = this.enterGroupDelegate;
            if (c1836850xn6 != null) {
                AbstractC1837100xnV abstractC1837100xnV3 = this.viewModel;
                if (abstractC1837100xnV3 == null || (mutableLiveData = abstractC1837100xnV3.E) == null || (value = mutableLiveData.getValue()) == null) {
                    string = "";
                } else if (value.intValue() != 2 && value.intValue() != 7) {
                    string = c1836850xn6.LIZ.getResources().getString(R.string.__res_0x7f1145f0);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = c1836850xn6.LIZ.getResources().getString(R.string.__res_0x7f1140e9);
                    Intrinsics.checkNotNull(string);
                }
            }
            C1745020vOz.LJIIIIZZ(context2, string, 0, 12);
        }
        dismissAllowingStateLoss();
        C1837050xnQ c1837050xnQ = this.dialogParams;
        if (c1837050xnQ == null || (function2 = c1837050xnQ.LJJIJL) == null) {
            return;
        }
        AbstractC1837100xnV abstractC1837100xnV4 = this.viewModel;
        if (abstractC1837100xnV4 != null) {
            i = abstractC1837100xnV4.A;
        } else {
            i = -1002;
        }
        Integer numValueOf = Integer.valueOf(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify info fail: ");
        AbstractC1837100xnV abstractC1837100xnV5 = this.viewModel;
        if (abstractC1837100xnV5 != null && (str2 = abstractC1837100xnV5.B) != null) {
            str3 = str2;
        }
        sb.append(str3);
        function2.invoke(numValueOf, StringBuilderCache.release(sb));
    }

    private final void initViewRefs() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtStatusView dmtStatusView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        RemoteImageView remoteImageView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxTextView duxTextView4;
        AvatarImageView avatarImageView;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        DuxTextView duxTextView5;
        RecyclerView recyclerView;
        DuxTextView duxTextView6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View rootView = getRootView();
        ImageView imageView = null;
        if (rootView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.k9k);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.statusBgView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.k9l);
        } else {
            dmtStatusView = null;
        }
        this.statusView = dmtStatusView;
        View rootView3 = getRootView();
        if (rootView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.q_u)) != null) {
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View rootView4 = getRootView();
        if (rootView4 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.k8__res_0x7f0a4c13);
        } else {
            viewGroup = null;
        }
        this.contentLayout = viewGroup;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        View rootView5 = getRootView();
        if (rootView5 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView5, R.id.k89);
        } else {
            viewGroup2 = null;
        }
        this.contentLayoutType1 = viewGroup2;
        View rootView6 = getRootView();
        if (rootView6 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView6, R.id.k86);
        } else {
            remoteImageView = null;
        }
        this.imGroupAvatarIv = remoteImageView;
        View rootView7 = getRootView();
        if (rootView7 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView7, R.id.k9c);
        } else {
            duxTextView = null;
        }
        this.imGroupNameTv = duxTextView;
        View rootView8 = getRootView();
        if (rootView8 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView8, R.id.k9b);
        } else {
            duxTextView2 = null;
        }
        this.imGroupMemberTv = duxTextView2;
        View rootView9 = getRootView();
        if (rootView9 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView9, R.id.k8_);
        } else {
            duxTextView3 = null;
        }
        this.imGroupDescTv = duxTextView3;
        View rootView10 = getRootView();
        if (rootView10 != null) {
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView10, R.id.k9g);
        } else {
            duxTextView4 = null;
        }
        this.imGroupOwnerName = duxTextView4;
        View rootView11 = getRootView();
        if (rootView11 != null) {
            avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView11, R.id.k9e);
        } else {
            avatarImageView = null;
        }
        this.imGroupOwnerIv = avatarImageView;
        View rootView12 = getRootView();
        if (rootView12 != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView12, R.id.k9f);
        } else {
            constraintLayout = null;
        }
        this.imGroupOwnerLayout = constraintLayout;
        View rootView13 = getRootView();
        if (rootView13 != null) {
            constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView13, R.id.k8__res_0x7f0a4c15);
        } else {
            constraintLayout2 = null;
        }
        this.imGroupLimitInfoLayout = constraintLayout2;
        View rootView14 = getRootView();
        if (rootView14 != null) {
            duxTextView5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView14, R.id.k9a);
        } else {
            duxTextView5 = null;
        }
        this.imGroupLimitTitleTv = duxTextView5;
        View rootView15 = getRootView();
        if (rootView15 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView15, R.id.k8__res_0x7f0a4c16);
        } else {
            recyclerView = null;
        }
        this.imGroupLimitRv = recyclerView;
        View rootView16 = getRootView();
        if (rootView16 != null) {
            duxTextView6 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView16, R.id.k88);
        } else {
            duxTextView6 = null;
        }
        this.confirmBtn = duxTextView6;
        Lazy lazy = ImJoinGroupReportSettings.LIZ;
        if (((Boolean) ImJoinGroupReportSettings.LIZ.getValue()).booleanValue()) {
            View rootView17 = getRootView();
            if (rootView17 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView17, R.id.k9j);
            }
            this.imGroupReportIv = imageView;
            if (imageView != null) {
                C1707880uR5.LJFF(imageView);
            }
        }
        RecyclerView recyclerView2 = this.imGroupLimitRv;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        RecyclerView recyclerView3 = this.imGroupLimitRv;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(getGroupLimitAdapter());
        }
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        DuxTextView duxTextView7 = this.confirmBtn;
        if (duxTextView7 != null) {
            this.enterGroupDelegate = instanceEnterGroupDelegate(duxTextView7);
        }
    }

    private final void updateAvatarInfo() {
        String conversationId;
        String ownerAvatarUrl;
        GroupOwnerInfo groupOwner;
        GroupOwnerInfo groupOwner2;
        String groupAvatar;
        String groupAvatar2;
        String secondGroupAvatar;
        String secondGroupAvatar2;
        GroupVerifyInfo vmGroupVerifyInfo;
        String groupAvatar3;
        String groupAvatar4;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        GroupVerifyInfo vmGroupVerifyInfo2 = getVmGroupVerifyInfo();
        String ownerAvatarUrl2 = null;
        if (vmGroupVerifyInfo2 != null) {
            conversationId = vmGroupVerifyInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        RemoteImageView remoteImageView = this.imGroupAvatarIv;
        if (remoteImageView != null) {
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
            boolean z = false;
            if (ABImGroupAvatarOptimize.LIZ() && (vmGroupVerifyInfo = getVmGroupVerifyInfo()) != null && (groupAvatar3 = vmGroupVerifyInfo.getGroupAvatar()) != null && groupAvatar3.length() != 0) {
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                RoundingParams roundingParams = new RoundingParams();
                GroupVerifyInfo vmGroupVerifyInfo3 = getVmGroupVerifyInfo();
                if (vmGroupVerifyInfo3 != null && vmGroupVerifyInfo3.getNeedCropIcon()) {
                    z = true;
                }
                roundingParams.setRoundAsCircle(z);
                hierarchy.setRoundingParams(roundingParams);
                GroupVerifyInfo vmGroupVerifyInfo4 = getVmGroupVerifyInfo();
                if (vmGroupVerifyInfo4 != null) {
                    groupAvatar4 = vmGroupVerifyInfo4.getGroupAvatar();
                } else {
                    groupAvatar4 = null;
                }
                frescoLoadParams.LIZLLL = groupAvatar4;
            } else {
                GroupVerifyInfo vmGroupVerifyInfo5 = getVmGroupVerifyInfo();
                if (vmGroupVerifyInfo5 != null && (secondGroupAvatar = vmGroupVerifyInfo5.getSecondGroupAvatar()) != null && secondGroupAvatar.length() != 0) {
                    GroupVerifyInfo vmGroupVerifyInfo6 = getVmGroupVerifyInfo();
                    if (vmGroupVerifyInfo6 != null) {
                        secondGroupAvatar2 = vmGroupVerifyInfo6.getSecondGroupAvatar();
                    } else {
                        secondGroupAvatar2 = null;
                    }
                    frescoLoadParams.LIZLLL = secondGroupAvatar2;
                } else {
                    GroupVerifyInfo vmGroupVerifyInfo7 = getVmGroupVerifyInfo();
                    if (vmGroupVerifyInfo7 != null && (groupAvatar = vmGroupVerifyInfo7.getGroupAvatar()) != null && groupAvatar.length() != 0) {
                        GroupVerifyInfo vmGroupVerifyInfo8 = getVmGroupVerifyInfo();
                        if (vmGroupVerifyInfo8 != null) {
                            groupAvatar2 = vmGroupVerifyInfo8.getGroupAvatar();
                        } else {
                            groupAvatar2 = null;
                        }
                        frescoLoadParams.LIZLLL = groupAvatar2;
                    } else {
                        C1838770xqC.LIZ.getClass();
                        if (!TextUtils.isEmpty(C1835430xko.LIZ(conversationLJII))) {
                            frescoLoadParams.LIZLLL = C1835430xko.LIZ(conversationLJII);
                        }
                    }
                }
            }
            frescoLoadParams.setCallerId("cause_IMEnterGroupDialog1");
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
        FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.imGroupOwnerIv);
        GroupVerifyInfo vmGroupVerifyInfo9 = getVmGroupVerifyInfo();
        if (vmGroupVerifyInfo9 != null && (groupOwner2 = vmGroupVerifyInfo9.getGroupOwner()) != null) {
            ownerAvatarUrl = groupOwner2.getOwnerAvatarUrl();
        } else {
            ownerAvatarUrl = null;
        }
        if (!TextUtils.isEmpty(ownerAvatarUrl)) {
            GroupVerifyInfo vmGroupVerifyInfo10 = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo10 != null && (groupOwner = vmGroupVerifyInfo10.getGroupOwner()) != null) {
                ownerAvatarUrl2 = groupOwner.getOwnerAvatarUrl();
            }
            frescoLoadParams2.LIZLLL = ownerAvatarUrl2;
        }
        frescoLoadParams2.setCallerId("cause_IMEnterGroupDialog2");
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x013d A[PHI: r1
      0x013d: PHI (r1v18 java.lang.String) = (r1v16 java.lang.String), (r1v19 java.lang.String) binds: [B:114:0x013b, B:112:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logGroupApplyPanelClickEvent() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog.logGroupApplyPanelClickEvent():void");
    }

    public final void setConfirmBtn(DuxTextView duxTextView) {
        this.confirmBtn = duxTextView;
    }

    public final void setDialogParams(C1837050xnQ c1837050xnQ) {
        this.dialogParams = c1837050xnQ;
    }

    public final void setEnterGroupDelegate(C1836850xn6 c1836850xn6) {
        this.enterGroupDelegate = c1836850xn6;
    }

    public final void setViewModel(AbstractC1837100xnV abstractC1837100xnV) {
        this.viewModel = abstractC1837100xnV;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.BaseEnterGroupDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    private final C1836850xn6 instanceEnterGroupDelegate(DuxTextView duxTextView) {
        return new C1836850xn6(duxTextView, new ALambdaS867S0100000_36(this, 321));
    }

    public final void applyToEnterGroup(String str) {
        String str2;
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null) {
            str2 = abstractC1837100xnV.b;
        } else {
            str2 = null;
        }
        enterGroup(str2, str);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.startTime = Long.valueOf(SystemClock.elapsedRealtime());
        initViewModel();
        this.panelUUid = UUID.randomUUID().toString();
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null) {
            abstractC1837100xnV.ql1(false, false);
        }
    }

    public final void reserveGroup(boolean z) {
        RequestControl.ControlType controlType;
        String ownerSecUid;
        GroupOwnerInfo groupOwner;
        if (z) {
            controlType = RequestControl.ControlType.CancelLast;
        } else {
            controlType = RequestControl.ControlType.CancelThis;
        }
        JoinApi joinApi = C1836790xn0.LIZ;
        GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
        String str = null;
        if (vmGroupVerifyInfo != null && (groupOwner = vmGroupVerifyInfo.getGroupOwner()) != null) {
            ownerSecUid = groupOwner.getOwnerSecUid();
        } else {
            ownerSecUid = null;
        }
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null) {
            str = abstractC1837100xnV.a;
        }
        C1831510xeU.LIZJ(joinApi.groupReserve(ownerSecUid, C522410KUa.LJ(str), 2), new ApiObserver<FansGroupReserveResponse>() { // from class: X.0xn9
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(FansGroupReserveResponse fansGroupReserveResponse) {
                int iIntValue;
                String str2;
                Integer numLJJLIIIJLJLI;
                FansGroupReserveResponse fansGroupReserveResponse2 = fansGroupReserveResponse;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reserveGroup success reserveStatus = ");
                if (fansGroupReserveResponse2 != null && (numLJJLIIIJLJLI = fansGroupReserveResponse2.LJJLIIIJLJLI()) != null) {
                    iIntValue = numLJJLIIIJLJLI.intValue();
                } else {
                    iIntValue = -1;
                }
                sb.append(iIntValue);
                sb.append(" mConversationId ");
                AbstractC1837100xnV viewModel = this.d.getViewModel();
                if (viewModel == null || (str2 = viewModel.a) == null) {
                    str2 = "";
                }
                sb.append(str2);
                IMLog.i(StringBuilderCache.release(sb));
                this.d.handleReserveResponse(fansGroupReserveResponse2);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                String str2;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reserveGroup failure mConversationId ");
                AbstractC1837100xnV viewModel = this.d.getViewModel();
                if (viewModel == null || (str2 = viewModel.a) == null) {
                    str2 = "";
                }
                sb.append(str2);
                IMLog.i(StringBuilderCache.release(sb));
                C1745020vOz.LJII(this.d.getContext(), R.string.__res_0x7f116154, 0, 12);
            }
        }, new RequestControl("IMEnterGroupDialog", controlType));
    }

    public final void handleReserveResponse(FansGroupReserveResponse fansGroupReserveResponse) {
        Integer numLJJLIIIJLJLI;
        if (fansGroupReserveResponse != null) {
            numLJJLIIIJLJLI = fansGroupReserveResponse.LJJLIIIJLJLI();
        } else {
            numLJJLIIIJLJLI = null;
        }
        if (numLJJLIIIJLJLI != null) {
            if (numLJJLIIIJLJLI.intValue() == 0) {
                C1745020vOz.LJII(getContext(), R.string.__res_0x7f113f75, 0, 12);
                AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
                if (abstractC1837100xnV != null) {
                    if (abstractC1837100xnV.A == 7822) {
                        abstractC1837100xnV.E.setValue(7823);
                    } else {
                        abstractC1837100xnV.E.setValue(7825);
                    }
                }
                C1836850xn6 c1836850xn6 = this.enterGroupDelegate;
                if (c1836850xn6 != null) {
                    c1836850xn6.LJ = "";
                    return;
                }
                return;
            }
            if (numLJJLIIIJLJLI.intValue() == 2) {
                C1745020vOz.LJII(getContext(), R.string.__res_0x7f113f6f, 0, 12);
                return;
            }
        }
        C1745020vOz.LJII(getContext(), R.string.__res_0x7f113f70, 0, 12);
    }

    public final void startGroupChat(boolean z) {
        Function2<? super Integer, ? super String, Unit> function2;
        EnterChatParamsV2 enterChatParamsV2Bl1;
        MutableLiveData<Integer> mutableLiveData;
        AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null && (mutableLiveData = abstractC1837100xnV.E) != null) {
            mutableLiveData.setValue(12);
        }
        if (z) {
            C1745020vOz.LIZLLL(getContext(), R.string.__res_0x7f113ed2);
        }
        C1837050xnQ c1837050xnQ = this.dialogParams;
        if (c1837050xnQ != null && c1837050xnQ.LJJIIZI) {
            AObjectS326S0100000_36 aObjectS326S0100000_36 = new AObjectS326S0100000_36(this, 1);
            AbstractC1837100xnV abstractC1837100xnV2 = this.viewModel;
            if (abstractC1837100xnV2 != null && (enterChatParamsV2Bl1 = abstractC1837100xnV2.bl1()) != null) {
                C1754270vdu.LIZIZ().LJJLIIIJJI(getContext(), enterChatParamsV2Bl1, aObjectS326S0100000_36);
            }
        }
        if (shouldDismissAfterCallStartChat()) {
            dismissAllowingStateLoss();
            C1837050xnQ c1837050xnQ2 = this.dialogParams;
            if (c1837050xnQ2 != null && (function2 = c1837050xnQ2.LJJIJL) != null) {
                function2.invoke(0, "join group success and enter chat");
            }
        }
    }

    private final void updateGroupVerifyInfoWithCode(boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        MutableLiveData<Integer> mutableLiveData;
        C1836850xn6 c1836850xn6;
        String joinText;
        C1836850xn6 c1836850xn62;
        String string;
        String joinText2;
        String inviterUserId;
        AbstractC1837100xnV abstractC1837100xnV;
        GroupVerifyInfo groupVerifyInfo;
        String groupQuestion;
        AbstractC1837100xnV abstractC1837100xnV2 = this.viewModel;
        String str2 = null;
        if (abstractC1837100xnV2 != null) {
            numValueOf = Integer.valueOf(abstractC1837100xnV2.A);
        } else {
            numValueOf = null;
        }
        if (this.enterGroupDelegate != null) {
            numValueOf2 = Integer.valueOf(C1836850xn6.LIZ(1, numValueOf));
        } else {
            numValueOf2 = null;
        }
        if (z) {
            if (numValueOf2 == null || numValueOf2.intValue() != 12) {
                GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
                if (vmGroupVerifyInfo != null) {
                    inviterUserId = vmGroupVerifyInfo.getInviterUserId();
                } else {
                    inviterUserId = null;
                }
                if (TextUtils.equals(inviterUserId, C0FQE.LIZIZ().getUid())) {
                    numValueOf2 = 8;
                }
            }
            C1836850xn6 c1836850xn63 = this.enterGroupDelegate;
            if (c1836850xn63 != null && numValueOf2 != null) {
                numValueOf2.intValue();
                if (c1836850xn63.LJFF.contains(numValueOf2) && (abstractC1837100xnV = this.viewModel) != null && (groupVerifyInfo = abstractC1837100xnV.D) != null && (groupQuestion = groupVerifyInfo.getGroupQuestion()) != null && groupQuestion.length() != 0) {
                    numValueOf2 = 7826;
                }
            }
        } else if (numValueOf2 != null && numValueOf2.intValue() == 1) {
            numValueOf2 = 6;
        }
        setDefaultButtonText();
        C1836850xn6 c1836850xn64 = this.enterGroupDelegate;
        if (c1836850xn64 != null) {
            GroupVerifyInfo vmGroupVerifyInfo2 = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo2 != null) {
                joinText2 = vmGroupVerifyInfo2.getJoinText();
            } else {
                joinText2 = null;
            }
            c1836850xn64.LJ = joinText2;
        }
        if (isShareVideoScene()) {
            GroupVerifyInfo vmGroupVerifyInfo3 = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo3 != null) {
                joinText = vmGroupVerifyInfo3.getJoinText();
            } else {
                joinText = null;
            }
            if (TextUtils.isEmpty(joinText) && (c1836850xn62 = this.enterGroupDelegate) != null) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f113eca);
                } else {
                    string = null;
                }
                c1836850xn62.LJ = string;
            }
        }
        C1837050xnQ c1837050xnQ = this.dialogParams;
        if (c1837050xnQ != null) {
            str = c1837050xnQ.LJJIJIIJI;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && (c1836850xn6 = this.enterGroupDelegate) != null) {
            C1837050xnQ c1837050xnQ2 = this.dialogParams;
            if (c1837050xnQ2 != null) {
                str2 = c1837050xnQ2.LJJIJIIJI;
            }
            c1836850xn6.LJ = str2;
        }
        AbstractC1837100xnV abstractC1837100xnV3 = this.viewModel;
        if (abstractC1837100xnV3 != null && (mutableLiveData = abstractC1837100xnV3.E) != null) {
            mutableLiveData.setValue(numValueOf2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewRefs();
        initClickListener();
        initLiveDataObserver();
        EventCenter.registerJsEventSubscriber("subscription.jonivip", this.jsEventSubscriber);
    }

    public final boolean isShieldToast(int i, IMError iMError) {
        String checkMsg;
        int iIntValue;
        long check;
        List<Long> listLIZ;
        Integer statusCode;
        Lazy lazy = AddGroupShieldToastSetting.LIZIZ;
        if (!((Map) lazy.getValue()).containsKey(String.valueOf(i))) {
            return false;
        }
        String key = String.valueOf(i);
        Intrinsics.checkNotNullParameter(key, "key");
        C2018707ok c2018707ok = (C2018707ok) GsonUtil.LJII(C2018707ok.class, FormatExtensionKtKt.toJSONString(((Map) lazy.getValue()).get(key)));
        if (c2018707ok == null) {
            c2018707ok = AddGroupShieldToastSetting.LIZ.get(key);
        }
        if (iMError != null) {
            checkMsg = iMError.getCheckMsg();
        } else {
            checkMsg = null;
        }
        CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJII(CheckMsgInfo.class, checkMsg);
        if (checkMsgInfo != null && (statusCode = checkMsgInfo.getStatusCode()) != null) {
            iIntValue = statusCode.intValue();
        } else {
            iIntValue = 0;
        }
        if (iMError != null) {
            check = iMError.getCheck();
        } else {
            check = 0;
        }
        if (c2018707ok == null) {
            return false;
        }
        List<Integer> listLIZIZ = c2018707ok.LIZIZ();
        if ((listLIZIZ == null || !listLIZIZ.contains(Integer.valueOf(iIntValue))) && ((listLIZ = c2018707ok.LIZ()) == null || !listLIZ.contains(Long.valueOf(check)))) {
            return false;
        }
        return true;
    }

    private final void enterGroup(String str, final String str2) {
        Map<String, String> map;
        Integer value;
        String str3;
        String strLJJJLZIJ;
        Map<String, String> map2;
        HashMap<String, String> joinExt;
        String ticket;
        String groupType;
        String groupCreateType;
        String inviterUserId;
        String groupEntryLimit;
        String groupName;
        String logTagsString;
        String groupCategory;
        String groupTypeNew;
        this.joinGroupProcessData.LIZIZ = true;
        final AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
        if (abstractC1837100xnV != null) {
            String str4 = this.groupAnswer;
            C1837050xnQ c1837050xnQ = this.dialogParams;
            String groupCreateType2 = null;
            if (c1837050xnQ != null) {
                map = c1837050xnQ.LJIIIZ;
            } else {
                map = null;
            }
            Integer value2 = abstractC1837100xnV.E.getValue();
            int i = 0;
            if ((value2 != null && value2.intValue() == 9) || ((value = abstractC1837100xnV.E.getValue()) != null && value.intValue() == 7826)) {
                if (str4 != null && str4.length() != 0) {
                    str3 = "apply_with_answer";
                } else {
                    str3 = "apply";
                }
            } else {
                str3 = "join";
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            String str5 = "";
            if (conversationLJII == null) {
                strLJJJLZIJ = "";
            } else {
                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            }
            Bundle bundle = abstractC1837100xnV.v;
            if (bundle != null) {
                bundle.getString("enter_from");
            }
            String str6 = abstractC1837100xnV.a;
            if (str6 != null) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("to_conversation_id", str6);
                c1849320y7D.LJJIFFI("from_group_type", strLJJJLZIJ);
                c1849320y7D.LJJIFFI("enter_from", abstractC1837100xnV.LLLZZIL());
                GroupVerifyInfo groupVerifyInfo = abstractC1837100xnV.D;
                if (groupVerifyInfo != null) {
                    groupType = groupVerifyInfo.getGroupType();
                } else {
                    groupType = null;
                }
                c1849320y7D.LJJIFFI("group_type", groupType);
                c1849320y7D.LJJIFFI("button_type", str3);
                c1849320y7D.LJJIFFI("invite_from", abstractC1837100xnV.l);
                c1849320y7D.LJJIFFI("previous_page", abstractC1837100xnV.el1());
                GroupVerifyInfo groupVerifyInfo2 = abstractC1837100xnV.D;
                if (groupVerifyInfo2 != null) {
                    groupCreateType = groupVerifyInfo2.getGroupCreateType();
                } else {
                    groupCreateType = null;
                }
                c1849320y7D.LJJIFFI("group_create_type", groupCreateType);
                GroupVerifyInfo groupVerifyInfo3 = abstractC1837100xnV.D;
                if (groupVerifyInfo3 == null || (inviterUserId = groupVerifyInfo3.getInviterUserId()) == null) {
                    inviterUserId = "";
                }
                c1849320y7D.LJJIFFI("from_user_id", inviterUserId);
                GroupVerifyInfo groupVerifyInfo4 = abstractC1837100xnV.D;
                if (groupVerifyInfo4 != null) {
                    groupEntryLimit = groupVerifyInfo4.getGroupEntryLimit();
                } else {
                    groupEntryLimit = null;
                }
                c1849320y7D.LJJIFFI("group_threshold", groupEntryLimit);
                GroupVerifyInfo groupVerifyInfo5 = abstractC1837100xnV.D;
                if (groupVerifyInfo5 != null) {
                    groupName = groupVerifyInfo5.getGroupName();
                } else {
                    groupName = null;
                }
                c1849320y7D.LJJIFFI("group_name", groupName);
                GroupVerifyInfo groupVerifyInfo6 = abstractC1837100xnV.D;
                if (groupVerifyInfo6 != null) {
                    logTagsString = groupVerifyInfo6.getLogTagsString();
                } else {
                    logTagsString = null;
                }
                c1849320y7D.LJJIFFI("tag", logTagsString);
                String str7 = abstractC1837100xnV.e;
                if (str7 == null) {
                    str7 = "";
                }
                c1849320y7D.LJJIFFI("enter_method", str7);
                c1849320y7D.LIZ.appendParam(map);
                HashMap<String, String> mapZk1 = abstractC1837100xnV.Zk1();
                if (mapZk1 != null && (!mapZk1.isEmpty())) {
                    c1849320y7D.LJIIZILJ(mapZk1);
                }
                GroupVerifyInfo groupVerifyInfo7 = abstractC1837100xnV.D;
                if (groupVerifyInfo7 != null && (groupTypeNew = groupVerifyInfo7.getGroupTypeNew()) != null) {
                    c1849320y7D.LJJIFFI("group_create_type_new", groupTypeNew);
                }
                GroupVerifyInfo groupVerifyInfo8 = abstractC1837100xnV.D;
                if (groupVerifyInfo8 != null && (groupCategory = groupVerifyInfo8.getGroupCategory()) != null) {
                    c1849320y7D.LJJIFFI("group_category", groupCategory);
                }
                C1866710yZG.LJFF("im_apply_for_group", c1849320y7D.builder());
            }
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            final AddGroupMemberParams addGroupMemberParamsCl1 = abstractC1837100xnV.cl1();
            if (this.groupAnswer.length() > 0) {
                addGroupMemberParamsCl1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_audit_answer", this.groupAnswer)));
            }
            Pair[] pairArr = new Pair[1];
            GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo != null && (ticket = vmGroupVerifyInfo.getTicket()) != null) {
                str5 = ticket;
            }
            pairArr[0] = new Pair("ticket", str5);
            addGroupMemberParamsCl1.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
            GroupVerifyInfo vmGroupVerifyInfo2 = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo2 != null && vmGroupVerifyInfo2.getJoinExt() != null) {
                GroupVerifyInfo vmGroupVerifyInfo3 = getVmGroupVerifyInfo();
                if (vmGroupVerifyInfo3 != null) {
                    joinExt = vmGroupVerifyInfo3.getJoinExt();
                } else {
                    joinExt = null;
                }
                addGroupMemberParamsCl1.LIZ(joinExt);
            }
            C1837050xnQ c1837050xnQ2 = this.dialogParams;
            if (c1837050xnQ2 != null && (map2 = c1837050xnQ2.LJIIIZ) != null) {
                addGroupMemberParamsCl1.LJ.putAll(map2);
            }
            C1837050xnQ c1837050xnQ3 = this.dialogParams;
            if (c1837050xnQ3 != null) {
                i = c1837050xnQ3.LJIL;
            }
            addGroupMemberParamsCl1.LJIJ = i;
            GroupVerifyInfo vmGroupVerifyInfo4 = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo4 != null) {
                groupCreateType2 = vmGroupVerifyInfo4.getGroupCreateType();
            }
            addGroupMemberParamsCl1.LJIIJ = groupCreateType2;
            String sceneType = getSceneType();
            String str8 = this.panelUUid;
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            if (!TextUtils.isEmpty(sceneType)) {
                addGroupMemberParamsCl1.LJIILLIIL = sceneType;
                addGroupMemberParamsCl1.LJIIZILJ = str8;
            }
            addGroupMemberParamsCl1.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0xnD
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    String statusMsg;
                    Long lValueOf;
                    String checkMsg;
                    boolean z;
                    Function2<? super Integer, ? super String, Unit> function2;
                    String statusMsg2;
                    Function1<? super IMError, Unit> function1;
                    Integer numValueOf3;
                    String string;
                    CharSequence text;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupInviteDialog enterGroup failed: ");
                    Integer shareChannel = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", ");
                    if (iMError != null) {
                        numValueOf2 = Integer.valueOf(iMError.getStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    sb.append(", ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb.append(statusMsg);
                    sb.append(", ");
                    if (iMError != null) {
                        lValueOf = Long.valueOf(iMError.getCheck());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(", ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    } else {
                        checkMsg = null;
                    }
                    sb.append(checkMsg);
                    IMLog.i(StringBuilderCache.release(sb));
                    boolean zIsShieldToast = this.a.isShieldToast(addGroupMemberParamsCl1.LIZJ, iMError);
                    Context context = this.a.getContext();
                    C1837050xnQ dialogParams = this.a.getDialogParams();
                    if (dialogParams != null && !dialogParams.LJJIIZ && !zIsShieldToast) {
                        z = true;
                    } else {
                        z = false;
                    }
                    CheckMsgInfo checkMsgInfoLIZJ = C398470Fd4.LIZJ(context, iMError, z);
                    C1835800xlP.LJ(checkMsgInfoLIZJ, iMError);
                    String str9 = "";
                    if (checkMsgInfoLIZJ != null) {
                        IMEnterGroupDialog iMEnterGroupDialog = this.a;
                        AbstractC1837100xnV abstractC1837100xnV2 = abstractC1837100xnV;
                        String str10 = str2;
                        try {
                            C1836850xn6 enterGroupDelegate = iMEnterGroupDialog.getEnterGroupDelegate();
                            if (enterGroupDelegate != null) {
                                String showText = checkMsgInfoLIZJ.getShowText();
                                if (showText == null) {
                                    showText = "";
                                }
                                enterGroupDelegate.LJ = showText;
                            }
                            MutableLiveData<Integer> mutableLiveData = abstractC1837100xnV2.E;
                            if (iMEnterGroupDialog.getEnterGroupDelegate() != null) {
                                numValueOf3 = Integer.valueOf(C1836850xn6.LIZ(11, checkMsgInfoLIZJ.getStatusCode()));
                            } else {
                                numValueOf3 = null;
                            }
                            mutableLiveData.setValue(numValueOf3);
                            GroupVerifyInfo vmGroupVerifyInfo5 = iMEnterGroupDialog.getVmGroupVerifyInfo();
                            if (vmGroupVerifyInfo5 != null) {
                                shareChannel = vmGroupVerifyInfo5.getShareChannel();
                            }
                            abstractC1837100xnV2.jl1(shareChannel, checkMsgInfoLIZJ.toString());
                            Integer statusCode = checkMsgInfoLIZJ.getStatusCode();
                            DuxTextView confirmBtn = iMEnterGroupDialog.getConfirmBtn();
                            if (confirmBtn == null || (text = confirmBtn.getText()) == null || (string = text.toString()) == null) {
                                string = "";
                            }
                            abstractC1837100xnV2.il1(statusCode, string, str10);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.di.IMEnterGroupDialog$enterGroup$1$1$2", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    C1837050xnQ dialogParams2 = this.a.getDialogParams();
                    if (dialogParams2 != null && (function1 = dialogParams2.LJIJJLI) != null) {
                        function1.invoke(iMError);
                    }
                    abstractC1837100xnV.fl1(false);
                    C1837050xnQ dialogParams3 = this.a.getDialogParams();
                    if (dialogParams3 != null && dialogParams3.LJJIJ) {
                        this.a.dismissAllowingStateLoss();
                        C1837050xnQ dialogParams4 = this.a.getDialogParams();
                        if (dialogParams4 != null && (function2 = dialogParams4.LJJIJL) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("join group fail: ");
                            if (iMError != null && (statusMsg2 = iMError.getStatusMsg()) != null) {
                                str9 = statusMsg2;
                            }
                            sb2.append(str9);
                            function2.invoke(-1004, StringBuilderCache.release(sb2));
                        }
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(List<? extends Member> list, IMError iMError) {
                    String str9;
                    boolean z;
                    Integer shareChannel;
                    Function1<? super IMError, Unit> function1;
                    CharSequence text;
                    String string;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupInviteDialog enterGroup success with info mConversationId ");
                    AbstractC1837100xnV viewModel = this.a.getViewModel();
                    String str10 = "";
                    if (viewModel == null || (str9 = viewModel.a) == null) {
                        str9 = "";
                    }
                    sb.append(str9);
                    IMLog.i(StringBuilderCache.release(sb));
                    IMEnterGroupDialog iMEnterGroupDialog = this.a;
                    iMEnterGroupDialog.joinGroupSuccess = true;
                    boolean zIsShieldToast = iMEnterGroupDialog.isShieldToast(addGroupMemberParamsCl1.LIZJ, iMError);
                    IMEnterGroupDialog iMEnterGroupDialog2 = this.a;
                    C1837050xnQ dialogParams = iMEnterGroupDialog2.getDialogParams();
                    if (dialogParams != null && !dialogParams.LJJIIZ && !zIsShieldToast) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iMEnterGroupDialog2.startGroupChat(z);
                    C1835800xlP.LIZLLL(iMError);
                    AbstractC1837100xnV abstractC1837100xnV2 = abstractC1837100xnV;
                    GroupVerifyInfo vmGroupVerifyInfo5 = this.a.getVmGroupVerifyInfo();
                    if (vmGroupVerifyInfo5 != null) {
                        shareChannel = vmGroupVerifyInfo5.getShareChannel();
                    } else {
                        shareChannel = null;
                    }
                    abstractC1837100xnV2.jl1(shareChannel, "success");
                    AbstractC1837100xnV abstractC1837100xnV3 = abstractC1837100xnV;
                    DuxTextView confirmBtn = this.a.getConfirmBtn();
                    if (confirmBtn != null && (text = confirmBtn.getText()) != null && (string = text.toString()) != null) {
                        str10 = string;
                    }
                    abstractC1837100xnV3.il1(0, str10, str2);
                    abstractC1837100xnV.fl1(true);
                    C1837050xnQ dialogParams2 = this.a.getDialogParams();
                    if (dialogParams2 != null && (function1 = dialogParams2.LJIJJLI) != null) {
                        function1.invoke(iMError);
                    }
                }
            };
            interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParamsCl1);
        }
    }

    private final void adjustText(TextView textView, String str, String str2) {
        if (textView != null) {
            boolean z = false;
            if (str == null || str.length() == 0) {
                str = str2;
            }
            textView.setText(str);
            if (str == null || str.length() == 0) {
                z = true;
            }
            ViewExtentionKt.LIZIZ(textView, !z);
        }
    }

    public final void showDialog(FragmentManager fragmentManager, String fragmentTag, C1837050xnQ dialogParams) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
        Intrinsics.checkNotNullParameter(dialogParams, "dialogParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialog fragmentTag = ");
        sb.append(fragmentTag);
        IMLog.i(StringBuilderCache.release(sb));
        this.dialogParams = dialogParams;
        if (!fragmentManager.isStateSaved() && !fragmentManager.isDestroyed()) {
            show(fragmentManager, fragmentTag);
        } else {
            IMLog.LIZJ("fragmentManager status is unavailable");
        }
    }

    private final void monitorPanelFirstFrame(String str, String str2, String str3, Integer num, String str4) {
        String str5;
        String strLLLZZIL;
        String groupCreateType;
        String string;
        String string2;
        String string3;
        long jLongValue;
        long jLongValue2;
        String str6;
        String strLLLZZIL2;
        String string4;
        String string5;
        Integer num2;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        String groupCreateType2;
        Long l;
        Integer num3;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        if (!this.hasUploadFirstFrame) {
            this.hasUploadFirstFrame = true;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C1836400xmN c1836400xmN = C1836400xmN.LIZIZ;
            AbstractC1837100xnV abstractC1837100xnV = this.viewModel;
            String string6 = null;
            if (abstractC1837100xnV != null) {
                str5 = abstractC1837100xnV.a;
                strLLLZZIL = abstractC1837100xnV.LLLZZIL();
            } else {
                str5 = null;
                strLLLZZIL = null;
            }
            GroupVerifyInfo vmGroupVerifyInfo = getVmGroupVerifyInfo();
            String str7 = "-100";
            if (vmGroupVerifyInfo == null || (groupCreateType = vmGroupVerifyInfo.getGroupCreateType()) == null) {
                groupCreateType = "-100";
            }
            AbstractC1837100xnV abstractC1837100xnV2 = this.viewModel;
            if (abstractC1837100xnV2 != null && (mutableLiveData2 = abstractC1837100xnV2.E) != null && (value2 = mutableLiveData2.getValue()) != null) {
                string = value2.toString();
            } else {
                string = null;
            }
            String strValueOf = String.valueOf(getDialogType());
            AbstractC1837100xnV abstractC1837100xnV3 = this.viewModel;
            if (abstractC1837100xnV3 != null) {
                string2 = Integer.valueOf(abstractC1837100xnV3.A).toString();
            } else {
                string2 = null;
            }
            AbstractC1837100xnV abstractC1837100xnV4 = this.viewModel;
            if (abstractC1837100xnV4 != null && (num3 = abstractC1837100xnV4.f3807t) != null) {
                string3 = num3.toString();
            } else {
                string3 = null;
            }
            Long l2 = this.startTime;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = jElapsedRealtime;
            }
            long j = jElapsedRealtime - jLongValue;
            AbstractC1837100xnV abstractC1837100xnV5 = this.viewModel;
            if (abstractC1837100xnV5 != null && (l = abstractC1837100xnV5.I) != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = jElapsedRealtime;
            }
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(jElapsedRealtime - jLongValue2);
            c1836400xmN.getClass();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", strLLLZZIL);
            c1849320y7D.LJJIFFI("cid", str5);
            c1849320y7D.LJJIFFI("conversation_id", str5);
            c1849320y7D.LJJIFFI("group_create_type", groupCreateType);
            c1849320y7D.LJI(lValueOf, "duration");
            c1849320y7D.LJI(lValueOf2, "verify_duration");
            c1849320y7D.LJJIFFI("join_panel_type", strValueOf);
            c1849320y7D.LJJIFFI("is_cancel", str);
            c1849320y7D.LJJIFFI("secret_type", string3);
            c1849320y7D.LJJIFFI("is_timeout", str3);
            c1849320y7D.LJJIFFI("is_success", str2);
            c1849320y7D.LJI(num, "status_code");
            c1849320y7D.LJJIFFI("status_message", str4);
            c1849320y7D.LJJIFFI("btn_type", string);
            c1849320y7D.LJJIFFI("btn_status", string2);
            C1866710yZG.LJFF("im_group_join_panel_prepare", c1849320y7D.builder());
            AbstractC1837100xnV abstractC1837100xnV6 = this.viewModel;
            if (abstractC1837100xnV6 != null) {
                str6 = abstractC1837100xnV6.a;
                strLLLZZIL2 = abstractC1837100xnV6.LLLZZIL();
            } else {
                str6 = null;
                strLLLZZIL2 = null;
            }
            GroupVerifyInfo vmGroupVerifyInfo2 = getVmGroupVerifyInfo();
            if (vmGroupVerifyInfo2 != null && (groupCreateType2 = vmGroupVerifyInfo2.getGroupCreateType()) != null) {
                str7 = groupCreateType2;
            }
            AbstractC1837100xnV abstractC1837100xnV7 = this.viewModel;
            if (abstractC1837100xnV7 != null && (mutableLiveData = abstractC1837100xnV7.E) != null && (value = mutableLiveData.getValue()) != null) {
                string4 = value.toString();
            } else {
                string4 = null;
            }
            String strValueOf2 = String.valueOf(getDialogType());
            AbstractC1837100xnV abstractC1837100xnV8 = this.viewModel;
            if (abstractC1837100xnV8 != null) {
                string5 = Integer.valueOf(abstractC1837100xnV8.A).toString();
            } else {
                string5 = null;
            }
            AbstractC1837100xnV abstractC1837100xnV9 = this.viewModel;
            if (abstractC1837100xnV9 != null && (num2 = abstractC1837100xnV9.f3807t) != null) {
                string6 = num2.toString();
            }
            C1836400xmN.LIZIZ(str6, strLLLZZIL2, str7, getSceneType(), strValueOf2, str, str3, str2, string6, string5, string4);
        }
    }

    public static /* synthetic */ void monitorPanelFirstFrame$default(IMEnterGroupDialog iMEnterGroupDialog, String str, String str2, String str3, Integer num, String str4, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "0";
            }
            if ((i & 2) != 0) {
                str2 = "0";
            }
            if ((i & 4) != 0) {
                str3 = "0";
            }
            if ((i & 8) != 0) {
                num = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            iMEnterGroupDialog.monitorPanelFirstFrame(str, str2, str3, num, str4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitorPanelFirstFrame");
    }
}
