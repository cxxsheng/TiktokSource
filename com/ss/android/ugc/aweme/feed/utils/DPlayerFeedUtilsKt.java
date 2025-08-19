package com.ss.android.ugc.aweme.feed.utils;

import X.C09DR;
import X.C1682790tmc;
import X.C1684210tou;
import X.C1690670tzK;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684230tow;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCacheBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.opt.NeedCheckAKSettings;
import com.ss.android.ugc.aweme.video.opt.ReuseSimVideoSettings;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DPlayerFeedUtilsKt {
    public static boolean LIZ;
    public static C1690670tzK LIZIZ;
    public static InterfaceC1684230tow LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static final ISimPlayer LJI() {
        ISimPlayer iSimPlayerLLIIJLIL = LJFF(null).LLIIJLIL();
        Intrinsics.checkNotNullExpressionValue(iSimPlayerLLIIJLIL, "getSimPlayer(...)");
        return iSimPlayerLLIIJLIL;
    }

    static {
        Lazy lazy = ReuseSimVideoSettings.LIZ;
        LIZLLL = ((Boolean) ReuseSimVideoSettings.LIZ.getValue()).booleanValue();
        Lazy lazy2 = NeedCheckAKSettings.LIZ;
        LJ = ((Boolean) NeedCheckAKSettings.LIZ.getValue()).booleanValue();
    }

    public static final C09DR LJ(IFeedViewHolder iFeedViewHolder) {
        Intrinsics.checkNotNullParameter(iFeedViewHolder, "<this>");
        return LIZLLL(iFeedViewHolder).getPlayer();
    }

    public static final String LJII(IFeedViewHolder iFeedViewHolder) {
        return LJIIIIZZ(iFeedViewHolder.getOriginalAweme());
    }

    public static final String LJIIIIZZ(Aweme aweme) {
        String aid;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static final void LJIILIIL(IFeedViewHolder iFeedViewHolder) {
        Intrinsics.checkNotNullParameter(iFeedViewHolder, "<this>");
        C1684210tou.LJFF(String.valueOf(System.identityHashCode(iFeedViewHolder)));
    }

    public static final void LJIIL(ISimPlayer feedSimPlayer) {
        Intrinsics.checkNotNullParameter(feedSimPlayer, "feedSimPlayer");
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.FEED_PLAYER);
        builderDSL.LJFF(new ALambdaS917S0100000_33(feedSimPlayer, 306));
        builderDSL.LJI(AFLambdaS391S0000000_33.get$arr$(137));
        builderDSL.LJII(AFLambdaS446S0000000_33.get$arr$(29));
        LIZJ = C1684210tou.LIZLLL(builderDSL.LIZJ());
    }

    public static final InterfaceC1684230tow LIZLLL(IFeedViewHolder iFeedViewHolder) {
        Intrinsics.checkNotNullParameter(iFeedViewHolder, "<this>");
        String key = String.valueOf(System.identityHashCode(iFeedViewHolder));
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, InterfaceC1684230tow> map = C1684210tou.LIZ;
        InterfaceC1684230tow interfaceC1684230tow = map.get(key);
        if (interfaceC1684230tow != null) {
            return interfaceC1684230tow;
        }
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            DPlayerLogger.LIZLLL("子线程创建client");
        }
        synchronized (iFeedViewHolder) {
            String key2 = String.valueOf(System.identityHashCode(iFeedViewHolder));
            Intrinsics.checkNotNullParameter(key2, "key");
            InterfaceC1684230tow interfaceC1684230tow2 = map.get(key2);
            if (interfaceC1684230tow2 != null) {
                return interfaceC1684230tow2;
            }
            return LIZJ(iFeedViewHolder);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.video.IPlayerManager LJFF(androidx.fragment.app.FragmentActivity r3) {
        /*
            if (r3 != 0) goto L64
            X.0jXl r1 = X.C1289150jXi.LIZIZ
            if (r1 == 0) goto L61
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.ClassNameOptConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
        Lb:
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto L56
            X.0jXl r1 = X.C1289150jXi.LIZIZ
            if (r1 == 0) goto L53
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.ClassNameOptConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
        L1a:
            boolean r0 = r1.LIZIZ()
            if (r0 == 0) goto L56
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            java.lang.ref.WeakReference r2 = r0.getCurrentActivityReference()
            if (r2 == 0) goto L69
            java.lang.Object r0 = r2.get()
            if (r0 == 0) goto L69
            android.util.Pair<java.lang.ref.WeakReference<android.app.Activity>, com.ss.android.ugc.aweme.video.IPlayerManager> r1 = X.C1665200tKF.LIZ
            if (r1 == 0) goto L41
            java.lang.Object r0 = r1.first
            if (r0 != r2) goto L41
            java.lang.Object r1 = r1.second
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = (com.ss.android.ugc.aweme.video.IPlayerManager) r1
        L3a:
            if (r1 == 0) goto L69
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3
            if (r0 != 0) goto L69
            return r1
        L41:
            java.lang.Object r0 = r2.get()
            android.app.Activity r0 = (android.app.Activity) r0
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = X.C1665200tKF.LIZ(r0)
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r2, r1)
            X.C1665200tKF.LIZ = r0
            goto L3a
        L53:
            X.0jXl r1 = X.C1289150jXi.LIZ
            goto L1a
        L56:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = X.C1665200tKF.LIZ(r0)
            goto L3a
        L61:
            X.0jXl r1 = X.C1289150jXi.LIZ
            goto Lb
        L64:
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = X.C1665200tKF.LIZ(r3)
            goto L3a
        L69:
            X.0tzK r0 = com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LIZIZ
            if (r0 != 0) goto L8a
            java.lang.Class<X.0tzK> r3 = X.C1690670tzK.class
            monitor-enter(r3)
            X.0tzK r0 = com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LIZIZ     // Catch: java.lang.Throwable -> L86
            if (r0 != 0) goto L89
            X.0tzK r2 = new X.0tzK     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "mainFeed"
            X.13Zk r0 = new X.13Zk     // Catch: java.lang.Throwable -> L86
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L86
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L86
            com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LIZIZ = r2     // Catch: java.lang.Throwable -> L86
            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.optQueueBuffer()     // Catch: java.lang.Throwable -> L86
            goto L89
        L86:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L89:
            monitor-exit(r3)
        L8a:
            X.0tzK r1 = com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LJFF(androidx.fragment.app.FragmentActivity):com.ss.android.ugc.aweme.video.IPlayerManager");
    }

    public static final InterfaceC1684230tow LIZJ(IFeedViewHolder iFeedViewHolder) {
        String aid;
        ISimPlayer value;
        String aid2;
        String desc;
        String eventType;
        String aid3;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Aweme aweme = iFeedViewHolder.getAweme();
        InterfaceC1684230tow interfaceC1684230tow = LIZJ;
        String desc2 = null;
        LIZJ = null;
        if (interfaceC1684230tow != null) {
            DClientConfig dClientConfigLJJIII = interfaceC1684230tow.LJJIII();
            VideoItemParams videoItemParams = iFeedViewHolder.getVideoItemParams();
            if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || (value = feedPlayerContext.LJIIJJI()) == null) {
                value = LJI();
            }
            dClientConfigLJJIII.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            dClientConfigLJJIII.LJIIIIZZ = value;
            C1682790tmc c1682790tmc = dClientConfigLJJIII.LJIIJ;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            c1682790tmc.LJII = aid2;
            C1682790tmc c1682790tmc2 = dClientConfigLJJIII.LJIIJ;
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            c1682790tmc2.LJIIIIZZ = desc;
            C1682790tmc c1682790tmc3 = dClientConfigLJJIII.LJIIJ;
            VideoItemParams videoItemParams2 = iFeedViewHolder.getVideoItemParams();
            if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                eventType = "default";
            }
            c1682790tmc3.getClass();
            c1682790tmc3.LJIIIZ = eventType;
            String key = String.valueOf(System.identityHashCode(iFeedViewHolder));
            Intrinsics.checkNotNullParameter(key, "key");
            C1684210tou.LIZ.put(key, interfaceC1684230tow);
            interfaceC1684230tow.LJJIII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("复用预创建client ,client id = ");
            sb.append(interfaceC1684230tow.LJJIII().LIZIZ);
            sb.append(" , aid = ");
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            sb.append(aid3);
            sb.append(" , desc = ");
            if (aweme != null) {
                desc2 = aweme.getDesc();
            }
            sb.append(desc2);
            StringBuilderCache.release(sb);
            return interfaceC1684230tow;
        }
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.FEED_PLAYER);
        builderDSL.LJFF(new ALambdaS506S0200000_33(iFeedViewHolder, aweme, 28));
        builderDSL.LJI(AFLambdaS391S0000000_33.get$arr$(134));
        builderDSL.LJII(AFLambdaS446S0000000_33.get$arr$(28));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("------createFeedClient------ : holder = ");
        sb2.append(iFeedViewHolder.getClass().getSimpleName());
        sb2.append(", hashCode = ");
        sb2.append(iFeedViewHolder.hashCode());
        sb2.append(", eventType = ");
        sb2.append(dClientConfigLIZJ.LJIIJ.LJIIIZ);
        sb2.append(", aid = ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(", desc = ");
        if (aweme != null) {
            desc2 = aweme.getDesc();
        }
        sb2.append(desc2);
        StringBuilderCache.release(sb2);
        return C1684210tou.LIZIZ(String.valueOf(System.identityHashCode(iFeedViewHolder)), dClientConfigLIZJ);
    }

    public static final boolean LJIIJJI(IFeedViewHolder iFeedViewHolder, Aweme aweme) {
        if (iFeedViewHolder != null && iFeedViewHolder.getAweme() != null && iFeedViewHolder.getFeedPlayerView() != null && iFeedViewHolder.getAweme() == aweme) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(C09DR dplayer, DashPlayInfo dashPlayInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(dplayer, "dplayer");
        String str3 = null;
        if (dashPlayInfo != null) {
            str = dashPlayInfo.LJ;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        if (dashPlayInfo != null) {
            str2 = dashPlayInfo.LJ;
            str3 = dashPlayInfo.LJ;
        } else {
            str2 = null;
        }
        return dplayer.LJJIIJ(str2, str3);
    }

    public static final boolean LJIIJ(Video video, FeedPlayCacheBean playCacheBean) {
        String sourceId;
        String aKVar;
        Intrinsics.checkNotNullParameter(playCacheBean, "playCacheBean");
        if (!LIZLLL) {
            return false;
        }
        SimVideo simVideoLIZLLL = playCacheBean.LIZLLL();
        Video videoLIZJ = playCacheBean.LIZJ();
        if (simVideoLIZLLL == null || videoLIZJ == null || video.hashCode() != videoLIZJ.hashCode() || (sourceId = video.getSourceId()) == null || sourceId.length() == 0) {
            return false;
        }
        if (LJ) {
            VideoUrlModel playAddrOrigin = video.getPlayAddrOrigin();
            String aKVar2 = null;
            if (playAddrOrigin != null) {
                aKVar = playAddrOrigin.getaK();
            } else {
                aKVar = null;
            }
            VideoUrlModel playAddrOrigin2 = videoLIZJ.getPlayAddrOrigin();
            if (playAddrOrigin2 != null) {
                aKVar2 = playAddrOrigin2.getaK();
            }
            if (!Intrinsics.areEqual(aKVar, aKVar2)) {
                return false;
            }
        }
        if (!Intrinsics.areEqual(video.getSourceId(), simVideoLIZLLL.getSourceId())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(X.C09DR r13, com.ss.android.ugc.aweme.feed.model.VideoUrlModel r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LIZ(X.09DR, com.ss.android.ugc.aweme.feed.model.VideoUrlModel):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0204 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r24, java.lang.String r25, androidx.fragment.app.Fragment r26) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, androidx.fragment.app.Fragment):java.lang.String");
    }
}
