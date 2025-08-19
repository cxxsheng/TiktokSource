package com.ss.android.ugc.aweme.feed.chapter;

import X.AbstractC21590819Ux;
import X.C05GK;
import X.C19UD;
import X.C19UR;
import X.C19UV;
import X.C19V5;
import X.C21590619Uv;
import X.C21620319cc;
import X.C901003Xh;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ChapterAbstractViewHolder extends AbstractC21590819Ux<C19UV> {
    public int e;
    public final TextView f;
    public final Function1<View, Unit> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterAbstractViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = 5;
        this.g = new ALambdaS928S0100000_44(this, 101);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1lg_res_0x7f0ab38d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = textView;
        if (!j2() && C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_130) {
            textView.setTextSize(1, 20.0f);
        }
    }

    public final void o2(C19UV c19uv) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c19uv.LIZJ);
        spannableStringBuilder.append((CharSequence) " 收起");
        Context context = this.itemView.getContext();
        if (j2()) {
            i = R.color.__res_0x7f060757;
        } else {
            i = R.color.__res_0x7f060198;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)), spannableStringBuilder.length() - 2, spannableStringBuilder.length(), 33);
        this.f.setText(spannableStringBuilder);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this.g, 496));
    }

    @Override // X.AbstractC21590819Ux
    public final void h2(C19UR c19ur, C21590619Uv c21590619Uv, int i, C05GK c05gk, boolean z) {
        Aweme aweme;
        float fLIZ;
        C19UV chapterItemBean = (C19UV) c19ur;
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        super.h2(chapterItemBean, c21590619Uv, i, c05gk, z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4nn_res_0x7f0ac6ce);
        C19UD c19ud = C19UD.LIZ;
        T t2 = this.b;
        if (t2 != 0) {
            aweme = t2.LIZ;
        } else {
            aweme = null;
        }
        c19ud.getClass();
        if (C19UD.LJIIIZ(aweme)) {
            this.e = 3;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            this.f.setLineSpacing(C901003Xh.LIZ(2.0f), 1.0f);
            ViewExKt.LIZJ((int) C901003Xh.LIZ(0.0f), this.f);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (j2()) {
                fLIZ = C901003Xh.LIZ(10.0f);
            } else {
                fLIZ = C901003Xh.LIZ(12.0f);
            }
            ViewExKt.LIZ((int) fLIZ, itemView);
        } else {
            this.e = 5;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            this.f.setLineSpacing(0.0f, 1.0f);
            ViewExKt.LIZJ((int) C901003Xh.LIZ(12.0f), this.f);
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ViewExKt.LIZ((int) C901003Xh.LIZ(0.0f), itemView2);
        }
        if (chapterItemBean.LIZLLL) {
            o2(chapterItemBean);
        } else {
            this.f.setText(chapterItemBean.LIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.f.getViewTreeObserver(), new C19V5(this, chapterItemBean));
        }
    }
}
