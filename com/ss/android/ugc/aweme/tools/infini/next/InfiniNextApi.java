package com.ss.android.ugc.aweme.tools.infini.next;

import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.gamora.editor.next.task.TaskNavigator;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface InfiniNextApi extends InterfaceC383470Ety {
    void AK();

    void BW0(boolean z);

    int JX(TaskNavigator taskNavigator, boolean z, boolean z2, Function1<? super CreationData, Unit> function1);

    MutableLiveData Jk1();

    MutableLiveData Ks();

    MutableLiveData Mj0();

    void P10();

    void Rs(long j, boolean z);

    MutableLiveData e5();

    MutableLiveData fw0();

    void sD0();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LeaveEditEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LeaveEditEvent[] $VALUES;
        public static final LeaveEditEvent TO_NORMAL_PUBLISH;
        public static final LeaveEditEvent TO_PUBLISH_PAGE;
        public static final LeaveEditEvent TO_QUICK_PUBLISH;
        public static final LeaveEditEvent TO_SAVE_EDIT;

        public static EnumEntries<LeaveEditEvent> getEntries() {
            return $ENTRIES;
        }

        public static LeaveEditEvent[] values() {
            return (LeaveEditEvent[]) $VALUES.clone();
        }

        static {
            LeaveEditEvent leaveEditEvent = new LeaveEditEvent("TO_PUBLISH_PAGE", 0);
            TO_PUBLISH_PAGE = leaveEditEvent;
            LeaveEditEvent leaveEditEvent2 = new LeaveEditEvent("TO_QUICK_PUBLISH", 1);
            TO_QUICK_PUBLISH = leaveEditEvent2;
            LeaveEditEvent leaveEditEvent3 = new LeaveEditEvent("TO_NORMAL_PUBLISH", 2);
            TO_NORMAL_PUBLISH = leaveEditEvent3;
            LeaveEditEvent leaveEditEvent4 = new LeaveEditEvent("TO_SAVE_EDIT", 3);
            TO_SAVE_EDIT = leaveEditEvent4;
            LeaveEditEvent[] leaveEditEventArr = {leaveEditEvent, leaveEditEvent2, leaveEditEvent3, leaveEditEvent4};
            $VALUES = leaveEditEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(leaveEditEventArr);
        }

        public static LeaveEditEvent valueOf(String str) {
            return (LeaveEditEvent) Enum.valueOf(LeaveEditEvent.class, str);
        }

        public LeaveEditEvent(String str, int i) {
        }
    }
}
