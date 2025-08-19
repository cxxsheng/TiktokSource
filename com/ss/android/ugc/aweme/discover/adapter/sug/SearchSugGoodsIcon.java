package com.ss.android.ugc.aweme.discover.adapter.sug;

import X.AbstractC1164970gJQ;
import X.C0Z8X;
import X.C1199890hDk;
import X.InterfaceC1164900gJJ;
import Y.ACListenerS8S1201000_26;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.EntryType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchSugGoodsIcon extends AbstractC1164970gJQ {
    public final View LIZLLL;
    public final View LJ;
    public final InterfaceC1164900gJJ LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.AbstractC1164970gJQ
    public final void LIZ() {
    }

    public final ImageView LJ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final TextView LJFF() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // X.AbstractC1164970gJQ
    public final boolean LIZIZ(SearchSugEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (super.LIZIZ(entity) && SugGoodsKt.LIZIZ(entity)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSugGoodsIcon(View goodsView, View sugCompletion, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        super(goodsView);
        Intrinsics.checkNotNullParameter(goodsView, "goodsView");
        Intrinsics.checkNotNullParameter(sugCompletion, "sugCompletion");
        this.LIZLLL = goodsView;
        this.LJ = sugCompletion;
        this.LJFF = interfaceC1164900gJJ;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 54));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 53));
    }

    @Override // X.AbstractC1164970gJQ
    public final void LIZJ(int i, SearchSugEntity entity, String str) {
        Integer type;
        int i2;
        int i3;
        int i4;
        EntryType entryType;
        EntryType entryType2;
        String entryContent;
        EntryType entryType3;
        EntryType entryType4;
        String entryContent2;
        EntryType entryType5;
        Intrinsics.checkNotNullParameter(entity, "entity");
        LIZLLL(entity);
        if (this.LJ.getVisibility() != 4) {
            ViewExtensionsKt.LJII(this.LJ);
        }
        SugExtraInfo sugExtraInfoLJ = entity.LJ();
        String entryContent3 = null;
        if (sugExtraInfoLJ != null && (entryType5 = sugExtraInfoLJ.getEntryType()) != null) {
            type = entryType5.getType();
        } else {
            type = null;
        }
        String str2 = "";
        if (type != null) {
            if (type.intValue() == 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
                this.LIZLLL.setClickable(false);
                this.LIZLLL.setBackgroundColor(0);
                this.LIZLLL.setPadding(0, 0, 0, 0);
                LJFF().setTextSize(14.0f);
                TextView textViewLJFF = LJFF();
                SugExtraInfo sugExtraInfoLJ2 = entity.LJ();
                if (sugExtraInfoLJ2 != null && (entryType4 = sugExtraInfoLJ2.getEntryType()) != null && (entryContent2 = entryType4.getEntryContent()) != null) {
                    str2 = entryContent2;
                }
                textViewLJFF.setText(str2);
                ImageView imageViewLJ = LJ();
                ViewGroup.LayoutParams layoutParams = LJ().getLayoutParams();
                float f = 20;
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLJ, layoutParams);
                TextView textViewLJFF2 = LJFF();
                String string = LJFF().getContext().getString(R.string.__res_0x7f1177d4);
                SugExtraInfo sugExtraInfoLJ3 = entity.LJ();
                if (sugExtraInfoLJ3 != null && (entryType3 = sugExtraInfoLJ3.getEntryType()) != null) {
                    entryContent3 = entryType3.getEntryContent();
                }
                C1199890hDk.LIZJ(textViewLJFF2, string, entryContent3);
            } else if (type.intValue() == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, new ACListenerS8S1201000_26(i, this, entity, str, 1));
                this.LIZLLL.setClickable(true);
                View view = this.LIZLLL;
                if (!C0Z8X.LIZ(view.getContext())) {
                    i4 = R.drawable.__res_0x7f0856d5;
                } else {
                    i4 = R.drawable.__res_0x7f0856d6;
                }
                view.setBackgroundResource(i4);
                float f2 = 4;
                this.LIZLLL.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                LJFF().setTextSize(12.0f);
                TextView textViewLJFF3 = LJFF();
                SugExtraInfo sugExtraInfoLJ4 = entity.LJ();
                if (sugExtraInfoLJ4 != null && (entryType2 = sugExtraInfoLJ4.getEntryType()) != null && (entryContent = entryType2.getEntryContent()) != null) {
                    str2 = entryContent;
                }
                textViewLJFF3.setText(str2);
                ImageView imageViewLJ2 = LJ();
                ViewGroup.LayoutParams layoutParams2 = LJ().getLayoutParams();
                float f3 = 16;
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLJ2, layoutParams2);
                TextView textViewLJFF4 = LJFF();
                String string2 = LJFF().getContext().getString(R.string.__res_0x7f1177d4);
                SugExtraInfo sugExtraInfoLJ5 = entity.LJ();
                if (sugExtraInfoLJ5 != null && (entryType = sugExtraInfoLJ5.getEntryType()) != null) {
                    entryContent3 = entryType.getEntryContent();
                }
                C1199890hDk.LIZJ(textViewLJFF4, string2, entryContent3);
            }
        }
        TextView textViewLJFF5 = LJFF();
        Context context = LJFF().getContext();
        if (!C0Z8X.LIZ(this.LIZLLL.getContext())) {
            i2 = R.color.__res_0x7f0617cc;
        } else {
            i2 = R.color.__res_0x7f0617cb;
        }
        textViewLJFF5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        ImageView imageViewLJ3 = LJ();
        if (!C0Z8X.LIZ(this.LIZLLL.getContext())) {
            i3 = R.drawable.__res_0x7f0856d1;
        } else {
            i3 = R.drawable.__res_0x7f0856d0;
        }
        imageViewLJ3.setImageResource(i3);
    }
}
