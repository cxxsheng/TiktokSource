package com.ss.android.ugc.aweme.feed.screenshot_panel.ui;

import X.C1218530hho;
import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScreenshotShareOutsideItemAdapter extends RecyclerView.Adapter<C1218530hho> {
    public final List<ScreenshotPanelCenterItem> a;

    public final List<ScreenshotPanelCenterItem> getData() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public ScreenshotShareOutsideItemAdapter(List<ScreenshotPanelCenterItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d09b7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1218530hho(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZJ;
        String strLIZJ2;
        C1218530hho holder = (C1218530hho) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ScreenshotPanelCenterItem screenshotPanelCenterItem = this.a.get(i);
        holder.getClass();
        TextView textView = holder.b;
        ScreenshotPanelConfig.ItemConfig config = screenshotPanelCenterItem.getConfig();
        if (config == null || (strLIZJ = config.LIZJ()) == null) {
            strLIZJ = "";
        }
        textView.setText(strLIZJ);
        Drawable iconDrawable = screenshotPanelCenterItem.getIconDrawable();
        if (iconDrawable != null) {
            holder.a.setImageDrawable(iconDrawable);
        } else {
            Integer iconRes = screenshotPanelCenterItem.getIconRes();
            if (iconRes != null) {
                holder.a.setImageResource(iconRes.intValue());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("item ");
                ScreenshotPanelConfig.ItemConfig config2 = screenshotPanelCenterItem.getConfig();
                if (config2 != null) {
                    strLIZJ2 = config2.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                sb.append(strLIZJ2);
                sb.append(" lack of icon");
                ALog.e("ScreenshotShareOutsideItemAdapter", StringBuilderCache.release(sb));
            }
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, screenshotPanelCenterItem, 543));
        if (!screenshotPanelCenterItem.clickable()) {
            holder.a.setAlpha(0.34f);
        }
    }
}
