package com.bytedance.sdk.xbridge.cn.runtime.depend;

import X.C18H3;
import X.C18H6;
import X.C18HH;
import X.C18M8;
import X.C18M9;
import X.C18MB;
import android.content.Context;

/* loaded from: classes40.dex */
public interface IHostMediaDependV2 {
    void closeImageXUpload();

    void closeVideoUpload();

    void startImageXUpload(Context context, C18H6 c18h6, C18HH c18hh, C18M8 c18m8);

    void startVideoUpload(Context context, C18H3 c18h3, C18MB c18mb, C18M9 c18m9);
}
