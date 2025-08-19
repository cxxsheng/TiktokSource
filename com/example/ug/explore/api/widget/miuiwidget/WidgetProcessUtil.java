package com.example.ug.explore.api.widget.miuiwidget;

import X.C0HI4;
import X.C441120HBj;
import X.C709802j7;
import X.C803980VYz;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class WidgetProcessUtil {
    public static final WidgetProcessUtil INSTANCE = new WidgetProcessUtil();
    public static String LIZ = "";

    public static void LJIIIIZZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ImageShape {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageShape[] $VALUES;
        public static final ImageShape CIRCLE;
        public static final ImageShape ROUNDRECTANGLE;

        public static EnumEntries<ImageShape> getEntries() {
            return $ENTRIES;
        }

        public static ImageShape[] values() {
            return (ImageShape[]) $VALUES.clone();
        }

        static {
            ImageShape imageShape = new ImageShape("CIRCLE", 0);
            CIRCLE = imageShape;
            ImageShape imageShape2 = new ImageShape("ROUNDRECTANGLE", 1);
            ROUNDRECTANGLE = imageShape2;
            ImageShape[] imageShapeArr = {imageShape, imageShape2};
            $VALUES = imageShapeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageShapeArr);
        }

        public static ImageShape valueOf(String str) {
            return (ImageShape) Enum.valueOf(ImageShape.class, str);
        }

        public ImageShape(String str, int i) {
        }
    }

    static {
        new LruCache(3);
    }

    public static Map LIZLLL() {
        boolean z;
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        String strLIZIZ = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.HTTP_COMMON_PARAMS);
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                Object objFromJson = new Gson().fromJson(strLIZIZ, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mI
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (Map) objFromJson;
            } catch (Exception unused) {
            }
        }
        return LJ();
    }

    public final boolean isWidgetProcess() throws Throwable {
        boolean z;
        if (LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return StringsKt__StringsJVMKt.endsWith$default(LIZ, ":widgetProvider", false, 2, null);
        }
        String strLIZ = C709802j7.LIZ();
        if (strLIZ != null) {
            LIZ = strLIZ;
            if (StringsKt__StringsJVMKt.endsWith$default(strLIZ, ":widgetProvider", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public static Map LJFF() {
        boolean z;
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        String strLIZIZ = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.XX_TT_TOKEN);
        String strLIZIZ2 = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.SDK_VERSION);
        boolean z2 = false;
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C803980VYz c803980VYz = C803980VYz.LIZ;
            if (INSTANCE.isWidgetProcess()) {
                synchronized (c803980VYz) {
                    if (!C803980VYz.LIZIZ) {
                        C803980VYz.LIZ();
                    }
                }
            }
            strLIZIZ = TTTokenManager.LJFF();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
        }
        if (strLIZIZ2 == null || StringsKt__StringsKt.isBlank(strLIZIZ2)) {
            z2 = true;
        }
        if (z2) {
            strLIZIZ2 = "2";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("x-tt-token", strLIZIZ);
        linkedHashMap.put("Sdk-Version", strLIZIZ2);
        return linkedHashMap;
    }

    public static Map LJ() {
        HashMap map = new HashMap();
        C441120HBj.LIZIZ().LIZJ(map);
        HashMap map2 = new HashMap();
        map2.put("push_sdk_version", "30917");
        map2.put("push_sdk_version_name", "3.9.17-rc.0-bugfix");
        String str = (String) map.get("install_id");
        String str2 = "";
        if (!StringUtils.isEmpty(str)) {
            if (str == null) {
                str = "";
            }
            map2.put("iid", str);
        }
        String str3 = (String) map.get("device_id");
        if (!StringUtils.isEmpty(str3)) {
            if (str3 == null) {
                str3 = "";
            }
            map2.put("device_id", str3);
        }
        String str4 = (String) map.get(MiPushMessage.KEY_ALIAS);
        if (!TextUtils.isEmpty(str4)) {
            if (str4 != null) {
                str2 = str4;
            }
            map2.put(MiPushMessage.KEY_ALIAS, str2);
        }
        Application application = ApplicationHolder.getApplication();
        String networkAccessType = NetworkUtils.getNetworkAccessType(application);
        if (!StringUtils.isEmpty(networkAccessType)) {
            map2.put("ac", networkAccessType);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map2.put("channel", appContextManager.getChannel());
        map2.put("aid", String.valueOf(appContextManager.getAppId()));
        map2.put("app_name", appContextManager.getAppName());
        map2.put("version_code", String.valueOf(appContextManager.getVersionCode()));
        map2.put("version_name", appContextManager.getVersionName());
        map2.put("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode()));
        map2.put("device_type", Build.MODEL);
        map2.put("device_brand", Build.BRAND);
        map2.put("device_manufacturer", Build.MANUFACTURER);
        map2.put("language", Locale.getDefault().getLanguage());
        map2.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        String str5 = "android";
        map2.put("device_platform", "android");
        try {
            String strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            map2.put("os_version", strSubstring);
        } catch (Exception unused) {
        }
        int dpi = UIUtils.getDpi(application);
        if (dpi > 0) {
            map2.put("dpi", String.valueOf(dpi));
        }
        map2.put("rom", ToolUtils.LJIILL());
        map2.put("os", "android");
        map2.put("package", application.getPackageName());
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        map2.put("tz_offset", String.valueOf(timeZone.getOffset(ToolUtils.LJFF()) / 1000));
        map2.put("tz_name", timeZone.getID());
        String language = Locale.getDefault().getLanguage();
        if (!StringUtils.isEmpty(language)) {
            map2.put("language", language);
        }
        String country = Locale.getDefault().getCountry();
        if (!StringUtils.isEmpty(country)) {
            Intrinsics.checkNotNull(country);
            String lowerCase = country.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map2.put("region", lowerCase);
        }
        try {
            String country2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.getCountry();
            if (!TextUtils.isEmpty(country2)) {
                Intrinsics.checkNotNull(country2);
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = country2.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                map2.put("country", upperCase);
            }
        } catch (Throwable unused2) {
        }
        try {
            map2.put("rom_version", C0HI4.LIZJ);
        } catch (Exception unused3) {
        }
        map2.put("device_platform", "android");
        if (C0HI4.LJIIIIZZ()) {
            str5 = "harmony";
        }
        map2.put("os_detail_type", str5);
        String strLIZ = C0HI4.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            map2.put("extra_rom_version", strLIZ);
        }
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.LJFF(WidgetProcessSPHelper.State.HTTP_COMMON_PARAMS, FormatExtensionKtKt.toJSONString(map2));
        return map2;
    }

    public static Bitmap LIZIZ(String urlString) throws Throwable {
        HttpURLConnection httpURLConnection;
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        HttpURLConnection httpURLConnection2 = null;
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        try {
            URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(urlString));
            Intrinsics.checkNotNull(uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
        } catch (Exception unused) {
            httpURLConnection = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.connect();
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
        } catch (Exception unused2) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
    }

    public static void LJII(String eventName, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        PushLog.onEventV3(ApplicationHolder.getApplication(), eventName, jSONObject);
    }

    public final void LIZ(List<String> urlList, Function1<? super Map<String, Bitmap>, Unit> callback) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isWidgetProcess()) {
            AppWidgetResourceManager.LIZ(urlList, callback);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new WidgetProcessUtil$asyncDownloadBitmap$1(urlList, callback, null), 2, null);
        }
    }

    public static Object LJI(final String str, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(ApplicationHolder.getApplication());
        }
        if (!ImagePipelineFactory.hasBeenInitialized()) {
            ImagePipelineFactory.initialize(ApplicationHolder.getApplication());
        }
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(Uri.parse(str)), INSTANCE);
        Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "fetchDecodedImage(...)");
        dataSourceFetchDecodedImage.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil$loadImageAsync$2$1
            @Override // com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                try {
                    if (!cancellableContinuationImpl.isCompleted()) {
                        CancellableContinuation<Pair<String, Bitmap>> cancellableContinuation = cancellableContinuationImpl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed to load image ");
                        sb.append(str);
                        Object objCreateFailure = ResultKt.createFailure(new RuntimeException(StringBuilderCache.release(sb)));
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                    }
                } catch (Exception unused) {
                }
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) throws Throwable {
                CloseableReference<CloseableImage> result;
                CloseableBitmap closeableBitmap;
                Bitmap underlyingBitmap;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                CloseableImage closeableImage = null;
                try {
                    result = dataSource.getResult();
                    if (result != null) {
                        try {
                            closeableImage = result.get();
                        } catch (Throwable th) {
                            th = th;
                            dataSource.close();
                            CloseableReference.closeSafely(result);
                            throw th;
                        }
                    }
                    if ((closeableImage instanceof CloseableBitmap) && (closeableBitmap = (CloseableBitmap) closeableImage) != null && (underlyingBitmap = closeableBitmap.getUnderlyingBitmap()) != null) {
                        cancellableContinuationImpl.resume(new Pair<>(str, underlyingBitmap), AFLambdaS377S0000000_19.get$arr$(132));
                    }
                    dataSource.close();
                    CloseableReference.closeSafely(result);
                } catch (Throwable th2) {
                    th = th2;
                    result = null;
                }
            }
        }, CallerThreadExecutor.getInstance());
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Bitmap LIZJ(Context context, Bitmap originalBitmap, ImageShape imageShape, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(imageShape, "imageShape");
        float fDip2Px = UIUtils.dip2Px(ApplicationHolder.getApplication(), i);
        float fDip2Px2 = UIUtils.dip2Px(ApplicationHolder.getApplication(), i2);
        try {
            originalBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(originalBitmap, (int) fDip2Px, (int) fDip2Px2, true);
        } catch (Exception unused) {
            fDip2Px = originalBitmap.getWidth();
            fDip2Px2 = originalBitmap.getHeight();
        }
        Intrinsics.checkNotNull(originalBitmap);
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fDip2Px, (int) fDip2Px2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(originalBitmap, tileMode, tileMode));
        if (imageShape == ImageShape.CIRCLE) {
            float f = fDip2Px / 2;
            canvas.drawCircle(f, f, f, paint);
        } else if (imageShape == ImageShape.ROUNDRECTANGLE) {
            RectF rectF = new RectF(0.0f, 0.0f, fDip2Px, fDip2Px2);
            float f2 = i3;
            canvas.drawRoundRect(rectF, UIUtils.dip2Px(ApplicationHolder.getApplication(), f2), UIUtils.dip2Px(ApplicationHolder.getApplication(), f2), paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
