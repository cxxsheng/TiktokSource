package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.proto.Response;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.JvmStatic;

/* loaded from: classes37.dex */
public final class KtUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new KtUtils();
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.CHINA);
    }

    @JvmStatic
    public static final long LIZ(RequestItem requestItem) {
        long jLongValue;
        Long l;
        if (requestItem != null) {
            Response response = requestItem.e;
            if (response != null && (l = response.req_user_id) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = requestItem.y;
            }
        } else {
            jLongValue = 0;
        }
        return Math.max(jLongValue, 0L);
    }
}
