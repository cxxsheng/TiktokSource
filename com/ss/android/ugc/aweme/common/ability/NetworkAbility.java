package com.ss.android.ugc.aweme.common.ability;

import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ability.INetworkAbility;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkAbility implements INetworkAbility {
    public static volatile NetworkAbility LIZ;

    public static NetworkAbility LIZJ() {
        if (LIZ == null) {
            synchronized (NetworkAbility.class) {
                if (LIZ == null) {
                    LIZ = new NetworkAbility();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.INetworkAbility
    public final String LIZIZ() {
        return NetworkUtils.getShareCookieHost();
    }

    @Override // com.ss.android.ugc.aweme.ability.INetworkAbility
    public final String LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NetworkUtils.getNetworkAccessTypeWithCert(context, TokenCert.Companion.with("bpea-imh_lighten_monitor_monitorError"));
    }
}
