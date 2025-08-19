package com.ss.android.ugc.aweme.sdk.wallet.module.withdraw;

import X.InterfaceC19857112fu;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IAuth {
    void auth(Context context, String str, InterfaceC19857112fu interfaceC19857112fu);

    public static class Params {
        public String mCallbackId;
        public JSONObject out;
        public JSONObject res;

        public String getCallbackId() {
            return this.mCallbackId;
        }

        public JSONObject getOut() {
            return this.out;
        }

        public JSONObject getRes() {
            return this.res;
        }

        public Params(JSONObject jSONObject, JSONObject jSONObject2, String str) {
            this.out = jSONObject2;
            this.res = jSONObject;
            this.mCallbackId = str;
        }
    }
}
