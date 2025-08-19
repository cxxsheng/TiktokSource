package com.ss.android.ugc.aweme.im.streak.pet.space;

import X.AbstractC1747980vTl;
import X.C1748100vTx;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C561120Lsp;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMSPetElfAdapterFoldPadDeviceSettings;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupPetSpaceWindow extends AbstractC1747980vTl {
    @Override // X.AbstractC1747980vTl
    public final DuxPopover LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    @Override // X.InterfaceC1748080vTv
    public final boolean LIZ() {
        return IMSPetElfAdapterFoldPadDeviceSettings.LIZ();
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIILIIL() {
        String string;
        String conversationId;
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
        Long l = this.LJJIJIIJI;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ("火花挂件", "pet_widegt", string, null, "PetFloatingWindow.kt", "didClick", "挂件视图点击", 18), null);
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        Conversation conversation = this.LJJIJIL;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 871);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIIIIZZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        super.LJIIIIZZ(conversation);
        FlameAchieveCache.LIZLLL(conversation.getConversationShortId(), new ALambdaS507S0200000_34(conversation, this, 123));
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIIZILJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        super.LJIIZILJ(conversation);
        IMLog2.LJIIJ(IMModuleTag.STREAK_PET_SPACE, "宠物空间挂件 update", null);
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIIL(View v) {
        String conversationId;
        Intrinsics.checkNotNullParameter(v, "v");
        super.LJIIL(v);
        Conversation conversation = this.LJJIJIL;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game,hamlet");
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        c1849320y7D.LJJIFFI("user_role", ChatProfileLogger.LIZLLL(conversation));
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        C561120Lsp.LIZ(c1849320y7D, conversationId);
        C1866710yZG.LJFF("group_space_streak_monster_long_press", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPetSpaceWindow(Context context, boolean z) {
        super(context, z);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
