package com.minigame.merge.miniapp.util;

import X.C459600HtT;
import X.C474960Id9;
import X.C475010IdE;
import X.C475020IdF;
import X.C475030IdG;
import X.C482310Ip0;
import X.RunnableC475000IdD;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.strategy.service.AbsImageXCertificateApi;
import com.bytedance.bdp.netapi.apt.strategy.service.ImageXCertificateApiModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.util.SecurityMgAdCheatCheck;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecurityMgAdCheatCheck {
    public static final C474960Id9 LIZ = new C474960Id9();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(375));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(374));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(376));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(373));
    public static final int LJFF;
    public static final long LJI;
    public static final int LJII;

    public static StrategyManager.Strategy LIZJ() {
        return (StrategyManager.Strategy) LIZIZ.getValue();
    }

    static {
        int iOptInt;
        long jOptLong;
        int iOptInt2;
        JSONObject extra;
        JSONObject extra2;
        JSONObject extra3;
        StrategyManager.Strategy strategyLIZJ = LIZJ();
        if (strategyLIZJ != null && (extra3 = strategyLIZJ.getExtra()) != null) {
            iOptInt = extra3.optInt("max_frequency");
        } else {
            iOptInt = 3;
        }
        LJFF = iOptInt;
        StrategyManager.Strategy strategyLIZJ2 = LIZJ();
        if (strategyLIZJ2 != null && (extra2 = strategyLIZJ2.getExtra()) != null) {
            jOptLong = extra2.optLong("valid_duration");
        } else {
            jOptLong = 86400;
        }
        LJI = jOptLong * 1000;
        StrategyManager.Strategy strategyLIZJ3 = LIZJ();
        if (strategyLIZJ3 != null && (extra = strategyLIZJ3.getExtra()) != null) {
            iOptInt2 = extra.optInt("max_cache_number");
        } else {
            iOptInt2 = 5;
        }
        LJII = iOptInt2;
    }

    public static void LIZLLL(File file) {
        try {
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.sec23", "safdel", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SecurityMgAdCheatCheck", e);
        }
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, int i) {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS104S0201000_11(bdpAppContext, i, new C475020IdF(C475030IdG.LIZIZ, C475030IdG.LIZJ), 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0IdC] */
    public static void LIZ(final BdpAppContext bdpAppContext, Bitmap bitmap, File file, boolean z, final StringBuilder sb, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, long j, int i) {
        String name;
        boolean z2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean zOptBoolean;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("「小游戏视频广告反作弊」file = ");
        if (file != 0) {
            name = file.getName();
        } else {
            name = null;
        }
        sb2.append(name);
        sb2.append(" outputData = ");
        sb2.append(jSONObject2);
        objArr[0] = StringBuilderCache.release(sb2);
        BdpLogger.i("SecurityMgAdCheatCheck", objArr);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("「小游戏视频广告反作弊」success = ");
        sb3.append(z);
        sb3.append(" apiType = ");
        sb3.append(i);
        sb3.append(" errMsgBuilder = ");
        sb3.append((Object) sb);
        BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb3));
        if (z && jSONObject2 != null && jSONObject2.has("not_standard")) {
            z2 = true;
        } else {
            z2 = false;
        }
        long jOptLong = -1;
        String str = "";
        if (z2) {
            if (jSONObject2 != null) {
                zOptBoolean = jSONObject2.optBoolean("not_standard", false);
            } else {
                zOptBoolean = false;
            }
            if (jSONObject3 != null) {
                jOptLong = jSONObject3.optLong("algorithm_duration", -1L);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("「小游戏视频广告反作弊」algorithmDuration = ");
            sb4.append(jOptLong);
            sb4.append(" ms");
            BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb4));
            String string = sb.toString();
            if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            }
            final C475010IdE c475010IdE = new C475010IdE(zOptBoolean, jSONObject, str, Long.valueOf(jOptLong), string, Long.valueOf(SystemClock.elapsedRealtime() - j), Integer.valueOf(i));
            if (zOptBoolean) {
                if (file != 0) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (bitmap != null && jSONObject != null) {
                        Canvas canvas = new Canvas(bitmap);
                        int iOptInt = jSONObject.optInt("screen_width", canvas.getWidth());
                        int iOptInt2 = jSONObject.optInt("screen_height", canvas.getHeight());
                        float width = canvas.getWidth() / iOptInt;
                        float height = canvas.getHeight() / iOptInt2;
                        int iOptInt3 = (int) (jSONObject.optInt("x", 0) * width);
                        int iOptInt4 = (int) (jSONObject.optInt("y", 0) * height);
                        int i2 = (int) (iOptInt * 0.05d);
                        int i3 = (int) (iOptInt2 * 0.05d);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("坐标: (");
                        sb5.append(iOptInt3);
                        sb5.append(", ");
                        sb5.append(iOptInt4);
                        sb5.append("), gap: (");
                        sb5.append(i2);
                        sb5.append(", ");
                        sb5.append(i3);
                        sb5.append(") ratio: (");
                        sb5.append(width);
                        sb5.append(", ");
                        sb5.append(height);
                        sb5.append("). input: ");
                        sb5.append(jSONObject);
                        BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb5));
                        Rect rect = new Rect(iOptInt3 - i2, iOptInt4 - i3, iOptInt3 + i2, iOptInt4 + i3);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        paint.setStrokeWidth(5.0f);
                        paint.setStyle(Paint.Style.STROKE);
                        canvas.drawRect(rect, paint);
                        Application applicationContext = bdpAppContext.getApplicationContext();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("ad-");
                        sb6.append(bdpAppContext.getAppInfo().getAppId());
                        sb6.append('-');
                        sb6.append(SystemClock.elapsedRealtime());
                        objectRef.element = C459600HtT.LIZ(applicationContext, bitmap, false, StringBuilderCache.release(sb6), 16);
                    }
                    if (objectRef.element == 0) {
                        objectRef.element = file;
                        sb.append("【点击位置绘制失败，用原图】");
                    } else {
                        LIZLLL(file);
                    }
                    final File file2 = (File) objectRef.element;
                    final ?? r4 = new BdpHostImageXUploadListener() { // from class: X.0IdC
                        @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                        public final void onResult(boolean z3, String str2, String str3, Map<String, ? extends Object> map) {
                            C474960Id9 c474960Id9 = SecurityMgAdCheatCheck.LIZ;
                            SecurityMgAdCheatCheck.LIZLLL(objectRef.element);
                            if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                                sb.append("【err: 图片上传失败，uri 为空】");
                            }
                            C475010IdE c475010IdE2 = c475010IdE;
                            c475010IdE2.LJI = str2;
                            StringBuilder sb7 = sb;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("【msg: ");
                            sb8.append(str3);
                            sb8.append((char) 12305);
                            sb7.append(StringBuilderCache.release(sb8));
                            c475010IdE2.LJ = sb7.toString();
                            BdpAppContext bdpAppContext2 = bdpAppContext;
                            C475010IdE c475010IdE3 = c475010IdE;
                            int i4 = C482310Ip0.LIZIZ;
                            BdpPool.runOnAsyncIfMain(new RunnableC475000IdD("mp_page_consistency_detection", bdpAppContext2, c475010IdE3));
                        }
                    };
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    new AbsImageXCertificateApi().requestImageXCertificateApi(new RequestCallback<ImageXCertificateApiModel>() { // from class: X.0IdI
                        @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                        public final void onResult(NetResult<ImageXCertificateApiModel> result) {
                            ImageXCertificateApiModel.DataModel dataModel;
                            String str2;
                            String str3;
                            String str4;
                            Intrinsics.checkNotNullParameter(result, "result");
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            ImageXCertificateApiModel imageXCertificateApiModel = result.data;
                            String str5 = null;
                            if (imageXCertificateApiModel != null) {
                                dataModel = imageXCertificateApiModel.data;
                            } else {
                                dataModel = null;
                            }
                            HashMap map = new HashMap();
                            if (dataModel != null) {
                                str2 = dataModel.accesskeyid;
                            } else {
                                str2 = null;
                            }
                            map.put("access_key_id", str2);
                            if (dataModel != null) {
                                str3 = dataModel.secretaccesskey;
                            } else {
                                str3 = null;
                            }
                            map.put("secret_access_key", str3);
                            if (dataModel != null) {
                                str4 = dataModel.sessiontoken;
                            } else {
                                str4 = null;
                            }
                            map.put("session_token", str4);
                            if (dataModel != null) {
                                str5 = dataModel.serviceid;
                            }
                            map.put("service_id", str5);
                            map.put("imagex_certificate_duration", Long.valueOf(jCurrentTimeMillis2));
                            map.put("image_upload_start_time", Long.valueOf(System.currentTimeMillis()));
                            final BdpHostImageXUploadListener bdpHostImageXUploadListener = r4;
                            ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).uploadImageByImageX(map, file2, new BdpHostImageXUploadListener() { // from class: X.0IdJ
                                @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                                public final void onResult(boolean z3, String str6, String str7, Map<String, ? extends Object> map2) {
                                    bdpHostImageXUploadListener.onResult(z3, str6, str7, map2);
                                }
                            });
                        }
                    });
                }
            } else if (file != 0) {
                LIZLLL(file);
            }
            int i4 = C482310Ip0.LIZIZ;
            BdpPool.runOnAsyncIfMain(new RunnableC475000IdD("mp_strategy_inference_result", bdpAppContext, c475010IdE));
            return;
        }
        if (file != 0) {
            LIZLLL(file);
        }
        if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        if (jSONObject3 != null) {
            jOptLong = jSONObject3.optLong("algorithm_duration", -1L);
        }
        C475010IdE c475010IdE2 = new C475010IdE(false, jSONObject, str, Long.valueOf(jOptLong), sb.toString(), Long.valueOf(SystemClock.elapsedRealtime() - j), Integer.valueOf(i));
        int i5 = C482310Ip0.LIZIZ;
        BdpPool.runOnAsyncIfMain(new RunnableC475000IdD("mp_strategy_inference_result", bdpAppContext, c475010IdE2));
    }
}
