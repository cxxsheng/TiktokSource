package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter;

import X.C19868312hi;
import X.C20230213yz;
import X.C20231413zB;
import X.C3287019e;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class e extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C20230213yz> a = new ArrayList();
    public final List<String> b = new ArrayList();
    public int c = 0;
    public final int d;
    public final String e;
    public final HomePageLandingParam f;
    public final Boolean g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public class c extends RecyclerView.ViewHolder {
        public final DmtTextView a;
        public final Context b;

        public c(View view) {
            super(view);
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w6o);
            this.b = view.getContext();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return ((C20230213yz) ((ArrayList) this.a).get(i)).LIZ;
        }
        return 0;
    }

    public class b extends RecyclerView.ViewHolder {
        public DmtTextView a;
        public DmtTextView b;
        public SmartImageView c;
        public Context d;

        public b(View view) {
            super(view);
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_1_res_0x7f0a72a0);
            this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_m_res_0x7f0a7269);
            this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_0_res_0x7f0a729f);
            this.d = view.getContext();
        }
    }

    public final void setData(int i, List list) {
        ((ArrayList) this.a).clear();
        this.c = i;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ArrayList) this.a).add(list.get(i2));
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder.getItemViewType() == 1) {
            if (i >= 0 && i < ((ArrayList) this.a).size()) {
                C20230213yz c20230213yz = (C20230213yz) ((ArrayList) this.a).get(i);
                if (viewHolder instanceof b) {
                    final b bVar = (b) viewHolder;
                    final LandingPageMiniAppInfo landingPageMiniAppInfo = c20230213yz.LIZIZ;
                    final int i2 = this.d;
                    if (landingPageMiniAppInfo != null) {
                        bVar.a.setText(landingPageMiniAppInfo.getAppName());
                        bVar.b.setText(landingPageMiniAppInfo.getDescription());
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(landingPageMiniAppInfo.getIcon());
                        lightenImageRequestBuilderLoad.into(bVar.c);
                        lightenImageRequestBuilderLoad.display();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bVar.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.f
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) throws JSONException {
                                e.b bVar2 = bVar;
                                int i3 = i2;
                                LandingPageMiniAppInfo landingPageMiniAppInfo2 = landingPageMiniAppInfo;
                                bVar2.getClass();
                                ExtraParams.Builder builder = new ExtraParams.Builder();
                                builder.enterFrom(C20231413zB.LIZLLL(i3));
                                builder.position("search");
                                builder.scene(C20231413zB.LJ(i3));
                                ExtraParams extraParamsBuild = builder.build();
                                HashMap<String, String> map = new HashMap<String, String>(landingPageMiniAppInfo2) { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.SearchMiniAppListAdapter$SearchMiniAppViewHolder$1
                                    public final /* synthetic */ LandingPageMiniAppInfo val$miniAppInfo;

                                    {
                                        this.val$miniAppInfo = landingPageMiniAppInfo2;
                                        put("order", landingPageMiniAppInfo2.getIndex());
                                        HomePageLandingParam homePageLandingParam = e.this.f;
                                        if (homePageLandingParam != null) {
                                            put("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
                                            put("homepage_enter_method", e.this.f.getHomepageEnterMethod());
                                            put("homepage_entrance_status", e.this.f.getHomepageEntranceStatus());
                                            put("homepage_group_id", e.this.f.getHomepageGroupId());
                                            put("homepage_biz_id", e.this.f.getHomepageBizId());
                                            put("homepage_component_id", e.this.f.getHomepageComponentId());
                                            put("sidebar_card_recommend", e.this.f.getHomepageRightRecommend());
                                        }
                                    }
                                };
                                C20231413zB.LJIIIZ("search", i3, landingPageMiniAppInfo2, e.this.e, map);
                                String strLJFF = C20231413zB.LJFF(landingPageMiniAppInfo2, "search", i3, e.this.e, map, null);
                                if (strLJFF == null) {
                                    strLJFF = landingPageMiniAppInfo2.getSchema();
                                }
                                String strLIZLLL = C20231413zB.LIZLLL(i3);
                                com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(C20231413zB.LJ(i3), strLIZLLL, "search", C20231413zB.LIZIZ(i3), C20231413zB.LIZ(i3), "search", DistributeType.NATIVE));
                                aVarLIZIZ.LIZ = strLJFF;
                                aVarLIZIZ.LIZIZ = extraParamsBuild;
                                aVarLIZIZ.LIZ(bVar2.d, null);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
                                eventMapBuilderNewBuilder.appendParam("from_page", C20231413zB.LIZJ(i3));
                                eventMapBuilderNewBuilder.appendParam("module_name", "search_result");
                                String appId = landingPageMiniAppInfo2.getAppId();
                                String str = "";
                                if (appId == null) {
                                    appId = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("mp_id", appId);
                                String appName = landingPageMiniAppInfo2.getAppName();
                                if (appName != null) {
                                    str = appName;
                                }
                                eventMapBuilderNewBuilder.appendParam("mp_name", str);
                                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C20231413zB.LJJIIZI("mp_landpage_fixsub_module_click", mapBuilder);
                            }
                        });
                        View view = bVar.itemView;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(landingPageMiniAppInfo.getAppName());
                        sb.append(landingPageMiniAppInfo.getDescription());
                        AccessibilityUtils.setContentDescriptionWithButtonType(view, StringBuilderCache.release(sb));
                    }
                }
                Context context = viewHolder.itemView.getContext();
                final LandingPageMiniAppInfo landingPageMiniAppInfo2 = c20230213yz.LIZIZ;
                if (context != null && landingPageMiniAppInfo2 != null && !((ArrayList) this.b).contains(landingPageMiniAppInfo2.getAppId())) {
                    ((ArrayList) this.b).add(landingPageMiniAppInfo2.getAppId());
                    if (!C3287019e.LIZ()) {
                        MiniAppServiceProxy.inst().getService().preloadMiniApp(landingPageMiniAppInfo2.getSchema());
                    }
                    C20231413zB.LJJIIZ("search", this.d, landingPageMiniAppInfo2, this.e, new HashMap<String, String>(landingPageMiniAppInfo2) { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.SearchMiniAppListAdapter$1
                        public final /* synthetic */ LandingPageMiniAppInfo val$miniAppInfo;

                        {
                            this.val$miniAppInfo = landingPageMiniAppInfo2;
                            put("order", landingPageMiniAppInfo2.getIndex());
                            HomePageLandingParam homePageLandingParam = this.this$0.f;
                            if (homePageLandingParam != null) {
                                put("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
                                put("homepage_enter_method", this.this$0.f.getHomepageEnterMethod());
                                put("homepage_entrance_status", this.this$0.f.getHomepageEntranceStatus());
                                put("homepage_group_id", this.this$0.f.getHomepageGroupId());
                                put("homepage_biz_id", this.this$0.f.getHomepageBizId());
                                put("homepage_component_id", this.this$0.f.getHomepageComponentId());
                                put("sidebar_card_recommend", this.this$0.f.getHomepageRightRecommend());
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (viewHolder.getItemViewType() != 2 || !(viewHolder instanceof c)) {
            return;
        }
        c cVar = (c) viewHolder;
        cVar.a.setText(cVar.b.getString(R.string.__res_0x7f115beb, Integer.valueOf(this.c)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (i == 2) {
            return new c(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e34, viewGroup, false));
        }
        if (i == 1) {
            if (this.g.booleanValue()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e2c, viewGroup, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e2b, viewGroup, false);
            }
            return new b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == 3) {
            return new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e28, viewGroup, false));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error viewType ");
        sb.append(i);
        BdpLogger.e("SearchMiniAppListAdapter", StringBuilderCache.release(sb));
        return new b(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e2b, viewGroup, false));
    }

    public e(int i, String str, Boolean bool, HomePageLandingParam homePageLandingParam) {
        this.g = Boolean.FALSE;
        this.d = i;
        this.e = str;
        this.g = bool;
        this.f = homePageLandingParam;
    }
}
