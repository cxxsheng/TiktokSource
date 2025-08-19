package com.ss.android.ugc.aweme.search.components.monitor;

import com.ss.android.ugc.aweme.search.ParamsBundle;
import java.io.Serializable;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "收敛逻辑存在一些问题并且通道化完成后作用不大，弃用")
/* loaded from: classes15.dex */
public interface ChannelLogHandler extends Serializable {
    Map<String, String> handleLogData(String str, ParamsBundle paramsBundle);
}
