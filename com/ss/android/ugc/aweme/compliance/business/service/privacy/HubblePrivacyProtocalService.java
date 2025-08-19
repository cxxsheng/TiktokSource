package com.ss.android.ugc.aweme.compliance.business.service.privacy;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HubblePrivacyProtocalService implements IPrivacyPotocalService {
    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public String getConcisePrivacyPotocal(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fdraft%2F%2Fdouyin_search_agreement%2Fprivacy_policy_brief.html&hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public String getConcisePrivacyPotocalText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f111ded);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
