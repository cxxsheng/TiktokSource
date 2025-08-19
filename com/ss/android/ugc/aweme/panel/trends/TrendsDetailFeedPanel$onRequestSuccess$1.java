package com.ss.android.ugc.aweme.panel.trends;

import X.C10OL;
import android.content.Context;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class TrendsDetailFeedPanel$onRequestSuccess$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public TrendsDetailFeedPanel$onRequestSuccess$1(Object obj) {
        super(0, obj, TrendsDetailFeedPanel.class, "onClickCollectPop", "onClickCollectPop()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TrendsDetailFeedPanel trendsDetailFeedPanel = (TrendsDetailFeedPanel) this.receiver;
        trendsDetailFeedPanel.getClass();
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIIIZ("favorite_notice_click", "trends_feed", "flash", trendsDetailFeedPanel.O());
        Context context = trendsDetailFeedPanel.getContext();
        if (context != null) {
            C10OL.LIZ(context, 21, "trends_feed", "favourite_flash_mob_toast_landing");
        }
    }
}
