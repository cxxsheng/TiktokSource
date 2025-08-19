package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import kotlin.coroutines.Continuation;

/* loaded from: classes32.dex */
public final class StretchTreeTaskKt {
    public static final Object LIZ(Card card, PreCreateNodeView preCreateNodeView, Continuation<? super EvilStretchTree> continuation) {
        if (card == null) {
            return null;
        }
        return card.LJIIIIZZ(continuation, new StretchTreeTaskKt$stretchTask$2(card, preCreateNodeView, null));
    }
}
