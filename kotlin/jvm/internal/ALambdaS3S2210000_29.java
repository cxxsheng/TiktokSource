package kotlin.jvm.internal;

import X.C1384180m0z;
import X.C1394690mHw;
import X.C540660L2f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.api.barrage.widget.model.FamiliarBarrageResponse;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS3S2210000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2210000_29 aLambdaS3S2210000_29, Object obj) {
        ((C1384180m0z) aLambdaS3S2210000_29.l3).bl1((FamiliarBarrageResponse) obj, (Aweme) aLambdaS3S2210000_29.l2, aLambdaS3S2210000_29.s1);
        ((ArrayList) ((C1384180m0z) aLambdaS3S2210000_29.l3).f).remove(aLambdaS3S2210000_29.s0);
        if (aLambdaS3S2210000_29.z4) {
            Map map = (Map) ((LinkedHashMap) ((C1384180m0z) aLambdaS3S2210000_29.l3).g).get(aLambdaS3S2210000_29.s1);
            if (map != null) {
                map.remove(aLambdaS3S2210000_29.s0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2210000_29 aLambdaS3S2210000_29, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        ((C1384180m0z) aLambdaS3S2210000_29.l3).bl1(null, (Aweme) aLambdaS3S2210000_29.l2, aLambdaS3S2210000_29.s1);
        ((ArrayList) ((C1384180m0z) aLambdaS3S2210000_29.l3).f).remove(aLambdaS3S2210000_29.s0);
        if (aLambdaS3S2210000_29.z4) {
            Map map = (Map) ((LinkedHashMap) ((C1384180m0z) aLambdaS3S2210000_29.l3).g).get(aLambdaS3S2210000_29.s1);
            if (map != null) {
                map.remove(aLambdaS3S2210000_29.s0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2210000_29 aLambdaS3S2210000_29, Object obj) {
        int width;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            ((Function1) aLambdaS3S2210000_29.l2).invoke(null);
        } else {
            ((C1394690mHw) aLambdaS3S2210000_29.l3).getClass();
            if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                C1394690mHw c1394690mHw = (C1394690mHw) aLambdaS3S2210000_29.l3;
                c1394690mHw.LIZ.setTextSize((bitmap.getHeight() / OpenOptimizeTakePhotoMaxH.OPTION_H) * 24.0f);
                c1394690mHw.LJI = c1394690mHw.LIZ.getTextSize() + c1394690mHw.LJFF;
                c1394690mHw.LJ = (int) (c1394690mHw.LIZ.getTextSize() * 1.9f);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (!aLambdaS3S2210000_29.z4) {
                    C1394690mHw c1394690mHw2 = (C1394690mHw) aLambdaS3S2210000_29.l3;
                    if (c1394690mHw2.LJII) {
                        width = bitmap.getWidth() - ((C1394690mHw) aLambdaS3S2210000_29.l3).LJFF;
                    } else {
                        width = c1394690mHw2.LJFF;
                    }
                    C1394690mHw c1394690mHw3 = (C1394690mHw) aLambdaS3S2210000_29.l3;
                    canvas.drawText(aLambdaS3S2210000_29.s0, width, c1394690mHw3.LJI, c1394690mHw3.LIZ);
                }
                if (!FileUtils.LIZJ(aLambdaS3S2210000_29.s1)) {
                    canvas.save();
                    canvas.restore();
                    ((Function1) aLambdaS3S2210000_29.l2).invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                } else {
                    C1394690mHw c1394690mHw4 = (C1394690mHw) aLambdaS3S2210000_29.l3;
                    String str = aLambdaS3S2210000_29.s1;
                    Intrinsics.checkNotNull(str);
                    ALambdaS37S0500000_29 aLambdaS37S0500000_29 = new ALambdaS37S0500000_29((C1394690mHw) aLambdaS3S2210000_29.l3, (C1394690mHw) bitmap, (Bitmap) canvas, (Canvas) aLambdaS3S2210000_29.l2, (Function1<? super Bitmap, Unit>) bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Bitmap) 2);
                    c1394690mHw4.getClass();
                    C1394690mHw.LIZ(str, aLambdaS37S0500000_29);
                }
                C540660L2f.LJI(bitmap);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S2210000_29(Function1 function1, Function1<? super Bitmap, Unit> function12, C1394690mHw c1394690mHw, boolean z, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = function1;
        this.l3 = function12;
        this.z4 = c1394690mHw;
        this.s0 = z;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2210000_29(C1384180m0z c1384180m0z, Aweme aweme, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1384180m0z;
        this.l2 = aweme;
        this.s1 = str;
        this.s0 = str2;
        this.z4 = z;
    }
}
