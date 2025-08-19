package com.ss.android.ugc.aweme.ad.feed.summercharge.turnaround;

import X.AbstractC21394618hJ;
import X.C146D;
import X.C19818112Zc;
import X.C21394918hM;
import X.InterfaceC944310aZW;
import android.content.Context;
import android.view.View;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ad.feed.summercharge.IAdSummerChargeService;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdSummerChargeTurnaroundComponent extends AbstractC21394618hJ {
    public boolean G;
    public boolean H;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.SummerChargeTurnaround;
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIL() {
        this.G = true;
        LJJZ("othershow", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "electricity")));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010f  */
    @Override // X.AbstractC21394618hJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21396218hZ LJJLIIIJJIZ() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.summercharge.turnaround.AdSummerChargeTurnaroundComponent.LJJLIIIJJIZ():X.18hZ");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSummerChargeTurnaroundComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        if (this.G && !this.H) {
            LJJLL(0);
        }
        LJJLJLI(true);
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIJ(C21394918hM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == 0) {
            LJJZ("othershow_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "electricity")));
        }
    }

    public final void LJJLL(int i) {
        Context context;
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null) {
            IAdSummerChargeService.LIZ.getClass();
            IAdSummerChargeService value = IAdSummerChargeService.Companion.LIZIZ.getValue();
            if (value != null) {
                value.LIZIZ(context, this.a.getAweme(), i);
            }
            this.G = false;
        }
    }

    public final void LJJZ(String str, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, creativeIdStr, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL("egg", "refer");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
