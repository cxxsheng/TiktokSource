package com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes22.dex */
public final class TeenLongDescVM extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<Status> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status COLLAPSED;
        public static final Status COLLAPSE_START;
        public static final Status EXPANDED;
        public static final Status EXPAND_START;
        public static final Status RENDER_FINISH;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("RENDER_FINISH", 0);
            RENDER_FINISH = status;
            Status status2 = new Status("COLLAPSE_START", 1);
            COLLAPSE_START = status2;
            Status status3 = new Status("COLLAPSED", 2);
            COLLAPSED = status3;
            Status status4 = new Status("EXPAND_START", 3);
            EXPAND_START = status4;
            Status status5 = new Status("EXPANDED", 4);
            EXPANDED = status5;
            Status[] statusArr = {status, status2, status3, status4, status5};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }
}
