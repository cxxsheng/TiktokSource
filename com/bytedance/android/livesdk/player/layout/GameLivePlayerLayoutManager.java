package com.bytedance.android.livesdk.player.layout;

import X.C0ZP4;
import X.C183O;
import X.C1HOT;
import X.C1HOY;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes16.dex */
public final class GameLivePlayerLayoutManager implements ILivePlayerLayoutManager {
    public ILivePlayerPosition a;
    public GameMode b;
    public C0ZP4 c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(60));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(206));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(92));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(543));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(542));

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GameMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameMode[] $VALUES;
        public static final GameMode DISPLAY_RATIO;
        public static final GameMode DISPLAY_RATIO_FOR_FOLD_LARGE;
        public static final GameMode FOLD_SCREEN_STICKER_DEFAULT;
        public static final GameMode HORIZONTAL_FLOW;
        public static final GameMode LANDSCAPE_BOTTOM_EXTRA;
        public static final GameMode LARGE_PORTRAIT;
        public static final GameMode PORTRAIT_COMPLETE;
        public static final GameMode SCREEN_PORTRAIT;

        public static EnumEntries<GameMode> getEntries() {
            return $ENTRIES;
        }

        public static GameMode[] values() {
            return (GameMode[]) $VALUES.clone();
        }

        static {
            GameMode gameMode = new GameMode("SCREEN_PORTRAIT", 0);
            SCREEN_PORTRAIT = gameMode;
            GameMode gameMode2 = new GameMode("DISPLAY_RATIO", 1);
            DISPLAY_RATIO = gameMode2;
            GameMode gameMode3 = new GameMode("PORTRAIT_COMPLETE", 2);
            PORTRAIT_COMPLETE = gameMode3;
            GameMode gameMode4 = new GameMode("LARGE_PORTRAIT", 3);
            LARGE_PORTRAIT = gameMode4;
            GameMode gameMode5 = new GameMode("LANDSCAPE_BOTTOM_EXTRA", 4);
            LANDSCAPE_BOTTOM_EXTRA = gameMode5;
            GameMode gameMode6 = new GameMode("DISPLAY_RATIO_FOR_FOLD_LARGE", 5);
            DISPLAY_RATIO_FOR_FOLD_LARGE = gameMode6;
            GameMode gameMode7 = new GameMode("FOLD_SCREEN_STICKER_DEFAULT", 6);
            FOLD_SCREEN_STICKER_DEFAULT = gameMode7;
            GameMode gameMode8 = new GameMode("HORIZONTAL_FLOW", 7);
            HORIZONTAL_FLOW = gameMode8;
            GameMode[] gameModeArr = {gameMode, gameMode2, gameMode3, gameMode4, gameMode5, gameMode6, gameMode7, gameMode8};
            $VALUES = gameModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameModeArr);
        }

        public static GameMode valueOf(String str) {
            return (GameMode) Enum.valueOf(GameMode.class, str);
        }

        public GameMode(String str, int i) {
        }
    }

    public static C1HOT LJIIIIZZ() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.getGameStickerServiceV2();
        }
        return null;
    }

    public final GameLivePlayerDisplayRatioConfig LIZJ() {
        return (GameLivePlayerDisplayRatioConfig) this.f.getValue();
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GAME_MODE_");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        this.a = null;
        this.b = null;
        C1HOY c1hoyLJII = LJII(this.c);
        if (c1hoyLJII != null) {
            C183O c183o = (C183O) c1hoyLJII;
            c183o.JZ0(null);
            c183o.el1(null);
            c183o.B81(null);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        this.a = playPosition;
    }

    public static C1HOY LJII(C0ZP4 c0zp4) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        if (c0zp4 != null) {
            strLIZ = c0zp4.LIZ();
        } else {
            strLIZ = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(strLIZ, "feed_preview", false, 2, null)) {
            C1HOT c1hotLJIIIIZZ = LJIIIIZZ();
            if (c1hotLJIIIIZZ == null) {
                return null;
            }
            return c1hotLJIIIIZZ.LJFF(GameStickerScene.PREVIEW);
        }
        if (c0zp4 != null) {
            strLIZ2 = c0zp4.LIZ();
        } else {
            strLIZ2 = null;
        }
        if (!StringsKt__StringsJVMKt.equals$default(strLIZ2, "inner_draw", false, 2, null)) {
            if (c0zp4 != null) {
                strLIZ3 = c0zp4.LIZ();
            } else {
                strLIZ3 = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(strLIZ3, "live_detail_room", false, 2, null)) {
                return null;
            }
        }
        C1HOT c1hotLJIIIIZZ2 = LJIIIIZZ();
        if (c1hotLJIIIIZZ2 == null) {
            return null;
        }
        return c1hotLJIIIIZZ2.LJFF(GameStickerScene.ENTER);
    }

    public final int LIZLLL(LivePlayerLayoutContext livePlayerLayoutContext) {
        IStreamUrlExtra extra;
        Integer numValueOf;
        Integer numValueOf2 = Integer.valueOf(livePlayerLayoutContext.getVideoHeight());
        if (numValueOf2.intValue() <= 0 && ((Boolean) this.h.getValue()).booleanValue() && 0 == 0) {
            IBaseStreamUrl iBaseStreamUrl = livePlayerLayoutContext.LJIILJJIL;
            if (iBaseStreamUrl != null && (extra = iBaseStreamUrl.getExtra()) != null && (numValueOf = Integer.valueOf(extra.getHeight())) != null) {
                return numValueOf.intValue();
            }
            return livePlayerLayoutContext.getVideoHeight();
        }
        return numValueOf2.intValue();
    }

    public final int LJ(LivePlayerLayoutContext livePlayerLayoutContext) {
        IStreamUrlExtra extra;
        Integer numValueOf;
        Integer numValueOf2 = Integer.valueOf(livePlayerLayoutContext.getVideoWidth());
        if (numValueOf2.intValue() <= 0 && ((Boolean) this.h.getValue()).booleanValue() && 0 == 0) {
            IBaseStreamUrl iBaseStreamUrl = livePlayerLayoutContext.LJIILJJIL;
            if (iBaseStreamUrl != null && (extra = iBaseStreamUrl.getExtra()) != null && (numValueOf = Integer.valueOf(extra.getWidth())) != null) {
                return numValueOf.intValue();
            }
            return livePlayerLayoutContext.getVideoWidth();
        }
        return numValueOf2.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<X.C903150ZOk, X.C0ZP7> LJFF(com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r9) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.GameLivePlayerLayoutManager.LJFF(com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7 A[PHI: r10
      0x01a7: PHI (r10v1 boolean) = (r10v0 boolean), (r10v3 boolean) binds: [B:135:0x01a3, B:38:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0144  */
    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldDeal(java.lang.String r13, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r14) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.GameLivePlayerLayoutManager.shouldDeal(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.String r18, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r19) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.GameLivePlayerLayoutManager.LJI(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):void");
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        LJI(from, layoutContext);
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        LJI(from, layoutContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r5, int r6, int r7) {
        /*
            boolean r0 = r5.isFoldScreenFullType()
            r1 = 0
            if (r0 == 0) goto L71
            X.0ZOr r0 = r5.LJIL
            if (r0 == 0) goto L71
            X.1HOT r0 = LJIIIIZZ()
            if (r0 == 0) goto L71
            r0.LIZLLL()
            X.0ZOv r3 = X.C903260ZOv.LIZ
            X.0ZOr r2 = r5.LJIL
            int r0 = r5.getContainerWidth()
            r5.getContainerHeight()
            kotlin.Pair r0 = r3.LIZIZ(r2, r0)
            if (r0 == 0) goto L71
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
        L2f:
            int r3 = r5.getContainerHeight()
            int r0 = r5.getTopViewHeightPx()
            int r3 = r3 - r0
            r0 = 1112539136(0x42500000, float:52.0)
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIIZ(r0)
            int r0 = (int) r0
            int r3 = r3 - r0
            int r0 = r5.getContainerWidth()
            int r0 = r0 * r6
            float r2 = (float) r0
            float r0 = (float) r7
            float r2 = r2 / r0
            float r0 = (float) r4
            float r2 = r2 + r0
            float r0 = (float) r3
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L63
            int r0 = r5.getContainerHeight()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L63
            int r0 = r5.getContainerHeight()
            float r1 = (float) r0
            float r1 = r1 - r2
            r0 = 2
            float r0 = (float) r0
            float r1 = r1 / r0
            int r1 = (int) r1
        L62:
            return r1
        L63:
            int r0 = r5.getContainerHeight()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L62
            int r1 = r5.getTopViewHeightPx()
            return r1
        L71:
            r4 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.GameLivePlayerLayoutManager.LIZIZ(com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext, int, int):int");
    }
}
