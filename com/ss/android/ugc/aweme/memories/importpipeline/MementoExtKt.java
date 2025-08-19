package com.ss.android.ugc.aweme.memories.importpipeline;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.net.URI;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes24.dex */
public final class MementoExtKt {
    public static final boolean LIZ(Memento memento) {
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() != 2 && memento.getItemType() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Memento memento) {
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() == 3 || memento.getItemType() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Memento memento) {
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() != 3 && memento.getItemType() != 2) {
            return false;
        }
        return true;
    }

    public static final String LJ(Memento memento) {
        List<String> list;
        String str;
        Intrinsics.checkNotNullParameter(memento, "<this>");
        String str2 = "";
        if (!LIZJ(memento)) {
            if (LIZ(memento)) {
                ImageUrlStruct imageUrlStruct = memento.getImageUrlStruct();
                if (imageUrlStruct != null && (list = imageUrlStruct.urlList) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    str2 = str;
                }
                String absolutePath = new File(new URI(str2)).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            }
            if (LIZIZ(memento)) {
                String thumbnail = memento.getThumbnail();
                if (thumbnail != null) {
                    str2 = thumbnail;
                }
                String absolutePath2 = new File(new URI(str2)).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                return absolutePath2;
            }
        }
        return "";
    }

    public static final Object LIZLLL(Memento memento, Continuation<? super String> continuation) {
        if (LIZJ(memento)) {
            if (!TextUtils.isEmpty(memento.getDownloadedCacheFile())) {
                String downloadedCacheFile = memento.getDownloadedCacheFile();
                Intrinsics.checkNotNull(downloadedCacheFile);
                return downloadedCacheFile;
            }
            return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MementoExtKt$remoteSrcFilePath$2(memento, null), continuation);
        }
        return "";
    }
}
