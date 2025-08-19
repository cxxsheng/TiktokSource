package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IOfficialChannelInfoModelExtensionKt {
    public static final List<String> getHostUids(IOfficialChannelInfo iOfficialChannelInfo) {
        Intrinsics.checkNotNullParameter(iOfficialChannelInfo, "<this>");
        return UserIdCompat.Companion.userIds(iOfficialChannelInfo.getHostAwemeUids(), iOfficialChannelInfo.getHostOpenIds());
    }
}
