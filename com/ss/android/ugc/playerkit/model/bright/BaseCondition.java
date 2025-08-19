package com.ss.android.ugc.playerkit.model.bright;

/* loaded from: classes36.dex */
public class BaseCondition<T> {
    public T end;
    public String name;
    public T start;

    public T getEnd() {
        return this.end;
    }

    public String getName() {
        return this.name;
    }

    public T getStart() {
        return this.start;
    }

    public void setEnd(T t2) {
        this.end = t2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setStart(T t2) {
        this.start = t2;
    }
}
