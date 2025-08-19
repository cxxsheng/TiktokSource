package com.bytedance.kmp.live.bean.feed;

import X.C375000EgJ;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class FeedItem {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI = {null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null};
    public final int LIZ;
    public final String LIZIZ;
    public final Room LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final OperationBanner LJFF;

    public static final class Companion {
        public final KSerializer<FeedItem> serializer() {
            return C375000EgJ.LIZ;
        }
    }

    public FeedItem() {
        this.LIZIZ = "";
        this.LJ = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedItem(itemType=");
        sb.append(this.LIZ);
        sb.append(", rid='");
        sb.append(this.LIZIZ);
        sb.append("', room=");
        sb.append(this.LIZJ);
        sb.append(", tags=");
        sb.append(this.LIZLLL);
        sb.append(", liveSource='");
        sb.append(this.LJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public FeedItem(int i, int i2, String str, Room room, List list, String str2, OperationBanner operationBanner) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C375000EgJ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = room;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = "";
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = operationBanner;
        }
    }
}
