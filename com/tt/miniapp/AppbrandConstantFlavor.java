package com.tt.miniapp;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.AppbrandConstant;

/* loaded from: classes49.dex */
public class AppbrandConstantFlavor {

    public static class Commond {
    }

    public static class MapParams {
    }

    public static class MonitorStatus {
    }

    public static class PackageName {
    }

    /* loaded from: classes4.dex */
    public static class OpenApi {
        public static String getFollowUserAuthTypeIconUrl(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "" : "https://p3-developer.bytemaimg.com/microapp/app/pic/2f100002ba0f3f2a1a79.png~tplv-1luufz2yep-jpg.jpeg" : "https://p3-developer.bytemaimg.com/microapp/app/pic/vlogo.webp~tplv-1luufz2yep-webp.webp" : "https://p3-developer.bytemaimg.com/microapp/app/pic/3ea40000a242b0178dd2.png~tplv-1luufz2yep-jpg.jpeg";
        }

        public static String getUserLocationURL() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppbrandConstant.OpenApi.getInst().getCurrentDomain());
            sb.append("/api/apps/location/user");
            return StringBuilderCache.release(sb);
        }
    }
}
