package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes45.dex */
public final class DelegateThreadConfig {
    public boolean isAsync;
    public boolean readResOnMainThread;
    public boolean renderTemplateOnMainThread;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.readResOnMainThread), Boolean.valueOf(this.renderTemplateOnMainThread), Boolean.valueOf(this.isAsync)};
    }

    @Deprecated(message = "Please use CubeCreateThreadConfig for thread control")
    public static /* synthetic */ void isAsync$annotations() {
    }

    public final DelegateThreadConfig copy(boolean z, boolean z2, boolean z3) {
        return new DelegateThreadConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DelegateThreadConfig) {
            return CheckNpe.checkEqual(((DelegateThreadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DelegateThreadConfig:%s,%s,%s", getObjects());
    }

    public final boolean getReadResOnMainThread() {
        return this.readResOnMainThread;
    }

    public final boolean getRenderTemplateOnMainThread() {
        return this.renderTemplateOnMainThread;
    }

    public final boolean isAsync() {
        return this.isAsync;
    }

    public DelegateThreadConfig() {
        this(false, false, true);
    }

    public final void setAsync(boolean z) {
        this.isAsync = z;
    }

    public final void setReadResOnMainThread(boolean z) {
        this.readResOnMainThread = z;
    }

    public final void setRenderTemplateOnMainThread(boolean z) {
        this.renderTemplateOnMainThread = z;
    }

    public DelegateThreadConfig(boolean z, boolean z2, boolean z3) {
        this.readResOnMainThread = z;
        this.renderTemplateOnMainThread = z2;
        this.isAsync = z3;
    }
}
