package com.ss.android.ugc.aweme.favorites.ui.video.sub;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FavoritePrivacyToggleDialog extends BottomSheetDialog {
    public DmtTextView cancelBtn;
    public final Function0<Unit> cancelCallback;
    public final boolean changToPrivate;
    public DmtTextView confirmBtn;
    public final Function0<Unit> confirmCallback;
    public final boolean isShareScene;

    public final void dismissDialog() {
        dismiss();
    }

    private final String getBtnChangeText() {
        return ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.FAVORITES_DETAIL_SHARE_PUBLIC);
    }

    private final void initActions() {
        DmtTextView dmtTextView = this.confirmBtn;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2023));
        }
        DmtTextView dmtTextView2 = this.cancelBtn;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2024));
        }
    }

    private final void initView() {
        TextView textView;
        String str;
        TextView textView2;
        String strLIZ;
        View viewFindViewById = findViewById(R.id.desc);
        TextView textView3 = null;
        if ((viewFindViewById instanceof TextView) && (textView2 = (TextView) viewFindViewById) != null) {
            if (this.changToPrivate) {
                strLIZ = ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.FAVORITES_DETAIL_MAKE_PRIVATE);
            } else if (this.isShareScene) {
                strLIZ = getBtnChangeText();
            } else {
                strLIZ = ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.FAVORITES_DETAIL_MAKE_PUBLIC);
            }
            textView2.setText(strLIZ);
        }
        View viewFindViewById2 = findViewById(R.id.c_b);
        if ((viewFindViewById2 instanceof TextView) && (textView = (TextView) viewFindViewById2) != null) {
            if (this.changToPrivate) {
                str = "确认私密";
            } else {
                str = "确认公开";
            }
            textView.setText(str);
        }
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            View viewFindViewById3 = findViewById(R.id.desc);
            if (viewFindViewById3 instanceof TextView) {
                textView3 = (TextView) viewFindViewById3;
            }
            if (textView3 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
            }
            DmtTextView dmtTextView = this.confirmBtn;
            if (dmtTextView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            DmtTextView dmtTextView2 = this.cancelBtn;
            if (dmtTextView2 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a58);
        this.confirmBtn = (DmtTextView) findViewById(R.id.c_b);
        this.cancelBtn = (DmtTextView) findViewById(R.id.cancel_btn);
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2025));
        }
        initView();
        initActions();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoritePrivacyToggleDialog(Context context, boolean z, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
        super(context, R.style.__res_0x7f120a47);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isShareScene = z;
        this.changToPrivate = z2;
        this.confirmCallback = function0;
        this.cancelCallback = function02;
    }
}
