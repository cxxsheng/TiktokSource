package com.bytedance.caijing.sdk.infra.base.api.container;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes26.dex */
public interface IBdMedia {
    Uri createImageUri(Context context, String str, String str2);

    Uri createVideoUri(Context context, String str);

    public static final class DefaultImpls {
        public static /* synthetic */ Uri createImageUri$default(IBdMedia iBdMedia, Context context, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "";
                }
                return iBdMedia.createImageUri(context, str, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createImageUri");
        }
    }
}
