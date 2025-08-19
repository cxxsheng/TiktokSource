package com.ss.android.ugc.aweme.filter.view.internal.main;

import X.C1359830lNi;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface IFilterListViewSelectionViewModel {
    void rX0(FilterBean filterBean, long j, FilterSelectReason filterSelectReason);

    LiveData<C1359830lNi> zj1();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class FilterSelectReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FilterSelectReason[] $VALUES;
        public static final FilterSelectReason SELECT_FILTER_AND_UPDATE_UI;
        public static final FilterSelectReason UPDATE_UI_ONLY;

        public static EnumEntries<FilterSelectReason> getEntries() {
            return $ENTRIES;
        }

        public static FilterSelectReason[] values() {
            return (FilterSelectReason[]) $VALUES.clone();
        }

        static {
            FilterSelectReason filterSelectReason = new FilterSelectReason("UPDATE_UI_ONLY", 0);
            UPDATE_UI_ONLY = filterSelectReason;
            FilterSelectReason filterSelectReason2 = new FilterSelectReason("SELECT_FILTER_AND_UPDATE_UI", 1);
            SELECT_FILTER_AND_UPDATE_UI = filterSelectReason2;
            FilterSelectReason[] filterSelectReasonArr = {filterSelectReason, filterSelectReason2};
            $VALUES = filterSelectReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(filterSelectReasonArr);
        }

        public static FilterSelectReason valueOf(String str) {
            return (FilterSelectReason) Enum.valueOf(FilterSelectReason.class, str);
        }

        public FilterSelectReason(String str, int i) {
        }
    }
}
