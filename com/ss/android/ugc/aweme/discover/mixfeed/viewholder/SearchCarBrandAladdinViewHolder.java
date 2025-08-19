package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C0YA8;
import X.C862750XmA;
import X.C869900Xxh;
import X.InterfaceC1220630hlC;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC887490Yky;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.model.SearchCarBrandAladdin;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCarBrandAladdinViewHolder extends AbsSearchViewHolder implements InterfaceC1220630hlC, InterfaceC887490Yky, InterfaceC887450Yku {
    public static final /* synthetic */ int n = 0;
    public final boolean h;
    public SearchCarBrandAladdin i;
    public ScrollToOpenLayout j;
    public final View k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9447m;

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        String microAppSchemaModelList;
        SearchCarBrandAladdin searchCarBrandAladdin = this.i;
        if (searchCarBrandAladdin != null) {
            microAppSchemaModelList = searchCarBrandAladdin.getMicroAppSchemaModelList();
        } else {
            microAppSchemaModelList = null;
        }
        t2(microAppSchemaModelList);
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.f9447m.getValue();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.k);
    }

    public final C0YA8 s2() {
        return (C0YA8) this.l.getValue();
    }

    public final void u2(int i) {
        ScrollToOpenLayout scrollToOpenLayout = this.j;
        if (scrollToOpenLayout != null) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout, R.id.m9i)).setVisibility(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scrollToOpenLayout, R.id.gly).setVisibility(i);
        }
    }

    public final void t2(String str) {
        IMiniAppService service;
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom("general_search");
        builder.position("microapp");
        builder.scene(Scene.GLOBAL_SEARCH);
        ExtraParams extraParamsBuild = builder.build();
        if (str != null && (service = MiniAppServiceProxy.inst().getService()) != null) {
            Context context = this.itemView.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://microapp?app_id=tt3ed7486aa1fd80c3&start_page=");
            sb.append(Uri.encode(str));
            service.openMiniApp(context, StringBuilderCache.release(sb), extraParamsBuild);
        }
        C0YA8 c0ya8S2 = s2();
        ItemMobParam itemMobParam = LJJJIL();
        c0ya8S2.getClass();
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        searchResultClickMobEventLIZIZ.LJZ("vehicle_brand");
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", "click_info");
        searchResultClickMobEventLIZIZ.LJJLIIJ(c0ya8S2.b);
        searchResultClickMobEventLIZIZ.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCarBrandAladdinViewHolder(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = z;
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._31__res_0x7f0ac2d0);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j4j);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0826b4);
        }
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 396));
        this.f9447m = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 41));
    }
}
