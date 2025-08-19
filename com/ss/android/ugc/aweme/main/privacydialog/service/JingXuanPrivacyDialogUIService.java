package com.ss.android.ugc.aweme.main.privacydialog.service;

import X.AbstractC1417180msD;
import X.C156X;
import X.C2252401Cz5;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class JingXuanPrivacyDialogUIService implements IPrivacyDilaogUIService {
    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public void addDetainmentLink(Context context, String strSubtitle, Activity mActivity, SpannableString spanSubtitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strSubtitle, "strSubtitle");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(spanSubtitle, "spanSubtitle");
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getAppProtocolLink() {
        return "https://api.amemv.com/draft/douyin_agreement/agreements.html?hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getGuestModeLink() {
        return "https://aweme.snssdk.com/falcon/fe_douyin_security_react/guest_mode_jingxuan/index.html?hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public boolean isMaya() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacyPolicyLink() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C156X.LIZ().LIZ());
        sb.append("?disable_guest_mode_entry=");
        if (ComplianceServiceProvider.businessService().enableGuestModeEntry()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacyContent(Context context, String link1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link1, "link1");
        String string = context.getString(R.string.__res_0x7f11b5f2, link1);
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
        String string = context.getString(R.string.__res_0x7f11b5ff, link1, link2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacySubtitle(Context context, String link1, String link2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link1, "link1");
        Intrinsics.checkNotNullParameter(link2, "link2");
        String string = context.getString(R.string.__res_0x7f11b5f9, link1, link2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
