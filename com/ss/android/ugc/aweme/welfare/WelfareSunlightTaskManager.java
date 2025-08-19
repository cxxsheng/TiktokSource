package com.ss.android.ugc.aweme.welfare;

import X.C1103110ehe;
import X.C1103550eiM;
import X.C1103920eix;
import X.C1104260ejV;
import X.C1104570ek0;
import X.C1104640ek7;
import X.C1106510en8;
import X.C812802zj;
import X.C898803Wl;
import X.InterfaceC1102410egW;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskLifecycleHelper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.welfare.api.WelfareSunlightApi;
import com.ss.android.ugc.aweme.welfare.api.WelfareSunlightNetInterceptor;
import com.ss.android.ugc.aweme.welfare.model.ResponseToJs;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class WelfareSunlightTaskManager {
    public static final WelfareSunlightTaskManager LIZ = new WelfareSunlightTaskManager();
    public static final ConcurrentHashMap<String, C1106510en8> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, WelfareSunlightComponent> LIZJ = new ConcurrentHashMap<>();
    public static final ArrayList<String> LIZLLL = new ArrayList<>();
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;

    public static void LIZ() {
        List<ITask> listLIZIZ;
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (listLIZIZ = iTaskServiceLJJII.LIZIZ("welfare_sunlight_video")) != null) {
            for (ITask iTask : listLIZIZ) {
                if (iTask instanceof InterfaceC1102410egW) {
                    VideoTaskLifecycleHelper.LIZ.getClass();
                    VideoTaskLifecycleHelper.LIZ((InterfaceC1102410egW) iTask, null);
                }
            }
        }
    }

    public static void LIZJ(Context context, C1104260ejV param) {
        boolean z;
        boolean z2;
        boolean z3;
        ITaskService iTaskServiceLJJII;
        ITaskParser taskParser;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LIZJ > 0) {
            z = true;
        } else {
            z = false;
        }
        if (param.LJ > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (param.LIZLLL > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z && z2 && z3 && LJI < param.LJ && (iTaskServiceLJJII = TaskServiceImpl.LJJII()) != null && (taskParser = iTaskServiceLJJII.getTaskParser()) != null) {
            long j = param.LIZJ;
            taskParser.LIZ(new C1103920eix(null, "welfare_sunlight_video", null, null, "welfare_sunlight_task", "welfare_sunlight_task", null, new C1103550eiM(2524579200L, Long.valueOf(j), 0L, null, 100L, "exclude", null, new C1103110ehe(null, CollectionsKt__CollectionsKt.arrayListOf("detail"), CollectionsKt__CollectionsKt.arrayListOf("detail"), null, null), null, null, null, 0, "", null, CollectionsKt__CollectionsKt.arrayListOf("welfare_sunlight"), CollectionsKt__CollectionsKt.arrayListOf("welfare_sunlight"), 0, null, 1, "", 1, null, null), null, "watch_video"), AFLambdaS323S0000000_25.get$arr$(532), new ALambdaS248S0300000_25(iTaskServiceLJJII, param, context, 17));
        }
    }

    public final void LIZLLL(WelfareSunlightConst$UploadReason reason, C1104260ejV param) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        String strLIZ;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(param, "param");
        String key = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNull(key);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append('_');
        sb.append(jCurrentTimeMillis);
        String data = StringBuilderCache.release(sb);
        ArrayList<String> arrayList = LIZLLL;
        arrayList.add(data);
        int i = LJ;
        if (reason == WelfareSunlightConst$UploadReason.PERIOD) {
            LIZIZ(this, "", null, arrayList, 1, LJII, 2);
            i++;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = key.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] src = messageDigest.digest(bytes);
            String str = C1104640ek7.LIZ;
            Intrinsics.checkNotNull(src);
            Intrinsics.checkNotNullParameter(src, "src");
            String str2 = C1104640ek7.LIZ;
            String strSubstring = C1104640ek7.LIZ(str2, src).substring(8, 24);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] bytes2 = strSubstring.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes2, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            cipher.init(1, secretKeySpec);
            byte[] bytes3 = data.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes3);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            strLIZ = C1104640ek7.LIZ(str2, bArrDoFinal);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wel.uti.wel4", "enc1", "java/lang/Exception", ProfileManager.VERSION);
            strLIZ = null;
        }
        C1104570ek0 c1104570ek0 = WelfareSunlightApi.LIZ;
        int i2 = param.LJIIIZ;
        c1104570ek0.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://welfare.zijieapi.com").addInterceptor(new WelfareSunlightNetInterceptor(i2)).build().create(WelfareSunlightApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        WelfareSunlightApi welfareSunlightApi = (WelfareSunlightApi) objCreate;
        if (strLIZ == null) {
            strLIZ = "";
        }
        welfareSunlightApi.uploadSunlightValue(strLIZ, new C898803Wl(data, param.LJII, param.LJIIIIZZ, new C812802zj(Integer.valueOf(i)))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS150S1100000_25(reason, data, 13), 130), new AConsumerS112S0100000_25((Function1) AFLambdaS365S0000000_12.get$arr$(909), 130));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(WelfareSunlightTaskManager welfareSunlightTaskManager, String uniqueId, ResponseToJs responseToJs, List list, int i, boolean z, int i2) {
        DefaultXReadableMapImpl defaultXReadableMapImpl = null;
        if ((i2 & 2) != 0) {
            responseToJs = null;
        }
        if ((i2 & 4) != 0) {
            list = null;
        }
        welfareSunlightTaskManager.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        HashMap map = new HashMap();
        map.put("total_duration", Integer.valueOf(LJ));
        map.put("current_id", uniqueId);
        map.put("click_donate", Boolean.valueOf(z));
        map.put("request_method", Integer.valueOf(i));
        map.put("sunshine", Integer.valueOf(LJFF));
        if (responseToJs != null) {
            map.put("response", Json.INSTANCE.toJson(responseToJs));
        }
        if (list != null) {
            map.put("record", Json.INSTANCE.list2json(list));
        }
        JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(map);
        if (jSONObjectMap2Json != null) {
            defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
        }
        EventCenter.enqueueEvent(new Event("exit_detail_video_welfare", System.currentTimeMillis(), defaultXReadableMapImpl));
    }
}
