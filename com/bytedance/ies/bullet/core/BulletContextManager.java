package com.bytedance.ies.bullet.core;

import com.bytedance.ies.bullet.base.settings.ForestSettingsConfig;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletContextManager {
    public static final Companion Companion = new Companion();
    public static final Lazy<BulletContextManager> instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(152));
    public ConcurrentHashMap<String, BulletContext> _cachedContext = new ConcurrentHashMap<>();

    public final BulletContext createBulletContext() {
        return new BulletContext();
    }

    public static final class Companion {
        public final BulletContextManager getInstance() {
            return BulletContextManager.instance$delegate.getValue();
        }
    }

    public final BulletContext getContext(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this._cachedContext.get(sessionId);
    }

    public final void addContext(BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        this._cachedContext.put(bulletContext.getSessionId(), bulletContext);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String sessionId = bulletContext.getSessionId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletContextManager addContext: ");
        sb.append(this._cachedContext.size());
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "", LogLevel.I);
    }

    public final void removeContext(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this._cachedContext.remove(sessionId);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletContextManager removeContextID: ");
        sb.append(this._cachedContext.size());
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "", LogLevel.I);
    }

    public final void removeContext(BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        this._cachedContext.remove(bulletContext.getSessionId());
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String sessionId = bulletContext.getSessionId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletContextManager removeContext: ");
        sb.append(this._cachedContext.size());
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "", LogLevel.I);
    }

    private final void injectForestUsageInfo(ISchemaMutableData iSchemaMutableData, String str, KitType kitType) {
        String strRemovePrefix;
        IBulletSettingsService iBulletSettingsService;
        ForestSettingsConfig forestSettingsConfig;
        List<String> listLJ;
        List<String> listLIZIZ;
        if (iSchemaMutableData == null) {
            return;
        }
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            str = "";
            String value = new StringParam(iSchemaMutableData, "channel", "").getValue();
            String value2 = new StringParam(iSchemaMutableData, "bundle", "").getValue();
            if (value2 != null) {
                strRemovePrefix = StringsKt__StringsKt.removePrefix(value2, (CharSequence) "/");
            } else {
                strRemovePrefix = null;
            }
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(value) && (strRemovePrefix == null || strRemovePrefix.length() == 0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(value);
                sb.append('/');
                sb.append(strRemovePrefix);
                str = StringBuilderCache.release(sb);
            }
        }
        if (str.length() != 0 && (iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class)) != null && (forestSettingsConfig = (ForestSettingsConfig) iBulletSettingsService.obtainSettings(ForestSettingsConfig.class)) != null) {
            if (kitType == KitType.LYNX) {
                listLJ = forestSettingsConfig.LIZLLL();
            } else {
                listLJ = forestSettingsConfig.LJ();
            }
            if (listLJ != null) {
                Iterator<T> it = listLJ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) next, false, 2, (Object) null)) {
                        if (next != null) {
                            iSchemaMutableData.addParam("loader_name", new StringParam("rl"), true);
                            return;
                        }
                    }
                }
            }
            if (kitType == KitType.LYNX) {
                listLIZIZ = forestSettingsConfig.LIZ();
            } else {
                listLIZIZ = forestSettingsConfig.LIZIZ();
            }
            if (listLIZIZ != null) {
                for (Object obj : listLIZIZ) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) obj, false, 2, (Object) null)) {
                        if (obj != null) {
                            iSchemaMutableData.addParam("loader_name", new StringParam("forest"), false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.bullet.core.BulletContext getOrCreateContext(java.lang.String r15, android.net.Uri r16, android.os.Bundle r17, boolean r18, com.bytedance.ies.bullet.service.sdk.SchemaConfig r19) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.BulletContextManager.getOrCreateContext(java.lang.String, android.net.Uri, android.os.Bundle, boolean, com.bytedance.ies.bullet.service.sdk.SchemaConfig):com.bytedance.ies.bullet.core.BulletContext");
    }
}
