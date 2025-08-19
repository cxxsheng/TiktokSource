package com.ss.android.ugc.aweme.tools.infini.filter;

import X.C705340Rer;
import X.InterfaceC741680SwN;
import androidx.lifecycle.LiveData;
import com.bytedance.als.feature.FeatureApiComponent;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface InfiniFilterApi extends FeatureApiComponent {
    C705340Rer<Integer> Dg0();

    void Ik(InterfaceC741680SwN interfaceC741680SwN, FilterBean filterBean, float f);

    LiveData<Boolean> LIZLLL();

    void LJJJIL();

    ShowPanelFrom LJJLIIIJLJLI();

    void LLLIIIL();

    int Rh();

    void Sy(boolean z, ShowPanelFrom showPanelFrom);

    void Uy(InterfaceC741680SwN interfaceC741680SwN, FilterBean filterBean, long j, boolean z);

    LiveData<Unit> V8();

    LiveData<FilterPanelTab> getCurrentTab();

    boolean k9();

    void onCancel();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes24.dex */
    public static final class ShowPanelFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShowPanelFrom[] $VALUES;
        public static final ShowPanelFrom ADVANCE_EDITOR;
        public static final ShowPanelFrom EDIT_PAGE;

        public static EnumEntries<ShowPanelFrom> getEntries() {
            return $ENTRIES;
        }

        public static ShowPanelFrom[] values() {
            return (ShowPanelFrom[]) $VALUES.clone();
        }

        static {
            ShowPanelFrom showPanelFrom = new ShowPanelFrom("EDIT_PAGE", 0);
            EDIT_PAGE = showPanelFrom;
            ShowPanelFrom showPanelFrom2 = new ShowPanelFrom("ADVANCE_EDITOR", 1);
            ADVANCE_EDITOR = showPanelFrom2;
            ShowPanelFrom[] showPanelFromArr = {showPanelFrom, showPanelFrom2};
            $VALUES = showPanelFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(showPanelFromArr);
        }

        public static ShowPanelFrom valueOf(String str) {
            return (ShowPanelFrom) Enum.valueOf(ShowPanelFrom.class, str);
        }

        public ShowPanelFrom(String str, int i) {
        }
    }
}
