package com.dragon.reader.lib.model;

import com.dragon.reader.lib.drawlevel.view.PageViewLayout;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;

/* loaded from: classes43.dex */
public class PageViewUpdateArgs {
    public final IDragonPage data;
    public final PageViewLayout viewLayout;

    public IDragonPage getData() {
        return this.data;
    }

    public PageViewLayout getViewLayout() {
        return this.viewLayout;
    }

    public PageViewUpdateArgs(PageViewLayout pageViewLayout, IDragonPage iDragonPage) {
        this.viewLayout = pageViewLayout;
        this.data = iDragonPage;
    }
}
