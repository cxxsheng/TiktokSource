package com.ss.android.ugc.aweme.compliance.business.service.privacy;

import X.C156X;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MayaPrivacyProtocalService implements IPrivacyPotocalService {
    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public String getConcisePrivacyPotocal(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C156X.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public String getConcisePrivacyPotocalText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f111ded);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
