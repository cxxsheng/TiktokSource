package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import Y.ACListenerS52S0200000_40;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class j1 extends RecyclerView.Adapter<m1> {
    public final Context a;
    public final String b;
    public final int c;
    public final MiniAppType d;
    public final HomePageLandingParam e;
    public final i1 f;
    public final c g;
    public List<LandingPageMiniAppInfo> h;
    public boolean i;

    public static final class a {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.h.size() > 8) {
            return 8;
        }
        return this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e32, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new m1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        m1 holder = (m1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LandingPageMiniAppInfo landingPageMiniAppInfo = this.h.get(i);
        holder.a.setText(landingPageMiniAppInfo.getAppName());
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) landingPageMiniAppInfo.getIcon());
        lightenImageRequestBuilderLoad.into(holder.b);
        lightenImageRequestBuilderLoad.display();
        if (!this.i) {
            this.i = true;
            c cVar = this.g;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            cVar.LIZ(itemView, this.d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS52S0200000_40(this, landingPageMiniAppInfo, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.itemView, new l1(this, landingPageMiniAppInfo));
    }

    public j1(Context context, int i, MiniAppType type, HomePageLandingParam homePageLandingParam, i1 onLongClickListener, c onFmpListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        Intrinsics.checkNotNullParameter(onLongClickListener, "onLongClickListener");
        Intrinsics.checkNotNullParameter(onFmpListener, "onFmpListener");
        this.a = context;
        this.b = "";
        this.c = i;
        this.d = type;
        this.e = homePageLandingParam;
        this.f = onLongClickListener;
        this.g = onFmpListener;
        this.h = new ArrayList();
    }
}
