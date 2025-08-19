package com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler;

import X.C1554270qRK;
import X.C1554520qRj;
import X.C21615119bm;
import X.InterfaceC1557670qWo;
import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.wechat.RefactorWeChatAppUrlHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsAdRouterHandler implements InterfaceC1557670qWo {
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;
    public static final String LJIILIIL;
    public static final String LJIILJJIL;
    public static final String LJIILL;
    public static final String LJIILLIIL;
    public static final String LJIIZILJ;
    public static final String LJIJ;
    public static final String LJIJI;
    public static final String LJIJJ;
    public static final String LJIJJLI;
    public static final String LJIL;
    public static final String LJJ;
    public static final String LJJI;
    public static final String LJJIFFI;
    public static final String LJJII;
    public static final String LJJIII;
    public static final String LJJIIJ;
    public static final String LJJIIJZLJL;
    public static final String LJJIIZ;
    public static final String LJJIIZI;
    public static final String LJJIJ;
    public static final String LJJIJIIJI;
    public static final String LJJIJIIJIL;
    public static final String LJJIJIL;
    public static final String LJJIJL;
    public static final String LJJIJLIJ;
    public static final String LJJIL;
    public static final String LJJIZ;
    public static final String LJJJ;
    public static final String LJJJI;
    public static final String LJJJIL;
    public static final String LJJJJ;
    public static final String LJJJJI;
    public static final String LJJJJIZL;
    public static final String LJJJJJ;
    public static final String LJJJJJL;
    public static final String LJJJJL;
    public static final String LJJJJLI;
    public static final String LJJJJLL;
    public static final String LJJJJZ;
    public static final String LJJJJZI;
    public static final String LJJJLIIL;
    public static final String LJJJLL;
    public static final String LJJJLZIJ;
    public static final String LJJJZ;
    public static final String LJJL;
    public static final String LJJLI;
    public static final String LJJLIIIIJ;
    public static final String LJJLIIIJ;
    public static final String LJJLIIIJILLIZJL;
    public Context LIZ;
    public Function1<? super AbsAdRouterHandler, Unit> LIZJ;
    public C1554520qRj LIZIZ = new C1554270qRK().LIZ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 349));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 350));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 348));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 347));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 346));

    public void LIZIZ() {
    }

    public abstract String LJI();

    public boolean LJII() {
        return this instanceof RefactorWeChatAppUrlHandler;
    }

    public void LJIIJ(boolean z, C1554520qRj params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final C21615119bm LIZJ() {
        return (C21615119bm) this.LJII.getValue();
    }

    public final Aweme LIZLLL() {
        return (Aweme) this.LJI.getValue();
    }

    public final int LJ() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public final Context LJFF() {
        Context context = this.LIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final String LJIIIIZZ() {
        return (String) this.LIZLLL.getValue();
    }

    public final Uri LJIIIZ() {
        return (Uri) this.LJ.getValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mini_pro");
        sb.append("_origin");
        String strRelease = StringBuilderCache.release(sb);
        LJIIIIZZ = "local_open_url";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("local_open_url");
        sb2.append("_origin");
        StringBuilderCache.release(sb2);
        LJIIIZ = "third_open_url";
        LJIIJ = "coupon_dialog";
        LJIIJJI = "search_counsel_dial";
        LJIIL = "anchor_lynx_page";
        LJIILIIL = "non_ad_anchor_lynx_page";
        LJIILJJIL = "light_web_page";
        LJIILL = "feed_start_profile";
        LJIILLIIL = "feed_fake_user_land_page";
        LJIIZILJ = "rewarded_ad_lynx_page";
        LJIJ = "rewarded_ad_wechat";
        LJIJI = "lyxn_form";
        LJIJJ = "jump_market";
        LJIJJLI = "light_page_open";
        LJIL = "clik_stat";
        LJJ = "download";
        LJJI = "feed_ad_click_form";
        LJJIFFI = "author_url";
        LJJII = "lynx_mini_app";
        LJJIII = "interactive_ai";
        LJJIIJ = "search_detail_desc";
        LJJIIJZLJL = "ad_feed_bottom_search_sub";
        LJJIIZ = "ad_light_feedback_sub";
        LJJIIZI = "ecom_sub";
        LJJIJ = "remove_params_sub";
        LJJIJIIJI = "ssl_local_aweme_sub";
        LJJIJIIJIL = "turnaround_sub";
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("jump_market");
        sb3.append("_delegate");
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("light_page_open");
        sb4.append("_delegate");
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("local_open_url");
        sb5.append("_delegate");
        StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("lynx_landpage");
        sb6.append("_delegate");
        StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strRelease);
        sb7.append("_delegate");
        StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("prepare");
        sb8.append("_delegate");
        StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("search_counsel_dial");
        sb9.append("_delegate");
        StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("lyxn_form");
        sb10.append("_delegate");
        StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("third_open_url");
        sb11.append("_delegate");
        StringBuilderCache.release(sb11);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("web_landpage");
        sb12.append("_delegate");
        StringBuilderCache.release(sb12);
        LJJIJIL = "rewarded_ad_im";
        LJJIJL = "default_web_url";
        LJJIJLIJ = "lynx_schema_open";
        LJJIL = "ad_bonus_light_web_url";
        LJJIZ = "ad_photo_sub";
        LJJJ = "call_phone";
        LJJJI = "counsel";
        LJJJIL = "fall_feed_coupon";
        LJJJJ = "follow";
        LJJJJI = "goods_detail_six_sub";
        LJJJJIZL = "im_schema_sub";
        LJJJJJ = "image_product_data_sub";
        LJJJJJL = "live_save_feed_raw_ad_sub";
        LJJJJL = "live_sub";
        LJJJJLI = "ad_clue_im";
        LJJJJLL = "ad_clue_form";
        LJJJJZ = "lyxn_pop_up_sub";
        LJJJJZI = "no_land_page_toast";
        LJJJLIIL = "phone_compliance";
        LJJJLL = "profile_mini_app";
        LJJJLZIJ = "red_packet";
        LJJJZ = "search_profile_pop_up";
        LJJL = "top_live";
        LJJLI = "ignore_noop";
        LJJLIIIIJ = "cloud_game";
        LJJLIIIJ = "game_promote";
        LJJLIIIJILLIZJL = "search_qpon";
    }
}
