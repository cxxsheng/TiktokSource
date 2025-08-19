package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.AbstractC864200XoV;
import X.C0YR2;
import X.C864720XpL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.l;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoRelatedEnterPresenter extends AbstractC864200XoV {
    public TextView i;
    public ViewGroup j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f8652m;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vvd);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vvm);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vvi);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vvj);
        this.f8652m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vvf);
        Context context = getView().getContext();
        Aweme aweme = model.f8617m;
        View view = getView();
        ViewGroup viewGroup = null;
        if (!(view instanceof ViewGroup)) {
            view = null;
        }
        TextView textView = this.i;
        String eventType = model.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        l.LIZIZ(context, aweme, view, textView, eventType, true, new ALambdaS546S0200000_21(this, model, 14));
        View view2 = getView();
        if (view2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) view2;
        }
        c0(viewGroup, this.j, this.i, this.k, this.l, this.f8652m);
        Aweme aweme2 = model.f8617m;
        if (aweme2 != null) {
            String eventType2 = model.getEventType();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
            eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
            eventMapBuilderNewBuilder.appendParam("search_result_id", aweme2.getAid());
            eventMapBuilderNewBuilder.appendParam(new HashMap<>(C0YR2.LIZLLL(aweme2, "search_related_video_bar_show", eventType2)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_related_video_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoRelatedEnterPresenter", "com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoRelatedEnterPresenter", "mobSearchRelatedVideoBarShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;)V", "0");
        }
        C864720XpL c864720XpL = model.f8615J;
        if (c864720XpL != null) {
            c864720XpL.LJIJJ(getView());
        }
    }
}
