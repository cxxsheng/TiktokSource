package com.bytedance.bdp.service.plug.map.model;

/* loaded from: classes30.dex */
public final class BdpInfoWindowOptions {
    public static final Companion Companion = new Companion();
    public final double anchorX;
    public final double anchorY;
    public final String bgColor;
    public final String borderColor;
    public final double borderRadius;
    public final double borderWidth;
    public final String color;
    public final String content;
    public final Display display;
    public final double fontSize;
    public final double padding;
    public final TextAlign textAlign;
    public String title;

    public static final class Companion {
    }

    public enum Display {
        BYCLICK,
        ALWAYS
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

    public final Display getDisplay() {
        return this.display;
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BdpInfoWindowOptions(org.json.JSONObject r9) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.service.plug.map.model.BdpInfoWindowOptions.<init>(org.json.JSONObject):void");
    }
}
