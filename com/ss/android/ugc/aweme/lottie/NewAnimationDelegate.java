package com.ss.android.ugc.aweme.lottie;

import X.C1135840fYR;
import X.C1139460feH;
import X.InterfaceC1139450feG;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS138S0110000_25;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS169S0101000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes19.dex */
public final class NewAnimationDelegate {
    public Lambda LIZ;
    public LottieAnimationView LIZJ;
    public TextureViewSurfaceTextureListenerC2349141Gqj LIZLLL;
    public String LJ;
    public float LJFF;
    public boolean LJI;
    public final String LIZIZ = "OpenAnimationDelegate";
    public final CopyOnWriteArrayList<InterfaceC1139450feG> LJII = new CopyOnWriteArrayList<>();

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
        LIZJ(new ALambdaS856S0100000_25(this, 221), new ALambdaS856S0100000_25(this, 222));
    }

    public final float LIZLLL() {
        LottieAnimationView lottieAnimationView = this.LIZJ;
        if (lottieAnimationView != null) {
            Intrinsics.checkNotNull(lottieAnimationView);
            return lottieAnimationView.getMaxFrame();
        }
        if (this.LIZLLL != null) {
            return this.LJFF;
        }
        return 0.0f;
    }

    public final void LJ() {
        ALog.i(this.LIZIZ, "playAnimation on delegate");
        LIZJ(new ALambdaS856S0100000_25(this, 223), new ALambdaS856S0100000_25(this, 224));
    }

    public final void LJFF() {
        ALog.i(this.LIZIZ, "release on delegate");
        LIZJ(null, new ALambdaS856S0100000_25(this, 225));
    }

    public final void LJI() {
        LIZJ(new ALambdaS856S0100000_25(this, 226), new ALambdaS856S0100000_25(this, 227));
    }

    public final void LJIIIZ(int i) {
        LIZJ(new ALambdaS169S0101000_25(this, i, 3), new ALambdaS169S0101000_25(this, i, 4));
    }

    public final void LJIIL(int i) {
        LIZJ(new ALambdaS169S0101000_25(this, i, 5), new ALambdaS169S0101000_25(this, i, 6));
    }

    public final void LIZ(C1135840fYR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZJ(new ALambdaS550S0200000_25(this, listener, 35), new ALambdaS550S0200000_25(this, listener, 36));
    }

    public final void LJII(TextureViewSurfaceTextureListenerC2349141Gqj animaxView) {
        Intrinsics.checkNotNullParameter(animaxView, "animaxView");
        this.LIZLLL = animaxView;
        animaxView.setAutoPlay(true);
        ((CopyOnWriteArrayList) animaxView.f4926m.LIZIZ.LIZIZ).add(new C1139460feH() { // from class: X.0feC
            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZ(C1139500feL c1139500feL) {
                ALog.i(this.LIZ.LIZIZ, "onRepeat");
                Iterator<InterfaceC1139450feG> it = this.LIZ.LJII.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZIZ(C1139500feL c1139500feL) {
                ALog.i(this.LIZ.LIZIZ, "onComplete");
                Iterator<InterfaceC1139450feG> it = this.LIZ.LJII.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJFF(C1139500feL c1139500feL) {
                ALog.i(this.LIZ.LIZIZ, "onCancel");
                Iterator<InterfaceC1139450feG> it = this.LIZ.LJII.iterator();
                while (it.hasNext()) {
                    it.next().LJFF(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJI(C1139500feL c1139500feL) {
                ALog.i(this.LIZ.LIZIZ, "onStart");
                Iterator<InterfaceC1139450feG> it = this.LIZ.LJII.iterator();
                while (it.hasNext()) {
                    it.next().LJI(c1139500feL);
                }
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZJ(C1139470feI c1139470feI) {
                String strLIZ;
                ALog.i(this.LIZ.LIZIZ, "onError");
                Iterator<InterfaceC1139450feG> it = this.LIZ.LJII.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(c1139470feI);
                }
                if (c1139470feI != null) {
                    strLIZ = c1139470feI.LIZ();
                } else {
                    strLIZ = null;
                }
                ?? r1 = this.LIZ.LIZ;
                if (r1 != 0) {
                    r1.invoke(Boolean.FALSE, strLIZ);
                }
                NewAnimationDelegate newAnimationDelegate = this.LIZ;
                newAnimationDelegate.LIZ = null;
                String str = newAnimationDelegate.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lottie ob: load lottie failed, error=");
                sb.append(strLIZ);
                ALog.e(str, StringBuilderCache.release(sb));
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJ(C1139500feL c1139500feL) {
                float fFloatValue;
                ALog.i(this.LIZ.LIZIZ, "onReady");
                Iterator<InterfaceC1139450feG> it = this.LIZ.LJII.iterator();
                while (it.hasNext()) {
                    it.next().LJ(c1139500feL);
                }
                NewAnimationDelegate newAnimationDelegate = this.LIZ;
                newAnimationDelegate.LJI = true;
                if (c1139500feL != null) {
                    Object obj = c1139500feL.LIZ.get("current");
                    float fFloatValue2 = -1.0f;
                    if (obj instanceof Number) {
                        fFloatValue = ((Number) obj).floatValue();
                    } else {
                        fFloatValue = -1.0f;
                    }
                    Object obj2 = c1139500feL.LIZ.get("total");
                    if (obj2 instanceof Number) {
                        fFloatValue2 = ((Number) obj2).floatValue();
                    }
                    newAnimationDelegate.LJFF = fFloatValue + fFloatValue2;
                }
                ?? r2 = this.LIZ.LIZ;
                if (r2 != 0) {
                    r2.invoke(Boolean.TRUE, null);
                }
                this.LIZ.LIZ = null;
            }
        });
    }

    public final void LJIIJ(String imageFolder) {
        Intrinsics.checkNotNullParameter(imageFolder, "imageFolder");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1setImageFolder ");
        sb.append(imageFolder);
        ALog.i(str, StringBuilderCache.release(sb));
        LIZJ(new ALambdaS201S1100000_25(this, imageFolder, 8), new ALambdaS201S1100000_25(this, imageFolder, 9));
    }

    public final void LJIIJJI(boolean z) {
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1setLoop ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        LIZJ(new ALambdaS138S0110000_25(z, this, 0), new ALambdaS138S0110000_25(this, z, 1));
    }

    public final void LIZJ(Function0<Unit> function0, Function0<Unit> function02) {
        if (this.LIZLLL != null) {
            function02.invoke();
        } else {
            if (this.LIZJ != null) {
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
            ALog.e(this.LIZIZ, "Both animax and lottie view instance not init yet!");
        }
    }

    public final void LJIIIIZZ(String assetName, Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAsset ");
        sb.append(assetName);
        ALog.i(str, StringBuilderCache.release(sb));
        LIZJ(new ALambdaS153S1200000_25(this, (NewAnimationDelegate) assetName, (String) callback, (Function2<? super Boolean, ? super String, Unit>) 5), new ALambdaS153S1200000_25(assetName, (String) this, (NewAnimationDelegate) callback, (Function2<? super Boolean, ? super String, Unit>) 6));
    }
}
