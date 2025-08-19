package com.bytedance.ies.bullet.service.sdk;

import X.C1517310pTi;
import X.C1526400piN;
import X.C1526410piO;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.ISchemaMonitor;
import com.bytedance.ies.bullet.service.schema.SchemaMonitorEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SchemaService {
    public static final Companion Companion = new Companion();
    public static final Lazy<SchemaService> instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(167));
    public final C1517310pTi _schemaMonitor = new ISchemaMonitor() { // from class: X.0pTi
        @Override // com.bytedance.ies.bullet.service.schema.ISchemaMonitor
        public final void log(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // com.bytedance.ies.bullet.service.schema.ISchemaMonitor
        public final void report(SchemaMonitorEvent event, ISchemaData schemaData, Map<String, String> info, Map<String, String> map, Map<String, Long> map2) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(schemaData, "schemaData");
            Intrinsics.checkNotNullParameter(info, "info");
        }
    };
    public final C1526410piO _urlParser = new C1526410piO();
    public Map<String, GlobalSchemaConfig> _configForBid = new LinkedHashMap();
    public Map<Uri, SchemaConfig> _configForUrl = new LinkedHashMap();
    public ConcurrentHashMap<Uri, ISchemaData> _schemaDataCache = new ConcurrentHashMap<>();

    /* loaded from: classes6.dex */
    public static final class Companion {
        public final SchemaService getInstance() {
            return SchemaService.instance$delegate.getValue();
        }
    }

    public final boolean containsConfig(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        return this._configForBid.containsKey(bid);
    }

    public final ISchemaData generateSchemaData(String str, Uri url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return generateSchemaData(str, url, false);
    }

    public final boolean bindConfig(String bid, GlobalSchemaConfig globalSchemaConfig) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(globalSchemaConfig, "globalSchemaConfig");
        if (this._configForBid.containsKey(bid)) {
            return false;
        }
        this._configForBid.put(bid, globalSchemaConfig);
        return true;
    }

    public final ISchemaData getSchemaDataFromCache(Uri url, Bundle bundle) {
        C1526400piN c1526400piN;
        Intrinsics.checkNotNullParameter(url, "url");
        ISchemaData iSchemaDataRemove = this._schemaDataCache.remove(url);
        if (bundle != null && (iSchemaDataRemove instanceof C1526400piN) && (c1526400piN = (C1526400piN) iSchemaDataRemove) != null && c1526400piN.LIZIZ == null) {
            c1526400piN.LIZ(bundle);
        }
        return iSchemaDataRemove;
    }

    public final boolean bindConfig(Uri url, SchemaConfig schemaConfig) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(schemaConfig, "schemaConfig");
        if (Intrinsics.areEqual(url, Uri.EMPTY)) {
            return false;
        }
        SchemaConfig schemaConfig2 = this._configForUrl.get(url);
        if (schemaConfig2 != null) {
            schemaConfig2.addInterceptors(schemaConfig.getInterceptors());
            return false;
        }
        this._configForUrl.put(url, schemaConfig);
        return true;
    }

    public final <T extends ISchemaModel> T generateSchemaModel(ISchemaData schemaData, Class<? extends T> type) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!ISchemaModel.class.isAssignableFrom(type)) {
            return null;
        }
        try {
            C1526400piN c1526400piN = (C1526400piN) schemaData;
            c1526400piN.getClass();
            c1526400piN.LJIIL = System.currentTimeMillis();
            T tNewInstance = type.newInstance();
            tNewInstance.initWithData(schemaData);
            String simpleName = type.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "type.simpleName");
            c1526400piN.LIZJ(simpleName);
            return tNewInstance;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.sch29", "gescmod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final ISchemaData generateSchemaData(String str, Uri url, boolean z) {
        ISchemaMonitor monitor;
        GlobalSchemaConfig globalSchemaConfig;
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(url, Uri.EMPTY)) {
            return new C1526400piN(url, this._schemaMonitor, z);
        }
        ArrayList arrayList = new ArrayList();
        SchemaConfig schemaConfigRemove = this._configForUrl.remove(url);
        if (schemaConfigRemove != null) {
            arrayList.addAll(schemaConfigRemove.getInterceptors());
        }
        if (str != null && ((globalSchemaConfig = this._configForBid.get(str)) != null || (globalSchemaConfig = this._configForBid.get("default_bid")) != null)) {
            monitor = globalSchemaConfig.getMonitor();
            arrayList.addAll(globalSchemaConfig.getInterceptors());
        } else {
            monitor = null;
        }
        C1526410piO c1526410piO = this._urlParser;
        if (monitor == null) {
            monitor = this._schemaMonitor;
        }
        c1526410piO.getClass();
        return C1526410piO.LIZ(url, arrayList, monitor, z);
    }

    public final void generateSchemaDataInCache(String str, Uri url, SchemaConfig schemaConfig) {
        ISchemaMonitor monitor;
        GlobalSchemaConfig globalSchemaConfig;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(schemaConfig, "schemaConfig");
        if (str != null && ((globalSchemaConfig = this._configForBid.get(str)) != null || (globalSchemaConfig = this._configForBid.get("default_bid")) != null)) {
            monitor = globalSchemaConfig.getMonitor();
            schemaConfig.addInterceptors(globalSchemaConfig.getInterceptors());
        } else {
            monitor = null;
        }
        ConcurrentHashMap<Uri, ISchemaData> concurrentHashMap = this._schemaDataCache;
        C1526410piO c1526410piO = this._urlParser;
        List<ISchemaInterceptor> interceptors = schemaConfig.getInterceptors();
        if (monitor == null) {
            monitor = this._schemaMonitor;
        }
        c1526410piO.getClass();
        concurrentHashMap.put(url, C1526410piO.LIZ(url, interceptors, monitor, false));
    }
}
