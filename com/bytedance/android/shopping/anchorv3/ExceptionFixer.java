package com.bytedance.android.shopping.anchorv3;

import X.C0D4B;
import X.C328890Co8;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExceptionFixer {
    public static final ExceptionFixer LIZ = new ExceptionFixer();
    public static Field LIZIZ;
    public static Field LIZJ;
    public static Field LIZLLL;
    public static Field LJ;

    public static void LIZ(StaggeredGridLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        try {
            LIZIZ(layoutManager);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.exc16", "chdbeu", "java/lang/Throwable", ProfileManager.VERSION);
            C0D4B c0d4b = C328890Co8.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call checkDataBeforeUpdate error: ");
            sb.append(th.getMessage());
            C0D4B.LIZ(c0d4b, StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(StaggeredGridLayoutManager staggeredGridLayoutManager) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        List list;
        Object objLIZJ = LIZJ(staggeredGridLayoutManager, "mLazySpanLookup", LIZIZ, (ExceptionFixer$checkDataBeforeUpdateImpl$mLazySpanLookup$1) new Function1<Field, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.ExceptionFixer$checkDataBeforeUpdateImpl$mLazySpanLookup$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Field field) {
                Field field2 = field;
                Intrinsics.checkNotNullParameter(field2, "field");
                ExceptionFixer.LIZ.getClass();
                ExceptionFixer.LIZIZ = field2;
                return Unit.INSTANCE;
            }
        });
        Object objLIZJ2 = LIZJ(objLIZJ, "mData", LIZJ, (ExceptionFixer$checkDataBeforeUpdateImpl$mData$1) new Function1<Field, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.ExceptionFixer$checkDataBeforeUpdateImpl$mData$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Field field) {
                Field field2 = field;
                Intrinsics.checkNotNullParameter(field2, "field");
                ExceptionFixer.LIZ.getClass();
                ExceptionFixer.LIZJ = field2;
                return Unit.INSTANCE;
            }
        });
        Object objLIZJ3 = LIZJ(objLIZJ, "mFullSpanItems", LIZLLL, (ExceptionFixer$checkDataBeforeUpdateImpl$mFullSpanItems$1) new Function1<Field, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.ExceptionFixer$checkDataBeforeUpdateImpl$mFullSpanItems$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Field field) {
                Field field2 = field;
                Intrinsics.checkNotNullParameter(field2, "field");
                ExceptionFixer.LIZ.getClass();
                ExceptionFixer.LIZLLL = field2;
                return Unit.INSTANCE;
            }
        });
        if (objLIZJ2 != null && (objLIZJ3 instanceof List) && (list = (List) objLIZJ3) != null && list.size() > 0) {
            Intrinsics.checkNotNull(objLIZJ3, "null cannot be cast to non-null type kotlin.collections.List<*>");
            int[] iArr = (int[]) objLIZJ2;
            Object objLIZJ4 = LIZJ(CollectionsKt___CollectionsKt.last((List) objLIZJ3), "mPosition", LJ, (ExceptionFixer$checkDataBeforeUpdateImpl$position$1) new Function1<Field, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.ExceptionFixer$checkDataBeforeUpdateImpl$position$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Field field) {
                    Field field2 = field;
                    Intrinsics.checkNotNullParameter(field2, "field");
                    ExceptionFixer.LIZ.getClass();
                    ExceptionFixer.LJ = field2;
                    return Unit.INSTANCE;
                }
            });
            C0D4B c0d4b = C328890Co8.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call checkDataBeforeUpdate mData.size=");
            sb.append(iArr.length);
            sb.append(" position=");
            sb.append(objLIZJ4);
            C0D4B.LIZ(c0d4b, StringBuilderCache.release(sb));
            if (objLIZJ4 instanceof Integer) {
                Number number = (Number) objLIZJ4;
                if (iArr.length <= number.intValue()) {
                    int length = iArr.length;
                    while (length <= number.intValue()) {
                        length *= 2;
                    }
                    int[] iArr2 = new int[length];
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    Arrays.fill(iArr2, iArr.length, length, -1);
                    Field field = LIZJ;
                    if (field != null) {
                        field.set(objLIZJ, iArr2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C0D4B c0d4b2 = C328890Co8.LJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("call checkDataBeforeUpdate mData=");
        sb2.append(objLIZJ2);
        sb2.append(" mFullSpanItems=");
        sb2.append(objLIZJ3);
        C0D4B.LIZ(c0d4b2, StringBuilderCache.release(sb2));
    }

    public static Object LIZJ(Object obj, String filedName, Field field, Function1 function1) throws SecurityException {
        Intrinsics.checkNotNullParameter(filedName, "filedName");
        if (obj == null) {
            return null;
        }
        if (field == null) {
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                Field[] declaredFields = superclass.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                int length = declaredFields.length;
                for (int i = 0; i < length; i++) {
                    field = declaredFields[i];
                    if (Intrinsics.areEqual(field.getName(), filedName)) {
                        field.setAccessible(true);
                    }
                }
            }
            return null;
        }
        if (function1 != null) {
            function1.invoke(field);
        }
        return field.get(obj);
    }
}
