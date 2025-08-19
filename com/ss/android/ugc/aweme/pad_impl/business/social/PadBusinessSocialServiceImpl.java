package com.ss.android.ugc.aweme.pad_impl.business.social;

import X.C0IIG;
import X.C109X;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService;
import com.ss.android.ugc.aweme.pad_api.experiment.PadEnableEnterpriseRotateExperiment;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadBusinessSocialServiceImpl implements IPadBusinessSocialService {
    public static volatile PadBusinessSocialServiceImpl LIZ;

    public static PadBusinessSocialServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PadBusinessSocialServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessSocialServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService
    public final String LIZIZ(String cityName) {
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        if (C0IIG.LIZ() && !TextUtils.isEmpty(cityName)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in pad mode,city name = ");
            sb.append(cityName);
            C109X.LIZ("PadBusinessSocialService", StringBuilderCache.release(sb));
            return cityName;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.social.IPadBusinessSocialService
    public final void LIZ(FragmentActivity activity, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C0IIG.LIZ() && !z && z2 && !PadEnableEnterpriseRotateExperiment.LIZ()) {
            C109X.LIZ("PadBusinessSocialService", "in pad mode,disableRotateInEnterpriseTab");
            if (PadUiUtil.LIZJ(activity)) {
                i = 6;
            } else {
                i = 7;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, i);
        }
    }
}
