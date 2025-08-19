package com.ss.android.ugc.aweme.main.privacydialog.service;

import X.AbstractC1417180msD;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.util.Pair;

/* loaded from: classes44.dex */
public interface IPrivacyDilaogUIService {
    void addDetainmentLink(Context context, String str, Activity activity, SpannableString spannableString);

    String getAppProtocolLink();

    String getDetainmentContent(Context context, String str, String str2);

    String getGuestModeLink();

    String getPrivacyContent(Context context, String str);

    String getPrivacyPolicyLink();

    String getPrivacySubtitle(Context context, String str, String str2);

    Pair<String, AbstractC1417180msD> getSubTitleSecondProtocol(Context context, Activity activity);

    boolean isMaya();
}
