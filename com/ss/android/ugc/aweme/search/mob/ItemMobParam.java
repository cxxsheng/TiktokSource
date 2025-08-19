package com.ss.android.ugc.aweme.search.mob;

import X.C0YI8;
import X.InterfaceC621280OIh;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.ugc.aweme.DcmInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ItemMobParam implements InterfaceC621280OIh {
    public static final C0YI8 LJLIL = new C0YI8();
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LJIJJLI;
    public String LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public boolean LJJIJL;
    public String LJJJ;
    public String LJJJI;
    public JSONObject LJJJJ;
    public String LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public String LJJJJLL;
    public String LJJJJZ;
    public String LJJJLL;
    public boolean LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public Integer LJJLIIIJLLLLLLLZ;
    public boolean LJJLIL;
    public Map<String, ? extends Object> LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public DcmInfo LJJZZIII;
    public String LJL;
    public int LJLI;
    public String LJLIIIL;
    public boolean LJLIIL;
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public List<String> LJI = new ArrayList();
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public LogPbBean LJIILL = new LogPbBean();
    public String LJIILLIIL = "";
    public int LJIIZILJ = -1;
    public int LJIJ = -1;
    public String LJIJI = "";
    public String LJIJJ = "";
    public Function1<? super Aweme, String> LJIL = (ItemMobParam$searchResultIdProvider$1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchResultIdProvider$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
            return "";
        }
    };
    public String LJJ = "";
    public String LJJI = "";
    public Function1<? super Aweme, String> LJJIFFI = (ItemMobParam$listItemIdProvider$1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.search.mob.ItemMobParam$listItemIdProvider$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
            return "";
        }
    };
    public Function1<? super Aweme, String> LJJII = (ItemMobParam$searchThirdItemIdProvider$1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchThirdItemIdProvider$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
            return "";
        }
    };
    public Function1<? super Aweme, String> LJJIII = (ItemMobParam$searchResultPageProvider$1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchResultPageProvider$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
            return "";
        }
    };
    public final ItemMobParam$searchRequestIdProvider$1 LJJIIJ = new ItemMobParam$searchRequestIdProvider$1();
    public Map<String, String> LJJIIJZLJL = new LinkedHashMap();
    public Map<String, ? extends Function1<? super Aweme, String>> LJJIIZ = MapsKt__MapsKt.emptyMap();
    public String LJJIIZI = "";
    public int LJJIJLIJ = -1;
    public int LJJIL = -1;
    public int LJJIZ = -1;
    public final Map<String, String> LJJJIL = new LinkedHashMap();
    public ChannelLogData LJJJJI = new ChannelLogData(null, null, null);
    public String LJJJJZI = "";
    public String LJJJLIIL = "";
    public final ItemMobParam$liveTokenTypeProvider$1 LJJLIIIJLJLI = new ItemMobParam$liveTokenTypeProvider$1();
    public int LJJLIIJ = 73;
    public long LJJZZI = -1;

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJIILJJIL;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJJIIJZLJL;
    }

    public final int LJ() {
        return this.LJIIZILJ;
    }

    public final String LJFF() {
        return this.LJIIL;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final void LJIIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LJII = enterFrom;
    }

    public final void LJIIJ(String implId) {
        Intrinsics.checkNotNullParameter(implId, "implId");
        this.LJIILJJIL = implId;
    }

    public final void LJIIJJI(Function1 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJJIFFI = provider;
    }

    public final void LJIIL(Function1<? super Aweme, String> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LJJIFFI = function1;
    }

    public final void LJIILJJIL(LogPbBean logPbBean) {
        Intrinsics.checkNotNullParameter(logPbBean, "logPbBean");
        this.LJIILL = logPbBean;
    }

    public final void LJIILL(String logPbStr) {
        Intrinsics.checkNotNullParameter(logPbStr, "logPbStr");
        this.LJIILLIIL = logPbStr;
    }

    public final void LJIILLIIL(String str) {
        if (str != null) {
            this.LJIJJ = str;
        }
    }

    public final void LJIIZILJ(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.LJIIL = searchId;
    }

    public final void LJIJ(String searchKeyword) {
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        this.LJFF = searchKeyword;
    }

    public final void LJIJI(String searchLabel) {
        Intrinsics.checkNotNullParameter(searchLabel, "searchLabel");
        this.LJ = searchLabel;
    }

    public final void LJIJJ(String searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.LJIILIIL = searchParams;
    }

    public final void LJIJJLI(Function1 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIL = provider;
    }

    public final void LJIL(Function1<? super Aweme, String> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LJIL = function1;
    }

    public final void LJJ(String searchTypeStr) {
        Intrinsics.checkNotNullParameter(searchTypeStr, "searchTypeStr");
        this.LIZLLL = searchTypeStr;
    }

    public final void LJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJJIIZI = str;
    }

    public final void LJIILIIL(Map map) {
        if (map != null && !map.isEmpty()) {
            Map<String, String> map2 = this.LJJJIL;
            Intrinsics.checkNotNull(map);
            map2.putAll(map);
        }
    }
}
