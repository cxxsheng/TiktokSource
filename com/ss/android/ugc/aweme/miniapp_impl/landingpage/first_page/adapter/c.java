package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter;

import X.C19868312hi;
import X.C19923212qZ;
import X.C19923312qa;
import X.C19923412qb;
import X.C19923512qc;
import X.C19923612qd;
import X.C19923712qe;
import X.C19924012qh;
import X.C20231213z9;
import X.C20231413zB;
import X.C20231513zC;
import X.C20231713zE;
import X.C202450143h;
import X.C3287019e;
import X.C676620QZd;
import X.InterfaceC202452143j;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS39S0200000_26;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final C19923712qe p = new C19923712qe(7);
    public static final C19923712qe q = new C19923712qe(0);
    public static final C19923712qe r = new C19923712qe(1);
    public static final C19923712qe s = new C19923712qe(2);
    public final Context a;
    public final C19923512qc b;
    public final DraggableMiniAppRecyclerViewAdapter.c c;
    public final int d;
    public final String e;
    public final HomePageLandingParam f;
    public final ArrayList<String> g;
    public final ArrayList<LandingPageMiniAppInfo> h;
    public final ArrayList<Integer> i;
    public final ArrayList<Integer> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f11246m;
    public DraggableMiniAppRecyclerViewAdapter n;
    public DraggableMiniAppRecyclerViewAdapter o;

    public static final class b {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.LJI.size();
    }

    public static final class o implements InterfaceC202452143j {
        public final /* synthetic */ C19923712qe LIZIZ;

        @Override // X.InterfaceC202452143j
        public final void LIZ() {
            c cVar = c.this;
            if (!cVar.k) {
                cVar.k = true;
                BdpLogger.d("MiniApp_ProfileAdapter", "order callback first scroll");
                C20231413zB.LJIJJ(c.this.d);
            }
        }

        @Override // X.InterfaceC202452143j
        public final void LIZIZ(int i) {
            C20231713zE c20231713zE;
            String strLIZIZ;
            String strLIZ;
            if (!c.this.i.contains(Integer.valueOf(i))) {
                c.this.i.add(Integer.valueOf(i));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("order onHalfOfChildVisible, index: ");
                sb.append(i);
                BdpLogger.d("MiniApp_ProfileAdapter", StringBuilderCache.release(sb));
                if (i >= 0 && i < ((C19923412qb) this.LIZIZ).LIZIZ.size()) {
                    int i2 = c.this.d;
                    MiniAppOrderInfo miniAppOrderInfo = ((C19923412qb) this.LIZIZ).LIZIZ.get(i);
                    Intrinsics.checkNotNullParameter(miniAppOrderInfo, "miniAppOrderInfo");
                    String strLIZJ = null;
                    try {
                        c20231713zE = (C20231713zE) GsonUtil.fromJson(miniAppOrderInfo.getLogExtra(), C20231713zE.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.com.uti.lan3", "mplanpagdeemod2s", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        c20231713zE = null;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i2));
                    eventMapBuilderNewBuilder.appendParam("order", miniAppOrderInfo.getIndex());
                    eventMapBuilderNewBuilder.appendParam("mp_tag", miniAppOrderInfo.getTag());
                    eventMapBuilderNewBuilder.appendParam("mp_id", miniAppOrderInfo.getAppId());
                    eventMapBuilderNewBuilder.appendParam("mp_condition", miniAppOrderInfo.getOrderStatusTag());
                    if (c20231713zE != null) {
                        strLIZIZ = c20231713zE.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("if_insert", strLIZIZ);
                    if (c20231713zE != null) {
                        strLIZ = c20231713zE.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("insert_reason", strLIZ);
                    if (c20231713zE != null) {
                        strLIZJ = c20231713zE.LIZJ();
                    }
                    eventMapBuilderNewBuilder.appendParam("module_type", strLIZJ);
                    eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C20231413zB.LJJIIZI("mp_landing_page_deep_module_show", mapBuilder);
                }
            }
        }

        public o(C19923712qe c19923712qe) {
            this.LIZIZ = c19923712qe;
        }
    }

    /* loaded from: classes9.dex */
    public static final class n implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ RecyclerView.ViewHolder a;
        public final /* synthetic */ c b;

        public n(RecyclerView.ViewHolder viewHolder, c cVar) {
            this.a = viewHolder;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup.LayoutParams layoutParams = this.a.itemView.getLayoutParams();
            Rect rect = new Rect();
            this.a.itemView.getGlobalVisibleRect(rect);
            layoutParams.height = this.b.f11246m.height() - (rect.top - this.b.f11246m.top);
            this.a.itemView.requestLayout();
        }
    }

    public static final class p implements InterfaceC202452143j {
        public final /* synthetic */ C19923712qe LIZIZ;

        @Override // X.InterfaceC202452143j
        public final void LIZ() {
            c cVar = c.this;
            if (!cVar.l) {
                cVar.l = true;
                BdpLogger.d("MiniApp_ProfileAdapter", "banner callback first scroll");
                int i = c.this.d;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C20231413zB.LJJIIZI("mp_landing_page_banner_module_draw", mapBuilder);
            }
        }

        @Override // X.InterfaceC202452143j
        public final void LIZIZ(int i) {
            String str;
            if (!c.this.j.contains(Integer.valueOf(i))) {
                c.this.j.add(Integer.valueOf(i));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("banner onHalfOfChildVisible, index: ");
                sb.append(i);
                BdpLogger.d("MiniApp_ProfileAdapter", StringBuilderCache.release(sb));
                if (i >= 0 && i < ((C19923212qZ) this.LIZIZ).LIZIZ.size()) {
                    int i2 = c.this.d;
                    MiniAppBannerInfo miniAppBannerInfo = ((C19923212qZ) this.LIZIZ).LIZIZ.get(i);
                    Intrinsics.checkNotNullParameter(miniAppBannerInfo, "miniAppBannerInfo");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i2));
                    eventMapBuilderNewBuilder.appendParam("order", miniAppBannerInfo.getIndex());
                    int type = miniAppBannerInfo.getType();
                    if (type != 1) {
                        if (type != 2) {
                            if (type != 3) {
                                str = "";
                            } else {
                                str = "non_mp";
                            }
                        } else {
                            str = "micro_game";
                        }
                    } else {
                        str = "mp";
                    }
                    eventMapBuilderNewBuilder.appendParam("click_page_type", str);
                    eventMapBuilderNewBuilder.appendParam("mp_id", miniAppBannerInfo.getAppId());
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C20231413zB.LJJIIZI("mp_landing_page_banner_module_show", mapBuilder);
                }
            }
        }

        public p(C19923712qe c19923712qe) {
            this.LIZIZ = c19923712qe;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c$c, reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0319c extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0319c(C676620QZd view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    public static final class g extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    public static final class i extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.getGlobalVisibleRect(this.f11246m);
    }

    public static final class a extends RecyclerView.ViewHolder {
        public final C202450143h a;
        public final C20231213z9 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C202450143h view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = view;
            RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = view.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.BannerListAdapter");
            this.b = (C20231213z9) adapter;
        }
    }

    /* loaded from: classes9.dex */
    public static final class e extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_o_res_0x7f0a726b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_4_res_0x7f0a727b);
        }
    }

    public static final class h extends RecyclerView.ViewHolder {
        public final C202450143h a;
        public final C20231513zC b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C202450143h view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = view;
            RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = view.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.OrderListAdapter");
            this.b = (C20231513zC) adapter;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i2) {
        C19923512qc c19923512qc = this.b;
        if (i2 >= 0) {
            if (i2 >= c19923512qc.LJI.size()) {
                return 0;
            }
            return c19923512qc.LJI.get(i2).LIZ;
        }
        c19923512qc.getClass();
        return 0;
    }

    public static final class d extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final DmtTextView b;
        public final DmtTextView c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_0_res_0x7f0a729f);
            this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_1_res_0x7f0a72a0);
            this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_m_res_0x7f0a7269);
        }
    }

    public static final class f extends RecyclerView.ViewHolder {
        public final DmtTextView a;
        public final AppCompatImageView b;
        public final View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_u_res_0x7f0a7271);
            this.b = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rje);
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_v_res_0x7f0a7272);
        }
    }

    public final void LLLLIL(LandingPageMiniAppInfo miniAppInfo) {
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        if (!this.h.contains(miniAppInfo) && this.h.size() < 20) {
            this.h.add(miniAppInfo);
            MiniAppServiceProxy.inst().getService().preloadMiniApp(miniAppInfo.getAppId(), miniAppInfo.getType());
        }
    }

    public final void LLLLLIL(int i2) {
        Intent intent = new Intent(this.a, (Class<?>) MiniAppMorePageActivity.class);
        intent.putExtra("model_code", i2);
        intent.putExtra("from_source", this.d);
        intent.putExtra("log_extra", this.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent);
        Context context = this.a;
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
        }
        C20231413zB.LJIILLIIL(this.d, i2, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i2) {
            case 0:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e30, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                f fVar = new f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View view = fVar.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams.bottomMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070824);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                return fVar;
            case 1:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e30, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                f fVar2 = new f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                View view2 = fVar2.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams2.topMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070825);
                marginLayoutParams2.bottomMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070824);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                return fVar2;
            case 2:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e28, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new i(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            case 3:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e31, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                return new g(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            case 4:
                C202450143h c202450143h = new C202450143h(this.a, new C20231513zC(this.d, this), true, (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070838));
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams3.bottomMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070839);
                marginLayoutParams3.topMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070839);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c202450143h, marginLayoutParams3);
                return new h(c202450143h);
            case 5:
                int dimension = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f07081f);
                Context context = this.a;
                return new a(new C202450143h(context, new C20231213z9(context, this.d, this), false, dimension));
            case 6:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e2b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
                return new d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            case 7:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e30, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
                f fVar3 = new f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                View view3 = fVar3.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams4.bottomMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070824);
                marginLayoutParams4.topMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070825);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams4);
                return fVar3;
            case 8:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e30, parent, false);
                ViewGroup.MarginLayoutParams marginLayoutParams5 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams5.topMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070825);
                marginLayoutParams5.bottomMargin = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f07082c);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, marginLayoutParams5);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                return new f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
            case 9:
            case 10:
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new C0319c(new C676620QZd(context2, this));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error viewType ");
                sb.append(i2);
                BdpLogger.e("MiniApp_ProfileAdapter", StringBuilderCache.release(sb));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e32, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflate(...)");
                return new e(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        switch (getItemViewType(i2)) {
            case 0:
                f fVar = (f) holder;
                C19923712qe c19923712qeLIZIZ = this.b.LIZIZ(i2 + 1);
                if (c19923712qeLIZIZ != null) {
                    String string = this.a.getResources().getString(R.string.__res_0x7f115bda);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (c19923712qeLIZIZ instanceof C19923612qd) {
                        if (((C19923612qd) c19923712qeLIZIZ).LIZIZ.size() > 8) {
                            fVar.b.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fVar.c, new ACListenerS40S0100000_2(this, 3141));
                            AccessibilityUtils.setContentDescriptionWithButtonType(holder.itemView, string);
                        } else {
                            fVar.b.setVisibility(8);
                        }
                    }
                    fVar.a.setText(string);
                    break;
                }
                break;
            case 1:
                f fVar2 = (f) holder;
                C19923712qe c19923712qeLIZIZ2 = this.b.LIZIZ(i2 + 1);
                if (c19923712qeLIZIZ2 != null) {
                    String string2 = this.a.getResources().getString(R.string.__res_0x7f115bd9);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    if (c19923712qeLIZIZ2 instanceof C19923612qd) {
                        if (((C19923612qd) c19923712qeLIZIZ2).LIZIZ.size() > 8) {
                            fVar2.b.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fVar2.c, new ACListenerS40S0100000_2(this, 3142));
                            AccessibilityUtils.setContentDescriptionWithButtonType(holder.itemView, string2);
                        } else {
                            fVar2.b.setVisibility(8);
                        }
                    }
                    fVar2.a.setText(string2);
                    break;
                }
                break;
            case 3:
                TimonTransmit.android_view_View_post(holder.itemView, new n(holder, this));
                break;
            case 4:
                C19923712qe c19923712qeLIZIZ3 = this.b.LIZIZ(i2);
                if (c19923712qeLIZIZ3 != null && (c19923712qeLIZIZ3 instanceof C19923412qb) && (holder instanceof h)) {
                    h hVar = (h) holder;
                    C20231513zC c20231513zC = hVar.b;
                    List<MiniAppOrderInfo> list = ((C19923412qb) c19923712qeLIZIZ3).LIZIZ;
                    c20231513zC.getClass();
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    c20231513zC.c = list;
                    hVar.a.setCustomOnScrollListener(new o(c19923712qeLIZIZ3));
                    hVar.b.notifyDataSetChanged();
                    break;
                }
                break;
            case 5:
                C19923712qe c19923712qeLIZIZ4 = this.b.LIZIZ(i2);
                if (c19923712qeLIZIZ4 != null && (c19923712qeLIZIZ4 instanceof C19923212qZ) && (holder instanceof a)) {
                    a aVar = (a) holder;
                    C20231213z9 c20231213z9 = aVar.b;
                    List<MiniAppBannerInfo> list2 = ((C19923212qZ) c19923712qeLIZIZ4).LIZIZ;
                    c20231213z9.getClass();
                    Intrinsics.checkNotNullParameter(list2, "<set-?>");
                    c20231213z9.c = list2;
                    aVar.a.setCustomOnScrollListener(new p(c19923712qeLIZIZ4));
                    aVar.b.notifyDataSetChanged();
                    break;
                }
                break;
            case 6:
                C19923712qe c19923712qeLIZIZ5 = this.b.LIZIZ(i2);
                if (c19923712qeLIZIZ5 != null && (c19923712qeLIZIZ5 instanceof C19924012qh) && (holder instanceof d)) {
                    C19924012qh c19924012qh = (C19924012qh) c19923712qeLIZIZ5;
                    LandingPageMiniAppInfo landingPageMiniAppInfo = c19924012qh.LIZLLL;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) landingPageMiniAppInfo.getIcon());
                    d dVar = (d) holder;
                    lightenImageRequestBuilderLoad.into(dVar.a);
                    lightenImageRequestBuilderLoad.display();
                    dVar.b.setText(landingPageMiniAppInfo.getAppName());
                    dVar.c.setText(landingPageMiniAppInfo.getDescription());
                    LLLLJI(c19924012qh.LIZLLL, "recommend", c19924012qh.LIZJ);
                    if (!C3287019e.LIZ()) {
                        LLLLIL(landingPageMiniAppInfo);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS29S0200000_16(this, c19923712qeLIZIZ5, 52));
                    View view = holder.itemView;
                    StringBuilder sb = StringBuilderCache.get();
                    String appName = landingPageMiniAppInfo.getAppName();
                    String str = "";
                    if (appName == null) {
                        appName = "";
                    }
                    sb.append(appName);
                    String description = landingPageMiniAppInfo.getDescription();
                    if (description != null) {
                        str = description;
                    }
                    sb.append(str);
                    AccessibilityUtils.setContentDescriptionWithButtonType(view, StringBuilderCache.release(sb));
                    break;
                }
                break;
            case 7:
                f fVar3 = (f) holder;
                String string3 = this.a.getResources().getString(R.string.__res_0x7f115bd8);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                fVar3.a.setText(string3);
                fVar3.b.setVisibility(8);
                break;
            case 8:
                C19923712qe c19923712qeLIZIZ6 = this.b.LIZIZ(i2);
                if (c19923712qeLIZIZ6 != null && (c19923712qeLIZIZ6 instanceof C19923312qa) && (holder instanceof f)) {
                    f fVar4 = (f) holder;
                    C19923312qa c19923312qa = (C19923312qa) c19923712qeLIZIZ6;
                    fVar4.a.setText(c19923312qa.LIZIZ);
                    if (c19923312qa.LIZLLL) {
                        fVar4.b.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fVar4.c, new ACListenerS39S0200000_26(this, c19923712qeLIZIZ6, 12));
                        AccessibilityUtils.setContentDescriptionWithButtonType(holder.itemView, c19923312qa.LIZIZ);
                        break;
                    } else {
                        fVar4.b.setVisibility(8);
                        break;
                    }
                }
                break;
            case 9:
                C19923712qe c19923712qeLIZIZ7 = this.b.LIZIZ(i2);
                if (c19923712qeLIZIZ7 != null && (c19923712qeLIZIZ7 instanceof C19923612qd) && (holder instanceof C0319c)) {
                    View view2 = holder.itemView;
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.view.DraggableMiniAppRecyclerView");
                    DraggableMiniAppRecyclerViewAdapter viewAdapter = ((C676620QZd) view2).getViewAdapter();
                    this.n = viewAdapter;
                    DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType draggingMiniAppType = DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED;
                    viewAdapter.getClass();
                    Intrinsics.checkNotNullParameter(draggingMiniAppType, "<set-?>");
                    viewAdapter.d = draggingMiniAppType;
                    viewAdapter.c = this.c;
                    List<LandingPageMiniAppInfo> list3 = ((C19923612qd) c19923712qeLIZIZ7).LIZIZ;
                    Intrinsics.checkNotNullParameter(list3, "<set-?>");
                    viewAdapter.b = list3;
                    viewAdapter.notifyDataSetChanged();
                    break;
                }
                break;
            case 10:
                C19923712qe c19923712qeLIZIZ8 = this.b.LIZIZ(i2);
                if (c19923712qeLIZIZ8 != null && (c19923712qeLIZIZ8 instanceof C19923612qd) && (holder instanceof C0319c)) {
                    View view3 = holder.itemView;
                    Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.view.DraggableMiniAppRecyclerView");
                    DraggableMiniAppRecyclerViewAdapter viewAdapter2 = ((C676620QZd) view3).getViewAdapter();
                    this.o = viewAdapter2;
                    DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType draggingMiniAppType2 = DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.COLLECTED;
                    viewAdapter2.getClass();
                    Intrinsics.checkNotNullParameter(draggingMiniAppType2, "<set-?>");
                    viewAdapter2.d = draggingMiniAppType2;
                    viewAdapter2.c = this.c;
                    List<LandingPageMiniAppInfo> list4 = ((C19923612qd) c19923712qeLIZIZ8).LIZIZ;
                    Intrinsics.checkNotNullParameter(list4, "<set-?>");
                    viewAdapter2.b = list4;
                    viewAdapter2.notifyDataSetChanged();
                    break;
                }
                break;
        }
    }

    public final void LLLLJI(LandingPageMiniAppInfo miniAppInfo, String location, String str) {
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(location, "location");
        ArrayList<String> arrayList = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(miniAppInfo.getAppId());
        sb.append(location);
        if (!arrayList.contains(StringBuilderCache.release(sb))) {
            ArrayList<String> arrayList2 = this.g;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(miniAppInfo.getAppId());
            sb2.append(location);
            arrayList2.add(StringBuilderCache.release(sb2));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("homepage_enter_from", this.f.getHomepageEnterFrom()), TuplesKt.to("homepage_enter_method", this.f.getHomepageEnterMethod()), TuplesKt.to("homepage_entrance_status", this.f.getHomepageEntranceStatus()), TuplesKt.to("homepage_group_id", this.f.getHomepageGroupId()), TuplesKt.to("homepage_biz_id", this.f.getHomepageBizId()), TuplesKt.to("homepage_component_id", this.f.getHomepageComponentId()), TuplesKt.to("sidebar_card_recommend", this.f.getHomepageRightRecommend()));
            if (str != null) {
                mapMutableMapOf.put("tab", str);
            }
            C20231413zB.LJJIIZ(location, this.d, miniAppInfo, this.e, mapMutableMapOf);
        }
    }

    public final void LLLLL(LandingPageMiniAppInfo miniAppInfo, String location, String str) {
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        Intrinsics.checkNotNullParameter(location, "location");
        BdpLogger.i("MiniApp_ProfileAdapter", "onMiniAppClick");
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom(C20231413zB.LIZLLL(this.d));
        builder.scene(C20231413zB.LJ(this.d));
        builder.position(location);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("homepage_enter_from", this.f.getHomepageEnterFrom()), TuplesKt.to("homepage_enter_method", this.f.getHomepageEnterMethod()), TuplesKt.to("homepage_entrance_status", this.f.getHomepageEntranceStatus()), TuplesKt.to("homepage_group_id", this.f.getHomepageGroupId()), TuplesKt.to("homepage_biz_id", this.f.getHomepageBizId()), TuplesKt.to("homepage_component_id", this.f.getHomepageComponentId()), TuplesKt.to("sidebar_card_recommend", this.f.getHomepageRightRecommend()));
        C20231413zB.LJIIIZ(location, this.d, miniAppInfo, this.e, mapMutableMapOf);
        String strLJFF = C20231413zB.LJFF(miniAppInfo, location, this.d, this.e, mapMutableMapOf, str);
        if (strLJFF == null) {
            strLJFF = miniAppInfo.getSchema();
        }
        com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(C20231413zB.LJ(this.d), location, C20231413zB.LIZLLL(this.d), C20231413zB.LIZIZ(this.d), C20231413zB.LIZ(this.d), location, DistributeType.NATIVE));
        aVarLIZIZ.LIZ = strLJFF;
        aVarLIZIZ.LIZIZ = builder.build();
        aVarLIZIZ.LIZ(this.a, null);
        if (str != null) {
            mapMutableMapOf.put("tab", str);
        }
    }

    public c(Context myContext, C19923512qc pageModel, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.o miniAppDragListener, int i2, String logExtra, HomePageLandingParam homePageLandingParam) {
        Intrinsics.checkNotNullParameter(myContext, "myContext");
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        Intrinsics.checkNotNullParameter(miniAppDragListener, "miniAppDragListener");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        this.a = myContext;
        this.b = pageModel;
        this.c = miniAppDragListener;
        this.d = i2;
        this.e = logExtra;
        this.f = homePageLandingParam;
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.f11246m = new Rect();
    }
}
