package com.dragon.reader.lib.model;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;

/* loaded from: classes43.dex */
public final class LayoutFinishArgs {
    public final String chapterId;
    public final List<IDragonPage> pageDataList;

    public final String getChapterId() {
        return this.chapterId;
    }

    public final List<IDragonPage> getPageDataList() {
        return this.pageDataList;
    }

    public LayoutFinishArgs(String str, List list) {
        this.chapterId = str;
        this.pageDataList = list;
    }
}
