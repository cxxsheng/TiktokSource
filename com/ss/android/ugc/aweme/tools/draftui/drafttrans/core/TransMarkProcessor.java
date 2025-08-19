package com.ss.android.ugc.aweme.tools.draftui.drafttrans.core;

import X.C1901720zTj;
import X.C1901730zTk;
import X.C765970TuS;
import X.InterfaceC1382700lyb;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.ALambdaS49S0301000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class TransMarkProcessor<T> {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    @SerializedName("topTransClassWrap")
    public final C1901720zTj LJ;

    public final void LIZIZ(AwemeDraft any) {
        Intrinsics.checkNotNullParameter(any, "any");
        LIZJ(this.LJ, any);
    }

    public final C1901720zTj LIZ(Class<?> cls, String str) throws SecurityException {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            String name = superclass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String lowerCase = name.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "java.lang.Object")) {
                break;
            }
            Field[] declaredFields = superclass.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, declaredFields);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field = (Field) it.next();
            field.setAccessible(true);
            if (!this.LIZJ || field.isAnnotationPresent(DraftTransMark.class)) {
                DraftTransMark draftTransMark = (DraftTransMark) field.getAnnotation(DraftTransMark.class);
                if (!this.LIZ || draftTransMark.absolute2Relative()) {
                    if (this.LIZ || draftTransMark.relative2Absolute()) {
                        if (Intrinsics.areEqual(field.getType(), String.class)) {
                            arrayList2.add(field);
                        } else if (List.class.isAssignableFrom(field.getType())) {
                            arrayList3.add(field);
                        } else if (List.class.isAssignableFrom(field.getType())) {
                            arrayList4.add(field);
                        } else if (field.getType().isArray()) {
                            arrayList5.add(field);
                        } else if (Map.class.isAssignableFrom(field.getType())) {
                            arrayList6.add(field);
                        } else if (!field.getType().isPrimitive()) {
                            Class<?> type = field.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            String name2 = field.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            arrayList7.add(LIZ(type, name2));
                        }
                    }
                }
            }
        }
        return new C1901720zTj(cls, str, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7);
    }

    public final void LIZJ(C1901720zTj c1901720zTj, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Type type;
        Class cls;
        Map map;
        Object[] objArr;
        List listAsMutableList;
        List list;
        for (Field field : c1901720zTj.LJII()) {
            try {
                DraftTransMark draftTransMark = (DraftTransMark) field.getAnnotation(DraftTransMark.class);
                String str = (String) field.get(obj);
                if (str != null && str.length() != 0 && str != null) {
                    Intrinsics.checkNotNull(draftTransMark);
                    LIZLLL(this, str, new ALambdaS510S0200000_37(field, obj, 79));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.co.tra22", "pr", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZLLL);
                sb.append(' ');
                sb.append(Log.getStackTraceString(e));
                interfaceC1382700lybLIZJ.e(StringBuilderCache.release(sb));
            }
        }
        for (Field field2 : c1901720zTj.LIZLLL()) {
            Class<?> clsLIZ = C1901730zTk.LIZ(field2);
            if (clsLIZ != null && (list = (List) field2.get(obj)) != null && !list.isEmpty()) {
                Annotation annotation = field2.getAnnotation(DraftTransMark.class);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Intrinsics.checkNotNull(annotation);
                    LJ(this, list.get(i), clsLIZ, new ALambdaS49S0301000_37(field2, (Field) obj, (Object) i, (int) list, (List<?>) 7));
                }
            }
        }
        for (Field field3 : c1901720zTj.LJFF()) {
            Class<?> clsLIZ2 = C1901730zTk.LIZ(field3);
            if (clsLIZ2 != null && (listAsMutableList = TypeIntrinsics.asMutableList(field3.get(obj))) != null && !listAsMutableList.isEmpty()) {
                Annotation annotation2 = field3.getAnnotation(DraftTransMark.class);
                int size2 = listAsMutableList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Intrinsics.checkNotNull(annotation2);
                    LJ(this, listAsMutableList.get(i2), clsLIZ2, new ALambdaS49S0301000_37(field3, (Field) obj, (Object) i2, (int) listAsMutableList, (List<?>) 8));
                }
            }
        }
        for (Field field4 : c1901720zTj.LIZ()) {
            Class<?> componentType = field4.getType().getComponentType();
            if (componentType != null && (objArr = (Object[]) field4.get(obj)) != null && objArr.length != 0) {
                int length = objArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    Intrinsics.checkNotNull(field4.getAnnotation(DraftTransMark.class));
                    LJ(this, objArr[i3], componentType, new ALambdaS49S0301000_37(field4, obj, i3, objArr, 9));
                }
            }
        }
        for (Field field5 : c1901720zTj.LJ()) {
            Intrinsics.checkNotNullParameter(field5, "<this>");
            try {
                Type genericType = field5.getGenericType();
                Intrinsics.checkNotNull(genericType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                type = ((ParameterizedType) genericType).getActualTypeArguments()[1];
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra2.co.tra28", "gmavapar1ty", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC1382700lyb interfaceC1382700lybLIZJ2 = C765970TuS.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TransMarkProcessor, --->  getCollectionParameterType, FiledName : ");
                sb2.append(field5.getName());
                sb2.append(" , FieldArgumentsType : ");
                Type genericType2 = field5.getGenericType();
                Intrinsics.checkNotNull(genericType2, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                sb2.append(((ParameterizedType) genericType2).getActualTypeArguments()[0]);
                interfaceC1382700lybLIZJ2.e(StringBuilderCache.release(sb2));
            }
            if (type instanceof Class) {
                cls = (Class) type;
            } else if (type instanceof WildcardType) {
                Type type2 = ((WildcardType) type).getUpperBounds()[0];
                Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type java.lang.Class<*>");
                cls = (Class) type2;
            } else if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
                cls = (Class) rawType;
            }
            if (cls != null && (map = (Map) field5.get(obj)) != null && !map.isEmpty()) {
                Annotation annotation3 = field5.getAnnotation(DraftTransMark.class);
                Set setKeySet = map.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (T t2 : setKeySet) {
                    Intrinsics.checkNotNull(annotation3);
                    LJ(this, map.get(t2), cls, new ALambdaS114S0400000_37(field5, (Field) obj, (Object) t2, (Object) map, (Map<?, ?>) 10));
                }
            }
        }
        for (C1901720zTj c1901720zTj2 : c1901720zTj.LJIIIIZZ()) {
            try {
                Field declaredField = c1901720zTj.LIZIZ().getDeclaredField(c1901720zTj2.LIZJ());
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 != null) {
                    LIZJ(c1901720zTj2, obj2);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.dra.dra2.co.tra22", "pr", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC1382700lyb interfaceC1382700lybLIZJ3 = C765970TuS.LIZJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZLLL);
                sb3.append(' ');
                sb3.append(Log.getStackTraceString(e3));
                interfaceC1382700lybLIZJ3.e(StringBuilderCache.release(sb3));
            }
        }
    }

    public static final void LIZLLL(TransMarkProcessor transMarkProcessor, String str, Function1 function1) {
        if (transMarkProcessor.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleStringMark remove src = ");
            sb.append(str);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            if (StringsKt__StringsJVMKt.startsWith$default(str, transMarkProcessor.LIZIZ, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("./");
                sb2.append(StringsKt__StringsKt.removePrefix(str, (CharSequence) transMarkProcessor.LIZIZ));
                function1.invoke(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleStringMark not remove src = ");
        sb3.append(str);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        if (StringsKt__StringsJVMKt.startsWith$default(str, transMarkProcessor.LIZIZ, false, 2, null)) {
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(transMarkProcessor.LIZIZ);
        sb4.append(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(str, (CharSequence) "."), (CharSequence) "/"));
        function1.invoke(StringBuilderCache.release(sb4));
    }

    public TransMarkProcessor(Class<T> clazz, boolean z, String rootDir, boolean z2) throws SecurityException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.LIZ = z;
        this.LIZIZ = rootDir;
        this.LIZJ = z2;
        this.LIZLLL = "TransMarkProcessor, ---> ";
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(rootDir, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(rootDir);
            sb.append(separator);
            rootDir = StringBuilderCache.release(sb);
        }
        this.LIZIZ = rootDir;
        C1901720zTj c1901720zTjLIZ = LIZ(clazz, "");
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TransMarkProcessor, ---> ");
        sb2.append(" topTransClassWrap : ");
        sb2.append(GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), c1901720zTjLIZ.LJIIIZ()));
        interfaceC1382700lybLIZJ.w(StringBuilderCache.release(sb2));
        this.LJ = c1901720zTjLIZ;
    }

    public static final void LJ(TransMarkProcessor transMarkProcessor, Object obj, Class cls, Function1 function1) {
        if (obj == null) {
            return;
        }
        try {
            if (Intrinsics.areEqual(cls, String.class)) {
                LIZLLL(transMarkProcessor, (String) obj, function1);
                return;
            }
            if (!cls.isPrimitive()) {
                if (List.class.isAssignableFrom(cls)) {
                    List list = (List) obj;
                    if (!list.isEmpty()) {
                        Object obj2 = list.get(0);
                        if (obj2 != null && Intrinsics.areEqual(obj2.getClass(), String.class)) {
                            List list2 = (List) obj;
                            int size = list2.size();
                            for (int i = 0; i < size; i++) {
                                LJ(transMarkProcessor, list2.get(i), String.class, new ALambdaS136S0101000_37(list2, (List<String>) i, 14));
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (Pair.class.isAssignableFrom(cls)) {
                    Object second = ((Pair) obj).getSecond();
                    if (second != null && Intrinsics.areEqual(second.getClass(), String.class)) {
                        LJ(transMarkProcessor, second, String.class, new ALambdaS921S0100000_37(obj, 524));
                        return;
                    }
                    return;
                }
                transMarkProcessor.LIZJ(transMarkProcessor.LIZ(cls, ""), obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.co.tra22", "pro52andass9", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(transMarkProcessor.LIZLLL);
            sb.append(' ');
            sb.append(Log.getStackTraceString(e));
            interfaceC1382700lybLIZJ.e(StringBuilderCache.release(sb));
        }
    }
}
