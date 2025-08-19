package com.bytedance.bdp.app.miniapp.pkg.app;

import X.C0IX2;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS13S1100100_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppFileDao {
    public final Context LIZ;
    public AppConfig LIZIZ;
    public final ConcurrentHashMap<String, PkgReader> LIZJ;
    public String attachedContextId;
    public final String cachePkgId;
    public final MiniAppMetaInfo metaInfo;
    public SchemaInfo schema;

    public final AppConfig getAppConfig() {
        return this.LIZIZ;
    }

    public final File LIZIZ() {
        Context context = this.LIZ;
        MiniAppMetaInfo miniAppMetaInfo = this.metaInfo;
        return MiniAppFileManager.getAppVerDir(context, miniAppMetaInfo.appId, miniAppMetaInfo.versionCode, RequestType.normal);
    }

    public final Chain<Boolean> isFirstLaunch() {
        return LIZJ().map(new Function2<Flow, JSONObject, Boolean>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao.isFirstLaunch.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Flow flow, JSONObject jSONObject) {
                Flow map = flow;
                JSONObject extra = jSONObject;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (extra.optJSONObject("is_launched") == null) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(!r2.optBoolean(String.valueOf(MiniAppFileDao.this.metaInfo.versionCode), false));
            }
        });
    }

    public final void markLaunchVersionCode() {
        LJ(new Function1<JSONObject, JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao.markLaunchVersionCode.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject extra = jSONObject;
                Intrinsics.checkNotNullParameter(extra, "extra");
                JSONObject jSONObjectOptJSONObject = extra.optJSONObject("is_launched");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    extra.put("is_launched", jSONObjectOptJSONObject);
                }
                jSONObjectOptJSONObject.put(String.valueOf(MiniAppFileDao.this.metaInfo.versionCode), true);
                if (jSONObjectOptJSONObject.length() > 20) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "launchedRecord.keys()");
                    while (itKeys.hasNext()) {
                        arrayList.add(itKeys.next());
                    }
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Cr
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                return ComparisonsKt__ComparisonsKt.compareValues((String) t2, (String) t3);
                            }
                        });
                    }
                    while (arrayList.size() > 20) {
                        jSONObjectOptJSONObject.remove((String) arrayList.remove(0));
                    }
                    jSONObjectOptJSONObject.remove(jSONObjectOptJSONObject.keys().next());
                }
                return extra;
            }
        });
    }

    public final Chain<Pair<String, Long>> LIZ() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.LongRef longRef = new Ref.LongRef();
        return MiniAppFileManager.LJIJ(this.LIZ, this.metaInfo.appId, new ALambdaS234S0300000_11(this, (MiniAppFileDao) objectRef, (Ref.ObjectRef<String>) longRef, (Ref.LongRef) 2)).map(new Function2<Flow, Boolean, Pair<? extends String, ? extends Long>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao$checkAndCleanPreloadRecord$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Long> invoke(Flow flow, Boolean bool) {
                Flow map = flow;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(map, "$this$map");
                if (objectRef.element.length() > 0) {
                    return TuplesKt.to(objectRef.element, Long.valueOf(longRef.element));
                }
                return null;
            }
        });
    }

    public final Chain<JSONObject> LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.metaInfo.appId);
        sb.append("-extraJson_lock");
        Object objRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.lock(objRelease);
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 96));
        chainJoin.unlock(objRelease);
        return chainJoin;
    }

    public final MiniAppPkgInfo getMainPkgInfoDepend() {
        for (MiniAppPkgInfo miniAppPkgInfo : this.metaInfo.getPkgList()) {
            if (miniAppPkgInfo.isMain) {
                return miniAppPkgInfo;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void clearPkgUnimportantCache() {
        Object objCreateFailure;
        synchronized (this.LIZJ) {
            if (this.attachedContextId != null) {
                return;
            }
            Iterator<Map.Entry<String, PkgReader>> it = this.LIZJ.entrySet().iterator();
            while (it.hasNext()) {
                PkgReader value = it.next().getValue();
                if (value.LJFF != null) {
                    it.remove();
                } else {
                    try {
                        value.LIZIZ();
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.MiniAppFileDao", "clearPkgUnimportantCache", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clearUnimportantCache error:");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        BdpLogger.e("MiniAppFileDao", StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public final void LJ(Function1<? super JSONObject, ? extends JSONObject> function1) {
        MiniAppFileManager.LJIJ(this.LIZ, this.metaInfo.appId, function1).start();
    }

    public final void LJFF(final long j) {
        LJ(new Function1<JSONObject, JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao$updatePkgUpdatedTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject extra = jSONObject;
                Intrinsics.checkNotNullParameter(extra, "extra");
                JSONObject jSONObjectPut = extra.put("pkg_update_time", j);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "extra.put(MiniAppFileMan…er.PKG_UPDATE_TIME, time)");
                return jSONObjectPut;
            }
        });
    }

    public final PkgReader createPkgReader(MiniAppPkgInfo pkgInfo) {
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        return new MiniAppPkgReader(this, pkgInfo, false);
    }

    public final void updateLastStartupTime(final long j) {
        LJ(new Function1<JSONObject, JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao.updateLastStartupTime.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject extra = jSONObject;
                Intrinsics.checkNotNullParameter(extra, "extra");
                JSONObject jSONObjectPut = extra.put("last_startup_time", j);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "extra.put(MiniAppFileMan….LAST_STARTUP_TIME, time)");
                return jSONObjectPut;
            }
        });
    }

    public final PkgReader getCachedPkgReader(String rootPath) {
        PkgReader pkgReader;
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        synchronized (this.LIZJ) {
            pkgReader = this.LIZJ.get(rootPath);
        }
        return pkgReader;
    }

    public final void updatePreloadRecord(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        LJ(new ALambdaS13S1100100_11(this, preloadId, System.currentTimeMillis(), 0));
    }

    public final Chain<AppConfig> LIZLLL(boolean z) {
        AppConfig appConfig = this.LIZIZ;
        if (appConfig != null && (!z || appConfig.appConfigJson.length() != 0 || !this.metaInfo.LJIJJLI)) {
            return Chain.Companion.simple(appConfig);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app-config-");
        sb.append(this.metaInfo.appId);
        String strRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        chainCreate.lock(strRelease);
        chainCreate.trace("load and parse appConfig");
        Chain<N> map = chainCreate.map(new ALambdaS163S0110000_11(this, z, 0));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(28);
        Chain<AppConfig> chainCatchJava = map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoC
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
        chainCatchJava.unlock(strRelease);
        return chainCatchJava;
    }

    public final MiniAppPkgInfo getPkgInfoDependByFilePath(String filePath) {
        Object next;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        List<MiniAppPkgInfo> pkgList = this.metaInfo.getPkgList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pkgList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (StringsKt__StringsJVMKt.startsWith$default(filePath, ((MiniAppPkgInfo) next2).root, false, 2, null)) {
                arrayList.add(next2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int length = ((MiniAppPkgInfo) next).root.length();
                do {
                    Object next3 = it2.next();
                    int length2 = ((MiniAppPkgInfo) next3).root.length();
                    if (length < length2) {
                        next = next3;
                        length = length2;
                    }
                } while (it2.hasNext());
            }
        }
        MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) next;
        if (miniAppPkgInfo == null) {
            return getMainPkgInfoDepend();
        }
        return miniAppPkgInfo;
    }

    public final PkgReader getPkgReaderAndCached(MiniAppPkgInfo pkgInfo) {
        PkgReader miniAppPkgReader;
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        synchronized (this.LIZJ) {
            PkgReader pkgReader = this.LIZJ.get(pkgInfo.root);
            if (pkgReader != null) {
                return pkgReader;
            }
            SchemaInfo schemaInfo = this.schema;
            if (schemaInfo != null && schemaInfo.isPushDebug()) {
                miniAppPkgReader = new MiniAppDebugPkgReader(this, pkgInfo);
            } else {
                miniAppPkgReader = new MiniAppPkgReader(this, pkgInfo, false);
            }
            if (BdpTrace.ENABLE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get pkgReader:");
                sb.append(pkgInfo.root);
                sb.append(" from ");
                sb.append(miniAppPkgReader.getSourceType().LIZ);
                sb.append(" and start loading");
                BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
            }
            this.LIZJ.put(pkgInfo.root, miniAppPkgReader);
            miniAppPkgReader.LJIILIIL();
            return miniAppPkgReader;
        }
    }

    public final Chain<AppConfig> loadAppConfig(String startPageUrl) {
        Intrinsics.checkNotNullParameter(startPageUrl, "startPageUrl");
        if (this.metaInfo.LJIIJJI()) {
            return LIZLLL(false);
        }
        if (C0IX2.LIZ(this.metaInfo)) {
            return Chain.Companion.simple(AppConfigParser.LJ(this.metaInfo));
        }
        AppConfig appConfig = this.LIZIZ;
        if (appConfig != null) {
            return Chain.Companion.simple(appConfig);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app-config-");
        sb.append(this.metaInfo.appId);
        String strRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        chainCreate.lock(strRelease);
        chainCreate.trace("load and parse appConfig");
        Chain<N> map = chainCreate.map(new ALambdaS230S1100000_11(this, startPageUrl, 8));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(29);
        Chain<AppConfig> chainCatchJava = map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoD
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
        chainCatchJava.unlock(strRelease);
        return chainCatchJava;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File getPkgFile(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao.getPkgFile(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo):java.io.File");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MiniAppPkgInfo[] getPkgInfoDependByPageUrl(String page) {
        Object next;
        Intrinsics.checkNotNullParameter(page, "page");
        if (this.metaInfo.LJIIJJI()) {
            return new MiniAppPkgInfo[0];
        }
        if (C0IX2.LIZ(this.metaInfo)) {
            return new MiniAppPkgInfo[0];
        }
        List<MiniAppPkgInfo> pkgList = this.metaInfo.getPkgList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pkgList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) next2;
            if (StringsKt__StringsJVMKt.startsWith$default(page, miniAppPkgInfo.root, false, 2, null) || Intrinsics.areEqual(page, miniAppPkgInfo.root)) {
                arrayList.add(next2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int length = ((MiniAppPkgInfo) next).root.length();
                do {
                    Object next3 = it2.next();
                    int length2 = ((MiniAppPkgInfo) next3).root.length();
                    if (length < length2) {
                        next = next3;
                        length = length2;
                    }
                } while (it2.hasNext());
            }
        }
        MiniAppPkgInfo miniAppPkgInfo2 = (MiniAppPkgInfo) next;
        if (miniAppPkgInfo2 != null && miniAppPkgInfo2.isIndependent()) {
            return new MiniAppPkgInfo[]{miniAppPkgInfo2};
        }
        if (this.metaInfo.LJIIL(page) && ((Boolean) BdpAnnieConfig.LJIIL.getValue()).booleanValue() && BdpAnnieConfig.LIZ(this.metaInfo.appId)) {
            Iterator<T> it3 = this.metaInfo.getPkgList().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next4 = it3.next();
                if (((MiniAppPkgInfo) next4).LJIILIIL) {
                    if (next4 != null) {
                        return new MiniAppPkgInfo[]{next4};
                    }
                }
            }
        }
        for (MiniAppPkgInfo miniAppPkgInfo3 : this.metaInfo.getPkgList()) {
            if (miniAppPkgInfo3.isMain) {
                if (miniAppPkgInfo2 != null && !miniAppPkgInfo2.isMain) {
                    return new MiniAppPkgInfo[]{miniAppPkgInfo3, miniAppPkgInfo2};
                }
                return new MiniAppPkgInfo[]{miniAppPkgInfo3};
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public MiniAppFileDao(Context context, MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.LIZ = context;
        this.metaInfo = metaInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(metaInfo.appId);
        sb.append('_');
        sb.append(metaInfo.versionCode);
        sb.append('_');
        sb.append(metaInfo.getVersionType().name());
        this.cachePkgId = StringBuilderCache.release(sb);
        this.LIZJ = new ConcurrentHashMap<>();
    }
}
