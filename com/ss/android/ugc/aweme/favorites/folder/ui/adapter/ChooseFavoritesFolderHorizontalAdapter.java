package com.ss.android.ugc.aweme.favorites.folder.ui.adapter;

import X.AbstractC19259810Gj;
import X.C12ZW;
import X.C19260310Go;
import Y.ACListenerS1S0301000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class ChooseFavoritesFolderHorizontalAdapter extends AbstractC19259810Gj<FavoritesFolderInfo, C19260310Go> {
    public final Context f;
    public final Function2<FavoritesFolderInfo, Integer, Unit> g;
    public final Lazy h;
    public final Lazy i;
    public View j;

    @Override // X.AbstractC19259810Gj
    public final void LLLLIL(List<? extends FavoritesFolderInfo> remoteData, boolean z) {
        View view;
        Intrinsics.checkNotNullParameter(remoteData, "remoteData");
        if (!z && (view = this.j) != null) {
            LayoutParamExtensionsKt.LJFF(view, 0);
        }
        super.LLLLIL(remoteData, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.f), R.layout.__res_0x7f0d3307, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C19260310Go(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SmartImageView smartImageView;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        C19260310Go holder = (C19260310Go) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i == 0) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LayoutParamExtensionsKt.setLayoutMarginLeft(itemView, ((Number) this.i.getValue()).intValue());
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ViewGroup.LayoutParams layoutParams = itemView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams2.rightMargin != 0) {
                View itemView3 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                LayoutParamExtensionsKt.LJFF(itemView3, 0);
            }
        } else if (i == getItemCount() - 1) {
            View itemView4 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
            LayoutParamExtensionsKt.LJFF(itemView4, ((Number) this.i.getValue()).intValue());
            View itemView5 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
            if (LayoutParamExtensionsKt.getLayoutMarginLeft(itemView5) != 0) {
                View itemView6 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView6, "itemView");
                LayoutParamExtensionsKt.setLayoutMarginLeft(itemView6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            this.j = holder.itemView;
        } else {
            View itemView7 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView7, "itemView");
            ViewGroup.LayoutParams layoutParams2 = itemView7.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null && marginLayoutParams.rightMargin != 0) {
                View itemView8 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView8, "itemView");
                LayoutParamExtensionsKt.LJFF(itemView8, 0);
            }
            View itemView9 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView9, "itemView");
            if (LayoutParamExtensionsKt.getLayoutMarginLeft(itemView9) != 0) {
                View itemView10 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView10, "itemView");
                LayoutParamExtensionsKt.setLayoutMarginLeft(itemView10, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) this.a.get(i);
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(favoritesFolderInfo.getName());
        }
        SmartImageView smartImageView2 = holder.a;
        if (smartImageView2 != null) {
            smartImageView2.setCircleOptions((CircleOptions) this.h.getValue());
        }
        View view = holder.c;
        if (view != null) {
            view.setBackground(C12ZW.LIZJ(this.f, R.drawable.__res_0x7f0857c8));
        }
        String strSimpleCoverUrl = favoritesFolderInfo.simpleCoverUrl();
        if (strSimpleCoverUrl != null && (smartImageView = holder.a) != null) {
            smartImageView.display(new LightenImageRequestBuilder(strSimpleCoverUrl).LIZ());
        }
        View itemView11 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView11, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView11, new ACListenerS1S0301000_2(i, this, itemView11, favoritesFolderInfo, 2));
        super.onBindViewHolder(holder, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChooseFavoritesFolderHorizontalAdapter(Context context, List<FavoritesFolderInfo> list, Function2<? super FavoritesFolderInfo, ? super Integer, Unit> listener) {
        super(list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = context;
        this.g = listener;
        this.h = FavoritesExternalKt.LIZLLL(new ALambdaS833S0100000_2(this, 225));
        this.i = FavoritesExternalKt.LIZLLL(AFLambdaS297S0000000_1.get$arr$(269));
    }
}
