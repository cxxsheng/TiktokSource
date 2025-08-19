package com.bytedance.caijing.sdk.infra.base.api.tfcc;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface TFCCService extends ICJService {
    Object createTFCC();

    String decryptWithSM(Object obj, String str, String str2, int[] iArr);

    String encryptWithSM(Object obj, String str, String str2, int[] iArr);

    String encryptWithSM(String str, String str2, int[] iArr);
}
