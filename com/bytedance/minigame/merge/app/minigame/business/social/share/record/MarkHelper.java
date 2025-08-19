package com.bytedance.minigame.merge.app.minigame.business.social.share.record;

import X.C0J9U;
import X.C1793150wec;
import X.C485420Iu1;
import X.C490490J5g;
import X.C496360JRv;
import X.InterfaceC1793160wed;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnGameRecordStateChangeApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.SoftReference;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MarkHelper extends ContextService<BdpAppContext> {
    public volatile SoftReference<Bitmap> mBitmapRef;
    public MarkEntity mCfg;

    public interface MarkCallback {
        void onFinished(Bitmap bitmap);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean isMarkOpen() {
        return buildConfig().isOpen;
    }

    /* renamed from: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ MarkCallback val$callback;
        public final /* synthetic */ Context val$ctx;
        public final /* synthetic */ MarkEntity val$entity;

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect(0, 0, (int) C496360JRv.LIZIZ(this.val$entity.width), (int) C496360JRv.LIZIZ(this.val$entity.height));
            C1793150wec.LIZ(this.val$ctx, rect, new InterfaceC1793160wed() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper.1.1
                @Override // X.InterfaceC1793160wed
                public void onFailed() {
                    callOnWorkThread(null);
                }

                @Override // X.InterfaceC1793160wed
                public void onSucceed(Bitmap bitmap) {
                    callOnWorkThread(bitmap);
                }

                private void callOnWorkThread(final Bitmap bitmap) {
                    C0J9U.LIZIZ(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper.1.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            MarkHelper.this.buildMarkBitmap(anonymousClass1.val$ctx, bitmap, anonymousClass1.val$entity, anonymousClass1.val$callback);
                        }
                    });
                }
            }, this.val$entity.imgUrl);
        }

        public AnonymousClass1(Context context, MarkEntity markEntity, MarkCallback markCallback) {
            this.val$ctx = context;
            this.val$entity = markEntity;
            this.val$callback = markCallback;
        }
    }

    private synchronized MarkEntity buildConfig() {
        MarkEntity markEntity = this.mCfg;
        if (markEntity != null) {
            return markEntity;
        }
        final Application applicationContext = getAppContext().getApplicationContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_RECORD_MARK);
        if (jSONObjectLIZLLL != null && jSONObjectLIZLLL.has("is_open")) {
            AppBrandLogger.d("MarkHelper", String.valueOf(jSONObjectLIZLLL));
            final MarkEntity markEntity2 = new MarkEntity(jSONObjectLIZLLL, applicationContext);
            if (markEntity2.isOpen) {
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        C1793150wec.LIZ(applicationContext, null, null, markEntity2.imgUrl);
                    }
                }, true);
            }
            this.mCfg = markEntity2;
            return markEntity2;
        }
        AppBrandLogger.d("MarkHelper", "error settings");
        return new MarkEntity(applicationContext);
    }

    public void sendMarkSize() {
        JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        MarkEntity markEntityBuildConfig = buildConfig();
        if (orNull != null && markEntityBuildConfig != null && markEntityBuildConfig.isOpen) {
            IApiRuntimeBase jSCoreApiRuntime = orNull.jsBridge.getJSCoreApiRuntime();
            IApiRuntime apiRuntime = ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
            if (jSCoreApiRuntime != null) {
                OnGameRecordStateChangeApiInvokeParamBuilder onGameRecordStateChangeApiInvokeParamBuilderCreate = OnGameRecordStateChangeApiInvokeParamBuilder.create();
                onGameRecordStateChangeApiInvokeParamBuilderCreate.state("_mark");
                onGameRecordStateChangeApiInvokeParamBuilderCreate.width(Float.valueOf(markEntityBuildConfig.width));
                onGameRecordStateChangeApiInvokeParamBuilderCreate.height(Float.valueOf(markEntityBuildConfig.height));
                jSCoreApiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(apiRuntime, "onGameRecordStateChange", onGameRecordStateChangeApiInvokeParamBuilderCreate.build()).build());
            }
        }
    }

    public MarkHelper(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public static final class MarkEntity {
        public Context ctx;
        public float height;
        public String imgUrl;
        public boolean isOpen;
        public float left;
        public RectF rect;
        public float top;
        public int txtColor;
        public float txtLeft;
        public int txtLen;
        public float txtSize;
        public float txtTop;
        public float width;

        public MarkEntity(Context context) {
            this.ctx = context;
            this.imgUrl = "";
            this.rect = buildRect(0.0f, 0.0f);
        }

        public RectF buildRect(float f, float f2) {
            RectF rectF = new RectF(C496360JRv.LIZIZ(f), C496360JRv.LIZIZ(f2), C496360JRv.LIZIZ(f + this.width), C496360JRv.LIZIZ(f2 + this.height));
            this.rect = rectF;
            return rectF;
        }

        public MarkEntity(JSONObject jSONObject, Context context) {
            this.ctx = context;
            this.isOpen = 1 == jSONObject.optInt("is_open", 0);
            String strOptString = jSONObject.optString("img_url", "");
            this.imgUrl = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.isOpen = false;
            }
            this.top = (float) jSONObject.optDouble("top", 0.0d);
            this.left = (float) jSONObject.optDouble("left", 0.0d);
            this.width = (float) jSONObject.optDouble("width", 0.0d);
            this.height = (float) jSONObject.optDouble("height", 0.0d);
            this.rect = buildRect(this.left, this.top);
            try {
                this.txtColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jSONObject.optString("txt_color", "#FF000000"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar18", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                this.txtColor = ViewCompat.MEASURED_STATE_MASK;
            }
            this.txtSize = (float) jSONObject.optDouble("txt_size", 0.0d);
            this.txtLen = jSONObject.optInt("txt_len", 0);
            this.txtTop = (float) jSONObject.optDouble("txt_top", 0.0d);
            this.txtLeft = (float) jSONObject.optDouble("txt_left", 0.0d);
        }
    }

    public void fetchMarkBitmap(MarkCallback markCallback) {
        Bitmap bitmap;
        Application applicationContext = getAppContext().getApplicationContext();
        MarkEntity markEntityBuildConfig = buildConfig();
        if (!markEntityBuildConfig.isOpen) {
            markCallback.onFinished(null);
            return;
        }
        SoftReference<Bitmap> softReference = this.mBitmapRef;
        if (softReference != null && (bitmap = softReference.get()) != null) {
            markCallback.onFinished(bitmap);
        } else {
            C0J9U.LIZLLL(new AnonymousClass1(applicationContext, markEntityBuildConfig, markCallback), true);
        }
    }

    public RectF getMarkRect(PointF pointF) {
        RectF rectF;
        if (pointF == null) {
            rectF = new RectF(buildConfig().rect);
        } else {
            rectF = new RectF(buildConfig().buildRect(pointF.x, pointF.y));
        }
        int[] iArrLIZIZ = C490490J5g.LIZIZ(getAppContext());
        float f = rectF.left;
        int i = iArrLIZIZ[0];
        float f2 = rectF.top;
        int i2 = iArrLIZIZ[1];
        rectF.set(f / i, f2 / i2, rectF.right / i, rectF.bottom / i2);
        return rectF;
    }

    public void buildMarkBitmap(Context context, Bitmap bitmap, MarkEntity markEntity, MarkCallback markCallback) {
        if (bitmap == null) {
            markCallback.onFinished(null);
            return;
        }
        try {
            String appName = getAppContext().getAppInfo().getAppName();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i <= markEntity.txtLen; i++) {
                sb.append(context.getString(R.string.__res_0x7f115887));
            }
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCopy = bitmap.copy(config, true);
            Canvas canvas = new Canvas(bitmapCopy);
            Paint paint = new Paint(1);
            paint.setDither(true);
            paint.setFilterBitmap(true);
            paint.setColor(markEntity.txtColor);
            paint.setTextAlign(Paint.Align.LEFT);
            paint.setTextSize((int) C496360JRv.LIZIZ(markEntity.txtSize));
            int iMeasureText = (int) paint.measureText(sb.toString());
            if (((int) paint.measureText(appName)) > iMeasureText) {
                String strRelease = appName;
                for (int length = appName.length() - 1; length >= 0; length--) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(appName.substring(0, length));
                    sb2.append("…");
                    strRelease = StringBuilderCache.release(sb2);
                    if (((int) paint.measureText(strRelease)) <= iMeasureText) {
                        break;
                    }
                }
                appName = strRelease;
            }
            int iLIZIZ = (int) C496360JRv.LIZIZ(markEntity.txtLeft);
            int iLIZIZ2 = (int) C496360JRv.LIZIZ(markEntity.txtTop);
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i2 = fontMetricsInt.bottom;
            float f = (((i2 - fontMetricsInt.top) / 2) - i2) + iLIZIZ2;
            canvas.drawText(appName, iLIZIZ, f, paint);
            AppBrandLogger.d("MarkHelper", "buildMarkBitmap text x=", Integer.valueOf(iLIZIZ), ", y=", Integer.valueOf(iLIZIZ2), "base:", Float.valueOf(f), ", h:", Integer.valueOf(bitmapCopy.getHeight()));
            markCallback.onFinished(bitmapCopy);
            this.mBitmapRef = new SoftReference<>(bitmapCopy);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar15", "bumarbit", "java/lang/Throwable", ProfileManager.VERSION);
                markCallback.onFinished(null);
                if (bitmap.isRecycled()) {
                }
            } finally {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }
}
