package com.ss.android.ugc.aweme.header;

import X.C1038500d1R;
import X.C792870Uwk;
import X.C798550VEc;
import X.C847820X7p;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class VideoAbstractCommentHeaderView extends AbsCommentHeaderView {
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d0480;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.NONE;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        if (!LJIIL()) {
            return;
        }
        if (C798550VEc.LIZ(LIZLLL())) {
            LJIJJ(0);
            ((View) this.k.getValue()).getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ((TextView) this.j.getValue()).setTextSize(1, C1038500d1R.LIZIZ(17.0f));
            ((TextView) this.j.getValue()).setTypeface(((TextView) this.j.getValue()).getTypeface(), 1);
            String string = this.a.getResources().getString(R.string.__res_0x7f110aa5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ((TextView) this.j.getValue()).setText(string);
            return;
        }
        TextView textView = (TextView) this.j.getValue();
        LJIJJ(0);
        textView.setTextSize(1, C1038500d1R.LIZIZ(17.0f));
        VideoAbstract videoAbstract = LIZLLL().videoAbstract;
        if (videoAbstract == null) {
            return;
        }
        String strLIZ = C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstract.getJumpTime()), false);
        String string2 = this.a.getResources().getString(R.string.__res_0x7f110aab, strLIZ);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f0601f2);
        if (this.a instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LJJIJIL((FragmentActivity) this.a)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = C847820X7p.LIZJ(R.color.__res_0x7f0601f2, this.a);
            } else if (CommentServiceImpl.LLLL().LJJII((FragmentActivity) this.a)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.a).getResources(), R.color.__res_0x7f0601f2);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.a).getResources(), R.color.__res_0x7f0601f4);
            }
            intRef.element = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0dVV
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                C1057130dVU.LIZIZ = 101;
                InterfaceC1057970dWq interfaceC1057970dWq = this.a.c;
                if (interfaceC1057970dWq != null) {
                    interfaceC1057970dWq.LIZ();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(intRef.element);
                ds.setUnderlineText(false);
            }
        }, 3, strLIZ.length() + 3, 33);
        textView.setHighlightColor(0);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAbstractCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 575));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 576));
    }
}
