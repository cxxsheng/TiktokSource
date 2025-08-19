package com.squareup.wire;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.wire.Message;
import com.squareup.wire.WireField;
import java.lang.annotation.Annotation;

/* loaded from: classes21.dex */
public class WireFiledWorkaround {
    public static WireField toWireFiled(final WireFieldNoEnum wireFieldNoEnum) {
        if (wireFieldNoEnum == null) {
            return null;
        }
        return new WireField() { // from class: com.squareup.wire.WireFiledWorkaround.1
            @Override // java.lang.annotation.Annotation
            public Class<? extends Annotation> annotationType() {
                return WireField.class;
            }

            @Override // com.squareup.wire.WireField
            public String adapter() {
                return wireFieldNoEnum.adapter();
            }

            @Override // com.squareup.wire.WireField
            public String keyAdapter() {
                return wireFieldNoEnum.keyAdapter();
            }

            @Override // com.squareup.wire.WireField
            public boolean redacted() {
                return wireFieldNoEnum.redacted();
            }

            @Override // com.squareup.wire.WireField
            public int tag() {
                return wireFieldNoEnum.tag();
            }

            @Override // com.squareup.wire.WireField
            public WireField.Label label() {
                int iLabel = wireFieldNoEnum.label();
                if (iLabel != 0) {
                    if (iLabel != 2) {
                        if (iLabel != 3) {
                            if (iLabel != 4) {
                                return WireField.Label.OPTIONAL;
                            }
                            return WireField.Label.PACKED;
                        }
                        return WireField.Label.ONE_OF;
                    }
                    return WireField.Label.REPEATED;
                }
                return WireField.Label.REQUIRED;
            }
        };
    }

    public static <M extends Message<M, B>, B extends Message.Builder<M, B>> Class<B> getBuilderType(Class<M> cls) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls.getName());
            sb.append("$Builder");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
        } catch (ClassNotFoundException unused) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("No builder class found for message type ");
            sb2.append(cls.getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r2
      0x002b: PHI (r2v0 com.squareup.wire.WireField) = (r2v1 com.squareup.wire.WireField), (r2v3 com.squareup.wire.WireField) binds: [B:8:0x0029, B:6:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <M extends com.squareup.wire.Message<M, B>, B extends com.squareup.wire.Message.Builder<M, B>> com.squareup.wire.RuntimeMessageAdapter<M, B> create(java.lang.Class<M> r9) {
        /*
            java.lang.Class r8 = getBuilderType(r9)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.lang.reflect.Field[] r6 = r9.getDeclaredFields()
            int r5 = r6.length
            r4 = 0
        Lf:
            if (r4 >= r5) goto L3e
            r3 = r6[r4]
            java.lang.Class<com.squareup.wire.WireField> r0 = com.squareup.wire.WireField.class
            java.lang.annotation.Annotation r2 = r3.getAnnotation(r0)     // Catch: java.lang.Throwable -> L1d
            com.squareup.wire.WireField r2 = (com.squareup.wire.WireField) r2     // Catch: java.lang.Throwable -> L1d
            if (r2 != 0) goto L2b
        L1d:
            java.lang.Class<com.squareup.wire.WireFieldNoEnum> r0 = com.squareup.wire.WireFieldNoEnum.class
            java.lang.annotation.Annotation r0 = r3.getAnnotation(r0)
            com.squareup.wire.WireFieldNoEnum r0 = (com.squareup.wire.WireFieldNoEnum) r0
            com.squareup.wire.WireField r2 = toWireFiled(r0)
            if (r2 == 0) goto L3b
        L2b:
            int r0 = r2.tag()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.squareup.wire.FieldBinding r0 = new com.squareup.wire.FieldBinding
            r0.<init>(r2, r3, r8)
            r7.put(r1, r0)
        L3b:
            int r4 = r4 + 1
            goto Lf
        L3e:
            com.squareup.wire.RuntimeMessageAdapter r1 = new com.squareup.wire.RuntimeMessageAdapter
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r7)
            r1.<init>(r9, r8, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.wire.WireFiledWorkaround.create(java.lang.Class):com.squareup.wire.RuntimeMessageAdapter");
    }
}
