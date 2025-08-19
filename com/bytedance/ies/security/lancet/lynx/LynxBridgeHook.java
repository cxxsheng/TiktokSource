package com.bytedance.ies.security.lancet.lynx;

import X.C304100zs;
import X.C404430Fmg;
import android.content.Context;
import android.util.LruCache;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.bridge_checker.BridgeChecker;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS122S1000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LynxBridgeHook {
    public static final LynxBridgeHook INSTANCE = new LynxBridgeHook();
    public static final LruCache<String, BridgeInfo> cache = new LruCache<>(100);
    public static String id = "";

    private final boolean isStandardJsb(int i, int i2) {
        return (i == -1 || i2 == -1) ? false : true;
    }

    /* renamed from: com.bytedance.ies.security.lancet.lynx.LynxBridgeHook$report$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    public final List<String> resultBlackList() {
        return CollectionsKt__CollectionsJVMKt.listOf("fetch");
    }

    public final boolean isAbleToReport() {
        BridgeChecker bridgeChecker = BridgeChecker.LJFF;
        BridgeCallContext.ContainerType containerType = BridgeCallContext.ContainerType.Lynx;
        bridgeChecker.getClass();
        Boolean bool = BridgeChecker.LIZIZ.get(containerType);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void log(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
    }

    public final String getNameSpace(String str) {
        int iIndexOf$default;
        if (str == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null)) == -1) {
            return "";
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getUrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof LynxContext) {
            String templateUrl = ((LynxContext) context).getTemplateUrl();
            Intrinsics.checkNotNullExpressionValue(templateUrl, "getTemplateUrl(...)");
            return templateUrl;
        }
        return "";
    }

    public final void hookReturn(Object obj) {
        BridgeInfo bridgeInfo;
        if (C304100zs.LIZ() && (bridgeInfo = cache.get(id)) != null && !bridgeInfo.isAsync()) {
            bridgeInfo.setReturnValue(obj);
            report(bridgeInfo, AFLambdaS325S0000000_27.get$arr$(39));
        }
    }

    private final JSONObject listToJsonObject(List<? extends Object> list) throws JSONException {
        if (list.size() == 1 && (CollectionsKt___CollectionsKt.first((List) list) instanceof ReadableMap)) {
            Object objFirst = CollectionsKt___CollectionsKt.first(list);
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap");
            return new JSONObject(((ReadableMap) objFirst).toHashMap());
        }
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            jSONObject.put(String.valueOf(i), String.valueOf(obj));
            i = i2;
        }
        return jSONObject;
    }

    public final boolean isNeedReport(List<String> list, String str) {
        if (list == null) {
            return false;
        }
        if (!list.contains("*") && !CollectionsKt___CollectionsKt.contains(list, str)) {
            return false;
        }
        return true;
    }

    public final void report(final BridgeInfo info, final Function0<Unit> finish) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (isAbleToReport()) {
            Task.callInBackground(new Callable() { // from class: com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.report.2
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:56:0x00ca A[Catch: all -> 0x0111, TRY_ENTER, TryCatch #0 {all -> 0x0111, blocks: (B:3:0x0006, B:6:0x0014, B:9:0x001b, B:11:0x0027, B:12:0x002d, B:14:0x0040, B:15:0x0044, B:17:0x004e, B:22:0x005f, B:23:0x0063, B:25:0x006d, B:26:0x0076, B:28:0x0086, B:32:0x008f, B:39:0x009d, B:41:0x00a3, B:46:0x00b6, B:48:0x00bc, B:56:0x00ca, B:58:0x00d4, B:62:0x00e1, B:64:0x00e7, B:65:0x00ec, B:59:0x00d8, B:61:0x00de, B:42:0x00a7, B:44:0x00b1), top: B:70:0x0006 }] */
                /* JADX WARN: Removed duplicated region for block: B:59:0x00d8 A[Catch: all -> 0x0111, TryCatch #0 {all -> 0x0111, blocks: (B:3:0x0006, B:6:0x0014, B:9:0x001b, B:11:0x0027, B:12:0x002d, B:14:0x0040, B:15:0x0044, B:17:0x004e, B:22:0x005f, B:23:0x0063, B:25:0x006d, B:26:0x0076, B:28:0x0086, B:32:0x008f, B:39:0x009d, B:41:0x00a3, B:46:0x00b6, B:48:0x00bc, B:56:0x00ca, B:58:0x00d4, B:62:0x00e1, B:64:0x00e7, B:65:0x00ec, B:59:0x00d8, B:61:0x00de, B:42:0x00a7, B:44:0x00b1), top: B:70:0x0006 }] */
                /* JADX WARN: Removed duplicated region for block: B:64:0x00e7 A[Catch: all -> 0x0111, TryCatch #0 {all -> 0x0111, blocks: (B:3:0x0006, B:6:0x0014, B:9:0x001b, B:11:0x0027, B:12:0x002d, B:14:0x0040, B:15:0x0044, B:17:0x004e, B:22:0x005f, B:23:0x0063, B:25:0x006d, B:26:0x0076, B:28:0x0086, B:32:0x008f, B:39:0x009d, B:41:0x00a3, B:46:0x00b6, B:48:0x00bc, B:56:0x00ca, B:58:0x00d4, B:62:0x00e1, B:64:0x00e7, B:65:0x00ec, B:59:0x00d8, B:61:0x00de, B:42:0x00a7, B:44:0x00b1), top: B:70:0x0006 }] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void call() {
                    /*
                        Method dump skipped, instructions count: 293
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.AnonymousClass2.call():void");
                }
            });
        }
    }

    public final JSONObject filterJson(JSONObject jSONObject, List<String> list) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (list != null && list.contains(next)) {
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        return jSONObject2;
    }

    public final void hookCallback(Callback callback, Object... callbackParams) {
        String strValueOf;
        BridgeInfo bridgeInfo;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(callbackParams, "callbackParams");
        if (C304100zs.LIZ() && (bridgeInfo = cache.get((strValueOf = String.valueOf(callback.hashCode())))) != null) {
            if (!CollectionsKt___CollectionsKt.contains(resultBlackList(), bridgeInfo.getName())) {
                bridgeInfo.setResult(listToJsonObject(ArraysKt___ArraysKt.toList(callbackParams)));
            }
            report(bridgeInfo, new ALambdaS122S1000000_27(strValueOf, 0));
        }
    }

    private final Boolean checkEnableBridgeHook(HashSet<String> hashSet, List<String> list, List<? extends Object> list2) {
        String str = list.get(0);
        Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default((CharSequence) list.get(0), new String[]{"/"}, false, 0, 6, (Object) null));
        String str2 = list.get(1);
        String str3 = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "XBridgeLynxModule", false, 2, (Object) null) && Intrinsics.areEqual(str2, "call") && Intrinsics.areEqual(objLast, "XBridgeLynxModule")) {
            try {
                Object obj = list2.get(0);
                if (obj instanceof String) {
                    str3 = (String) obj;
                }
                if (CollectionsKt___CollectionsKt.contains(hashSet, str3)) {
                    return Boolean.TRUE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.la.ly.lyn51", "chenabrho", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return Boolean.FALSE;
    }

    public final boolean hookParams(Context context, String[] metaInfo, Object... params) {
        C404430Fmg lynxBridgeHookOpt;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (!C304100zs.LIZ()) {
                return false;
            }
            IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
            if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
                lynxBridgeHookOpt = iBulletServiceCreateIBulletServicebyMonsterPlugin.getLynxBridgeHookOpt();
            } else {
                lynxBridgeHookOpt = null;
            }
            if (lynxBridgeHookOpt != null && lynxBridgeHookOpt.LIZ && Intrinsics.areEqual(INSTANCE.checkEnableBridgeHook(lynxBridgeHookOpt.LIZIZ, ArraysKt___ArraysKt.toList(metaInfo), ArraysKt___ArraysKt.toList(params)), Boolean.TRUE)) {
                return false;
            }
            LynxBridgeHook lynxBridgeHook = INSTANCE;
            BridgeInfo bridgeInfo = lynxBridgeHook.getBridgeInfo(context, ArraysKt___ArraysKt.toList(metaInfo), ArraysKt___ArraysKt.toList(params));
            String id2 = bridgeInfo.getId();
            id = id2;
            cache.put(id2, bridgeInfo);
            String name = bridgeInfo.getName();
            if (name == null) {
                name = "";
            }
            BridgeCallContext bridgeCallContext = new BridgeCallContext(name, BridgeCallContext.ContainerType.Lynx, bridgeInfo.getModule(), bridgeInfo.getNamespace(), bridgeInfo.getUrl(), null, null);
            StringBuilder sb = new StringBuilder();
            sb.append("meta info = ");
            StringBuilder sb2 = new StringBuilder();
            for (String str : metaInfo) {
                sb2.append(str);
                sb2.append(" ");
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            lynxBridgeHook.log(sb.toString());
            if (!BridgeChecker.checkBridgeCallable(bridgeCallContext)) {
                LynxBridgeHook lynxBridgeHook2 = INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onBridgeIntercept context = ");
                sb3.append(bridgeCallContext);
                lynxBridgeHook2.log(StringBuilderCache.release(sb3));
                return true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.la.ly.lyn51", "hop", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.security.lancet.lynx.BridgeInfo getBridgeInfo(android.content.Context r20, java.util.List<java.lang.String> r21, java.util.List<? extends java.lang.Object> r22) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.getBridgeInfo(android.content.Context, java.util.List, java.util.List):com.bytedance.ies.security.lancet.lynx.BridgeInfo");
    }
}
