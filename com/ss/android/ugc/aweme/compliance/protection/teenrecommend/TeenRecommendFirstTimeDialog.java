package com.ss.android.ugc.aweme.compliance.protection.teenrecommend;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsBottomSheetDialog;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.RecommendRoleConfig;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TeenRecommend;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenRecommendFirstTimeDialog extends AbsBottomSheetDialog {
    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsBottomSheetDialog
    public int layoutId() {
        return R.layout.__res_0x7f0d0a54;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsBottomSheetDialog
    public void initView() {
        String string;
        RecommendRoleConfig recommendRoleConfig;
        String string2;
        RecommendRoleConfig recommendRoleConfig2;
        String popupBackgroundImage;
        RecommendRoleConfig recommendRoleConfig3;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) findViewById(R.id.cover);
        if (simpleDraweeView != null) {
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            TeenRecommend teenRecommendLJI = ComplianceManager.LJI();
            if (teenRecommendLJI != null && (recommendRoleConfig3 = teenRecommendLJI.getRecommendRoleConfig()) != null) {
                popupBackgroundImage = recommendRoleConfig3.getPopupBackgroundImage();
            } else {
                popupBackgroundImage = null;
            }
            simpleDraweeView.setImageURI(popupBackgroundImage);
        }
        TextView textView = (TextView) findViewById(R.id.title);
        if (textView != null) {
            ComplianceManager complianceManager2 = ComplianceManager.LIZ;
            TeenRecommend teenRecommendLJI2 = ComplianceManager.LJI();
            if (teenRecommendLJI2 == null || (recommendRoleConfig2 = teenRecommendLJI2.getRecommendRoleConfig()) == null || (string2 = recommendRoleConfig2.getFirstRecommendTitle()) == null) {
                string2 = textView.getContext().getString(R.string.__res_0x7f111e31);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            textView.setText(string2);
        }
        TextView textView2 = (TextView) findViewById(R.id.uvg);
        if (textView2 != null) {
            ComplianceManager complianceManager3 = ComplianceManager.LIZ;
            TeenRecommend teenRecommendLJI3 = ComplianceManager.LJI();
            if (teenRecommendLJI3 == null || (recommendRoleConfig = teenRecommendLJI3.getRecommendRoleConfig()) == null || (string = recommendRoleConfig.getFirstRecommendSubtitle()) == null) {
                string = textView2.getContext().getString(R.string.__res_0x7f111e2f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView2.setText(string);
        }
        View viewFindViewById = findViewById(R.id.c_x_res_0x7f0a19ab);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1794));
        }
        View viewFindViewById2 = findViewById(R.id.c_d);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1795));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenRecommendFirstTimeDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
