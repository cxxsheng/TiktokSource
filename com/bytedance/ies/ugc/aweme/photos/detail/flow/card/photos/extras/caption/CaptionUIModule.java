package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption;

import X.AbstractC1067940dmv;
import X.C1071580dsn;
import X.C1071610dsq;
import X.C1072320dtz;
import X.InterfaceC1071520dsh;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.ab.AlbumDetailFontSizeChangeAB;
import com.bytedance.ies.ugc.aweme.category.component.common.MCastResIdUIModule;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class CaptionUIModule extends MCastResIdUIModule<C1071610dsq> implements InterfaceC1071520dsh {
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27e3;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CaptionUIModule";
    }

    public CaptionUIModule() {
        super(0);
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return PhotosExtrasItem.CAPTION.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new DurationPresenter());
        qGroupPresenter.add(new AbstractC1067940dmv() { // from class: X.0dmx
            @Override // X.AbstractC1077990e38
            public final void LJJIIJZLJL() {
                LJJJJJL(C811920VmN.LIZLLL(LJJJI()));
            }

            @Override // X.AbstractC1067940dmv, X.AbstractC1077990e38
            public final void LJJIIZ() {
                MentionTextView mentionTextView = (MentionTextView) LJJII(R.id.tv_title);
                Intrinsics.checkNotNullParameter(mentionTextView, "<set-?>");
                this.i = mentionTextView;
                super.LJJIIZ();
            }

            @Override // X.AbstractC1067940dmv
            public final List<TextExtraStruct> LJJJJI() {
                List<TextExtraStruct> textExtra = LJJJI().getTextExtra();
                if (textExtra != null && !textExtra.isEmpty()) {
                    ArrayList arrayList = new ArrayList(textExtra.size());
                    for (TextExtraStruct textExtraStruct : textExtra) {
                        if (textExtraStruct.getType() == 5) {
                            TextExtraStruct textExtraStructM943clone = textExtraStruct.m943clone();
                            Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                            textExtraStructM943clone.setCustomSpan(null);
                            arrayList.add(textExtraStructM943clone);
                        }
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        qGroupPresenter.add(new DescTextPresenter());
        qGroupPresenter.add(new TextReadFinishPresenter());
        return qGroupPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.MCastResIdUIModule
    public final int LJIJ(QModel qModel) {
        C1071580dsn c1071580dsn = (C1071580dsn) qModel;
        if (c1071580dsn == null) {
            return 0;
        }
        String desc = ((C1072320dtz) c1071580dsn.d).LIZ.getDesc();
        if (desc != null && !StringsKt__StringsKt.isBlank(desc)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        MentionTextView mentionTextView;
        MentionTextView mentionTextView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        Context context = view.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIIZ(textView, Integer.valueOf(LargeFontStyleHelper.Attr.LJIIJJI(context)));
            if (AlbumDetailFontSizeChangeAB.LIZ()) {
                Intrinsics.checkNotNullParameter(context, "<this>");
                Lazy lazy = LargeFontStyleHelper.LIZ;
                Integer lineHeight = Integer.valueOf(((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue());
                Intrinsics.checkNotNullParameter(lineHeight, "lineHeight");
                TextViewCompat.setLineHeight(textView, lineHeight.intValue());
            } else {
                Intrinsics.checkNotNullParameter(context, "<this>");
                Lazy lazy2 = LargeFontStyleHelper.LIZ;
                textView.setLineSpacing(((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, (float) 5.95d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 8.4d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue(), 1.0f);
            }
            if ((textView instanceof MentionTextView) && (mentionTextView2 = (MentionTextView) textView) != null) {
                mentionTextView2.setSpanSize(textView.getTextSize());
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (textView2 != null) {
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIIZ(textView2, Integer.valueOf(LargeFontStyleHelper.Attr.LJIIJ(context)));
            if (AlbumDetailFontSizeChangeAB.LIZ()) {
                Intrinsics.checkNotNullParameter(context, "<this>");
                Lazy lazy3 = LargeFontStyleHelper.LIZ;
                float f = 26;
                Integer lineHeight2 = Integer.valueOf(((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue());
                Intrinsics.checkNotNullParameter(lineHeight2, "lineHeight");
                TextViewCompat.setLineHeight(textView2, lineHeight2.intValue());
            } else {
                Intrinsics.checkNotNullParameter(context, "<this>");
                Lazy lazy4 = LargeFontStyleHelper.LIZ;
                textView2.setLineSpacing(((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, (float) 5.25d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 5.95d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue(), 1.0f);
            }
            if ((textView2 instanceof MentionTextView) && (mentionTextView = (MentionTextView) textView2) != null) {
                mentionTextView.setSpanSize(textView2.getTextSize());
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3an_res_0x7f0abe73);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (textView3 != null) {
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIIZ(textView3, Integer.valueOf(LargeFontStyleHelper.Attr.LJIIJ(context)));
        }
    }
}
