package com.ss.android.ugc.aweme.feed.prepullstream;

import X.C0ZTC;
import X.C0ZTJ;
import X.C0ZTO;
import X.C0ZUV;
import X.C0ZUW;
import X.C209800kf;
import X.C912940Zkv;
import X.InterfaceC904640ZUd;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.impl.VrPerviewEffectInitilizer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.UnifyStrategyOuterService;
import com.ss.android.ugc.aweme.live.pullstream.LivePreviewPrePullStrategy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PrePullStreamPreviewContext implements InterfaceC904640ZUd {
    public final Room LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC904640ZUd
    public final ILivePlayerClient LIZIZ() {
        return LIZJ();
    }

    public final ILivePlayerClient LIZJ() {
        return (ILivePlayerClient) this.LIZIZ.getValue();
    }

    public final String LIZLLL() {
        ILive live;
        C0ZTJ strategyOuterService;
        C0ZUV c0zuv;
        ILiveMiscService iLiveMiscServiceLIZJ;
        String multiStreamDefaultQualitySdkKey = this.LIZ.getMultiStreamDefaultQualitySdkKey();
        if (multiStreamDefaultQualitySdkKey == null) {
            multiStreamDefaultQualitySdkKey = "origin";
        }
        if (C0ZTO.LIZ) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                iLiveOuterServiceLLLLLLIL.getStrategyOuterService();
                strategyOuterService = UnifyStrategyOuterService.LIZ;
                if (strategyOuterService != null || (c0zuv = strategyOuterService.LIZLLL(this.LIZ, multiStreamDefaultQualitySdkKey)) == null) {
                }
            }
            c0zuv = new C0ZUV(multiStreamDefaultQualitySdkKey, "4", null, 12);
        } else {
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null && (live = iLiveOuterServiceLLLLLLIL2.getLive()) != null) {
                strategyOuterService = live.getStrategyOuterService();
                if (strategyOuterService != null) {
                }
            }
            c0zuv = new C0ZUV(multiStreamDefaultQualitySdkKey, "4", null, 12);
        }
        if (this.LIZ.isMergeVSRoom() && Intrinsics.areEqual(c0zuv.LIZIZ, ProfileManager.VERSION) && (iLiveMiscServiceLIZJ = C912940Zkv.LIZJ()) != null) {
            iLiveMiscServiceLIZJ.setLiveProperties("live_vs_use_default_resolution", Boolean.FALSE);
        }
        return c0zuv.LIZ;
    }

    public PrePullStreamPreviewContext(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 673));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(818));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(819));
    }

    @Override // X.InterfaceC904640ZUd
    public final boolean LIZ(LivePreviewPrePullStrategy strategy) {
        int i;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (this.LIZ.getId() <= 0) {
            C0ZUW c0zuw = C0ZUW.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room : <0,");
            sb.append(this.LIZ.getCompoundStreamData());
            c0zuw.log(StringBuilderCache.release(sb));
            return false;
        }
        if (this.LIZ.getCompoundStreamData() == null) {
            C0ZUW.LIZ.log("getCompoundStreamData : null");
            return false;
        }
        if (C209800kf.LIZ) {
            LIZJ().setApplicationContext(AppContextManager.INSTANCE.getApplicationContext());
        }
        try {
            LiveRequest.Builder builder = new LiveRequest.Builder();
            String compoundStreamData = this.LIZ.getCompoundStreamData();
            Intrinsics.checkNotNullExpressionValue(compoundStreamData, "getCompoundStreamData(...)");
            builder.streamData(compoundStreamData);
            LiveMode streamType = this.LIZ.getStreamType();
            Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
            builder.LIZJ(C0ZTC.LIZ(streamType));
            String triggerType = strategy.getTrigger();
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            builder.LIZJ = triggerType;
            builder.LJI = true;
            builder.mute(true);
            if (this.LIZ.isCompoundScene()) {
                i = 1;
            } else if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
                i = 2;
            } else {
                i = 0;
            }
            builder.LJIILJJIL = i;
            String strLIZLLL = LIZLLL();
            if (LIZLLL().length() > 0 && strLIZLLL != null) {
                builder.LIZIZ(LIZLLL());
            }
            LiveRequest liveRequestBuild = builder.build();
            new VrPerviewEffectInitilizer().LIZ(LIZJ(), liveRequestBuild, this.LIZ);
            if (this.LIZ.isMergeVSRoom()) {
                LIZJ().registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("is_vs", 1, 1));
            }
            ILivePlayerClient iLivePlayerClientLIZJ = LIZJ();
            IPlayerFeature.LIZ.getClass();
            iLivePlayerClientLIZJ.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("preview_pre_pull_stream"));
            LIZJ().stream(liveRequestBuild, new ALambdaS906S0100000_22(this, 363));
            LIZJ().mute("PrePullStreamPreviewContext.prePullStreamForPreview");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre94.pre95", "pre1pulstr1fopre4", "java/lang/Exception", ProfileManager.VERSION);
            C0ZUW c0zuw2 = C0ZUW.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" Error: ");
            sb2.append(e.getMessage());
            c0zuw2.log(StringBuilderCache.release(sb2));
            return false;
        }
    }
}
