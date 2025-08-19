package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0LXF;
import android.webkit.MimeTypeMap;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("settings_im_image_upload_config")
/* loaded from: classes6.dex */
public final class SettingsImageUploadConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C0LXF LIZ = new C0LXF(1, 10000, 524288, 10485760, 120000, 120000, 120000, 8, 60000, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(LiveAudienceAvatarConfig.V1, "image/heic")), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7921, 7922}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(313));

    public static C0LXF LIZ() {
        return (C0LXF) LIZIZ.getValue();
    }

    public static String LIZIZ(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        if ((mimeTypeFromExtension != null && mimeTypeFromExtension.length() > 0) || (mimeTypeFromExtension = LIZ().LJFF().get(str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMimeType ");
            sb.append(str);
            sb.append(" -> ");
            sb.append(mimeTypeFromExtension);
            IMLog.i(StringBuilderCache.release(sb));
            return mimeTypeFromExtension;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cannot get mime type for ");
        sb2.append(str);
        IMLog.i(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("image/");
        sb3.append(str);
        return StringBuilderCache.release(sb3);
    }
}
