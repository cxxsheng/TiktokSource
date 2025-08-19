package com.ss.android.ugc.aweme.utils;

import X.C0ZC7;
import X.InterfaceC897950Z4k;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class EmptySpannable {
    public String LIZ;
    public String LIZIZ;
    public Function0<Unit> LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EmptyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EmptyType[] $VALUES;
        public static final EmptyType EXPERIENCE;
        public static final EmptyType MIX;
        public static final EmptyType OTHER;

        public static EnumEntries<EmptyType> getEntries() {
            return $ENTRIES;
        }

        public static EmptyType[] values() {
            return (EmptyType[]) $VALUES.clone();
        }

        static {
            EmptyType emptyType = new EmptyType("MIX", 0);
            MIX = emptyType;
            EmptyType emptyType2 = new EmptyType("EXPERIENCE", 1);
            EXPERIENCE = emptyType2;
            EmptyType emptyType3 = new EmptyType("OTHER", 2);
            OTHER = emptyType3;
            EmptyType[] emptyTypeArr = {emptyType, emptyType2, emptyType3};
            $VALUES = emptyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(emptyTypeArr);
        }

        public static EmptyType valueOf(String str) {
            return (EmptyType) Enum.valueOf(EmptyType.class, str);
        }

        public EmptyType(String str, int i) {
        }
    }

    public static final class Behavior {
        /* JADX WARN: Multi-variable type inference failed */
        @Deprecated(message = "需要降低耦合")
        public static CharSequence LIZ(Context context, Fragment fragment, SearchResultParam searchResultParam, boolean z) {
            Integer numValueOf;
            boolean zUW;
            GlobalDoodleConfig globalDoodleConfigJV;
            InterfaceC897950Z4k interfaceC897950Z4k;
            Intrinsics.checkNotNullParameter(context, "context");
            EmptyType emptyType = EmptyType.OTHER;
            Long lValueOf = null;
            if ((fragment instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) fragment) != null) {
                numValueOf = Integer.valueOf(interfaceC897950Z4k.getPageIndex());
            } else {
                numValueOf = null;
            }
            boolean z2 = fragment instanceof C0ZC7;
            boolean zMW = false;
            if (z2) {
                zUW = ((C0ZC7) fragment).uW();
                zMW = ((SearchFragment) fragment).mW();
            } else {
                zUW = false;
            }
            if (z2 && (globalDoodleConfigJV = ((SearchFragment) fragment).JV()) != null) {
                lValueOf = Long.valueOf(globalDoodleConfigJV.filterEntranceShowDot);
            }
            return LIZIZ(context, emptyType, numValueOf, zUW, zMW, lValueOf, new ALambdaS905S0100000_21(fragment, 222), new ALambdaS958S0100000_21(fragment, 53), null, searchResultParam, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x010c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.CharSequence LIZIZ(android.content.Context r16, final com.ss.android.ugc.aweme.utils.EmptySpannable.EmptyType r17, final java.lang.Integer r18, final boolean r19, final boolean r20, final java.lang.Long r21, final kotlin.jvm.functions.Function1 r22, final kotlin.jvm.functions.Function2 r23, com.ss.android.ugc.aweme.search.filter.FilterOption r24, final com.ss.android.ugc.aweme.search.model.SearchResultParam r25, boolean r26) {
            /*
                Method dump skipped, instructions count: 430
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.EmptySpannable.Behavior.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.utils.EmptySpannable$EmptyType, java.lang.Integer, boolean, boolean, java.lang.Long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, com.ss.android.ugc.aweme.search.filter.FilterOption, com.ss.android.ugc.aweme.search.model.SearchResultParam, boolean):java.lang.CharSequence");
        }
    }
}
