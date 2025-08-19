package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X80;
import X.C0XAI;
import X.C13P4;
import X.C14SQ;
import X.C848310X9m;
import X.C848320X9n;
import X.C848330X9o;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuErrorAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskV2AB;
import com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuFrameDataMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class DanmakuStaticCompat implements IDanmakuMonitor.EventListener {
    public final C0XAI LIZ;
    public final IDanmakuPlayer LIZIZ;
    public final DanmakuConfig LIZJ;
    public final Aweme LIZLLL;
    public final int LJ;
    public C848320X9n LJFF;
    public final Lazy LJI;
    public final C0X80 LJII;
    public final DanmakuFrameDataMonitor LJIIIIZZ;

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor.EventListener
    public final void onDanmakuDismiss(IDanmakuItem danmakuItem) {
        Intrinsics.checkNotNullParameter(danmakuItem, "danmakuItem");
        danmakuItem.setShowOnSpecialLineIfNeed(false);
        this.LJFF.LJ.add(danmakuItem);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor.EventListener
    public final void onPlayTimeChange(long j) {
        Object service = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        ((IDanmakuTestService) service).onDanmakuPositionChange(j);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor.EventListener
    public final void onFrame(long j) {
        DanmakuFrameDataMonitor danmakuFrameDataMonitor = this.LJIIIIZZ;
        long millis = TimeUnit.NANOSECONDS.toMillis(j);
        if (danmakuFrameDataMonitor.LJFF && danmakuFrameDataMonitor.LIZIZ.size() <= 3600) {
            long j2 = danmakuFrameDataMonitor.LIZLLL;
            if (j2 < 0) {
                danmakuFrameDataMonitor.LIZLLL = millis;
                return;
            }
            long j3 = millis - j2;
            danmakuFrameDataMonitor.LIZLLL = millis;
            if (4 > j3 || j3 >= 65) {
                return;
            }
            danmakuFrameDataMonitor.LIZIZ.add(Long.valueOf(j3));
            danmakuFrameDataMonitor.LIZJ += j3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[PHI: r2
      0x002a: PHI (r2v5 java.lang.Integer) = (r2v3 java.lang.Integer), (r2v2 java.lang.Integer) binds: [B:25:0x005c, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor.EventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDanmakuDiscard(com.bytedance.common.ultra.danmaku.model.IDanmakuItem r6) {
        /*
            r5 = this;
            java.lang.String r0 = "danmakuItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0X9n r4 = r5.LJFF
            long r2 = r4.LIZIZ
            r0 = 1
            long r2 = r2 + r0
            r4.LIZIZ = r2
            boolean r0 = r6 instanceof X.C0XAQ
            if (r0 == 0) goto L5a
            X.0XAQ r6 = (X.C0XAQ) r6
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = r6.LIZJ
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct r1 = r0.getExtra()
            r4 = 0
            r3 = 0
            if (r1 == 0) goto L5a
            java.lang.Integer r2 = r1.getStickerId()
            if (r2 == 0) goto L5b
            int r0 = r2.intValue()
            if (r0 <= 0) goto L5b
        L2a:
            java.lang.Integer r1 = r1.getStickerMaterialId()
            if (r1 == 0) goto L37
            int r0 = r1.intValue()
            if (r0 <= 0) goto L37
            r3 = r1
        L37:
            if (r2 == 0) goto L5a
            if (r3 == 0) goto L5a
            boolean r0 = com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPendantActivityAB.LIZ()
            if (r0 == 0) goto L5a
            X.0X9n r0 = r5.LJFF
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r0.LJI
            java.lang.Object r0 = r1.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L51
            int r4 = r0.intValue()
        L51:
            int r0 = r4 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r2, r0)
        L5a:
            return
        L5b:
            r2 = r3
            if (r1 == 0) goto L37
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat.onDanmakuDiscard(com.bytedance.common.ultra.danmaku.model.IDanmakuItem):void");
    }

    public final void LIZ(C848320X9n c848320X9n) {
        String parentAid;
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            parentAid = aweme.getAid();
        } else {
            parentAid = null;
        }
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(this.LIZLLL);
        if (videoHighLightIdsLIZ != null) {
            parentAid = videoHighLightIdsLIZ.getParentAid();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.getEventType());
        eventMapBuilderNewBuilder.appendParam("group_id", parentAid);
        eventMapBuilderNewBuilder.appendParam("danmaku_id_list", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.filterNotNull(c848320X9n.LIZLLL), Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, AFLambdaS378S0000000_20.get$arr$(120), 24, null));
        eventMapBuilderNewBuilder.appendParam("video_time_list", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.filterNotNull(c848320X9n.LIZLLL), Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, AFLambdaS378S0000000_20.get$arr$(BuildConfig.VERSION_CODE), 24, null));
        eventMapBuilderNewBuilder.appendParam("dissmissed_count", c848320X9n.LJ.size());
        C848310X9m.LIZJ(eventMapBuilderNewBuilder, this.LIZ);
        C848310X9m.LIZ(eventMapBuilderNewBuilder, this.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_impression", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat", "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat", "mobDanmakuImpression", "(Lcom/ss/android/ugc/aweme/feed/danmaku/ultra/compat/DanmakuStaticCompat$Statics;)Lcom/ss/android/ugc/aweme/feed/danmaku/ultra/compat/DanmakuStaticCompat$Statics;", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x03c6 A[PHI: r4
      0x03c6: PHI (r4v7 java.lang.Integer) = (r4v6 java.lang.Integer), (r4v9 java.lang.Integer), (r4v9 java.lang.Integer) binds: [B:111:0x03c2, B:65:0x0268, B:67:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0264 A[PHI: r4
      0x0264: PHI (r4v9 java.lang.Integer) = (r4v6 java.lang.Integer), (r4v5 java.lang.Integer) binds: [B:111:0x03c2, B:63:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor.EventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDanmakuShow(final com.bytedance.common.ultra.danmaku.model.IDanmakuItem r29) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuStaticCompat.onDanmakuShow(com.bytedance.common.ultra.danmaku.model.IDanmakuItem):void");
    }

    public final void LIZIZ(boolean z, boolean z2) {
        String aid;
        String aid2;
        Long l;
        boolean z3;
        String str;
        if (!z) {
            Aweme aweme = this.LIZLLL;
            Long lValueOf = Long.valueOf(this.LJFF.LIZ);
            DanmakuConfig danmakuConfig = this.LIZJ;
            Aweme aweme2 = this.LIZ.getAweme();
            String aid3 = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C14SQ.LIZ(aweme, lValueOf, Boolean.valueOf(danmakuConfig.LJFF(aid)));
            this.LJIIIIZZ.LIZ();
            C848320X9n c848320X9n = this.LJFF;
            if (c848320X9n.LIZ > 0) {
                this.LJFF = new C848320X9n(null);
                if (c848320X9n.LIZ > 0) {
                    if (DanmakuMaskV2AB.LIZ() && C13P4.LIZ(this.LIZLLL) && this.LIZ.modelType() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(this.LIZJ.LIZLLL.getValue(), Boolean.TRUE);
                    DanmakuConfig danmakuConfig2 = this.LIZJ;
                    Aweme aweme3 = this.LIZ.getAweme();
                    if (aweme3 != null) {
                        aid3 = aweme3.getAid();
                    }
                    if (danmakuConfig2.LJFF(aid3)) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DanmakuStaticCompat$mobResultDanmaku$1$1(c848320X9n, this, c848320X9n, z3, zAreEqual, str, null), 2, null);
                    return;
                }
                return;
            }
            if (z2) {
                HashMap<CharSequence, Long> map = C848330X9o.LIZ;
                DanmakuConfig danmakuConfig3 = this.LIZJ;
                Aweme aweme4 = this.LIZ.getAweme();
                if (aweme4 != null) {
                    aid2 = aweme4.getAid();
                } else {
                    aid2 = null;
                }
                Boolean boolValueOf = Boolean.valueOf(danmakuConfig3.LJFF(aid2));
                Long lValueOf2 = Long.valueOf(this.LIZIZ.danmakuTime().getVideoTime());
                Aweme aweme5 = this.LIZLLL;
                if (aweme5 != null) {
                    aid3 = aweme5.getAid();
                }
                String eventType = this.LIZ.getEventType();
                if (((Boolean) DanmakuErrorAb.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && lValueOf2 != null && aid3 != null && aid3.length() != 0 && aid3.length() != 0 && (l = C848330X9o.LJ.get(aid3)) != null && l.longValue() >= 0 && lValueOf2.longValue() - l.longValue() >= 1000 && lValueOf2.longValue() > 2000) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "empty");
                    eventMapBuilderNewBuilder.appendParam("aid", aid3);
                    eventMapBuilderNewBuilder.appendParam("cur_play_time", lValueOf2.longValue());
                    eventMapBuilderNewBuilder.appendParam("first_danmaku_offset", l.longValue());
                    eventMapBuilderNewBuilder.appendParam("time_diff", lValueOf2.longValue() - l.longValue());
                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_error_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuBusinessStatisticHelper", "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuBusinessStatisticHelper", "checkDanmakuEmptyError", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }
            C848320X9n c848320X9n2 = this.LJFF;
            c848320X9n2.LIZ = 0L;
            c848320X9n2.LIZIZ = 0L;
            c848320X9n2.LIZJ.clear();
            c848320X9n2.LIZLLL.clear();
            c848320X9n2.LJ.clear();
            c848320X9n2.LJFF.clear();
            c848320X9n2.LJI.clear();
        }
    }

    public DanmakuStaticCompat(C0XAI model, IDanmakuPlayer danmakuPlayer, DanmakuConfig danmakuConfig) {
        Video video;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(danmakuPlayer, "danmakuPlayer");
        Intrinsics.checkNotNullParameter(danmakuConfig, "danmakuConfig");
        this.LIZ = model;
        this.LIZIZ = danmakuPlayer;
        this.LIZJ = danmakuConfig;
        Aweme aweme = model.getAweme();
        this.LIZLLL = aweme;
        int iIntValue = 1;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            Integer numValueOf = Integer.valueOf(video.getDuration());
            if (numValueOf.intValue() > 0) {
                iIntValue = numValueOf.intValue();
            }
        }
        this.LJ = iIntValue;
        this.LJFF = new C848320X9n(null);
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(322));
        this.LJII = new C0X80();
        this.LJIIIIZZ = new DanmakuFrameDataMonitor();
    }
}
