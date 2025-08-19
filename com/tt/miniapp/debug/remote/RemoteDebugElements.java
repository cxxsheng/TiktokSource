package com.tt.miniapp.debug.remote;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RemoteDebugElements extends View {
    public Rect borderBox;
    public Color borderColor;
    public Rect contentBox;
    public Color contentColor;
    public boolean isShowingHighLight;
    public Rect marginBox;
    public Color marginColor;
    public Rect paddingBox;
    public Color paddingColor;
    public Paint paint;

    public boolean com_tt_miniapp_debug_remote_RemoteDebugElements__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_debug_remote_RemoteDebugElements_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class Color {
        public final int alpha;
        public final int blue;
        public final int green;
        public final int red;

        public final int getAlpha() {
            return this.alpha;
        }

        public final int getBlue() {
            return this.blue;
        }

        public final int getGreen() {
            return this.green;
        }

        public final int getRed() {
            return this.red;
        }

        public Color(int i, int i2, int i3, int i4) {
            this.red = i;
            this.green = i2;
            this.blue = i3;
            this.alpha = i4;
        }
    }

    public static final class Rect {
        public final float bottom;
        public final float left;
        public final float right;
        public final float top;

        public final float getBottom() {
            return this.bottom;
        }

        public final float getLeft() {
            return this.left;
        }

        public final float getRight() {
            return this.right;
        }

        public final float getTop() {
            return this.top;
        }

        public Rect(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }
    }

    public final void hideHighlight() {
        this.isShowingHighLight = false;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteDebugElements(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.paint = paint;
    }

    private final Color parseColorFromJson(JSONObject jSONObject) {
        return new Color(jSONObject.optInt("r", 0), jSONObject.optInt("g", 0), jSONObject.optInt("b", 0), (int) (jSONObject.optDouble("a", 0.0d) * 255));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.isShowingHighLight) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        Paint paint = this.paint;
        Color color = this.marginColor;
        Rect rect = null;
        if (color == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginColor");
            color = null;
        }
        int alpha = color.getAlpha();
        Color color2 = this.marginColor;
        if (color2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginColor");
            color2 = null;
        }
        int red = color2.getRed();
        Color color3 = this.marginColor;
        if (color3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginColor");
            color3 = null;
        }
        int green = color3.getGreen();
        Color color4 = this.marginColor;
        if (color4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginColor");
            color4 = null;
        }
        paint.setARGB(alpha, red, green, color4.getBlue());
        Rect rect2 = this.marginBox;
        if (rect2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginBox");
            rect2 = null;
        }
        float left = rect2.getLeft();
        Rect rect3 = this.marginBox;
        if (rect3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginBox");
            rect3 = null;
        }
        float top = rect3.getTop();
        Rect rect4 = this.marginBox;
        if (rect4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginBox");
            rect4 = null;
        }
        float right = rect4.getRight();
        Rect rect5 = this.marginBox;
        if (rect5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marginBox");
            rect5 = null;
        }
        canvas.drawRect(left, top, right, rect5.getBottom(), this.paint);
        Paint paint2 = this.paint;
        Color color5 = this.borderColor;
        if (color5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderColor");
            color5 = null;
        }
        int alpha2 = color5.getAlpha();
        Color color6 = this.borderColor;
        if (color6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderColor");
            color6 = null;
        }
        int red2 = color6.getRed();
        Color color7 = this.borderColor;
        if (color7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderColor");
            color7 = null;
        }
        int green2 = color7.getGreen();
        Color color8 = this.borderColor;
        if (color8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderColor");
            color8 = null;
        }
        paint2.setARGB(alpha2, red2, green2, color8.getBlue());
        Rect rect6 = this.borderBox;
        if (rect6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderBox");
            rect6 = null;
        }
        float left2 = rect6.getLeft();
        Rect rect7 = this.borderBox;
        if (rect7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderBox");
            rect7 = null;
        }
        float top2 = rect7.getTop();
        Rect rect8 = this.borderBox;
        if (rect8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderBox");
            rect8 = null;
        }
        float right2 = rect8.getRight();
        Rect rect9 = this.borderBox;
        if (rect9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderBox");
            rect9 = null;
        }
        canvas.drawRect(left2, top2, right2, rect9.getBottom(), this.paint);
        Paint paint3 = this.paint;
        Color color9 = this.paddingColor;
        if (color9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingColor");
            color9 = null;
        }
        int alpha3 = color9.getAlpha();
        Color color10 = this.paddingColor;
        if (color10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingColor");
            color10 = null;
        }
        int red3 = color10.getRed();
        Color color11 = this.paddingColor;
        if (color11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingColor");
            color11 = null;
        }
        int green3 = color11.getGreen();
        Color color12 = this.paddingColor;
        if (color12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingColor");
            color12 = null;
        }
        paint3.setARGB(alpha3, red3, green3, color12.getBlue());
        Rect rect10 = this.paddingBox;
        if (rect10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingBox");
            rect10 = null;
        }
        float left3 = rect10.getLeft();
        Rect rect11 = this.paddingBox;
        if (rect11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingBox");
            rect11 = null;
        }
        float top3 = rect11.getTop();
        Rect rect12 = this.paddingBox;
        if (rect12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingBox");
            rect12 = null;
        }
        float right3 = rect12.getRight();
        Rect rect13 = this.paddingBox;
        if (rect13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paddingBox");
            rect13 = null;
        }
        canvas.drawRect(left3, top3, right3, rect13.getBottom(), this.paint);
        Paint paint4 = this.paint;
        Color color13 = this.contentColor;
        if (color13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentColor");
            color13 = null;
        }
        int alpha4 = color13.getAlpha();
        Color color14 = this.contentColor;
        if (color14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentColor");
            color14 = null;
        }
        int red4 = color14.getRed();
        Color color15 = this.contentColor;
        if (color15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentColor");
            color15 = null;
        }
        int green4 = color15.getGreen();
        Color color16 = this.contentColor;
        if (color16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentColor");
            color16 = null;
        }
        paint4.setARGB(alpha4, red4, green4, color16.getBlue());
        Rect rect14 = this.contentBox;
        if (rect14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentBox");
            rect14 = null;
        }
        float left4 = rect14.getLeft();
        Rect rect15 = this.contentBox;
        if (rect15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentBox");
            rect15 = null;
        }
        float top4 = rect15.getTop();
        Rect rect16 = this.contentBox;
        if (rect16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentBox");
            rect16 = null;
        }
        float right4 = rect16.getRight();
        Rect rect17 = this.contentBox;
        if (rect17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentBox");
        } else {
            rect = rect17;
        }
        canvas.drawRect(left4, top4, right4, rect.getBottom(), this.paint);
        canvas.restoreToCount(iSaveLayer);
    }

    public static boolean com_tt_miniapp_debug_remote_RemoteDebugElements_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RemoteDebugElements remoteDebugElements, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(remoteDebugElements.com_tt_miniapp_debug_remote_RemoteDebugElements__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, remoteDebugElements);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugElements", "com_tt_miniapp_debug_remote_RemoteDebugElements_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final Rect parseRectFromJSON(Context context, JSONArray jSONArray) {
        return new Rect(NativeDimenUtil.convertRxToPx(jSONArray.optDouble(0, 0.0d)), NativeDimenUtil.convertRxToPx(jSONArray.optDouble(1, 0.0d)), NativeDimenUtil.convertRxToPx(jSONArray.optDouble(4, 0.0d)), NativeDimenUtil.convertRxToPx(jSONArray.optDouble(5, 0.0d)));
    }

    public final void highlightNode(JSONObject highlightNodeInfo, JSONObject boxModelInfo) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONArray jSONArrayOptJSONArray4;
        Intrinsics.checkNotNullParameter(highlightNodeInfo, "highlightNodeInfo");
        Intrinsics.checkNotNullParameter(boxModelInfo, "boxModelInfo");
        JSONObject jSONObjectOptJSONObject2 = highlightNodeInfo.optJSONObject("highlightConfig");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("contentColor")) == null || (jSONArrayOptJSONArray = boxModelInfo.optJSONArray(MiPushMessage.KEY_CONTENT)) == null) {
            return;
        }
        this.contentColor = parseColorFromJson(jSONObjectOptJSONObject);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.contentBox = parseRectFromJSON(context, jSONArrayOptJSONArray);
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("paddingColor");
        if (jSONObjectOptJSONObject3 == null || (jSONArrayOptJSONArray2 = boxModelInfo.optJSONArray("padding")) == null) {
            return;
        }
        this.paddingColor = parseColorFromJson(jSONObjectOptJSONObject3);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.paddingBox = parseRectFromJSON(context2, jSONArrayOptJSONArray2);
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("borderColor");
        if (jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray3 = boxModelInfo.optJSONArray("border")) == null) {
            return;
        }
        this.borderColor = parseColorFromJson(jSONObjectOptJSONObject4);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        this.borderBox = parseRectFromJSON(context3, jSONArrayOptJSONArray3);
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("marginColor");
        if (jSONObjectOptJSONObject5 == null || (jSONArrayOptJSONArray4 = boxModelInfo.optJSONArray("margin")) == null) {
            return;
        }
        this.marginColor = parseColorFromJson(jSONObjectOptJSONObject5);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        this.marginBox = parseRectFromJSON(context4, jSONArrayOptJSONArray4);
        this.isShowingHighLight = true;
        invalidate();
    }
}
