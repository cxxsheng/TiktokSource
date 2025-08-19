package com.bytedance.ies.bullet.service.base;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IPreRenderServiceWithBundle extends IPreRenderService {
    void clear();

    void preRender(Uri uri, Bundle bundle, Context context, IPreRenderCallback iPreRenderCallback);

    public static final class DefaultImpls {
        public static void clearCaches(IPreRenderServiceWithBundle iPreRenderServiceWithBundle, HashSet<String> cacheKeys) {
            Intrinsics.checkNotNullParameter(cacheKeys, "cacheKeys");
            IPreRenderService.DefaultImpls.clearCaches(iPreRenderServiceWithBundle, cacheKeys);
        }
    }
}
