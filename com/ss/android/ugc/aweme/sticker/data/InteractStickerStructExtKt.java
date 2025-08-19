package com.ss.android.ugc.aweme.sticker.data;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class InteractStickerStructExtKt {
    public static final int LIZ(InteractStickerStruct interactStickerStruct) {
        Intrinsics.checkNotNullParameter(interactStickerStruct, "<this>");
        if (interactStickerStruct.type == 4) {
            return 1;
        }
        ReplyToCommentStruct replyToCommentStruct = interactStickerStruct.replyToComment;
        if (replyToCommentStruct != null) {
            return replyToCommentStruct.type;
        }
        return 2;
    }

    public static final InteractStickerStruct LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        Object obj = null;
        if (interactStickerStructs == null) {
            return null;
        }
        Iterator<T> it = interactStickerStructs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((InteractStickerStruct) next).type == 30) {
                obj = next;
                break;
            }
        }
        return (InteractStickerStruct) obj;
    }

    public static final InteractStickerStruct getFlashMobSticker(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        Object obj = null;
        if (interactStickerStructs == null) {
            return null;
        }
        Iterator<T> it = interactStickerStructs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((InteractStickerStruct) next).type == 24) {
                obj = next;
                break;
            }
        }
        return (InteractStickerStruct) obj;
    }
}
