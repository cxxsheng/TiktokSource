package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.utils;

import X.C0Y88;
import X.C1074280dx9;
import X.C21629519e6;
import X.C431801fN;
import X.InterfaceC867780XuH;
import X.InterfaceC871950Y2k;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SearchCardPressActionHelper implements InterfaceC871950Y2k {
    public final SearchCardStaggerModel a;
    public final QContext b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public InterfaceC867780XuH h;
    public View i;
    public final Lazy j;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() throws JSONException {
        LIZJ();
    }

    public final Context LJI() {
        return (Context) this.g.getValue();
    }

    public final boolean LJII() {
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        Aweme aweme = this.a.f8617m;
        if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) == null || normalAnchorInfo.getMiniDetailAweme() == null) {
            return false;
        }
        return true;
    }

    public final String LJFF() {
        String str;
        String str2;
        String str3;
        ItemMobParam itemMobParamLIZJ;
        ItemMobParam itemMobParamLIZJ2;
        Pair[] pairArr = new Pair[11];
        SearchCardStaggerModel searchCardStaggerModel = this.a;
        String str4 = null;
        if (searchCardStaggerModel != null && (itemMobParamLIZJ2 = searchCardStaggerModel.LIZJ()) != null) {
            str = itemMobParamLIZJ2.LJIIL;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("search_id", str);
        SearchCardStaggerModel searchCardStaggerModel2 = this.a;
        if (searchCardStaggerModel2 != null && (itemMobParamLIZJ = searchCardStaggerModel2.LIZJ()) != null) {
            str2 = itemMobParamLIZJ.LJFF;
        } else {
            str2 = null;
        }
        pairArr[1] = TuplesKt.to("search_keyword", str2);
        Lazy lazy = SearchCardMobHelper.LIZ;
        pairArr[2] = TuplesKt.to("search_result_id", SearchCardMobHelper.LIZJ(this.a.f8617m));
        pairArr[3] = TuplesKt.to("column_type", "dual");
        pairArr[4] = TuplesKt.to("token_type", SearchCardMobHelper.LIZLLL(this.a.f8617m));
        pairArr[5] = TuplesKt.to("column_type", "dual");
        pairArr[6] = TuplesKt.to("enter_from", "general_search");
        pairArr[7] = TuplesKt.to("is_fullscreen", ProfileManager.VERSION);
        ItemMobParam itemMobParamLIZJ3 = this.a.LIZJ();
        if (itemMobParamLIZJ3 != null) {
            str3 = itemMobParamLIZJ3.LJIIL;
        } else {
            str3 = null;
        }
        pairArr[8] = TuplesKt.to("outer_search_id", str3);
        ItemMobParam itemMobParamLIZJ4 = this.a.LIZJ();
        if (itemMobParamLIZJ4 != null) {
            str4 = itemMobParamLIZJ4.LJFF;
        }
        pairArr[9] = TuplesKt.to("outer_search_keyword", str4);
        pairArr[10] = TuplesKt.to("outer_search_result_id", SearchCardMobHelper.LIZJ(this.a.f8617m));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1074280dx9.LIZIZ(mapMutableMapOf, LJI(), this.a.f9458X);
        String json = GsonUtil.toJson(mapMutableMapOf);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04df  */
    @Override // X.InterfaceC871950Y2k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.utils.SearchCardPressActionHelper.LIZJ():void");
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 1833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.utils.SearchCardPressActionHelper.LIZLLL(android.os.Bundle):void");
    }

    public SearchCardPressActionHelper(SearchCardStaggerModel model, QContext qContext) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.a = model;
        this.b = qContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 482));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 479));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 480));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 481));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 476));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 475));
    }

    public final void LJIIIIZZ(String str, String str2, String str3) {
        String str4;
        int i;
        String str5;
        C431801fN.LIZ(2, str);
        String str6 = "";
        if (str == null) {
            str = "";
        }
        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.CLICK_TO_INNER;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("tab_type", str3);
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, "click_transition_cost");
        pairArr[2] = TuplesKt.to("click_play_continuously", ProfileManager.VERSION);
        SearchCardStaggerModel searchCardStaggerModel = this.a;
        if (searchCardStaggerModel != null && (str5 = searchCardStaggerModel.A) != null) {
            str6 = str5;
        }
        pairArr[3] = TuplesKt.to("card_name", str6);
        if (C21629519e6.LJJJIL(this.a.f8617m)) {
            str4 = "album";
        } else {
            str4 = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[4] = TuplesKt.to("card_business_type", str4);
        pairArr[5] = TuplesKt.to("is_lynx_card", "0");
        SearchCardStaggerModel searchCardStaggerModel2 = this.a;
        if (searchCardStaggerModel2 != null) {
            i = searchCardStaggerModel2.p;
        } else {
            i = -1;
        }
        pairArr[6] = TuplesKt.to("rank", String.valueOf(i));
        pairArr[7] = TuplesKt.to("click_area_type", "default");
        pairArr[8] = TuplesKt.to("source_from", str2);
        C431801fN.LIZJ(str, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
