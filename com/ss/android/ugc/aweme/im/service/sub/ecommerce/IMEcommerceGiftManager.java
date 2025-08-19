package com.ss.android.ugc.aweme.im.service.sub.ecommerce;

import android.content.Context;
import android.content.Intent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMEcommerceGiftManager {
    public static String LIZ;

    public static void LIZIZ(Function1 function1) {
        String str = LIZ;
        if (str != null && str.length() > 0) {
            if (function1 != null) {
                function1.invoke(LIZ);
            }
        } else {
            IMResourceManager iMResourceManager = IMResourceManager.LIZ;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.service.sub.ecommerce.IMEcommerceGiftManager$tryDownloadRes$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(function1, (Function1<? super String, Unit>) 940);
            iMResourceManager.getClass();
            IMResourceManager.LIZ(bDNetworkTagContextProviderAdapter, false, aLambdaS865S0100000_34, true);
        }
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getXrtcAwemeService().LIZ() && !platformAbility.getXrtcAwemeService().LJIIJJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openIMCamera, shootWay = ");
            sb.append("im_ecommerce_story");
            IMLog.LIZ(StringBuilderCache.release(sb));
            Intent intent = new Intent();
            intent.putExtra("shoot_way", "im_ecommerce_story");
            intent.putExtra("enter_from", "from_chat");
            intent.putExtra("extra_launch_type", 1);
            intent.putExtra("im_entrance", "entrance_ecommerce_gift");
            platformAbility.getAvTools().launchStoryRecordActivity(context, intent);
            if (Intrinsics.areEqual("im_ecommerce_story", "im_ecommerce_story")) {
                LIZIZ(AFLambdaS365S0000000_12.get$arr$(447));
                return;
            }
            return;
        }
        UIUtils.displayToast(context, R.string.__res_0x7f11babb);
    }
}
