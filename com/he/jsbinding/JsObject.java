package com.he.jsbinding;

/* loaded from: classes4.dex */
public class JsObject {
    public final long id;

    public final int arrayGetLength() {
        return JsEngine.getArrayLength(this.id);
    }

    public String toString() {
        JsEngine.objectToString(this.id);
        return JsEngine.getStringResult();
    }

    public JsObject(long j) {
        this.id = j;
    }

    public final void call(int i) {
        JsEngine.callObject(this.id, i);
    }

    public final void set(String str) {
        JsEngine.setObjectProp(this.id, str);
    }

    public final boolean getBoolean(String str) {
        JsEngine.getObjectProp(this.id, str);
        return JsEngine.getBooleanResult();
    }

    public final int getInt(String str) {
        JsEngine.getObjectProp(this.id, str);
        return JsEngine.getIntResult();
    }

    public final double getNumber(String str) {
        JsEngine.getObjectProp(this.id, str);
        return JsEngine.getNumberResult();
    }

    public final JsObject getObject(int i) {
        JsEngine.getArrayField(this.id, i);
        return new JsObject(JsEngine.getObjectResult());
    }

    public final String getString(int i) {
        JsEngine.getArrayField(this.id, i);
        return JsEngine.getStringResult();
    }

    public final void setNull(String str) {
        JsEngine.pushNull();
        JsEngine.setObjectProp(this.id, str);
    }

    public final void setUndefined(String str) {
        JsEngine.pushUndefined();
        JsEngine.setObjectProp(this.id, str);
    }

    public final boolean getBoolean(int i) {
        JsEngine.getArrayField(this.id, i);
        return JsEngine.getBooleanResult();
    }

    public final int getInt(int i) {
        JsEngine.getArrayField(this.id, i);
        return JsEngine.getIntResult();
    }

    public final double getNumber(int i) {
        JsEngine.getArrayField(this.id, i);
        return JsEngine.getNumberResult();
    }

    public final JsObject getObject(String str) {
        JsEngine.getObjectProp(this.id, str);
        return new JsObject(JsEngine.getObjectResult());
    }

    public final String getString(String str) {
        JsEngine.getObjectProp(this.id, str);
        return JsEngine.getStringResult();
    }

    public final void callMethod(String str, int i) {
        JsEngine.callObjectMethod(this.id, str, i);
    }

    public final void set(String str, String str2) {
        JsEngine.pushString(str2);
        JsEngine.setObjectProp(this.id, str);
    }

    public final void set(String str, boolean z) {
        JsEngine.pushBoolean(z);
        JsEngine.setObjectProp(this.id, str);
    }

    public final void set(String str, JsObject jsObject) {
        JsEngine.pushObject(jsObject.id);
        JsEngine.setObjectProp(this.id, str);
    }

    public final void set(String str, double d) {
        JsEngine.pushDouble(d);
        JsEngine.setObjectProp(this.id, str);
    }

    public final void set(String str, int i) {
        JsEngine.pushInt(i);
        JsEngine.setObjectProp(this.id, str);
    }
}
