package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import android.net.Uri;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MementoExtKt {
    public static final boolean isAweme(Memento memento) {
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() != 2 && memento.getItemType() != 3) {
            return false;
        }
        return true;
    }

    public static final boolean isLocal(Memento memento) {
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() == 0 || memento.getItemType() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean isVideo(Memento memento) {
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() == 1 || memento.getItemType() == 3) {
            return true;
        }
        return false;
    }

    public static final boolean checkExist(Memento memento) {
        String thumbnail;
        Intrinsics.checkNotNullParameter(memento, "<this>");
        if (memento.getItemType() != 2 && memento.getItemType() != 3) {
            Uri uri = Uri.parse(memento.getThumbnail());
            if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                thumbnail = uri.getPath();
                if (thumbnail == null) {
                    thumbnail = "";
                }
            } else {
                thumbnail = memento.getThumbnail();
            }
            return FileUtils.INSTANCE.checkFileExists(thumbnail);
        }
        return true;
    }
}
