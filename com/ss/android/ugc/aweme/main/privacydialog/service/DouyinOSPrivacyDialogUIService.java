package com.ss.android.ugc.aweme.main.privacydialog.service;

import X.AbstractC1417180msD;
import X.C2252401Cz5;
import X.C2252411Cz6;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class DouyinOSPrivacyDialogUIService implements IPrivacyDilaogUIService {
    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getGuestModeLink() {
        return "https://aweme.snssdk.com/falcon/fe_douyin_security_react/guest_mode_hkm?hide_nav_bar=1&from_agreement=1&disable_auto_expose=1&font_scale=1.0";
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public boolean isMaya() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getAppProtocolLink() {
        String userAgreementProtocol = ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol();
        if (userAgreementProtocol == null) {
            return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/26cc76ba-c2e5-4213-b59e-d0231b7ff602.html";
        }
        return userAgreementProtocol;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacyPolicyLink() {
        String privacyPolicyProtocol = ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyProtocol();
        if (privacyPolicyProtocol == null) {
            return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/380006f8-6557-4965-b545-33a97625d9f5.html";
        }
        return privacyPolicyProtocol;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacyContent(Context context, String link1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link1, "link1");
        String string = context.getString(R.string.__res_0x7f11b5f4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public Pair<String, AbstractC1417180msD> getSubTitleSecondProtocol(Context context, Activity mActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        String string = context.getString(R.string.__res_0x7f11b5f8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new Pair<>(string, new C2252401Cz5(mActivity));
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getDetainmentContent(Context context, String link1, String link2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link1, "link1");
        Intrinsics.checkNotNullParameter(link2, "link2");
        String string = context.getString(R.string.__res_0x7f11b601, link1, link2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacySubtitle(Context context, String link1, String link2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link1, "link1");
        Intrinsics.checkNotNullParameter(link2, "link2");
        String string = context.getString(R.string.__res_0x7f11b5fb, link1, link2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public void addDetainmentLink(Context context, String strSubtitle, Activity mActivity, SpannableString spanSubtitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strSubtitle, "strSubtitle");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(spanSubtitle, "spanSubtitle");
        String string = context.getString(R.string.__res_0x7f11b605);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f11b5f8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strSubtitle, string, 0, false, 6, (Object) null);
        int length = string.length() + iIndexOf$default;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubtitle, string2, 0, false, 6, (Object) null);
        int length2 = string2.length() + iIndexOf$default2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spanSubtitle, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601f4)), iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spanSubtitle, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601f4)), iIndexOf$default2, length2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spanSubtitle, new C2252411Cz6(mActivity), iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spanSubtitle, new C2252401Cz5(mActivity), iIndexOf$default2, length2, 33);
    }
}
