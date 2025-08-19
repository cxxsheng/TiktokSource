package com.bytedance.android.livesdk.user;

import java.util.HashMap;

/* loaded from: classes34.dex */
public class AbsParams {
    public final String LIZ;
    public HashMap<String, String> extraParams;
    public String secUserId;

    public static abstract class AbsBuilder<T extends AbsBuilder<T>> {
        public String LIZ;
        public String LIZIZ;
        public HashMap<String, String> LIZJ;

        public abstract T LIZ();

        public T setSecUserId(String str) {
            this.LIZIZ = str;
            LIZ();
            return this;
        }

        public T setUserId(String str) {
            this.LIZ = str;
            LIZ();
            return this;
        }
    }

    public AbsParams(AbsBuilder absBuilder) {
        this.LIZ = absBuilder.LIZ;
        this.secUserId = absBuilder.LIZIZ;
        this.extraParams = absBuilder.LIZJ;
    }
}
