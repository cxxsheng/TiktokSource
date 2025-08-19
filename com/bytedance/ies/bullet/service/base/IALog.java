package com.bytedance.ies.bullet.service.base;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "容器内部已经不再使用，设置不生效", replaceWith = @ReplaceWith(expression = "UGLogger.IALog", imports = {}))
/* loaded from: classes.dex */
public interface IALog {
    void d(String str, String str2);

    void e(String str, String str2);

    void e(String str, String str2, Throwable th);

    long getALogSimpleWriteFuncAddr();

    void i(String str, String str2);

    void v(String str, String str2);

    void w(String str, String str2);

    void w(String str, String str2, Throwable th);
}
