package com.ss.android.ugc.aweme.main.privacydialog.service;

import X.AbstractC1417180msD;
import X.C156X;
import X.C2252391Cz4;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.util.Pair;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HuoshanPrivacyDialogUIService implements IPrivacyDilaogUIService {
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
        return "https://aweme.snssdk.com/falcon/fe_douyin_security_react/guest_mode/index.html?hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public boolean isMaya() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.privacydialog.service.IPrivacyDilaogUIService
    public String getPrivacyPolicyLink() {
        return C156X.LIZ().LIZ();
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
        String string = context.getString(R.string.__res_0x7f11b5f1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new Pair<>(string, new C2252391Cz4(mActivity));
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
        String string = context.getString(R.string.__res_0x7f11b5fd, link1, link2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
