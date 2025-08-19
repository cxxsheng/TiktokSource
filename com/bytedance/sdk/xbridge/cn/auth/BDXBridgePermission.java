package com.bytedance.sdk.xbridge.cn.auth;

import X.AbstractC1522160pbX;
import X.C1522170pbY;
import X.C1522180pbZ;
import X.C598802Fb;
import X.InterfaceC1522210pbc;
import X.InterfaceC1522260pbh;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.BDXBridgePermission;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BDXBridgePermission {
    public static final BDXBridgePermission INSTANCE = new BDXBridgePermission();
    public static IPermissionConfigProvider LIZ;
    public static boolean LIZIZ;
    public static final Object LIZJ;
    public static boolean LIZLLL;

    static {
        PermissionConfigV2Parser.LJFF = new InterfaceC1522260pbh() { // from class: X.0pba
            @Override // X.InterfaceC1522260pbh
            public final void log(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append(": ");
                sb.append(msg);
                XBridge.LIZ(StringBuilderCache.release(sb));
            }
        };
        new CopyOnWriteArraySet();
        new CopyOnWriteArraySet();
        LIZJ = new Object();
    }

    public final void init(IPermissionConfigProvider permissionConfigProvider) {
        Intrinsics.checkNotNullParameter(permissionConfigProvider, "permissionConfigProvider");
        LIZIZ(permissionConfigProvider, false);
    }

    public static void LIZ(IPermissionConfigProvider permissionConfigProvider, boolean z) {
        Intrinsics.checkNotNullParameter(permissionConfigProvider, "permissionConfigProvider");
        synchronized (LIZJ) {
            if (LIZLLL) {
                return;
            }
            List<Class<? extends AbstractC1522160pbX>> list = C1522170pbY.LJI;
            C1522180pbZ.LIZ(false, permissionConfigProvider, z, new InterfaceC1522210pbc() { // from class: X.0pbb
                @Override // X.InterfaceC1522210pbc
                public final void onSuccess() {
                    BDXBridgePermission.LIZLLL = true;
                }
            }).LIZIZ();
        }
    }

    public static void LIZIZ(IPermissionConfigProvider permissionConfigProvider, boolean z) {
        Intrinsics.checkNotNullParameter(permissionConfigProvider, "permissionConfigProvider");
        if (C598802Fb.LIZ && LIZIZ) {
            return;
        }
        LIZIZ = true;
        LIZ = permissionConfigProvider;
        LIZ(permissionConfigProvider, z);
        List<Class<? extends AbstractC1522160pbX>> list = C1522170pbY.LJI;
        final C1522170pbY c1522170pbYLIZ = C1522180pbZ.LIZ(true, permissionConfigProvider, false, null);
        permissionConfigProvider.doRequestRemoteConfigAsync(new Runnable() { // from class: com.bytedance.sdk.xbridge.cn.auth.BDXBridgePermission$updateRemoteConfig$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1522170pbYLIZ.LIZIZ();
                if (C598802Fb.LIZ) {
                    C598802Fb.LIZIZ = null;
                }
            }
        });
    }
}
