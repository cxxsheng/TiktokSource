package com.bytedance.minigame.merge.appbase;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class BdpConstantFlavor {

    public static class Commond {
    }

    public static class MapParams {
    }

    public static class MonitorStatus {
    }

    public static class PackageName {
    }

    public static class Scope {
    }

    /* loaded from: classes4.dex */
    public static class OpenApi {
        public static String getFollowUserAuthTypeIconUrl(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "" : "https://p3-developer.bytemaimg.com/microapp/app/pic/2f100002ba0f3f2a1a79.png~tplv-1luufz2yep-jpg.jpeg" : "https://p3-developer.bytemaimg.com/microapp/app/pic/vlogo.webp~tplv-1luufz2yep-webp.webp" : "https://p3-developer.bytemaimg.com/microapp/app/pic/3ea40000a242b0178dd2.png~tplv-1luufz2yep-jpg.jpeg";
        }

        public static String generateRemoteDebugURL(String str, String str2, String str3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ws://gate.snssdk.com/debug_room?session=");
            sb.append(str);
            sb.append("&gToken=");
            sb.append(str2);
            sb.append("&room_id=");
            sb.append(str3);
            sb.append("&need_cache=1");
            return StringBuilderCache.release(sb);
        }
    }
}
