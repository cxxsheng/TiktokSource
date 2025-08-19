package com.bytedance.ies.ugc.aweme.cube.bridge;

import X.C1516400pSF;
import X.C807920Vfv;
import android.content.Context;
import android.graphics.Paint;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class POINativeModule extends LynxModule {
    public static final C1516400pSF Companion = new Object() { // from class: X.0pSF
    };
    public final Context context;

    public final Context getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POINativeModule(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @LynxMethod
    public final String getNativeItem(String str) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "getNativeItem", "(Ljava/lang/String;)Ljava/lang/String;"}, str)) {
            return "";
        }
        if (str != null && str.length() != 0) {
            String strLIZ = C807920Vfv.LIZ.LIZ(str, "");
            lynxBridgeHook.hookReturn(strLIZ);
            return strLIZ;
        }
        lynxBridgeHook.hookReturn("");
        return "";
    }

    @LynxMethod
    public final WritableMap operatePoiLocationEmbeddedTip(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "operatePoiLocationEmbeddedTip", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (readableMap != null) {
            hashMap = readableMap.toHashMap();
        } else {
            hashMap = null;
        }
        JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(iPoiServiceLLJJJJLIIL.LJ(hashMap));
        Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom, "let(...)");
        lynxBridgeHook.hookReturn(javaOnlyMapFrom);
        return javaOnlyMapFrom;
    }

    @LynxMethod
    public final int getTextWidthByParams(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "getTextWidthByParams", "(Lcom/lynx/react/bridge/ReadableMap;)I"}, readableMap)) {
            return 0;
        }
        try {
            if (readableMap == null) {
                lynxBridgeHook.hookReturn(0);
                return 0;
            }
            String string = readableMap.getString("text", "");
            float f = (float) readableMap.getDouble("fontSize", 0.0d);
            Intrinsics.checkNotNull(string);
            int textWidth = getTextWidth(string, f);
            lynxBridgeHook.hookReturn(Integer.valueOf(textWidth));
            return textWidth;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.br.poi12", "gtewid1bp", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Cube", "POINativeModule getTextWidthByParams err: " + e);
            LynxBridgeHook.INSTANCE.hookReturn(0);
            return 0;
        }
    }

    @LynxMethod
    public final int publishEvent(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "publishEvent", "(Lcom/lynx/react/bridge/ReadableMap;)I"}, readableMap)) {
            return 0;
        }
        if (readableMap == null) {
            lynxBridgeHook.hookReturn(0);
            return 0;
        }
        try {
            EventBusWrapper.post(new PublishEvent(readableMap.toHashMap()));
            lynxBridgeHook.hookReturn(1);
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.br.poi12", "pube", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            LynxBridgeHook.INSTANCE.hookReturn(0);
            return 0;
        }
    }

    @LynxMethod
    public final String spiltTextByParams(ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "spiltTextByParams", "(Lcom/lynx/react/bridge/ReadableMap;)Ljava/lang/String;"}, readableMap)) {
            return "";
        }
        try {
            if (readableMap == null) {
                lynxBridgeHook.hookReturn("");
                return "";
            }
            String string = readableMap.getString("text", "");
            float f = (float) readableMap.getDouble("maxWidth", 0.0d);
            float f2 = (float) readableMap.getDouble("fontSize", 0.0d);
            Intrinsics.checkNotNull(string);
            String strSpiltTextByWidth = spiltTextByWidth(string, f, f2);
            lynxBridgeHook.hookReturn(strSpiltTextByWidth);
            return strSpiltTextByWidth;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.br.poi12", "spitebp", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Cube", "POINativeModule spiltTextByParams err: " + e);
            LynxBridgeHook.INSTANCE.hookReturn("");
            return "";
        }
    }

    @LynxMethod
    public final String fetchSessionInfo(String params) throws JSONException {
        JSONObject jSONObject;
        int i = 1;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "fetchSessionInfo", "(Ljava/lang/String;)Ljava/lang/String;"}, params)) {
            return "";
        }
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            String strOptString = new JSONObject(params).optString("identifier");
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            Intrinsics.checkNotNull(strOptString);
            jSONObject = iPoiServiceLLJJJJLIIL.LIZJ(strOptString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.br.poi12", "fetsesi", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Cube", "POINativeModule fetchSessionInfo getSessionInfoById err: " + e);
            jSONObject = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            i = 0;
        }
        jSONObject2.put("id_existed", i);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("info", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LynxBridgeHook.INSTANCE.hookReturn(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @LynxMethod
    public final WritableMap getPoiStorageItems(ReadableMap readableMap) {
        Object objCreateFailure;
        String message;
        ReadableArray array;
        ArrayList<Object> arrayList;
        String str;
        String string;
        int i = 1;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "getPoiStorageItems", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        try {
            Keva repo = Keva.getRepo("poi_keva_native_module");
            objCreateFailure = null;
            if (readableMap != null && (array = readableMap.getArray("keys")) != null && (arrayList = array.toArrayList()) != null) {
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if ((next instanceof String) && (str = (String) next) != null && (string = repo.getString(str, null)) != null) {
                        javaOnlyMap.put(str, string);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.br.poi12", "gpoisto2ite", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            i = 0;
        } else {
            message = "";
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("code", Integer.valueOf(i));
        javaOnlyMap2.put("msg", message);
        javaOnlyMap2.put("data", javaOnlyMap);
        LynxBridgeHook.INSTANCE.hookReturn(javaOnlyMap2);
        return javaOnlyMap2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.bytedance.ies.ugc.aweme.cube.bridge.POINativeModule$lifeStorageGet$data$1$2] */
    @LynxMethod
    public final WritableMap lifeStorageGet(ReadableMap readableMap) {
        Object obj;
        String str;
        String str2;
        ILifeDataBoardService iLifeDataBoardService;
        HashMap<String, Object> mapAsHashMap;
        HashMap<String, Object> mapAsHashMap2;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "lifeStorageGet", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        Object obj2 = null;
        if (readableMap != null && (mapAsHashMap2 = readableMap.asHashMap()) != null) {
            obj = mapAsHashMap2.get("key");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (readableMap != null && (mapAsHashMap = readableMap.asHashMap()) != null) {
            obj2 = mapAsHashMap.get("domain");
        }
        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
            str2 = "";
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
        if (iLifeDataBoardServiceLJIIJ != null) {
            javaOnlyMap.put("value", iLifeDataBoardServiceLJIIJ.LJIIIZ(str, str2));
            javaOnlyMap.put("exist", Boolean.valueOf(iLifeDataBoardServiceLJIIJ.LJIIIIZZ(str, str2)));
            iLifeDataBoardService = iLifeDataBoardServiceLJIIJ;
        } else {
            iLifeDataBoardService = new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.cube.bridge.POINativeModule$lifeStorageGet$data$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    intRef.element = 0;
                    objectRef.element = "life data board get fail, spi error";
                    return Unit.INSTANCE;
                }
            };
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("code", Integer.valueOf(intRef.element));
        javaOnlyMap2.put("msg", objectRef.element);
        javaOnlyMap2.put("data", iLifeDataBoardService);
        lynxBridgeHook.hookReturn(javaOnlyMap2);
        return javaOnlyMap2;
    }

    @LynxMethod
    public final WritableMap lifeStorageSet(ReadableMap readableMap) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        HashMap<String, Object> mapAsHashMap;
        HashMap<String, Object> mapAsHashMap2;
        HashMap<String, Object> mapAsHashMap3;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        int i = 1;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "lifeStorageSet", "(Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, readableMap)) {
            return new JavaOnlyMap();
        }
        Object obj3 = null;
        if (readableMap != null && (mapAsHashMap3 = readableMap.asHashMap()) != null) {
            obj = mapAsHashMap3.get("key");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        if (readableMap != null && (mapAsHashMap2 = readableMap.asHashMap()) != null) {
            obj2 = mapAsHashMap2.get("domain");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
            str2 = "";
        }
        if (readableMap != null && (mapAsHashMap = readableMap.asHashMap()) != null) {
            obj3 = mapAsHashMap.get("value");
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
        if (iLifeDataBoardServiceLJIIJ == null || !iLifeDataBoardServiceLJIIJ.LJI(obj3, str, str2)) {
            str3 = "life data board set fail, spi error";
            i = 0;
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("code", Integer.valueOf(i));
        javaOnlyMap2.put("msg", str3);
        javaOnlyMap2.put("data", javaOnlyMap);
        lynxBridgeHook.hookReturn(javaOnlyMap2);
        return javaOnlyMap2;
    }

    @LynxMethod
    public final int getTextWidth(String text, float f) {
        int iPx2dip = 0;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "getTextWidth", "(Ljava/lang/String;F)I"}, text, Float.valueOf(f))) {
            return 0;
        }
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            if (text.length() > 0 && f > 0.0f) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                Paint paint = new Paint();
                paint.setTextSize(UIUtils.sp2px(currentActivity, f) + 0.5f);
                iPx2dip = UIUtils.px2dip(currentActivity, paint.measureText(text));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.br.poi12", "gtewid1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Cube", "POINativeModule getTextWidth err: " + e);
        }
        LynxBridgeHook.INSTANCE.hookReturn(Integer.valueOf(iPx2dip));
        return iPx2dip;
    }

    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @LynxMethod
    public final void setPoiStorageItems(ReadableMap readableMap, Callback callback) {
        Object objCreateFailure;
        ?? r4;
        HashMap<String, Object> hashMap;
        String str;
        String message = "";
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "setPoiStorageItems", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            Keva repo = Keva.getRepo("poi_keva_native_module");
            if (readableMap != null && (hashMap = readableMap.toHashMap()) != null) {
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    if (key != null && key.length() != 0) {
                        if (str == null) {
                            str = "";
                        }
                        repo.storeString(key, str);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.br.poi12", "sepoisto2ite", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            r4 = 0;
        } else {
            r4 = 1;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("code", Integer.valueOf((int) r4));
        javaOnlyMap.put("msg", message);
        javaOnlyMap.put("data", Boolean.valueOf((boolean) r4));
        callback.invoke(javaOnlyMap);
        LynxBridgeHook.INSTANCE.hookReturn(null);
    }

    private final String splitTextWithNewBreakStrategy(String str, float f, float f2) {
        String strSubstring;
        float fMeasureText;
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        float fDip2Px = UIUtils.dip2Px(currentActivity, f);
        float fSp2px = UIUtils.sp2px(currentActivity, f2) + 0.5f;
        Paint paint = new Paint();
        paint.setTextSize(fSp2px);
        int length = str.length() - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            String strSubstring2 = str.substring(0, i2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            float fMeasureText2 = paint.measureText(strSubstring2);
            if (fMeasureText2 == fDip2Px) {
                return strSubstring2;
            }
            if (fMeasureText2 < fDip2Px) {
                i = i2;
            } else {
                length = i2;
            }
        }
        String strSubstring3 = str.substring(0, i + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        float fMeasureText3 = paint.measureText(strSubstring3);
        if (i != length) {
            strSubstring = str.substring(0, length + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            fMeasureText = paint.measureText(strSubstring);
        } else {
            strSubstring = strSubstring3;
            fMeasureText = fMeasureText3;
        }
        if (fMeasureText <= fDip2Px) {
            return strSubstring;
        }
        if (fMeasureText3 > fDip2Px) {
            return "";
        }
        return strSubstring3;
    }

    @LynxMethod
    public final String spiltTextByWidth(String text, float f, float f2) {
        boolean z;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/ugc/aweme/cube/bridge/POINativeModule", "spiltTextByWidth", "(Ljava/lang/String;FF)Ljava/lang/String;"}, text, Float.valueOf(f), Float.valueOf(f2))) {
            return "";
        }
        Intrinsics.checkNotNullParameter(text, "text");
        if (f > 0.0f) {
            try {
                if (text.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && f2 > 0.0f) {
                    if (CubeSettings.LIZIZ().getUseNewBreakStrategy()) {
                        String strSplitTextWithNewBreakStrategy = splitTextWithNewBreakStrategy(text, f, f2);
                        lynxBridgeHook.hookReturn(strSplitTextWithNewBreakStrategy);
                        return strSplitTextWithNewBreakStrategy;
                    }
                    Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    float fDip2Px = UIUtils.dip2Px(currentActivity, f);
                    int length = text.length();
                    TextPaint textPaint = new TextPaint();
                    textPaint.setTextSize(UIUtils.sp2px(currentActivity, f2));
                    StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, length, textPaint, (int) fDip2Px);
                    Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
                    StaticLayout staticLayoutBuild = builderObtain.build();
                    Intrinsics.checkNotNull(staticLayoutBuild);
                    if (staticLayoutBuild.getLineCount() > 1) {
                        text = text.substring(0, staticLayoutBuild.getLineEnd(0));
                        Intrinsics.checkNotNullExpressionValue(text, "substring(...)");
                    }
                    lynxBridgeHook.hookReturn(text);
                    return text;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.br.poi12", "spitebwid1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("POINativeModule spiltTextByWidth err: ");
                sb.append(e);
                ALog.e("Cube", StringBuilderCache.release(sb));
                LynxBridgeHook.INSTANCE.hookReturn("");
                return "";
            }
        }
        lynxBridgeHook.hookReturn("");
        return "";
    }
}
