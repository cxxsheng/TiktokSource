package com.dragon.reader.lib.datalevel;

import X.C2216441BiB;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.Book;
import com.dragon.reader.lib.datalevel.model.Catalog;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class CatalogProvider extends AbsCatalogProvider {
    public volatile C2216441BiB b = new C2216441BiB(CollectionsKt__CollectionsKt.emptyList(), new LinkedHashMap());

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public List<Catalog> getCatalogTreeList() {
        return this.b.LIZIZ;
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public List<ChapterItem> getChapterItemList() {
        return this.b.LIZ;
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public int getSize() {
        return this.b.LIZJ.size();
    }

    public final void notifyBookChanged() {
        LJFF(getReaderClient().getBookProviderProxy().getBook());
        dispatch(this.b.LIZIZ);
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public ChapterItem getData(int i) {
        return (ChapterItem) CollectionsKt___CollectionsKt.getOrNull(getChapterItemList(), i);
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public String getId(int i) {
        ChapterItem data = getData(i);
        if (data != null) {
            return data.getChapterId();
        }
        return null;
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider, com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.a = readerClient;
        LJFF(readerClient.getBookProviderProxy().getBook());
    }

    public final void LJFF(Book book) {
        List list = CollectionsKt___CollectionsKt.toList(book.getCatalogTreeList());
        Map map = MapsKt__MapsKt.toMap(book.getChapterLinkedHashMap());
        book.getCatalogMaxLevel();
        this.b = new C2216441BiB(list, map);
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public ChapterItem getData(String str) {
        return this.b.LIZJ.get(str);
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public int getIndex(String str) {
        if (str != null && str.length() != 0) {
            return CollectionsKt___CollectionsKt.indexOf((List<? extends ChapterItem>) getChapterItemList(), getData(str));
        }
        return -1;
    }

    public final String LJI(String str) {
        boolean z;
        String chapterId;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        List<ChapterItem> chapterItemList = getChapterItemList();
        for (Object obj : chapterItemList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((ChapterItem) obj).getChapterId(), str) && i2 < chapterItemList.size()) {
                ChapterItem chapterItem = chapterItemList.get(i2);
                ChapterItem linkNextIndexData = chapterItem.getLinkNextIndexData();
                if (linkNextIndexData != null && (chapterId = linkNextIndexData.getChapterId()) != null) {
                    return chapterId;
                }
                return chapterItem.getChapterId();
            }
            i = i2;
        }
        return "";
    }

    @Override // com.dragon.reader.lib.datalevel.AbsCatalogProvider
    public String getPreviousId(String str) {
        boolean z;
        int i;
        int i2 = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        List<ChapterItem> chapterItemList = getChapterItemList();
        for (Object obj : chapterItemList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((ChapterItem) obj).getChapterId(), str) && i2 - 1 >= 0) {
                ChapterItem chapterItem = chapterItemList.get(i);
                if (chapterItem.getLinkNextIndexData() == null) {
                    return chapterItem.getChapterId();
                }
                int i4 = i2 - 2;
                if (i4 >= 0) {
                    return getId(i4);
                }
            }
            i2 = i3;
        }
        return "";
    }
}
