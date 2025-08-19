package com.ss.android.ugc.aweme.im.abtest;

import X.C1722380uoT;
import X.C1722390uoU;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_message_bubble_close_friend_color_setting")
/* loaded from: classes29.dex */
public final class CloseFriendBubbleColorExp {

    @Group(isDefault = true, value = "默认")
    public static final C1722380uoT LIZ = new C1722380uoT(new C1722390uoU("A94FF0", "683AF4", "9662FF"), new C1722390uoU("A94FF0", "683AF4", "9662FF"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));

    public static C1722380uoT LIZ() {
        return (C1722380uoT) LIZIZ.getValue();
    }
}
