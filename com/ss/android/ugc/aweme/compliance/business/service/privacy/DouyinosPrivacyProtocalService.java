package com.ss.android.ugc.aweme.compliance.business.service.privacy;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DouyinosPrivacyProtocalService implements IPrivacyPotocalService {
    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public String getConcisePrivacyPotocal(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/380006f8-6557-4965-b545-33a97625d9f5.html?hide_nav_bar=1";
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public String getConcisePrivacyPotocalText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f111dee);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
