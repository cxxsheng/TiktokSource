package kotlin.jvm.internal;

import X.C0JW0;
import X.C475150IdS;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.smartclient.PictureUploaderWithCache;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyPictureUtil;
import com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView;
import com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class ALambdaS50S0500000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0500000_11 aLambdaS50S0500000_11) {
        Activity activity = (Activity) ((WeakReference) aLambdaS50S0500000_11.l3).get();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            BdpFloatingView bdpFloatingView = (BdpFloatingView) aLambdaS50S0500000_11.l2;
            final FloatingViewManager floatingViewManager = (FloatingViewManager) aLambdaS50S0500000_11.l4;
            final AtomicBoolean atomicBoolean = (AtomicBoolean) aLambdaS50S0500000_11.l1;
            final FloatingViewManager.ShowFloatingViewCallback showFloatingViewCallback = (FloatingViewManager.ShowFloatingViewCallback) aLambdaS50S0500000_11.l0;
            bdpFloatingView.LJII = new C0JW0() { // from class: X.0JVw
                @Override // X.C0JW0
                public final void LIZ(BdpFloatingView floatingView) {
                    FloatingViewManager.ShowFloatingViewCallback showFloatingViewCallback2;
                    Intrinsics.checkNotNullParameter(floatingView, "floatingView");
                    floatingViewManager.LIZ.remove(floatingView.LIZ());
                    if (atomicBoolean.compareAndSet(false, true) && (showFloatingViewCallback2 = showFloatingViewCallback) != null) {
                        showFloatingViewCallback2.onFailed("hide");
                    }
                }

                @Override // X.C0JW0
                public final void LIZIZ(BdpFloatingView floatingView) {
                    FloatingViewManager.ShowFloatingViewCallback showFloatingViewCallback2;
                    Intrinsics.checkNotNullParameter(floatingView, "floatingView");
                    ConcurrentHashMap<String, WeakReference<BdpFloatingView>> concurrentHashMap = floatingViewManager.LIZ;
                    String strLIZ = floatingView.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "floatingView.newHashCode()");
                    concurrentHashMap.put(strLIZ, new WeakReference<>(floatingView));
                    if (atomicBoolean.compareAndSet(false, true) && (showFloatingViewCallback2 = showFloatingViewCallback) != null) {
                        showFloatingViewCallback2.onSucceed();
                    }
                }
            };
            QmiHandler.removeCallbacksAndMessages2(bdpFloatingView.LJIIIIZZ, null);
            bdpFloatingView.LJIIIIZZ.sendEmptyMessage(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0500000_11 aLambdaS50S0500000_11) {
        Bitmap bitmap = (Bitmap) aLambdaS50S0500000_11.l0;
        if (bitmap == null) {
            BdpLogger.i("PictureUploaderWithCache", "图片上传失败，bitmap 为空");
            BdpHostImageXUploadListener.DefaultImpls.onResult$default((BdpHostImageXUploadListener) aLambdaS50S0500000_11.l1, false, null, "图片上传失败，bitmap 为空", null, 8, null);
        } else {
            final int iHashCode = bitmap.hashCode();
            PictureUploaderWithCache pictureUploaderWithCache = (PictureUploaderWithCache) aLambdaS50S0500000_11.l4;
            Object obj = pictureUploaderWithCache.LIZJ;
            BdpHostImageXUploadListener bdpHostImageXUploadListener = (BdpHostImageXUploadListener) aLambdaS50S0500000_11.l1;
            Map<String, ? extends Object> map = (Map) aLambdaS50S0500000_11.l3;
            synchronized (obj) {
                C475150IdS c475150IdS = pictureUploaderWithCache.LIZIZ.get(Integer.valueOf(iHashCode));
                if (c475150IdS == null) {
                    c475150IdS = new C475150IdS();
                    pictureUploaderWithCache.LIZIZ.put(Integer.valueOf(iHashCode), c475150IdS);
                } else if (!StringsKt__StringsKt.isBlank(c475150IdS.LIZ)) {
                    BdpLogger.i("PictureUploaderWithCache", "有缓存，直接回调结果并返回方法");
                    bdpHostImageXUploadListener.onResult(c475150IdS.LIZIZ, c475150IdS.LIZ, c475150IdS.LIZJ, map);
                }
                if (!c475150IdS.LIZLLL.isEmpty()) {
                    BdpLogger.i("PictureUploaderWithCache", "无缓存，增加进监听队列");
                    ((ArrayList) c475150IdS.LIZLLL).add(bdpHostImageXUploadListener);
                } else {
                    ((ArrayList) c475150IdS.LIZLLL).add(bdpHostImageXUploadListener);
                    BdpLogger.i("PictureUploaderWithCache", "无缓存，调用图片上传");
                    final File pic$default = StrategyPictureUtil.formatPic$default(StrategyPictureUtil.INSTANCE, (Context) aLambdaS50S0500000_11.l2, (Bitmap) aLambdaS50S0500000_11.l0, true, null, 0L, 24, null);
                    if (pic$default != null && pic$default.exists()) {
                        final PictureUploaderWithCache pictureUploaderWithCache2 = (PictureUploaderWithCache) aLambdaS50S0500000_11.l4;
                        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).uploadImageByImageX((Map) aLambdaS50S0500000_11.l3, pic$default, new BdpHostImageXUploadListener() { // from class: X.0IdR
                            @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                            public final void onResult(boolean z, String str, String str2, Map<String, ? extends Object> map2) {
                                pictureUploaderWithCache2.LIZ(str, iHashCode, str2, map2, z);
                                try {
                                    if (pic$default.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pic$default);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sma12.PictureUploaderWithCache$uploadImageWithCache$1$proxyCallback$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e("PictureUploaderWithCache", e);
                                }
                            }
                        });
                    } else {
                        ((PictureUploaderWithCache) aLambdaS50S0500000_11.l4).LIZ("", iHashCode, "截图文件为空或不存在", (Map) aLambdaS50S0500000_11.l3, false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0500000_11(WeakReference weakReference, WeakReference<Activity> weakReference2, BdpFloatingView bdpFloatingView, FloatingViewManager floatingViewManager, AtomicBoolean atomicBoolean, FloatingViewManager.ShowFloatingViewCallback showFloatingViewCallback) {
        super(0);
        this.$t = showFloatingViewCallback;
        this.l3 = weakReference;
        this.l2 = weakReference2;
        this.l4 = bdpFloatingView;
        this.l1 = floatingViewManager;
        this.l0 = atomicBoolean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0500000_11(Bitmap bitmap, Bitmap bitmap2, BdpHostImageXUploadListener bdpHostImageXUploadListener, PictureUploaderWithCache pictureUploaderWithCache, Context context, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l0 = bitmap;
        this.l1 = bitmap2;
        this.l4 = bdpHostImageXUploadListener;
        this.l2 = pictureUploaderWithCache;
        this.l3 = context;
    }
}
