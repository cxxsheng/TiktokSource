package com.google.gson.internal.bind;

import com.GlobalProxyLancet;
import com.google.gson.annotations.JsonAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes21.dex */
public class ReflectiveInfo {
    public JsonAdapter annotation;
    public List<String> annotationFieldNames;
    public boolean deserialize;
    public Field field;
    public Type fieldType;
    public List<String> identityFieldNames;
    public boolean serialize;
    public volatile int status;

    public JsonAdapter getAnnotation() {
        return this.annotation;
    }

    public List<String> getAnnotationFieldNames() {
        return this.annotationFieldNames;
    }

    public Field getField() {
        return this.field;
    }

    public Type getFieldType() {
        return this.fieldType;
    }

    public List<String> getIdentityFieldNames() {
        return this.identityFieldNames;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isDeserialize() {
        return this.deserialize;
    }

    public boolean isSerialize() {
        return this.serialize;
    }

    public void waitFinish() {
        if (this.status != 0) {
            return;
        }
        synchronized (this) {
            if (this.status == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public void updateField(Field field) {
        this.field = field;
    }

    public void notifyAllWaiter(boolean z) {
        int i;
        synchronized (this) {
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            this.status = i;
            notifyAll();
        }
    }

    public void updateExcludeInfo(boolean z, boolean z2) {
        this.serialize = z;
        this.deserialize = z2;
    }

    public void fillInfo(Type type, List<String> list, List<String> list2, JsonAdapter jsonAdapter) {
        this.fieldType = type;
        this.identityFieldNames = list;
        this.annotationFieldNames = list2;
        this.annotation = jsonAdapter;
    }
}
