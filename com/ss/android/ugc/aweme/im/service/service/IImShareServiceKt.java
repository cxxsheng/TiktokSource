package com.ss.android.ugc.aweme.im.service.service;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes18.dex */
public final class IImShareServiceKt {
    public static final Map<String, String> LIZLLL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Serializable serializable = sharePackage.getExtras().getSerializable("biz_mob_kv");
        if (serializable instanceof HashMap) {
            return (HashMap) serializable;
        }
        return null;
    }

    public static final void appendSendMsgParams(SharePackage sharePackage, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = sharePackage.getExtras().get("mob_param_send_message");
        if (obj instanceof Map) {
            TypeIntrinsics.asMutableMap(obj).putAll(map);
        } else {
            sharePackage.getExtras().putSerializable("mob_param_send_message", new HashMap(map));
        }
    }

    public static final void appendSendMsgResponseParams(SharePackage sharePackage, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = sharePackage.getExtras().get("mob_param_send_message_response");
        if (obj instanceof Map) {
            TypeIntrinsics.asMutableMap(obj).putAll(map);
        } else {
            sharePackage.getExtras().putSerializable("mob_param_send_message_response", new HashMap(map));
        }
    }

    public static final void LIZ(SharePackage sharePackage, String key, String value) {
        HashMap map;
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Serializable serializable = sharePackage.getExtras().getSerializable("biz_mob_kv");
        if (!(serializable instanceof HashMap) || (map = (HashMap) serializable) == null) {
            map = new HashMap();
        }
        map.put(key, value);
        sharePackage.getExtras().putSerializable("biz_mob_kv", map);
    }

    public static final void LIZIZ(SharePackage sharePackage, String key, String value) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Object obj = sharePackage.getExtras().get("mob_param_send_message");
        if (obj instanceof Map) {
            TypeIntrinsics.asMutableMap(obj).put(key, value);
            return;
        }
        HashMap map = new HashMap();
        map.put(key, value);
        sharePackage.getExtras().putSerializable("mob_param_send_message", map);
    }

    public static final void LIZJ(SharePackage sharePackage, String key, String value) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Object obj = sharePackage.getExtras().get("mob_param_send_message_response");
        if (obj instanceof Map) {
            TypeIntrinsics.asMutableMap(obj).put(key, value);
            return;
        }
        HashMap map = new HashMap();
        map.put(key, value);
        sharePackage.getExtras().putSerializable("mob_param_send_message_response", map);
    }
}
