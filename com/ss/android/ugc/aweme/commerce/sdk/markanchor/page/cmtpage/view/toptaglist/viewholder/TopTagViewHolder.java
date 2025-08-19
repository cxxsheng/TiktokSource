package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.toptaglist.viewholder;

import X.C1033360ct9;
import X.C2236808ip;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.uikit.roundedlayout.RoundedLinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AggregatedTerm;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TopTagViewHolder extends RecyclerView.ViewHolder {
    public final RoundedLinearLayout a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final Lazy e;
    public C1033360ct9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopTagViewHolder(View itemView) {
        RoundedLinearLayout roundedLinearLayout;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (itemView instanceof RoundedLinearLayout) {
            roundedLinearLayout = (RoundedLinearLayout) itemView;
        } else {
            roundedLinearLayout = null;
        }
        this.a = roundedLinearLayout;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ufq);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(itemView, 1064));
    }

    public final void h2(final C1033360ct9 data, final int i) {
        Long uiType;
        String text;
        String prefixText;
        Long uiType2;
        Long uiType3;
        Object objCreateFailure;
        Object objCreateFailure2;
        RoundedLinearLayout roundedLinearLayout;
        AggregatedTerm aggregatedTerm;
        String background;
        AggregatedTerm aggregatedTerm2;
        String textColor;
        AggregatedTerm aggregatedTerm3;
        AggregatedTerm aggregatedTerm4;
        String string;
        String string2;
        AggregatedTerm aggregatedTerm5;
        AggregatedTerm aggregatedTerm6;
        AggregatedTerm aggregatedTerm7;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        final boolean z = data.LIZIZ;
        AggregatedTerm aggregatedTerm8 = data.LIZ;
        Object obj = null;
        uiType = null;
        Long uiType4 = null;
        if (aggregatedTerm8 != null) {
            uiType = aggregatedTerm8.getUiType();
        } else {
            uiType = null;
        }
        if (uiType != null && uiType.longValue() == 1) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        TextView textView = this.d;
        C1033360ct9 c1033360ct9 = this.f;
        String str = "";
        if (c1033360ct9 == null || (aggregatedTerm7 = c1033360ct9.LIZ) == null || (text = aggregatedTerm7.getText()) == null) {
            text = "";
        }
        textView.setText(text);
        TextView textView2 = this.c;
        C1033360ct9 c1033360ct92 = this.f;
        if (c1033360ct92 == null || (aggregatedTerm6 = c1033360ct92.LIZ) == null || (prefixText = aggregatedTerm6.getPrefixText()) == null) {
            prefixText = "";
        }
        textView2.setText(prefixText);
        C1033360ct9 c1033360ct93 = this.f;
        if (c1033360ct93 != null && (aggregatedTerm5 = c1033360ct93.LIZ) != null) {
            uiType2 = aggregatedTerm5.getUiType();
        } else {
            uiType2 = null;
        }
        Paint paint = new Paint();
        paint.setTextSize(this.c.getTextSize());
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        if (layoutParams != null) {
            CharSequence text2 = this.c.getText();
            if (text2 == null || (string2 = text2.toString()) == null) {
                string2 = "";
            }
            layoutParams.width = (int) paint.measureText(string2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        }
        paint.setTextSize(this.d.getTextSize());
        if (uiType2 != null && uiType2.longValue() == 1) {
            paint.setTypeface((Typeface) this.e.getValue());
        } else {
            paint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        if (layoutParams2 != null) {
            CharSequence text3 = this.d.getText();
            if (text3 != null && (string = text3.toString()) != null) {
                str = string;
            }
            layoutParams2.width = (int) paint.measureText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
        }
        if (z) {
            C1033360ct9 c1033360ct94 = this.f;
            if (c1033360ct94 != null && (aggregatedTerm4 = c1033360ct94.LIZ) != null) {
                uiType4 = aggregatedTerm4.getUiType();
            }
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060885));
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060885));
            this.c.setTypeface(Typeface.DEFAULT_BOLD);
            if (uiType4 != null && uiType4.longValue() == 1) {
                this.b.setImageResource(R.drawable.__res_0x7f08120d);
                TextView textView3 = this.d;
                Typeface typeface = (Typeface) this.e.getValue();
                if (typeface == null) {
                    typeface = Typeface.DEFAULT;
                }
                textView3.setTypeface(typeface);
            } else {
                this.d.setTypeface(Typeface.DEFAULT_BOLD);
            }
            RoundedLinearLayout roundedLinearLayout2 = this.a;
            if (roundedLinearLayout2 != null) {
                roundedLinearLayout2.setBackgroundResource(R.drawable.__res_0x7f081131);
            }
        } else {
            C1033360ct9 c1033360ct95 = this.f;
            if (c1033360ct95 != null && (aggregatedTerm3 = c1033360ct95.LIZ) != null) {
                uiType3 = aggregatedTerm3.getUiType();
            } else {
                uiType3 = null;
            }
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060891));
            this.c.setTypeface(Typeface.DEFAULT);
            if (uiType3 != null && uiType3.longValue() == 1) {
                this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f06081f));
                RoundedLinearLayout roundedLinearLayout3 = this.a;
                if (roundedLinearLayout3 != null) {
                    roundedLinearLayout3.setBackgroundResource(R.drawable.__res_0x7f081132);
                }
                this.b.setImageResource(R.drawable.__res_0x7f08120e);
                TextView textView4 = this.d;
                Typeface typeface2 = (Typeface) this.e.getValue();
                if (typeface2 == null) {
                    typeface2 = Typeface.DEFAULT;
                }
                textView4.setTypeface(typeface2);
            } else {
                try {
                    C1033360ct9 c1033360ct96 = this.f;
                    if (c1033360ct96 != null && (aggregatedTerm2 = c1033360ct96.LIZ) != null && (textColor = aggregatedTerm2.getTextColor()) != null) {
                        objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor));
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.v.toptaglist.vie.TopTagViewHolder", "updateUnSelectedUI", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Integer num = (Integer) objCreateFailure;
                if (num != null) {
                    this.d.setTextColor(num.intValue());
                }
                this.d.setTypeface(Typeface.DEFAULT_BOLD);
                try {
                    C1033360ct9 c1033360ct97 = this.f;
                    if (c1033360ct97 != null && (aggregatedTerm = c1033360ct97.LIZ) != null && (background = aggregatedTerm.getBackground()) != null) {
                        objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(background));
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.markanchor.pag.cmtpage.v.toptaglist.vie.TopTagViewHolder", "updateUnSelectedUI", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj = objCreateFailure2;
                }
                Integer num2 = (Integer) obj;
                if (num2 != null && (roundedLinearLayout = this.a) != null) {
                    roundedLinearLayout.setBackgroundColor(num2.intValue());
                }
            }
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C2236808ip.LIZ(itemView, new Function1<View, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.toptaglist.viewholder.TopTagViewHolder$bind$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                C1033360ct9 c1033360ct98 = data;
                c1033360ct98.LIZJ.LIZ(c1033360ct98.LIZ, !z, i);
                return Unit.INSTANCE;
            }
        });
    }
}
