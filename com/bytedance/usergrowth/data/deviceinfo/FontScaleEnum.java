package com.bytedance.usergrowth.data.deviceinfo;

/* loaded from: classes49.dex */
public enum FontScaleEnum {
    HUAWEI_FONT("HUAWEI", FontScale.HUAWEI),
    HONOR_FONT("HONOR", FontScale.HONOR),
    VIVO_FONT("VIVO", FontScale.VIVO),
    OPPO_FONT("OPPO", FontScale.OPPO),
    XIAOMI_FONT("XIAOMI", FontScale.XIAOMI),
    REDMI_FONT("REDMI", FontScale.REDMI),
    MEIZU_FONT("MEIZU", FontScale.MEIZU),
    SAMSUNG_FONT("SAMSUNG", FontScale.SAMSUNG);

    public final FontScale fontScale;
    public final String manufacturer;

    public enum FontScale {
        DEFAULT(0.85f, 1.15f, 1.3f, 1.45f),
        HUAWEI(0.85f, 1.15f, 1.3f, 999.0f),
        HONOR(0.85f, 1.15f, 1.3f, 1.45f),
        VIVO(0.9f, 1.07f, 1.15f, 999.0f),
        OPPO(0.9f, 1.15f, 1.35f, 1.6f),
        XIAOMI(0.86f, 1.05f, 1.25f, 1.4f),
        REDMI(0.86f, 1.05f, 1.25f, 1.4f),
        MEIZU(0.94f, 1.06f, 1.12f, 1.18f),
        SAMSUNG(0.8f, 1.1f, 1.3f, 1.5f);

        public final float huge;
        public final float large;
        public final float middle;
        public final float normal = 1.0f;
        public final float small;

        @Override // java.lang.Enum
        public String toString() {
            return super.toString();
        }

        public String getFontSize(float f) {
            String str;
            float fAbs = Math.abs(f - this.small);
            float fAbs2 = Math.abs(f - this.normal);
            float fAbs3 = Math.abs(f - this.middle);
            float fAbs4 = Math.abs(f - this.large);
            float fAbs5 = Math.abs(f - this.huge);
            float fMin = Math.min(Math.min(Math.min(Math.min(fAbs, fAbs2), fAbs3), fAbs4), fAbs5);
            if (Float.compare(fMin, fAbs) == 0) {
                str = "S";
            } else {
                str = null;
            }
            if (str == null) {
                if (Float.compare(fMin, fAbs2) == 0) {
                    return "N";
                }
                if (Float.compare(fMin, fAbs3) == 0) {
                    return "M";
                }
                if (Float.compare(fMin, fAbs4) == 0) {
                    return "L";
                }
                if (Float.compare(fMin, fAbs5) != 0) {
                    return "N";
                }
                return "H";
            }
            return str;
        }

        FontScale(float f, float f2, float f3, float f4) {
            this.small = f;
            this.middle = f2;
            this.large = f3;
            this.huge = f4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        return com.bytedance.usergrowth.data.deviceinfo.FontScaleEnum.FontScale.DEFAULT.getFontSize(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getFontSize(java.lang.String r5, float r6) {
        /*
            com.bytedance.usergrowth.data.deviceinfo.FontScaleEnum[] r4 = values()
            int r3 = r4.length
            r2 = 0
        L6:
            if (r2 >= r3) goto L1a
            r1 = r4[r2]
            java.lang.String r0 = r1.manufacturer
            boolean r0 = r0.equalsIgnoreCase(r5)
            if (r0 == 0) goto L21
            com.bytedance.usergrowth.data.deviceinfo.FontScaleEnum$FontScale r0 = r1.fontScale
            java.lang.String r0 = r0.getFontSize(r6)
            if (r0 != 0) goto L20
        L1a:
            com.bytedance.usergrowth.data.deviceinfo.FontScaleEnum$FontScale r0 = com.bytedance.usergrowth.data.deviceinfo.FontScaleEnum.FontScale.DEFAULT
            java.lang.String r0 = r0.getFontSize(r6)
        L20:
            return r0
        L21:
            int r2 = r2 + 1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.usergrowth.data.deviceinfo.FontScaleEnum.getFontSize(java.lang.String, float):java.lang.String");
    }

    FontScaleEnum(String str, FontScale fontScale) {
        this.manufacturer = str;
        this.fontScale = fontScale;
    }
}
