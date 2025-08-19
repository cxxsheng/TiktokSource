package com.dragon.reader.lib.parserlevel.model.page;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes43.dex */
public final class EmptyPage extends AbsDragonPage {
    public final IRedirectProcessor a;

    public EmptyPage() {
        this(null, null, 0, 0, null, 31, null);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final boolean compressSpace(float f) {
        return false;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyPage{chapterId:");
        sb.append(getChapterId());
        sb.append(", name:");
        sb.append(getName());
        sb.append(", pageIndex:");
        sb.append(getIndex());
        sb.append(", count:");
        sb.append(getCount());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public EmptyPage(String str, int i) {
        this(str, "", i, 0, null, 24, null);
    }

    public EmptyPage(String str, String str2, int i, int i2, IRedirectProcessor iRedirectProcessor, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i3 & 1) != 0 ? "" : str;
        str2 = (i3 & 2) != 0 ? "" : str2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        this.a = (i3 & 16) != 0 ? null : iRedirectProcessor;
        setChapterId(str);
        setName(str2);
        setIndex(i);
        setCount(i2);
    }
}
