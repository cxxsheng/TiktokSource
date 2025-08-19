package com.dragon.reader.lib.interfaces;

import com.dragon.reader.lib.parserlevel.model.page.InterceptArgs;

/* loaded from: classes43.dex */
public interface IPageDataInterceptor extends IClient {
    void onInterceptPage(InterceptArgs interceptArgs);
}
