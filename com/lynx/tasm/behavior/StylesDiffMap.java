package com.lynx.tasm.behavior;

import X.C2292391EhO;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.mapbuffer.MapBuffer;

/* loaded from: classes46.dex */
public class StylesDiffMap {
    public final ReadableMap mBackingMap;
    public MapBuffer mBackingStyles;

    public MapBuffer getStyleMap() {
        return this.mBackingStyles;
    }

    public boolean isEmpty() {
        ReadableMap readableMap = this.mBackingMap;
        if (readableMap == null || readableMap.size() == 0) {
            MapBuffer mapBuffer = this.mBackingStyles;
            if (mapBuffer == null || mapBuffer.count() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ ");
        sb.append(getClass().getSimpleName());
        sb.append(": ");
        sb.append(this.mBackingMap.toString());
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public ReadableArray getArray(String str) {
        return this.mBackingMap.getArray(str);
    }

    public Dynamic getDynamic(String str) {
        return this.mBackingMap.getDynamic(str);
    }

    public ReadableMap getMap(String str) {
        return this.mBackingMap.getMap(str);
    }

    public String getString(String str) {
        return this.mBackingMap.getString(str);
    }

    public boolean hasKey(String str) {
        return this.mBackingMap.hasKey(str);
    }

    public boolean isNull(String str) {
        return this.mBackingMap.isNull(str);
    }

    public StylesDiffMap(ReadableMap readableMap) {
        this.mBackingMap = readableMap;
    }

    public ReadableArray getArray(int i) {
        MapBuffer mapBuffer = this.mBackingStyles;
        if (mapBuffer != null) {
            return new C2292391EhO(mapBuffer.LJIILL(i));
        }
        return null;
    }

    public boolean hasKey(int i) {
        MapBuffer mapBuffer = this.mBackingStyles;
        if (mapBuffer != null) {
            return mapBuffer.contains(i);
        }
        return false;
    }

    public StylesDiffMap(ReadableMap readableMap, MapBuffer mapBuffer) {
        this.mBackingMap = readableMap;
        this.mBackingStyles = mapBuffer;
    }

    public boolean getBoolean(String str, boolean z) {
        if (!this.mBackingMap.isNull(str)) {
            return this.mBackingMap.getBoolean(str);
        }
        return z;
    }

    public double getDouble(String str, double d) {
        if (!this.mBackingMap.isNull(str)) {
            return this.mBackingMap.getDouble(str);
        }
        return d;
    }

    public float getFloat(String str, float f) {
        if (!this.mBackingMap.isNull(str)) {
            return (float) this.mBackingMap.getDouble(str);
        }
        return f;
    }

    public int getInt(String str, int i) {
        if (!this.mBackingMap.isNull(str)) {
            return this.mBackingMap.getInt(str);
        }
        return i;
    }
}
