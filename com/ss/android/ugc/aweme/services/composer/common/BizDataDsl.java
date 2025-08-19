package com.ss.android.ugc.aweme.services.composer.common;

import X.C1020003s3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BizDataDsl extends BizDataCompat implements Slab {
    public static final Companion Companion = new Companion();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((BizDataDsl$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.common.BizDataDsl$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, BizDataDsl.class);
            List<? extends Field> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            Iterator<T> it = listDistinct.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            return listDistinct;
        }

        public static final void invoke$getAllFields(List<Field> list, Class<?> cls) {
            if (Intrinsics.areEqual(cls, BizData.class)) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields);
                return;
            }
            Field[] declaredFields2 = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields2);
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                invoke$getAllFields(list, superclass);
            }
        }
    });

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return BizDataDsl.FIELDS$delegate.getValue();
        }
    }

    public BizDataDsl() {
        if (C1020003s3.LIZIZ(getCreationId())) {
            setCreationId(UUID.randomUUID().toString());
        }
    }

    public final Map<String, String> passThrough(Function1<? super Map<String, String>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Map<String, String> passThrough = getPassThrough();
        passThrough.clear();
        init.invoke(passThrough);
        return passThrough;
    }

    public final Activity activity(Function1<? super ActivityDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ActivityDsl activityDsl = new ActivityDsl();
        init.invoke(activityDsl);
        setActivity(activityDsl);
        return activityDsl;
    }

    public final MainShootBizData mainShoot(Function1<? super MainShootBizData, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MainShootBizData mainShootBizData = new MainShootBizData();
        init.invoke(mainShootBizData);
        setMainShootBizData(mainShootBizData);
        return mainShootBizData;
    }

    public final ReCreateConfig reCreateConfig(Function1<? super ReCreateConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ReCreateConfig reCreateConfig = new ReCreateConfig();
        init.invoke(reCreateConfig);
        setReCreateCreationConfig(reCreateConfig);
        return reCreateConfig;
    }

    public final void copyFrom(BizData bizData) throws IllegalAccessException, IllegalArgumentException {
        if (bizData == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(bizData));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.com.BizDataDsl", "copyFrom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
