package com.ss.android.ugc.aweme.miniluna.util;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes30.dex */
public abstract class TimePattern extends SimpleDateFormat {

    public static final class Day extends TimePattern {
        public static final Day INSTANCE = new Day();

        public Day() {
            super("yyyy-MM-dd", Locale.ENGLISH, null);
        }
    }

    public TimePattern(String str, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, locale);
    }
}
