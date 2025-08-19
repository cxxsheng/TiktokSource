package com.ss.android.ugc.aweme.familiar.presenter;

import X.C2255171D8m;
import X.C2293861Ejl;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class AvatarAndNewUserVideoComposerPresenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(140));

    public static String LJ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialExpressService().getShootDir());
        sb.append("origin_avatar_for_review.png");
        String strRelease = StringBuilderCache.release(sb);
        C2293861Ejl.LJIILIIL(bitmap, strRelease, Bitmap.CompressFormat.PNG, 90);
        return strRelease;
    }

    public static String LIZJ(Bitmap circleBitmap) {
        Intrinsics.checkNotNullParameter(circleBitmap, "circleBitmap");
        int width = (circleBitmap.getWidth() * 236) / 224;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, width, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        float f = width / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        float width2 = (width - circleBitmap.getWidth()) / 2;
        canvas.drawBitmap(circleBitmap, width2, width2, (Paint) null);
        String shootDir = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialExpressService().getShootDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shootDir);
        sb.append(System.currentTimeMillis());
        sb.append("_avatar.png");
        String strRelease = StringBuilderCache.release(sb);
        C2293861Ejl.LJIILIIL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease, Bitmap.CompressFormat.PNG, 90);
        return strRelease;
    }

    public static int[] LIZ(Bitmap circleAvatar) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(circleAvatar, "circleAvatar");
        Lazy lazy = LIZ;
        if (lazy.getValue() == null) {
            Matrix matrix = new Matrix();
            float f = 1;
            matrix.postScale(f / circleAvatar.getWidth(), f / circleAvatar.getHeight());
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(circleAvatar, 0, 0, circleAvatar.getWidth(), circleAvatar.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            int[] iArr = new int[width];
            for (int i = 0; i < width; i++) {
                iArr[i] = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iArr, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
            int i2 = iArr[0];
            int iRgb = Color.rgb((16711680 & i2) >> 16, (65280 & i2) >> 8, i2 & 255);
            float[] fArr = new float[3];
            Color.colorToHSV(iRgb, fArr);
            float fFloatValue2 = 0.0f;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(new Pair(Float.valueOf(0.0f), Float.valueOf(0.06f)), Float.valueOf(0.0f)), TuplesKt.to(new Pair(Float.valueOf(0.06f), Float.valueOf(0.11f)), Float.valueOf(0.1f)), TuplesKt.to(new Pair(Float.valueOf(0.11f), Float.valueOf(0.31f)), Float.valueOf(0.4f)), TuplesKt.to(new Pair(Float.valueOf(0.31f), Float.valueOf(0.41f)), Float.valueOf(0.3f)), TuplesKt.to(new Pair(Float.valueOf(0.41f), Float.valueOf(0.51f)), Float.valueOf(0.2f)), TuplesKt.to(new Pair(Float.valueOf(0.51f), Float.valueOf(0.61f)), Float.valueOf(0.1f)), TuplesKt.to(new Pair(Float.valueOf(0.61f), Float.valueOf(0.7f)), Float.valueOf(0.05f)), TuplesKt.to(new Pair(Float.valueOf(0.7f), Float.valueOf(1.0f)), Float.valueOf(0.0f)));
            Iterator it = mapMapOf.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                float f2 = fArr[1];
                if (f2 >= ((Number) pair.getFirst()).floatValue() && f2 < ((Number) pair.getSecond()).floatValue()) {
                    Float f3 = (Float) mapMapOf.get(pair);
                    if (f3 != null) {
                        fFloatValue = f3.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    fArr[1] = fFloatValue + f2;
                }
            }
            float f4 = fArr[2];
            Map mapMapOf2 = MapsKt__MapsKt.mapOf(TuplesKt.to(new Pair(Float.valueOf(0.0f), Float.valueOf(0.31f)), Float.valueOf(0.0f)), TuplesKt.to(new Pair(Float.valueOf(0.31f), Float.valueOf(0.41f)), Float.valueOf(-0.05f)), TuplesKt.to(new Pair(Float.valueOf(0.41f), Float.valueOf(0.51f)), Float.valueOf(-0.1f)), TuplesKt.to(new Pair(Float.valueOf(0.51f), Float.valueOf(1.0f)), Float.valueOf(0.45f - f4)));
            Iterator it2 = mapMapOf2.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Pair pair2 = (Pair) it2.next();
                if (f4 >= ((Number) pair2.getFirst()).floatValue() && f4 < ((Number) pair2.getSecond()).floatValue()) {
                    Float f5 = (Float) mapMapOf2.get(pair2);
                    if (f5 != null) {
                        fFloatValue2 = f5.floatValue();
                    }
                    fArr[2] = fFloatValue2 + f4;
                }
            }
            return new int[]{iRgb, Color.HSVToColor(fArr)};
        }
        IFamiliarToolsServiceProxy iFamiliarToolsServiceProxy = (IFamiliarToolsServiceProxy) lazy.getValue();
        Intrinsics.checkNotNull(iFamiliarToolsServiceProxy);
        iFamiliarToolsServiceProxy.LJFF();
        return C2255171D8m.LIZ.LJII(circleAvatar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, kotlin.Pair] */
    public static String LIZIZ(Context context, Bitmap circleAvatar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(circleAvatar, "circleAvatar");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Pair(1920, Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
        IExternalService.Companion companion = IExternalService.Companion;
        companion.loadPlugin().then(new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<Pair<Integer, Integer>>) context, (Context) 102));
        int[] iArrLIZ = LIZ(circleAvatar);
        int iIntValue = ((Number) ((Pair) objectRef.element).getFirst()).intValue();
        int iIntValue2 = ((Number) ((Pair) objectRef.element).getSecond()).intValue();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        float f = iIntValue2;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArrLIZ, (float[]) null, Shader.TileMode.CLAMP));
        paint.setDither(true);
        canvas.drawRect(0.0f, 0.0f, iIntValue, f, paint);
        String shootDir = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).socialExpressService().getShootDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shootDir);
        sb.append(System.currentTimeMillis());
        sb.append("_static_bg.png");
        String strRelease = StringBuilderCache.release(sb);
        C2293861Ejl.LJIILIIL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease, Bitmap.CompressFormat.PNG, 90);
        return strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(androidx.fragment.app.FragmentActivity r9, java.lang.String r10, final kotlin.jvm.functions.Function2 r11) {
        /*
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "panel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "callback"
            r4 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getCurUser()
            java.lang.String r1 = r2.getBirthday()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r3 = 1
            if (r0 != 0) goto L7c
            int r0 = r2.getBirthdayHideLevel()
            if (r0 == r3) goto L7c
            int r2 = X.C452930Hii.LIZ(r1)
        L2d:
            r1 = 100
            r0 = 45
            if (r2 < r0) goto L73
            if (r2 >= r1) goto L73
            java.lang.String r7 = "oldleft"
        L37:
            java.lang.String r8 = "oldright"
        L39:
            com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive r1 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive.INSTANCE
            java.lang.Class<com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory> r0 = com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory.class
            r1.getClass()
            java.lang.Object r1 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive.LIZIZ(r0)
            com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory r1 = (com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory) r1
            if (r1 == 0) goto L71
            com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder r0 = new com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder
            r0.<init>()
            r0.setContext(r9)
            X.0GU1 r1 = r1.create(r0, r3)
        L54:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            java.lang.String r0 = "1008799"
            r5.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            java.lang.String r0 = "1027245"
            r6.element = r0
            if (r1 == 0) goto L70
            X.0G1W r3 = new X.0G1W
            r3.<init>()
            X.C413780G4f.LJFF(r3, r1, r10)
        L70:
            return
        L71:
            r1 = 0
            goto L54
        L73:
            java.lang.String r7 = "youngleft"
            if (r2 < r0) goto L79
            if (r2 < r1) goto L37
        L79:
            java.lang.String r8 = "youngright"
            goto L39
        L7c:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.presenter.AvatarAndNewUserVideoComposerPresenter.LIZLLL(androidx.fragment.app.FragmentActivity, java.lang.String, kotlin.jvm.functions.Function2):void");
    }
}
