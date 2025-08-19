package com.bytedance.bdp.app.miniapp.business.smartclient;

import X.C475150IdS;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS50S0500000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PictureUploaderWithCache {
    public final Lazy LIZ;
    public final SimpleLruCache<Integer, C475150IdS> LIZIZ;
    public final Object LIZJ;

    public PictureUploaderWithCache() {
        int iIntValue;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((PictureUploaderWithCache$mMaxCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.bdp.app.miniapp.business.smartclient.PictureUploaderWithCache$mMaxCacheSize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
                int iOptInt = 30;
                if (settings != null) {
                    iOptInt = settings.optInt("max_pic_upload_result_size", 30);
                }
                return Integer.valueOf(iOptInt);
            }
        });
        this.LIZ = lazy;
        if (((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).closeOpt()) {
            iIntValue = ((Number) lazy.getValue()).intValue();
        } else {
            iIntValue = 30;
        }
        this.LIZIZ = new SimpleLruCache<>(iIntValue, false);
        this.LIZJ = new Object();
    }

    public final void LIZIZ(Context context, Bitmap bitmap, BdpHostImageXUploadListener callback, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(params, "params");
        BdpPool.runOnAsyncIfMain(new ALambdaS50S0500000_11(bitmap, (Bitmap) callback, (BdpHostImageXUploadListener) this, (PictureUploaderWithCache) context, (Context) params, (Map<String, ? extends Object>) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.isBlank(r5.LIZ) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r8, int r9, java.lang.String r10, java.util.Map r11, boolean r12) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.LIZJ
            monitor-enter(r4)
            com.bytedance.bdp.appbase.base.utils.SimpleLruCache<java.lang.Integer, X.0IdS> r1 = r7.LIZIZ     // Catch: java.lang.Throwable -> L6d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r5 = r1.get(r0)     // Catch: java.lang.Throwable -> L6d
            X.0IdS r5 = (X.C475150IdS) r5     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = "PictureUploaderWithCache"
            r3 = 1
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = "请求结果回调"
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> L6d
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r6, r2)     // Catch: java.lang.Throwable -> L6d
            if (r5 == 0) goto L39
            r5.LIZIZ = r12     // Catch: java.lang.Throwable -> L6d
            if (r8 != 0) goto L25
            java.lang.String r8 = ""
        L25:
            r5.LIZ = r8     // Catch: java.lang.Throwable -> L6d
            if (r10 != 0) goto L2b
            java.lang.String r10 = ""
        L2b:
            r5.LIZJ = r10     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L6d
            if (r0 != r3) goto L39
            java.lang.String r0 = r5.LIZ     // Catch: java.lang.Throwable -> L6d
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L44
        L39:
            com.bytedance.bdp.appbase.base.utils.SimpleLruCache<java.lang.Integer, X.0IdS> r1 = r7.LIZIZ     // Catch: java.lang.Throwable -> L6d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L6d
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> L6d
            if (r5 == 0) goto L6b
        L44:
            java.util.List<com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L62
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L6d
        L4c:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L62
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L6d
            com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener r2 = (com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener) r2     // Catch: java.lang.Throwable -> L6d
            kotlin.jvm.internal.ALambdaS285S0300000_11 r1 = new kotlin.jvm.internal.ALambdaS285S0300000_11     // Catch: java.lang.Throwable -> L6d
            r0 = 5
            r1.<init>(r2, r5, r11, r0)     // Catch: java.lang.Throwable -> L6d
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r1)     // Catch: java.lang.Throwable -> L6d
            goto L4c
        L62:
            java.util.List<com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L6b
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L6d
            r0.clear()     // Catch: java.lang.Throwable -> L6d
        L6b:
            monitor-exit(r4)
            return
        L6d:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.smartclient.PictureUploaderWithCache.LIZ(java.lang.String, int, java.lang.String, java.util.Map, boolean):void");
    }
}
