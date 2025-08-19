package com.bytedance.locallife.poi.newdetail.component.feed.coi;

import O.O;
import X.C0XNL;
import X.C2226608hB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.poi.newdetail.widget.PoiRepeatTextureBgView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.coi.CoiDisplayInfo;
import com.ss.android.ugc.aweme.poi.coi.RelationPoiCommonItem;
import defpackage.v2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class PoiCoiSingleFeedCard extends AbsCoiFeedView {
    public String A;
    public String B;
    public final PoiCoiImageView C;
    public final PoiCoiDynamicInfoView D;
    public final PoiRepeatTextureBgView E;
    public final FrameLayout F;
    public final View G;
    public C2226608hB H;
    public final FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final PoiCoiImageView f8045J;
    public final SmartImageView K;
    public final DuxTextView L;
    public boolean M;
    public final View z;

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView
    public String getCardClickEventName() {
        return this.B;
    }

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView
    public String getCoiStyle() {
        return this.A;
    }

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView
    public View getRoot() {
        return this.z;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJJJJLI();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onPause() {
        super.onPause();
        LJJJJLI();
    }

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView, com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        PoiCoiImageView poiCoiImageView = this.f8045J;
        if (poiCoiImageView.isAnimatedReady()) {
            poiCoiImageView.setUserVisibleHint(true);
            poiCoiImageView.setAttached(true);
            poiCoiImageView.startAnimation();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onResume() {
        super.onResume();
        this.M = true;
        PoiCoiImageView poiCoiImageView = this.f8045J;
        if (poiCoiImageView.isAnimatedReady()) {
            poiCoiImageView.setUserVisibleHint(true);
            poiCoiImageView.setAttached(true);
            poiCoiImageView.startAnimation();
        }
    }

    public final void LJJJJLI() {
        CoiDisplayInfo displayInfo;
        this.M = false;
        RelationPoiCommonItem data = getData();
        if (data != null && (displayInfo = data.getDisplayInfo()) != null && Intrinsics.areEqual(displayInfo.isLive(), Boolean.TRUE)) {
            this.f8045J.stopAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView, com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r6 = this;
            super.onCreate()
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r6.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "skin_style"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof X.C2226608hB
            r5 = 0
            if (r0 == 0) goto L1b
            X.08hB r1 = (X.C2226608hB) r1
        L16:
            r6.H = r1
            if (r1 == 0) goto L1d
            goto L1f
        L1b:
            r1 = r5
            goto L16
        L1d:
            r0 = r5
            goto L27
        L1f:
            X.1IWK r0 = r1.LIZJ     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L1d
            java.lang.String r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L56
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L43
            android.content.Context r1 = r6.getContext()     // Catch: java.lang.Throwable -> L56
            r0 = 2131100198(0x7f060226, float:1.781277E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)     // Catch: java.lang.Throwable -> L56
        L38:
            android.widget.FrameLayout r0 = r6.F     // Catch: java.lang.Throwable -> L56
            r0.setBackgroundColor(r1)     // Catch: java.lang.Throwable -> L56
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L56
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L56
            goto L69
        L43:
            X.08hB r0 = r6.H     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L54
            X.1IWK r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L56
        L4f:
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L56
            goto L38
        L54:
            r0 = r5
            goto L4f
        L56:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.p.new1.com3.f.coi2.poi90"
            java.lang.String r0 = "oc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L69:
            com.bytedance.locallife.poi.newdetail.widget.PoiRepeatTextureBgView r1 = r6.E
            X.08hB r0 = r6.H
            if (r0 == 0) goto L71
            X.08l5 r5 = r0.LJFF
        L71:
            r1.setManager(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.component.feed.coi.PoiCoiSingleFeedCard.onCreate():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0322 A[Catch: all -> 0x0548, TryCatch #0 {all -> 0x0548, blocks: (B:91:0x0245, B:93:0x0254, B:96:0x025b, B:98:0x0275, B:100:0x027b, B:101:0x0284, B:103:0x028a, B:105:0x029d, B:106:0x02a1, B:108:0x02a9, B:111:0x02b0, B:113:0x02cf, B:115:0x02d5, B:116:0x02de, B:118:0x02e4, B:120:0x02f7, B:121:0x02fb, B:123:0x0303, B:126:0x030a, B:128:0x0322, B:130:0x0328, B:131:0x0331, B:133:0x0337, B:135:0x034a, B:136:0x034e, B:138:0x0356, B:141:0x035d, B:143:0x0375, B:145:0x037b, B:146:0x0384, B:148:0x038a, B:150:0x039d, B:151:0x03a1, B:153:0x03a9, B:156:0x03b0, B:158:0x03c8, B:160:0x03ce, B:161:0x03d7, B:163:0x03dd, B:165:0x03f0, B:166:0x03f4, B:168:0x03fc, B:171:0x0403, B:173:0x041b, B:175:0x0421, B:176:0x042a, B:178:0x0430, B:180:0x0443, B:181:0x0447, B:183:0x044f, B:186:0x0456, B:188:0x046d, B:191:0x0474, B:193:0x048b, B:196:0x0492, B:198:0x04a5, B:200:0x04ab, B:202:0x04b1, B:204:0x04bc, B:206:0x04c2, B:207:0x04cb, B:209:0x04d1, B:211:0x04e4, B:212:0x04e8, B:214:0x04f0, B:217:0x04f7, B:219:0x0500, B:221:0x0506, B:222:0x050f, B:224:0x0515, B:226:0x0528, B:227:0x052c, B:229:0x0534, B:232:0x053b, B:233:0x053e), top: B:239:0x0245 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0375 A[Catch: all -> 0x0548, TryCatch #0 {all -> 0x0548, blocks: (B:91:0x0245, B:93:0x0254, B:96:0x025b, B:98:0x0275, B:100:0x027b, B:101:0x0284, B:103:0x028a, B:105:0x029d, B:106:0x02a1, B:108:0x02a9, B:111:0x02b0, B:113:0x02cf, B:115:0x02d5, B:116:0x02de, B:118:0x02e4, B:120:0x02f7, B:121:0x02fb, B:123:0x0303, B:126:0x030a, B:128:0x0322, B:130:0x0328, B:131:0x0331, B:133:0x0337, B:135:0x034a, B:136:0x034e, B:138:0x0356, B:141:0x035d, B:143:0x0375, B:145:0x037b, B:146:0x0384, B:148:0x038a, B:150:0x039d, B:151:0x03a1, B:153:0x03a9, B:156:0x03b0, B:158:0x03c8, B:160:0x03ce, B:161:0x03d7, B:163:0x03dd, B:165:0x03f0, B:166:0x03f4, B:168:0x03fc, B:171:0x0403, B:173:0x041b, B:175:0x0421, B:176:0x042a, B:178:0x0430, B:180:0x0443, B:181:0x0447, B:183:0x044f, B:186:0x0456, B:188:0x046d, B:191:0x0474, B:193:0x048b, B:196:0x0492, B:198:0x04a5, B:200:0x04ab, B:202:0x04b1, B:204:0x04bc, B:206:0x04c2, B:207:0x04cb, B:209:0x04d1, B:211:0x04e4, B:212:0x04e8, B:214:0x04f0, B:217:0x04f7, B:219:0x0500, B:221:0x0506, B:222:0x050f, B:224:0x0515, B:226:0x0528, B:227:0x052c, B:229:0x0534, B:232:0x053b, B:233:0x053e), top: B:239:0x0245 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03c8 A[Catch: all -> 0x0548, TryCatch #0 {all -> 0x0548, blocks: (B:91:0x0245, B:93:0x0254, B:96:0x025b, B:98:0x0275, B:100:0x027b, B:101:0x0284, B:103:0x028a, B:105:0x029d, B:106:0x02a1, B:108:0x02a9, B:111:0x02b0, B:113:0x02cf, B:115:0x02d5, B:116:0x02de, B:118:0x02e4, B:120:0x02f7, B:121:0x02fb, B:123:0x0303, B:126:0x030a, B:128:0x0322, B:130:0x0328, B:131:0x0331, B:133:0x0337, B:135:0x034a, B:136:0x034e, B:138:0x0356, B:141:0x035d, B:143:0x0375, B:145:0x037b, B:146:0x0384, B:148:0x038a, B:150:0x039d, B:151:0x03a1, B:153:0x03a9, B:156:0x03b0, B:158:0x03c8, B:160:0x03ce, B:161:0x03d7, B:163:0x03dd, B:165:0x03f0, B:166:0x03f4, B:168:0x03fc, B:171:0x0403, B:173:0x041b, B:175:0x0421, B:176:0x042a, B:178:0x0430, B:180:0x0443, B:181:0x0447, B:183:0x044f, B:186:0x0456, B:188:0x046d, B:191:0x0474, B:193:0x048b, B:196:0x0492, B:198:0x04a5, B:200:0x04ab, B:202:0x04b1, B:204:0x04bc, B:206:0x04c2, B:207:0x04cb, B:209:0x04d1, B:211:0x04e4, B:212:0x04e8, B:214:0x04f0, B:217:0x04f7, B:219:0x0500, B:221:0x0506, B:222:0x050f, B:224:0x0515, B:226:0x0528, B:227:0x052c, B:229:0x0534, B:232:0x053b, B:233:0x053e), top: B:239:0x0245 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x041b A[Catch: all -> 0x0548, TryCatch #0 {all -> 0x0548, blocks: (B:91:0x0245, B:93:0x0254, B:96:0x025b, B:98:0x0275, B:100:0x027b, B:101:0x0284, B:103:0x028a, B:105:0x029d, B:106:0x02a1, B:108:0x02a9, B:111:0x02b0, B:113:0x02cf, B:115:0x02d5, B:116:0x02de, B:118:0x02e4, B:120:0x02f7, B:121:0x02fb, B:123:0x0303, B:126:0x030a, B:128:0x0322, B:130:0x0328, B:131:0x0331, B:133:0x0337, B:135:0x034a, B:136:0x034e, B:138:0x0356, B:141:0x035d, B:143:0x0375, B:145:0x037b, B:146:0x0384, B:148:0x038a, B:150:0x039d, B:151:0x03a1, B:153:0x03a9, B:156:0x03b0, B:158:0x03c8, B:160:0x03ce, B:161:0x03d7, B:163:0x03dd, B:165:0x03f0, B:166:0x03f4, B:168:0x03fc, B:171:0x0403, B:173:0x041b, B:175:0x0421, B:176:0x042a, B:178:0x0430, B:180:0x0443, B:181:0x0447, B:183:0x044f, B:186:0x0456, B:188:0x046d, B:191:0x0474, B:193:0x048b, B:196:0x0492, B:198:0x04a5, B:200:0x04ab, B:202:0x04b1, B:204:0x04bc, B:206:0x04c2, B:207:0x04cb, B:209:0x04d1, B:211:0x04e4, B:212:0x04e8, B:214:0x04f0, B:217:0x04f7, B:219:0x0500, B:221:0x0506, B:222:0x050f, B:224:0x0515, B:226:0x0528, B:227:0x052c, B:229:0x0534, B:232:0x053b, B:233:0x053e), top: B:239:0x0245 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x046d A[Catch: all -> 0x0548, TryCatch #0 {all -> 0x0548, blocks: (B:91:0x0245, B:93:0x0254, B:96:0x025b, B:98:0x0275, B:100:0x027b, B:101:0x0284, B:103:0x028a, B:105:0x029d, B:106:0x02a1, B:108:0x02a9, B:111:0x02b0, B:113:0x02cf, B:115:0x02d5, B:116:0x02de, B:118:0x02e4, B:120:0x02f7, B:121:0x02fb, B:123:0x0303, B:126:0x030a, B:128:0x0322, B:130:0x0328, B:131:0x0331, B:133:0x0337, B:135:0x034a, B:136:0x034e, B:138:0x0356, B:141:0x035d, B:143:0x0375, B:145:0x037b, B:146:0x0384, B:148:0x038a, B:150:0x039d, B:151:0x03a1, B:153:0x03a9, B:156:0x03b0, B:158:0x03c8, B:160:0x03ce, B:161:0x03d7, B:163:0x03dd, B:165:0x03f0, B:166:0x03f4, B:168:0x03fc, B:171:0x0403, B:173:0x041b, B:175:0x0421, B:176:0x042a, B:178:0x0430, B:180:0x0443, B:181:0x0447, B:183:0x044f, B:186:0x0456, B:188:0x046d, B:191:0x0474, B:193:0x048b, B:196:0x0492, B:198:0x04a5, B:200:0x04ab, B:202:0x04b1, B:204:0x04bc, B:206:0x04c2, B:207:0x04cb, B:209:0x04d1, B:211:0x04e4, B:212:0x04e8, B:214:0x04f0, B:217:0x04f7, B:219:0x0500, B:221:0x0506, B:222:0x050f, B:224:0x0515, B:226:0x0528, B:227:0x052c, B:229:0x0534, B:232:0x053b, B:233:0x053e), top: B:239:0x0245 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0500 A[Catch: all -> 0x0548, TryCatch #0 {all -> 0x0548, blocks: (B:91:0x0245, B:93:0x0254, B:96:0x025b, B:98:0x0275, B:100:0x027b, B:101:0x0284, B:103:0x028a, B:105:0x029d, B:106:0x02a1, B:108:0x02a9, B:111:0x02b0, B:113:0x02cf, B:115:0x02d5, B:116:0x02de, B:118:0x02e4, B:120:0x02f7, B:121:0x02fb, B:123:0x0303, B:126:0x030a, B:128:0x0322, B:130:0x0328, B:131:0x0331, B:133:0x0337, B:135:0x034a, B:136:0x034e, B:138:0x0356, B:141:0x035d, B:143:0x0375, B:145:0x037b, B:146:0x0384, B:148:0x038a, B:150:0x039d, B:151:0x03a1, B:153:0x03a9, B:156:0x03b0, B:158:0x03c8, B:160:0x03ce, B:161:0x03d7, B:163:0x03dd, B:165:0x03f0, B:166:0x03f4, B:168:0x03fc, B:171:0x0403, B:173:0x041b, B:175:0x0421, B:176:0x042a, B:178:0x0430, B:180:0x0443, B:181:0x0447, B:183:0x044f, B:186:0x0456, B:188:0x046d, B:191:0x0474, B:193:0x048b, B:196:0x0492, B:198:0x04a5, B:200:0x04ab, B:202:0x04b1, B:204:0x04bc, B:206:0x04c2, B:207:0x04cb, B:209:0x04d1, B:211:0x04e4, B:212:0x04e8, B:214:0x04f0, B:217:0x04f7, B:219:0x0500, B:221:0x0506, B:222:0x050f, B:224:0x0515, B:226:0x0528, B:227:0x052c, B:229:0x0534, B:232:0x053b, B:233:0x053e), top: B:239:0x0245 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x053a  */
    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL() {
        /*
            Method dump skipped, instructions count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.component.feed.coi.PoiCoiSingleFeedCard.LJJJJIZL():void");
    }

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView
    public void setCoiStyle(String str) {
        this.A = str;
    }

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView
    public void setCardClickEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.B = str;
    }

    @Override // com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.poi90", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiSingleFeedCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LJJJJLL(String str) {
        try {
            if (Double.parseDouble(str) > 0.0d) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
                String strC = O.C("评分", (String) listSplit$default.get(0), "点", (String) listSplit$default.get(1));
                Intrinsics.checkNotNullExpressionValue(strC, "rateScoreResult.toString()");
                return strC;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.f.coi2.poi90", "gratscocon2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCoiSingleFeedCard(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2d06, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context).inflate(\n …e_feed, this, false\n    )");
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.A = "single_feed";
        this.B = "poi_coi_double_card_click";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root.findViewById(R.id.poi_coi_single_feed_cover)");
        this.C = (PoiCoiImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tui);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "root.findViewById(R.id.p…oi_single_feed_info_view)");
        this.D = (PoiCoiDynamicInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id._0fc_res_0x7f0aac3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "root.findViewById(R.id.texture_background)");
        this.E = (PoiRepeatTextureBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.ss8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "root.findViewById(R.id.outside_container)");
        this.F = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tuf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "root.findViewById(R.id.poi_coi_single_feed_ad)");
        this.G = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.o3p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "root.findViewById(R.id.live_cover_container)");
        this.I = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tuh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "root.findViewById(R.id.p…i_single_feed_cover_live)");
        this.f8045J = (PoiCoiImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tuj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "root.findViewById(R.id.poi_coi_single_feed_tag_iv)");
        this.K = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tuk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "root.findViewById(R.id.p…coi_single_feed_tag_text)");
        this.L = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
    }
}
