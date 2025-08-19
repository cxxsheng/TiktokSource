package com.ss.android.ugc.aweme.im.ui;

import X.C1844460xzN;
import X.C1844750xzq;
import X.C1847420y49;
import X.C1847430y4A;
import X.C1847440y4B;
import X.C1855070yGU;
import X.C19471010zp;
import X.InterfaceC19319110bK;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.ALambdaS84S0201000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveShareDialog extends AppCompatDialog {
    public static final C1847440y4B Companion = new Object() { // from class: X.0y4B
    };
    public RemoteImageView cardImageView;
    public View closeBtn;
    public View confirmBtn;
    public DuxTextView confirmBtnTextView;
    public ViewGroup container;
    public final String convShortId;
    public final String devicePlatform;
    public final int dialogType;
    public SmartImageView groupAvatarView;
    public final C1844460xzN groupInfo;
    public boolean hasFollowed;
    public DuxTextView labelTextView;
    public final InterfaceC19319110bK mFollowPresenter;
    public DuxTextView nickNameView;
    public SmartAvatarImageView privateAvatarView;
    public final C1847420y49 privateInfo;
    public final C1847430y4A privateReflowViewConfig;
    public final String secActivityInfo;
    public DuxTextView subTitleView;
    public final PitayaTaskInfo taskInfo;
    public DuxTextView titleView;

    public final String getConvShortId() {
        return this.convShortId;
    }

    public final String getDevicePlatform() {
        return this.devicePlatform;
    }

    public final int getDialogType() {
        return this.dialogType;
    }

    public final C1844460xzN getGroupInfo() {
        return this.groupInfo;
    }

    public final C1847420y49 getPrivateInfo() {
        return this.privateInfo;
    }

    public final String getSecActivityInfo() {
        return this.secActivityInfo;
    }

    public final PitayaTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_ui_IncentiveShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView() {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.ui.IncentiveShareDialog.initView():void");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_ui_IncentiveShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (IMIncentiveMangoControlSettings.LIZ().LIZLLL()) {
            i = R.layout.__res_0x7f0d14a7;
        } else {
            i = R.layout.__res_0x7f0d14a6;
        }
        setContentView(i);
        initView();
    }

    public final void mobTokenFindClick(String str) {
        boolean zLJIJJLI = IMInternalProxy.get().getExperimentService().LJIJJLI();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", "open_to_watch");
        if (zLJIJJLI) {
            eventMapBuilderNewBuilder.appendParam("params_for_activity", "mango2025");
        }
        eventMapBuilderNewBuilder.appendParam("click_target", "open");
        eventMapBuilderNewBuilder.appendParam("from_user_id", str);
        eventMapBuilderNewBuilder.appendParam("activity_name", "incentive_chat");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.ui.IncentiveShareDialog", "com.ss.android.ugc.aweme.im.ui.IncentiveShareDialog", "mobTokenFindClick", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveShareDialog(Context context, int i, C1847420y49 c1847420y49, C1844460xzN c1844460xzN, String str, String str2, String str3, PitayaTaskInfo pitayaTaskInfo) {
        super(context, R.style.__res_0x7f120832);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dialogType = i;
        this.privateInfo = c1847420y49;
        this.groupInfo = c1844460xzN;
        this.devicePlatform = str;
        this.convShortId = str2;
        this.secActivityInfo = str3;
        this.taskInfo = pitayaTaskInfo;
        this.mFollowPresenter = C19471010zp.LIZIZ.LIZJ();
        this.privateReflowViewConfig = C1844750xzq.LIZ().LJIIZILJ();
    }

    public final void onClickShareDialog(Context context, int i, C1847420y49 c1847420y49, C1844460xzN c1844460xzN, String str, String str2, String str3, PitayaTaskInfo pitayaTaskInfo) {
        C1855070yGU.LIZIZ.LJFF().LJIJ(context, i, c1847420y49, c1844460xzN, str, str2, str3, pitayaTaskInfo, new ALambdaS867S0100000_36(this, 821), new ALambdaS84S0201000_36(i, this, context, 2));
    }
}
