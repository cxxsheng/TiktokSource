package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live;

import X.AbstractC2204671BAg;
import X.C0ME3;
import X.C1702050uHg;
import X.C1BA0;
import X.C1BB3;
import X.C2018607oj;
import X.C2204831BAw;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.dislike.DislikeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LiveCardUtilsForJingXuan {
    public static final /* synthetic */ int LIZ = 0;

    public static final class BigCardPlatformCardGenerator extends AbstractC2204671BAg {
        public final String LIZ = "live_big_card_for_jingxuan";

        @Override // X.AbstractC2204671BAg, X.InterfaceC2204751BAo
        public final boolean isFullSpan() {
            return true;
        }

        @Override // X.InterfaceC2204751BAo
        public final String getCardType() {
            return this.LIZ;
        }

        @Override // X.AbstractC2204671BAg
        public final void LIZJ(CardConfig.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.LJI(new ALambdaS877S0100000_46(this, 905));
        }

        @Override // X.InterfaceC2204751BAo
        public final boolean LIZIZ(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (LiveCardUtilsForJingXuan.LIZJ(aweme) && LiveCardUtilsForJingXuan.LIZIZ(aweme)) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC2204671BAg
        public final void LIZLLL(C2204831BAw builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.LIZIZ(this.LIZ, new C1BA0(C2CoverStrategy.FIXED, 0.5625f, 0.5625f));
            builder.LJIIIZ.put(new String[]{this.LIZ}[0], new Integer[]{0, 0, 0, 0});
        }
    }

    public static final class SmallLandscapeCardPlatformCardGenerator extends AbstractC2204671BAg {
        public final String LIZ = "live_small_landscape_card_for_jingxuan";

        @Override // X.AbstractC2204671BAg, X.InterfaceC2204751BAo
        public final boolean isFullSpan() {
            return false;
        }

        @Override // X.InterfaceC2204751BAo
        public final String getCardType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC2204751BAo
        public final boolean LIZIZ(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (LiveCardUtilsForJingXuan.LIZJ(aweme) && !LiveCardUtilsForJingXuan.LIZIZ(aweme) && !LiveCardUtilsForJingXuan.LIZLLL(aweme)) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC2204671BAg
        public final void LIZLLL(C2204831BAw builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            float fLIZ = LiveCardUtilsForJingXuan.LIZ(false);
            builder.LIZIZ(this.LIZ, new C1BA0(C2CoverStrategy.FIXED, fLIZ, fLIZ));
        }

        @Override // X.AbstractC2204671BAg
        public final void LIZJ(CardConfig.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.LJI(new ALambdaS877S0100000_46(this, 907));
            builder.LIZ(new String[]{this.LIZ}, AFLambdaS331S0000000_33.get$arr$(532));
        }
    }

    public static final class SmallPortraitCardPlatformCardGenerator extends AbstractC2204671BAg {
        public final String LIZ = "live_small_portrait_card_for_jingxuan";

        @Override // X.AbstractC2204671BAg, X.InterfaceC2204751BAo
        public final boolean isFullSpan() {
            return false;
        }

        @Override // X.InterfaceC2204751BAo
        public final String getCardType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC2204751BAo
        public final boolean LIZIZ(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (LiveCardUtilsForJingXuan.LIZJ(aweme) && !LiveCardUtilsForJingXuan.LIZIZ(aweme) && LiveCardUtilsForJingXuan.LIZLLL(aweme)) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC2204671BAg
        public final void LIZLLL(C2204831BAw builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            float fLIZ = LiveCardUtilsForJingXuan.LIZ(true);
            builder.LIZIZ(this.LIZ, new C1BA0(C2CoverStrategy.FIXED, fLIZ, fLIZ));
        }

        @Override // X.AbstractC2204671BAg
        public final void LIZJ(CardConfig.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.LJI(new ALambdaS877S0100000_46(this, 908));
            builder.LIZ(new String[]{this.LIZ}, AFLambdaS331S0000000_33.get$arr$(533));
        }
    }

    public static boolean LIZIZ(Aweme aweme) {
        return Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION);
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme.getAwemeType() == 101) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        IBaseStreamUrl streamUrl;
        IStreamUrlExtra extra;
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (streamUrl = liveRoom.getStreamUrl()) != null && (extra = streamUrl.getExtra()) != null && extra.getHeight() > extra.getWidth()) {
            return true;
        }
        return false;
    }

    public static void LJFF(C1BB3 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AFLambdaS436S0000000_23 aFLambdaS436S0000000_23 = AFLambdaS436S0000000_23.get$arr$(32);
        builder.getClass();
        builder.LIZIZ = new C2018607oj(aFLambdaS436S0000000_23);
    }

    public static float LIZ(boolean z) {
        float f;
        float f2;
        DuxWindowAdaptManager.INSTANCE.getClass();
        float f3 = DuxWindowAdaptManager.LJI(null).LIZJ;
        float f4 = 2;
        float fLJ = (f3 - (ExtKt.LJ(4) * 3)) / f4;
        float f5 = f3 / f4;
        if (z) {
            f = fLJ * 4;
            f2 = 3;
        } else {
            f = fLJ * 3;
            f2 = 4;
        }
        return (f / f2) / f5;
    }

    public static void LJ(DislikeConfig.Builder builder, C0ME3 pageContext) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(pageContext, 99);
        builder.getClass();
        builder.LJIIIIZZ = aLambdaS982S0100000_46;
    }
}
