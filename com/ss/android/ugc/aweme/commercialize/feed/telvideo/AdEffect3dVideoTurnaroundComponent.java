package com.ss.android.ugc.aweme.commercialize.feed.telvideo;

import X.AbstractC21394618hJ;
import X.C146D;
import X.C1569310qpa;
import X.C19818112Zc;
import X.C21394918hM;
import X.InterfaceC944310aZW;
import android.content.Context;
import android.view.View;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS37S1101000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdEffect3dVideoTurnaroundComponent extends AbstractC21394618hJ {
    public boolean G;
    public C1569310qpa H;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.EffectTurnaroundV2;
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIL() {
        this.G = true;
        LJJZ("othershow", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "space_effect")));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    @Override // X.AbstractC21394618hJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21396218hZ LJJLIIIJJIZ() {
        /*
            r23 = this;
            r3 = r23
            X.146D r0 = r3.a
            android.view.View r0 = r0.getRootView()
            r6 = 0
            if (r0 == 0) goto Ldd
            android.content.Context r4 = r0.getContext()
            if (r4 == 0) goto Ldd
            X.146D r0 = r3.a
            androidx.fragment.app.Fragment r9 = r0.getFragment()
            if (r9 != 0) goto L1a
            return r6
        L1a:
            X.146D r0 = r3.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r5 == 0) goto Ldd
            com.ss.android.ugc.aweme.feed.model.TransitionEggInfo r0 = r5.getTransitionEggInfo()
            if (r0 == 0) goto Lda
            X.0qpa r2 = new X.0qpa
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getImageUrl()
            int r0 = r0.getStartFrame()
            r2.<init>(r0, r1)
        L3b:
            r3.H = r2
            X.146D r0 = r3.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Ld6
            java.lang.String r19 = r0.getAid()
        L49:
            boolean r2 = r4 instanceof android.app.Activity
            if (r2 == 0) goto Ldd
            r1 = r4
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto Ldd
            r0 = 2131363042(0x7f0a04e2, float:1.8345882E38)
            android.view.View r7 = r1.findViewById(r0)
            com.facebook.drawee.view.SimpleDraweeView r7 = (com.facebook.drawee.view.SimpleDraweeView) r7
            if (r7 == 0) goto Ldd
            if (r2 == 0) goto Ldd
            android.app.Activity r4 = (android.app.Activity) r4
            if (r4 == 0) goto Ldd
            r0 = 2131363040(0x7f0a04e0, float:1.8345878E38)
            android.view.View r8 = r4.findViewById(r0)
            if (r8 == 0) goto Ldd
            java.lang.String r0 = r5.getOpenUrl()
            if (r0 == 0) goto Ld3
            int r0 = r0.length()
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r5.getOpenUrl()
            android.net.Uri r2 = android.net.Uri.parse(r0)
            if (r2 == 0) goto Ld3
            java.lang.String r1 = r2.getHost()
        L86:
            java.lang.String r0 = "challenge"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto Ld1
            if (r2 == 0) goto L94
            java.lang.String r6 = r2.getHost()
        L94:
            java.lang.String r0 = "ec_goods_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 != 0) goto Ld1
            r13 = 1
        L9d:
            r3.C = r7
            X.18hZ r6 = new X.18hZ
            r10 = 1
            r11 = 0
            X.0qpa r0 = r3.H
            if (r0 == 0) goto Lcf
            int r4 = r0.LIZIZ
        La9:
            java.lang.String r17 = r3.LJJLIIIJL()
            X.0qpa r0 = r3.H
            if (r0 == 0) goto Lb5
            java.lang.String r2 = r0.LIZJ
            if (r2 != 0) goto Lb7
        Lb5:
            java.lang.String r2 = ""
        Lb7:
            r21 = 0
            kotlin.jvm.internal.ALambdaS915S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 144(0x90, float:2.02E-43)
            r1.<init>(r3, r0)
            r12 = r10
            r14 = r11
            r15 = r11
            r18 = r2
            r20 = r11
            r22 = r1
            r16 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r6
        Lcf:
            r4 = 0
            goto La9
        Ld1:
            r13 = 0
            goto L9d
        Ld3:
            r2 = r6
            r1 = r6
            goto L86
        Ld6:
            r19 = r6
            goto L49
        Lda:
            r2 = r6
            goto L3b
        Ldd:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.telvideo.AdEffect3dVideoTurnaroundComponent.LJJLIIIJJIZ():X.18hZ");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdEffect3dVideoTurnaroundComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        if (this.G) {
            LJJLL(0);
        }
        LJJLJLI(true);
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIJ(C21394918hM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == 0) {
            LJJZ("othershow_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "space_effect")));
        }
    }

    public final void LJJLL(int i) {
        Context context;
        String openUrl;
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null) {
            Aweme aweme = this.a.getAweme();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
            if (awemeRawAdLIZIZ != null) {
                openUrl = awemeRawAdLIZIZ.getOpenUrl();
            } else {
                openUrl = null;
            }
            CommercializeGlueService.LJJIFFI().LJIJJ().LIZ(context, aweme, new ALambdaS37S1101000_31(openUrl, i, this, 1));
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
            c19818112ZcLIZ.LIZLLL("space_egg", "refer");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
