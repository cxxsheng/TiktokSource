package com.ss.android.ugc.aweme.search.videonotes.customdatahandler;

import X.C0QY6;
import X.C10747042c;
import Y.ACListenerS11S0201000_19;
import android.content.Context;
import android.text.Spanned;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class TimeStampWidget implements ICustomDataWidget {
    public final Context a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public static final class TimeStampStruct implements Serializable {

        @SerializedName("time")
        public final Integer time;

        public final Integer getTime() {
            return this.time;
        }
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final void onRecycle() {
        ICustomDataWidget.DefaultImpls.onRecycle(this);
    }

    public final View LIZ() {
        return (View) this.d.getValue();
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final View asView() {
        View viewLIZ = LIZ();
        Intrinsics.checkNotNullExpressionValue(viewLIZ, "<get-view>(...)");
        return viewLIZ;
    }

    public TimeStampWidget(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 551));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 550));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 674));
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final Size onReuse(TextView textView, ICustomDataSpan iCustomDataSpan, Map<String, ? extends Object> map) {
        return ICustomDataWidget.DefaultImpls.onReuse(this, textView, iCustomDataSpan, map);
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final Size bindData(TextView textView, Spanned text, ICustomDataSpan span, int i, Map<String, ? extends Object> map) {
        Integer time;
        int measuredWidth;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TimeStampWidget bindData]: value:");
        sb.append(span.getDataValue());
        C10747042c.LIZ(StringBuilderCache.release(sb));
        SearchJson searchJson = SearchJson.LIZ;
        String dataValue = span.getDataValue();
        searchJson.getClass();
        TimeStampStruct timeStampStruct = (TimeStampStruct) SearchJson.LIZJ(dataValue, TimeStampStruct.class);
        if (timeStampStruct != null && (time = timeStampStruct.getTime()) != null) {
            int iIntValue = time.intValue();
            String strLIZ = C0QY6.LIZ(iIntValue);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id._0j__res_0x7f0aad03);
            textView2.setText(strLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(), new ACListenerS11S0201000_19(this, iIntValue, textView2, 1));
            if (LIZ().getMeasuredWidth() > 0) {
                measuredWidth = LIZ().getMeasuredWidth();
            } else {
                LIZ().measure(0, 0);
                measuredWidth = LIZ().getMeasuredWidth();
            }
            return new Size(measuredWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return new Size(0, 0);
    }
}
