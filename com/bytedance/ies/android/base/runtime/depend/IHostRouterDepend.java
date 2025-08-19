package com.bytedance.ies.android.base.runtime.depend;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.router.IAdRouterDepend", imports = {}))
/* loaded from: classes26.dex */
public interface IHostRouterDepend {
    boolean isHostScheme(String str);

    boolean openHostScheme(String str);
}
