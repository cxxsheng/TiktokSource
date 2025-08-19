package com.ss.ugc.effectplatform.bridge.jsonconverter;

import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;

/* loaded from: classes47.dex */
public interface IAndroidJsonConverter {
    <T> T convertJsonToObj(ByteReadStream byteReadStream, Class<T> cls);

    <T> T convertJsonToObj(String str, Class<T> cls);

    <T> String convertObjToJson(T t2);
}
