package com.oplus.pantanal.seedling.c;

import X.C2214681BfL;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.lifecycle.a;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class c extends com.oplus.pantanal.seedling.c.a {

    public static final class a {
    }

    public static final JSONObject LIZ(c cVar, JSONObject jSONObject) {
        Object objCreateFailure;
        boolean z;
        cVar.getClass();
        try {
            if (jSONObject.has("business_data")) {
                String strOptString = jSONObject.optString("business_data");
                if (strOptString != null && strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    return new JSONObject(jSONObject.optString("business_data"));
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("getUpdateDataParams : ", thM1869exceptionOrNullimpl.getMessage()));
        }
        return new JSONObject();
    }

    public final void LIZIZ(Context context, C2214681BfL event) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        b bVar = new b(context, event, this);
        try {
            Logger logger = Logger.INSTANCE;
            logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("action :", Integer.valueOf(event.LIZIZ)));
            if (event.LIZIZ != 2) {
                z = false;
            } else {
                z = true;
            }
            objCreateFailure = null;
            if (z) {
                String lifecycleValue = event.LIZJ.optString("life_circle");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchLifecycle :");
                sb.append((Object) lifecycleValue);
                sb.append(",card = ");
                sb.append(event.LIZ);
                sb.append(".instance=");
                sb.append(event.LIZ.getServiceInstanceId());
                logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
                a.C0194a c0194a = com.oplus.pantanal.seedling.lifecycle.a.a;
                Intrinsics.checkNotNullExpressionValue(lifecycleValue, "lifecycleValue");
                c0194a.getClass();
                com.oplus.pantanal.seedling.lifecycle.a aVarLIZ = a.C0194a.LIZ(lifecycleValue);
                if (aVarLIZ != null) {
                    Iterator it = ((ArrayList) this.LIZ).iterator();
                    while (it.hasNext()) {
                        bVar.invoke(aVarLIZ, (ISeedlingCardLifecycle) it.next());
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger logger2 = Logger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatchLifecycle error:");
            sb2.append((Object) thM1869exceptionOrNullimpl.getMessage());
            sb2.append(",card = ");
            sb2.append(event.LIZ);
            logger2.e("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb2));
        }
    }

    public static final class b extends Lambda implements Function2<com.oplus.pantanal.seedling.lifecycle.a, ISeedlingCardLifecycle, Unit> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ C2214681BfL b;
        public final /* synthetic */ c c;

        /* loaded from: classes49.dex */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] LIZ;

            static {
                int[] iArr = new int[com.oplus.pantanal.seedling.lifecycle.a.values().length];
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_CARD_CREATE.ordinal()] = 1;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_SHOW.ordinal()] = 2;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_HIDE.ordinal()] = 3;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_DESTROY.ordinal()] = 4;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_UPDATE_DATA.ordinal()] = 5;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_SUBSCRIBED.ordinal()] = 6;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_UNSUBSCRIBED.ordinal()] = 7;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_SIZE_CHANGED.ordinal()] = 8;
                iArr[com.oplus.pantanal.seedling.lifecycle.a.ON_HOST_CHANGED.ordinal()] = 9;
                LIZ = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, C2214681BfL c2214681BfL, c cVar) {
            super(2);
            this.a = context;
            this.b = c2214681BfL;
            this.c = cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.pantanal.seedling.lifecycle.a aVar, ISeedlingCardLifecycle iSeedlingCardLifecycle) {
            a(aVar, iSeedlingCardLifecycle);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x013d  */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.oplus.pantanal.seedling.lifecycle.a r13, com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle r14) {
            /*
                Method dump skipped, instructions count: 368
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.c.c.b.a(com.oplus.pantanal.seedling.lifecycle.a, com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle):void");
        }
    }
}
