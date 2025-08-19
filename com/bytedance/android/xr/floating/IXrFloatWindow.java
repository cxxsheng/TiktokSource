package com.bytedance.android.xr.floating;

import X.C1815130xE4;
import X.InterfaceC1328140kYb;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public interface IXrFloatWindow {
    void LJFF(DialogFragment dialogFragment);

    void LJIIL(FragmentActivity fragmentActivity);

    C1815130xE4 LJIILIIL();

    XrFloatingWindowParam LJIILJJIL();

    View LJIILL();

    void LJIILLIIL();

    void LJIIZILJ(DialogFragment dialogFragment);

    void LJIJ();

    void LJIJI(InterfaceC1328140kYb interfaceC1328140kYb);

    void LJIJJ(View view, ViewGroup.LayoutParams layoutParams);

    ViewGroup getRootView();

    void hide();

    boolean isShowing();

    void onFloatingUiEvent(int i, Object obj, String str);

    void show();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FloatingUIEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FloatingUIEvent[] $VALUES;
        public static final FloatingUIEvent ADAPT_FOR_PAD_ROTATION;
        public static final FloatingUIEvent UPDATE_FORBID_REGIONS;
        public static final FloatingUIEvent UPDATE_POSITION_FOR_KEYBOARD;
        public static final FloatingUIEvent UPDATE_SIZE;
        public final int value;

        public static EnumEntries<FloatingUIEvent> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static FloatingUIEvent[] values() {
            return (FloatingUIEvent[]) $VALUES.clone();
        }

        static {
            FloatingUIEvent floatingUIEvent = new FloatingUIEvent("UPDATE_FORBID_REGIONS", 0, 301);
            UPDATE_FORBID_REGIONS = floatingUIEvent;
            FloatingUIEvent floatingUIEvent2 = new FloatingUIEvent("UPDATE_SIZE", 1, 302);
            UPDATE_SIZE = floatingUIEvent2;
            FloatingUIEvent floatingUIEvent3 = new FloatingUIEvent("ADAPT_FOR_PAD_ROTATION", 2, 303);
            ADAPT_FOR_PAD_ROTATION = floatingUIEvent3;
            FloatingUIEvent floatingUIEvent4 = new FloatingUIEvent("UPDATE_POSITION_FOR_KEYBOARD", 3, 304);
            UPDATE_POSITION_FOR_KEYBOARD = floatingUIEvent4;
            FloatingUIEvent[] floatingUIEventArr = {floatingUIEvent, floatingUIEvent2, floatingUIEvent3, floatingUIEvent4};
            $VALUES = floatingUIEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(floatingUIEventArr);
        }

        public static FloatingUIEvent valueOf(String str) {
            return (FloatingUIEvent) Enum.valueOf(FloatingUIEvent.class, str);
        }

        public FloatingUIEvent(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
