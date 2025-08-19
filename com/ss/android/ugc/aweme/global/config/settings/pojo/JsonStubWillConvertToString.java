package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class JsonStubWillConvertToString {

    @SerializedName("jsonobj_convert_string")
    public String jsonobjConvertString;

    public String getJsonobjConvertString() throws NullValueException {
        String str = this.jsonobjConvertString;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
