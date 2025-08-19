package kotlin.jvm.internal;

import X.C1236200iAJ;
import X.C1236380iAb;
import X.C1236620iAz;
import X.C1236830iBK;
import X.C1242290iK8;
import X.C1242330iKC;
import X.InterfaceC1240230iGo;
import X.RunnableC1236190iAI;
import android.content.Context;
import com.bytedance.android.gamecp.common.network.biz.impl.factory.MultiTypeRequestConverterFactory;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.bytedance.squirtle.security.jump.arbiter.ReconfirmArbiter;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer;
import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer$updateCache$1;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class ALambdaS105S0400000_27 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS105S0400000_27 aLambdaS105S0400000_27, Object obj) {
        TypedInput it = (TypedInput) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = (MultiTypeRequestConverterFactory) aLambdaS105S0400000_27.l3;
        Converter<TypedInput, ?> converterResponseBodyConverter = multiTypeRequestConverterFactory.LIZ.responseBodyConverter((Type) aLambdaS105S0400000_27.l2, (Annotation[]) aLambdaS105S0400000_27.l0, (Retrofit) aLambdaS105S0400000_27.l1);
        if (converterResponseBodyConverter != null) {
            return converterResponseBodyConverter.convert(it);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS105S0400000_27 aLambdaS105S0400000_27, Object obj) {
        TypedInput it = (TypedInput) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MultiTypeRequestConverterFactory multiTypeRequestConverterFactory = (MultiTypeRequestConverterFactory) aLambdaS105S0400000_27.l3;
        Converter<TypedInput, ?> converterResponseBodyConverter = multiTypeRequestConverterFactory.LIZ.responseBodyConverter((Type) aLambdaS105S0400000_27.l2, (Annotation[]) aLambdaS105S0400000_27.l0, (Retrofit) aLambdaS105S0400000_27.l1);
        if (converterResponseBodyConverter != null) {
            return converterResponseBodyConverter.convert(it);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS105S0400000_27 aLambdaS105S0400000_27, Object obj) {
        String str = (String) obj;
        C1242330iKC c1242330iKC = (C1242330iKC) ((Map) aLambdaS105S0400000_27.l1).get(str);
        if (c1242330iKC == null) {
            C1242290iK8 c1242290iK8 = (C1242290iK8) ((Map) aLambdaS105S0400000_27.l0).get(str);
            if (c1242290iK8 != null) {
                return new C1242330iKC(c1242290iK8, str, ((C1242330iKC) aLambdaS105S0400000_27.l3).LIZLLL);
            }
            return null;
        }
        return c1242330iKC;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS105S0400000_27 aLambdaS105S0400000_27, Object obj) {
        ((Function0) aLambdaS105S0400000_27.l0).invoke();
        ((FeedCacheDataMaintainer) aLambdaS105S0400000_27.l2).getClass();
        FeedCacheDataMaintainer.LJ();
        ((InterfaceC1240230iGo) aLambdaS105S0400000_27.l1).LIZ((FeedCacheDataMaintainer$updateCache$1) aLambdaS105S0400000_27.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS105S0400000_27 aLambdaS105S0400000_27, Object obj) {
        String str;
        String str2;
        ReturnType returnType;
        int i;
        C1236200iAJ c1236200iAJ;
        String str3;
        String str4 = (String) obj;
        C1236380iAb c1236380iAb = (C1236380iAb) aLambdaS105S0400000_27.l2;
        boolean z = ((Ref.BooleanRef) aLambdaS105S0400000_27.l0).element;
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        c1236380iAb.LJJ = str;
        C1236830iBK c1236830iBK = c1236380iAb.LJII;
        if (c1236830iBK == null || (str2 = c1236830iBK.LIZ) == null) {
            str2 = "";
        }
        if (z) {
            returnType = ReturnType.PASS;
        } else {
            returnType = ReturnType.BLOCK;
        }
        if (c1236830iBK != null) {
            i = c1236830iBK.LIZJ;
            c1236200iAJ = c1236830iBK.LIZLLL;
        } else {
            i = 0;
            c1236200iAJ = null;
        }
        c1236380iAb.LJII = new C1236830iBK(str2, returnType, i, c1236200iAJ, 16);
        C1236620iAz.LIZIZ.LIZ(c1236380iAb, !z);
        if (((Ref.BooleanRef) aLambdaS105S0400000_27.l0).element) {
            str3 = "app_jump_popup_confirm";
        } else {
            str3 = "app_jump_popup_cancel";
        }
        ReconfirmArbiter reconfirmArbiter = (ReconfirmArbiter) aLambdaS105S0400000_27.l3;
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cancel_mode", str4));
        C1236380iAb c1236380iAb2 = (C1236380iAb) aLambdaS105S0400000_27.l2;
        ReconfirmArbiter reconfirmArbiter2 = (ReconfirmArbiter) aLambdaS105S0400000_27.l3;
        Context context = (Context) aLambdaS105S0400000_27.l1;
        reconfirmArbiter2.getClass();
        String strLIZJ = ReconfirmArbiter.LIZJ(context);
        Intrinsics.checkExpressionValueIsNotNull(strLIZJ, "getPageName(context)");
        reconfirmArbiter.getClass();
        ThreadUtils.LIZLLL(new RunnableC1236190iAI(c1236380iAb2, strLIZJ, str3, mapMapOf));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS105S0400000_27(Function0 function0, Function0<Unit> function02, FeedCacheDataMaintainer feedCacheDataMaintainer, InterfaceC1240230iGo interfaceC1240230iGo, FeedCacheDataMaintainer$updateCache$1 feedCacheDataMaintainer$updateCache$1) {
        super(1);
        this.$t = feedCacheDataMaintainer$updateCache$1;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = feedCacheDataMaintainer;
        this.l3 = interfaceC1240230iGo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0400000_27(Ref.BooleanRef booleanRef, ReconfirmArbiter reconfirmArbiter, C1236380iAb c1236380iAb, Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l3 = reconfirmArbiter;
        this.l2 = c1236380iAb;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0400000_27(MultiTypeRequestConverterFactory multiTypeRequestConverterFactory, Type type, Annotation[] annotationArr, Retrofit retrofit, int i) {
        super(1);
        this.$t = i;
        this.l3 = multiTypeRequestConverterFactory;
        this.l2 = type;
        this.l0 = annotationArr;
        this.l1 = retrofit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S0400000_27(C1242330iKC c1242330iKC, Map map, Map map2, List list, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1242330iKC;
        this.l1 = map;
        this.l0 = map2;
        this.l2 = list;
    }
}
