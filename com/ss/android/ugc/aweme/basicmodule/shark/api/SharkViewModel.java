package com.ss.android.ugc.aweme.basicmodule.shark.api;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public final class SharkViewModel extends ViewModel {
    public final MutableLiveData<SharkViewLifecycle> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SharkViewLifecycle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SharkViewLifecycle[] $VALUES;
        public static final SharkViewLifecycle ON_ATTACH_WINDOW;
        public static final SharkViewLifecycle ON_CREATE;
        public static final SharkViewLifecycle ON_CREATE_VIEW;
        public static final SharkViewLifecycle ON_DESTROY;
        public static final SharkViewLifecycle ON_DETACH_WINDOW;
        public static final SharkViewLifecycle ON_PAGE_PAUSE;
        public static final SharkViewLifecycle ON_PAGE_RESUME;

        public static EnumEntries<SharkViewLifecycle> getEntries() {
            return $ENTRIES;
        }

        public static SharkViewLifecycle[] values() {
            return (SharkViewLifecycle[]) $VALUES.clone();
        }

        static {
            SharkViewLifecycle sharkViewLifecycle = new SharkViewLifecycle("ON_CREATE", 0);
            ON_CREATE = sharkViewLifecycle;
            SharkViewLifecycle sharkViewLifecycle2 = new SharkViewLifecycle("ON_CREATE_VIEW", 1);
            ON_CREATE_VIEW = sharkViewLifecycle2;
            SharkViewLifecycle sharkViewLifecycle3 = new SharkViewLifecycle("ON_ATTACH_WINDOW", 2);
            ON_ATTACH_WINDOW = sharkViewLifecycle3;
            SharkViewLifecycle sharkViewLifecycle4 = new SharkViewLifecycle("ON_PAGE_RESUME", 3);
            ON_PAGE_RESUME = sharkViewLifecycle4;
            SharkViewLifecycle sharkViewLifecycle5 = new SharkViewLifecycle("ON_PAGE_PAUSE", 4);
            ON_PAGE_PAUSE = sharkViewLifecycle5;
            SharkViewLifecycle sharkViewLifecycle6 = new SharkViewLifecycle("ON_DETACH_WINDOW", 5);
            ON_DETACH_WINDOW = sharkViewLifecycle6;
            SharkViewLifecycle sharkViewLifecycle7 = new SharkViewLifecycle("ON_DESTROY", 6);
            ON_DESTROY = sharkViewLifecycle7;
            SharkViewLifecycle[] sharkViewLifecycleArr = {sharkViewLifecycle, sharkViewLifecycle2, sharkViewLifecycle3, sharkViewLifecycle4, sharkViewLifecycle5, sharkViewLifecycle6, sharkViewLifecycle7};
            $VALUES = sharkViewLifecycleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sharkViewLifecycleArr);
        }

        public static SharkViewLifecycle valueOf(String str) {
            return (SharkViewLifecycle) Enum.valueOf(SharkViewLifecycle.class, str);
        }

        public SharkViewLifecycle(String str, int i) {
        }
    }
}
