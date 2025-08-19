package com.ss.android.ugc.aweme.lottie;

import X.InterfaceC1139450feG;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import android.animation.Animator;
import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS169S0101000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS30S0100001_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AnimationDelegate {
    public LottieAnimationView LIZIZ;
    public TextureViewSurfaceTextureListenerC2349141Gqj LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public final String LIZ = "OpenAnimationDelegate";
    public final CopyOnWriteArrayList<InterfaceC1139450feG> LJFF = new CopyOnWriteArrayList<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode ANIMAX;
        public static final Mode LOTTIE;
        public static final Mode UNKNOWN;

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode mode = new Mode("UNKNOWN", 0);
            UNKNOWN = mode;
            Mode mode2 = new Mode("ANIMAX", 1);
            ANIMAX = mode2;
            Mode mode3 = new Mode("LOTTIE", 2);
            LOTTIE = mode3;
            Mode[] modeArr = {mode, mode2, mode3};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    public final void LIZIZ() {
        LIZJ(new ALambdaS856S0100000_25(this, 214), new ALambdaS856S0100000_25(this, 215));
    }

    public final Context LIZLLL() {
        Context context;
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.LIZJ;
        if (textureViewSurfaceTextureListenerC2349141Gqj == null || (context = textureViewSurfaceTextureListenerC2349141Gqj.getContext()) == null) {
            LottieAnimationView lottieAnimationView = this.LIZIZ;
            if (lottieAnimationView != null) {
                return lottieAnimationView.getContext();
            }
            return null;
        }
        return context;
    }

    public final boolean LJ() {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.LIZJ;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            return textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJI();
        }
        LottieAnimationView lottieAnimationView = this.LIZIZ;
        if (lottieAnimationView != null) {
            return lottieAnimationView.isAnimating();
        }
        return false;
    }

    public final void LJFF() {
        ALog.i(this.LIZ, "pauseAnimation on delegate");
        LIZJ(new ALambdaS856S0100000_25(this, 216), new ALambdaS856S0100000_25(this, 217));
    }

    public final void LJI() {
        ALog.i(this.LIZ, "playAnimation on delegate");
        LIZJ(new ALambdaS856S0100000_25(this, 218), new ALambdaS856S0100000_25(this, 219));
    }

    public final void LJII() {
        ALog.i(this.LIZ, "release on delegate");
        LIZJ(null, new ALambdaS856S0100000_25(this, 220));
    }

    public final void LJIIJ() {
        LIZJ(new ALambdaS30S0100001_25(this, 0.0f, 2), new ALambdaS30S0100001_25(this, 0.0f, 3));
    }

    public final void LJIIJJI(int i) {
        LIZJ(new ALambdaS169S0101000_25(this, i, 1), new ALambdaS169S0101000_25(this, i, 2));
    }

    public final void LIZ(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZJ(new ALambdaS550S0200000_25(this, listener, 33), new ALambdaS550S0200000_25(this, listener, 34));
    }

    public final void LJIIIIZZ(String assetName) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAsset ");
        sb.append(assetName);
        ALog.i(str, StringBuilderCache.release(sb));
        LIZJ(new ALambdaS201S1100000_25(this, assetName, 4), new ALambdaS201S1100000_25(this, assetName, 5));
    }

    public final void LJIIIZ(String imageFolder) {
        Intrinsics.checkNotNullParameter(imageFolder, "imageFolder");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1setImageFolder ");
        sb.append(imageFolder);
        ALog.i(str, StringBuilderCache.release(sb));
        LIZJ(new ALambdaS201S1100000_25(this, imageFolder, 6), new ALambdaS201S1100000_25(this, imageFolder, 7));
    }

    public final void LIZJ(Function0<Unit> function0, Function0<Unit> function02) {
        if (this.LIZJ != null) {
            function02.invoke();
        } else {
            if (this.LIZIZ != null) {
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
            ALog.e(this.LIZ, "Both animax and lottie view instance not init yet!");
        }
    }
}
