package com.bytedance.bdp.app.miniapp.pkg.app;

import O.O;
import X.C471770IVg;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.core.KernelInitFlag;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ListOptional;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.unisus.proto.plugin.PrefetchResult;
import com.bytedance.unisus.uniservice.plugin.PluginGroup;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class MiniAppSources {
    public static final MiniAppSources INSTANCE = new MiniAppSources();
    public static final ConcurrentHashMap<String, MiniAppMetaInfo> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(110));
    public static final LinkedHashMap<String, MiniAppFileDao> LIZJ = new LinkedHashMap<>(0, 0.75f, true);

    @JvmStatic
    public static final void LJII() {
        MiniAppMetaInfo miniAppMetaInfo;
        LinkedHashMap<String, MiniAppFileDao> linkedHashMap = LIZJ;
        synchronized (linkedHashMap) {
            int size = linkedHashMap.size();
            Lazy lazy = LIZIZ;
            if (size > ((Number) lazy.getValue()).intValue()) {
                int size2 = linkedHashMap.size() - ((Number) lazy.getValue()).intValue();
                ArrayList arrayList = new ArrayList(size2);
                for (Map.Entry<String, MiniAppFileDao> entry : linkedHashMap.entrySet()) {
                    if (entry.getValue().attachedContextId == null) {
                        arrayList.add(entry.getValue());
                        size2--;
                        if (size2 <= 0) {
                            break;
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MiniAppFileDao miniAppFileDaoRemove = LIZJ.remove(((MiniAppFileDao) it.next()).metaInfo.appId);
                    if (miniAppFileDaoRemove != null && (miniAppMetaInfo = miniAppFileDaoRemove.metaInfo) != null) {
                        miniAppMetaInfo.LJ();
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LJI(String str) {
        LinkedHashMap<String, MiniAppFileDao> linkedHashMap = LIZJ;
        synchronized (linkedHashMap) {
            MiniAppFileDao miniAppFileDaoRemove = linkedHashMap.remove(str);
            if (miniAppFileDaoRemove != null) {
                miniAppFileDaoRemove.metaInfo.LJ();
            }
        }
    }

    @JvmStatic
    public static final MiniAppFileDao getFileDao(String cacheId) {
        MiniAppFileDao miniAppFileDao;
        Intrinsics.checkNotNullParameter(cacheId, "cacheId");
        LinkedHashMap<String, MiniAppFileDao> linkedHashMap = LIZJ;
        synchronized (linkedHashMap) {
            miniAppFileDao = linkedHashMap.get(cacheId);
        }
        return miniAppFileDao;
    }

    @JvmStatic
    public static final String getFileDaoCacheId(SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(schema.getAppId());
        sb.append('_');
        sb.append(schema.getVersionType().name());
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String regularPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt__StringsJVMKt.startsWith$default(path, "./", false, 2, null)) {
            String strSubstring = path.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
            return path;
        }
        String strSubstring2 = path.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    @JvmStatic
    public static final Chain<List<PkgFileData>> LIZLLL(MiniAppFileDao fileDao, String str) {
        String pagePath;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (str != null) {
            pagePath = AppConfigParser.getPagePath(str);
        } else {
            pagePath = null;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("loadPageUrlDependPkgInfo MiniAppPkgInfo list");
        return chainCreate.asMulti().appendJoin(new ALambdaS230S1100000_11(fileDao, str, 17)).appendJoin(new ALambdaS230S1100000_11(pagePath, fileDao, 18)).combine(AFLambdaS424S0000000_11.get$arr$(40));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[PHI: r4
      0x0047: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:3:0x0006, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.bdp.appbase.chain.Chain<java.util.List<com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData>> LIZ(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "fileDao"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4 = 0
            if (r6 == 0) goto L47
            java.lang.String r4 = com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser.getPagePath(r6)
            if (r4 == 0) goto L28
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r5.metaInfo
            com.tt.miniapp.PluginManager$PluginEntry r3 = r0.LJIILJJIL(r4)
            if (r3 == 0) goto L28
            com.bytedance.bdp.appbase.chain.Chain$Companion r0 = com.bytedance.bdp.appbase.chain.Chain.Companion
            com.bytedance.bdp.appbase.chain.Chain r2 = r0.create()
            kotlin.jvm.internal.ALambdaS587S0200000_11 r1 = new kotlin.jvm.internal.ALambdaS587S0200000_11
            r0 = 41
            r1.<init>(r3, r5, r0)
            com.bytedance.bdp.appbase.chain.Chain r0 = r2.join(r1)
            return r0
        L28:
            if (r6 == 0) goto L43
            java.lang.String r2 = com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager.getPluginName(r6)
            if (r2 == 0) goto L43
            android.content.Context r1 = r5.LIZ
            com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType r0 = com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType.normal
            com.bytedance.bdp.appbase.chain.Chain r2 = com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources.loadFileDaoAndCached(r1, r2, r0)
            kotlin.jvm.internal.ALambdaS142S1000000_11 r1 = new kotlin.jvm.internal.ALambdaS142S1000000_11
            r0 = 6
            r1.<init>(r6, r0)
            com.bytedance.bdp.appbase.chain.Chain r0 = r2.join(r1)
            return r0
        L43:
            if (r4 == 0) goto L47
            r0 = r4
            goto L49
        L47:
            java.lang.String r0 = ""
        L49:
            com.bytedance.bdp.appbase.chain.Chain r2 = r5.loadAppConfig(r0)
            java.lang.String r0 = "mini app source loadPageFrameJsList"
            r2.trace(r0)
            kotlin.jvm.internal.ALambdaS230S1100000_11 r1 = new kotlin.jvm.internal.ALambdaS230S1100000_11
            r0 = 15
            r1.<init>(r4, r5, r0)
            com.bytedance.bdp.appbase.chain.Chain r0 = r2.join(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources.LIZ(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao, java.lang.String):com.bytedance.bdp.appbase.chain.Chain");
    }

    @JvmStatic
    public static final Chain<List<String>> LIZIZ(MiniAppFileDao fileDao, String path) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length() == 0) {
            Chain.Companion companion = Chain.Companion;
            List listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList<String>()");
            return companion.simple(listEmptyList);
        }
        PluginManager.PluginEntry pluginEntryLJIILJJIL = fileDao.metaInfo.LJIILJJIL(path);
        if (pluginEntryLJIILJJIL != null) {
            return Chain.Companion.simple(CollectionsKt__CollectionsKt.arrayListOf(pluginEntryLJIILJJIL.id));
        }
        if (PluginFileManager.LJI(path)) {
            Chain.Companion companion2 = Chain.Companion;
            List listEmptyList2 = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList2, "emptyList()");
            return companion2.simple(listEmptyList2);
        }
        return fileDao.loadAppConfig(path).asMulti().append(new ALambdaS142S1000000_11(path, 7)).append(new ALambdaS230S1100000_11(path, fileDao, 16)).combine(AFLambdaS424S0000000_11.get$arr$(38));
    }

    @JvmStatic
    public static final List<MiniAppPkgInfo> getPkgInfoDependByPageUrl(String str, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            for (MiniAppPkgInfo miniAppPkgInfo : fileDao.getPkgInfoDependByPageUrl(str)) {
                if (miniAppPkgInfo.isMain) {
                    arrayList.add(0, miniAppPkgInfo);
                } else {
                    arrayList.add(miniAppPkgInfo);
                }
            }
        } else {
            for (MiniAppPkgInfo miniAppPkgInfo2 : fileDao.metaInfo.getPkgList()) {
                if (miniAppPkgInfo2.isMain) {
                    arrayList.add(0, miniAppPkgInfo2);
                } else if (fileDao.getCachedPkgReader(miniAppPkgInfo2.root) != null) {
                    arrayList.add(miniAppPkgInfo2);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Chain<Pair<String, byte[]>> LIZJ(String pagePath, MiniAppFileDao fileDao) {
        boolean z;
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (pagePath.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object next = null;
        if (z) {
            return Chain.Companion.simple(null);
        }
        List<MiniAppPkgInfo> pkgList = fileDao.metaInfo.getPkgList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pkgList) {
            if (StringsKt__StringsJVMKt.startsWith$default(pagePath, ((MiniAppPkgInfo) obj).root, false, 2, null)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = ((MiniAppPkgInfo) next).root.length();
                do {
                    Object next2 = it.next();
                    int length2 = ((MiniAppPkgInfo) next2).root.length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        }
        miniAppPkgInfo = (MiniAppPkgInfo) next;
        if (miniAppPkgInfo == null) {
            for (MiniAppPkgInfo miniAppPkgInfo : fileDao.metaInfo.getPkgList()) {
                if (miniAppPkgInfo.isMain) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        new StringBuilder();
        String strC = O.C(pagePath, "-sk.js");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("mini app source loadSkeletonJs");
        return chainCreate.join(new ALambdaS180S1200000_11(fileDao, miniAppPkgInfo, strC, 17));
    }

    public static Chain LJ(String str, PluginContext pluginContext, C471770IVg[] c471770IVgArr) {
        return pluginContext.loadXPluginFileData(str, c471770IVgArr).certain(new ALambdaS244S1100000_11(str, c471770IVgArr, 0));
    }

    @JvmStatic
    public static final Chain<MiniAppFileDao> loadFileDaoAndCached(Context context, SchemaInfo schema, TriggerType triggerType, boolean z) {
        String interactionSchema;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        BdpLogger.d("MiniAppSources", "mini_game_meta_log loadFileDaoAndCached");
        String fileDaoCacheId = getFileDaoCacheId(schema);
        synchronized (LIZJ) {
            if (z) {
                if (DebugUtil.DEBUG && LIZ.get(schema.getAppId()) != null) {
                    LJI(fileDaoCacheId);
                } else {
                    MiniAppFileDao fileDao = getFileDao(fileDaoCacheId);
                    if (fileDao != null) {
                        if (fileDao.metaInfo.isLatestMeta() && !schema.isLocalTest()) {
                            MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
                            if (MiniAppFileManager.LIZJ(context, miniAppMetaInfo.appId, Long.valueOf(miniAppMetaInfo.versionCode)) || schema.getXPluginId() != null || MiniAppMetaLoader.LIZLLL(fileDao.metaInfo)) {
                                LJI(fileDaoCacheId);
                            } else if (InteractionSdkKt.openGameUseInteractionSdk(schema) && ((interactionSchema = fileDao.metaInfo.getInteractionSchema()) == null || interactionSchema.length() == 0)) {
                                LJI(fileDaoCacheId);
                            }
                        } else {
                            LJI(fileDaoCacheId);
                        }
                    }
                }
            }
        }
        MiniAppFileDao fileDao2 = getFileDao(fileDaoCacheId);
        if (fileDao2 != null) {
            return Chain.Companion.simple(fileDao2);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("loadFileDaoAndCached load from source");
        chainCreate.lock(fileDaoCacheId);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onOWN();
        chainCreate.postOnTask(builder);
        Chain<MiniAppFileDao> chainNullJoin = chainCreate.map(new ALambdaS142S1000000_11(fileDaoCacheId, 5)).nullJoin(new ALambdaS109S1300000_11(context, schema, triggerType, fileDaoCacheId, 4));
        chainNullJoin.unlock(fileDaoCacheId);
        return chainNullJoin;
    }

    @JvmStatic
    public static final Chain<MiniAppFileDao> LJFF(Context context, final SchemaInfo schema, boolean z, TriggerType triggerType, MiniAppMetaInfo miniAppMetaInfo, final boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final ArrayList arrayList = new ArrayList();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.join(new ALambdaS172S0400000_11(miniAppMetaInfo, context, schema, triggerType, 9)).map(new ALambdaS50S0310000_11(context, (Context) objectRef, (Ref.ObjectRef<MiniAppFileDao>) schema, (SchemaInfo) z, true));
        map.trace("preload download packages");
        map.postOnIO();
        ListOptional listOptionalAsList = map.asList(new ALambdaS50S0310000_11(z, (boolean) schema, (SchemaInfo) arrayList, (ArrayList<MiniAppPkgInfo>) objectRef, (Ref.ObjectRef<MiniAppFileDao>) 4));
        listOptionalAsList.autoPost();
        Chain chainEachJoin = listOptionalAsList.eachJoin(new ALambdaS172S0400000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) atomicInteger, (AtomicInteger) atomicBoolean, (AtomicBoolean) atomicInteger2, (AtomicInteger) 10));
        chainEachJoin.trace("preload reuse other packages");
        return chainEachJoin.asList(new Function2<Flow, List<? extends Exception>, List<? extends MiniAppPkgInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$refreshPkg$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MiniAppPkgInfo> invoke(Flow flow, List<? extends Exception> list) {
                Flow asList = flow;
                List<? extends Exception> it = list;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after startPage preload, try reuse other pkg, size=");
                sb.append(arrayList.size());
                BdpLogger.i("MiniAppSources", StringBuilderCache.release(sb));
                return arrayList;
            }
        }).eachJoin(new ALambdaS948S0100000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) 104)).map(new Function2<Flow, List<? extends Unit>, MiniAppFileDao>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$refreshPkg$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ MiniAppFileDao invoke(Flow flow, List<? extends Unit> list) {
                final ?? arrayList2;
                Flow map2 = flow;
                List<? extends Unit> it = list;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                map2.put("localPkgCount", Integer.valueOf(atomicInteger.get()));
                map2.put("netPkgCount", Integer.valueOf(atomicInteger2.get()));
                map2.put("downMainPkg", Boolean.valueOf(atomicBoolean.get()));
                MiniAppFileDao miniAppFileDao = objectRef.element;
                Intrinsics.checkNotNull(miniAppFileDao);
                final MiniAppMetaInfo miniAppMetaInfo2 = miniAppFileDao.metaInfo;
                if (KernelInitFlag.LIZ() && miniAppMetaInfo2.LJIIJ()) {
                    if (z2) {
                        arrayList2 = miniAppMetaInfo2.LJI();
                    } else {
                        Set<String> cloudCanDownloadPlugins = PluginManager.getCloudCanDownloadPlugins();
                        String startPage = schema.getStartPage();
                        if (startPage == null) {
                            startPage = "";
                        }
                        String startPage2 = AppConfigParser.getPagePath(startPage);
                        List<XPluginPkgInfo> listLJI = miniAppMetaInfo2.LJI();
                        arrayList2 = new ArrayList();
                        for (Object obj : listLJI) {
                            XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) obj;
                            if (!cloudCanDownloadPlugins.contains(xPluginPkgInfo.LIZ().id)) {
                                Intrinsics.checkNotNullParameter(startPage2, "startPage");
                                JSONArray jSONArray = (JSONArray) xPluginPkgInfo.LJ.getValue();
                                if (jSONArray != null && jSONArray.length() > 0 && xPluginPkgInfo.LIZJ <= ((Number) xPluginPkgInfo.LJFF.getValue()).longValue() && PluginManager.getPreDownloadIfNeeded() && !PluginManager.getPreDownloadIfNeededExclude().contains(xPluginPkgInfo.LIZ().id)) {
                                    if (!Intrinsics.areEqual(jSONArray.optString(0), "*")) {
                                        String pagePath = AppConfigParser.getPagePath(startPage2);
                                        int length = jSONArray.length();
                                        for (int i = 0; i < length; i++) {
                                            if (!Intrinsics.areEqual(jSONArray.optString(i), pagePath)) {
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList2.add(obj);
                        }
                    }
                    int size = arrayList2.size();
                    final String[] strArr = new String[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        strArr[i2] = ((XPluginPkgInfo) arrayList2.get(i2)).LIZ().id;
                    }
                    if (size == 0) {
                        MiniAppFileDao miniAppFileDao2 = objectRef.element;
                        Intrinsics.checkNotNull(miniAppFileDao2);
                        return miniAppFileDao2;
                    }
                    final PuppetValue puppetValueSuspendChain = map2.suspendChain();
                    map2.put("preload_xplugin_list", arrayList2);
                    PluginGroup pluginGroup = miniAppMetaInfo2.LJIIIZ().pluginGroup;
                    final Ref.ObjectRef<MiniAppFileDao> objectRef2 = objectRef;
                    pluginGroup.prefetchPlugins(strArr, new Function1<PrefetchResult[], Unit>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources$refreshPkg$7.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PrefetchResult[] prefetchResultArr) {
                            PrefetchResult[] resultList = prefetchResultArr;
                            Intrinsics.checkNotNullParameter(resultList, "resultList");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload pluginGroup download size=");
                            sb.append(strArr.length);
                            BdpLogger.i("MiniAppSources", StringBuilderCache.release(sb));
                            for (XPluginPkgInfo xPluginPkgInfo2 : arrayList2) {
                                int length2 = resultList.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length2) {
                                        PrefetchResult prefetchResult = resultList[i3];
                                        if (Intrinsics.areEqual(prefetchResult.id, xPluginPkgInfo2.LIZ().id)) {
                                            if (!prefetchResult.hasPkg) {
                                                xPluginPkgInfo2.LJII = Long.valueOf(prefetchResult.durationMs);
                                                String str = prefetchResult.errMsg;
                                                xPluginPkgInfo2.LJIIIIZZ = str;
                                                if (str != null) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("preload xPluginId:");
                                                    sb2.append(prefetchResult.id);
                                                    sb2.append(" err:");
                                                    BdpLogger.i("MiniAppSources", StringBuilderCache.release(sb2), prefetchResult.errMsg);
                                                }
                                            }
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                            }
                            miniAppMetaInfo2.LJ();
                            PuppetValue<MiniAppFileDao> puppetValue = puppetValueSuspendChain;
                            MiniAppFileDao miniAppFileDao3 = objectRef2.element;
                            Intrinsics.checkNotNull(miniAppFileDao3);
                            puppetValue.resume(miniAppFileDao3);
                            return Unit.INSTANCE;
                        }
                    });
                    return (MiniAppFileDao) puppetValueSuspendChain.suspend(120L, TimeUnit.SECONDS);
                }
                MiniAppFileDao miniAppFileDao3 = objectRef.element;
                Intrinsics.checkNotNull(miniAppFileDao3);
                return miniAppFileDao3;
            }
        });
    }
}
