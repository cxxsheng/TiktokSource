package com.bytedance.sdk.xbridge.cn.storage.utils;

import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;

/* loaded from: classes45.dex */
public interface IUserDomainNativeStorage {
    Set<String> LIZ(String str);

    Pair<Boolean, Boolean> LIZIZ(String str, String str2);

    Triple<Boolean, Boolean, Object> getUserDomainStorageItem(String str, String str2, String str3, String str4);

    String getUserDomainStorageName(String str, String str2);

    boolean setUserDomainStorageItem(String str, String str2, Object obj, Long l, String str3, String str4);
}
