package com.dragon.reader.lib.parserlevel.model.page;

import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class ContentPage extends AbsDragonPage {
    public volatile List<String> _fragmentIdList;
    public AbsBackgroundLine backgroundLine;

    @Override // com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage, com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isOriginalPage() {
        return true;
    }

    public final AbsBackgroundLine getBackgroundLine() {
        return this.backgroundLine;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage, com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public List<String> getFragmentIdList() {
        List<String> list = this._fragmentIdList;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final int getContentCount() {
        Iterator<IDragonLine> it = getLineList().iterator();
        int length = 0;
        while (it.hasNext()) {
            IDragonLine next = it.next();
            if (next instanceof AbsMarkingLine) {
                length += ((AbsMarkingLine) next).getText().length();
            }
        }
        return length;
    }

    public final void setFragmentIdList(List<String> list) {
        this._fragmentIdList = list;
    }

    public final void updateOriginalPageCount(int i) {
        setOriginalPageCount(i);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage
    public void onAttachToPageView(PageView pageView) {
        super.onAttachToPageView(pageView);
        AbsBackgroundLine absBackgroundLine = this.backgroundLine;
        if (absBackgroundLine != null) {
            absBackgroundLine.dispatchAttachToPageView(pageView);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage
    public void onDetachToPageView(PageView pageView) {
        super.onDetachToPageView(pageView);
        AbsBackgroundLine absBackgroundLine = this.backgroundLine;
        if (absBackgroundLine != null) {
            absBackgroundLine.dispatchDetachToPageView(pageView);
        }
    }

    public final void setBackgroundLine(AbsBackgroundLine absBackgroundLine) {
        boolean z = true;
        if (!Intrinsics.areEqual(this.backgroundLine, absBackgroundLine)) {
            AbsBackgroundLine absBackgroundLine2 = this.backgroundLine;
            if (absBackgroundLine2 != null) {
                absBackgroundLine2.recycle();
            }
            this.backgroundLine = absBackgroundLine;
            if (absBackgroundLine == null) {
                z = false;
            }
            setTag("flag_force_screen", Boolean.valueOf(z));
        }
    }
}
