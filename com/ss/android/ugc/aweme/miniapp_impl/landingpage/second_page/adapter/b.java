package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter;

import X.C0XNL;
import X.C20227113yU;
import X.C20228813yl;
import X.C20231413zB;
import Y.ACListenerS52S0200000_40;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final C20228813yl j = new C20228813yl(1, null, 0);
    public static final C20228813yl k = new C20228813yl(2, null, 0);
    public final Context a;
    public final C20227113yU b;
    public final int c;
    public final String d;
    public final HomePageLandingParam e;
    public final boolean f;
    public final com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.a g;
    public final ArrayList<String> h;
    public final Rect i;

    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b$b, reason: collision with other inner class name */
    public static final class C0320b {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.LIZ.size();
    }

    public static final class a extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.getGlobalVisibleRect(this.i);
    }

    public static final class c extends RecyclerView.ViewHolder {
        public final DmtTextView a;
        public final DmtTextView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_z_res_0x7f0a7276);
            this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_y_res_0x7f0a7275);
        }
    }

    public static final class d extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final DmtTextView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_n_res_0x7f0a726a);
            this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_3_res_0x7f0a727a);
        }
    }

    /* loaded from: classes9.dex */
    public static final class f implements View.OnLongClickListener {
        public final /* synthetic */ LandingPageMiniAppInfo b;
        public final /* synthetic */ C20228813yl c;

        public f(LandingPageMiniAppInfo landingPageMiniAppInfo, C20228813yl c20228813yl) {
            this.b = landingPageMiniAppInfo;
            this.c = c20228813yl;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, f.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(f fVar, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(fVar.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.sec7.ada.MiniAppMorePageAdapter$onBindViewHolder$1$2", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_adapter_MiniAppMorePageAdapter$onBindViewHolder$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.a aVar = b.this.g;
            if (aVar != null) {
                Intrinsics.checkNotNull(view);
                aVar.LIZ(fVar.c.LIZJ, view, fVar.b);
            }
            if (Boolean.TRUE != null) {
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C20227113yU c20227113yU = this.b;
        if (!c20227113yU.LIZIZ(i)) {
            return 0;
        }
        return c20227113yU.LIZ.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error viewType ");
                    sb.append(i);
                    BdpLogger.e("MiniAppMorePageAdapter", StringBuilderCache.release(sb));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e2a, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e29, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new c(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e28, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e2a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
        return new d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        LandingPageMiniAppInfo landingPageMiniAppInfo;
        String appId;
        String str;
        String homepageEnterFrom;
        String homepageEnterMethod;
        String homepageEntranceStatus;
        String homepageGroupId;
        String homepageBizId;
        String homepageComponentId;
        String homepageRightRecommend;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof d) {
            C20228813yl c20228813ylLIZJ = this.b.LIZJ(i);
            if (c20228813ylLIZJ != null && (landingPageMiniAppInfo = c20228813ylLIZJ.LIZIZ) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) landingPageMiniAppInfo.getIcon());
                d dVar = (d) holder;
                lightenImageRequestBuilderLoad.into(dVar.a);
                lightenImageRequestBuilderLoad.display();
                DmtTextView dmtTextView = dVar.b;
                if (dmtTextView != null) {
                    dmtTextView.setText(landingPageMiniAppInfo.getAppName());
                }
                LandingPageMiniAppInfo landingPageMiniAppInfo2 = c20228813ylLIZJ.LIZIZ;
                if (landingPageMiniAppInfo2 != null && (appId = landingPageMiniAppInfo2.getAppId()) != null && !this.h.contains(appId)) {
                    this.h.add(appId);
                    LandingPageMiniAppInfo landingPageMiniAppInfo3 = c20228813ylLIZJ.LIZIZ;
                    if (landingPageMiniAppInfo3 != null) {
                        if (c20228813ylLIZJ.LIZJ == 1001) {
                            str = "recently";
                        } else {
                            str = "collection";
                        }
                        int i2 = this.c;
                        String str2 = this.d;
                        Pair[] pairArr = new Pair[9];
                        pairArr[0] = TuplesKt.to("if_more_detail", ProfileManager.VERSION);
                        String index = c20228813ylLIZJ.LIZIZ.getIndex();
                        String str3 = "";
                        if (index == null) {
                            index = "";
                        }
                        pairArr[1] = TuplesKt.to("order", index);
                        HomePageLandingParam homePageLandingParam = this.e;
                        if (homePageLandingParam == null || (homepageEnterFrom = homePageLandingParam.getHomepageEnterFrom()) == null) {
                            homepageEnterFrom = "";
                        }
                        pairArr[2] = TuplesKt.to("homepage_enter_from", homepageEnterFrom);
                        HomePageLandingParam homePageLandingParam2 = this.e;
                        if (homePageLandingParam2 == null || (homepageEnterMethod = homePageLandingParam2.getHomepageEnterMethod()) == null) {
                            homepageEnterMethod = "";
                        }
                        pairArr[3] = TuplesKt.to("homepage_enter_method", homepageEnterMethod);
                        HomePageLandingParam homePageLandingParam3 = this.e;
                        if (homePageLandingParam3 == null || (homepageEntranceStatus = homePageLandingParam3.getHomepageEntranceStatus()) == null) {
                            homepageEntranceStatus = "";
                        }
                        pairArr[4] = TuplesKt.to("homepage_entrance_status", homepageEntranceStatus);
                        HomePageLandingParam homePageLandingParam4 = this.e;
                        if (homePageLandingParam4 == null || (homepageGroupId = homePageLandingParam4.getHomepageGroupId()) == null) {
                            homepageGroupId = "";
                        }
                        pairArr[5] = TuplesKt.to("homepage_group_id", homepageGroupId);
                        HomePageLandingParam homePageLandingParam5 = this.e;
                        if (homePageLandingParam5 == null || (homepageBizId = homePageLandingParam5.getHomepageBizId()) == null) {
                            homepageBizId = "";
                        }
                        pairArr[6] = TuplesKt.to("homepage_biz_id", homepageBizId);
                        HomePageLandingParam homePageLandingParam6 = this.e;
                        if (homePageLandingParam6 == null || (homepageComponentId = homePageLandingParam6.getHomepageComponentId()) == null) {
                            homepageComponentId = "";
                        }
                        pairArr[7] = TuplesKt.to("homepage_component_id", homepageComponentId);
                        HomePageLandingParam homePageLandingParam7 = this.e;
                        if (homePageLandingParam7 != null && (homepageRightRecommend = homePageLandingParam7.getHomepageRightRecommend()) != null) {
                            str3 = homepageRightRecommend;
                        }
                        pairArr[8] = TuplesKt.to("sidebar_card_recommend", str3);
                        C20231413zB.LJJIIZ(str, i2, landingPageMiniAppInfo3, str2, MapsKt__MapsKt.mapOf(pairArr));
                        MiniAppServiceProxy.inst().getService().preloadMiniApp(landingPageMiniAppInfo3.getAppId(), landingPageMiniAppInfo3.getType());
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS52S0200000_40(this, c20228813ylLIZJ, 0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.itemView, new f(landingPageMiniAppInfo, c20228813ylLIZJ));
                AccessibilityUtils.setContentDescriptionWithButtonType(holder.itemView, landingPageMiniAppInfo.getAppName());
                return;
            }
            return;
        }
        if ((holder instanceof c) && this.f) {
            c cVar = (c) holder;
            DmtTextView dmtTextView2 = cVar.a;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(this.a.getString(R.string.__res_0x7f115bc3));
            }
            DmtTextView dmtTextView3 = cVar.b;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.a.getString(R.string.__res_0x7f115bc2));
            }
        }
    }

    public b(Context myContext, C20227113yU pageModel, int i, String logExtra, HomePageLandingParam homePageLandingParam, boolean z, com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.a aVar) {
        Intrinsics.checkNotNullParameter(myContext, "myContext");
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.a = myContext;
        this.b = pageModel;
        this.c = i;
        this.d = logExtra;
        this.e = homePageLandingParam;
        this.f = z;
        this.g = aVar;
        this.h = new ArrayList<>();
        this.i = new Rect();
    }
}
