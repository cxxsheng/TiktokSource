package com.bytedance.android.livesdk.message.linker.utils;

import X.InterfaceC21248217yn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ModelXCastToKt {
    public static final <R> R toModel(FlexModel<?> flexModel) {
        R r = (R) getFlexOriginInstance(flexModel);
        if (r == null) {
            return null;
        }
        return r;
    }

    public static final <T extends FlexModel<T>> FlexModel<T> getFlexOriginInstance(FlexModel<T> flexModel) {
        if (flexModel != null) {
            if (flexModel instanceof InterfaceC21248217yn) {
                Object flexInstance = ((InterfaceC21248217yn) flexModel).getFlexInstance();
                Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.<get-flexOriginInstance>>");
                FlexModel<T> flexModel2 = (FlexModel) flexInstance;
                if (flexModel2 != null) {
                    return flexModel2;
                }
            } else {
                return flexModel;
            }
        }
        return null;
    }

    public static final <R extends T, T extends FlexModel<T>> List<R> castToRealModelList(List<? extends T> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FlexModel flexOriginInstance = getFlexOriginInstance((FlexModel) it.next());
                Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type R of com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.castToRealModelList");
                arrayList.add(flexOriginInstance);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final <R extends T, T extends FlexModel<T>> List<R> castToRealModelMutableList(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            FlexModel flexOriginInstance = getFlexOriginInstance((FlexModel) it.next());
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type R of com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.castToRealModelMutableList");
            arrayList.add(flexOriginInstance);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static final <T1, R extends T2, T2 extends FlexModel<T2>> Map<T1, R> LIZ(Map<T1, ? extends T2> map) {
        LinkedHashMap linkedHashMap;
        Object obj;
        Object obj2 = null;
        if (map != null) {
            try {
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Object obj3 : map.entrySet()) {
                    Object key = ((Map.Entry) obj3).getKey();
                    FlexModel flexOriginInstance = getFlexOriginInstance((FlexModel) ((Map.Entry) obj3).getValue());
                    Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type R of com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.castToRealModelMap");
                    linkedHashMap.put(key, flexOriginInstance);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.mes.lin35.ut.mod20", "castrea1modma", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
        } else {
            linkedHashMap = null;
        }
        Result.m1866constructorimpl(linkedHashMap);
        obj = linkedHashMap;
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        Map<T1, R> map2 = (Map) obj2;
        if (map2 == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map2;
    }
}
