package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy;

import X.C1750530vXs;
import X.C20553215Nv;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RecoverOpenPushContinuesChatStrategy extends OpenPushContinuesChatStrategy {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final float LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 52.0f;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final String LJI() {
        return "revive_chat_streak";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final Drawable LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getDrawable(context, R.drawable.im_continues_chat_push_guide_flame_bg_rec);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final String LJII(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = ((C1750530vXs) IMConsecutiveChatPushGuideDocString.LIZIZ.getValue()).LIZ();
        if (strLIZ == null) {
            String string = context.getResources().getString(R.string.__res_0x7f114878);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final String LJIIIIZZ(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = ((C1750530vXs) IMConsecutiveChatPushGuideDocString.LIZIZ.getValue()).LIZJ();
        if (strLIZJ == null) {
            String string = context.getResources().getString(R.string.__res_0x7f114879);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final boolean LIZ(Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!super.LIZ(context, sessionInfo)) {
            return false;
        }
        return OpenPushContinuesChatStrategy.LIZIZ(context, sessionInfo, new ALambdaS918S0100000_34(this, 186), 10);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy
    public final String LJFF(Context context, Conversation conversation) {
        String conversationId;
        Intrinsics.checkNotNullParameter(context, "context");
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        int iLJIIIIZZ = c20553215Nv.LJIIIIZZ(conversationId);
        if (iLJIIIIZZ < 0) {
            return "";
        }
        return String.valueOf(iLJIIIIZZ);
    }
}
