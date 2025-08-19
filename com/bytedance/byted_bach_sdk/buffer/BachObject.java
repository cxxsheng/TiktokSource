package com.bytedance.byted_bach_sdk.buffer;

import java.util.HashMap;

/* loaded from: classes2.dex */
public class BachObject {
    public BachObjectType infoType = BachObjectType.INFO_TYPE_NONE;
    public HashMap<String, BachObject> mapResult;
    public AlgorithmResultUnion valueResult;
    public BachObject[] vectorResult;

    public enum BachObjectType {
        INFO_TYPE_NONE,
        INFO_TYPE_INT,
        INFO_TYPE_REAL,
        INFO_TYPE_STRING,
        INFO_TYPE_VECXI,
        INFO_TYPE_VECXF,
        INFO_TYPE_VECXS,
        INFO_TYPE_MATXF,
        INFO_TYPE_BITMAP,
        INFO_TYPE_HASHMAP,
        INFO_TYPE_VEC,
        INFO_TYPE_BYTEARRAY,
        INFO_TYPE_BOOL
    }
}
