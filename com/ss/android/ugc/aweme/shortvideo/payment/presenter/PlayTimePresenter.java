package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.AnonymousClass0960;
import X.C0QY6;
import X.C1389190m94;
import X.C1389270m9C;
import X.C1399990mQU;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentTrailTimeThresholdType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public final class PlayTimePresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;

    public final C1399990mQU LLJJL() {
        return (C1399990mQU) this.b.getValue();
    }

    public final DuxTextView LLJL() {
        return (DuxTextView) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayTimePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayTimePresenter[");
        sb.append(hashCode());
        sb.append(']');
        StringBuilderCache.release(sb);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 685));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 684));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 689));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 688));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 683));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 687));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 686));
        this.h = 1;
    }

    public final void LLJLILLLLZIIL(long j) {
        long jLongValue;
        String strLIZ = C0QY6.LIZ((int) j);
        String strLIZ2 = C0QY6.LIZ((int) ((C1389190m94) this.a.getValue()).f3302t);
        Long value = LLJJL().i.getValue();
        if (value != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        String strLIZ3 = C0QY6.LIZ((int) jLongValue);
        TextView textView = (TextView) this.f.getValue();
        if (textView != null) {
            textView.setText(strLIZ3);
        }
        TextView textView2 = (TextView) this.c.getValue();
        if (textView2 != null) {
            if (!PreviewTimeConfigStyle.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append('/');
                sb.append(strLIZ2);
                strLIZ2 = StringBuilderCache.release(sb);
            }
            textView2.setText(strLIZ2);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (hasBind()) {
            return;
        }
        LLJJL().f.observe(getQContext().lifecycleOwner(), new AnonymousClass0960(new ALambdaS913S0100000_29(this, 520)));
        ((C1389190m94) this.a.getValue()).p.observe(getQContext().lifecycleOwner(), new AnonymousClass0960(new ALambdaS913S0100000_29(this, 521)));
        LLJJL().k.observe(getQContext().lifecycleOwner(), new AnonymousClass0960(new ALambdaS913S0100000_29(this, 522)));
        LLJJL().j.observe(getQContext().lifecycleOwner(), new AnonymousClass0960(new ALambdaS913S0100000_29(this, 523)));
        LLJJL().i.observe(getQContext().lifecycleOwner(), new AnonymousClass0960(new ALambdaS913S0100000_29(this, 524)));
        LLJLILLLLZIIL(0L);
    }

    public final void LLJLIL(long j) {
        long jLongValue;
        boolean z;
        C1389270m9C c1389270m9C;
        String str;
        String str2;
        String strReplace$default;
        String strRelease;
        int iIntValue;
        int left;
        int paddingLeft;
        int width;
        if (!PreviewTimeConfigStyle.LIZ()) {
            return;
        }
        Long value = LLJJL().i.getValue();
        if (value != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        LongRange longRangeZk1 = ((C1389190m94) this.a.getValue()).Zk1();
        long first = longRangeZk1.getFirst();
        if (jLongValue <= longRangeZk1.getLast() && first <= jLongValue) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DuxTextView duxTextViewLLJL = LLJL();
            if (duxTextViewLLJL != null) {
                duxTextViewLLJL.setText(C0QY6.LIZ((int) j));
            }
            DuxTextView duxTextViewLLJL2 = LLJL();
            if (duxTextViewLLJL2 != null) {
                duxTextViewLLJL2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.TextReverse));
            }
            this.h = 1;
        } else {
            if (jLongValue < ((C1389190m94) this.a.getValue()).Zk1().getFirst()) {
                this.h = 2;
                c1389270m9C = ((C1389190m94) this.a.getValue()).v;
                str = "最少%s";
                str2 = "不能低于视频总时长的%s";
            } else {
                this.h = 3;
                c1389270m9C = ((C1389190m94) this.a.getValue()).w;
                str = "最多%s";
                str2 = "不能超过视频总时长的%s";
            }
            if (c1389270m9C == null) {
                DuxTextView duxTextViewLLJL3 = LLJL();
                if (duxTextViewLLJL3 != null) {
                    duxTextViewLLJL3.setText(C0QY6.LIZ((int) j));
                }
            } else {
                int iLIZIZ = c1389270m9C.LIZIZ();
                if (iLIZIZ == PaymentTrailTimeThresholdType.ABSOULTE.getType()) {
                    String strLIZ = C0QY6.LIZ(c1389270m9C.LIZJ() * 1000);
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "formatDuration(...)");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "%s", strLIZ, false, 4, (Object) null);
                } else if (iLIZIZ == PaymentTrailTimeThresholdType.PRECENT.getType()) {
                    if (c1389270m9C.LIZJ() == 50) {
                        strRelease = "一半";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1389270m9C.LIZJ());
                        sb.append('%');
                        strRelease = StringBuilderCache.release(sb);
                    }
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "%s", strRelease, false, 4, (Object) null);
                } else {
                    strReplace$default = "";
                }
                DuxTextView duxTextViewLLJL4 = LLJL();
                if (duxTextViewLLJL4 != null) {
                    duxTextViewLLJL4.setText(strReplace$default);
                }
                DuxTextView duxTextViewLLJL5 = LLJL();
                if (duxTextViewLLJL5 != null) {
                    duxTextViewLLJL5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060156));
                }
            }
        }
        Integer value2 = LLJJL().p.getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        DuxTextView duxTextViewLLJL6 = LLJL();
        if (duxTextViewLLJL6 != null) {
            View view = (View) this.g.getValue();
            if (view != null) {
                left = view.getLeft();
            } else {
                left = 0;
            }
            View view2 = (View) this.g.getValue();
            if (view2 != null) {
                paddingLeft = view2.getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            int measuredWidth = (iIntValue + (left + paddingLeft)) - (duxTextViewLLJL6.getMeasuredWidth() / 2);
            View view3 = (View) this.e.getValue();
            if (view3 != null) {
                width = view3.getWidth();
            } else {
                width = 0;
            }
            LayoutParamExtensionsKt.setLayoutMarginLeft(duxTextViewLLJL6, RangesKt___RangesKt.coerceIn(measuredWidth, 0, width - duxTextViewLLJL6.getMeasuredWidth()));
        }
        if (!LLJJL().l && this.h == 1) {
            DuxTextView duxTextViewLLJL7 = LLJL();
            if (duxTextViewLLJL7 != null) {
                UtilityKotlinExtentionsKt.setVisibilityGone(duxTextViewLLJL7);
                return;
            }
            return;
        }
        DuxTextView duxTextViewLLJL8 = LLJL();
        if (duxTextViewLLJL8 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.setVisibilityVisible(duxTextViewLLJL8);
    }
}
