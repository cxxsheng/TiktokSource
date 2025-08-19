package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter;

import X.C19868312hi;
import X.C20228613yj;
import X.C20231413zB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class h extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C20228613yj> a = new ArrayList();
    public final List<String> b = new ArrayList();
    public final int c;
    public final String d;
    public final String e;
    public final HomePageLandingParam f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return ((C20228613yj) ((ArrayList) this.a).get(i)).LIZ;
        }
        return 0;
    }

    public final void setData(List<C20228613yj> list) {
        ((ArrayList) this.a).clear();
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.a).add(list.get(i));
        }
        notifyDataSetChanged();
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e28, viewGroup, false));
        }
        return new b(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e2b, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final LandingPageMiniAppInfo landingPageMiniAppInfo = ((C20228613yj) ((ArrayList) this.a).get(i)).LIZIZ;
        if (viewHolder instanceof b) {
            final b bVar = (b) viewHolder;
            final int i2 = this.c;
            final String str = this.d;
            if (landingPageMiniAppInfo == null) {
                bVar.getClass();
            } else {
                bVar.a.setText(landingPageMiniAppInfo.getAppName());
                bVar.b.setText(landingPageMiniAppInfo.getDescription());
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(landingPageMiniAppInfo.getIcon());
                lightenImageRequestBuilderLoad.into(bVar.c);
                lightenImageRequestBuilderLoad.display();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bVar.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        h.b bVar2 = bVar;
                        int i3 = i2;
                        String str2 = str;
                        LandingPageMiniAppInfo landingPageMiniAppInfo2 = landingPageMiniAppInfo;
                        bVar2.getClass();
                        ExtraParams.Builder builder = new ExtraParams.Builder();
                        builder.enterFrom(C20231413zB.LIZLLL(i3));
                        builder.position("recommend");
                        builder.scene(C20231413zB.LJ(i3));
                        ExtraParams extraParamsBuild = builder.build();
                        HashMap<String, String> map = new HashMap<String, String>(str2) { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.TabMiniAppListAdapter$TabMiniAppViewHolder$1
                            public final /* synthetic */ String val$tabTag;

                            {
                                this.val$tabTag = str2;
                                put("tab", str2);
                                HomePageLandingParam homePageLandingParam = h.this.f;
                                if (homePageLandingParam != null) {
                                    put("homepage_enter_from", homePageLandingParam.getHomepageEnterFrom());
                                    put("homepage_enter_method", h.this.f.getHomepageEnterMethod());
                                    put("homepage_entrance_status", h.this.f.getHomepageEntranceStatus());
                                    put("homepage_group_id", h.this.f.getHomepageGroupId());
                                    put("homepage_biz_id", h.this.f.getHomepageBizId());
                                    put("homepage_component_id", h.this.f.getHomepageComponentId());
                                    put("sidebar_card_recommend", h.this.f.getHomepageRightRecommend());
                                }
                            }
                        };
                        C20231413zB.LJIIIZ("recommend", i3, landingPageMiniAppInfo2, h.this.e, map);
                        String strLJFF = C20231413zB.LJFF(landingPageMiniAppInfo2, "recommend", i3, h.this.e, map, null);
                        if (strLJFF == null) {
                            strLJFF = landingPageMiniAppInfo2.getSchema();
                        }
                        String strLIZLLL = C20231413zB.LIZLLL(i3);
                        com.ss.android.ugc.aweme.miniapp_distribute.a aVarLIZIZ = MiniAppDistributeService.LJ().LIZIZ(new C19868312hi(C20231413zB.LJ(i3), strLIZLLL, "recommend", C20231413zB.LIZIZ(i3), C20231413zB.LIZ(i3), "recommend", DistributeType.NATIVE));
                        aVarLIZIZ.LIZ = strLJFF;
                        aVarLIZIZ.LIZIZ = extraParamsBuild;
                        aVarLIZIZ.LIZ(bVar2.d, null);
                    }
                });
                View view = bVar.itemView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(landingPageMiniAppInfo.getAppName());
                sb.append(landingPageMiniAppInfo.getDescription());
                AccessibilityUtils.setContentDescriptionWithButtonType(view, StringBuilderCache.release(sb));
            }
        }
        if (viewHolder.itemView.getContext() != null && landingPageMiniAppInfo != null) {
            if (!((ArrayList) this.b).contains(landingPageMiniAppInfo.getAppId())) {
                ((ArrayList) this.b).add(landingPageMiniAppInfo.getAppId());
                MiniAppServiceProxy.inst().getService().preloadMiniApp(landingPageMiniAppInfo.getSchema());
                C20231413zB.LJJIIZ("recommend", this.c, landingPageMiniAppInfo, this.e, new HashMap<String, String>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.TabMiniAppListAdapter$1
                    {
                        put("tab", this.this$0.d);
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
            }
        }
    }

    public h(int i, String str, String str2, HomePageLandingParam homePageLandingParam) {
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = homePageLandingParam;
    }
}
