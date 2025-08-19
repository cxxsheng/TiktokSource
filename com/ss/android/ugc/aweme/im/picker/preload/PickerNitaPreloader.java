package com.ss.android.ugc.aweme.im.picker.preload;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class PickerNitaPreloader {
    public WeakReference<Context> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(283));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PreloadTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PreloadTag[] $VALUES;
        public static final PreloadTag FRAGMENT;
        public static final PreloadTag VIEW_HOLDER;
        public final String tag;

        public static EnumEntries<PreloadTag> getEntries() {
            return $ENTRIES;
        }

        public final String getTag() {
            return this.tag;
        }

        public static PreloadTag[] values() {
            return (PreloadTag[]) $VALUES.clone();
        }

        static {
            PreloadTag preloadTag = new PreloadTag("FRAGMENT", 0, "picker_fragment");
            FRAGMENT = preloadTag;
            PreloadTag preloadTag2 = new PreloadTag("VIEW_HOLDER", 1, "picker_vh_layout");
            VIEW_HOLDER = preloadTag2;
            PreloadTag[] preloadTagArr = {preloadTag, preloadTag2};
            $VALUES = preloadTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(preloadTagArr);
        }

        public static PreloadTag valueOf(String str) {
            return (PreloadTag) Enum.valueOf(PreloadTag.class, str);
        }

        public PreloadTag(String str, int i, String str2) {
            this.tag = str2;
        }
    }
}
