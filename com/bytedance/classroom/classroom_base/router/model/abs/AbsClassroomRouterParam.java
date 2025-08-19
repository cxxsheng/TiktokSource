package com.bytedance.classroom.classroom_base.router.model.abs;

import X.C845630Wze;
import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;

/* loaded from: classes14.dex */
public abstract class AbsClassroomRouterParam implements Serializable {
    public static final C845630Wze Companion = new Object() { // from class: X.0Wze
    };
    public int enterAnim;
    public int exitAnim;
    public boolean setupTransition;

    public abstract void appendBundle(Bundle bundle);

    public abstract boolean checkValid();

    public final int getEnterAnim() {
        return this.enterAnim;
    }

    public final int getExitAnim() {
        return this.exitAnim;
    }

    public final boolean getSetupTransition() {
        return this.setupTransition;
    }

    public final Bundle transformToBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("router_params", getClass().getName());
        appendBundle(bundle);
        return bundle;
    }

    public AbsClassroomRouterParam(Intent intent) {
    }

    public final void setEnterAnim(int i) {
        this.enterAnim = i;
    }

    public final void setExitAnim(int i) {
        this.exitAnim = i;
    }

    public final void overridePendingTransition(int i, int i2) {
        this.setupTransition = true;
        this.enterAnim = i;
        this.exitAnim = i2;
    }
}
