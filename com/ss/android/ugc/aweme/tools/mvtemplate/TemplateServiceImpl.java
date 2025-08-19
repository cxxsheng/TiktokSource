package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.C1GAI;
import X.C2268221DjV;
import X.C423010GbY;
import X.C432630Gr4;
import X.InterfaceC1370090leG;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.os.Bundle;
import com.bef.effectsdk.BuildConfig;
import com.ss.android.ugc.aweme.services.ITemplateService;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateServiceImpl implements ITemplateService {
    public static volatile TemplateServiceImpl LIZ;

    public static TemplateServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TemplateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TemplateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.ITemplateService
    public final String cutSameFeatureBits() {
        return C423010GbY.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.ITemplateService
    public final String getCityCode() {
        return C1GAI.LIZ(6);
    }

    @Override // com.ss.android.ugc.aweme.services.ITemplateService
    public final String getCutSameSdkVersion() {
        return C432630Gr4.LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.services.ITemplateService
    public final String getEffectSdkVersion() {
        InterfaceC1370090leG interfaceC1370090leGLJJZZIII;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (interfaceC1370090leGLJJZZIII = interfaceC765020TsvLIZ.LJJZZIII()) != null) {
            interfaceC1370090leGLJJZZIII.getEffectSDKVersion();
            return BuildConfig.VERSION_NAME;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.ITemplateService
    public final void startTemplateDetailActivity(Activity activity, NewMvItem mvItem, String enterFrom, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvItem, "mvItem");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Bundle bundle = new Bundle();
        bundle.putString("mv_source", enterFrom);
        bundle.putString("group_id", str);
        bundle.putString("shoot_way", str2);
        bundle.putString("mv_entrance", "music_detail");
        if (mvItem.getType() == 0) {
            str3 = "mv";
        } else {
            str3 = "jianying_mv";
        }
        bundle.putString("content_type", str3);
        ImuseTemplateEntranceService.LJFF(activity, mvItem, bundle, null, null, null);
    }
}
