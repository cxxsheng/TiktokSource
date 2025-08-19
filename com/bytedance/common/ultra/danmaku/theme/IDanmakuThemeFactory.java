package com.bytedance.common.ultra.danmaku.theme;

import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;

/* loaded from: classes14.dex */
public interface IDanmakuThemeFactory<T extends IDanmakuTheme> {
    T createTheme(DanmakuConfig danmakuConfig, IDanmakuTheme.Mode mode);
}
