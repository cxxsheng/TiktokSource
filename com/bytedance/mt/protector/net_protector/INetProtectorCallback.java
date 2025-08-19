package com.bytedance.mt.protector.net_protector;

/* loaded from: classes3.dex */
public interface INetProtectorCallback {
    void ensureNotReachHere(Exception exc, String str);

    void onMobEvent431(String str, String str2, int i, int i2, int i3);

    void onMobEventResponse(String str, String str2, int i);
}
