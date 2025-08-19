package com.ss.android.ugc.aweme.following.qa;

import X.C1334180kiL;
import X.C1HGI;
import X.C2227308hI;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class QuestionAnswerDetailRVAdapter extends BaseAdapter<Aweme> {
    public Function1<? super Aweme, Unit> x = AFLambdaS354S0000000_2.get$arr$(124);
    public String y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 0;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        PopViewManager.LIZ.getClass();
        DmtStatusView dmtStatusView = new DmtStatusView(PopViewManager.LIZJ());
        DmtTextView dmtTextView = new DmtTextView(PopViewManager.LIZJ());
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(15.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse));
        dmtTextView.setText(R.string.load_status_click_retry);
        DmtTextView dmtTextView2 = new DmtTextView(PopViewManager.LIZJ());
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(14.0f);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextReverse3));
        dmtTextView2.setText(R.string.__res_0x7f11226e);
        float f = 36;
        dmtTextView2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Intrinsics.checkNotNull(viewGroup);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewGroup.getContext());
        builderCreateDefaultBuilder.setEmptyView(dmtTextView2);
        builderCreateDefaultBuilder.setErrorView(dmtTextView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        C1334180kiL c1334180kiL = new C1334180kiL(this, dmtStatusView, dmtTextView);
        this.f3223m = c1334180kiL;
        return c1334180kiL;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new QuestionAnswerDetailItemHolder(context);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        UrlModel cover;
        long jLongValue;
        int itemViewType = getItemViewType(i);
        boolean z = true;
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                return;
            } else {
                return;
            }
        }
        if (!(viewHolder instanceof QuestionAnswerDetailItemHolder)) {
            return;
        }
        Aweme aweme = (Aweme) this.mItems.get(i);
        QuestionAnswerDetailItemHolder questionAnswerDetailItemHolder = (QuestionAnswerDetailItemHolder) viewHolder;
        if (i != 0 || !Intrinsics.areEqual(aweme.getAid(), this.y)) {
            z = false;
        }
        Video video = aweme.getVideo();
        Long lValueOf = null;
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getDiggCount());
        }
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, aweme, 569);
        questionAnswerDetailItemHolder.getClass();
        if (cover != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.resize(questionAnswerDetailItemHolder.c.getWidth(), questionAnswerDetailItemHolder.c.getHeight());
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.LJIIZILJ = (Drawable) questionAnswerDetailItemHolder.d.getValue();
            lightenImageRequestBuilderLoad.into(questionAnswerDetailItemHolder.c);
            lightenImageRequestBuilderLoad.display();
        }
        questionAnswerDetailItemHolder.e.setImageDrawable(AppCompatResources.getDrawable(questionAnswerDetailItemHolder.a, R.drawable.__res_0x7f08201d));
        DmtTextView dmtTextView = questionAnswerDetailItemHolder.f;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        String strLIZ = C1HGI.LIZ(jLongValue);
        if (strLIZ == null) {
            strLIZ = "0";
        }
        dmtTextView.setText(strLIZ);
        if (z) {
            questionAnswerDetailItemHolder.g.setVisibility(0);
        } else {
            questionAnswerDetailItemHolder.g.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(questionAnswerDetailItemHolder.b, aCListenerS16S0200000_2);
    }
}
