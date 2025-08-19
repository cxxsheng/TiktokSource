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
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.SoftReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MarkArrowHelper {
    public final BdpAppContext appContext;
    public MarkArrowEntity mEntity = buildConfig();
    public SoftReference<Bitmap> mMarkBitMap;
    public RectF mMarkRectF;

    public interface MarkCallback {
        void onFinished(Bitmap bitmap, RectF rectF);
    }

    public boolean isMarkOpen() {
        return buildConfig().isOpen;
    }

    /* renamed from: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ MarkCallback val$callback;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ MarkArrowEntity val$entity;

        @Override // java.lang.Runnable
        public void run() {
            MarkArrowEntity markArrowEntity = this.val$entity;
            Rect rect = new Rect(0, 0, (int) markArrowEntity.imageWidth, (int) markArrowEntity.imageHeight);
            C1793150wec.LIZ(this.val$context, rect, new InterfaceC1793160wed() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper.1.1
                @Override // X.InterfaceC1793160wed
                public void onFailed() {
                    callOnWorkThread(null);
                }

                @Override // X.InterfaceC1793160wed
                public void onSucceed(Bitmap bitmap) {
                    callOnWorkThread(bitmap);
                }

                private void callOnWorkThread(final Bitmap bitmap) {
                    C0J9U.LIZIZ(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper.1.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            MarkArrowHelper.this.buildMarkBitMap(anonymousClass1.val$context, anonymousClass1.val$entity, bitmap, anonymousClass1.val$callback);
                        }
                    });
                }
            }, this.val$entity.imgUrl);
        }

        public AnonymousClass1(MarkArrowEntity markArrowEntity, Context context, MarkCallback markCallback) {
            this.val$entity = markArrowEntity;
            this.val$context = context;
            this.val$callback = markCallback;
        }
    }

    public boolean isOpenGlobalArrowMark() {
        JSONArray whiteListJsonArray = ((ApiPermissionManager) this.appContext.getService(ApiPermissionManager.class)).getWhiteListJsonArray();
        for (int i = 0; i < whiteListJsonArray.length(); i++) {
            if (TextUtils.equals(whiteListJsonArray.optString(i), "__gameArrowMark")) {
                return true;
            }
        }
        return false;
    }

    private MarkArrowEntity buildConfig() {
        MarkArrowEntity markArrowEntity = this.mEntity;
        if (markArrowEntity != null) {
            return markArrowEntity;
        }
        if (this.appContext.getAppInfo().isLandScape()) {
            AppBrandLogger.d("MarArrowHelper", "game is landscape");
            return new MarkArrowEntity();
        }
        final Application hostApplication = HostAppInfoUtil.getHostApplication();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_RECORD_MARK_MORE);
        if (jSONObjectLIZLLL != null && jSONObjectLIZLLL.has("is_open")) {
            AppBrandLogger.d("MarArrowHelper", String.valueOf(jSONObjectLIZLLL));
            final MarkArrowEntity markArrowEntity2 = new MarkArrowEntity(jSONObjectLIZLLL);
            if (markArrowEntity2.isOpen) {
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        C1793150wec.LIZ(hostApplication, null, null, markArrowEntity2.imgUrl);
                    }
                }, true);
            }
            this.mEntity = markArrowEntity2;
            return markArrowEntity2;
        }
        AppBrandLogger.d("MarArrowHelper", "error settings");
        return new MarkArrowEntity();
    }

    public String getMarkConfigForMp() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (buildConfig() != null) {
                jSONObject.put("type", "arrow_mark");
                jSONObject.put("is_open", this.mEntity.isOpen);
                jSONObject.put("img_url", this.mEntity.imgUrl);
                jSONObject.put("text", this.mEntity.text);
                jSONObject.put("location", this.mEntity.textLocation);
            } else {
                jSONObject.put("type", "unknown");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar13", "gmarconfomp", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("MarArrowHelper", e.getMessage());
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public class MarkArrowEntity {
        public float imageBottom;
        public float imageCenterLeft;
        public float imageHeight;
        public float imageWidth;
        public String imgUrl;
        public boolean isOpen;
        public String text;
        public int textColor;
        public String textLocation;
        public float textSize;
        public float textTop;

        public MarkArrowEntity() {
            this.imgUrl = "";
            this.text = "";
            this.textLocation = "default";
        }

        private boolean parseConfigJson(JSONObject jSONObject) {
            try {
                this.imgUrl = jSONObject.optString("img_url", "");
                HostAppInfoUtil.getHostApplication();
                this.imageWidth = C496360JRv.LIZIZ((float) jSONObject.optDouble("img_width", 0.0d));
                this.imageHeight = C496360JRv.LIZIZ((float) jSONObject.optDouble("img_height", 0.0d));
                this.imageCenterLeft = C496360JRv.LIZIZ((float) jSONObject.optDouble("img_center_left", 0.0d));
                this.imageBottom = C496360JRv.LIZIZ((float) jSONObject.optDouble("img_bottom", 0.0d));
                this.text = jSONObject.optString("text", "");
                this.textTop = C496360JRv.LIZIZ((float) jSONObject.optDouble("text_top", 0.0d));
                try {
                    this.textColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jSONObject.optString("text_color", "#FFFFFF"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar2", "paconj", "java/lang/Throwable", ProfileManager.VERSION);
                    this.textColor = -1;
                }
                this.textSize = (float) jSONObject.optDouble("text_size", 0.0d);
                String strOptString = jSONObject.optString("text_location");
                this.textLocation = strOptString;
                if (!TextUtils.equals(strOptString, "top") && !TextUtils.equals(this.textLocation, "center")) {
                    this.textLocation = "default";
                }
                if (!TextUtils.isEmpty(this.imgUrl)) {
                    if (!TextUtils.isEmpty(this.text)) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar2", "paconj", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }

        public MarkArrowEntity(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            try {
                this.isOpen = 1 == jSONObject.optInt("is_open", 0);
                if (MarkArrowHelper.this.isOpenGlobalArrowMark() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("global")) != null && parseConfigJson(jSONObjectOptJSONObject)) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("default");
                if (jSONObjectOptJSONObject2 != null && parseConfigJson(jSONObjectOptJSONObject2)) {
                    return;
                }
                this.isOpen = false;
                this.imgUrl = "";
                this.text = "";
                this.textLocation = "default";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar2", "<i", "java/lang/Exception", ProfileManager.VERSION);
                this.isOpen = false;
                this.imgUrl = "";
                this.text = "";
                this.textLocation = "default";
            }
        }
    }

    public MarkArrowHelper(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    public void fetchMarkBitMap(MarkCallback markCallback) {
        Bitmap bitmap;
        RectF rectF;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        MarkArrowEntity markArrowEntityBuildConfig = buildConfig();
        if (!markArrowEntityBuildConfig.isOpen) {
            markCallback.onFinished(null, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        SoftReference<Bitmap> softReference = this.mMarkBitMap;
        if (softReference != null && (bitmap = softReference.get()) != null && (rectF = this.mMarkRectF) != null) {
            markCallback.onFinished(bitmap, rectF);
        } else {
            C0J9U.LIZLLL(new AnonymousClass1(markArrowEntityBuildConfig, hostApplication, markCallback), true);
        }
    }

    private RectF buildMarkRectF(RectF rectF, RectF rectF2) {
        return new RectF(Math.min(rectF2.left, rectF.left), Math.min(rectF2.top, rectF.top), Math.max(rectF2.right, rectF.right), Math.max(rectF2.bottom, rectF.bottom));
    }

    public void buildMarkBitMap(Context context, MarkArrowEntity markArrowEntity, Bitmap bitmap, MarkCallback markCallback) {
        RectF rectF;
        SoftReference<Bitmap> softReference = this.mMarkBitMap;
        if (softReference != null && softReference.get() != null && this.mMarkRectF != null) {
            markCallback.onFinished(this.mMarkBitMap.get(), this.mMarkRectF);
            return;
        }
        if (markArrowEntity != null && bitmap != null) {
            try {
                float f = markArrowEntity.imageCenterLeft - (markArrowEntity.imageWidth / 2.0f);
                float f2 = markArrowEntity.imageBottom;
                RectF rectF2 = new RectF(f, f2 - markArrowEntity.imageHeight, f, f2);
                float fLIZIZ = C496360JRv.LIZIZ(16.0f);
                float fLIZIZ2 = C496360JRv.LIZIZ(8.0f);
                int[] iArrLIZIZ = C490490J5g.LIZIZ(this.appContext);
                String strSubstring = markArrowEntity.text;
                if (strSubstring.length() > 8) {
                    strSubstring = strSubstring.substring(0, 8);
                }
                Paint paint = new Paint(1);
                paint.setDither(true);
                paint.setFilterBitmap(true);
                paint.setColor(markArrowEntity.textColor);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(C496360JRv.LIZIZ(markArrowEntity.textSize));
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                float f3 = fontMetricsInt.bottom - fontMetricsInt.top;
                float fMeasureText = paint.measureText(strSubstring);
                if (TextUtils.equals(markArrowEntity.textLocation, "default")) {
                    float fLIZIZ3 = C496360JRv.LIZIZ(10.0f);
                    float f4 = markArrowEntity.imageCenterLeft;
                    float f5 = fMeasureText / 2.0f;
                    float f6 = rectF2.top - fLIZIZ3;
                    rectF = new RectF((f4 - fLIZIZ) - f5, (f6 - f3) - (fLIZIZ2 * 2.0f), f4 + fLIZIZ + f5, f6);
                } else {
                    float f7 = iArrLIZIZ[0];
                    float f8 = fMeasureText / 2.0f;
                    float f9 = markArrowEntity.textTop;
                    rectF = new RectF((f7 - fLIZIZ) - f8, f9, f7 + fLIZIZ + f8, f9 + f3 + (fLIZIZ2 * 2.0f));
                }
                NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) ResUtils.getDrawable(R.drawable.__res_0x7f0847e2);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) rectF.width(), (int) rectF.height(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                ninePatchDrawable.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
                ninePatchDrawable.draw(canvas);
                canvas.drawText(strSubstring, rectF.width() / 2.0f, ((rectF.height() / 2.0f) - (f3 / 2.0f)) - fontMetricsInt.top, paint);
                RectF rectFBuildMarkRectF = buildMarkRectF(rectF, rectF2);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) rectFBuildMarkRectF.width(), (int) rectFBuildMarkRectF.height(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, rectF.left - rectFBuildMarkRectF.left, rectF.top - rectFBuildMarkRectF.top, (Paint) null);
                canvas2.drawBitmap(bitmap, rectF2.left - rectFBuildMarkRectF.left, rectF2.top - rectFBuildMarkRectF.top, (Paint) null);
                this.mMarkBitMap = new SoftReference<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                RectF rectF3 = new RectF(rectFBuildMarkRectF.left, rectFBuildMarkRectF.top, rectFBuildMarkRectF.right, rectFBuildMarkRectF.bottom);
                this.mMarkRectF = rectF3;
                markCallback.onFinished(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, rectF3);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.mar13", "bumarbit2ma", "java/lang/Exception", ProfileManager.VERSION);
                markCallback.onFinished(null, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
                return;
            }
        }
        markCallback.onFinished(null, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
    }
}
