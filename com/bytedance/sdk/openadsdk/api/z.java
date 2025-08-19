package com.bytedance.sdk.openadsdk.api;

import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;

/* loaded from: classes35.dex */
public final class z {
    public ValueSet b;
    public int fo = -1;
    public boolean yv;
    public String z;

    public static final class yv implements Result {
        public final ValueSet b;
        public final int fo;
        public final boolean yv;
        public final String z;

        @Override // com.bykv.vk.openvk.api.proto.Result
        public int code() {
            return this.fo;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public boolean isSuccess() {
            return this.yv;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public String message() {
            return this.z;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public ValueSet values() {
            return this.b;
        }

        public yv(boolean z, int i, String str, ValueSet valueSet) {
            this.yv = z;
            this.fo = i;
            this.z = str;
            this.b = valueSet;
        }
    }

    public static final z yv() {
        return new z();
    }

    public Result fo() {
        boolean z = this.yv;
        int i = this.fo;
        String str = this.z;
        ValueSet valueSetFo = this.b;
        if (valueSetFo == null) {
            valueSetFo = b.yv().fo();
        }
        return new yv(z, i, str, valueSetFo);
    }

    public z yv(ValueSet valueSet) {
        this.b = valueSet;
        return this;
    }
}
