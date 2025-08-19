package com.bytedance.scx.core;

import X.AbstractC19797012Qz;
import X.C12DM;
import X.C19795712Qm;
import X.C19802412Tb;
import X.InterfaceC19796912Qy;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SCXMgr {
    public static boolean LIZJ;
    public static final SCXMgr LIZ = new SCXMgr();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(286));
    public static final ConcurrentHashMap<String, ISCXGameProxy> LIZLLL = new ConcurrentHashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EngineType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EngineType[] $VALUES;
        public static final EngineType SC;
        public static final EngineType Xplay;

        public static EnumEntries<EngineType> getEntries() {
            return $ENTRIES;
        }

        public static EngineType[] values() {
            return (EngineType[]) $VALUES.clone();
        }

        static {
            EngineType engineType = new EngineType("SC", 0);
            SC = engineType;
            EngineType engineType2 = new EngineType("Xplay", 1);
            Xplay = engineType2;
            EngineType[] engineTypeArr = {engineType, engineType2};
            $VALUES = engineTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(engineTypeArr);
        }

        public static EngineType valueOf(String str) {
            return (EngineType) Enum.valueOf(EngineType.class, str);
        }

        public EngineType(String str, int i) {
        }
    }

    public final synchronized ISCXGameProxy LIZIZ(String engineUnionId) {
        Intrinsics.checkNotNullParameter(engineUnionId, "engineUnionId");
        if (!LIZJ) {
            return null;
        }
        return LIZLLL.get(engineUnionId);
    }

    public final synchronized void LIZJ(ISCXGameProxy iSCXGameProxy) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, gameEngineProxy:");
        sb.append(iSCXGameProxy);
        C19802412Tb.LIZ("SCXMgr", StringBuilderCache.release(sb));
        String str = "";
        for (Map.Entry<String, ISCXGameProxy> entry : LIZLLL.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(entry.getValue(), iSCXGameProxy)) {
                str = key;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            iSCXGameProxy.LIZJ();
            LIZLLL.remove(str);
        }
    }

    public final synchronized void LIZ(WorldActivity worldActivity, AbstractC19797012Qz engineData, InterfaceC19796912Qy createCallback) {
        ISCXGameProxy c12dm;
        ISCXGameProxy iSCXGameProxy;
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        Intrinsics.checkNotNullParameter(createCallback, "createCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createGameEngine-->");
        sb.append(engineData);
        C19802412Tb.LIZ("SCXMgr", StringBuilderCache.release(sb));
        if (!LIZJ) {
            SCXMonitor.LIZ("createGameEngine", "not initialized");
            SCXError.Companion.getClass();
            createCallback.LIZIZ(SCXError.ErrCreateEngineInitBefore);
            return;
        }
        String strName = engineData.getEngineType().name();
        ConcurrentHashMap<String, ISCXGameProxy> concurrentHashMap = LIZLLL;
        if (concurrentHashMap.containsKey(strName) && (iSCXGameProxy = concurrentHashMap.get(strName)) != null) {
            createCallback.LIZ(iSCXGameProxy);
            iSCXGameProxy.LJIIIIZZ(worldActivity);
            return;
        }
        SCXError sCXErrorLIZ = C19795712Qm.LIZ(engineData);
        if (sCXErrorLIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resultError:");
            sb2.append(sCXErrorLIZ);
            SCXMonitor.LIZ("createGameEngine", StringBuilderCache.release(sb2));
            createCallback.LIZIZ(sCXErrorLIZ);
            return;
        }
        if (engineData instanceof CreateSCEngineData) {
            c12dm = new SCGameEngineProxy((CreateSCEngineData) engineData);
        } else {
            c12dm = new C12DM((CreateXplayEngineData) engineData);
        }
        Intrinsics.checkNotNullParameter(strName, "<set-?>");
        c12dm.LIZIZ = strName;
        concurrentHashMap.put(strName, c12dm);
        createCallback.LIZ(c12dm);
        c12dm.LJIIIIZZ(worldActivity);
    }
}
