package com.bytedance.android.livesdk.preinflate;

import X.C077U;
import X.InterfaceC277280An5;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes34.dex */
public enum LiveNitaViewInfo implements InterfaceC277280An5 {
    TTLIVE_FRAGMENT_LIVE_ROOM,
    TTLIVE_FRAGMENT_LIVE_PLAY,
    TTLIVE_FRAGMENT_PORTRAIT_INTERACTION,
    TTLIVE_FRAGMENT_LANDSCAPE_INTERACTION,
    TTLIVE_TOOLBARBUTTON_MORE,
    TTLIVE_TOOLBARBUTTON_GAME_GUESS,
    TTLIVE_TOOLBARBUTTON_GAME_PROMOTE_AUDIENCE,
    TTLIVE_TOOLBARBUTTON_WELFARE,
    TTLIVE_TOOLBARBUTTON_INTERACTION_AUDIENCE,
    TTLIVE_TOOLBARBUTTON_INTERACTION,
    TTLIVE_TOOLBARBUTTON_AUDIO_TOGGLE,
    TTLIVE_TOOLBARBUTTON_TICKET_SALE,
    TTLIVE_TOOLBARBUTTON_OPEN_PLATFORM_LYNX_GAME,
    TTLIVE_TOOLBARBUTTON_OPEN_PLATFORM_GAME,
    TTLIVE_TOOLBARBUTTON_OPEN_PLATFORM_MINI_APP,
    TTLIVE_TOOLBARBUTTON_OPEN_PLATFORM_MINI_GAME,
    TTLIVE_TOOLBARBUTTON_COMMERCE,
    TTLIVE_TOOLBARBUTTON_COMMERCE_LIVE_AD,
    TTLIVE_TOOLBARBUTTON_EASTER_EGG,
    TTLIVE_TOOLBARBUTTON_GIFT,
    TTLIVE_TOOLBARBUTTON_SWITCH_SCREEN_ORIENTATION,
    TTLIVE_TOOLBARBUTTON_AIRDROP_GIFT,
    TTLIVE_TOOLBARBUTTON_CASH_EXCHANGE;

    @Override // X.InterfaceC277280An5
    public int getCount() {
        if (C077U.LIZ[ordinal()] == 2) {
            return 2;
        }
        return 1;
    }

    @Override // X.InterfaceC277280An5
    public String getTag() {
        switch (C077U.LIZ[ordinal()]) {
            case 5:
                return "MORE";
            case 6:
                return "GAME_GUESS";
            case 7:
                return "GAME_PROMOTE_AUDIENCE";
            case 8:
                return "WELFARE";
            case 9:
                return "INTERACTION_AUDIENCE";
            case 10:
                return "INTERACTION";
            case 11:
                return "AUDIO_TOGGLE";
            case 12:
                return "TICKET_SALE";
            case 13:
                return "OPEN_PLATFORM_LYNX_GAME";
            case 14:
                return "OPEN_PLATFORM_GAME";
            case 15:
                return "OPEN_PLATFORM_MINI_APP";
            case 16:
                return "OPEN_PLATFORM_MINI_GAME";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "COMMERCE";
            case 18:
                return "COMMERCE_LIVE_AD";
            case 19:
                return "EASTER_EGG";
            case 20:
                return "GIFT";
            case 21:
                return "SWITCH_SCREEN_ORIENTATION";
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return "AIRDROP_GIFT";
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return "CASH_EXCHANGE";
            default:
                return name();
        }
    }

    @Override // X.InterfaceC277280An5
    public int getType() {
        switch (C077U.LIZ[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return 0;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 19:
            case 20:
            case 21:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return 1;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.InterfaceC277280An5
    public int getResId() {
        switch (C077U.LIZ[ordinal()]) {
            case 1:
                return R.layout.__res_0x7f0d3bd4;
            case 2:
                return R.layout.__res_0x7f0d3bd0;
            case 3:
                return R.layout.__res_0x7f0d3bdc;
            case 4:
                return R.layout.__res_0x7f0d3bca;
            case 5:
                return ToolbarButton.MORE.getLayoutId();
            case 6:
                return ToolbarButton.GAME_GUESS.getLayoutId();
            case 7:
                return ToolbarButton.GAME_PROMOTE_AUDIENCE.getLayoutId();
            case 8:
                return ToolbarButton.WELFARE.getLayoutId();
            case 9:
                return ToolbarButton.INTERACTION_AUDIENCE.getLayoutId();
            case 10:
                return ToolbarButton.INTERACTION.getLayoutId();
            case 11:
                return ToolbarButton.AUDIO_TOGGLE.getLayoutId();
            case 12:
                return ToolbarButton.TICKET_SALE.getLayoutId();
            case 13:
                return ToolbarButton.OPEN_PLATFORM_LYNX_GAME.getLayoutId();
            case 14:
                return ToolbarButton.OPEN_PLATFORM_GAME.getLayoutId();
            case 15:
                return ToolbarButton.OPEN_PLATFORM_MINI_APP.getLayoutId();
            case 16:
                return ToolbarButton.OPEN_PLATFORM_MINI_GAME.getLayoutId();
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return ToolbarButton.COMMERCE.getLayoutId();
            case 18:
                return ToolbarButton.COMMERCE_LIVE_AD.getLayoutId();
            case 19:
                return ToolbarButton.EASTER_EGG.getLayoutId();
            case 20:
                return ToolbarButton.GIFT.getLayoutId();
            case 21:
                return ToolbarButton.SWITCH_SCREEN_ORIENTATION.getLayoutId();
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return ToolbarButton.AIRDROP_GIFT.getLayoutId();
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return ToolbarButton.CASH_EXCHANGE.getLayoutId();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
