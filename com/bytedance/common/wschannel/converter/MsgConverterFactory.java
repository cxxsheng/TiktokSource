package com.bytedance.common.wschannel.converter;

/* loaded from: classes3.dex */
public class MsgConverterFactory {
    public static MsgConverter DEFAULT;
    public static MsgConverter sConverter;

    public static MsgConverter getConverter() {
        return sConverter;
    }

    static {
        WireConverter wireConverter = new WireConverter();
        DEFAULT = wireConverter;
        sConverter = wireConverter;
    }

    public static void setConverter(MsgConverter msgConverter) {
        if (msgConverter == null) {
            return;
        }
        sConverter = msgConverter;
    }
}
