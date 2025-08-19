package com.bytedance.bdp.app.miniapp.business.regulus.ability;

import X.C1782820wNx;
import X.C477870Ihq;
import X.InterfaceC475130IdQ;
import android.app.Application;
import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.strategy.StrategyPictureUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PictureService;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class RegulusFeatureManager {
    public static final RegulusFeatureManager LIZ = new RegulusFeatureManager();
    public static final SimpleLruCache<String, C477870Ihq> LIZIZ = new SimpleLruCache<>(100, true);
    public static final SimpleLruCache<String, File> LIZJ = new SimpleLruCache<>(5, false);
    public static final Object LIZLLL = new Object();

    public static String LIZ(String... strArr) {
        return ArraysKt___ArraysKt.joinToString$default(strArr, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static String LIZIZ(String str, String str2, IRegulusApiService.RegulusFeature regulusFeature) {
        int i = C1782820wNx.LIZ[regulusFeature.getDimension().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LIZ(str, str2, regulusFeature.name());
                }
                throw new NoWhenBranchMatchedException();
            }
            return LIZ(str, regulusFeature.name());
        }
        return LIZ(regulusFeature.name());
    }

    public static void LIZLLL(String mpId, String pageUrl, final float f, final InterfaceC475130IdQ callback) {
        final AppbrandSinglePage currentPage;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strLIZ = LIZ(mpId, pageUrl, String.valueOf(f));
        File file = LIZJ.get(strLIZ);
        if (file != null && file.exists()) {
            callback.LIZ(file.getAbsolutePath(), null, true);
            return;
        }
        final MiniAppContext miniAppContext = (MiniAppContext) AppContextManager.getAppContextByAppId(mpId);
        if (miniAppContext == null) {
            callback.LIZ(null, "context is null", false);
            return;
        }
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) miniAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("RegulusFeaturesManagergetSnapshot");
            chainCreate.runOnIO();
            Object obj = LIZLLL;
            chainCreate.lock(obj);
            Chain<N> map = chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.regulus.ability.RegulusFeatureManager$getSnapshot$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj2) {
                    Flow map2 = flow;
                    Intrinsics.checkNotNullParameter(map2, "$this$map");
                    SimpleLruCache<String, File> simpleLruCache = RegulusFeatureManager.LIZJ;
                    File file2 = simpleLruCache.get(strLIZ);
                    if (file2 != null && file2.exists()) {
                        callback.LIZ(file2.getAbsolutePath(), null, true);
                    } else {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        try {
                            PictureService pictureService = (PictureService) miniAppContext.getService(PictureService.class);
                            AppbrandSinglePage appbrandSinglePage = currentPage;
                            float f2 = f;
                            final Ref.ObjectRef<Bitmap> objectRef2 = objectRef;
                            pictureService.getPageSnapshot(appbrandSinglePage, f2, new ValueCallback() { // from class: X.0IdP
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // android.webkit.ValueCallback
                                public final void onReceiveValue(Object obj3) {
                                    objectRef2.element = obj3;
                                    countDownLatch.countDown();
                                }
                            });
                            countDownLatch.await(5L, TimeUnit.SECONDS);
                            StrategyPictureUtil strategyPictureUtil = StrategyPictureUtil.INSTANCE;
                            Application applicationContext = miniAppContext.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
                            File pic$default = StrategyPictureUtil.formatPic$default(strategyPictureUtil, applicationContext, objectRef.element, true, null, 0L, 24, null);
                            if (pic$default == null) {
                                callback.LIZ(null, "snapshot file is null", false);
                            } else {
                                simpleLruCache.put(strLIZ, pic$default);
                                callback.LIZ(pic$default.getAbsolutePath(), null, true);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$getSnapshot$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            countDownLatch.countDown();
                            InterfaceC475130IdQ<String> interfaceC475130IdQ = callback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("snapshot failed: ");
                            sb.append(th.getMessage());
                            interfaceC475130IdQ.LIZ(null, StringBuilderCache.release(sb), false);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("snapshot failed: ");
                            sb2.append(th);
                            BdpLogger.e("RegulusFeaturesManager", StringBuilderCache.release(sb2));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            map.unlock(obj);
            map.start();
            return;
        }
        callback.LIZ(null, "page is null", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0053, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ed -> B:41:0x00f4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r14, java.lang.String r15, java.util.List<? extends com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService.RegulusFeature> r16, kotlin.coroutines.Continuation<? super org.json.JSONObject> r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.regulus.ability.RegulusFeatureManager.LIZJ(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
