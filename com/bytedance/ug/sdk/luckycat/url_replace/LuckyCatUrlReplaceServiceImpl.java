package com.bytedance.ug.sdk.luckycat.url_replace;

import com.bytedance.ug.sdk.luckycat.container.url_replace.ILuckyCatUrlReplaceService;

/* loaded from: classes19.dex */
public final class LuckyCatUrlReplaceServiceImpl implements ILuckyCatUrlReplaceService {
    @Override // com.bytedance.ug.sdk.luckycat.container.url_replace.ILuckyCatUrlReplaceService
    public String replaceUrl(String str, boolean z) {
        String newUrl = LuckyCatUrlManager.INSTANCE.getNewUrl(str, z);
        if (newUrl != null) {
            return newUrl;
        }
        return str;
    }
}
