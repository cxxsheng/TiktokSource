package com.ss.android.ugc.aweme.school.report;

import X.AnonymousClass0335;
import X.C1021260cZd;
import X.C1021270cZe;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.school.model.FeedSchoolResponse;
import com.ss.android.ugc.aweme.school.report.annotation.RequestType;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ReportableObserver<T> implements Observer<T> {
    public static final C1021270cZe e = new Object() { // from class: X.0cZe
    };
    public static final Function1<C1021260cZd, Unit> f = AFLambdaS378S0000000_20.get$arr$(185);
    public static final Set<String> g = new LinkedHashSet();
    public final Function1<T, Unit> a;
    public final Function1<Throwable, Unit> b;
    public final Function1<C1021260cZd, Unit> c;
    public long d;

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.d = SystemClock.elapsedRealtime();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(e2, "e");
        Function1<Throwable, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(e2);
        }
        LIZ(this, null, e2, 1);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(t2, "t");
        Function1<T, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(t2);
        }
        LIZ(this, t2, null, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReportableObserver(Function1<? super T, Unit> function1, Function1<? super Throwable, Unit> function12, Function1<? super C1021260cZd, Unit> paramAssembler) {
        Intrinsics.checkNotNullParameter(paramAssembler, "paramAssembler");
        this.a = function1;
        this.b = function12;
        this.c = paramAssembler;
    }

    public /* synthetic */ ReportableObserver(Function1 function1, Function1 function12, Function1 function13, int i) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function12, (i & 4) != 0 ? f : function13);
    }

    public static void LIZ(ReportableObserver reportableObserver, Object obj, Throwable th, int i) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String str;
        Class<?> cls;
        Type[] actualTypeArguments;
        String strValue;
        int i2;
        List<AnonymousClass0335> listLJJLIIIJLLLLLLLZ;
        Type type = null;
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        reportableObserver.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1021260cZd c1021260cZd = new C1021260cZd();
        reportableObserver.c.invoke(c1021260cZd);
        String str2 = ProfileManager.VERSION;
        if (obj == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1021260cZd.LJII(str);
        c1021260cZd.LIZJ(Long.valueOf(SystemClock.elapsedRealtime() - reportableObserver.d));
        c1021260cZd.LIZIZ();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            ParameterizedType parameterizedType = (ParameterizedType) reportableObserver.getClass().getGenericSuperclass();
            if (parameterizedType != null && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null) {
                type = actualTypeArguments[0];
            }
            Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) type;
        }
        RequestType requestType = (RequestType) cls.getAnnotation(RequestType.class);
        if (requestType == null || (strValue = requestType.value()) == null) {
            strValue = "";
        }
        Set<String> set = g;
        if (set.contains(strValue)) {
            str2 = "0";
        }
        c1021260cZd.LJFF(str2);
        set.add(strValue);
        if (c1021260cZd.LIZ() == null) {
            c1021260cZd.LJI(strValue);
        }
        if (th instanceof ApiException) {
            c1021260cZd.LJ(Integer.valueOf(((ApiException) th).getErrorCode()));
        }
        if (Intrinsics.areEqual(strValue, "3") && (obj instanceof FeedSchoolResponse) && ((listLJJLIIIJLLLLLLLZ = ((FeedSchoolResponse) obj).LJJLIIIJLLLLLLLZ()) == null || listLJJLIIIJLLLLLLLZ.isEmpty())) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c1021260cZd.LIZLLL(i2);
        Field[] declaredFields = C1021260cZd.class.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        if (declaredFields.length != 0) {
            for (Field field : declaredFields) {
                SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    String strValue2 = serializedName.value();
                    if (strValue2.length() != 0) {
                        field.setAccessible(true);
                        Object obj2 = field.get(c1021260cZd);
                        if (obj2 != null) {
                            String string = obj2.toString();
                            if (string.length() != 0) {
                                linkedHashMap.put(strValue2, string);
                            }
                        }
                    }
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_daily_request", linkedHashMap, "com.ss.android.ugc.aweme.school.report.ReportableObserver", "com.ss.android.ugc.aweme.school.report.ReportableObserver", "realReport", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "0");
    }
}
