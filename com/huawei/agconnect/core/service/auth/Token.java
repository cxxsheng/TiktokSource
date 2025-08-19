package com.huawei.agconnect.core.service.auth;

/* loaded from: classes50.dex */
public interface Token {
    long getExpiration();

    long getIssuedAt();

    long getNotBefore();

    String getTokenString();
}
