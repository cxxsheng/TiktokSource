package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule;

import X.C1184770gpM;
import X.C1205740hNB;
import X.InterfaceC1206070hNi;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes20.dex */
public final class QueryBindingStateViewModel extends QViewModel {
    public InterfaceC1206070hNi a;
    public AiQueryCardState b = AiQueryCardState.LOADING;
    public final C1184770gpM<C1205740hNB> c = new C1184770gpM<>();
    public final C1184770gpM<SearchAiQueryData> d = new C1184770gpM<>();
    public final C1184770gpM<BindStat> e = new C1184770gpM<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BindStat {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BindStat[] $VALUES;
        public static final BindStat BEFORE_BIND;
        public static final BindStat ON_BIND;
        public static final BindStat ON_VIEW_RECYCLED;
        public static final BindStat PRE_DEAL_QUERY;
        public static final BindStat REFRESH_SELECT_TEXT_SIZE;
        public static final BindStat REFRESH_STATE;

        public static EnumEntries<BindStat> getEntries() {
            return $ENTRIES;
        }

        public static BindStat[] values() {
            return (BindStat[]) $VALUES.clone();
        }

        static {
            BindStat bindStat = new BindStat("PRE_DEAL_QUERY", 0);
            PRE_DEAL_QUERY = bindStat;
            BindStat bindStat2 = new BindStat("BEFORE_BIND", 1);
            BEFORE_BIND = bindStat2;
            BindStat bindStat3 = new BindStat("ON_BIND", 2);
            ON_BIND = bindStat3;
            BindStat bindStat4 = new BindStat("REFRESH_STATE", 3);
            REFRESH_STATE = bindStat4;
            BindStat bindStat5 = new BindStat("ON_VIEW_RECYCLED", 4);
            ON_VIEW_RECYCLED = bindStat5;
            BindStat bindStat6 = new BindStat("REFRESH_SELECT_TEXT_SIZE", 5);
            REFRESH_SELECT_TEXT_SIZE = bindStat6;
            BindStat[] bindStatArr = {bindStat, bindStat2, bindStat3, bindStat4, bindStat5, bindStat6};
            $VALUES = bindStatArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bindStatArr);
        }

        public static BindStat valueOf(String str) {
            return (BindStat) Enum.valueOf(BindStat.class, str);
        }

        public BindStat(String str, int i) {
        }
    }
}
