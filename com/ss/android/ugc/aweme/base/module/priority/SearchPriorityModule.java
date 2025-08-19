package com.ss.android.ugc.aweme.base.module.priority;

import X.C0Y2U;
import X.C863710Xni;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchPriorityModule extends SearchBaseUIModule implements C0Y2U {
    public SearchPriorityModule() {
        this(0, 3);
    }

    public abstract int LJJIFFI(QModel qModel);

    public abstract SearchEntry LJJII();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SearchEntry {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchEntry[] $VALUES;
        public static final SearchEntry ANCHOR_NORMAL_SUB_MODULE;
        public static final SearchEntry ANCHOR_POINT;
        public static final SearchEntry ANCHOR_SUB_MODULE;
        public static final SearchEntry BOTTOM_BAR;
        public static final SearchEntry BOTTOM_BAR_SUB_MODULE;
        public static final SearchEntry LEFT_TOP_TAG;
        public static final SearchEntry VIDEO_CONTENT_WIDGET_MODULE;
        public static final SearchEntry VIDEO_COVER;
        public static final SearchEntry VIDEO_COVER_SUB_MODULE;
        public static final SearchEntry VIDEO_WIDGET;

        public static EnumEntries<SearchEntry> getEntries() {
            return $ENTRIES;
        }

        public static SearchEntry[] values() {
            return (SearchEntry[]) $VALUES.clone();
        }

        static {
            SearchEntry searchEntry = new SearchEntry("ANCHOR_POINT", 0);
            ANCHOR_POINT = searchEntry;
            SearchEntry searchEntry2 = new SearchEntry("ANCHOR_SUB_MODULE", 1);
            ANCHOR_SUB_MODULE = searchEntry2;
            SearchEntry searchEntry3 = new SearchEntry("ANCHOR_NORMAL_SUB_MODULE", 2);
            ANCHOR_NORMAL_SUB_MODULE = searchEntry3;
            SearchEntry searchEntry4 = new SearchEntry("BOTTOM_BAR", 3);
            BOTTOM_BAR = searchEntry4;
            SearchEntry searchEntry5 = new SearchEntry("BOTTOM_BAR_SUB_MODULE", 4);
            BOTTOM_BAR_SUB_MODULE = searchEntry5;
            SearchEntry searchEntry6 = new SearchEntry("VIDEO_WIDGET", 5);
            VIDEO_WIDGET = searchEntry6;
            SearchEntry searchEntry7 = new SearchEntry("VIDEO_CONTENT_WIDGET_MODULE", 6);
            VIDEO_CONTENT_WIDGET_MODULE = searchEntry7;
            SearchEntry searchEntry8 = new SearchEntry("VIDEO_COVER", 7);
            VIDEO_COVER = searchEntry8;
            SearchEntry searchEntry9 = new SearchEntry("VIDEO_COVER_SUB_MODULE", 8);
            VIDEO_COVER_SUB_MODULE = searchEntry9;
            SearchEntry searchEntry10 = new SearchEntry("LEFT_TOP_TAG", 9);
            LEFT_TOP_TAG = searchEntry10;
            SearchEntry[] searchEntryArr = {searchEntry, searchEntry2, searchEntry3, searchEntry4, searchEntry5, searchEntry6, searchEntry7, searchEntry8, searchEntry9, searchEntry10};
            $VALUES = searchEntryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchEntryArr);
        }

        public static SearchEntry valueOf(String str) {
            return (SearchEntry) Enum.valueOf(SearchEntry.class, str);
        }

        public SearchEntry(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public String groupId() {
        return LJJII().name();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        int iLJJIFFI = LJJIFFI(qModel);
        if (iLJJIFFI == 0 && !LJJIII(qModel)) {
            return 8;
        }
        return iLJJIFFI;
    }

    public final boolean LJJIII(QModel qModel) {
        C863710Xni c863710Xni;
        SearchCardParams searchCardParams;
        SearchEntry searchEntryLJJII = null;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null) {
            c863710Xni = searchCardParams.f8618t;
        } else {
            c863710Xni = null;
        }
        if (c863710Xni != null) {
            SearchEntry searchEntry = LJJII();
            Intrinsics.checkNotNullParameter(searchEntry, "searchEntry");
            SearchPriorityModule searchPriorityModule = c863710Xni.LIZ.get(searchEntry);
            if (searchPriorityModule != null) {
                return Intrinsics.areEqual(searchPriorityModule.getClass().getSimpleName(), getClass().getSimpleName());
            }
        }
        List<QUIModule> subModules = getSubModules();
        if (subModules != null) {
            SearchPriorityModule searchPriorityModule2 = null;
            for (QUIModule qUIModule : subModules) {
                if (qUIModule instanceof SearchPriorityModule) {
                    SearchPriorityModule searchPriorityModule3 = (SearchPriorityModule) qUIModule;
                    if (searchPriorityModule3.visibility(qModel) == 0) {
                        if (searchPriorityModule2 == null) {
                            searchEntryLJJII = searchPriorityModule3.LJJII();
                        } else if (searchEntryLJJII != searchPriorityModule3.LJJII() || searchPriorityModule3.priority() <= searchPriorityModule2.priority()) {
                        }
                        searchPriorityModule2 = searchPriorityModule3;
                    }
                }
            }
            if (searchEntryLJJII != null) {
                if (c863710Xni != null) {
                    c863710Xni.LIZ.remove(searchEntryLJJII);
                }
                if (searchPriorityModule2 != null && c863710Xni != null) {
                    c863710Xni.LIZ.put(searchEntryLJJII, searchPriorityModule2);
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchPriorityModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(null, i, layoutParams, 0 == true ? 1 : 0, 9);
    }

    public /* synthetic */ SearchPriorityModule(int i, int i2) {
        this((i2 & 1) != 0 ? -1 : i, (ViewGroup.LayoutParams) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Iterator<QUIModule> it = conflictModule.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            QUIModule next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            QUIModule qUIModule = next;
            if (qUIModule instanceof C0Y2U) {
                if (((C0Y2U) qUIModule).priority() >= priority() && qUIModule.visibility(qModel) == 0) {
                    return QUIAction.HIDE;
                }
            } else {
                return QUIAction.HIDE;
            }
        }
        return QUIAction.REPLACE;
    }
}
