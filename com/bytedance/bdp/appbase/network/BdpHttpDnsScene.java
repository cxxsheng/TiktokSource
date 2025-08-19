package com.bytedance.bdp.appbase.network;

import X.C1C4N;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public enum BdpHttpDnsScene {
    TT_API("tt_api"),
    PREFETCH("prefetch"),
    CP_HTTP_SECURE("cp_http_secure"),
    PRECONNECT_CP("preconnect_cp"),
    DNS("dns"),
    SDK("sdk");

    public static final Companion Companion = new Companion();
    public final String scene;

    @JvmStatic
    public static final BdpHttpDnsScene fromSourceToHttpDnsScene(BdpFromSource bdpFromSource) {
        return Companion.fromSourceToHttpDnsScene(bdpFromSource);
    }

    @JvmStatic
    public static final BdpHttpDnsScene scene(String str) {
        return Companion.scene(str);
    }

    public final String getScene() {
        return this.scene;
    }

    public static final class Companion {
        @JvmStatic
        public final BdpHttpDnsScene scene(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (BdpHttpDnsScene bdpHttpDnsScene : BdpHttpDnsScene.values()) {
                if (StringsKt__StringsJVMKt.equals(bdpHttpDnsScene.getScene(), name, true)) {
                    return bdpHttpDnsScene;
                }
            }
            return null;
        }

        @JvmStatic
        public final BdpHttpDnsScene fromSourceToHttpDnsScene(BdpFromSource from) {
            Intrinsics.checkNotNullParameter(from, "from");
            switch (C1C4N.LIZ[from.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return BdpHttpDnsScene.TT_API;
                case 4:
                    return BdpHttpDnsScene.PREFETCH;
                case 5:
                    return BdpHttpDnsScene.CP_HTTP_SECURE;
                case 6:
                    return BdpHttpDnsScene.PRECONNECT_CP;
                case 7:
                    return BdpHttpDnsScene.DNS;
                default:
                    return BdpHttpDnsScene.SDK;
            }
        }
    }

    BdpHttpDnsScene(String str) {
        this.scene = str;
    }
}
