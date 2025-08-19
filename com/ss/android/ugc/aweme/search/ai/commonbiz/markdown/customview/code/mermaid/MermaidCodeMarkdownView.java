package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid;

import X.AbstractC851770XMu;
import X.C1IMN;
import X.ViewTreeObserverOnGlobalLayoutListenerC1098604Bh;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.switchbtn.CommonSwitchTextButton;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultShowEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes14.dex */
public final class MermaidCodeMarkdownView extends AbstractC851770XMu {
    public static final int LJIILL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIILLIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 49, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public InnerScrollView LJFF;
    public CommonSwitchTextButton LJI;
    public SmartImageView LJII;
    public View LJIIIIZZ;
    public final MermaidImagePresenter LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;

    public final int LIZ() {
        return ((Number) this.LJIIJJI.getValue()).intValue();
    }

    public final void LIZLLL() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new MermaidCodeMarkdownView$nodeEnd$1(this, null), 3, null);
    }

    public final void LIZJ(String str) {
        SearchResultShowEvent searchResultShowEvent = new SearchResultShowEvent();
        searchResultShowEvent.LJJI("entity_type", "chart_code_block");
        searchResultShowEvent.LJJ((Map) this.LJIILIIL.getValue(), false);
        searchResultShowEvent.LJJIIZ((Map) this.LJIILJJIL.getValue());
        if (str != null) {
            searchResultShowEvent.LJJI("button_type", str);
        }
        searchResultShowEvent.post();
    }

    public final void LIZIZ(Integer num, String str) {
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL(str);
        searchResultClickEvent.LJJI("entity_type", "chart_code_block");
        searchResultClickEvent.LJJ((Map) this.LJIILIIL.getValue(), false);
        searchResultClickEvent.LJJIIZ((Map) this.LJIILJJIL.getValue());
        if (num != null) {
            searchResultClickEvent.LJJI("generate_type", num.toString());
        }
        searchResultClickEvent.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MermaidCodeMarkdownView(Context context, FrameLayout parentView, IMarkdownTextView markdownTextview, final Map<String, ? extends Object> map, C1IMN c1imn) {
        super(context, parentView, markdownTextview, map, c1imn);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(markdownTextview, "markdownTextview");
        this.LJIIIZ = new MermaidImagePresenter();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 383));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(parentView, this, 83));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS574S0200000_49(c1imn, context, 21));
        this.LJIIL = lazy;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, ? extends Object>>() { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidCodeMarkdownView$logData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                Object obj;
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    obj = map2.get("log_data");
                } else {
                    obj = null;
                }
                if (!(obj instanceof Map)) {
                    return null;
                }
                return (Map) obj;
            }
        });
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(map, (Map<String, String>) 639));
        parentView.setPadding(0, LJIILL, 0, 0);
        TextView textViewAsTextView = markdownTextview.asTextView();
        textViewAsTextView.setPaddingRelative(textViewAsTextView.getPaddingStart(), 0, textViewAsTextView.getPaddingEnd(), textViewAsTextView.getPaddingBottom());
        textViewAsTextView.setBackground((Drawable) lazy.getValue());
        new ViewTreeObserverOnGlobalLayoutListenerC1098604Bh(parentView, new ALambdaS851S0100000_20(this, 653));
    }
}
