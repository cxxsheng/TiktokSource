package com.bytedance.android.livesdk.livecommerce.promotion.card;

import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes7.dex */
public class LivePromotionCardArgument {
    public final BtmInfo LIZ;
    public final ILivePromotionCardContainerHandler LIZIZ;
    public final IDispatcherListener LIZJ;
    public final IReportEventIntercept LIZLLL;
    public final ECEventHistoryMap LJ;

    public static final class BtmInfo {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final String LJFF;
        public final String LJI;
        public final String LJII;
        public final String LJIIIIZZ;
        public final String LJIIIZ;
        public final String LJIIJ;
        public final boolean LJIIJJI;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, Boolean.valueOf(this.LJIIJJI)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BtmInfo) {
                return CheckNpe.checkEqual(((BtmInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LivePromotionCardArgument$BtmInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public final String getAddCartBtm() {
            return this.LIZIZ;
        }

        public final String getButtonBtm() {
            return this.LIZLLL;
        }

        public final String getGivenProductBtm() {
            return this.LJI;
        }

        public final String getGuideModuleBtm() {
            return this.LJIIIZ;
        }

        public final String getItemBtm() {
            return this.LIZ;
        }

        public final String getMatchingBtm() {
            return this.LJ;
        }

        public final String getPlaybackBtm() {
            return this.LJII;
        }

        public final String getSimpleSkuBtm() {
            return this.LJFF;
        }

        public final String getStepperBtm() {
            return this.LIZJ;
        }

        public final String appendIndexIfInList(KProperty1<BtmInfo, String> prop, int i) {
            Intrinsics.checkNotNullParameter(prop, "prop");
            if (this.LJIIJJI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(prop.get(this));
                sb.append("_i");
                sb.append(i);
                return StringBuilderCache.release(sb);
            }
            return prop.get(this);
        }

        public BtmInfo(String itemBtm, String addCartBtm, String stepperBtm, String buttonBtm, String matchingBtm, String simpleSkuBtm, String givenProductBtm, String playbackBtm, String aiTryonBtm, String guideModuleBtm, String hotAtmosphereBtm, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            guideModuleBtm = (i & 512) != 0 ? "c9204.d31984" : guideModuleBtm;
            hotAtmosphereBtm = (i & 1024) != 0 ? "c9204.d4334" : hotAtmosphereBtm;
            z = (i & 2048) != 0 ? false : z;
            Intrinsics.checkNotNullParameter(itemBtm, "itemBtm");
            Intrinsics.checkNotNullParameter(addCartBtm, "addCartBtm");
            Intrinsics.checkNotNullParameter(stepperBtm, "stepperBtm");
            Intrinsics.checkNotNullParameter(buttonBtm, "buttonBtm");
            Intrinsics.checkNotNullParameter(matchingBtm, "matchingBtm");
            Intrinsics.checkNotNullParameter(simpleSkuBtm, "simpleSkuBtm");
            Intrinsics.checkNotNullParameter(givenProductBtm, "givenProductBtm");
            Intrinsics.checkNotNullParameter(playbackBtm, "playbackBtm");
            Intrinsics.checkNotNullParameter(aiTryonBtm, "aiTryonBtm");
            Intrinsics.checkNotNullParameter(guideModuleBtm, "guideModuleBtm");
            Intrinsics.checkNotNullParameter(hotAtmosphereBtm, "hotAtmosphereBtm");
            this.LIZ = itemBtm;
            this.LIZIZ = addCartBtm;
            this.LIZJ = stepperBtm;
            this.LIZLLL = buttonBtm;
            this.LJ = matchingBtm;
            this.LJFF = simpleSkuBtm;
            this.LJI = givenProductBtm;
            this.LJII = playbackBtm;
            this.LJIIIIZZ = aiTryonBtm;
            this.LJIIIZ = guideModuleBtm;
            this.LJIIJ = hotAtmosphereBtm;
            this.LJIIJJI = z;
        }
    }

    public final BtmInfo getBtmInfo() {
        return this.LIZ;
    }

    public final ILivePromotionCardContainerHandler getContainerHandler() {
        return this.LIZIZ;
    }

    public final ECEventHistoryMap getHistoryMap() {
        return this.LJ;
    }

    public final IDispatcherListener getJumpDispatcherListener() {
        return this.LIZJ;
    }

    public final IReportEventIntercept getReportIntercept() {
        return this.LIZLLL;
    }

    public LivePromotionCardArgument(BtmInfo btmInfo, ILivePromotionCardContainerHandler containerHandler, IDispatcherListener iDispatcherListener, IReportEventIntercept iReportEventIntercept, ECEventHistoryMap historyMap) {
        Intrinsics.checkNotNullParameter(containerHandler, "containerHandler");
        Intrinsics.checkNotNullParameter(historyMap, "historyMap");
        this.LIZ = btmInfo;
        this.LIZIZ = containerHandler;
        this.LIZJ = iDispatcherListener;
        this.LIZLLL = iReportEventIntercept;
        this.LJ = historyMap;
    }
}
