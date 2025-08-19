package com.bytedance.ies.ugc.aweme.script.core.jni;

import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.script.core.RegexInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class JArray {
    public final List<Object> holdList = new ArrayList();
    public volatile long arrayNativePtr = native_create_array();

    private final native void native_add_Object(long j, Object obj);

    private final native void native_add_array(long j, long j2);

    private final native void native_add_bool(long j, boolean z);

    private final native void native_add_functiontoken(long j, long j2);

    private final native void native_add_map(long j, long j2);

    private final native void native_add_null(long j);

    private final native void native_add_number(long j, double d);

    private final native void native_add_regex_info(long j, long j2);

    private final native void native_add_string(long j, String str);

    private final native long native_create_array();

    private final native void native_release(long j);

    public final void finalize() {
        release();
    }

    public final long getNativePtr() {
        return this.arrayNativePtr;
    }

    public final synchronized boolean isValid() {
        boolean z;
        if (this.arrayNativePtr == 0) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public final synchronized void release() {
        if (this.arrayNativePtr != 0) {
            native_release(this.arrayNativePtr);
            this.arrayNativePtr = 0L;
        }
    }

    private final void addNull(long j) {
        if (isValid()) {
            native_add_null(j);
        }
    }

    public final void addList(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        transformArrayList(this.arrayNativePtr, list);
    }

    public final void addArray(Object[] arrayOfAnys) {
        Intrinsics.checkNotNullParameter(arrayOfAnys, "arrayOfAnys");
        if (isValid()) {
            transformArray(this.arrayNativePtr, arrayOfAnys);
        }
    }

    private final void addArray(long j, long j2) {
        if (isValid()) {
            native_add_array(j, j2);
        }
    }

    private final void addBool(long j, boolean z) {
        if (isValid()) {
            native_add_bool(j, z);
        }
    }

    private final void addMap(long j, long j2) {
        if (isValid()) {
            native_add_map(j, j2);
        }
    }

    private final void addNumber(long j, double d) {
        if (isValid()) {
            native_add_number(j, d);
        }
    }

    private final void addObject(long j, Object obj) {
        if (isValid()) {
            native_add_Object(j, obj);
        }
    }

    private final void addRegexInfo(long j, RegexInfo regexInfo) {
        if (isValid()) {
            native_add_regex_info(j, regexInfo.getNativePtr());
        }
    }

    private final void addString(long j, String str) {
        if (isValid()) {
            native_add_string(j, str);
        }
    }

    private final void addFunctionToken(long j, FunctionToken functionToken) {
        if (isValid() && functionToken.isValid()) {
            native_add_functiontoken(j, functionToken.getNativePtr());
        }
    }

    private final void transformArray(long j, Object[] objArr) {
        for (Object obj : objArr) {
            if (obj instanceof Boolean) {
                if (obj != null) {
                    addBool(j, ((Boolean) obj).booleanValue());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } else if (obj instanceof Number) {
                addNumber(j, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                if (obj != null) {
                    addString(j, (String) obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (obj instanceof FunctionToken) {
                if (obj != null) {
                    addFunctionToken(j, (FunctionToken) obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.script.core.FunctionToken");
                }
            } else if (obj instanceof Map) {
                JData jData = new JData();
                if (obj != null) {
                    jData.putAll((Map<Object, ? extends Object>) obj);
                    this.holdList.add(jData);
                    addMap(j, jData.getNativePtr());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any?, kotlin.Any?>");
                }
            } else if (obj instanceof List) {
                JArray jArray = new JArray();
                transformArrayList(jArray.getNativePtr(), (List) obj);
                this.holdList.add(jArray);
                addArray(j, jArray.getNativePtr());
            } else if (obj instanceof Object[]) {
                JArray jArray2 = new JArray();
                long nativePtr = jArray2.getNativePtr();
                if (obj != null) {
                    transformArray(nativePtr, (Object[]) obj);
                    this.holdList.add(jArray2);
                    addArray(j, jArray2.getNativePtr());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
                }
            } else if (obj instanceof RegexInfo) {
                if (obj != null) {
                    addRegexInfo(j, (RegexInfo) obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.script.core.RegexInfo");
                }
            } else if (obj == null) {
                addNull(j);
            } else {
                addObject(j, obj);
            }
        }
    }

    public final void transformArrayList(long j, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (Object obj : list) {
            if (obj instanceof Boolean) {
                if (obj != null) {
                    addBool(j, ((Boolean) obj).booleanValue());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } else if (obj instanceof Number) {
                addNumber(j, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                if (obj != null) {
                    addString(j, (String) obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (obj instanceof FunctionToken) {
                if (obj != null) {
                    addFunctionToken(j, (FunctionToken) obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.script.core.FunctionToken");
                }
            } else if (obj instanceof Map) {
                JData jData = new JData();
                if (obj != null) {
                    jData.putAll((Map<Object, ? extends Object>) obj);
                    this.holdList.add(jData);
                    addMap(j, jData.getNativePtr());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any?, kotlin.Any?>");
                }
            } else if (obj instanceof List) {
                JArray jArray = new JArray();
                transformArrayList(jArray.getNativePtr(), (List) obj);
                this.holdList.add(jArray);
                addArray(j, jArray.getNativePtr());
            } else if (obj instanceof Object[]) {
                JArray jArray2 = new JArray();
                long nativePtr = jArray2.getNativePtr();
                if (obj != null) {
                    transformArray(nativePtr, (Object[]) obj);
                    this.holdList.add(jArray2);
                    addArray(j, jArray2.getNativePtr());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
                }
            } else if (obj instanceof RegexInfo) {
                long j2 = this.arrayNativePtr;
                if (obj != null) {
                    addRegexInfo(j2, (RegexInfo) obj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.script.core.RegexInfo");
                }
            } else if (obj == null) {
                addNull(j);
            } else {
                addObject(j, obj);
            }
        }
    }
}
