package com.ss.android.ugc.aweme.local_test.services;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class PanelItemInfo {
    public final String author;
    public final String desc;
    public final String itemTitle;

    public final String getAuthor() {
        return this.author;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getItemTitle() {
        return this.itemTitle;
    }

    public PanelItemInfo(String itemTitle, String desc, String author) {
        Intrinsics.checkNotNullParameter(itemTitle, "itemTitle");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(author, "author");
        this.itemTitle = itemTitle;
        this.desc = desc;
        this.author = author;
    }
}
