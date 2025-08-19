package com.ss.android.ugc.aweme.lancet.im;

import android.net.Uri;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.abtest.AbTestMonitorImage;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LightenLancet {
    public static String FROM_IM = "%%from=im";

    public static LightenImageRequestBuilder load(Object obj) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) Origin.call();
            lightenImageRequestBuilder.callerId(FROM_IM);
            return lightenImageRequestBuilder;
        }
        return (LightenImageRequestBuilder) Origin.call();
    }

    public static LightenImageRequestBuilder load(Uri uri) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) Origin.call();
            lightenImageRequestBuilder.callerId(FROM_IM);
            return lightenImageRequestBuilder;
        }
        return (LightenImageRequestBuilder) Origin.call();
    }

    public LightenImageRequestBuilder callerId(String str) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ() && (str == null || !str.contains(FROM_IM))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(FROM_IM);
            StringBuilderCache.release(sb);
        }
        return (LightenImageRequestBuilder) Origin.call();
    }

    public static LightenImageRequestBuilder load(BaseImageUrlModel baseImageUrlModel) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) Origin.call();
            lightenImageRequestBuilder.callerId(FROM_IM);
            return lightenImageRequestBuilder;
        }
        return (LightenImageRequestBuilder) Origin.call();
    }

    public static LightenImageRequestBuilder load(String str) {
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) Origin.call();
            lightenImageRequestBuilder.callerId(FROM_IM);
            return lightenImageRequestBuilder;
        }
        return (LightenImageRequestBuilder) Origin.call();
    }
}
