package com.ss.videoarch.strategy.network;

/* loaded from: classes3.dex */
public interface IHttpExecutor {
    String executeGet(String str);

    String executePost(String str, byte[] bArr, String str2, String str3);
}
