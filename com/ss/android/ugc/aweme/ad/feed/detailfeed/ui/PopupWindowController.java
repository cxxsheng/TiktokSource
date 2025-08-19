package com.ss.android.ugc.aweme.ad.feed.detailfeed.ui;

import X.C21573619Oh;
import X.InterfaceC21574419Op;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PopupWindowController {
    public InterfaceC21574419Op LIZ;
    public final Set<WINDOW> LIZIZ = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WINDOW {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WINDOW[] $VALUES;
        public static final WINDOW DIALOG;
        public static final WINDOW LIGHT_INTERACTION;

        public static EnumEntries<WINDOW> getEntries() {
            return $ENTRIES;
        }

        public static WINDOW[] values() {
            return (WINDOW[]) $VALUES.clone();
        }

        static {
            WINDOW window = new WINDOW("DIALOG", 0);
            DIALOG = window;
            WINDOW window2 = new WINDOW("LIGHT_INTERACTION", 1);
            LIGHT_INTERACTION = window2;
            WINDOW[] windowArr = {window, window2};
            $VALUES = windowArr;
            $ENTRIES = EnumEntriesKt.enumEntries(windowArr);
        }

        public static WINDOW valueOf(String str) {
            return (WINDOW) Enum.valueOf(WINDOW.class, str);
        }

        public WINDOW(String str, int i) {
        }
    }

    public PopupWindowController(C21573619Oh c21573619Oh) {
        this.LIZ = c21573619Oh;
    }

    public final void LIZ(WINDOW window) {
        InterfaceC21574419Op interfaceC21574419Op;
        Intrinsics.checkNotNullParameter(window, "window");
        if (!this.LIZIZ.isEmpty()) {
            this.LIZIZ.remove(window);
            if (this.LIZIZ.isEmpty() && (interfaceC21574419Op = this.LIZ) != null) {
                interfaceC21574419Op.onEmpty();
            }
        }
    }
}
