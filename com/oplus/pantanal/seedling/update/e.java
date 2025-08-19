package com.oplus.pantanal.seedling.update;

import X.C2214291Bei;
import X.C2214691BfM;
import X.ThreadFactoryC437010Gy8;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class e implements ISeedlingDataUpdate {
    public static final Lazy<e> g = LazyKt__LazyJVMKt.lazy(a.a);
    public com.oplus.pantanal.seedling.update.a d;
    public final ConcurrentHashMap<String, Function1<byte[], Unit>> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Function1<byte[], Unit>> b = new ConcurrentHashMap<>();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(c.a);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final C2214291Bei f = new C2214291Bei();

    /* loaded from: classes3.dex */
    public static final class c extends Lambda implements Function0<ExecutorService> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactoryC437010Gy8("SeedlingSupportDataExecutor"));
        }
    }

    public static final class a extends Lambda implements Function0<e> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke() {
            return new e();
        }
    }

    public static final class b {
        public static e LIZ() {
            return e.g.getValue();
        }
    }

    public static final class d extends Lambda implements Function1<e, Unit> {
        public final /* synthetic */ SeedlingCard a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ SeedlingCardOptions c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
            super(1);
            this.a = seedlingCard;
            this.b = jSONObject;
            this.c = seedlingCardOptions;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e eVar) {
            a(eVar);
            return Unit.INSTANCE;
        }

        public final void a(e runOnThread) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(runOnThread, "$this$runOnThread");
            SeedlingCard seedlingCard = this.a;
            JSONObject jSONObject = this.b;
            SeedlingCardOptions seedlingCardOptions = this.c;
            try {
                com.oplus.pantanal.seedling.update.a aVar = runOnThread.d;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataProcessor");
                    aVar = null;
                }
                objCreateFailure = Boolean.valueOf(e.LIZ(runOnThread, seedlingCard, ((com.oplus.pantanal.seedling.update.c) aVar).LIZ(seedlingCard, jSONObject, seedlingCardOptions)));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("updateData error: ", thM1869exceptionOrNullimpl.getMessage()));
            }
        }
    }

    /* renamed from: com.oplus.pantanal.seedling.update.e$e, reason: collision with other inner class name */
    public final class C0195e extends Lambda implements Function1<e, Unit> {
        public final /* synthetic */ SeedlingCard a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ SeedlingCardOptions c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0195e(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
            super(1);
            this.a = seedlingCard;
            this.b = jSONObject;
            this.c = seedlingCardOptions;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e eVar) {
            a(eVar);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x01a0  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x01cb  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x01d4  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0207  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.oplus.pantanal.seedling.update.e r31) {
            /*
                Method dump skipped, instructions count: 602
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.update.e.C0195e.a(com.oplus.pantanal.seedling.update.e):void");
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public final void updateAllCardData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeedlingTool updateAllCardData card=:");
        sb.append(card);
        sb.append(".cardOptions=");
        sb.append(seedlingCardOptions);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
        if (seedlingCardOptions == null && jSONObject == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateDataByCard error ");
            sb2.append(C2214691BfM.LIZIZ(card));
            sb2.append(":cardOptions and businessData can't be null at the same time.");
            logger.e("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb2));
            return;
        }
        if (!this.e.get()) {
            logger.i("SEEDLING_SUPPORT_SDK(3000004)", "SeedlingUpdateManager please init");
            return;
        }
        ExecutorService mDataExecutor = (ExecutorService) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(mDataExecutor, "mDataExecutor");
        C2214691BfM.LJ(this, mDataExecutor, new C0195e(card, jSONObject, seedlingCardOptions));
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public final void updateData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (seedlingCardOptions == null && jSONObject == null) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateData error ");
            sb.append(C2214691BfM.LIZIZ(card));
            sb.append(":cardOptions and businessData can't be null at the same time.");
            logger.e("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
            return;
        }
        if (!this.e.get()) {
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", "SeedlingUpdateManager please init");
            return;
        }
        Logger logger2 = Logger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SeedlingTool updateData card=:");
        sb2.append(card);
        sb2.append(",instanceId=");
        sb2.append(card.getServiceInstanceId());
        sb2.append(".cardOptions=");
        sb2.append(seedlingCardOptions);
        logger2.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb2));
        ExecutorService mDataExecutor = (ExecutorService) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(mDataExecutor, "mDataExecutor");
        C2214691BfM.LJ(this, mDataExecutor, new d(card, jSONObject, seedlingCardOptions));
    }

    public static final boolean LIZ(e eVar, SeedlingCard seedlingCard, byte[] bArr) {
        eVar.getClass();
        if (eVar.b.containsKey(seedlingCard.getWidgetCode())) {
            String widgetCode = seedlingCard.getWidgetCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceId:");
            sb.append(seedlingCard.getServiceId());
            sb.append(", updateData: widgetCode = ");
            sb.append(widgetCode);
            sb.append(" by superChannel");
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
            Function1<byte[], Unit> function1 = eVar.b.get(widgetCode);
            if (function1 != null) {
                function1.invoke(bArr);
                return true;
            }
            return true;
        }
        String widgetCode2 = seedlingCard.getWidgetCode();
        if (eVar.a.get(widgetCode2) != null) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("serviceId:");
            sb2.append(seedlingCard.getServiceId());
            sb2.append(", updateData: widgetCode = ");
            sb2.append(widgetCode2);
            logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb2));
            Function1<byte[], Unit> function12 = eVar.a.get(widgetCode2);
            if (function12 == null) {
                return true;
            }
            function12.invoke(bArr);
            return true;
        }
        Logger logger2 = Logger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("serviceId:");
        sb3.append(seedlingCard.getServiceId());
        sb3.append(", widgetCode = ");
        sb3.append(widgetCode2);
        sb3.append(" updateData error: not find channel");
        logger2.e("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb3));
        return false;
    }
}
