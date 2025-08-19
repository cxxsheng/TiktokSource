package com.bytedance.ies.android.base.runtime.depend;

import X.InterfaceC19572811b9;
import android.content.Context;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.user.IAdUserDepend", imports = {}))
/* loaded from: classes26.dex */
public interface IUserDepend {
    String getAvatarURL();

    String getNickname();

    String getSecUid();

    String getUniqueID();

    String getUserId();

    boolean hasBoundPhone();

    boolean hasLogin();

    void login(Context context, InterfaceC19572811b9 interfaceC19572811b9);

    void logout(Context context);
}
