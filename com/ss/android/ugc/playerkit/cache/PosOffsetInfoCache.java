package com.ss.android.ugc.playerkit.cache;

import O.O;
import X.C01PX;
import X.C20050713Qo;
import X.C20101313eC;
import X.InterfaceC470030IOo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PosOffsetInfoCache {
    public static final InterfaceC470030IOo LIZ;
    public static final Type LIZIZ;
    public static final Gson LIZJ;
    public static final Lazy LIZLLL;

    public static Map LIZ() {
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Map) value;
    }

    static {
        InterfaceC470030IOo kVStorage = IKVStorageProvider.CC.get().getKVStorage("keva", "pos_offset_info_cache");
        Intrinsics.checkNotNullExpressionValue(kVStorage, "getKVStorage(...)");
        LIZ = kVStorage;
        Type type = new TypeToken<C01PX>() { // from class: X.13M9
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        LIZIZ = type;
        LIZJ = new Gson();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(928));
    }

    public static List LIZIZ(String str) {
        try {
            Object objFromJson = LIZJ.fromJson(str, LIZIZ);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            List<C20050713Qo> listLIZ = ((C01PX) objFromJson).LIZ();
            if (listLIZ != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZ) {
                    if (((C20050713Qo) obj).LJ()) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ca.pos20", "strtli", "java/lang/Exception", ProfileManager.VERSION);
            C20101313eC.LIZ("PosOffsetInfoCache", O.C("Error parsing JSON: ", e.getMessage()));
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
