package com.ss.android.ugc.aweme.commercialize.feed.loki.controller;

import X.AbstractC1673700tXx;
import X.C146D;
import X.C1569790qqM;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C191Y;
import X.C191Z;
import X.C192P;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import Y.AObjectS146S0100000_6;
import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedVideoSubLokiController extends AbstractC1673700tXx {
    public final AObjectS170S0100000_33 A;
    public C191Y B;
    public final ConcurrentHashMap<Runnable, Long> y;
    public final AObjectS146S0100000_6 z;

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // X.AbstractC1673700tXx
    public final int LJJJZ() {
        return LokiControllerPriority.FEED_VIDEO_CONTROLLER_PRIORITY.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C192P> c1673830tYA;
        C191Y c191y = this.B;
        if (c191y != null && (c1673830tYA = c191y.a) != null) {
            c1673830tYA.removeObserver(this.A);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<C1674810tZk> c1673830tYA;
        if (!CommonAdDataBaseUtils.LJLJL(this.a.getAweme())) {
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.h) != null) {
                c1673830tYA.removeObserver(this.z);
            }
            this.y.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C191Y c191y;
        C1673830tYA<C192P> c1673830tYA;
        this.B = C1569790qqM.LIZ(this.a.getFragment());
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c191y = this.B) != null && (c1673830tYA = c191y.a) != null) {
            c1673830tYA.observe(fragment, this.A, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        Fragment fragment;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<C1674810tZk> c1673830tYA;
        if (!CommonAdDataBaseUtils.LJLJL(this.a.getAweme()) && (fragment = this.a.getFragment()) != null && (adFeedPlayerVM = this.d) != null && (c1673830tYA = adFeedPlayerVM.h) != null) {
            c1673830tYA.observe(fragment, this.z, false);
        }
    }

    public final void onQuickSlideModelPredictEvent(C192P c192p) {
        PTYTaskData pTYTaskData;
        JSONObject params;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        int iIntValue;
        List<InterfaceC21510018zv> components;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeAdData awemeAdData2;
        Integer adLabelShowType;
        if (c192p != null && c192p.LIZ && (pTYTaskData = c192p.LIZIZ) != null && (params = pTYTaskData.getParams()) != null && params.optInt("slow_slide", -1) == 0 && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && Intrinsics.areEqual(awemeAdData.getEnableComponentShowAdvance(), Boolean.TRUE)) {
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (awemeAdData2 = awemeRawAdLIZIZ2.adData) != null && (adLabelShowType = awemeAdData2.getAdLabelShowType()) != null) {
                iIntValue = adLabelShowType.intValue();
            } else {
                iIntValue = 0;
            }
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ad_label_show_type", Integer.valueOf(iIntValue)));
            C191Z c191zLIZIZ = this.x.LIZIZ();
            if (c191zLIZIZ != null && (components = c191zLIZIZ.getComponents()) != null) {
                Iterator<T> it = components.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21510018zv) it.next()).setGlobalProps(mapMutableMapOf);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    @Override // X.AbstractC1673700tXx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(final X.InterfaceC21510018zv r11) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.FeedVideoSubLokiController.LJJLIIIJJI(X.18zv):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.y = new ConcurrentHashMap<>();
        this.z = new AObjectS146S0100000_6(this, 116);
        this.A = new AObjectS170S0100000_33(this, 86);
    }
}
