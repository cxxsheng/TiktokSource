package com.dragon.reader.lib.model;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;

/* loaded from: classes43.dex */
public class ChapterCacheRemovedArgs {
    public String chapterId;
    public List<? extends IDragonPage> pages;

    public ChapterCacheRemovedArgs(String str, List<? extends IDragonPage> list) {
        this.chapterId = str;
        this.pages = list;
    }
}
