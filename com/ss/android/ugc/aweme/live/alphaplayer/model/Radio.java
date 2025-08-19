package com.ss.android.ugc.aweme.live.alphaplayer.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public class Radio {
    public float bottomRadio;
    public float leftRadio;
    public float rightRadio;
    public float topRadio;

    public Radio() {
    }

    public void clear() {
        this.leftRadio = 0.0f;
        this.topRadio = 0.0f;
        this.rightRadio = 0.0f;
        this.bottomRadio = 0.0f;
    }

    public boolean isClear() {
        if (this.leftRadio != 0.0f && this.topRadio != 0.0f && this.rightRadio != 0.0f && this.bottomRadio != 0.0f) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.leftRadio);
        sb.append(" ");
        sb.append(this.topRadio);
        sb.append(" ");
        sb.append(this.rightRadio);
        sb.append(" ");
        sb.append(this.bottomRadio);
        return StringBuilderCache.release(sb);
    }

    public Radio(float f, float f2, float f3, float f4) {
        this.leftRadio = f;
        this.topRadio = f2;
        this.rightRadio = f3;
        this.bottomRadio = f4;
    }

    public void set(float f, float f2, float f3, float f4) {
        this.leftRadio = f;
        this.topRadio = f2;
        this.rightRadio = f3;
        this.bottomRadio = f4;
    }
}
