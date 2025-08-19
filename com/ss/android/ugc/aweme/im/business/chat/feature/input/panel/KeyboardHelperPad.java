package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class KeyboardHelperPad extends KeyboardHelper {
    public ChatPadServiceLogic LJII;
    public boolean LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper
    public final boolean LIZJ() {
        if (this.LJIIIIZZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper
    public final int LIZIZ() {
        ChatPadServiceLogic chatPadServiceLogic = this.LJII;
        int i = 0;
        if (chatPadServiceLogic != null) {
            if (Intrinsics.areEqual(chatPadServiceLogic.d.getValue(), Boolean.TRUE)) {
                i = -chatPadServiceLogic.c.getPadModeBottomBarHeight();
            }
            IMModuleTag iMModuleTag = IMModuleTag.PAD_MODE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keyboardOffset is ");
            sb.append(i);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardHelperPad(String conversationId) {
        super(conversationId);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LJIIIIZZ = true;
    }

    public final void LJ(ChatPadServiceLogic chatPadServiceLogic) {
        this.LJII = chatPadServiceLogic;
        if (chatPadServiceLogic != null) {
            chatPadServiceLogic.LJIJ(new ALambdaS918S0100000_34(this, 331));
        }
        ChatPadServiceLogic chatPadServiceLogic2 = this.LJII;
        if (chatPadServiceLogic2 != null) {
            chatPadServiceLogic2.LJIIZILJ(new ALambdaS865S0100000_34(this, 305));
        }
    }
}
