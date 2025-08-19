package com.ss.android.ugc.aweme.opensdk.share.ui;

import X.C05YP;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS485S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class DYShareResultPopDialog extends Dialog {
    public String backText;
    public RelativeLayout mBackRelativeLayout;
    public DmtTextView mBackTextView;
    public C05YP mDYShareActionCallBack;
    public ImageView mImageView;
    public String mPlatformName;
    public String mShareResult;
    public RelativeLayout mStayRelativeLayout;
    public DmtTextView mTextView;

    public void com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CharSequence lambda$onCreate$0() {
        return getContext().getString(R.string.__res_0x7f11657c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CharSequence lambda$onCreate$1() {
        return getContext().getString(R.string.__res_0x7f11657d);
    }

    private void setThirdPlatformName() {
        this.mBackTextView = (DmtTextView) findViewById(R.id.x5i);
        if (TextUtils.isEmpty(this.backText)) {
            this.mBackTextView.setText(getContext().getResources().getString(R.string.__res_0x7f116571, this.mPlatformName));
        } else {
            this.mBackTextView.setText(this.backText);
        }
    }

    public void initFailView() {
        this.mImageView = (ImageView) findViewById(R.id.x5l);
        this.mTextView = (DmtTextView) findViewById(R.id.x5o);
        this.mImageView.setImageResource(R.drawable.__res_0x7f084aea);
        this.mTextView.setText(R.string.__res_0x7f116572);
    }

    public void initSavedView() {
        this.mImageView = (ImageView) findViewById(R.id.x5l);
        this.mTextView = (DmtTextView) findViewById(R.id.x5o);
        this.mImageView.setImageResource(R.drawable.__res_0x7f084aeb);
        this.mTextView.setText(R.string.__res_0x7f116579);
    }

    public void initSuccessView() {
        this.mImageView = (ImageView) findViewById(R.id.x5l);
        this.mTextView = (DmtTextView) findViewById(R.id.x5o);
        this.mImageView.setImageResource(R.drawable.__res_0x7f084aeb);
        this.mTextView.setText(R.string.__res_0x7f11657a);
    }

    public void setBackText(String str) {
        this.backText = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DYShareResultPopDialog dYShareResultPopDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dYShareResultPopDialog, false);
        }
        dYShareResultPopDialog.com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DYShareResultPopDialog dYShareResultPopDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dYShareResultPopDialog, true);
        }
        dYShareResultPopDialog.com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DYShareResultPopDialog dYShareResultPopDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dYShareResultPopDialog, false);
        }
        dYShareResultPopDialog.com_ss_android_ugc_aweme_opensdk_share_ui_DYShareResultPopDialog__onStop$___twin___();
    }

    public static /* synthetic */ CharSequence lambda$onCreate$2(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("留在");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d273a);
        String str = this.mShareResult;
        int iHashCode = str.hashCode();
        if (iHashCode != -2076320574) {
            if (iHashCode != -1846572353) {
                if (iHashCode == -1397149946 && str.equals("share saved")) {
                    initSavedView();
                }
            } else {
                str.equals("share fail");
            }
            initFailView();
        } else if (str.equals("share success")) {
            initSuccessView();
        } else {
            initFailView();
        }
        setThirdPlatformName();
        this.mBackRelativeLayout = (RelativeLayout) findViewById(R.id.x5h);
        this.mStayRelativeLayout = (RelativeLayout) findViewById(R.id.x5n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackRelativeLayout, new ACListenerS40S0100000_2(this, 3299));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mStayRelativeLayout, new ACListenerS40S0100000_2(this, 3300));
        final String stringAppName = AppContextManager.INSTANCE.getStringAppName();
        ((TextView) findViewById(R.id._0d0_res_0x7f0aac04)).setText((CharSequence) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.05YQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.lambda$onCreate$3(stringAppName, (CallScope) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$onCreate$3(final String str, CallScope callScope) {
        callScope.on(2, new AObjectS485S0100000_2(this, 33));
        callScope.on(3, new AObjectS485S0100000_2(this, 34));
        return callScope.onDefault(new Function0() { // from class: X.05YR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DYShareResultPopDialog.lambda$onCreate$2(str);
            }
        });
    }

    public DYShareResultPopDialog(Activity activity, String str, String str2, C05YP c05yp) {
        super(activity, R.style.__res_0x7f1209b3);
        this.mPlatformName = str;
        this.mShareResult = str2;
        this.mDYShareActionCallBack = c05yp;
    }
}
