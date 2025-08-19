package com.ss.android.ugc.aweme.im.group.impl.business.album.config.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.abtest.MessageTypeData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_shared_album_msg_whitelist")
/* loaded from: classes6.dex */
public final class SharedAlbumMsgWhiteListSetting {

    @Group(isDefault = true)
    public static final MessageTypeData[] LIZ = {new MessageTypeData(27, null), new MessageTypeData(30, null)};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(272));
}
