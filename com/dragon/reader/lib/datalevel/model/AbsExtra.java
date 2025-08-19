package com.dragon.reader.lib.datalevel.model;

import X.C186V;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AbsExtra implements Serializable {
    public static final C186V Companion = new Object() { // from class: X.186V
    };
    public static final long serialVersionUID = -1631701069311L;
    public transient HashMap<String, Object> extraMap;
    public Serializable serializableExtra;

    public final Serializable getSerializableExtra() {
        return this.serializableExtra;
    }

    public final boolean isExtraInitialized() {
        if (this.extraMap != null) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> getExtras() {
        if (!isExtraInitialized()) {
            Map<String, Object> mapEmptyMap = Collections.emptyMap();
            Intrinsics.checkExpressionValueIsNotNull(mapEmptyMap, "Collections.emptyMap<String, Any>()");
            return mapEmptyMap;
        }
        HashMap<String, Object> map = this.extraMap;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extraMap");
        return map;
    }

    public final void setSerializableExtra(Serializable serializable) {
        this.serializableExtra = serializable;
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.serializableExtra);
    }

    public static final /* synthetic */ HashMap access$getExtraMap$p(AbsExtra absExtra) {
        HashMap<String, Object> map = absExtra.extraMap;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraMap");
        }
        return map;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        this.serializableExtra = (Serializable) objectInputStream.readObject();
    }

    public final void addExtras(Map<String, ? extends Object> map) {
        if (!isExtraInitialized()) {
            this.extraMap = new HashMap<>();
        }
        HashMap<String, Object> map2 = this.extraMap;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraMap");
        }
        map2.putAll(map);
    }

    public final void addExtra(String str, Object obj) {
        if (obj != null) {
            if (!isExtraInitialized()) {
                this.extraMap = new HashMap<>();
            }
            HashMap<String, Object> map = this.extraMap;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extraMap");
            }
            map.put(str, obj);
        }
    }

    public final /* synthetic */ <T> T getExtra(String str, T t2) {
        if (!isExtraInitialized()) {
            return t2;
        }
        T t3 = (T) getExtras().get(str);
        Intrinsics.reifiedOperationMarker(3, "T");
        if (t3 instanceof Object) {
            return t3;
        }
        return t2;
    }
}
