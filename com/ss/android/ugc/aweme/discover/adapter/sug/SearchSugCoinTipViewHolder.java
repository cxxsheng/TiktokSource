package com.ss.android.ugc.aweme.discover.adapter.sug;

import X.AnonymousClass0852;
import X.C08X0;
import X.C0ZDI;
import X.C1104540ejx;
import X.C1162890gG4;
import X.C1163720gHP;
import X.C1163810gHY;
import X.C1164440gIZ;
import X.C1166350gLe;
import X.C1166630gM6;
import X.C1166650gM8;
import X.C1214150hak;
import X.C1IUN;
import X.C21620319cc;
import X.C552300Leb;
import X.C850710XIs;
import X.C864730XpM;
import X.InterfaceC1165160gJj;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.model.SearchGoldFinishLinkInfo;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchCoinTaskTooltipOptExperiment;
import com.ss.android.ugc.aweme.search.mob.goldcoin.CoinTaskBoardShowEvent;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchSugCoinTipViewHolder extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int h = 0;
    public final SearchIntermediateViewModel a;
    public final Function0<Unit> b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final int f;
    public final Lazy g;

    public final void h2() {
        C552300Leb.LIZLLL(this.itemView, 0);
        C1214150hak.LJFF(this.itemView, 0);
        C1214150hak.LJIIIIZZ(this.itemView, 0);
        this.itemView.setVisibility(8);
    }

    public final void i2(int i) {
        C1166350gLe c1166350gLeLJIILJJIL;
        boolean z;
        SpannableString spannableString;
        List list;
        String str;
        int length;
        int length2;
        C1166630gM6 searchTaskModel = C1IUN.LIZJ.LLLLZI().getSearchTaskModel();
        if (searchTaskModel != null && (c1166350gLeLJIILJJIL = searchTaskModel.LJIILJJIL()) != null && searchTaskModel.LJIIIIZZ() > 0 && C1166650gM8.f) {
            if (c1166350gLeLJIILJJIL.LIZ() == 1) {
                h2();
                return;
            }
            int length3 = 0;
            if (((Boolean) SearchCoinTaskTooltipOptExperiment.LIZ.getValue()).booleanValue()) {
                C864730XpM.LJI(this.itemView, (int) C850710XIs.LIZIZ(8), 0, 0);
                this.itemView.setVisibility(0);
                C552300Leb.LIZLLL(this.itemView, this.f);
                this.e.setPadding((int) C850710XIs.LIZIZ(16), 0, 0, 0);
                C864730XpM.LJIIIZ((int) C850710XIs.LIZIZ(16), this.d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS63S0100000_26(searchTaskModel, 4));
            } else {
                C1214150hak.LJFF(this.itemView, (int) C850710XIs.LIZIZ(8));
                C1214150hak.LJIIIIZZ(this.itemView, (int) C850710XIs.LIZIZ(8));
                this.itemView.setVisibility(0);
                C552300Leb.LIZLLL(this.itemView, (int) C850710XIs.LIZIZ(48));
            }
            List<String> list2 = C1164440gIZ.LIZ;
            SearchGoldFinishLinkInfo searchGoldFinishLinkInfoLJFF = searchTaskModel.LJFF();
            if (searchGoldFinishLinkInfoLJFF != null && StringExtKt.isNotNullOrEmpty(searchGoldFinishLinkInfoLJFF.getCurrentGoldTaskType()) && StringExtKt.isNotNullOrEmpty(searchGoldFinishLinkInfoLJFF.getSearchQuery())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1166350gLeLJIILJJIL.LIZLLL());
                sb.append(' ');
                sb.append(c1166350gLeLJIILJJIL.LIZIZ());
                spannableString = new SpannableString(StringBuilderCache.release(sb));
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(0);
                Rect rect = new Rect();
                rect.top = 0;
                rect.left = 0;
                rect.bottom = 0;
                rect.right = (int) C850710XIs.LIZIZ(4);
                shapeDrawable.setBounds(rect);
                String strLIZLLL = c1166350gLeLJIILJJIL.LIZLLL();
                if (strLIZLLL != null) {
                    length2 = strLIZLLL.length();
                } else {
                    length2 = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(shapeDrawable), length2, length2 + 1, 33);
            } else {
                if (C1104540ejx.LIZ()) {
                    SearchNewGoldTaskViewModel searchNewGoldTaskViewModel = (SearchNewGoldTaskViewModel) this.g.getValue();
                    if (searchNewGoldTaskViewModel != null && (list = (List) searchNewGoldTaskViewModel.f10319t.getValue()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && str.length() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c1166350gLeLJIILJJIL.LIZLLL());
                        sb2.append(str);
                        spannableString = new SpannableString(new SpannableString(StringBuilderCache.release(sb2)));
                        StyleSpan styleSpan = new StyleSpan(0);
                        String strLIZLLL2 = c1166350gLeLJIILJJIL.LIZLLL();
                        if (strLIZLLL2 != null) {
                            length = strLIZLLL2.length();
                        } else {
                            length = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, styleSpan, 0, length, 33);
                        this.c.setText(spannableString);
                        this.d.setText(c1166350gLeLJIILJJIL.LIZJ());
                        if (this.itemView.getVisibility() != 0 && i == 8) {
                            CoinTaskBoardShowEvent coinTaskBoardShowEvent = new CoinTaskBoardShowEvent();
                            coinTaskBoardShowEvent.LJJI("show_position", "sug");
                            coinTaskBoardShowEvent.LJJI("finish_task_num", String.valueOf(searchTaskModel.LJIIZILJ() - searchTaskModel.LJIIIIZZ()));
                            coinTaskBoardShowEvent.LJJI("total_task_num", String.valueOf(searchTaskModel.LJIIZILJ()));
                            coinTaskBoardShowEvent.LJJI("task_type", C1164440gIZ.LIZ(searchTaskModel));
                            Map<String, C0ZDI> map = C1163810gHY.LIZ;
                            C1162890gG4.LIZ(this.itemView.getContext(), coinTaskBoardShowEvent);
                            coinTaskBoardShowEvent.post();
                            return;
                        }
                        return;
                    }
                    h2();
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c1166350gLeLJIILJJIL.LIZLLL());
                sb3.append(c1166350gLeLJIILJJIL.LIZIZ());
                spannableString = new SpannableString(StringBuilderCache.release(sb3));
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.d.getCurrentTextColor());
            String strLIZLLL3 = c1166350gLeLJIILJJIL.LIZLLL();
            if (strLIZLLL3 != null) {
                length3 = strLIZLLL3.length();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, length3, spannableString.length(), 33);
            this.c.setText(spannableString);
            this.d.setText(c1166350gLeLJIILJJIL.LIZJ());
            if (this.itemView.getVisibility() != 0) {
                return;
            } else {
                return;
            }
        }
        h2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSugCoinTipViewHolder(View itemView, SearchIntermediateViewModel intermediateViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(intermediateViewModel, "intermediateViewModel");
        this.a = intermediateViewModel;
        this.b = new ALambdaS551S0200000_26(itemView, this, 2);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d4m);
        this.c = textView;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_s);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d4l);
        this.d = textView2;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d4k);
        this.f = (int) C850710XIs.LIZIZ(37);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(itemView, 65));
        if (imageView != null) {
            imageView.setImageResource(ISearchGoldService.Companion.getGoldCoinIconId());
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06001d));
        if (!((Boolean) SearchCoinTaskTooltipOptExperiment.LIZ.getValue()).booleanValue()) {
            gradientDrawable.setCornerRadius(C850710XIs.LIZIZ(8));
        }
        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06001d));
        itemView.setBackground(gradientDrawable);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C1163720gHP.LIZIZ(context)) {
            int i = C08X0.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (C1104540ejx.LIZ()) {
                        if (textView != null) {
                            AnonymousClass0852.LIZIZ(textView, 14, FeedFontMode.SCALE_130.getValue());
                        }
                        if (textView2 != null) {
                            AnonymousClass0852.LIZIZ(textView2, 14, FeedFontMode.SCALE_130.getValue());
                        }
                        if (imageView != null) {
                            AnonymousClass0852.LIZ(FeedFontMode.SCALE_115.getValue(), imageView);
                            return;
                        }
                        return;
                    }
                    if (textView != null) {
                        AnonymousClass0852.LIZIZ(textView, 14, FeedFontMode.SCALE_130.getValue());
                    }
                    if (textView2 != null) {
                        AnonymousClass0852.LIZIZ(textView2, 14, FeedFontMode.SCALE_100.getValue());
                    }
                    if (imageView == null) {
                        return;
                    }
                    AnonymousClass0852.LIZ(FeedFontMode.SCALE_115.getValue(), imageView);
                    return;
                }
                return;
            }
            if (C1104540ejx.LIZ()) {
                if (textView != null) {
                    AnonymousClass0852.LIZIZ(textView, 14, FeedFontMode.SCALE_115.getValue());
                }
                if (textView2 != null) {
                    AnonymousClass0852.LIZIZ(textView2, 14, FeedFontMode.SCALE_115.getValue());
                }
                if (imageView == null) {
                    return;
                }
                AnonymousClass0852.LIZ(FeedFontMode.SCALE_100.getValue(), imageView);
                return;
            }
            if (textView != null) {
                AnonymousClass0852.LIZIZ(textView, 14, FeedFontMode.SCALE_115.getValue());
            }
            if (textView2 == null) {
                return;
            }
            AnonymousClass0852.LIZIZ(textView2, 14, FeedFontMode.SCALE_100.getValue());
        }
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(int i, SearchSugEntity searchSugEntity, String str, String str2) {
        i2(8);
        this.a.Kl1(new WeakReference<>(this.b));
    }
}
