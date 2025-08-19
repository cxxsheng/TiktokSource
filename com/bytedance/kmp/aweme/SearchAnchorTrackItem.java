package com.bytedance.kmp.aweme;

import X.C0EL0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchAnchorTrackItem {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final RawMapStruct LIZIZ;

    public static final class Companion {
        public final KSerializer<SearchAnchorTrackItem> serializer() {
            return C0EL0.LIZ;
        }
    }

    public SearchAnchorTrackItem() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public SearchAnchorTrackItem(int i, String str, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EL0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = rawMapStruct;
        }
    }
}
