package com.oplus.pantanal.seedling.b;

import X.C0CYP;
import X.C2214291Bei;
import X.C2214311Bek;
import X.C2214681BfL;
import X.C2214691BfM;
import X.ThreadFactoryC437010Gy8;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.IClient;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.convertor.ByteArrayToCardEventConvertor;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.observer.ISeedlingCardObserver;
import com.oplus.pantanal.seedling.update.e;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class a implements IClient {
    public final Context LIZ;
    public final String LIZIZ;
    public final com.oplus.pantanal.seedling.c.b LIZJ;
    public final ISeedlingCardObserver LIZLLL;
    public final Lazy LJ;

    /* renamed from: com.oplus.pantanal.seedling.b.a$a, reason: collision with other inner class name */
    public static final class C0189a {
        public final Context LIZ;
        public final String LIZIZ;
        public com.oplus.pantanal.seedling.c.b LIZJ;
        public com.oplus.pantanal.seedling.update.a LIZLLL;
        public ISeedlingCardObserver LJ;
        public Set<? extends SeedlingHostEnum> LJFF;

        public C0189a(Context context, String name) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            this.LIZ = context;
            this.LIZIZ = name;
        }
    }

    public static final class b {
    }

    /* loaded from: classes3.dex */
    public static final class c extends Lambda implements Function0<ExecutorService> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactoryC437010Gy8("SeedlingSupportCardExecutor"));
        }
    }

    public a() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            r3 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L18
            r0 = 33
            if (r1 < r0) goto Lf
            int r1 = com.oplus.os.OplusBuild.VERSION.SDK_VERSION     // Catch: java.lang.Throwable -> L18
            r0 = 30
            if (r1 < r0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L16
            goto L21
        L16:
            r0 = move-exception
            goto L1a
        L18:
            r0 = move-exception
            r1 = 0
        L1a:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L21:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L39
            com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "checkIsAboveOSVersion14 error,"
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            java.lang.String r0 = "SEEDLING_SUPPORT_SDK(3000004)"
            r2.e(r0, r1)
            return r3
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.b.a.LIZIZ():boolean");
    }

    @Override // com.oplus.channel.client.IClient
    public final void requestOnce(byte[] requestData, Function1<? super byte[], Unit> callback) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.oplus.channel.client.IClient
    @Deprecated(message = "it is replace with fun observes(ids: HashMap<String, ByteArray?>)")
    public final void observes(List<String> ids) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(ids, "ids");
    }

    @Override // com.oplus.channel.client.IClient
    public final void request(byte[] requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        ExecutorService mCardExecutor = (ExecutorService) this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(mCardExecutor, "mCardExecutor");
        C2214691BfM.LJ(this, mCardExecutor, new e(requestData));
    }

    public static final class e extends Lambda implements Function1<a, Unit> {
        public final /* synthetic */ byte[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(byte[] bArr) {
            super(1);
            this.a = bArr;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }

        public final void a(a runOnThread) {
            Intrinsics.checkNotNullParameter(runOnThread, "$this$runOnThread");
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("CardExecutor: request,data:", this.a));
            C2214681BfL c2214681BfL = (C2214681BfL) ConvertorFactory.INSTANCE.get(ByteArrayToCardEventConvertor.class).to(this.a);
            c2214681BfL.LIZ.setClientName$seedling_support_liteRelease(runOnThread.LIZIZ);
            com.oplus.pantanal.seedling.c.b bVar = runOnThread.LIZJ;
            if (bVar != null) {
                ((com.oplus.pantanal.seedling.c.c) bVar).LIZIZ(runOnThread.LIZ, c2214681BfL);
            }
        }
    }

    @Override // com.oplus.channel.client.IClient
    public final void observes(HashMap<String, byte[]> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("observes = ", Integer.valueOf(ids.size())));
        ExecutorService mCardExecutor = (ExecutorService) this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(mCardExecutor, "mCardExecutor");
        C2214691BfM.LJ(this, mCardExecutor, new d(ids));
    }

    public final void LIZ(Set<? extends SeedlingHostEnum> set) throws InterruptedException {
        for (SeedlingHostEnum seedlingHostEnum : set) {
            String providerAuthority$seedling_support_liteRelease = seedlingHostEnum.getProviderAuthority$seedling_support_liteRelease();
            String str = this.LIZIZ + "_" + seedlingHostEnum.getHostId();
            Intrinsics.checkNotNullExpressionValue(str, "builder.toString()");
            CountDownLatch countDownLatch = com.oplus.channel.client.a.LIZ;
            com.oplus.channel.client.a.LIZIZ(providerAuthority$seedling_support_liteRelease, str, this);
        }
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("initSupperChannelClient hostSet: ", set));
    }

    public static final class d extends Lambda implements Function1<a, Unit> {
        public final /* synthetic */ HashMap<String, byte[]> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(HashMap<String, byte[]> map) {
            super(1);
            this.a = map;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }

        public final void a(a runOnThread) {
            Intrinsics.checkNotNullParameter(runOnThread, "$this$runOnThread");
            ISeedlingCardObserver iSeedlingCardObserver = runOnThread.LIZLLL;
            if (iSeedlingCardObserver != null) {
                Context context = runOnThread.LIZ;
                String str = runOnThread.LIZIZ;
                HashMap<String, byte[]> map = this.a;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                    String key = entry.getKey();
                    byte[] value = entry.getValue();
                    Logger logger = Logger.INSTANCE;
                    logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("buildSeedlingCard widgetCode = ", key));
                    if (value != null) {
                        JSONObject jSONObject = new JSONObject(new String(value, Charsets.UTF_8));
                        logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("buildSeedlingCard jsonObject = ", jSONObject));
                        String serviceId = jSONObject.optString("service_id");
                        int iOptInt = jSONObject.optInt("card_size");
                        int iOptInt2 = jSONObject.optInt("card_create_type");
                        int iOptInt3 = jSONObject.optInt("seedling_entrance");
                        String pageId = jSONObject.optString("page_id");
                        long jOptLong = jSONObject.optLong("upk_version_code");
                        String serviceInstanceId = jSONObject.optString("service_instance_id");
                        String strStringPlus = Intrinsics.stringPlus(key, "&");
                        Intrinsics.checkNotNullExpressionValue(serviceId, "serviceId");
                        Intrinsics.checkNotNullExpressionValue(pageId, "pageId");
                        Intrinsics.checkNotNullExpressionValue(serviceInstanceId, "serviceInstanceId");
                        String strLIZJ = C2214691BfM.LIZJ(strStringPlus, serviceId, Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt), Integer.valueOf(iOptInt3), pageId, Long.valueOf(jOptLong), serviceInstanceId);
                        if (strLIZJ != null) {
                            key = strLIZJ;
                        }
                    }
                    logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("buildSeedlingCard seedlingCardId = ", key));
                    SeedlingCard seedlingCardBuild = SeedlingCard.Companion.build(key);
                    seedlingCardBuild.setClientName$seedling_support_liteRelease(runOnThread.LIZIZ);
                    arrayList.add(seedlingCardBuild);
                }
                iSeedlingCardObserver.onCardObserve(context, str, arrayList);
            }
        }
    }

    @Override // com.oplus.channel.client.IClient
    public final ClientProxy.ActionIdentify getRequestActionIdentify(byte[] params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            C0CYP c0cypLIZ = com.oplus.pantanal.seedling.update.b.LIZ(new JSONObject(new String(params, Charsets.UTF_8)));
            Logger.INSTANCE.d("SEEDLING_SUPPORT_SDK(3000004)", "Json onDecode data size is " + params.length + " action is: " + c0cypLIZ);
            String str2 = c0cypLIZ.LIZ;
            String strValueOf = String.valueOf(com.oplus.pantanal.seedling.util.a.LIZIZ(str2));
            String strValueOf2 = String.valueOf(com.oplus.pantanal.seedling.util.a.LIZ(str2));
            String strValueOf3 = String.valueOf(com.oplus.pantanal.seedling.util.a.LIZJ(str2));
            Map<String, String> map = c0cypLIZ.LIZJ;
            if (map == null || (str = map.get("life_circle")) == null) {
                str = "";
            }
            return new ClientProxy.ActionIdentify(strValueOf, strValueOf2, strValueOf3, str);
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("onDecode has error:", thM1869exceptionOrNullimpl.getMessage()));
            }
            return new ClientProxy.ActionIdentify("", "", "", "");
        }
    }

    @Override // com.oplus.channel.client.IClient
    public final void unObserve(String observeResStr) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(observeResStr, "observeResStr");
        Logger logger = Logger.INSTANCE;
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("unObserve observeResStr= ", observeResStr));
        Lazy<com.oplus.pantanal.seedling.update.e> lazy = com.oplus.pantanal.seedling.update.e.g;
        com.oplus.pantanal.seedling.update.e eVarLIZ = e.b.LIZ();
        eVarLIZ.getClass();
        eVarLIZ.a.remove(observeResStr);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("收到unObserve指令 = ", observeResStr));
        com.oplus.pantanal.seedling.update.e eVarLIZ2 = e.b.LIZ();
        eVarLIZ2.getClass();
        if (eVarLIZ2.b.remove(observeResStr) != null) {
            logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("快速通道收到unObserve指令 = ", observeResStr));
        }
        C2214291Bei c2214291Bei = e.b.LIZ().f;
        c2214291Bei.getClass();
        try {
            Collection<CopyOnWriteArrayList<SeedlingCard>> collectionValues = c2214291Bei.a.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "mSeedlingCardMap.values");
            objCreateFailure = null;
            SeedlingCard seedlingCard = null;
            for (CopyOnWriteArrayList<SeedlingCard> list : collectionValues) {
                Intrinsics.checkNotNullExpressionValue(list, "list");
                Iterator<SeedlingCard> it = list.iterator();
                while (it.hasNext()) {
                    SeedlingCard next = it.next();
                    if (Intrinsics.areEqual(next.getWidgetCode(), observeResStr)) {
                        seedlingCard = next;
                    }
                }
            }
            Logger logger2 = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCardByWidgetCode widgetCode=");
            sb.append(observeResStr);
            sb.append(" seedlingCard=");
            sb.append(seedlingCard);
            logger2.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
            if (seedlingCard != null) {
                c2214291Bei.LIZIZ(seedlingCard);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Logger logger3 = Logger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeCardByWidgetCode widgetCode=");
            sb2.append(observeResStr);
            sb2.append(" error=");
            sb2.append((Object) thM1869exceptionOrNullimpl.getMessage());
            logger3.e("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.oplus.channel.client.IClient
    public final void replaceObserve(String observeResStr, byte[] bArr, Function1<? super byte[], Unit> callback) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(observeResStr, "observeResStr");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.oplus.channel.client.IClient
    public final void observe(String observeResStr, byte[] bArr, Function1<? super byte[], Unit> callback) {
        Object objCreateFailure;
        String str;
        boolean zOptBoolean;
        Intrinsics.checkNotNullParameter(observeResStr, "observeResStr");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            JSONObject jSONObject = new JSONObject();
            if (bArr == null) {
                zOptBoolean = false;
            } else {
                jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                zOptBoolean = jSONObject.optBoolean("supportSuperChannel");
                String strOptString = jSONObject.optString("SecondTermTraceContext");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(Tra…ECOND_TERM_TRACE_CONTEXT)");
                C2214311Bek.LIZ(strOptString, "920002");
            }
            Logger logger = Logger.INSTANCE;
            logger.i("SEEDLING_SUPPORT_SDK(3000004)", "observe observeResStr= " + observeResStr + ",supportSuperChannel=" + zOptBoolean + ",params=" + jSONObject);
            if (!zOptBoolean) {
                Lazy<com.oplus.pantanal.seedling.update.e> lazy = com.oplus.pantanal.seedling.update.e.g;
                com.oplus.pantanal.seedling.update.e eVarLIZ = e.b.LIZ();
                eVarLIZ.getClass();
                eVarLIZ.a.put(observeResStr, callback);
                logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("收到observe指令 = ", observeResStr));
            } else {
                Lazy<com.oplus.pantanal.seedling.update.e> lazy2 = com.oplus.pantanal.seedling.update.e.g;
                com.oplus.pantanal.seedling.update.e eVarLIZ2 = e.b.LIZ();
                eVarLIZ2.getClass();
                eVarLIZ2.b.put(observeResStr, callback);
                logger.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("快速通道收到observe指令 = ", observeResStr));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            if (bArr == null) {
                str = "";
            } else {
                str = new String(bArr, Charsets.UTF_8);
            }
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "observe observeResStr has error." + observeResStr + ",params=" + str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r7, java.lang.String r8, com.oplus.pantanal.seedling.c.b r9, com.oplus.pantanal.seedling.update.a r10, com.oplus.pantanal.seedling.observer.ISeedlingCardObserver r11, java.util.Set r12) {
        /*
            r6 = this;
            java.lang.String r4 = "context"
            r6.<init>()
            r6.LIZ = r7
            r6.LIZIZ = r8
            r6.LIZJ = r9
            r6.LIZLLL = r11
            com.oplus.pantanal.seedling.b.a$c r0 = com.oplus.pantanal.seedling.b.a.c.a
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r6.LJ = r0
            com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "init:clientName = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = "init:sdk_version = lite_3000004"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "SEEDLING_SUPPORT_SDK(3000004)"
            r2.i(r3, r0)
            boolean r5 = LIZIZ()     // Catch: java.lang.Throwable -> Lb5
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)     // Catch: java.lang.Throwable -> Lb5
            kotlin.Lazy r0 = com.oplus.pantanal.seedling.util.e.LIZ     // Catch: java.lang.Throwable -> Lb5
            android.content.pm.ApplicationInfo r0 = r7.getApplicationInfo()     // Catch: java.lang.Throwable -> Lb5
            r4 = 1
            if (r0 == 0) goto L4d
            android.content.pm.ApplicationInfo r0 = r7.getApplicationInfo()     // Catch: java.lang.Throwable -> Lb5
            int r0 = r0.flags     // Catch: java.lang.Throwable -> Lb5
            r0 = r0 & 2
            if (r0 == 0) goto L4d
            r0 = 1
            goto L4e
        L4d:
            r0 = 0
        L4e:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "Utils sIsDebug sync ret: "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "Utils"
            r2.i(r0, r1)     // Catch: java.lang.Throwable -> Lb5
            if (r10 == 0) goto L7a
            kotlin.Lazy<com.oplus.pantanal.seedling.update.e> r0 = com.oplus.pantanal.seedling.update.e.g     // Catch: java.lang.Throwable -> Lb5
            com.oplus.pantanal.seedling.update.e r1 = com.oplus.pantanal.seedling.update.e.b.LIZ()     // Catch: java.lang.Throwable -> Lb5
            r1.getClass()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "SeedlingUpdateManager start init"
            r2.i(r3, r0)     // Catch: java.lang.Throwable -> Lb5
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.e     // Catch: java.lang.Throwable -> Lb5
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> Lb5
            if (r0 == 0) goto L89
            java.lang.String r0 = "SeedlingUpdateManager has already init"
            r2.i(r3, r0)     // Catch: java.lang.Throwable -> Lb5
        L7a:
            java.util.concurrent.CountDownLatch r0 = com.oplus.channel.client.a.LIZ     // Catch: java.lang.Throwable -> Lb5
            android.content.Context r1 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "context.applicationContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lb5
            com.oplus.channel.client.a.LIZ(r1)     // Catch: java.lang.Throwable -> Lb5
            goto L91
        L89:
            r1.d = r10     // Catch: java.lang.Throwable -> Lb5
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.e     // Catch: java.lang.Throwable -> Lb5
            r0.set(r4)     // Catch: java.lang.Throwable -> Lb5
            goto L7a
        L91:
            if (r5 == 0) goto La1
            java.lang.String r0 = "initClientImpl by UMS"
            r2.i(r3, r0)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "com.oplus.pantanal.ums.cardservice.provider.CardServiceServerProvider"
            com.oplus.channel.client.a.LIZIZ(r0, r8, r6)     // Catch: java.lang.Throwable -> Lb5
            if (r12 != 0) goto Lac
            r0 = 0
            goto Lb1
        La1:
            java.lang.String r0 = "initClientImpl by ASSISTANT"
            r2.i(r3, r0)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "com.oplus.cardservice.repository.provider.CardServiceServerProvider"
            com.oplus.channel.client.a.LIZIZ(r0, r8, r6)     // Catch: java.lang.Throwable -> Lb5
            goto Laf
        Lac:
            r6.LIZ(r12)     // Catch: java.lang.Throwable -> Lb5
        Laf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb5
        Lb1:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb5
            goto Lbd
        Lb5:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Lbd:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Ld2
            com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "SeedlingClient.init error = "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            r2.e(r3, r0)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.b.a.<init>(android.content.Context, java.lang.String, com.oplus.pantanal.seedling.c.b, com.oplus.pantanal.seedling.update.a, com.oplus.pantanal.seedling.observer.ISeedlingCardObserver, java.util.Set):void");
    }
}
