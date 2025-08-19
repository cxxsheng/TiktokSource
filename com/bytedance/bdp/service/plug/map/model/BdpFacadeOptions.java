package com.bytedance.bdp.service.plug.map.model;

import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpFacadeOptions {
    public static final Companion Companion = new Companion();
    public final double anchorX;
    public final double anchorY;
    public final String bgColor;
    public final String borderColor;
    public final double borderRadius;
    public final double borderWidth;
    public final String color;
    public final String content;
    public final double fontSize;
    public final double padding;
    public final TextAlign textAlign;

    @JvmStatic
    public static final BdpFacadeOptions optOptions(JSONObject jSONObject) {
        return Companion.optOptions(jSONObject);
    }

    @JvmStatic
    public static final BdpFacadeOptions parse(JSONObject jSONObject) {
        return Companion.parse(jSONObject);
    }

    public enum TextAlign {
        LEFT(3),
        CENTER(17),
        RIGHT(5);

        public final int gravity;

        public final int getGravity() {
            return this.gravity;
        }

        TextAlign(int i) {
            this.gravity = i;
        }
    }

    public final double getAnchorX() {
        return this.anchorX;
    }

    public final double getAnchorY() {
        return this.anchorY;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final double getBorderRadius() {
        return this.borderRadius;
    }

    public final double getBorderWidth() {
        return this.borderWidth;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    public final double getFontSize() {
        return this.fontSize;
    }

    public final double getPadding() {
        return this.padding;
    }

    public final TextAlign getTextAlign() {
        return this.textAlign;
    }

    public static final class Companion {
        @JvmStatic
        public final BdpFacadeOptions parse(JSONObject jSONObject) {
            return new BdpFacadeOptions(jSONObject);
        }

        @JvmStatic
        public final BdpFacadeOptions optOptions(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new BdpFacadeOptions(jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BdpFacadeOptions(org.json.JSONObject r7) {
        /*
            r6 = this;
            r6.<init>()
            r0 = 0
            if (r7 == 0) goto Lc
            java.lang.String r0 = "content"
            java.lang.String r0 = r7.optString(r0)
        Lc:
            r6.content = r0
            java.lang.String r1 = "#222222"
            if (r7 == 0) goto L1b
            java.lang.String r0 = "color"
            java.lang.String r0 = r7.optString(r0, r1)
            if (r0 == 0) goto L1b
            r1 = r0
        L1b:
            r6.color = r1
            r4 = 4622945017495814144(0x4028000000000000, double:12.0)
            if (r7 == 0) goto L93
            java.lang.String r0 = "fontSize"
            double r0 = r7.optDouble(r0, r4)
        L27:
            r6.fontSize = r0
            r2 = 0
            if (r7 == 0) goto L37
            java.lang.String r0 = "borderRadius"
            double r0 = r7.optDouble(r0, r4)
            double r4 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
        L37:
            r6.borderRadius = r4
            if (r7 == 0) goto L90
            java.lang.String r0 = "padding"
            double r0 = r7.optDouble(r0, r2)
            double r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
        L45:
            r6.padding = r0
            if (r7 == 0) goto L8d
            java.lang.String r0 = "borderWidth"
            double r0 = r7.optDouble(r0, r2)
            double r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
        L53:
            r6.borderWidth = r0
            java.lang.String r1 = "#000000"
            if (r7 == 0) goto L62
            java.lang.String r0 = "borderColor"
            java.lang.String r0 = r7.optString(r0, r1)
            if (r0 == 0) goto L62
            r1 = r0
        L62:
            r6.borderColor = r1
            java.lang.String r1 = "#FFFFFF"
            if (r7 == 0) goto L71
            java.lang.String r0 = "bgColor"
            java.lang.String r0 = r7.optString(r0, r1)
            if (r0 == 0) goto L71
            r1 = r0
        L71:
            r6.bgColor = r1
            if (r7 == 0) goto L8a
            java.lang.String r0 = "anchorX"
            double r0 = r7.optDouble(r0, r2)
        L7b:
            r6.anchorX = r0
            if (r7 == 0) goto L85
            java.lang.String r0 = "anchorY"
            double r2 = r7.optDouble(r0, r2)
        L85:
            r6.anchorY = r2
            if (r7 == 0) goto Lb0
            goto L96
        L8a:
            r0 = 0
            goto L7b
        L8d:
            r0 = 0
            goto L53
        L90:
            r0 = 4618441417868443648(0x4018000000000000, double:6.0)
            goto L45
        L93:
            r0 = 4622945017495814144(0x4028000000000000, double:12.0)
            goto L27
        L96:
            java.lang.String r0 = "textAlign"
            java.lang.String r2 = r7.optString(r0)     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto Lb0
            java.util.Locale r1 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = r2.toUpperCase(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lb7
            goto Lb2
        Lb0:
            java.lang.String r1 = ""
        Lb2:
            com.bytedance.bdp.service.plug.map.model.BdpFacadeOptions$TextAlign r0 = com.bytedance.bdp.service.plug.map.model.BdpFacadeOptions.TextAlign.valueOf(r1)     // Catch: java.lang.Exception -> Lb7
            goto Lc5
        Lb7:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bd.se.plu1.map.mo.bdp79"
            java.lang.String r0 = "<i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.bdp.service.plug.map.model.BdpFacadeOptions$TextAlign r0 = com.bytedance.bdp.service.plug.map.model.BdpFacadeOptions.TextAlign.CENTER
        Lc5:
            r6.textAlign = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.service.plug.map.model.BdpFacadeOptions.<init>(org.json.JSONObject):void");
    }
}
