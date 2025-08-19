package com.oplus.pantanal.seedling;

import X.C2214291Bei;
import X.C2214321Bel;
import Y.ARunnableS383S0100000_47;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.c.c;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.observer.ISeedlingCardObserver;
import com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.update.e;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.pantanal.seedling.util.e;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class SeedlingCardWidgetProvider extends BaseSeedlingCardStrategyProvider implements ISeedlingCardLifecycle, ISeedlingDataUpdate, ISeedlingCardObserver {
    public static final a Companion = new a();
    public AtomicBoolean hasInit = new AtomicBoolean(false);
    public CountDownLatch latch = new CountDownLatch(1);
    public C2214321Bel seedlingCardObserver;
    public com.oplus.pantanal.seedling.b.a seedlingClient;

    public static final class a {
    }

    /* renamed from: onCreate$lambda-0, reason: not valid java name */
    public static final void m746onCreate$lambda0(SeedlingCardWidgetProvider this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initChannel();
    }

    @Override // com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_oplus_pantanal_seedling_SeedlingCardWidgetProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public Bundle com_oplus_pantanal_seedling_SeedlingCardWidgetProvider__call$___twin___(String method, String str, Bundle bundle) throws InterruptedException {
        Intrinsics.checkNotNullParameter(method, "method");
        if (!this.hasInit.get()) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append(method);
            sb.append(" call await start.hasInit=false,initSdkOnCreate=");
            SeedlingTool seedlingTool = SeedlingTool.INSTANCE;
            sb.append(seedlingTool);
            sb.append(".initSdkOnCreate");
            logger.d("SeedlingCardWidgetProvider", sb.toString());
            if (seedlingTool.getInitSdkOnCreate$seedling_support_liteRelease()) {
                this.latch.await(1L, TimeUnit.SECONDS);
                logger.d("SeedlingCardWidgetProvider", Intrinsics.stringPlus(method, " call await end"));
            }
        }
        return super.call(method, str, bundle);
    }

    public Set<SeedlingHostEnum> getSuperChannelHost() {
        return SetsKt__SetsKt.emptySet();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Context context = getContext();
        if (!Intrinsics.areEqual(getCallingPackage(), context == null ? null : context.getPackageName())) {
            return super.update(uri, contentValues, bundle);
        }
        initChannel();
        return 0;
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(card, "card");
        SeedlingTool.INSTANCE.updateAllCardData(card, jSONObject, seedlingCardOptions);
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard card, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(card, "card");
        SeedlingTool.INSTANCE.updateData(card, jSONObject, seedlingCardOptions);
    }

    @Override // com.oplus.pantanal.seedling.serviceLayer.BaseSeedlingCardStrategyProvider, com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        if (SeedlingTool.INSTANCE.getInitSdkOnCreate$seedling_support_liteRelease()) {
            ARunnableS383S0100000_47 aRunnableS383S0100000_47 = new ARunnableS383S0100000_47(this, 2);
            Lazy lazy = e.LIZ;
            ((ExecutorService) e.LIZ.getValue()).execute(aRunnableS383S0100000_47);
        }
        return super.onCreate();
    }

    private final c createLifecycleProcessor() {
        c cVar = new c();
        Lazy<com.oplus.pantanal.seedling.update.e> lazy = com.oplus.pantanal.seedling.update.e.g;
        C2214291Bei lifecycle = e.b.LIZ().f;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        ((ArrayList) cVar.LIZ).add(lifecycle);
        Intrinsics.checkNotNullParameter(this, "lifecycle");
        ((ArrayList) cVar.LIZ).add(this);
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a6  */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Bel, X.1Bem, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initChannel() {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.hasInit
            boolean r0 = r0.get()
            java.lang.String r3 = "SeedlingCardWidgetProvider"
            if (r0 == 0) goto L12
            com.oplus.pantanal.seedling.util.Logger r1 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r0 = "SeedlingCardWidgetProvider has init"
            r1.e(r3, r0)
            return
        L12:
            com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            android.content.Context r1 = r12.getContext()
            java.lang.String r0 = "SeedlingCardWidgetProvider initChannel start.context="
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            r2.i(r3, r0)
            android.content.Context r5 = r12.getContext()
            if (r5 == 0) goto La6
            java.lang.Class r0 = r12.getClass()
            java.lang.String r1 = r0.getCanonicalName()
            if (r1 == 0) goto L9d
            X.1Bel r0 = new X.1Bel
            r0.<init>()
            r12.seedlingCardObserver = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List<com.oplus.pantanal.seedling.observer.ISeedlingCardObserver> r0 = r0.a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r12)
            com.oplus.pantanal.seedling.b.a$a r4 = new com.oplus.pantanal.seedling.b.a$a
            r4.<init>(r5, r1)
            com.oplus.pantanal.seedling.c.c r1 = r12.createLifecycleProcessor()
            java.lang.String r0 = "actionProcessor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.LIZJ = r1
            com.oplus.pantanal.seedling.update.c r0 = new com.oplus.pantanal.seedling.update.c
            r0.<init>()
            r4.LIZLLL = r0
            X.1Bel r1 = r12.seedlingCardObserver
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "cardObserver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.LJ = r1
            java.util.Set r1 = r12.getSuperChannelHost()
            java.lang.String r0 = "hostSet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.LJFF = r1
            java.lang.String r0 = "setSuperChannelHost:"
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            java.lang.String r0 = "SEEDLING_SUPPORT_SDK(3000004)"
            r2.i(r0, r1)
            com.oplus.pantanal.seedling.b.a r5 = new com.oplus.pantanal.seedling.b.a
            android.content.Context r6 = r4.LIZ
            java.lang.String r7 = r4.LIZIZ
            com.oplus.pantanal.seedling.c.b r8 = r4.LIZJ
            com.oplus.pantanal.seedling.update.a r9 = r4.LIZLLL
            com.oplus.pantanal.seedling.observer.ISeedlingCardObserver r10 = r4.LJ
            java.util.Set<? extends com.oplus.pantanal.seedling.bean.SeedlingHostEnum> r11 = r4.LJFF
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r12.seedlingClient = r5
            java.util.concurrent.CountDownLatch r0 = r12.latch
            r0.countDown()
            java.util.concurrent.atomic.AtomicBoolean r1 = r12.hasInit
            r0 = 1
            r1.set(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto La2
        L9d:
            java.lang.String r0 = "SeedlingCardWidgetProvider#initChannel canonicalName is null"
            r2.i(r3, r0)
        La2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto Lab
        La6:
            java.lang.String r0 = "SeedlingCardWidgetProvider#initChannel context is null"
            r2.i(r3, r0)
        Lab:
            java.lang.String r0 = "SeedlingCardWidgetProvider initChannel end"
            r2.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.SeedlingCardWidgetProvider.initChannel():void");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onHostChange(Context context, SeedlingCard card, JSONObject data) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(data, "data");
        Logger.INSTANCE.d("ISeedlingCardLifecycle", Intrinsics.stringPlus("onHostChange card:", card));
    }

    public static Bundle com_oplus_pantanal_seedling_SeedlingCardWidgetProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(SeedlingCardWidgetProvider seedlingCardWidgetProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, seedlingCardWidgetProvider.getClass().getCanonicalName());
        return seedlingCardWidgetProvider.com_oplus_pantanal_seedling_SeedlingCardWidgetProvider__call$___twin___(str, str2, bundle);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onSizeChanged(Context context, SeedlingCard card, int i, int i2) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged oldSize:");
        sb.append(i);
        sb.append(", newSize:");
        sb.append(i2);
        sb.append('.');
        logger.d("ISeedlingCardLifecycle", StringBuilderCache.release(sb));
    }
}
