package com.ss.android.ugc.aweme.goldbooster_api;

import java.util.List;

/* loaded from: classes19.dex */
public interface IPageWhitelistService {
    void setWhitelist(List<String> list);

    boolean shouldShowInPage(String str);

    boolean shouldShowInPageFromContentX(String str);
}
