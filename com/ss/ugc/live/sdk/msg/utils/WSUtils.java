package com.ss.ugc.live.sdk.msg.utils;

import X.C1603020rhx;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.data.SdkUplinkPacket;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class WSUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new WSUtils();
    }

    @JvmStatic
    public static final String LIZ(SdkUplinkPacket sdkUplinkPacket) {
        Map<String, String> map;
        Set<String> setKeySet;
        Map<String, String> map2;
        String str;
        if (sdkUplinkPacket != null && (map = sdkUplinkPacket.headers) != null && (setKeySet = map.keySet()) != null) {
            for (Object obj : setKeySet) {
                if (StringsKt__StringsJVMKt.equals("x-tt-logid", (String) obj, true)) {
                    if (obj != null && (map2 = sdkUplinkPacket.headers) != null && (str = map2.get(obj)) != null) {
                        return str;
                    }
                    return "";
                }
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final String getCompressType(PayloadItem payloadItem) {
        List<C1603020rhx> headers;
        Object next;
        if (payloadItem == null || (headers = payloadItem.getHeaders()) == null) {
            return null;
        }
        Iterator<T> it = headers.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1603020rhx) next).LIZ, "compress_type")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null) {
            return null;
        }
        return c1603020rhx.LIZIZ;
    }
}
