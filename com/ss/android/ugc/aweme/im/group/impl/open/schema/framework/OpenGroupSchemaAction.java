package com.ss.android.ugc.aweme.im.group.impl.open.schema.framework;

import O.O;
import X.C1834780xjl;
import X.C1834810xjo;
import X.InterfaceC1833390xhW;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class OpenGroupSchemaAction implements IRouteAction {
    public static final C1834810xjo Companion = new C1834810xjo();

    private final Map<String, Object> convertExtraBundleToMap(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (obj == null) {
                C1834810xjo c1834810xjo = Companion;
                IMLog2 iMLog2 = IMLog2.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("value of ");
                sb.append(str);
                sb.append(" from extra bundle is null");
                String strRelease = StringBuilderCache.release(sb);
                c1834810xjo.getClass();
                C1834810xjo.LIZ(iMLog2, strRelease);
            } else {
                linkedHashMap.put(str, obj);
            }
        }
        return linkedHashMap;
    }

    private final Object convertStringToType(String str, Class<?> cls) {
        try {
            if (!Intrinsics.areEqual(cls, Integer.TYPE) && !Intrinsics.areEqual(cls, Integer.class)) {
                if (!Intrinsics.areEqual(cls, Long.TYPE) && !Intrinsics.areEqual(cls, Long.class)) {
                    if (!Intrinsics.areEqual(cls, Float.TYPE) && !Intrinsics.areEqual(cls, Float.class)) {
                        if (!Intrinsics.areEqual(cls, Double.TYPE) && !Intrinsics.areEqual(cls, Double.class)) {
                            if (!Intrinsics.areEqual(cls, Boolean.TYPE) && !Intrinsics.areEqual(cls, Boolean.class)) {
                                C1834810xjo.LIZ(IMLog2.INSTANCE, "Unsupported conversion to ".concat(cls.getSimpleName()));
                                return null;
                            }
                            return Boolean.valueOf(Boolean.parseBoolean(str));
                        }
                        return Double.valueOf(Double.parseDouble(str));
                    }
                    return Float.valueOf(Float.parseFloat(str));
                }
                return Long.valueOf(Long.parseLong(str));
            }
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.ope1.sc.fra1.OpenGroupSchemaAction", "convertStringToType", "java/lang/NumberFormatException", ProfileManager.VERSION);
            C1834810xjo.LIZ(IMLog2.INSTANCE, O.C("Convert '", str, "' to ", cls.getSimpleName(), " failed"));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x016c A[EXC_TOP_SPLITTER, PHI: r8
      0x016c: PHI (r8v11 java.lang.Object) = (r8v0 java.lang.Object), (r8v13 java.lang.Object) binds: [B:49:0x0124, B:23:0x009d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean setupSchemaParams(java.util.Map<java.lang.String, ? extends java.lang.Object> r14, com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams r15) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction.setupSchemaParams(java.util.Map, com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams):boolean");
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (context == null) {
            C1834810xjo c1834810xjo = Companion;
            IMLog2 iMLog2 = IMLog2.INSTANCE;
            c1834810xjo.getClass();
            C1834810xjo.LIZ(iMLog2, "context is null");
            return Boolean.FALSE;
        }
        if (str == null) {
            C1834810xjo c1834810xjo2 = Companion;
            IMLog2 iMLog22 = IMLog2.INSTANCE;
            c1834810xjo2.getClass();
            C1834810xjo.LIZ(iMLog22, "url is null");
            return Boolean.FALSE;
        }
        if (bundle == null) {
            C1834810xjo c1834810xjo3 = Companion;
            IMLog2 iMLog23 = IMLog2.INSTANCE;
            c1834810xjo3.getClass();
            C1834810xjo.LIZ(iMLog23, "extra bundle is null");
            return Boolean.FALSE;
        }
        C1834810xjo c1834810xjo4 = Companion;
        IMLog2 iMLog24 = IMLog2.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url is ");
        sb.append(str);
        String message = StringBuilderCache.release(sb);
        c1834810xjo4.getClass();
        Intrinsics.checkNotNullParameter(iMLog24, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        IMModuleTag iMModuleTag = IMModuleTag.OPEN_GROUP_SCHEMA;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImLog, ");
        sb2.append(message);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        Map<String, Object> mapConvertExtraBundleToMap = convertExtraBundleToMap(bundle);
        String string = bundle.getString("target");
        if (string == null) {
            C1834810xjo.LIZ(iMLog24, "target is null");
            return Boolean.FALSE;
        }
        List<InterfaceC1833390xhW> list = OpenGroupSchemaFactoryManager.LIZ;
        InterfaceC1833390xhW interfaceC1833390xhW = (InterfaceC1833390xhW) ((Map) OpenGroupSchemaFactoryManager.LIZIZ.getValue()).get(string);
        if (interfaceC1833390xhW == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("factory for ");
            sb3.append(string);
            sb3.append(" not found");
            C1834810xjo.LIZ(iMLog24, StringBuilderCache.release(sb3));
            return Boolean.FALSE;
        }
        SchemaParams schemaParamsLIZIZ = interfaceC1833390xhW.LIZIZ();
        if (!setupSchemaParams(mapConvertExtraBundleToMap, schemaParamsLIZIZ)) {
            C1834810xjo.LIZ(iMLog24, "ParamsModel build failed");
            return Boolean.FALSE;
        }
        interfaceC1833390xhW.LIZ().LIZ(context, schemaParamsLIZIZ, new C1834780xjl(string, schemaParamsLIZIZ));
        return Boolean.TRUE;
    }
}
