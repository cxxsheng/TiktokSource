package com.ss.android.ugc.aweme.openplatform.manager;

import X.C0LIX;
import X.C0LKA;
import X.C535900KtF;
import X.C544660LHp;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class OpenRequestManager {
    public static final OpenRequestManager LIZ = new OpenRequestManager();

    public static void LIZ(FragmentActivity fragmentActivity, C0LKA request, C0LIX c0lix) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clientKey=");
            sb.append(request.LIZ);
            sb.append(" TeenModeON ");
            C535900KtF.LJ("OpenRequestManager", StringBuilderCache.release(sb));
            c0lix.onResult(false, 20018, "invalid user", null);
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clientKey=");
            sb2.append(request.LIZ);
            sb2.append(" GuestMode ");
            C535900KtF.LJ("OpenRequestManager", StringBuilderCache.release(sb2));
            c0lix.onResult(false, 20029, "guest mode", null);
            return;
        }
        int i = request.LIZLLL;
        if (i != 1001) {
            if (i != 1002) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("clientKey=");
                sb3.append(request.LIZ);
                sb3.append("  type=");
                sb3.append(request.LIZLLL);
                sb3.append(" not impl");
                C535900KtF.LIZJ("OpenRequestManager", StringBuilderCache.release(sb3), null);
                c0lix.onResult(false, 20025, "capability unavailable", null);
                return;
            }
            String str = request.LIZIZ;
            if (str == null) {
                c0lix.onResult(false, -1, "im_card_data is null", null);
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new OpenRequestManager$startRequest$1(str, c0lix, null), 3, null);
                return;
            }
        }
        if (C544660LHp.LIZ().LIZ() == 1 && fragmentActivity != null) {
            new AuthIMMessageHandler(request, c0lix).LIZ(fragmentActivity);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("clientKey=");
        sb4.append(request.LIZ);
        sb4.append(" GuestMode ");
        C535900KtF.LJ("OpenRequestManager", StringBuilderCache.release(sb4));
        c0lix.onResult(false, 20025, "capability unavailable", null);
    }
}
