package com.ss.android.ugc.aweme.im.streak.pet.widget;

import X.AbstractC1747980vTl;
import X.C01N7;
import X.C174600ez;
import X.C1748100vTx;
import X.C1846380y2T;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866710yZG;
import Y.ACallableS1S2200000_12;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMPetAITickleSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMSPetElfAdapterFoldPadDeviceSettings;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetFloatingWindow extends AbstractC1747980vTl {
    public final TickleServiceLogic LJJIZ;

    @Override // X.AbstractC1747980vTl
    public final void LJIIZILJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // X.InterfaceC1748080vTv
    public final boolean LIZ() {
        return IMSPetElfAdapterFoldPadDeviceSettings.LIZ();
    }

    @Override // X.AbstractC1747980vTl
    public final boolean LJI() {
        if (IMPetAITickleSettings.LIZ().LIZLLL() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIILIIL() {
        String string;
        String conversationId;
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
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
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 885);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIIJJI(View view) {
        TickleServiceLogic tickleServiceLogic;
        super.LJIIJJI(view);
        if (view != null && (tickleServiceLogic = this.LJJIZ) != null) {
            tickleServiceLogic.LJIL(view);
        }
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIIIIZZ(Conversation conversation) {
        long conversationShortId;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        super.LJIIIIZZ(conversation);
        Long l = this.LJJIJIIJI;
        if (l != null) {
            conversationShortId = l.longValue();
        } else {
            conversationShortId = conversation.getConversationShortId();
        }
        FlameAchieveCache.LIZLLL(conversationShortId, new ALambdaS507S0200000_34(conversation, this, 126));
    }

    @Override // X.AbstractC1747980vTl
    public final void LJIIL(View v) {
        String uid;
        IMUser iMUserLJIJJLI;
        Intrinsics.checkNotNullParameter(v, "v");
        super.LJIIL(v);
        Conversation conversation = this.LJJIJIL;
        Long lValueOf = null;
        if (C01N7.LIZ) {
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("params_for_special", "douyin_social_game,hamlet"));
            if (conversation != null) {
                Task.call(new ACallableS1S2200000_12(conversation, mapMapOf, "long_press", null, 0));
                return;
            }
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", "private");
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game,hamlet");
        if (conversation != null && (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "mobStreakMonsterLongPress")) != null) {
            uid = iMUserLJIJJLI.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        if (conversation != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        }
        c1849320y7D.LJJIFFI("conversation_short_id", String.valueOf(lValueOf));
        c1849320y7D.LJJIFFI("enter_from", "chat");
        C1866710yZG.LJFF("streak_monster_long_press", c1849320y7D.builder());
    }

    @Override // X.AbstractC1747980vTl
    public final DuxPopover LIZIZ(FragmentActivity activity) throws Throwable {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        new ALambdaS865S0100000_34(this, 943);
        if (C1846380y2T.LIZIZ.LIZIZ().LIZLLL(this.LJJIJIL)) {
            DuxPopoverEntranceMenuView.Builder builder = new DuxPopoverEntranceMenuView.Builder(activity);
            builder.LJ = Boolean.TRUE;
            builder.LIZIZ("和精灵聊天", Integer.valueOf(R.drawable.__res_0x7f082b14), new ALambdaS918S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
            builder.LIZIZ("设置精灵聊天", Integer.valueOf(R.drawable.__res_0x7f082aa3), new ALambdaS507S0200000_34(this, builder, 125));
            DuxPopoverEntranceMenuView duxPopoverEntranceMenuViewLIZJ = builder.LIZJ();
            if (duxPopoverEntranceMenuViewLIZJ != null) {
                new Object() { // from class: X.0vTw
                }.getClass();
                DuxPopover.Builder builder2 = new DuxPopover.Builder(activity);
                builder2.setUseDefaultView(false);
                if (C1865790yXm.LJIILJJIL()) {
                    AhaUtil.Companion.getClass();
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060121);
                } else {
                    AhaUtil.Companion.getClass();
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary);
                }
                builder2.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                builder2.LJJIIJZLJL = true;
                builder2.LJFF = true;
                builder2.setNeedShadow(true);
                builder2.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060265);
                builder2.setView(duxPopoverEntranceMenuViewLIZJ);
                builder2.LIZ(48);
                builder2.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0vTi
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt onLongClick dismiss", null);
                    }
                });
                DuxPopover duxPopoverBuild = builder2.build();
                duxPopoverBuild.setEnableAutoDismiss(false);
                duxPopoverBuild.setOutsideTouchable(true);
                duxPopoverBuild.setFocusable(true);
                return duxPopoverBuild;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.STREAK_PET, "zyh ttt pet2 没有可以展示的内容，不出弹窗", null);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetFloatingWindow(Context context, boolean z, TickleServiceLogic tickleServiceLogic) {
        super(context, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJJIZ = tickleServiceLogic;
    }

    @Override // X.AbstractC1747980vTl
    public final int LJII(int i, int i2, boolean z) {
        int i3;
        int screenHeight;
        int iDp2px;
        int measuredHeight = 0;
        if (z) {
            if (LJIIIZ()) {
                iDp2px = UnitUtils.dp2px(30.0d);
            } else {
                iDp2px = 0;
            }
            boolean z2 = C174600ez.LIZ;
            if (C174600ez.LIZ) {
                ChildNoTouchFrameLayout childNoTouchFrameLayout = this.LJJIL;
                if (childNoTouchFrameLayout != null) {
                    measuredHeight = childNoTouchFrameLayout.getMeasuredHeight();
                }
                i3 = (i + (measuredHeight / 2)) - iDp2px;
                int i4 = DuxPopoverLayout.C;
                screenHeight = DuxPopoverLayout.C * 3;
            } else {
                ChildNoTouchFrameLayout childNoTouchFrameLayout2 = this.LJJIL;
                if (childNoTouchFrameLayout2 != null) {
                    measuredHeight = childNoTouchFrameLayout2.getMeasuredHeight();
                }
                return ((i + (measuredHeight / 2)) - (i2 / 2)) - iDp2px;
            }
        } else {
            ChildNoTouchFrameLayout childNoTouchFrameLayout3 = this.LJJIL;
            if (childNoTouchFrameLayout3 != null) {
                measuredHeight = childNoTouchFrameLayout3.getMeasuredHeight();
            }
            i3 = i + measuredHeight;
            screenHeight = ScreenUtils.getScreenHeight(this.LIZ);
        }
        return i3 - screenHeight;
    }
}
