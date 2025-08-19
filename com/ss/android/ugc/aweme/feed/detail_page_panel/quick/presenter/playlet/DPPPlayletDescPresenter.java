package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.playlet;

import X.AbstractC2204171B8i;
import X.C2209308eO;
import X.C2369521HiV;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.theme.DetailPagePanelTheme;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DPPPlayletDescPresenter extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        TextView textView;
        String strJoinToString$default;
        long j;
        SeriesStatsStruct seriesStatsStruct;
        List<SeriesContentStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        View rootView = getRootView();
        if (rootView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ggw)) != null) {
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null && (list = seriesStructV2.seriesContentTypes) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (StringExtKt.isNotNullOrEmpty(((SeriesContentStruct) obj).name)) {
                        arrayList.add(obj);
                    }
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(293), 30, null);
            } else {
                strJoinToString$default = null;
            }
            SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
            if (seriesStructV22 != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
                j = seriesStatsStruct.updatedToEpisode;
            } else {
                j = 0;
            }
            if (StringExtKt.isNotNullOrEmpty(strJoinToString$default)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strJoinToString$default);
                sb.append(" | ");
                String strRelease = StringBuilderCache.release(sb);
                spannableStringBuilder.append((CharSequence) strRelease);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(j);
                sb2.append((char) 38598);
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
                spannableStringBuilder.setSpan(new C2209308eO(TypedValue.applyDimension(1, 9.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")), strRelease.length() - 2, strRelease.length() - 1, 34);
                textView.setText(spannableStringBuilder);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(j);
                sb3.append((char) 38598);
                textView.setText(StringBuilderCache.release(sb3));
            }
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            if (C2369521HiV.LIZIZ() == DetailPagePanelTheme.NIGHT) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            } else {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        }
    }
}
