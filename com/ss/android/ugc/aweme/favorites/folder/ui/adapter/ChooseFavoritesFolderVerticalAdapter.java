package com.ss.android.ugc.aweme.favorites.folder.ui.adapter;

import X.AbstractC19259810Gj;
import X.C10GZ;
import X.C19260110Gm;
import X.C19260210Gn;
import X.C19270310Kk;
import X.C2191008bR;
import Y.ACListenerS1S0301000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ChooseFavoritesFolderVerticalAdapter extends AbstractC19259810Gj<FavoritesFolderInfo, RecyclerView.ViewHolder> {
    public final Context f;
    public final Function2<FavoritesFolderInfo, Integer, Unit> g;
    public final Lazy h;
    public final Lazy i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.f), R.layout.__res_0x7f0d3309, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a.size();
        return new C19260110Gm(this.f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        int dp;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C19260110Gm) {
            C19260110Gm c19260110Gm = (C19260110Gm) holder;
            FavoritesFolderInfo info = (FavoritesFolderInfo) this.a.get(i);
            Function2<FavoritesFolderInfo, Integer, Unit> listener = this.g;
            c19260110Gm.getClass();
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(listener, "listener");
            SmartImageView smartImageView3 = c19260110Gm.g;
            if (smartImageView3 != null) {
                smartImageView3.setVisibility(8);
            }
            DuxTextView duxTextView = c19260110Gm.f;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            TextView textView = c19260110Gm.c;
            if (textView != null) {
                textView.setText(info.getName());
            }
            TextView textView2 = c19260110Gm.d;
            if (textView2 != null) {
                if (!info.isPrivate()) {
                    String string = c19260110Gm.a.getContext().getString(R.string.__res_0x7f116e23);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    str = string;
                } else {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c19260110Gm.a.getContext().getString(R.string.__res_0x7f116dd6));
                    C10GZ c10gzLJIILJJIL = C19270310Kk.LIZIZ.LJIILJJIL();
                    Context context = c19260110Gm.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Drawable drawableLIZIZ = c10gzLJIILJJIL.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823"), context);
                    str = spannableStringBuilder;
                    if (drawableLIZIZ != null) {
                        if (ProfileCollectLargeFontModeExp.LIZ()) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            dp = ProfileLargeFontModeUtil.LJIIZILJ(12);
                        } else {
                            dp = DimensUtilKt.getDp(12);
                        }
                        drawableLIZIZ.setBounds(0, 0, dp, dp);
                        C2191008bR c2191008bR = new C2191008bR(drawableLIZIZ, 1);
                        c2191008bR.a = DimensUtilKt.getDp(2);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(c2191008bR, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
                        str = spannableStringBuilder;
                    }
                }
                textView2.setText(str);
            }
            SmartImageView smartImageView4 = c19260110Gm.b;
            if (smartImageView4 != null) {
                smartImageView4.setCircleOptions(c19260110Gm.h);
            }
            String strSimpleCoverUrl = info.simpleCoverUrl();
            if (strSimpleCoverUrl != null && (smartImageView2 = c19260110Gm.b) != null) {
                smartImageView2.display(new LightenImageRequestBuilder(strSimpleCoverUrl).LIZ());
            }
            View view = c19260110Gm.a;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS1S0301000_2(i, listener, view, info, 4));
            if (info.isFake() && (smartImageView = c19260110Gm.b) != null) {
                smartImageView.setImageResource(R.drawable.__res_0x7f084f6c);
            }
            if (ProfileCollectLargeFontModeExp.LIZ()) {
                TextView textView3 = c19260110Gm.c;
                if (textView3 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(16));
                }
                TextView textView4 = c19260110Gm.d;
                if (textView4 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView4.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
                }
            }
        } else if (holder instanceof C19260210Gn) {
            FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) this.a.get(i);
            holder.getClass();
            Drawable drawable = ContextCompat.getDrawable(this.f, R.drawable.__res_0x7f0857c8);
            if (drawable != null) {
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.BGInputReverse));
            }
            favoritesFolderInfo.simpleCoverUrl();
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS1S0301000_2(i, this, itemView, favoritesFolderInfo, 3));
            favoritesFolderInfo.isFake();
            favoritesFolderInfo.isPrivate();
            super.onBindViewHolder(holder, i);
        }
        super.onBindViewHolder(holder, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChooseFavoritesFolderVerticalAdapter(Context context, List<FavoritesFolderInfo> list, Function2<? super FavoritesFolderInfo, ? super Integer, Unit> listener) {
        super(list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = context;
        this.g = listener;
        this.h = FavoritesExternalKt.LIZLLL(new ALambdaS869S0100000_38(this, 207));
        this.i = FavoritesExternalKt.LIZLLL(new ALambdaS869S0100000_38(this, 208));
    }
}
