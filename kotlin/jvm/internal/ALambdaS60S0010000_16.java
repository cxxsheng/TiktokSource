package kotlin.jvm.internal;

import X.AbstractC753930Tb2;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.editframe.ShootPhotoGLCacheFakeFrameSwitch;
import com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEUtils;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class ALambdaS60S0010000_16 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        return Boolean.valueOf(aLambdaS60S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        return Boolean.valueOf(aLambdaS60S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        final boolean z = aLambdaS60S0010000_16.z0;
        return new AbstractC753930Tb2(z) { // from class: X.0R96
            public final boolean a;

            {
                this.a = z;
            }

            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Boolean boolValueOf;
                final int i;
                final int i2;
                boolean zSaveTexDescToLocal;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    String str = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (next instanceof C0R9E) {
                        if (next != null) {
                            C0R9E c0r9e = (C0R9E) next;
                            C0R8G c0r8g = c0r9e.LIZ;
                            if (c0r8g != null) {
                                boolValueOf = Boolean.valueOf(Intrinsics.areEqual(c0r8g.LJII, "gl_cache"));
                            } else {
                                boolValueOf = null;
                            }
                            C0R8G c0r8g2 = c0r9e.LIZ;
                            if (c0r8g2 != null) {
                                str = c0r8g2.LJIIIIZZ;
                            }
                            if (Intrinsics.areEqual(Boolean.TRUE, boolValueOf) && str != null && !StringsKt__StringsKt.isBlank(str)) {
                                C0RXM c0rxm = C0RXM.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("currentThread: ");
                                sb.append(ThreadMethodProxy.currentThread().getName());
                                C1G59.LJIILJJIL(c0rxm, "PhotoShoot", StringBuilderCache.release(sb));
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C0R8G c0r8g3 = c0r9e.LIZ;
                                if (c0r8g3 != null) {
                                    i = c0r8g3.LIZ;
                                    i2 = c0r8g3.LIZIZ;
                                } else {
                                    i = 0;
                                    i2 = 0;
                                }
                                if (((Boolean) ShootPhotoGLCacheFakeFrameSwitch.LIZ.getValue()).booleanValue() && i > 0 && i2 > 0 && this.a) {
                                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    zSaveTexDescToLocal = VEUtils.saveTexDescToLocal(str, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new VEUtils.VETexDescMidProductListener() { // from class: X.0R97
                                        @Override // com.ss.android.vesdk.VEUtils.VETexDescMidProductListener
                                        public final void saveMidProductToBitmap(String texDesc, int i3) {
                                            Intrinsics.checkNotNullParameter(texDesc, "texDesc");
                                            InfiniComposer.Companion.setFirstFrameUltraBitmap("save_gl_cache_frame", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                            C0RXM c0rxm2 = C0RXM.LIZIZ;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("SaveGLCacheFrameTask save fake bitmap success: ");
                                            sb2.append(i);
                                            sb2.append('*');
                                            sb2.append(i2);
                                            sb2.append(", cost: ");
                                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                                            C1G59.LJIILJJIL(c0rxm2, "PhotoShoot", StringBuilderCache.release(sb2));
                                        }
                                    });
                                } else {
                                    zSaveTexDescToLocal = VEUtils.saveTexDescToLocal(str);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("SaveGLCacheFrameTask isSuccess: ");
                                sb2.append(zSaveTexDescToLocal);
                                sb2.append(", COST: ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                C1G59.LJIILJJIL(c0rxm, "PhotoShoot", StringBuilderCache.release(sb2));
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c0r9e, false);
                                return;
                            }
                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c0r9e, true);
                            return;
                        }
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames.TakePhotoResult");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        return Boolean.valueOf(aLambdaS60S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        return Boolean.valueOf(aLambdaS60S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        return Boolean.valueOf(aLambdaS60S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        return Boolean.valueOf(aLambdaS60S0010000_16.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        boolean z;
        if (!aLambdaS60S0010000_16.z0 && SlideSlipBottomStickerExperiment.LIZIZ().LJIILL() && !SlideEffectDowngradeCategory.LJFF) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        boolean z;
        if (!aLambdaS60S0010000_16.z0 && SlideSlipBottomStickerExperiment.LIZIZ().LJIILL() && !SlideEffectDowngradeCategory.LJFF) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        boolean z;
        if (!aLambdaS60S0010000_16.z0 && !SlideSlipBottomStickerExperiment.LIZIZ().LJ() && !SlideEffectDowngradeCategory.LJFF) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS60S0010000_16 aLambdaS60S0010000_16) {
        boolean z;
        if (!aLambdaS60S0010000_16.z0 && !SlideSlipBottomStickerExperiment.LIZIZ().LJ() && !SlideEffectDowngradeCategory.LJFF) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0010000_16(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
