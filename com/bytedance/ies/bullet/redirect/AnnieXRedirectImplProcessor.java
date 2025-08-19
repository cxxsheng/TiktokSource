package com.bytedance.ies.bullet.redirect;

import X.C0HPW;
import X.C0M5C;
import X.C1024030ce6;
import X.C1146850fqC;
import X.C1F5P;
import X.C1F5V;
import X.C2301611EwG;
import X.C2305251F5c;
import X.C2305261F5d;
import X.C2305271F5e;
import X.C800110VKc;
import Y.AConsumerS0S0301100_50;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.redirect.AnnieXRedirectImplProcessor;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.redirect.data.RedirectException;
import com.bytedance.ies.bullet.redirect.helper.OptimizeMainThreadScheduler;
import com.bytedance.ies.bullet.redirect.interceptors.GeckoCDNInterceptor;
import com.bytedance.ies.bullet.settings.data.IBulletSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AnnieXRedirectImplProcessor implements IAnnieXRedirectProcessor {
    public boolean LIZJ;
    public final ArrayList<C0M5C> LIZ = new ArrayList<>();
    public final int LIZIZ = 3;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(157));

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1F5l] */
    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor
    public final void LIZ(C1024030ce6 initInfo) {
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        if (this.LIZJ) {
            return;
        }
        synchronized (this) {
            HybridLogger.INSTANCE.i("AnnieXRedirectTag", "AnnieX redirect init start", null, null);
            this.LIZJ = true;
            final String str = initInfo.LIZ;
            if (str != null) {
                Map<Integer, C1F5V> map = C1F5V.LIZ;
                C1F5V.LIZ.put(1, new C1F5V(str) { // from class: X.0aPS
                    public final int LIZIZ;
                    public final int LIZJ;
                    public final int LIZLLL;
                    public final int LJ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                        Intrinsics.checkNotNullParameter(str, "appVersion");
                        Triple tripleLIZIZ = LIZIZ(str);
                        int iIntValue = ((Number) tripleLIZIZ.getFirst()).intValue();
                        int iIntValue2 = ((Number) tripleLIZIZ.getSecond()).intValue();
                        int iIntValue3 = ((Number) tripleLIZIZ.getThird()).intValue();
                        this.LIZIZ = iIntValue;
                        this.LIZJ = iIntValue2;
                        this.LIZLLL = iIntValue3;
                        this.LJ = iIntValue3 + (iIntValue2 * 1000) + (iIntValue * 1000000);
                    }

                    public static Triple LIZIZ(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version, new String[]{"."}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() != 3) {
                            return new Triple(-1, -1, -1);
                        }
                        return new Triple(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(2))));
                    }

                    @Override // X.C1F5V
                    public final boolean LIZ(C1F5X redirectRule) {
                        Intrinsics.checkNotNullParameter(redirectRule, "redirectRule");
                        String targetVersion = redirectRule.LIZLLL.optString("targetValue");
                        int iOptInt = redirectRule.LIZLLL.optInt("rule", -1);
                        if (iOptInt != -1) {
                            Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                            if (targetVersion.length() > 0) {
                                if (this.LIZIZ == -1 || this.LIZJ == -1 || this.LIZLLL == -1) {
                                    return false;
                                }
                                Triple tripleLIZIZ = LIZIZ(targetVersion);
                                int iIntValue = ((Number) tripleLIZIZ.getFirst()).intValue();
                                int iIntValue2 = ((Number) tripleLIZIZ.getThird()).intValue() + (((Number) tripleLIZIZ.getSecond()).intValue() * 1000) + (iIntValue * 1000000);
                                if (iOptInt != 0) {
                                    if (iOptInt != 1) {
                                        if (iOptInt != 2) {
                                            if (iOptInt != 3) {
                                                if (iOptInt != 4) {
                                                    if (iOptInt == 5 && this.LJ != iIntValue2) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                if (this.LJ - iIntValue2 <= 0) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                            if (this.LJ - iIntValue2 >= 0) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        if (this.LJ - iIntValue2 < 0) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    if (this.LJ - iIntValue2 > 0) {
                                        return true;
                                    }
                                    return false;
                                }
                                if (this.LJ == iIntValue2) {
                                    return true;
                                }
                                return false;
                            }
                            "targetValue not exists, please check config".toString();
                            throw new IllegalStateException("targetValue not exists, please check config");
                        }
                        "rule value not exists, please check config".toString();
                        throw new IllegalStateException("rule value not exists, please check config");
                    }
                });
            }
            Map<Integer, C1F5V> map2 = C1F5V.LIZ;
            C1F5V.LIZ.put(2, new C1F5V() { // from class: X.1F5S
                @Override // X.C1F5V
                public final boolean LIZ(C1F5X redirectRule) {
                    Intrinsics.checkNotNullParameter(redirectRule, "redirectRule");
                    long jOptLong = redirectRule.LIZLLL.optLong("startTime", 0L);
                    long jOptLong2 = redirectRule.LIZLLL.optLong("endTime", Long.MAX_VALUE);
                    if (jOptLong == 0 && jOptLong2 == Long.MAX_VALUE) {
                        "startTime and endTime not exists, please check config".toString();
                        throw new IllegalStateException("startTime and endTime not exists, please check config");
                    }
                    if (jOptLong < jOptLong2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jOptLong <= jCurrentTimeMillis && jCurrentTimeMillis < jOptLong2) {
                            return true;
                        }
                        return false;
                    }
                    "startTime must less than endTime, please check config".toString();
                    throw new IllegalStateException("startTime must less than endTime, please check config");
                }
            });
            this.LIZ.add(new GeckoCDNInterceptor(new Object() { // from class: X.1F5l
            }, initInfo.LIZIZ));
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1F5j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.redirect("sslocal://annie_redirect?entry=initialize", null);
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor
    public final boolean LIZIZ(Uri uri) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C2305251F5c annieXRedirectConfig = ((IBulletSettings) this.LIZLLL.getValue()).getAnnieXRedirectConfig();
        if (annieXRedirectConfig == null || (jSONArray = annieXRedirectConfig.LIZJ()) == null) {
            jSONArray = new JSONArray();
            jSONArray.put("lynxview");
            jSONArray.put("lynxview_popoup");
            jSONArray.put("webview");
            jSONArray.put("polaris/lynx");
            jSONArray.put("hunter_lynxview");
            jSONArray.put("hunter_popup");
            jSONArray.put("webcast_redirect");
            jSONArray.put("webcast_lynxview");
            jSONArray.put("webcast_webview");
        }
        String host = uri.getHost();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(JSONArrayProtectorUtils.getString(jSONArray, i), host)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor
    public final boolean redirect(String schema, IAnnieXRedirectProcessor.RedirectCallback redirectCallback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1F5P c1f5pLIZJ = LIZJ(schema, true);
        if (c1f5pLIZJ == null) {
            return false;
        }
        LJFF(c1f5pLIZJ, redirectCallback, 1);
        return true;
    }

    public static C1F5P LIZJ(String str, boolean z) {
        String str2;
        boolean z2;
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("entry");
        C2305271F5e c2305271F5e = new C2305271F5e();
        c2305271F5e.LIZ.LJIIJ(str);
        c2305271F5e.LIZ.LJIIL();
        C2305261F5d c2305261F5d = c2305271F5e.LIZ;
        if (queryParameter == null) {
            str2 = "";
        } else {
            str2 = queryParameter;
        }
        c2305261F5d.LJI(str2);
        if (queryParameter != null && queryParameter.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (z) {
                c2305271F5e.LIZ(1, "There is no entry field on the Schema link");
            }
            return null;
        }
        if (!TextUtils.equals(uri.getHost(), "annie_redirect")) {
            return null;
        }
        return new C1F5P(str, queryParameter, uri.getQueryParameter("scheme_query"), uri.getQueryParameter("url_query"), uri.getQueryParameter("default_schema"), c2305271F5e, Intrinsics.areEqual(uri.getQueryParameter("decode_query_value"), ProfileManager.VERSION));
    }

    public static String LJ(C1F5P c1f5p, String baseUriString) {
        C0HPW c0hpwLIZLLL;
        C0HPW c0hpw;
        Set<String> queryParameterNames;
        Set<String> queryParameterNames2;
        Uri uri = Uri.parse(c1f5p.LIZ);
        Uri uri2 = Uri.parse(baseUriString);
        if (TextUtils.equals(uri2.getHost(), "annie_redirect")) {
            Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
            Set<String> queryParameterNames3 = uri2.getQueryParameterNames();
            if (queryParameterNames3 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object it : queryParameterNames3) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (C800110VKc.LIZ(it, "entry", "default_schema")) {
                        arrayList.add(it);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    builderClearQuery.appendQueryParameter(str, uri2.getQueryParameter(str));
                }
            }
            if (uri != null && (queryParameterNames2 = uri.getQueryParameterNames()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object it3 : queryParameterNames2) {
                    Intrinsics.checkNotNullExpressionValue(it3, "it");
                    if (!C800110VKc.LIZ(it3, "entry", "default_schema", "url")) {
                        arrayList2.add(it3);
                    }
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    String str2 = (String) it4.next();
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            String string = builderClearQuery.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            return string;
        }
        Intrinsics.checkNotNullParameter(baseUriString, "baseUriString");
        Uri uri3 = Uri.parse(baseUriString);
        Intrinsics.checkNotNullExpressionValue(uri3, "parse(baseUriString)");
        C0HPW c0hpw2 = new C0HPW(uri3);
        C0HPW c0hpwLIZLLL2 = null;
        if (c0hpw2.LIZ("url") != null) {
            c0hpwLIZLLL = c0hpw2.LIZLLL("url");
        } else {
            c0hpwLIZLLL = null;
        }
        if (c0hpw2.LIZ("fallback_url") != null) {
            C0HPW c0hpwLIZLLL3 = c0hpw2.LIZLLL("fallback_url");
            if (c0hpwLIZLLL3 != null && c0hpwLIZLLL3.LIZ("url") != null) {
                c0hpwLIZLLL2 = c0hpwLIZLLL3.LIZLLL("url");
            }
            c0hpw = c0hpwLIZLLL2;
            c0hpwLIZLLL2 = c0hpwLIZLLL3;
        } else {
            c0hpw = null;
        }
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object it5 : queryParameterNames) {
                Intrinsics.checkNotNullExpressionValue(it5, "it");
                if (!C800110VKc.LIZ(it5, "entry", "default_schema", "scheme_query", "url_query", "url", "fallback_url")) {
                    arrayList3.add(it5);
                }
            }
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                String it7 = (String) it6.next();
                Intrinsics.checkNotNullExpressionValue(it7, "it");
                c0hpw2.LIZIZ(it7, uri.getQueryParameter(it7));
                if (c0hpwLIZLLL2 != null) {
                    c0hpwLIZLLL2.LIZIZ(it7, uri.getQueryParameter(it7));
                }
            }
        }
        String str3 = c1f5p.LIZJ;
        if (str3 != null) {
            for (String str4 : (String[]) StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length == 2) {
                    String str5 = strArr[0];
                    String strDecode = strArr[1];
                    if (c1f5p.LJI) {
                        strDecode = Uri.decode(strDecode);
                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(v)");
                    }
                    c0hpw2.LIZIZ(str5, strDecode);
                    if (c0hpwLIZLLL2 != null) {
                        c0hpwLIZLLL2.LIZIZ(str5, strDecode);
                    }
                }
            }
        }
        String str6 = c1f5p.LIZLLL;
        if (str6 != null) {
            for (String str7 : (String[]) StringsKt__StringsKt.split$default((CharSequence) str6, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr2 = (String[]) StringsKt__StringsKt.split$default((CharSequence) str7, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr2.length == 2) {
                    String str8 = strArr2[0];
                    String strDecode2 = strArr2[1];
                    if (c1f5p.LJI) {
                        strDecode2 = Uri.decode(strDecode2);
                        Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(v)");
                    }
                    if (c0hpwLIZLLL != null) {
                        c0hpwLIZLLL.LIZIZ(str8, strDecode2);
                    }
                    if (c0hpw != null) {
                        c0hpw.LIZIZ(str8, strDecode2);
                    }
                }
            }
        }
        return c0hpw2.toString();
    }

    public final void LJFF(final C1F5P redirectInputInfo, IAnnieXRedirectProcessor.RedirectCallback redirectCallback, final int i) {
        Intrinsics.checkNotNullParameter(redirectInputInfo, "redirectInputInfo");
        if (!this.LIZJ) {
            LIZ(new C1024030ce6(BulletEnv.Companion.getInstance().LJFF, null, 6));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<C0M5C> arrayList = this.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<C0M5C> it = arrayList.iterator();
        while (it.hasNext()) {
            final C0M5C next = it.next();
            arrayList2.add(Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.ies.bullet.redirect.AnnieXRedirectImplProcessor$redirect$disposable$1$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C2301611EwG> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        next.LIZ(redirectInputInfo, new ALambdaS897S0100000_13(emitter, (ObservableEmitter<C2301611EwG>) 50), new ALambdaS950S0100000_13(emitter, (ObservableEmitter<Unit>) 4));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.red8.AnnieXRedirectImplProcessor$redirect$disposable$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        emitter.onError(new RedirectException(-1, message, null));
                    }
                }
            }));
        }
        Intrinsics.checkNotNullExpressionValue(Observable.concat(arrayList2).firstOrError().doOnSubscribe(new Consumer() { // from class: X.15CH
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = i;
                AnnieXRedirectImplProcessor annieXRedirectImplProcessor = this;
                if (i2 < annieXRedirectImplProcessor.LIZIZ) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("redirect recursion must less than ");
                sb.append(annieXRedirectImplProcessor.LIZIZ);
                sb.append(" depth");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }).observeOn((Scheduler) OptimizeMainThreadScheduler.LIZ.getValue()).subscribe(new AConsumerS0S0301100_50(this, redirectInputInfo, redirectCallback, jCurrentTimeMillis, i, 0), new AConsumerS0S0301100_50(this, redirectInputInfo, redirectCallback, jCurrentTimeMillis, i, 1)), "fun redirect(redirectInp…        return true\n    }");
    }

    public final void LIZLLL(C1F5P c1f5p, C2301611EwG c2301611EwG, Throwable th, IAnnieXRedirectProcessor.RedirectCallback redirectCallback, long j, int i) {
        boolean z;
        String message;
        String strRelease;
        int code;
        C2305261F5d c2305261F5d;
        String strLIZIZ;
        C2305261F5d c2305261F5d2;
        C2305261F5d c2305261F5d3;
        String str;
        C2305261F5d c2305261F5d4;
        Integer num;
        if (Intrinsics.areEqual(c1f5p.LIZ, "sslocal://annie_redirect?entry=initialize")) {
            HybridLogger.INSTANCE.i("AnnieXRedirectTag", "AnnieX redirect init finish", null, null);
            return;
        }
        C2305271F5e c2305271F5e = c1f5p.LJFF;
        if (c2305271F5e != null) {
            c2305271F5e.LIZ.LJIIIZ(i);
            c2305271F5e.LIZJ.LIZ(j);
        }
        if (c2301611EwG != null && (num = c2301611EwG.LIZIZ) != null && num.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (str = c2301611EwG.LIZ) != null) {
            String strLJ = LJ(c1f5p, str);
            C2305271F5e c2305271F5e2 = c1f5p.LJFF;
            if (c2305271F5e2 != null && (c2305261F5d4 = c2305271F5e2.LIZ) != null) {
                c2305261F5d4.LJIIJJI(strLJ);
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("redirect success: schema {");
            sb.append(c1f5p.LIZ);
            sb.append("} to {");
            sb.append(strLJ);
            sb.append('}');
            hybridLogger.i("AnnieXRedirectTag", StringBuilderCache.release(sb), null, null);
            C1F5P c1f5pLIZJ = LIZJ(strLJ, false);
            if (c1f5pLIZJ != null) {
                LJFF(c1f5pLIZJ, redirectCallback, i + 1);
            } else if (redirectCallback != null) {
                redirectCallback.onSuccess(strLJ);
            }
            C2305271F5e c2305271F5e3 = c1f5p.LJFF;
            if (c2305271F5e3 != null && (!Intrinsics.areEqual(c2305271F5e3.LIZ.LIZ(), "sslocal://annie_redirect?entry=initialize"))) {
                c2305271F5e3.LIZ.LJIILIIL(1);
                Gson gson = C1146850fqC.LIZ;
                String strLIZIZ2 = C1146850fqC.LIZIZ(c2305271F5e3.LIZ);
                String strLIZIZ3 = C1146850fqC.LIZIZ(c2305271F5e3.LIZJ);
                String strLIZIZ4 = C1146850fqC.LIZIZ(c2305271F5e3.LIZIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report Success: \n category: ");
                sb2.append(strLIZIZ2);
                sb2.append(";\n metric: ");
                sb2.append(strLIZIZ3);
                sb2.append(";\n extras: ");
                sb2.append(strLIZIZ4);
                sb2.append(";\n");
                hybridLogger.i("AnnieXRedirectTag", StringBuilderCache.release(sb2), null, null);
                HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
                CustomInfo.Builder builder = new CustomInfo.Builder("annie_schema_redirect_status");
                builder.setBid("Annie");
                builder.setCategory(new JSONObject(strLIZIZ2));
                builder.setMetric(new JSONObject(strLIZIZ3));
                builder.setExtra(new JSONObject(strLIZIZ4));
                builder.setSample(1);
                hybridMultiMonitor.customReport(builder.build());
                return;
            }
            return;
        }
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty(c1f5p.LJ)) {
            String str2 = c1f5p.LJ;
            if (str2 == null) {
                str2 = "";
            }
            String strLJ2 = LJ(c1f5p, str2);
            C2305271F5e c2305271F5e4 = c1f5p.LJFF;
            if (c2305271F5e4 != null && (c2305261F5d3 = c2305271F5e4.LIZ) != null) {
                c2305261F5d3.LJFF(str2);
            }
            C2305271F5e c2305271F5e5 = c1f5p.LJFF;
            if (c2305271F5e5 != null && (c2305261F5d2 = c2305271F5e5.LIZ) != null) {
                c2305261F5d2.LJIIJJI(strLJ2);
            }
            C1F5P c1f5pLIZJ2 = LIZJ(strLJ2, false);
            if (c1f5pLIZJ2 != null) {
                LJFF(c1f5pLIZJ2, redirectCallback, i + 1);
            } else if (redirectCallback != null) {
                redirectCallback.onSuccess(strLJ2);
            }
        }
        if (th instanceof RedirectException) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                String message2 = cause.getMessage();
                if (message2 != null && message2.length() != 0) {
                    printWriter.print(" | ");
                    printWriter.print(cause.getMessage());
                }
            }
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "writer.toString()");
            code = ((RedirectException) th).getCode();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("redirect FAILED: schema ");
            sb3.append(c1f5p.LIZ);
            sb3.append(", reason：");
            sb3.append(string);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("redirect FAILED: schema ");
            sb4.append(c1f5p.LIZ);
            sb4.append(", reason：");
            sb4.append(message);
            strRelease = StringBuilderCache.release(sb4);
            code = -1;
        }
        C2305271F5e c2305271F5e6 = c1f5p.LJFF;
        if (c2305271F5e6 != null) {
            c2305271F5e6.LIZ(code, strRelease);
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        hybridLogger2.e("AnnieXRedirectTag", strRelease, null, null);
        C2305271F5e c2305271F5e7 = c1f5p.LJFF;
        if (c2305271F5e7 == null || (c2305261F5d = c2305271F5e7.LIZ) == null || (strLIZIZ = c2305261F5d.LIZIZ()) == null || strLIZIZ.length() == 0) {
            if (redirectCallback != null) {
                redirectCallback.onFail(code, strRelease);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("redirect fail: raw schema {");
            sb5.append(c1f5p.LIZ);
            sb5.append("};error code: ");
            sb5.append(code);
            sb5.append("; error msg: ");
            sb5.append(strRelease);
            hybridLogger2.i("AnnieXRedirectTag", StringBuilderCache.release(sb5), null, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(BulletEnv.Companion.getInstance().getApplication(), "加载失败，请重试", 0));
        }
    }
}
