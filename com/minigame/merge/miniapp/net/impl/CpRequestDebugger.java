package com.minigame.merge.miniapp.net.impl;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CpRequestDebugger {
    public static final CpRequestDebugger LIZ = new CpRequestDebugger();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(306));
    public static final ArrayList<String> LIZJ = new ArrayList<>();

    public static SharedPreferences LIZIZ() {
        return (SharedPreferences) LIZIZ.getValue();
    }

    public static boolean LIZJ() {
        if (!DebugUtil.debug()) {
            return false;
        }
        return LIZIZ().getBoolean("global_bdp_common_params", false);
    }

    public static boolean LIZLLL() {
        if (!DebugUtil.debug()) {
            return false;
        }
        return LIZIZ().getBoolean("global_host_common_params", false);
    }

    public static boolean LJ() {
        if (!DebugUtil.debug()) {
            return false;
        }
        return LIZIZ().getBoolean("global_host_domain_cookie", false);
    }

    public static boolean LJFF() {
        if (!DebugUtil.debug()) {
            return false;
        }
        return LIZIZ().getBoolean("global_host_login_cookie", false);
    }

    public static boolean LJI() {
        if (!DebugUtil.debug()) {
            return false;
        }
        return LIZIZ().getBoolean("global_ttnet", false);
    }

    public final void LIZ(BdpUploadRequest request, BdpNetResponse response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (DebugUtil.debug() && DebugUtil.debug() && LIZIZ().getBoolean("global_capture_request", false)) {
            synchronized (this) {
                ArrayList<String> arrayList = LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(request);
                sb.append("\n\n ");
                sb.append(response);
                sb.append('\n');
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
    }
}
