package com.ss.android.ugc.aweme.tools.draft.utils;

import X.C187G;
import X.C429200GlX;
import X.C622402Od;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ClassFieldCollectionHandler {
    public final Function1<C429200GlX, Unit> LIZ;
    public final List<String> LIZIZ;
    public final Set<Class<?>> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C187G c187g) {
        Iterator<T> it = c187g.LIZ.iterator();
        while (it.hasNext()) {
            this.LIZ.invoke(it.next());
        }
        Iterator<T> it2 = c187g.LIZIZ.iterator();
        while (it2.hasNext()) {
            LIZ((C187G) it2.next());
        }
    }

    public final List<C187G> LIZLLL(Type type) {
        Class<?> cls;
        ArrayList arrayList = new ArrayList();
        if (type instanceof Class) {
            Class<?> cls2 = (Class) type;
            if (!C622402Od.LIZIZ(cls2)) {
                if (cls2.isArray()) {
                    Class<?> componentType = cls2.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    arrayList.add(LIZIZ(componentType));
                } else {
                    arrayList.add(LIZIZ(cls2));
                    return arrayList;
                }
            }
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            if (rawType instanceof Class) {
                cls = (Class) rawType;
            } else {
                cls = null;
            }
            if (cls != null && !List.class.isAssignableFrom(cls) && !Set.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls)) {
                arrayList.add(LIZIZ(cls));
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Type type2 : actualTypeArguments) {
                Intrinsics.checkNotNull(type2);
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, LIZLLL(type2));
            }
            arrayList.addAll(arrayList2);
            return arrayList;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C187G LIZIZ(java.lang.Class<?> r11) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.utils.ClassFieldCollectionHandler.LIZIZ(java.lang.Class):X.187G");
    }

    public static final void LIZJ(Field field, Function1<? super Field, Unit> function1) {
        Annotation[] annotations = field.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
        for (Annotation annotation : annotations) {
            if ((annotation instanceof CreativeSuppressCheck) || (annotation instanceof SuppressSaveToDraft)) {
                if (annotation != null) {
                    return;
                }
                function1.invoke(field);
            }
        }
        function1.invoke(field);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassFieldCollectionHandler(Class<?> clazz, Function1<? super C429200GlX, Unit> handle) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = handle;
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Music.class.getCanonicalName(), Effect.class.getCanonicalName(), GenericTemplate.class.getCanonicalName(), User.class.getCanonicalName(), InteractStickerStruct.class.getCanonicalName()});
        this.LIZJ = new HashSet();
        LIZ(LIZIZ(clazz));
    }
}
