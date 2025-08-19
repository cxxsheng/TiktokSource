package com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource;

import X.C370201Pd;
import X.C408930Ftw;
import X.C408940Ftx;
import X.C408950Fty;
import X.C441201gt;
import X.C976880bQ3;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.google.gson.Gson;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class GrouponResourcePreloader {
    public static volatile boolean LIZIZ;
    public static final GrouponResourcePreloader LIZ = new GrouponResourcePreloader();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(97));

    public static Keva LIZIZ() {
        return (Keva) LIZJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:2:0x0000, B:4:0x0007, B:9:0x0030, B:11:0x0036, B:13:0x0042, B:14:0x0046, B:16:0x0050, B:17:0x0055, B:8:0x0010), top: B:23:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r11 = this;
            r0 = 0
            X.0bQ3 r5 = LIZ(r0)     // Catch: java.lang.Throwable -> L5c
            if (r5 != 0) goto Lc
            r0 = 1
            X.0bQ3 r5 = LIZ(r0)     // Catch: java.lang.Throwable -> L5c
        Lc:
            r6 = 0
            if (r5 == 0) goto L10
            goto L30
        L10:
            java.lang.String r2 = "key_static_resource"
            com.bytedance.keva.Keva r1 = LIZIZ()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = ""
            r1.storeString(r2, r0)     // Catch: java.lang.Throwable -> L5c
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L5c
            kotlinx.coroutines.CoroutineScope r5 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)     // Catch: java.lang.Throwable -> L5c
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreload$1$1 r8 = new com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreload$1$1     // Catch: java.lang.Throwable -> L5c
            r8.<init>(r11, r6)     // Catch: java.lang.Throwable -> L5c
            r9 = 3
            r7 = r6
            r10 = r6
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5c
            goto L55
        L30:
            X.0Fty r0 = r5.LIZ()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L10
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5c
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L5c
            java.lang.Long r0 = r0.LIZJ()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L59
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L5c
        L46:
            long r0 = r4.toMillis(r0)     // Catch: java.lang.Throwable -> L5c
            boolean r0 = com.ss.android.ugc.aweme.utils.DateUtils.LJI(r2, r0)     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L10
            LJIIIZ(r5)     // Catch: java.lang.Throwable -> L5c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5c
        L55:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5c
            goto L6f
        L59:
            r0 = 0
            goto L46
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.con.im.pre1.activity_resource.GrouponResourcePreloader"
            java.lang.String r2 = "trpre"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L6f:
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1 r2 = new java.lang.Runnable() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1
                public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                static {
                    /*
                        com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1 r0 = new com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT 
  (r0 I:com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1)
 com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.a com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.<init>():void");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        r6 = this;
                        kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                        kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                        r1 = 0
                        com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1$1 r3 = new com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1$1
                        r3.<init>(r1)
                        r4 = 3
                        r2 = r1
                        r5 = r1
                        kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.run():void");
                }

                @kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1$1", f = "GrouponResourcePreloader.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1$1, reason: invalid class name */
                /* loaded from: classes17.dex */
                public static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                    public int label;

                    public AnonymousClass1(kotlin.coroutines.Continuation<? super com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.AnonymousClass1> r2) {
                        /*
                            r1 = this;
                            r0 = 2
                            r1.<init>(r0, r2)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.AnonymousClass1.<init>(kotlin.coroutines.Continuation):void");
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        /*
                            r1 = this;
                            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1$1 r0 = new com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1$1
                            r0.<init>(r3)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.AnonymousClass1.create(java.lang.Object, kotlin.coroutines.Continuation):kotlin.coroutines.Continuation");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                        /*
                            r1 = this;
                            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                            java.lang.Object r0 = r1.invoke(r2, r3)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                        /*
                            r2 = this;
                            kotlin.coroutines.Continuation r1 = r2.create(r3, r4)
                            kotlin.coroutines.jvm.internal.BaseContinuationImpl r1 = (kotlin.coroutines.jvm.internal.BaseContinuationImpl) r1
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            java.lang.Object r0 = r1.invokeSuspend(r0)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.AnonymousClass1.invoke(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                        /*
                            r12 = this;
                            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r0 = r12.label
                            r5 = 1
                            if (r0 == 0) goto L11
                            if (r0 != r5) goto L7c
                            kotlin.ResultKt.throwOnFailure(r13)
                        Le:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L11:
                            kotlin.ResultKt.throwOnFailure(r13)
                            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader r4 = com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZ
                            r4.getClass()
                            X.0bQ3 r0 = com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZ(r5)
                            if (r0 == 0) goto L58
                            X.0Fty r11 = r0.LIZ()
                        L23:
                            r2 = 0
                            if (r11 == 0) goto L55
                            java.lang.Long r0 = r11.LIZJ()
                            if (r0 == 0) goto L55
                            long r9 = r0.longValue()
                        L31:
                            X.0LtI r8 = com.ss.android.ugc.aweme.utils.DateUtils.LIZLLL()
                            long r0 = r8.LIZ
                            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                            if (r7 <= 0) goto L5a
                            long r0 = r8.LIZIZ
                            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                            if (r7 >= 0) goto L5a
                            com.bytedance.keva.Keva r1 = com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZIZ()
                            java.lang.String r0 = "key_pre_download_timestamp"
                            long r0 = r1.getLong(r0, r2)
                            boolean r0 = com.ss.android.ugc.aweme.utils.DateUtils.isSameDay(r0)
                            if (r0 != 0) goto Le
                            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LJFF(r11)
                            goto Le
                        L55:
                            r9 = 0
                            goto L31
                        L58:
                            r11 = 0
                            goto L23
                        L5a:
                            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
                            long r0 = java.lang.System.currentTimeMillis()
                            long r1 = r2.toSeconds(r0)
                            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                            if (r0 <= 0) goto L73
                            com.bytedance.keva.Keva r2 = com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LIZIZ()
                            java.lang.String r1 = ""
                            java.lang.String r0 = "key_static_resource_backup"
                            r2.storeString(r0, r1)
                        L73:
                            r12.label = r5
                            java.lang.Object r0 = r4.LJII(r12)
                            if (r0 != r6) goto Le
                            return r6
                        L7c:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$delayPreDownload$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }
            }
            r0 = 10000(0x2710, double:4.9407E-320)
            com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils.LIZIZ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LJIIIIZZ():void");
    }

    public static List LIZJ(C408930Ftw c408930Ftw) {
        String str;
        if (c408930Ftw == null) {
            return null;
        }
        List<String> listLIZIZ = c408930Ftw.LIZIZ();
        if (listLIZIZ == null || (str = listLIZIZ.get(0)) == null) {
            str = "";
        }
        String queryParameter = Uri.parse(str).getQueryParameter("x-expires");
        if (queryParameter == null || !LJ(Long.valueOf(Long.parseLong(queryParameter)), c408930Ftw.LIZ())) {
            return null;
        }
        return c408930Ftw.LIZIZ();
    }

    public static C976880bQ3 LIZ(boolean z) {
        String str;
        if (!z) {
            str = "key_static_resource";
        } else {
            str = "key_static_resource_backup";
        }
        try {
            Gson gson = GsonHolder.LIZIZ().getGson();
            String string = LIZIZ().getString(str, "");
            if (StringExtKt.isNotNullOrEmpty(string)) {
                return (C976880bQ3) gson.fromJson(string, C976880bQ3.class);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.pre1.activity_resource.GrouponResourcePreloader", "getPreloadResource", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static List LIZLLL(C408940Ftx c408940Ftx) {
        String str;
        C370201Pd c370201Pd;
        List<String> listLIZ;
        if (c408940Ftx == null) {
            return null;
        }
        List<C370201Pd> listLIZIZ = c408940Ftx.LIZIZ();
        if (listLIZIZ == null || (c370201Pd = listLIZIZ.get(0)) == null || (listLIZ = c370201Pd.LIZ()) == null || (str = listLIZ.get(0)) == null) {
            str = "";
        }
        String queryParameter = Uri.parse(str).getQueryParameter("x-expires");
        if (queryParameter == null || !LJ(Long.valueOf(Long.parseLong(queryParameter)), c408940Ftx.LIZ())) {
            return null;
        }
        return c408940Ftx.LIZIZ();
    }

    public static void LJFF(C408950Fty c408950Fty) {
        String str;
        String str2;
        String str3;
        if (c408950Fty != null) {
            GrouponResourcePreloader grouponResourcePreloader = LIZ;
            C408930Ftw c408930FtwLIZ = c408950Fty.LIZ();
            grouponResourcePreloader.getClass();
            List listLIZJ = LIZJ(c408930FtwLIZ);
            if (listLIZJ != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ)) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str3);
                lightenImageRequestBuilderLoad.LJJJJZI = true;
                lightenImageRequestBuilderLoad.LIZIZ();
            }
            List listLIZJ2 = LIZJ(c408950Fty.LIZIZ());
            if (listLIZJ2 != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ2)) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str2);
                lightenImageRequestBuilderLoad2.LJJJJZI = true;
                lightenImageRequestBuilderLoad2.LIZIZ();
            }
            List listLIZLLL = LIZLLL(c408950Fty.LIZLLL());
            if (listLIZLLL != null) {
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<String> listLIZ = ((C370201Pd) it.next()).LIZ();
                    if (listLIZ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                        LIZ.getClass();
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
                        lightenImageRequestBuilderLoad3.LJJJJZI = true;
                        lightenImageRequestBuilderLoad3.LIZIZ();
                    }
                }
            }
        }
    }

    public static final void LJIIIZ(C976880bQ3 c976880bQ3) {
        List listTake;
        String str;
        String str2;
        DataSource<Void> dataSourcePrefetchImageToBitmapCache;
        String str3;
        if (c976880bQ3 == null) {
            return;
        }
        if (!LIZIZ) {
            LIZ.getClass();
            C408950Fty c408950FtyLIZ = c976880bQ3.LIZ();
            if (c408950FtyLIZ != null) {
                List listLIZJ = LIZJ(c408950FtyLIZ.LIZ());
                if (listLIZJ != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ)) != null) {
                    Lighten.load(str3).loadBitmap();
                }
                List listLIZJ2 = LIZJ(c408950FtyLIZ.LIZIZ());
                if (listLIZJ2 != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ2)) != null && (dataSourcePrefetchImageToBitmapCache = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str2, Bitmap.Config.ARGB_8888, null)) != null) {
                    dataSourcePrefetchImageToBitmapCache.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0Qe0
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<Void> dataSource) {
                        }

                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onNewResultImpl(DataSource<Void> dataSource) {
                        }
                    }, UiThreadImmediateExecutorService.getInstance());
                }
                List listLIZLLL = LIZLLL(c408950FtyLIZ.LIZLLL());
                if (listLIZLLL != null && (listTake = CollectionsKt___CollectionsKt.take(listLIZLLL, 10)) != null) {
                    Iterator it = listTake.iterator();
                    while (it.hasNext()) {
                        List<String> listLIZ = ((C370201Pd) it.next()).LIZ();
                        if (listLIZ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".gif", false, 2, (Object) null)) {
                                LIZ.getClass();
                                DataSource<Void> dataSourcePrefetchImageToBitmapCache2 = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str, Bitmap.Config.ARGB_8888, null);
                                if (dataSourcePrefetchImageToBitmapCache2 != null) {
                                    dataSourcePrefetchImageToBitmapCache2.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0Qe0
                                        @Override // com.facebook.datasource.BaseDataSubscriber
                                        public final void onFailureImpl(DataSource<Void> dataSource) {
                                        }

                                        @Override // com.facebook.datasource.BaseDataSubscriber
                                        public final void onNewResultImpl(DataSource<Void> dataSource) {
                                        }
                                    }, UiThreadImmediateExecutorService.getInstance());
                                }
                            } else {
                                LIZ.getClass();
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                                lightenImageRequestBuilderLoad.LJJJJZI = true;
                                lightenImageRequestBuilderLoad.LIZIZ();
                            }
                        }
                    }
                }
            }
            C441201gt.LIZ("activity_res_preload", ProfileManager.VERSION, "");
            return;
        }
        C441201gt.LIZ("activity_res_preload", "0", "homepage_request_end");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreDownloadTomorrowRes$1
            if (r0 == 0) goto L25
            r7 = r10
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreDownloadTomorrowRes$1 r7 = (com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreDownloadTomorrowRes$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 0
            java.lang.String r4 = "key_pre_download_timestamp"
            r6 = 1
            if (r0 == 0) goto L33
            if (r0 != r6) goto L2b
            java.lang.Object r1 = r7.L$0
            goto L6b
        L25:
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreDownloadTomorrowRes$1 r7 = new com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreDownloadTomorrowRes$1
            r7.<init>(r9, r10)
            goto L12
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r2)
            com.bytedance.keva.Keva r2 = LIZIZ()
            r0 = 0
            long r0 = r2.getLong(r4, r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.DateUtils.isSameDay(r0)
            if (r0 == 0) goto L49
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L49:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L9e
            X.0LtI r0 = com.ss.android.ugc.aweme.utils.DateUtils.LIZLLL()     // Catch: java.lang.Throwable -> L9e
            long r0 = r0.LIZ     // Catch: java.lang.Throwable -> L9e
            long r2 = r2.toSeconds(r0)     // Catch: java.lang.Throwable -> L9e
            r7.L$0 = r9     // Catch: java.lang.Throwable -> L9e
            r7.label = r6     // Catch: java.lang.Throwable -> L9e
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L9e
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$fetchResource$2 r0 = new com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$fetchResource$2     // Catch: java.lang.Throwable -> L9e
            r0.<init>(r2, r5)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)     // Catch: java.lang.Throwable -> L9e
            if (r2 != r8) goto L69
            return r8
        L69:
            r1 = r9
            goto L6e
        L6b:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> L9e
        L6e:
            X.09I5 r2 = (X.C09I5) r2     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r0 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(r2)     // Catch: java.lang.Throwable -> L9e
            com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.PreloadDataResponse r0 = (com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.PreloadDataResponse) r0     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L9a
            X.0bQ3 r0 = r0.LJJLIIIJLJLI()     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L9a
            r1.getClass()     // Catch: java.lang.Throwable -> L9e
            LJI(r0, r6)     // Catch: java.lang.Throwable -> L9e
            X.0Fty r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L9a
            LJFF(r0)     // Catch: java.lang.Throwable -> L9e
            com.bytedance.keva.Keva r2 = LIZIZ()     // Catch: java.lang.Throwable -> L9e
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9e
            r2.storeLong(r4, r0)     // Catch: java.lang.Throwable -> L9e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9e
        L9a:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L9e
            goto Lb1
        L9e:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.con.im.pre1.activity_resource.GrouponResourcePreloader"
            java.lang.String r2 = "tryPreDownloadTomorrowRes"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader.LJII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static boolean LJ(Long l, Long l2) {
        if (l == null) {
            return false;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        if (l2 != null) {
            if (seconds >= l2.longValue() || seconds >= l.longValue()) {
                return false;
            }
            return true;
        }
        if (seconds >= l.longValue()) {
            return false;
        }
        return true;
    }

    public static void LJI(C976880bQ3 c976880bQ3, boolean z) {
        String str;
        if (!z) {
            str = "key_static_resource";
        } else {
            str = "key_static_resource_backup";
        }
        try {
            LIZIZ().storeString(str, GsonHolder.LIZIZ().getGson().toJson(c976880bQ3));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.pre1.activity_resource.GrouponResourcePreloader", "storePreloadResource", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
