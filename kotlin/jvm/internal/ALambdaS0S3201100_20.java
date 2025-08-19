package kotlin.jvm.internal;

import X.C0XDN;
import X.InterfaceC1148280fsV;
import X.InterfaceC1903800zX5;
import android.graphics.Bitmap;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.FileInputStream;
import java.util.zip.ZipInputStream;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class ALambdaS0S3201100_20 extends Lambda implements Function2 {
    public final int $t;
    public int i5;
    public long j6;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3201100_20 aLambdaS0S3201100_20, Object obj, Object obj2) {
        final String str = (String) obj;
        final int iIntValue = ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAsync success ");
        sb.append(str);
        sb.append(", ");
        sb.append(iIntValue);
        ALog.i("ResLoader", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final String str2 = aLambdaS0S3201100_20.s1;
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) aLambdaS0S3201100_20.l4;
            final Function1 function1 = (Function1) aLambdaS0S3201100_20.l3;
            InterfaceC1148280fsV interfaceC1148280fsV = new InterfaceC1148280fsV() { // from class: com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt$loadJsonLottieRes$1$1
                @Override // com.airbnb.lottie.ImageAssetDelegate
                public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                    return null;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x0169 A[Catch: Exception -> 0x0177, TryCatch #1 {Exception -> 0x0177, blocks: (B:22:0x0163, B:24:0x0169, B:26:0x0170), top: B:38:0x0163 }] */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0170 A[Catch: Exception -> 0x0177, TryCatch #1 {Exception -> 0x0177, blocks: (B:22:0x0163, B:24:0x0169, B:26:0x0170), top: B:38:0x0163 }] */
                @Override // X.InterfaceC1148280fsV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void fetchBitmapAsync(com.airbnb.lottie.LottieImageAsset r35, X.InterfaceC1903780zX3<android.graphics.Bitmap> r36) {
                    /*
                        Method dump skipped, instructions count: 512
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt$loadJsonLottieRes$1$1.fetchBitmapAsync(com.airbnb.lottie.LottieImageAsset, X.0zX3):void");
                }
            };
            final int i = aLambdaS0S3201100_20.i5;
            final String str3 = aLambdaS0S3201100_20.s2;
            final String str4 = aLambdaS0S3201100_20.s0;
            final long j = aLambdaS0S3201100_20.j6;
            LottieCompositionFactory.fromJsonFileAsync(str, str, interfaceC1148280fsV, new InterfaceC1903800zX5() { // from class: com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt$loadJsonLottieRes$1$2
                @Override // X.InterfaceC1903800zX5
                public final void LIZ(String str5) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCompositionFailed ");
                    sb2.append(str5);
                    ALog.i("ResLoader", StringBuilderCache.release(sb2));
                    lottieAnimationView.setTag(i, null);
                    String str6 = str2;
                    String str7 = str4;
                    if (str5 == null) {
                        str5 = "";
                    }
                    C0XDN.LIZ(str6, str7, str5);
                    ResLoaderExtensionKt.LIZJ(new ALambdaS832S0100000_1(function1, (Function1<? super Boolean, Unit>) 57));
                }

                @Override // X.InterfaceC1903800zX5
                public final void LIZIZ(LottieComposition lottieComposition) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCompositionReady ");
                    sb2.append(lottieComposition);
                    ALog.i("ResLoader", StringBuilderCache.release(sb2));
                    lottieAnimationView.setTag(i, str3);
                    C0XDN.LIZIZ(iIntValue, System.currentTimeMillis() - j, str2, str4);
                    ResLoaderExtensionKt.LIZJ(new ALambdaS294S0300000_20(lottieComposition, (LottieComposition) function1, (Function1<? super Boolean, Unit>) lottieAnimationView, (LottieAnimationView) 0));
                }
            });
        } else {
            Function1 function12 = (Function1) aLambdaS0S3201100_20.l3;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3201100_20 aLambdaS0S3201100_20, Object obj, Object obj2) {
        String str = (String) obj;
        final int iIntValue = ((Number) obj2).intValue();
        if (str == null || str.length() == 0) {
            Function2 function2 = (Function2) aLambdaS0S3201100_20.l3;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, Integer.valueOf(iIntValue));
            }
        } else {
            try {
                final LottieTask<LottieComposition> lottieTaskFromZipStream = LottieCompositionFactory.fromZipStream(new ZipInputStream(new FileInputStream(str)), null);
                final LottieAnimationView lottieAnimationView = (LottieAnimationView) aLambdaS0S3201100_20.l4;
                final int i = aLambdaS0S3201100_20.i5;
                final String str2 = aLambdaS0S3201100_20.s2;
                final String str3 = aLambdaS0S3201100_20.s1;
                final String str4 = aLambdaS0S3201100_20.s0;
                final long j = aLambdaS0S3201100_20.j6;
                final Function2 function22 = (Function2) aLambdaS0S3201100_20.l3;
                LottieListener<LottieComposition> lottieListener = new LottieListener<LottieComposition>() { // from class: X.0XJK
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(LottieComposition lottieComposition) {
                        LottieComposition result = lottieComposition;
                        Intrinsics.checkNotNullParameter(result, "result");
                        lottieAnimationView.setTag(i, str2);
                        lottieTaskFromZipStream.removeListener(this);
                        C0XDN.LIZIZ(iIntValue, System.currentTimeMillis() - j, str3, str4);
                        lottieAnimationView.setComposition(result);
                        Function2<Boolean, Integer, Unit> function23 = function22;
                        if (function23 != null) {
                            function23.invoke(Boolean.TRUE, Integer.valueOf(iIntValue));
                        }
                    }
                };
                LottieListener<Throwable> lottieListener2 = new LottieListener<Throwable>() { // from class: X.0XJL
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Throwable th) {
                        String strStackTraceToString;
                        Throwable th2 = th;
                        lottieAnimationView.setTag(i, null);
                        lottieTaskFromZipStream.removeFailureListener(this);
                        String str5 = str3;
                        String str6 = str4;
                        if (th2 == null || (strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th2)) == null) {
                            strStackTraceToString = "";
                        }
                        C0XDN.LIZ(str5, str6, strStackTraceToString);
                        Function2<Boolean, Integer, Unit> function23 = function22;
                        if (function23 != null) {
                            function23.invoke(Boolean.FALSE, Integer.valueOf(iIntValue));
                        }
                    }
                };
                lottieTaskFromZipStream.addListener(lottieListener);
                lottieTaskFromZipStream.addFailureListener(lottieListener2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.ge.loa.ResLoaderExtensionKt$forceLoadGeckoRes$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C0XDN.LIZ(aLambdaS0S3201100_20.s1, aLambdaS0S3201100_20.s0, ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                Function2 function23 = (Function2) aLambdaS0S3201100_20.l3;
                if (function23 != null) {
                    function23.invoke(Boolean.FALSE, Integer.valueOf(iIntValue));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0000: IPUT (r11 I:int), (r2 I:kotlin.jvm.internal.ALambdaS0S3201100_20) (LINE:134414336) kotlin.jvm.internal.ALambdaS0S3201100_20.$t int, block:B:2:0x0000 */
    public ALambdaS0S3201100_20(Function1 function1, Function1<? super Boolean, Unit> function12, String str, LottieAnimationView lottieAnimationView, int i, String str2, String str3, long j) {
        int i2;
        super(2);
        this.$t = i2;
        this.l3 = function1;
        this.s1 = function12;
        this.l4 = str;
        this.i5 = lottieAnimationView;
        this.s2 = i;
        this.s0 = str2;
        this.j6 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0000: IPUT (r11 I:int), (r2 I:kotlin.jvm.internal.ALambdaS0S3201100_20) (LINE:134479872) kotlin.jvm.internal.ALambdaS0S3201100_20.$t int, block:B:2:0x0000 */
    public ALambdaS0S3201100_20(Function2 function2, Function2<? super Boolean, ? super Integer, Unit> function22, String str, String str2, LottieAnimationView lottieAnimationView, int i, String str3, long j) {
        int i2;
        super(2);
        this.$t = i2;
        this.l3 = function2;
        this.s1 = function22;
        this.s0 = str;
        this.l4 = str2;
        this.i5 = lottieAnimationView;
        this.s2 = i;
        this.j6 = str3;
    }
}
