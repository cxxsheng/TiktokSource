package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution;

import Y.ACListenerS0S1301000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.XiguaGuide;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeResolutionFragment$adapter$1 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<String> a = new ArrayList();
    public int b = -1;
    public final /* synthetic */ LandscapeResolutionFragment c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public LandscapeResolutionFragment$adapter$1(LandscapeResolutionFragment landscapeResolutionFragment) {
        this.c = landscapeResolutionFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2328, parent, false);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.08t8
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str2 = (String) ((ArrayList) this.a).get(i);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5b);
        textView.setText(str2);
        if (i == this.b) {
            textView.setTextColor(LandscapeResolutionFragment.j);
        } else {
            textView.setTextColor(-1);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS0S1301000_4(itemView, this, i, this.c, str2, 0));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5e);
        LandscapeResolutionFragment landscapeResolutionFragment = this.c;
        if (i < landscapeResolutionFragment.e) {
            XiguaGuide xiguaGuideVV = landscapeResolutionFragment.vV();
            String str3 = null;
            if (xiguaGuideVV != null) {
                str = xiguaGuideVV.labelText;
            } else {
                str = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                XiguaGuide xiguaGuideVV2 = this.c.vV();
                if (xiguaGuideVV2 != null) {
                    str3 = xiguaGuideVV2.labelText;
                }
                textView2.setText(str3);
                textView2.setVisibility(0);
                return;
            }
        }
        textView2.setVisibility(8);
    }
}
