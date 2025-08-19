package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter;

import X.C3287019e;
import Y.ACListenerS29S0200000_16;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DraggableMiniAppRecyclerViewAdapter extends RecyclerView.Adapter<b> {
    public final com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c a;
    public List<LandingPageMiniAppInfo> b;
    public c c;
    public DraggingMiniAppType d;

    public static final class a {
    }

    public interface c {
        void LIZ(View view, LandingPageMiniAppInfo landingPageMiniAppInfo, DraggingMiniAppType draggingMiniAppType);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DraggingMiniAppType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DraggingMiniAppType[] $VALUES;
        public static final DraggingMiniAppType COLLECTED;
        public static final DraggingMiniAppType RECENT_USED;

        public static EnumEntries<DraggingMiniAppType> getEntries() {
            return $ENTRIES;
        }

        public static DraggingMiniAppType[] values() {
            return (DraggingMiniAppType[]) $VALUES.clone();
        }

        static {
            DraggingMiniAppType draggingMiniAppType = new DraggingMiniAppType("RECENT_USED", 0);
            RECENT_USED = draggingMiniAppType;
            DraggingMiniAppType draggingMiniAppType2 = new DraggingMiniAppType("COLLECTED", 1);
            COLLECTED = draggingMiniAppType2;
            DraggingMiniAppType[] draggingMiniAppTypeArr = {draggingMiniAppType, draggingMiniAppType2};
            $VALUES = draggingMiniAppTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(draggingMiniAppTypeArr);
        }

        public static DraggingMiniAppType valueOf(String str) {
            return (DraggingMiniAppType) Enum.valueOf(DraggingMiniAppType.class, str);
        }

        public DraggingMiniAppType(String str, int i) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.b.size() > 8) {
            return 8;
        }
        return this.b.size();
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final DmtTextView a;
        public final SmartImageView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_4_res_0x7f0a727b);
            this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_o_res_0x7f0a726b);
        }
    }

    public DraggableMiniAppRecyclerViewAdapter(Context context, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c landingPageAdapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(landingPageAdapter, "landingPageAdapter");
        this.a = landingPageAdapter;
        this.b = new ArrayList();
        this.d = DraggingMiniAppType.RECENT_USED;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e32, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LandingPageMiniAppInfo landingPageMiniAppInfo = this.b.get(i);
        holder.a.setText(landingPageMiniAppInfo.getAppName());
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) landingPageMiniAppInfo.getIcon());
        lightenImageRequestBuilderLoad.into(holder.b);
        lightenImageRequestBuilderLoad.display();
        com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c cVar = this.a;
        if (this.d == DraggingMiniAppType.RECENT_USED) {
            str = "recently";
        } else {
            str = "collection";
        }
        cVar.LLLLJI(landingPageMiniAppInfo, str, null);
        if (!C3287019e.LIZ()) {
            this.a.LLLLIL(landingPageMiniAppInfo);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS29S0200000_16(this, landingPageMiniAppInfo, 51));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.itemView, new com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.b(this, holder, landingPageMiniAppInfo));
        AccessibilityUtils.setContentDescriptionWithButtonType(holder.itemView, landingPageMiniAppInfo.getAppName());
    }
}
