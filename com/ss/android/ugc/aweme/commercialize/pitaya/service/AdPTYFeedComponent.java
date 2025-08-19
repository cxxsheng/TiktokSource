package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C13DP;
import X.C146D;
import X.C191X;
import X.C191Y;
import X.C19B6;
import X.C20262514Aa;
import X.C2032307qw;
import X.InterfaceC944310aZW;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdPTYTriggerAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdQuickSlideAbForAnim;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ClientCtrAdjustSecondsAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.OpenAdQuickSlideAbModel;
import com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepServiceImpl;
import com.ss.android.ugc.aweme.commercialize.pitaya.cep.IAdCepService;
import com.ss.android.ugc.aweme.commercialize.pitaya.trigger.AdPTYTriggerManager;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS131S0201000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdPTYFeedComponent extends BaseAdFeedComponent {
    public C191Y A;
    public boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_PTY_FEED;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        C191Y c191y = this.A;
        if (c191y != null) {
            c191y.c = 0;
            c191y.d = false;
            c191y.g = false;
            c191y.f = false;
            C191X c191x = C191X.LJIILIIL;
            Intrinsics.checkNotNullParameter(c191x, "<set-?>");
            c191y.e = c191x;
        }
        this.A = null;
        this.B = false;
        if (this.C) {
            Iterator it = ((Map) AdPTYTriggerManager.LIZIZ.getValue()).entrySet().iterator();
            while (it.hasNext()) {
                ((C19B6) ((Map.Entry) it.next()).getValue()).clear();
            }
            ((ConcurrentHashMap) AdPTYTriggerManager.LIZ.getValue()).clear();
            QmiHandler.removeCallbacksAndMessages2((Handler) AdPTYTriggerManager.LIZJ.getValue(), null);
        }
        IAdCepService iAdCepServiceLIZJ = AdCepServiceImpl.LIZJ();
        if (iAdCepServiceLIZJ != null) {
            iAdCepServiceLIZJ.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5 A[Catch: JSONException -> 0x00fd, TryCatch #3 {JSONException -> 0x00fd, blocks: (B:35:0x00b8, B:37:0x00c5, B:38:0x00c9, B:40:0x00d2, B:45:0x00dd, B:48:0x00e6, B:50:0x00f1, B:51:0x00f5), top: B:137:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1 A[Catch: JSONException -> 0x00fd, TryCatch #3 {JSONException -> 0x00fd, blocks: (B:35:0x00b8, B:37:0x00c5, B:38:0x00c9, B:40:0x00d2, B:45:0x00dd, B:48:0x00e6, B:50:0x00f1, B:51:0x00f5), top: B:137:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0193  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.AdPTYFeedComponent.LJJIJLIJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPTYFeedComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = ((Boolean) AdPTYTriggerAB.LIZ.getValue()).booleanValue();
        C13DP c13dp = (C13DP) OpenAdQuickSlideAbModel.LIZIZ.getValue();
        this.D = (c13dp == null ? OpenAdQuickSlideAbModel.LIZ : c13dp).LIZIZ();
        this.E = AdQuickSlideAbForAnim.LIZ().LIZIZ();
    }

    public final void LJJLIIIJL(Aweme aweme, JSONObject jSONObject, boolean z) {
        double dOptDouble;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model result:");
        sb.append(jSONObject);
        C20262514Aa.LIZIZ("CLIENT_CTR", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            dOptDouble = jSONObject.optDouble("result");
        } else {
            dOptDouble = -1.0d;
        }
        if (z && ClientCtrAdjustSecondsAB.LIZ().LIZ() && dOptDouble >= ClientCtrAdjustSecondsAB.LIZ().LIZLLL()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS131S0201000_44(this, aweme, ClientCtrAdjustSecondsAB.LIZ().LIZJ(), 2));
        }
    }

    public final void LJJLIIIJJIZ(C191X c191x, int i, Aweme aweme, boolean z, boolean z2) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("originSecondsData: ");
        sb.append(c191x);
        C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("resultSeconds: ");
        sb2.append(i);
        C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb2));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("origin_seconds", Integer.valueOf(c191x.LIZ)), TuplesKt.to("result_seconds", Integer.valueOf(i)), TuplesKt.to("loki_seconds", Integer.valueOf(c191x.LJFF)), TuplesKt.to("mannor_seconds", Integer.valueOf(c191x.LIZLLL)), TuplesKt.to("mixcard_seconds", Integer.valueOf(c191x.LJI)), TuplesKt.to("button_seconds", Integer.valueOf(c191x.LJII)), TuplesKt.to("is_model_predict", Boolean.valueOf(z)), TuplesKt.to("is_increase_seconds", Boolean.valueOf(z2)));
        if (i == -1) {
            mapMutableMapOf.put("fail_reason", "package_fail");
            C2032307qw.LIZ("fail", mapMutableMapOf);
            return;
        }
        int i2 = c191x.LIZ - i;
        mapMutableMapOf.put("decrease_seconds", Integer.valueOf(i2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("decreaseSeconds: ");
        sb3.append(i2);
        C20262514Aa.LIZIZ("SHOW_SECONDS", StringBuilderCache.release(sb3));
        if (this.f) {
            C20262514Aa.LIZIZ("SHOW_SECONDS", "current aweme is selected, cannot modify");
            mapMutableMapOf.put("fail_reason", "has_selected");
            C2032307qw.LIZ("fail", mapMutableMapOf);
            return;
        }
        if (i2 == 0) {
            C20262514Aa.LIZIZ("SHOW_SECONDS", "decreaseSeconds is zero, don't need change");
            mapMutableMapOf.put("fail_reason", "do_not_need_change");
            C2032307qw.LIZ("fail", mapMutableMapOf);
            return;
        }
        if (i2 <= 0 ? z2 : !z2) {
            C191Y c191y = this.A;
            if (c191y != null) {
                c191y.c = i2;
                c191y.d = z2;
            }
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                awemeRawAdLIZIZ.setModelPredictSecond(i);
            }
            C2032307qw.LIZ("success", mapMutableMapOf);
            return;
        }
        C20262514Aa.LIZIZ("SHOW_SECONDS", "decreaseSeconds is invalid, return");
        mapMutableMapOf.put("fail_reason", "decrease_invalid");
        C2032307qw.LIZ("fail", mapMutableMapOf);
    }
}
