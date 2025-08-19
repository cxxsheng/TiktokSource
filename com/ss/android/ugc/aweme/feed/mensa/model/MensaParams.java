package com.ss.android.ugc.aweme.feed.mensa.model;

import X.C1241470iIo;
import X.C19SL;
import X.C19TR;
import X.C21583619Sd;
import X.C817760Vvn;
import X.InterfaceC21581719Rk;
import android.text.SpannableStringBuilder;
import android.util.SparseBooleanArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MensaParams {
    public final Aweme LIZ;
    public final C19SL LIZIZ;
    public final VideoItemParams LIZJ;
    public final List<InterfaceC21581719Rk> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public SpannableStringBuilder LJI;
    public CharSequence LJII;
    public int LJIIIIZZ;
    public CharSequence LJIIIZ;
    public CharSequence LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public final CharSequence LJJIIJ;
    public CharSequence LJJIIJZLJL;
    public CharSequence LJJIIZ;
    public int LJJIIZI;
    public long LJJIJ;
    public C19TR LJJIJIIJI;
    public long LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public TextExtraStruct LJJIZ;
    public String LJJJ;
    public final Lazy LJJJI;
    public final List<MensaFunctionType> LJJJIL;
    public C21583619Sd LJJJJ;
    public boolean LJJJJI;
    public final Lazy LJJJJIZL;
    public final Lazy LJJJJJ;
    public final Lazy LJJJJJL;
    public final Lazy LJJJJL;
    public final Lazy LJJJJLI;
    public final Lazy LJJJJLL;
    public int LJJJJZ;
    public final Lazy LJJJJZI;
    public final Lazy LJJJLIIL;
    public final Lazy LJJJLL;
    public boolean LJJJLZIJ;
    public final Lazy LJJJZ;
    public boolean LJJL;
    public boolean LJJLI;
    public float LJJLIIIIJ;
    public float LJJLIIIJ;
    public boolean LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJI;

    /* loaded from: classes13.dex */
    public static final class MaxLineParams {
        public final int LIZ;
        public final Priority LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MaxLineParams) {
                return CheckNpe.checkEqual(((MaxLineParams) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("MensaParams$MaxLineParams:%s,%s", LIZ());
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Priority {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Priority[] $VALUES;
            public static final Priority DEFAULT;
            public static final Priority PUBLISH_TITLE;
            public final int value;

            public static EnumEntries<Priority> getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }

            public static Priority[] values() {
                return (Priority[]) $VALUES.clone();
            }

            static {
                Priority priority = new Priority("DEFAULT", 0, 0);
                DEFAULT = priority;
                Priority priority2 = new Priority("PUBLISH_TITLE", 1, 100);
                PUBLISH_TITLE = priority2;
                Priority[] priorityArr = {priority, priority2};
                $VALUES = priorityArr;
                $ENTRIES = EnumEntriesKt.enumEntries(priorityArr);
            }

            public static Priority valueOf(String str) {
                return (Priority) Enum.valueOf(Priority.class, str);
            }

            public Priority(String str, int i, int i2) {
                this.value = i2;
            }
        }

        public /* synthetic */ MaxLineParams(int i) {
            this(i, Priority.DEFAULT);
        }

        public MaxLineParams(int i, Priority priority) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            this.LIZ = i;
            this.LIZIZ = priority;
        }
    }

    public final String LIZIZ() {
        return (String) this.LJJJJL.getValue();
    }

    public final LinkedHashMap<TextExtraStruct, Boolean> LIZLLL() {
        return (LinkedHashMap) this.LJJIJIL.getValue();
    }

    public final boolean LJ() {
        return ((Boolean) this.LJJJLL.getValue()).booleanValue();
    }

    public final int LJFF() {
        return ((Number) this.LJ.getValue()).intValue();
    }

    public final SparseBooleanArray LJI() {
        return (SparseBooleanArray) this.LJJIJL.getValue();
    }

    public final MensaViewProperty LJII() {
        return (MensaViewProperty) this.LJJJI.getValue();
    }

    public final boolean LJIIIIZZ() {
        return ((Boolean) this.LJJJLIIL.getValue()).booleanValue();
    }

    public final int LIZJ() {
        if (this.LJJJJZ == -1) {
            this.LJJJJZ = ((MaxLineParams) this.LJJJJLL.getValue()).LIZ;
        }
        return this.LJJJJZ;
    }

    public final void LJIIIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeMaxLine from ");
        sb.append(this.LJJJJZ);
        sb.append(" to ");
        sb.append(i);
        C1241470iIo.LIZIZ(this, StringBuilderCache.release(sb), false);
        this.LJJJJZ = i;
    }

    public final MensaParams LIZ(Aweme aweme, VideoItemParams videoItemParams, List<? extends InterfaceC21581719Rk> extendEvents) {
        Intrinsics.checkNotNullParameter(extendEvents, "extendEvents");
        MensaParams mensaParams = new MensaParams(aweme, this.LIZIZ, videoItemParams, extendEvents);
        mensaParams.LJJIL = this.LJJIL;
        return mensaParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MensaParams(Aweme aweme, C19SL views, VideoItemParams videoItemParams, List<? extends InterfaceC21581719Rk> extendEvents) {
        String desc;
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(extendEvents, "extendEvents");
        this.LIZ = aweme;
        this.LIZIZ = views;
        this.LIZJ = videoItemParams;
        this.LIZLLL = extendEvents;
        this.LJ = FeedDescExternalKt.LIZLLL(AFLambdaS323S0000000_25.get$arr$(257));
        this.LJFF = FeedDescExternalKt.LIZLLL(AFLambdaS323S0000000_25.get$arr$(258));
        this.LJI = new SpannableStringBuilder((aweme == null || (desc = aweme.getDesc()) == null) ? "" : desc);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11314c);
        this.LJJIIJ = strLJFF == null ? "收起" : strLJFF;
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f112c77);
        this.LJJIIJZLJL = strLJFF2 == null ? "展开" : strLJFF2;
        this.LJJIJIL = FeedDescExternalKt.LIZLLL(AFLambdaS305S0000000_9.get$arr$(237));
        this.LJJIJL = FeedDescExternalKt.LIZLLL(AFLambdaS342S0000000_44.get$arr$(529));
        this.LJJJ = "";
        this.LJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(530));
        List<MensaFunctionType> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.LJJJIL = listSynchronizedList;
        this.LJJJJIZL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 331));
        this.LJJJJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 328));
        this.LJJJJJL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 327));
        this.LJJJJL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 325));
        this.LJJJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 326));
        this.LJJJJLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 332));
        this.LJJJJZ = -1;
        this.LJJJJZI = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 329));
        this.LJJJLIIL = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 330));
        this.LJJJLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 333));
        this.LJJJZ = FeedDescExternalKt.LIZLLL(new ALambdaS850S0100000_19(this, 434));
        this.LJJLIIIIJ = -1.0f;
        this.LJJLIIIJ = -1.0f;
    }
}
