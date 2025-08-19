package com.ss.android.ugc.aweme.view;

import X.C0S0W;
import X.C716270RwU;
import X.C744740T3d;
import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class DuxMultiStylePrompt {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Context LIZ;
    public final C0S0W LIZIZ;
    public Function1<? super View, Unit> LIZJ;

    static {
        new C716270RwU();
    }

    public boolean LIZ() {
        return !(this instanceof C744740T3d);
    }

    public abstract String LIZIZ();

    public abstract void LIZJ();

    public abstract boolean LIZLLL();

    public abstract void LJFF(int i, int i2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style ACTION_SHEET;
        public static final Style ALERT_DIALOG;
        public static final Style POP_OVER;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("ACTION_SHEET", 0);
            ACTION_SHEET = style;
            Style style2 = new Style("POP_OVER", 1);
            POP_OVER = style2;
            Style style3 = new Style("ALERT_DIALOG", 2);
            ALERT_DIALOG = style3;
            Style[] styleArr = {style, style2, style3};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }

    public final void LJ(Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZ()) {
            this.LIZJ = listener;
        }
    }

    public DuxMultiStylePrompt(Context context, C0S0W config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = context;
        this.LIZIZ = config;
    }
}
