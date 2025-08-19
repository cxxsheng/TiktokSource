package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention;

import X.C737430SpW;
import X.InterfaceC737480Spb;
import X.InterfaceC738680SrX;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MentionStickerRegisterKt {
    public static final void LIZ(Effect effect, ObjectContainer objectContainer, StickerMobParams stickerMobParams) {
        if (effect == null || objectContainer == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MentionStickerRegister:clickMentionIcon] ");
        sb.append(effect.getEffectId());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        Object objLJII = objectContainer.LJII(null, InterfaceC738680SrX.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        ((InterfaceC738680SrX) objLJII).LLLJ(effect.getEffectId());
        Object objLJII2 = objectContainer.LJII(null, InterfaceC737480Spb.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
        ((InterfaceC737480Spb) objLJII2).Wk1(effect, new ALambdaS542S0200000_17(objectContainer, stickerMobParams, 129));
    }
}
