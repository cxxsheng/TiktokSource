package com.example.ug.explore.api.widget.desktopguide;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class DesktopAppInfo {
    public final int count;
    public final String name;
    public final String type;

    private Object[] getObjects() {
        return new Object[]{this.name, this.type, Integer.valueOf(this.count)};
    }

    public final DesktopAppInfo copy(String name, String type, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new DesktopAppInfo(name, type, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DesktopAppInfo) {
            return CheckNpe.checkEqual(((DesktopAppInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DesktopAppInfo:%s,%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public DesktopAppInfo(String name, String type, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.name = name;
        this.type = type;
        this.count = i;
    }
}
