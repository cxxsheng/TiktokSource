package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import O.O;
import Y.AFunctionS458S0100000_25;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.NovelConst;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS31S0102000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class MiscKt {
    public static final Gson LIZ = new Gson();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(120));
    public static final String LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://novel_business?url=https%3A%2F%2F");
        sb.append(NovelConst.INSTANCE.getHOST());
        sb.append("%2Ffeoffline%2Fnovel_react_lynx%2Fdouyin_lite%2Fpages%2Fies-channel%2Ftemplate.js%3Fug_origin_entrance%3Dwidget%26parent_enterfrom%3Dwidget%26is_external_entrance%3D1&hide_nav_bar=1&loading_bgcolor=FFFFFF&status_bar_color=FFFFFF&status_font_mode=dark&novel_page_type=novel_lynx&need_common_params=1&prefix=feoffline&na_preload_file=%2Fnovel_react_lynx%2Fdouyin_lite%2Fclient.api.json");
        LIZJ = StringBuilderCache.release(sb);
    }

    public static final String objStr(Object obj) {
        if (obj == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getSimpleName());
        sb.append('@');
        sb.append(obj.hashCode());
        return StringBuilderCache.release(sb);
    }

    public static final Single LIZJ(Context context, String str) {
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(Uri.parse(str));
        Single singleCreate = Single.create(new b(Fresco.getImagePipeline().fetchDecodedImage(imageRequestFromUri, context), imageRequestFromUri));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static Observable LIZLLL(Observable observable, Context context) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 30.0f));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 42.0f));
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableSwitchMapSingle = observable.switchMapSingle(new AFunctionS458S0100000_25(new ALambdaS31S0102000_25(context, iRoundToInt, iRoundToInt2, 1), 0)).switchMapSingle(new AFunctionS458S0100000_25(new ALambdaS31S0102000_25(context, iRoundToInt, iRoundToInt2, 3), 0));
        Intrinsics.checkNotNullExpressionValue(observableSwitchMapSingle, "switchMapSingle(...)");
        return observableSwitchMapSingle;
    }

    public static final Bitmap LIZIZ(int i, int i2, String str) {
        boolean z;
        int iRoundToInt;
        int iRoundToInt2 = 1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || !new File(str).exists()) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            int i3 = options.outHeight;
            int i4 = options.outWidth;
            if ((i3 > i2 || i4 > i) && (iRoundToInt2 = MathKt__MathJVMKt.roundToInt(i3 / i2)) >= (iRoundToInt = MathKt__MathJVMKt.roundToInt(i4 / i))) {
                iRoundToInt2 = iRoundToInt;
            }
            options.inSampleSize = iRoundToInt2;
            options.inJustDecodeBounds = false;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.nov1.app3.mis1", "lofil11", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("NovelSdkApiMisc", O.C("loadFile2bitmapError=", e.getMessage()));
            return null;
        }
    }

    public static final PendingIntent LIZ(Context context, int i, boolean z, String str) {
        Object objCreateFailure;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intent intent = new Intent(context, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
            if (z) {
                str2 = str;
            } else {
                str2 = LIZJ;
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(str2).buildUpon().appendQueryParameter("_novelsdk_millis", strValueOf).appendQueryParameter("_novelsdk_scene", String.valueOf(i)).appendQueryParameter("_novelsdk_is_gold", String.valueOf(z)).appendQueryParameter("launch_mode", "desktop_widget");
            if (!z) {
                builderAppendQueryParameter.appendQueryParameter("_novelsdk_read_url", str);
            }
            intent.setData(builderAppendQueryParameter.build());
            intent.putExtra("enter_from_widget", "novel_" + i);
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, 67108864);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.app3.mis1", "geint2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (PendingIntent) objCreateFailure;
    }
}
