package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.C1399860mQH;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class BaseEdgeLeftSlideGuideComponent$initLeftSlideGuide$1 extends FunctionReferenceImpl implements Function0<Integer> {
    public BaseEdgeLeftSlideGuideComponent$initLeftSlideGuide$1(Object obj) {
        super(0, obj, BaseEdgeLeftSlideGuideComponent.class, "getTextMaxHeight", "getTextMaxHeight()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i;
        C1399860mQH c1399860mQH;
        IFeedViewHolder currentViewHolder = ((AbsFeedComponent) this.receiver).getCurrentViewHolder();
        if ((currentViewHolder instanceof VideoViewHolder) && (c1399860mQH = (C1399860mQH) ((BaseFeedViewHolder) currentViewHolder).getDelegateP(C1399860mQH.class)) != null) {
            int[] iArr = new int[2];
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1399860mQH.LIZ, R.id.be5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
            }
            i = iArr[1];
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }
}
