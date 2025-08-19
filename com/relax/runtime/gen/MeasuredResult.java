package com.relax.runtime.gen;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MeasuredResult {
    public ArrayList<String> contents;
    public double height;
    public double width;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.width), Double.valueOf(this.height), this.contents};
    }

    public final MeasuredResult copy(double d, double d2, ArrayList<String> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        return new MeasuredResult(d, d2, contents);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MeasuredResult) {
            return CheckNpe.checkEqual(((MeasuredResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MeasuredResult:%s,%s,%s", getObjects());
    }

    public final ArrayList<String> getContents() {
        return this.contents;
    }

    public final double getHeight() {
        return this.height;
    }

    public final double getWidth() {
        return this.width;
    }

    public final void setHeight(double d) {
        this.height = d;
    }

    public final void setWidth(double d) {
        this.width = d;
    }

    public final void setContents(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.contents = arrayList;
    }

    public MeasuredResult(double d, double d2, ArrayList<String> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.width = d;
        this.height = d2;
        this.contents = contents;
    }
}
