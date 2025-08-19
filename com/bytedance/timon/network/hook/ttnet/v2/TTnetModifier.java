package com.bytedance.timon.network.hook.ttnet.v2;

import X.AbstractC1249960iWV;
import X.AbstractC1249970iWW;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.timon.network.hook.api.TimonNetworkDropException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;

/* loaded from: classes21.dex */
public final class TTnetModifier extends AbstractC1249970iWW<Request, Response> {
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(101));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((TTnetModifier$modifiersField$2) new Function0<Field>() { // from class: com.bytedance.timon.network.hook.ttnet.v2.TTnetModifier$modifiersField$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Field invoke() {
            Object obj;
            try {
                Field declaredField = Field.class.getDeclaredField("modifiers");
                Intrinsics.checkExpressionValueIsNotNull(declaredField, "Field::class.java.getDeclaredField(\"modifiers\")");
                declaredField.setAccessible(true);
                Result.m1866constructorimpl(declaredField);
                obj = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.v2.TTnetModifier$modifiersField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            return (Field) obj2;
        }
    });

    public final List<Header> LJII(List<Header> list) {
        Map<String, List<String>> requestHeaders;
        List<String> list2;
        Map<String, List<String>> requestHeaders2;
        List<String> list3;
        ArrayList arrayList = new ArrayList();
        Set<String> set = this.LIZIZ.LJ;
        if (set != null) {
            for (String str : set) {
                AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
                if (abstractC1249960iWV != null && (requestHeaders2 = abstractC1249960iWV.getRequestHeaders()) != null && (list3 = requestHeaders2.get(str)) != null) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Header(str, (String) it.next()));
                    }
                }
            }
        }
        for (Header header : list) {
            if (Intrinsics.areEqual(this.LIZIZ.LJIIJ, Boolean.TRUE)) {
                String name = header.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
                Locale locale = Locale.ROOT;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (Intrinsics.areEqual(lowerCase, "cookie")) {
                }
            }
            Set<String> set2 = this.LIZIZ.LJFF;
            if (set2 == null || !set2.contains(header.getName())) {
                Set<String> set3 = this.LIZIZ.LJI;
                if (set3 != null && set3.contains(header.getName())) {
                    AbstractC1249960iWV<?> abstractC1249960iWV2 = this.LIZ;
                    if (abstractC1249960iWV2 != null && (requestHeaders = abstractC1249960iWV2.getRequestHeaders()) != null && (list2 = requestHeaders.get(header.getName())) != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new Header(header.getName(), (String) it2.next()));
                        }
                    }
                } else {
                    arrayList.add(header);
                }
            }
        }
        return arrayList;
    }

    public final Request LJIIIIZZ(Request request) throws TimonNetworkDropException {
        Object objCreateFailure;
        Set<String> set;
        Set<String> set2;
        AbstractC1249960iWV<?> abstractC1249960iWV;
        Map<String, List<String>> mapLJII;
        String str;
        if (!this.LIZJ) {
            return request;
        }
        if (!Intrinsics.areEqual(this.LIZIZ.LIZ, Boolean.TRUE)) {
            Object obj = null;
            try {
                Request.Builder builderNewBuilder = request.newBuilder();
                if (((this.LIZIZ.LIZIZ != null && (!r0.isEmpty())) || (((set = this.LIZIZ.LIZLLL) != null && (!set.isEmpty())) || ((set2 = this.LIZIZ.LIZJ) != null && (!set2.isEmpty())))) && (abstractC1249960iWV = this.LIZ) != null && (mapLJII = abstractC1249960iWV.LJII()) != null) {
                    AbstractC1249960iWV<?> abstractC1249960iWV2 = this.LIZ;
                    if (abstractC1249960iWV2 != null) {
                        str = abstractC1249960iWV2.LJIIIIZZ;
                    } else {
                        str = null;
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.clearQuery();
                    for (Map.Entry<String, List<String>> entry : mapLJII.entrySet()) {
                        Iterator<T> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            builderBuildUpon.appendQueryParameter(entry.getKey(), (String) it.next());
                        }
                    }
                    if (builderNewBuilder != null) {
                        builderNewBuilder.url(builderBuildUpon.build().toString());
                    }
                }
                List<Header> headers = request.getHeaders();
                Intrinsics.checkExpressionValueIsNotNull(headers, "origin.headers");
                builderNewBuilder.headers(LJII(headers));
                objCreateFailure = builderNewBuilder.build();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.v2.TTnetModifier", "newRequest", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Request request2 = (Request) obj;
            if (request2 != null) {
                return request2;
            }
            return request;
        }
        throw new TimonNetworkDropException();
    }

    public final void LJIIIZ(Response response) {
        Object objCreateFailure;
        AbstractC1249960iWV<?> abstractC1249960iWV;
        String strLJFF;
        Field field;
        Field field2;
        Map<String, List<String>> requestHeaders;
        List<String> list;
        Map<String, List<String>> requestHeaders2;
        List<String> list2;
        if (!this.LIZJ) {
            return;
        }
        try {
            Set<String> set = this.LIZIZ.LJII;
            if (set != null) {
                for (String str : set) {
                    AbstractC1249960iWV<?> abstractC1249960iWV2 = this.LIZ;
                    if (abstractC1249960iWV2 != null && (requestHeaders2 = abstractC1249960iWV2.getRequestHeaders()) != null && (list2 = requestHeaders2.get(str)) != null) {
                        for (String str2 : list2) {
                            List<Header> headers = response.getHeaders();
                            if (TypeIntrinsics.isMutableList(headers)) {
                                headers.add(new Header(str, str2));
                            }
                        }
                    }
                }
            }
            Set<String> set2 = this.LIZIZ.LJIIIIZZ;
            if (set2 != null) {
                for (String str3 : set2) {
                    List<Header> headers2 = response.getHeaders();
                    if (TypeIntrinsics.isMutableList(headers2)) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : headers2) {
                            if (!Intrinsics.areEqual(((Header) obj).getName(), str3)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            headers2.remove((Header) it.next());
                        }
                    }
                }
            }
            Set<String> set3 = this.LIZIZ.LJIIIZ;
            if (set3 != null) {
                for (String str4 : set3) {
                    AbstractC1249960iWV<?> abstractC1249960iWV3 = this.LIZ;
                    if (abstractC1249960iWV3 != null && (requestHeaders = abstractC1249960iWV3.getRequestHeaders()) != null && (list = requestHeaders.get(str4)) != null) {
                        for (String str5 : list) {
                            List<Header> headers3 = response.getHeaders();
                            if (TypeIntrinsics.isMutableList(headers3)) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : headers3) {
                                    if (!Intrinsics.areEqual(((Header) obj2).getName(), str4)) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    headers3.remove((Header) it2.next());
                                }
                            }
                            headers3.add(new Header(str4, str5));
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(this.LIZIZ.LJIIL, Boolean.TRUE) && (abstractC1249960iWV = this.LIZ) != null && (strLJFF = abstractC1249960iWV.LJFF()) != null && (response.getBody() instanceof TypedByteArray) && (field = (Field) this.LIZLLL.getValue()) != null) {
                if (Modifier.isFinal(field.getModifiers()) && (field2 = (Field) this.LJ.getValue()) != null) {
                    field2.setInt((Field) this.LIZLLL.getValue(), field.getModifiers() & (-17));
                }
                TypedInput body = response.getBody();
                byte[] bytes = strLJFF.getBytes(Charsets.UTF_8);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                field.set(body, bytes);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.v2.TTnetModifier", "newResponse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
    }
}
