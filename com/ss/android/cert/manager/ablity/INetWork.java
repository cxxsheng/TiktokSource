package com.ss.android.cert.manager.ablity;

import android.util.Pair;
import java.util.Map;

/* loaded from: classes43.dex */
public interface INetWork {
    int checkResponseException(Throwable th);

    String executeGet(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3);

    String executePost(String str, Map<String, String> map, String str2, Map<String, Object> map2);

    String executePost(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3);

    String executePostFile(String str, Map<String, String> map, Map<String, String> map2, Map<String, Pair<String, byte[]>> map3);

    int getExceptionStatusCode(Throwable th);
}
