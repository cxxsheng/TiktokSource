package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C21578719Qg;
import X.C21578819Qh;
import X.InterfaceC20352514dc;
import X.InterfaceC21579719Qq;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBar;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBarExtraInfo;
import com.ss.ugc.aweme.UiInfoOfCommonSearchBar;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class SearchBarModel {
    public static final Lazy<LruCache<String, Boolean>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(822));
    public int LIZ = -1;
    public int LIZIZ;

    public abstract void LIZ(SmartRoute smartRoute, InterfaceC21579719Qq interfaceC21579719Qq, boolean z);

    public HashMap<String, String> LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public abstract String LIZJ();

    public abstract int LIZLLL();

    public abstract String LJ();

    public abstract int LJFF();

    public abstract int LJI();

    public abstract String LJII(String str);

    public abstract String LJIIIIZZ();

    public abstract String LJIIIZ();

    public abstract int LJIIJJI();

    public abstract String LJIIL();

    public abstract int LJIILIIL();

    public abstract String LJIILJJIL();

    public abstract SuggestWord LJIILL();

    public abstract SuggestWordOfSearchCommonBar LJIILLIIL();

    public abstract String LJIIZILJ(int i);

    public abstract Uri LJIJ(int i);

    public abstract List<InterfaceC21579719Qq> LJIJJ(InterfaceC20352514dc interfaceC20352514dc);

    public abstract InterfaceC21579719Qq LJIJJLI(InterfaceC20352514dc interfaceC20352514dc);

    public abstract String LJIL();

    public abstract UiInfoOfCommonSearchBar LJJ();

    public abstract C21578819Qh LJJI();

    public abstract boolean LJJIFFI();

    public abstract boolean LJJII();

    public abstract boolean LJJIIZ();

    public abstract boolean LJJIIZI(Aweme aweme);

    public HashMap<String, String> LJJIJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SubClassType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SubClassType[] $VALUES;
        public static final SubClassType COMMON;
        public static final SubClassType NORMAL;

        public static EnumEntries<SubClassType> getEntries() {
            return $ENTRIES;
        }

        public static SubClassType[] values() {
            return (SubClassType[]) $VALUES.clone();
        }

        static {
            SubClassType subClassType = new SubClassType("COMMON", 0);
            COMMON = subClassType;
            SubClassType subClassType2 = new SubClassType("NORMAL", 1);
            NORMAL = subClassType2;
            SubClassType[] subClassTypeArr = {subClassType, subClassType2};
            $VALUES = subClassTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(subClassTypeArr);
        }

        public static SubClassType valueOf(String str) {
            return (SubClassType) Enum.valueOf(SubClassType.class, str);
        }

        public SubClassType(String str, int i) {
        }
    }

    public final boolean LJJIII() {
        C21578819Qh c21578819QhLJJI = LJJI();
        if (c21578819QhLJJI != null) {
            return c21578819QhLJJI.LJIIJ();
        }
        return false;
    }

    public final boolean LJJIIJZLJL() {
        if (LJIJI() == 2) {
            return true;
        }
        return false;
    }

    public final int LJIJI() {
        int i = this.LIZ;
        if (i == -1) {
            if (this instanceof CommonPrioritySearchBarModel) {
                this.LIZ = 2;
                return 2;
            }
            if (this instanceof C21578719Qg) {
                this.LIZ = 1;
                return 1;
            }
            this.LIZ = 0;
            return 0;
        }
        return i;
    }

    public final boolean LJJIIJ() {
        if (LJIJI() == 2) {
            SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
            if (suggestWordOfSearchCommonBarLJIILLIIL == null || !suggestWordOfSearchCommonBarLJIILLIIL.isCommerceMultiBar()) {
                return false;
            }
            return true;
        }
        LJIJI();
        return false;
    }

    public final int LJIIJ() {
        SuggestWordOfSearchCommonBarExtraInfo extraInfo;
        Integer goldPriorityShow;
        if (LJIJI() == 2) {
            SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
            if (suggestWordOfSearchCommonBarLJIILLIIL == null || (extraInfo = suggestWordOfSearchCommonBarLJIILLIIL.getExtraInfo()) == null || (goldPriorityShow = extraInfo.getGoldPriorityShow()) == null) {
                return 0;
            }
            return goldPriorityShow.intValue();
        }
        LJIJI();
        return 0;
    }
}
