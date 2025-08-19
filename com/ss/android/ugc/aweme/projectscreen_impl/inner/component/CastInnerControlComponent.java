package com.ss.android.ugc.aweme.projectscreen_impl.inner.component;

import X.C1690660tzJ;
import X.C2049607tj;
import X.C20848816bT;
import X.C2264761Ddv;
import X.C2264801Ddz;
import X.C2264821De1;
import X.C2264881De7;
import X.C2264901De9;
import X.C871603Lz;
import X.InterfaceC1659530tB6;
import X.InterfaceC2371409Av;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLongVideoAutoPlayOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastInnerControlComponent extends AbsFeedComponent {
    public final ICastInnerService j;
    public final C2264801Ddz k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f11928m;
    public long n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CastInnerControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Aweme aweme;
        String desc;
        this.n++;
        this.k.getClass();
        C2264901De9 value = C2264801Ddz.LIZLLL.getValue();
        if (value != null) {
            aweme = value.LIZ;
        } else {
            aweme = null;
        }
        C20848816bT<Boolean> c20848816bT = C2264801Ddz.LJII;
        Boolean value2 = c20848816bT.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value2, bool)) {
            CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) CastInnerDataHelper.LIZJ, aweme);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("longVideoEpisodeChanged ,castingAweme=");
                if (aweme != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append("  ,episodeAweme=");
                sb.append(currentAweme.getDesc());
                sb.append(", index=");
                sb.append(iIndexOf);
                StringBuilderCache.release(sb);
                CastInnerDataHelper.LIZ(iIndexOf, currentAweme);
                if (CastLongVideoAutoPlayOptExperiment.LIZ()) {
                    if (!CastInnerDataHelper.LJ(currentAweme)) {
                        C2264801Ddz.LJIIIZ.setValue(bool);
                        ICastInnerService.LIZ.getInstance().LJ(currentAweme, null, true);
                    }
                } else {
                    ICastInnerService.LIZ.getInstance().LJ(currentAweme, null, false);
                }
            }
            c20848816bT.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastInnerControlComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = ICastInnerService.LIZ.getInstance();
        this.k = C2264801Ddz.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.l = System.currentTimeMillis();
        this.f11928m = 0L;
        this.n = 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (C2264821De1.LIZ()) {
            this.a.feedViewPagerContext().LJIILLIIL(true);
        } else {
            this.a.feedViewPagerContext().LJIILLIIL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("previous_page", this.a.getFeedParamP().extra.get("previous_page"));
        jSONObject.put("enter_method", this.a.getFeedParamP().extra.get("enter_method"));
        jSONObject.put("inner_duration", System.currentTimeMillis() - this.l);
        jSONObject.put("scroll_count", this.f11928m);
        jSONObject.put("play_video_change_count", this.n);
        jSONObject.put("cast_close_reason", CastInnerDataHelper.LJIIJ);
        CastInnerDataHelper.LJIIJ = "close_normal";
        ICastService iCastService = C2264821De1.LIZ;
        C2264901De9 castParams = C2264821De1.LIZJ(null, getCurrentAweme());
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        C2264761Ddv.LIZ(jSONObject, castParams);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_inner_feed_closed", jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String desc;
        String desc2;
        Aweme aweme;
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected  position=");
        sb.append(i);
        sb.append("   castingAweme=");
        this.k.getClass();
        C20848816bT<C2264901De9> c20848816bT = C2264801Ddz.LIZLLL;
        C2264901De9 value = c20848816bT.getValue();
        Aweme aweme2 = null;
        if (value != null && (aweme = value.LIZ) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append("   current=");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            desc2 = currentAweme.getDesc();
        } else {
            desc2 = null;
        }
        sb.append(desc2);
        StringBuilderCache.release(sb);
        this.f11928m++;
        if (i == 0) {
            this.k.getClass();
            if (c20848816bT.getValue() == null) {
                return;
            }
        }
        this.k.getClass();
        C2264901De9 value2 = c20848816bT.getValue();
        if (value2 != null) {
            aweme2 = value2.LIZ;
        }
        if (!Intrinsics.areEqual(aweme2, getCurrentAweme())) {
            this.j.LIZLLL(getCurrentAweme(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP == null) {
            return;
        }
        CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
        CastInnerDataHelper.LIZIZ = this.a;
        this.k.getClass();
        C2264801Ddz.LIZLLL.observe(fragmentP, new C871603Lz(new ALambdaS888S0100000_4(this, 659)));
        C2264881De7 c2264881De7 = C2264881De7.LIZ;
        C2264881De7.LIZIZ.observe(fragmentP, new InterfaceC2371409Av<C2049607tj>() { // from class: X.09Au
            /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r9) throws org.json.JSONException {
                /*
                    r8 = this;
                    X.07tj r9 = (X.C2049607tj) r9
                    if (r9 == 0) goto L67
                    int r0 = r9.LIZ
                    r2 = 1
                    r6 = 0
                    if (r0 != r2) goto L6b
                    com.bytedance.ott.sourceui.api.CastSourceUIManager r7 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
                    com.bytedance.ott.cast.entity.play.PlayInfo r0 = r7.getCastingPlayInfo()
                    r3 = 0
                    if (r0 == 0) goto L68
                    long r0 = r0.getDuration()
                    java.lang.Long r5 = java.lang.Long.valueOf(r0)
                    long r1 = r5.longValue()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 <= 0) goto L68
                    long r1 = r5.longValue()
                L28:
                    X.16bT<java.lang.Float> r0 = X.C2264881De7.LJ
                    if (r0 == 0) goto L34
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    if (r0 != 0) goto L38
                L34:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                L38:
                    float r5 = r0.floatValue()
                    r0 = 100
                    float r0 = (float) r0
                    float r5 = r5 / r0
                    float r0 = (float) r1
                    float r5 = r5 * r0
                    com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl r2 = r7.getCastSourceImpl()
                    if (r2 == 0) goto L4c
                    long r0 = (long) r5
                    r2.seekTo(r0, r6)
                L4c:
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    java.lang.Float r1 = java.lang.Float.valueOf(r5)
                    java.lang.String r0 = "new_position"
                    r2.put(r0, r1)
                    long r1 = r2.optLong(r0, r3)
                    com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener r0 = r7.getHostPlayControlListener()
                    if (r0 == 0) goto L67
                    r0.onSeekFromHost(r1)
                L67:
                    return
                L68:
                    r1 = 1
                    goto L28
                L6b:
                    if (r0 != 0) goto L67
                    X.16bT<java.lang.Integer> r1 = X.C2264881De7.LJI
                    if (r1 == 0) goto L67
                    java.lang.Object r0 = r1.getValue()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L99
                    int r0 = r0.intValue()
                    if (r0 != r2) goto L99
                    com.bytedance.ott.sourceui.api.CastSourceUIManager r1 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
                    com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl r0 = r1.getCastSourceImpl()
                    if (r0 == 0) goto L8a
                    r0.pause()
                L8a:
                    org.json.JSONObject r0 = new org.json.JSONObject
                    r0.<init>()
                    com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener r0 = r1.getHostPlayControlListener()
                    if (r0 == 0) goto L67
                    r0.onPauseClickFromHost()
                    return
                L99:
                    java.lang.Object r0 = r1.getValue()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L67
                    int r1 = r0.intValue()
                    r0 = 2
                    if (r1 != r0) goto L67
                    com.bytedance.ott.sourceui.api.CastSourceUIManager r1 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
                    com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl r0 = r1.getCastSourceImpl()
                    if (r0 == 0) goto Lb3
                    r0.resume()
                Lb3:
                    org.json.JSONObject r0 = new org.json.JSONObject
                    r0.<init>()
                    com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener r0 = r1.getHostPlayControlListener()
                    if (r0 == 0) goto L67
                    r0.onPlayClickFromHost()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2371309Au.onChanged(java.lang.Object):void");
            }
        });
    }
}
