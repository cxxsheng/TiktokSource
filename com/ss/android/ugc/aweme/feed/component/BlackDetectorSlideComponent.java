package com.ss.android.ugc.aweme.feed.component;

import X.C1690690tzM;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.blackinfodata.BlackInfoData;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BlackDetectorSlideComponent extends AbsFeedComponent {
    public long j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1659530tB6 f9814m;
    public int n;
    public int o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "BlackDetectorSlideComponent";
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.component.BlackDetectorSlideComponent$onViewCreated$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<BlackInfoData> {
        public AnonymousClass2(Object obj) {
            super(0, obj, BlackDetectorSlideComponent.class, "getSurfaceInfo", "getSurfaceInfo()Lcom/bytedance/qss/common/blackinfodata/BlackInfoData;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final BlackInfoData invoke() {
            return ((BlackDetectorSlideComponent) this.receiver).LJJZ();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.component.BlackDetectorSlideComponent$onViewCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<BlackInfoData> {
        public AnonymousClass1(Object obj) {
            super(0, obj, BlackDetectorSlideComponent.class, "getBlackDetectorInfos", "getBlackDetectorInfos()Lcom/bytedance/qss/common/blackinfodata/BlackInfoData;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final BlackInfoData invoke() {
            boolean z;
            String strRelease;
            String str;
            int i;
            int i2;
            int i3;
            BlackDetectorSlideComponent blackDetectorSlideComponent = (BlackDetectorSlideComponent) this.receiver;
            blackDetectorSlideComponent.getClass();
            BlackInfoData blackInfoDataLJJZ = blackInfoData;
            BlackInfoData blackInfoData = new BlackInfoData(true, -1, -1, -1, -1, -1, -1, -1, true, true, true, -1, -1, -1, "", "", false, "");
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                blackInfoDataLJJZ.setNetworkAvailable(false);
            } else {
                blackInfoDataLJJZ = blackDetectorSlideComponent.LJJZ();
                FeedPlayerWrapperV3 feedPlayerWrapperV3 = (FeedPlayerWrapperV3) C1690690tzM.LIZJ();
                blackInfoDataLJJZ.setPlayerInfoProviderPrepared(feedPlayerWrapperV3.isPrepared());
                blackInfoDataLJJZ.setPlayerInfoProviderPlaying(feedPlayerWrapperV3.isPlaying());
                if (feedPlayerWrapperV3.getVideoInfo() != null) {
                    IPlayer.VideoInfo videoInfo = feedPlayerWrapperV3.getVideoInfo();
                    if (videoInfo != null) {
                        i = videoInfo.width;
                    } else {
                        i = 0;
                    }
                    blackInfoDataLJJZ.setVideoInfoWidth(i);
                    if (videoInfo != null) {
                        i2 = videoInfo.height;
                    } else {
                        i2 = 0;
                    }
                    blackInfoDataLJJZ.setVideoInfoHeight(i2);
                    if (videoInfo != null) {
                        i3 = videoInfo.LJI;
                    } else {
                        i3 = 0;
                    }
                    blackInfoDataLJJZ.setVideoInfoHWDecErrReason(i3);
                    z = true;
                } else {
                    z = false;
                }
                blackInfoDataLJJZ.setVideoInfoNotNull(z);
                String str2 = "";
                if (blackInfoDataLJJZ.isPlayerInfoProviderPrepared()) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append("player is not prepared\n");
                    strRelease = StringBuilderCache.release(sb);
                }
                if (!blackInfoDataLJJZ.isPlayerInfoProviderPlaying()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("player is not playing\n");
                    strRelease = StringBuilderCache.release(sb2);
                }
                if (blackInfoDataLJJZ.isVideoInfoNotNull()) {
                    if (blackInfoDataLJJZ.getVideoInfoWidth() == 0 || blackInfoDataLJJZ.getVideoInfoHeight() == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append("videoInfo is invalid,width:");
                        sb3.append(blackInfoDataLJJZ.getVideoInfoWidth());
                        sb3.append(",height:");
                        sb3.append(blackInfoDataLJJZ.getVideoInfoHeight());
                        sb3.append('\n');
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    if (blackInfoDataLJJZ.getVideoInfoHWDecErrReason() != 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("videoInfo hwDecErrReason is ");
                        sb4.append(blackInfoDataLJJZ.getVideoInfoHWDecErrReason());
                        sb4.append('\n');
                        strRelease = StringBuilderCache.release(sb4);
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease);
                    sb5.append("videoInfo is null");
                    strRelease = StringBuilderCache.release(sb5);
                }
                String string = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getPlayerType().toString();
                if (string == null) {
                    string = "";
                }
                blackInfoDataLJJZ.setPlayerType(string);
                IPlayer.VideoInfo videoInfo2 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getVideoInfo();
                if (videoInfo2 != null && (str = videoInfo2.LJIIIZ) != null) {
                    str2 = str;
                }
                blackInfoDataLJJZ.setTraceId(str2);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(blackInfoDataLJJZ.getSomeErrorInfo());
                sb6.append(strRelease);
                blackInfoDataLJJZ.setSomeErrorInfo(StringBuilderCache.release(sb6));
                if (blackInfoDataLJJZ.getSomeErrorInfo().length() > 0) {
                    blackInfoDataLJJZ.setGetSomeErrorInfo(true);
                    return blackInfoDataLJJZ;
                }
            }
            return blackInfoDataLJJZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7 A[PHI: r1
      0x00a7: PHI (r1v4 android.view.View) = (r1v13 android.view.View), (r1v14 android.view.View) binds: [B:30:0x00a5, B:28:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.qss.common.blackinfodata.BlackInfoData LJJZ() {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.component.BlackDetectorSlideComponent.LJJZ():com.bytedance.qss.common.blackinfodata.BlackInfoData");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlackDetectorSlideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = 2;
        this.f9814m = feedContext;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 294));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:15|(1:26)(23:19|(1:21)|22|(1:24)|25|92|28|(1:30)(1:34)|31|(2:33|35)|36|(1:38)|94|41|(1:43)(1:47)|44|(2:46|48)|49|(2:51|54)|55|(2:59|(1:80)(8:66|90|67|(1:69)(1:73)|70|(2:72|74)|75|(2:77|81)))|82|(1:99)(2:85|86))|27|22|(0)|25|92|28|(0)(0)|31|(0)|36|(0)|94|41|(0)(0)|44|(0)|49|(0)|55|(3:57|59|(1:80)(0))|82|(1:99)(1:98)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0081, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.f.com3.BlackDetectorSlideComponent", "ovcr", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a3, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.f.com3.BlackDetectorSlideComponent", "ovcr", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068 A[Catch: all -> 0x0081, TryCatch #1 {all -> 0x0081, blocks: (B:28:0x005c, B:30:0x0068, B:31:0x006c, B:36:0x0074), top: B:92:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091 A[Catch: all -> 0x00a2, TryCatch #2 {all -> 0x00a2, blocks: (B:41:0x0085, B:43:0x0091, B:44:0x0095, B:49:0x009d), top: B:94:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.component.BlackDetectorSlideComponent.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
