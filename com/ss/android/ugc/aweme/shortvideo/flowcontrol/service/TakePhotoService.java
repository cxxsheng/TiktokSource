package com.ss.android.ugc.aweme.shortvideo.flowcontrol.service;

import X.C0KYC;
import X.C0R8G;
import X.C0RJS;
import X.C1339120kqJ;
import X.C1G59;
import X.C697990RJi;
import X.C698080RJr;
import X.HandlerC285110Azi;
import X.InterfaceC1759540vmP;
import X.InterfaceC527130Kf6;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VERecorder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS592S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TakePhotoService implements C0RJS {
    public static final /* synthetic */ int LJIIIZ = 0;
    public FragmentActivity LIZ;
    public LifecycleOwner LIZIZ;
    public ShortVideoContext LIZJ;
    public final HandlerC285110Azi LIZLLL;
    public volatile boolean LJ;
    public C0KYC LJFF;
    public ArrayList<String> LJI;
    public IMediaController LJII;
    public ICameraController LJIIIIZZ;

    @Override // X.C0RJS
    public final List<String> LIZ() {
        return this.LJI;
    }

    @Override // X.C0RJS
    public final ICameraController getCameraController() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0RJS
    public final IMediaController getMediaController() {
        return this.LJII;
    }

    public static final class TakePhotoConfig {
        public static final /* synthetic */ int LJIJI = 0;
        public long LIZ = 0;
        public final String LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public final Bitmap.CompressFormat LJ;
        public boolean LJFF;
        public final boolean LJI;
        public boolean LJII;
        public TakePhotoStrategy LJIIIIZZ;
        public final String LJIIIZ;
        public final String LJIIJ;
        public final boolean LJIIJJI;
        public final boolean LJIIL;
        public String LJIILIIL;
        public String LJIILJJIL;
        public boolean LJIILL;
        public final boolean LJIILLIIL;
        public InterfaceC1759540vmP LJIIZILJ;
        public Function2<? super C0R8G, ? super Boolean, Unit> LJIJ;

        public static final class Builder {
            public String LIZ;
            public boolean LIZJ;
            public boolean LIZLLL;
            public int LJ;
            public int LJFF;
            public boolean LJIIIIZZ;
            public boolean LJIIIZ;
            public boolean LJIIJJI;
            public final TakePhotoStrategy LIZIZ = TakePhotoStrategy.GL_CACHE;
            public String LJI = "";
            public String LJII = "";
            public Bitmap.CompressFormat LJIIJ = Bitmap.CompressFormat.JPEG;
            public final Function2<? super C0R8G, ? super Boolean, Unit> LJIIL = AFLambdaS429S0000000_16.get$arr$(5);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class TakePhotoStrategy {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ TakePhotoStrategy[] $VALUES;
            public static final TakePhotoStrategy GL_CACHE;
            public static final TakePhotoStrategy NORMAL;
            public static final TakePhotoStrategy ORIGIN_FRAME;
            public static final TakePhotoStrategy TWO_FRAMES;

            public static EnumEntries<TakePhotoStrategy> getEntries() {
                return $ENTRIES;
            }

            public static TakePhotoStrategy[] values() {
                return (TakePhotoStrategy[]) $VALUES.clone();
            }

            static {
                TakePhotoStrategy takePhotoStrategy = new TakePhotoStrategy("NORMAL", 0);
                NORMAL = takePhotoStrategy;
                TakePhotoStrategy takePhotoStrategy2 = new TakePhotoStrategy("GL_CACHE", 1);
                GL_CACHE = takePhotoStrategy2;
                TakePhotoStrategy takePhotoStrategy3 = new TakePhotoStrategy("TWO_FRAMES", 2);
                TWO_FRAMES = takePhotoStrategy3;
                TakePhotoStrategy takePhotoStrategy4 = new TakePhotoStrategy("ORIGIN_FRAME", 3);
                ORIGIN_FRAME = takePhotoStrategy4;
                TakePhotoStrategy[] takePhotoStrategyArr = {takePhotoStrategy, takePhotoStrategy2, takePhotoStrategy3, takePhotoStrategy4};
                $VALUES = takePhotoStrategyArr;
                $ENTRIES = EnumEntriesKt.enumEntries(takePhotoStrategyArr);
            }

            public static TakePhotoStrategy valueOf(String str) {
                return (TakePhotoStrategy) Enum.valueOf(TakePhotoStrategy.class, str);
            }

            public TakePhotoStrategy(String str, int i) {
            }
        }

        public final String toString() {
            return "TakePhotoConfig(shootStartTime=" + this.LIZ + ", scene='" + this.LIZIZ + "', radius=0.0, shootWidth=" + this.LIZJ + ", shootHeight=" + this.LIZLLL + ", bitmapFormat=" + this.LJ + ", shouldDelay=" + this.LJFF + ", doNotResize=" + this.LJI + ", useVEEncodeSetting=" + this.LJII + ", takePhotoStrategy=" + this.LJIIIIZZ + ", effectFramePath='" + this.LJIIIZ + "', originFramePath='" + this.LJIIJ + "', isTakePhotoHD=" + this.LJIIJJI + ", useSyncCapture=" + this.LJIIL + ", effectId=" + this.LJIILIIL + ", aiType=" + this.LJIILJJIL + ", hasEffect=" + this.LJIILL + ", isNeedTakeExtraNoEffectPhoto=" + this.LJIILLIIL + ", shootScreenInfoCallback=" + this.LJIIZILJ + ", shootResultCallback=" + this.LJIJ + ')';
        }

        public TakePhotoConfig(Builder builder) {
            String str = builder.LIZ;
            this.LIZIZ = str == null ? "" : str;
            this.LIZJ = builder.LJ;
            this.LIZLLL = builder.LJFF;
            this.LJ = builder.LJIIJ;
            this.LJFF = builder.LIZJ;
            this.LJI = builder.LIZLLL;
            this.LJII = false;
            this.LJIIIIZZ = builder.LIZIZ;
            this.LJIIIZ = builder.LJI;
            this.LJIIJ = builder.LJII;
            this.LJIIJJI = builder.LJIIIIZZ;
            this.LJIIL = builder.LJIIIZ;
            this.LJIILIIL = null;
            this.LJIILJJIL = null;
            this.LJIILL = false;
            this.LJIILLIIL = builder.LJIIJJI;
            this.LJIIZILJ = null;
            this.LJIJ = builder.LJIIL;
        }
    }

    @Override // X.C0RJS
    public final void LIZLLL() {
        this.LIZLLL.post(new Runnable() { // from class: X.0RB0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final TakePhotoService takePhotoService = this.a;
                IMediaController iMediaController = takePhotoService.LJII;
                if (iMediaController != null) {
                    iMediaController.LJIILL(new InterfaceC1761460vpV() { // from class: X.0RB1
                        @Override // X.InterfaceC1761460vpV
                        public final void LIZ(int i) {
                        }

                        @Override // X.InterfaceC1761460vpV
                        public final void onContentResult(String[] strArr) {
                            if (strArr != null && strArr.length != 0) {
                                takePhotoService.LJI = new ArrayList<>();
                                TakePhotoService takePhotoService2 = takePhotoService;
                                for (String str : strArr) {
                                    if (str != null && str.length() != 0) {
                                        ArrayList<String> arrayList = takePhotoService2.LJI;
                                        Intrinsics.checkNotNull(arrayList);
                                        arrayList.add(str);
                                    }
                                }
                                return;
                            }
                            takePhotoService.LJI = null;
                        }
                    });
                }
            }
        });
    }

    public TakePhotoService() {
        LifecycleOwner lifecycleOwner;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZ()) {
            lifecycleOwner = this.LIZIZ;
        } else {
            lifecycleOwner = this.LIZ;
        }
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "TakePhotoService_<init>_safeHandler");
        this.LIZLLL = handlerC285110Azi;
    }

    @Override // X.C0RJS
    public final InterfaceC527130Kf6 LIZJ(String str) {
        if (this.LJFF == null) {
            this.LJFF = new C0KYC(str);
        }
        C0KYC c0kyc = this.LJFF;
        Intrinsics.checkNotNull(c0kyc);
        return c0kyc;
    }

    @Override // X.C0RJS
    public final void LIZIZ(final TakePhotoConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shootScreen config: ");
        sb.append(config);
        C1G59.LJIILJJIL(c1339120kqJ, "TakePhotoService", StringBuilderCache.release(sb));
        if (this.LJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shootScreen isShotScreening: ");
            sb2.append(this.LJ);
            C1G59.LJIILJJIL(c1339120kqJ, "TakePhotoService", StringBuilderCache.release(sb2));
            return;
        }
        this.LJ = true;
        int i = C697990RJi.LIZ[config.LJIIIIZZ.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        IMediaController iMediaController = this.LJII;
                        if (iMediaController != null) {
                            String str = config.LJIIJ;
                            int i3 = config.LIZJ;
                            int i4 = config.LIZLLL;
                            boolean z = config.LJIILL;
                            Bitmap.CompressFormat compressFormat = config.LJ;
                            ALambdaS489S0200000_16 aLambdaS489S0200000_16 = new ALambdaS489S0200000_16(this, config, 194);
                            boolean z2 = config.LJFF;
                            ShortVideoContext shortVideoContext = this.LIZJ;
                            if (shortVideoContext != null) {
                                i2 = shortVideoContext.N6;
                            }
                            iMediaController.LJJIJLIJ(str, i3, i4, z, compressFormat, aLambdaS489S0200000_16, z2, i2);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                IMediaController iMediaController2 = this.LJII;
                if (iMediaController2 == null) {
                    return;
                }
                int i5 = config.LIZJ;
                int i6 = config.LIZLLL;
                Bitmap.CompressFormat compressFormat2 = config.LJ;
                boolean z3 = config.LJIILLIIL;
                boolean z4 = config.LJFF;
                InterfaceC1759540vmP interfaceC1759540vmP = config.LJIIZILJ;
                boolean z5 = config.LJIIJJI;
                boolean z6 = config.LJI;
                ShortVideoContext shortVideoContext2 = this.LIZJ;
                if (shortVideoContext2 != null) {
                    i2 = shortVideoContext2.N6;
                }
                boolean z7 = config.LJII;
                iMediaController2.LJJJLIIL(i5, i6, compressFormat2, z3, z4, new ALambdaS592S0200000_16(this, config, 5), new ALambdaS592S0200000_16(this, config, 6), interfaceC1759540vmP, z5, false, z6, config.LJIIL, i2, z7);
                return;
            }
            IMediaController iMediaController3 = this.LJII;
            if (iMediaController3 == null) {
                return;
            }
            String str2 = config.LJIIIZ;
            int i7 = config.LIZJ;
            int i8 = config.LIZLLL;
            Bitmap.CompressFormat compressFormat3 = config.LJ;
            InterfaceC1759540vmP interfaceC1759540vmP2 = config.LJIIZILJ;
            boolean z8 = config.LJFF;
            VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback = new VERecorder.IVEFrameShotScreenCallback() { // from class: X.0RJb
                @Override // com.ss.android.vesdk.VERecorder.IVEFrameShotScreenCallback
                public final void onShotScreen(VEFrame vEFrame, int i9) {
                    boolean z9;
                    boolean z10;
                    VEFrame.FrameBase frame;
                    int i10;
                    int i11;
                    VEFrame.FrameBase frame2;
                    VEFrame.TextureDescFrame textureDescFrame;
                    if (vEFrame == null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    String str3 = null;
                    if (vEFrame != null && vEFrame.getFrame() != null) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (vEFrame != null) {
                        frame = vEFrame.getFrame();
                    } else {
                        frame = null;
                    }
                    boolean z11 = !(frame instanceof VEFrame.TextureDescFrame);
                    C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("GLCacheCallback bitmap ret shotScreenForPhoto callback invoked，veFrame: ");
                    sb3.append(vEFrame);
                    sb3.append(" ret: ");
                    sb3.append(i9);
                    C1G59.LJIILJJIL(c1339120kqJ2, "TakePhotoService", StringBuilderCache.release(sb3));
                    if (!z9 && !z10 && !z11) {
                        ShortVideoContext shortVideoContext3 = this.LIZ.LIZJ;
                        if (shortVideoContext3 != null && shortVideoContext3.LJJJI()) {
                            i10 = config.LIZLLL;
                        } else {
                            i10 = config.LIZJ;
                        }
                        ShortVideoContext shortVideoContext4 = this.LIZ.LIZJ;
                        if (shortVideoContext4 != null && shortVideoContext4.LJJJI()) {
                            i11 = config.LIZJ;
                        } else {
                            i11 = config.LIZLLL;
                        }
                        TakePhotoService.TakePhotoConfig takePhotoConfig = config;
                        String str4 = takePhotoConfig.LJIIIZ;
                        String str5 = takePhotoConfig.LIZIZ;
                        if (vEFrame != null) {
                            frame2 = vEFrame.getFrame();
                        } else {
                            frame2 = null;
                        }
                        if ((frame2 instanceof VEFrame.TextureDescFrame) && (textureDescFrame = (VEFrame.TextureDescFrame) frame2) != null) {
                            str3 = textureDescFrame.a;
                        }
                        C0R8G c0r8g = new C0R8G(i10, i11, str4, null, str5, i9, false, "gl_cache", str3, null, 512);
                        c0r8g.LJIIJ = config.LIZ;
                        c0r8g.LJIIJJI = System.currentTimeMillis();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("GLCacheCallback success frame is TextureDescFrame ");
                        sb4.append(config.LIZJ);
                        sb4.append(", ");
                        sb4.append(config.LIZLLL);
                        C1G59.LJIILJJIL(c1339120kqJ2, "TakePhotoService", StringBuilderCache.release(sb4));
                        this.LIZ.LJ(c0r8g, true, config.LJIJ);
                        Boolean bool = Boolean.TRUE;
                        Integer numValueOf = Integer.valueOf(i9);
                        String str6 = config.LJIILJJIL;
                        C698080RJr.LIZIZ("gl_cache", bool, numValueOf, str6, str6, false, true, false, "single_normal_gl_cache_origin");
                        return;
                    }
                    C1G59.LJIILJJIL(c1339120kqJ2, "TakePhotoService", "GLCacheCallback glCache is null, do normal shotScreen");
                    Boolean bool2 = Boolean.FALSE;
                    Integer numValueOf2 = Integer.valueOf(i9);
                    TakePhotoService.TakePhotoConfig takePhotoConfig2 = config;
                    String str7 = takePhotoConfig2.LJIILIIL;
                    String str8 = takePhotoConfig2.LJIILJJIL;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("originFrameIsNull: ");
                    sb5.append(z9);
                    sb5.append(", textureDescFrameIsNull: ");
                    sb5.append(z10);
                    sb5.append(", typeError: ");
                    sb5.append(z11);
                    C698080RJr.LIZJ("gl_cache", bool2, numValueOf2, false, true, false, str7, str8, "single_normal_gl_cache_origin", StringBuilderCache.release(sb5));
                    this.LIZ.LJFF(config, true);
                }
            };
            ShortVideoContext shortVideoContext3 = this.LIZJ;
            if (shortVideoContext3 != null) {
                i2 = shortVideoContext3.N6;
            }
            iMediaController3.LJIIZILJ(str2, i7, i8, compressFormat3, interfaceC1759540vmP2, z8, iVEFrameShotScreenCallback, i2);
            return;
        }
        LJFF(config, false);
    }

    public final void LJFF(final TakePhotoConfig takePhotoConfig, final boolean z) {
        int i;
        IMediaController iMediaController = this.LJII;
        if (iMediaController != null) {
            String str = takePhotoConfig.LJIIIZ;
            int i2 = takePhotoConfig.LIZJ;
            int i3 = takePhotoConfig.LIZLLL;
            Bitmap.CompressFormat compressFormat = takePhotoConfig.LJ;
            Function2<Bitmap, Integer, Unit> function2 = new Function2<Bitmap, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService$shootScreenForPhoto$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num) {
                    boolean z2;
                    int i4;
                    int i5;
                    String str2;
                    ShortVideoContext shortVideoContext;
                    ShortVideoContext shortVideoContext2;
                    Bitmap bitmap2 = bitmap;
                    int iIntValue = num.intValue();
                    if (bitmap2 != null && iIntValue == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    TakePhotoService.TakePhotoConfig takePhotoConfig2 = takePhotoConfig;
                    C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, boolValueOf, numValueOf, takePhotoConfig2.LJIILIIL, takePhotoConfig2.LJIILJJIL, false, true, false, "single_normal_effect");
                    if (bitmap2 == null) {
                        this.LJ(null, false, takePhotoConfig.LJIJ);
                    } else {
                        if (!z && (shortVideoContext2 = this.LIZJ) != null && shortVideoContext2.LJJJI()) {
                            i4 = takePhotoConfig.LIZLLL;
                        } else {
                            i4 = takePhotoConfig.LIZJ;
                        }
                        if (!z && (shortVideoContext = this.LIZJ) != null && shortVideoContext.LJJJI()) {
                            i5 = takePhotoConfig.LIZJ;
                        } else {
                            i5 = takePhotoConfig.LIZLLL;
                        }
                        TakePhotoService.TakePhotoConfig takePhotoConfig3 = takePhotoConfig;
                        String str3 = takePhotoConfig3.LJIIIZ;
                        String str4 = takePhotoConfig3.LIZIZ;
                        if (z) {
                            str2 = "gl_cache_error";
                        } else {
                            str2 = "";
                        }
                        C0R8G c0r8g = new C0R8G(i4, i5, str3, bitmap2, str4, iIntValue, false, LiveAudienceAvatarConfig.DEFAULT, str2, null, 512);
                        c0r8g.LJIIJ = takePhotoConfig.LIZ;
                        c0r8g.LJIIJJI = System.currentTimeMillis();
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shootScreenForPhoto by origin bitmap callback ");
                        sb.append(takePhotoConfig.LIZJ);
                        sb.append(", ");
                        sb.append(takePhotoConfig.LIZLLL);
                        sb.append(" (isDowngrade: ");
                        sb.append(z);
                        sb.append(')');
                        C1G59.LJIILJJIL(c1339120kqJ, "TakePhotoService", StringBuilderCache.release(sb));
                        this.LJ(c0r8g, true, takePhotoConfig.LJIJ);
                    }
                    return Unit.INSTANCE;
                }
            };
            InterfaceC1759540vmP interfaceC1759540vmP = takePhotoConfig.LJIIZILJ;
            boolean z2 = takePhotoConfig.LJFF;
            ShortVideoContext shortVideoContext = this.LIZJ;
            if (shortVideoContext != null) {
                i = shortVideoContext.N6;
            } else {
                i = 0;
            }
            iMediaController.LJJ(str, i2, i3, compressFormat, null, function2, interfaceC1759540vmP, z2, i);
        }
    }

    public final void LJ(C0R8G c0r8g, boolean z, Function2<? super C0R8G, ? super Boolean, Unit> function2) {
        this.LJ = false;
        function2.invoke(c0r8g, Boolean.valueOf(z));
    }
}
