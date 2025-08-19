package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import X.C1707880uR5;
import X.C559020LpR;
import X.C560220LrN;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EffectListAdapter extends RecyclerView.Adapter<C560220LrN> {
    public int b;
    public GridLayoutManager d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(322));
    public boolean c = true;
    public final String e = "pay_load_update_select_status";

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.a.getValue()).size();
    }

    public final AIGroupItem LLLLIL() {
        return (AIGroupItem) CollectionsKt___CollectionsKt.getOrNull((List) this.a.getValue(), this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a4c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C560220LrN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int spanCount;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        int screenWidth;
        C560220LrN holder = (C560220LrN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS18S0200000_4(this, holder, 198));
        boolean z2 = false;
        if (this.b == i || (i == 0 && this.c)) {
            z = true;
        } else {
            z = false;
        }
        AIGroupItem effect = (AIGroupItem) ((List) this.a.getValue()).get(i);
        GridLayoutManager gridLayoutManager = this.d;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (gridLayoutManager != null) {
            spanCount = gridLayoutManager.getSpanCount();
        } else {
            spanCount = 2;
        }
        int i2 = i % spanCount;
        ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
        if (layoutParams instanceof GridLayoutManager.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (spanCount == 2) {
            f = 16.0f;
        } else {
            f = 24.0f;
        }
        if (gridLayoutManager != null) {
            screenWidth = gridLayoutManager.getWidth();
        } else {
            screenWidth = UIUtils.getScreenWidth(holder.itemView.getContext());
        }
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDip2Px = (screenWidth - UIUtils.dip2Px(context, f)) / spanCount;
        float f2 = (4 * fDip2Px) / 3;
        if (marginLayoutParams != null) {
            marginLayoutParams.height = (int) f2;
            marginLayoutParams.width = (int) fDip2Px;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, marginLayoutParams);
        int i3 = spanCount - 1;
        int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(Integer.valueOf((int) ((((r1 - (r3 * fDip2Px)) - (DimensUtilKt.LIZIZ(Float.valueOf(8.0f)) * 2)) + 0.5d) / i3)));
        if (i2 == 0) {
            IMViewExtKt.LIZJ(holder.a, DimensUtilKt.LIZIZ(Float.valueOf(8.0f)));
        } else if (i2 == i3) {
            IMViewExtKt.LIZJ(holder.a, iAtLeastZeroInt);
            IMViewExtKt.LJIIIIZZ(holder.a, DimensUtilKt.LIZIZ(Float.valueOf(8.0f)));
        } else {
            IMViewExtKt.LIZJ(holder.a, iAtLeastZeroInt);
        }
        Pair pair = new Pair(Integer.valueOf((int) fDip2Px), Integer.valueOf((int) f2));
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(holder.b);
        frescoLoadParams.LJFF = ((Number) pair.getFirst()).intValue();
        frescoLoadParams.LJI = ((Number) pair.getSecond()).intValue();
        frescoLoadParams.setCallerId("cause_EffectChooseItemViewHolder");
        frescoLoadParams.LIZLLL = effect.getImageUrl();
        frescoLoadParams.LJJIIJ = ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.im_shoot_together_effect_place_drawable);
        ImFrescoHelper.loadFresco(frescoLoadParams);
        if (z) {
            holder.c.setVisibility(0);
        } else {
            holder.c.setVisibility(8);
        }
        holder.d.setText(effect.getTitle());
        holder.e.setText(effect.getSubTitle());
        String showTag = effect.getShowTag();
        if (showTag == null || showTag.length() == 0) {
            z2 = true;
        }
        if (z2) {
            ImageView topTagView = holder.f;
            Intrinsics.checkNotNullExpressionValue(topTagView, "topTagView");
            C1707880uR5.LIZLLL(topTagView);
        } else if (effect.showDuoShan()) {
            C559020LpR.LJI("new_year_group_ai_photo_maya_limit");
            ImageView topTagView2 = holder.f;
            Intrinsics.checkNotNullExpressionValue(topTagView2, "topTagView");
            C1707880uR5.LJFF(topTagView2);
            holder.f.setImageResource(R.drawable.im_ic_duoshan_only);
        }
        DuxTextView loraTipView = holder.g;
        Intrinsics.checkNotNullExpressionValue(loraTipView, "loraTipView");
        ViewExtensionsKt.LJIIJJI(loraTipView, effect.isLoraTemplate());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C560220LrN holder = (C560220LrN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        if ((payloads.get(0) instanceof String) && Intrinsics.areEqual(payloads.get(0), this.e)) {
            if (i == this.b) {
                holder.c.setVisibility(0);
                return;
            } else {
                holder.c.setVisibility(8);
                return;
            }
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
