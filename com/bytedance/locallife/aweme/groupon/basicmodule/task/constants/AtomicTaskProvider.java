package com.bytedance.locallife.aweme.groupon.basicmodule.task.constants;

import X.C977750bRS;
import X.C977770bRU;
import X.C977780bRV;
import X.C977800bRX;
import X.C977830bRa;
import X.C977900bRh;
import X.C977920bRj;
import X.C977950bRm;
import X.C977980bRp;
import X.C977990bRq;
import X.C978020bRt;
import X.C978030bRu;
import X.C978100bS1;
import X.C978110bS2;
import X.C978120bS3;
import X.C978130bS4;
import X.C978150bS6;
import X.C978160bS7;
import X.C978180bS9;
import X.C978190bSA;
import X.C978280bSJ;
import X.C978740bT3;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class AtomicTaskProvider {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtomicTaskProvider[] $VALUES;
    public static final AtomicTaskProvider bottomBarTask;
    public static final AtomicTaskProvider diamondBubbleTask;
    public static final AtomicTaskProvider diamondCardOperateTask;
    public static final AtomicTaskProvider diamondExposeTask;
    public static final AtomicTaskProvider diamondHighlightTask;
    public static final AtomicTaskProvider feedCardHighlightTask;
    public static final AtomicTaskProvider feedCommonDialogShowTask;
    public static final AtomicTaskProvider feedCommonDialogTask;
    public static final AtomicTaskProvider feedDeleteCardTask;
    public static final AtomicTaskProvider feedInsertCardTask;
    public static final AtomicTaskProvider feedPartlyRefreshTask;
    public static final AtomicTaskProvider grouponElementGuideBubbleTask;
    public static final AtomicTaskProvider grouponInnerPushTask;
    public static final AtomicTaskProvider grouponLiveWindowShowTask;
    public static final AtomicTaskProvider grouponLynxEventTask;
    public static final AtomicTaskProvider grouponSearchRefreshTask;
    public static final AtomicTaskProvider grouponTaskRequestTask;
    public static final AtomicTaskProvider grouponToastTask;
    public static final AtomicTaskProvider grouponTopBubbleTask;
    public static final AtomicTaskProvider grouponUpdateTabTask;
    public static final AtomicTaskProvider guessLikeInsertCardTask;
    public static final AtomicTaskProvider halfScreedDialogTask;
    public static final AtomicTaskProvider nearbyC2ScrollTask;
    public final Class<?> taskBuilderClassName;
    public final String taskId;

    public static EnumEntries<AtomicTaskProvider> getEntries() {
        return $ENTRIES;
    }

    public final Class<?> getTaskBuilderClassName() {
        return this.taskBuilderClassName;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public static AtomicTaskProvider[] values() {
        return (AtomicTaskProvider[]) $VALUES.clone();
    }

    static {
        AtomicTaskProvider atomicTaskProvider = new AtomicTaskProvider("halfScreedDialogTask", 0, "half_screen_dialog_task", C978740bT3.class);
        halfScreedDialogTask = atomicTaskProvider;
        AtomicTaskProvider atomicTaskProvider2 = new AtomicTaskProvider("nearbyC2ScrollTask", 1, "nearby_c2_scroll_task", C977920bRj.class);
        nearbyC2ScrollTask = atomicTaskProvider2;
        AtomicTaskProvider atomicTaskProvider3 = new AtomicTaskProvider("feedCardHighlightTask", 2, "feed_card_highlight_task", C977950bRm.class);
        feedCardHighlightTask = atomicTaskProvider3;
        AtomicTaskProvider atomicTaskProvider4 = new AtomicTaskProvider("feedCommonDialogTask", 3, "common_dialog_task", C978130bS4.class);
        feedCommonDialogTask = atomicTaskProvider4;
        AtomicTaskProvider atomicTaskProvider5 = new AtomicTaskProvider("feedCommonDialogShowTask", 4, "feed_common_dialog_show_task", C978160bS7.class);
        feedCommonDialogShowTask = atomicTaskProvider5;
        AtomicTaskProvider atomicTaskProvider6 = new AtomicTaskProvider("bottomBarTask", 5, "bottom_bar_task", C978130bS4.class);
        bottomBarTask = atomicTaskProvider6;
        AtomicTaskProvider atomicTaskProvider7 = new AtomicTaskProvider("diamondHighlightTask", 6, "diamond_highlight_task", C978110bS2.class);
        diamondHighlightTask = atomicTaskProvider7;
        AtomicTaskProvider atomicTaskProvider8 = new AtomicTaskProvider("diamondExposeTask", 7, "diamond_expose_task", C978120bS3.class);
        diamondExposeTask = atomicTaskProvider8;
        AtomicTaskProvider atomicTaskProvider9 = new AtomicTaskProvider("diamondBubbleTask", 8, "diamond_bubble_task", C978150bS6.class);
        diamondBubbleTask = atomicTaskProvider9;
        AtomicTaskProvider atomicTaskProvider10 = new AtomicTaskProvider("diamondCardOperateTask", 9, "diamond_card_operate_task", C978030bRu.class);
        diamondCardOperateTask = atomicTaskProvider10;
        AtomicTaskProvider atomicTaskProvider11 = new AtomicTaskProvider("feedInsertCardTask", 10, "feed_insert_card_task", C978020bRt.class);
        feedInsertCardTask = atomicTaskProvider11;
        AtomicTaskProvider atomicTaskProvider12 = new AtomicTaskProvider("feedDeleteCardTask", 11, "feed_delete_card_task", C977990bRq.class);
        feedDeleteCardTask = atomicTaskProvider12;
        AtomicTaskProvider atomicTaskProvider13 = new AtomicTaskProvider("grouponLynxEventTask", 12, "groupon_lynx_event_task", C978100bS1.class);
        grouponLynxEventTask = atomicTaskProvider13;
        AtomicTaskProvider atomicTaskProvider14 = new AtomicTaskProvider("grouponSearchRefreshTask", 13, "groupon_search_refresh_task", C977900bRh.class);
        grouponSearchRefreshTask = atomicTaskProvider14;
        AtomicTaskProvider atomicTaskProvider15 = new AtomicTaskProvider("grouponToastTask", 14, "groupon_toast_task", C977830bRa.class);
        grouponToastTask = atomicTaskProvider15;
        AtomicTaskProvider atomicTaskProvider16 = new AtomicTaskProvider("grouponTopBubbleTask", 15, "groupon_top_bubble_task", C978190bSA.class);
        grouponTopBubbleTask = atomicTaskProvider16;
        AtomicTaskProvider atomicTaskProvider17 = new AtomicTaskProvider("grouponElementGuideBubbleTask", 16, "groupon_element_guide_bubble_task", C978180bS9.class);
        grouponElementGuideBubbleTask = atomicTaskProvider17;
        AtomicTaskProvider atomicTaskProvider18 = new AtomicTaskProvider("grouponLiveWindowShowTask", 17, "live_window_show_task", C977980bRp.class);
        grouponLiveWindowShowTask = atomicTaskProvider18;
        AtomicTaskProvider atomicTaskProvider19 = new AtomicTaskProvider("feedPartlyRefreshTask", 18, "feed_partly_refresh_task", C977750bRS.class);
        feedPartlyRefreshTask = atomicTaskProvider19;
        AtomicTaskProvider atomicTaskProvider20 = new AtomicTaskProvider("grouponInnerPushTask", 19, "groupon_inner_push_task", C978280bSJ.class);
        grouponInnerPushTask = atomicTaskProvider20;
        AtomicTaskProvider atomicTaskProvider21 = new AtomicTaskProvider("guessLikeInsertCardTask", 20, "guess_like_insert_card_task", C977780bRV.class);
        guessLikeInsertCardTask = atomicTaskProvider21;
        AtomicTaskProvider atomicTaskProvider22 = new AtomicTaskProvider("grouponTaskRequestTask", 21, "groupon_task_request_task", C977800bRX.class);
        grouponTaskRequestTask = atomicTaskProvider22;
        AtomicTaskProvider atomicTaskProvider23 = new AtomicTaskProvider("grouponUpdateTabTask", 22, "refresh_categorical_tab", C977770bRU.class);
        grouponUpdateTabTask = atomicTaskProvider23;
        AtomicTaskProvider[] atomicTaskProviderArr = {atomicTaskProvider, atomicTaskProvider2, atomicTaskProvider3, atomicTaskProvider4, atomicTaskProvider5, atomicTaskProvider6, atomicTaskProvider7, atomicTaskProvider8, atomicTaskProvider9, atomicTaskProvider10, atomicTaskProvider11, atomicTaskProvider12, atomicTaskProvider13, atomicTaskProvider14, atomicTaskProvider15, atomicTaskProvider16, atomicTaskProvider17, atomicTaskProvider18, atomicTaskProvider19, atomicTaskProvider20, atomicTaskProvider21, atomicTaskProvider22, atomicTaskProvider23};
        $VALUES = atomicTaskProviderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atomicTaskProviderArr);
    }

    public static AtomicTaskProvider valueOf(String str) {
        return (AtomicTaskProvider) Enum.valueOf(AtomicTaskProvider.class, str);
    }

    public AtomicTaskProvider(String str, int i, String str2, Class cls) {
        this.taskId = str2;
        this.taskBuilderClassName = cls;
    }
}
