package com.bytedance.pitaya.api.bean;

import X.C2219081BmR;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class PTYClass implements ReflectionCall {
    public static final C2219081BmR Companion = new Object() { // from class: X.1BmR
    };
    public final String bindID;
    public final int classType;

    public final String getBindID$pitayacore_release() {
        return this.bindID;
    }

    public final int getClassType() {
        return this.classType;
    }

    public String toString() {
        return this.bindID;
    }

    public PTYClass() {
        this(4);
    }

    public PTYClass(int i) {
        this.classType = i;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.bindID = string;
    }
}
