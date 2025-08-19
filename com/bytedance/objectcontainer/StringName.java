package com.bytedance.objectcontainer;

import com.bytedance.objectcontainer.ObjectContainer;

/* loaded from: classes10.dex */
public class StringName implements ObjectContainer.Name {
    public final String LIZ;
    public ObjectContainer.Name LIZIZ;
    public StackTraceElement[] LIZJ;

    @Override // com.bytedance.objectcontainer.ObjectContainer.Name
    public final StackTraceElement[] LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.objectcontainer.ObjectContainer.Name
    public final ObjectContainer.Name getParentName() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.objectcontainer.ObjectContainer.Name
    public String getValue() {
        return this.LIZ;
    }

    public final String toString() {
        return this.LIZ;
    }

    @Override // com.bytedance.objectcontainer.ObjectContainer.Name
    public final void LIZIZ(StackTraceElement[] stackTraceElementArr) {
        this.LIZJ = stackTraceElementArr;
    }

    public StringName(String str) {
        this.LIZ = str;
    }
}
