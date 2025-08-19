package com.ss.android.ugc.aweme.pad_impl.performance.ability.impl;

import X.C0USN;
import X.C13J7;
import X.C13SN;
import X.C1671410tUG;
import X.C1699130uCy;
import X.C20133813jR;
import X.C786830Un0;
import X.InterfaceC20054213Rx;
import X.InterfaceC20132813jH;
import X.InterfaceC789930Us0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.performance.base.NetworkRecorder;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadGoldenHouseBufferingExperiment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GoldenHouseBufferingAbility implements InterfaceC789930Us0<Unit>, InterfaceC20054213Rx, InterfaceC20132813jH {
    public static final /* synthetic */ int LJ = 0;
    public int LIZIZ;
    public int LIZJ = UserPublishActiveness.INVALID_VALUE;
    public final GoldenHouseBufferingAbility$preloadStatusMap$1 LIZLLL = new GoldenHouseBufferingAbility$preloadStatusMap$1();

    @Override // X.InterfaceC789930Us0
    public final void LIZ() {
    }

    @Override // X.InterfaceC789930Us0
    public final void invoke() {
        Lazy lazy = PadGoldenHouseBufferingExperiment.LIZIZ;
        if (!((C0USN) lazy.getValue()).LIZ()) {
            return;
        }
        List<C786830Un0> list = NetworkRecorder.LIZ;
        if (1 - NetworkRecorder.LIZ(((C0USN) lazy.getValue()).LIZJ()) > ((C0USN) lazy.getValue()).LIZLLL()) {
            AFLambdaS338S0000000_40.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W);
            return;
        }
        AFLambdaS338S0000000_40.get$arr$(721);
        C13J7.LIZ().LJJJJIZL(this);
        C20133813jR c20133813jR = C20133813jR.LIZ;
        Intrinsics.checkNotNullParameter(this, "monitor");
        ((ArrayList) C20133813jR.LJ).add(this);
    }

    @Override // X.InterfaceC20054213Rx
    public final void LIZJ(C13SN info) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(info, "info");
        new ALambdaS871S0100000_40(info, 211);
        GoldenHouseBufferingAbility$preloadStatusMap$1 goldenHouseBufferingAbility$preloadStatusMap$1 = this.LIZLLL;
        String str = info.LIZ;
        Integer num = (Integer) goldenHouseBufferingAbility$preloadStatusMap$1.get((Object) str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        goldenHouseBufferingAbility$preloadStatusMap$1.put(str, Integer.valueOf(iIntValue | 1));
    }

    @Override // X.InterfaceC20054213Rx
    public final void LIZLLL(C13SN info) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(info, "info");
        new ALambdaS871S0100000_40(info, 210);
        GoldenHouseBufferingAbility$preloadStatusMap$1 goldenHouseBufferingAbility$preloadStatusMap$1 = this.LIZLLL;
        String str = info.LIZ;
        Integer num = (Integer) goldenHouseBufferingAbility$preloadStatusMap$1.get((Object) str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        goldenHouseBufferingAbility$preloadStatusMap$1.put(str, Integer.valueOf(iIntValue));
    }

    @Override // X.InterfaceC20132813jH
    public final void LIZIZ(int i, int i2, Aweme aweme, Aweme aweme2) {
        String str;
        C20133813jR longBlockListener = C20133813jR.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(longBlockListener, "longBlockListener");
        if (i2 < this.LIZJ) {
            AFLambdaS338S0000000_40.get$arr$(722);
            this.LIZIZ = 0;
            this.LIZJ = i2;
        }
        int i3 = this.LIZIZ;
        if (i <= i3) {
            AFLambdaS338S0000000_40.get$arr$(723);
            return;
        }
        this.LIZIZ = Math.max(i3, i);
        new ALambdaS565S0200000_40(aweme, this, 22);
        if (aweme2 != null && aweme2.isCanPlay() && !GoldenHouse.LIZ().LJIL(aweme2.getAid()) && !C1699130uCy.LJIIIIZZ(aweme2) && !aweme2.isAd() && !C1671410tUG.LIZLLL(aweme2) && !aweme2.isLive()) {
            Integer num = (Integer) this.LIZLLL.get((Object) aweme2.getAid());
            if (num == null) {
                new ALambdaS871S0100000_40(aweme2, 213);
            } else if (num.intValue() == 1) {
                new ALambdaS871S0100000_40(aweme2, 212);
                return;
            } else if (num.intValue() == 0) {
                new ALambdaS871S0100000_40(aweme2, 214);
            }
            final int iLJII = GoldenHouse.LIZ().LJII();
            new Function0<String>() { // from class: com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.GoldenHouseBufferingAbility$onFeedChanged$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("try open golden house, available cache video count [");
                    sb.append(iLJII);
                    sb.append(']');
                    return StringBuilderCache.release(sb);
                }
            };
            if (iLJII > 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_acquire_g_house_success", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", str)), "com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.GoldenHouseBufferingAbility", "com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.GoldenHouseBufferingAbility", "onFeedChanged", "(IILcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/cache/goldhouse/monitor/ILongBlockListener;)V", "0");
            longBlockListener.LJFF(BlockType.NextNotReady, true);
            return;
        }
        AFLambdaS338S0000000_40.get$arr$(724);
    }
}
