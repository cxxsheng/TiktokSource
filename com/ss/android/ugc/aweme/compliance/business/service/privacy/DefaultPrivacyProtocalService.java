package com.ss.android.ugc.aweme.compliance.business.service.privacy;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultPrivacyProtocalService implements IPrivacyPotocalService {
    public static volatile DefaultPrivacyProtocalService LIZ;

    public static DefaultPrivacyProtocalService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultPrivacyProtocalService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultPrivacyProtocalService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public final String getConcisePrivacyPotocal(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "https://aweme.snssdk.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1";
    }

    public static IPrivacyPotocalService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyPotocalService.class, false);
        if (serviceFromMap != null) {
            return (IPrivacyPotocalService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService
    public final String getConcisePrivacyPotocalText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f111ded);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
