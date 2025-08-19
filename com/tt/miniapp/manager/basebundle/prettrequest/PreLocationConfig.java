package com.tt.miniapp.manager.basebundle.prettrequest;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class PreLocationConfig {
    public static final Companion Companion = new Companion();
    public final ArrayList<String> paths = new ArrayList<>();
    public double errorRange = 5.0E-4d;

    public static final class Companion {
    }

    public final double getErrorRange() {
        return this.errorRange;
    }

    public final ArrayList<String> getPaths() {
        return this.paths;
    }

    public final void setErrorRange(double d) {
        this.errorRange = d;
    }
}
