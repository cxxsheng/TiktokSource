package com.ss.android.ugc.aweme.applet.publish;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AppletPublishOutPageParams implements Serializable {
    public final String action1Text;
    public final String action2Text;

    public final Object[] LIZ() {
        return new Object[]{this.action1Text, this.action2Text};
    }

    public final AppletPublishOutPageParams copy(String action1Text, String action2Text) {
        Intrinsics.checkNotNullParameter(action1Text, "action1Text");
        Intrinsics.checkNotNullParameter(action2Text, "action2Text");
        return new AppletPublishOutPageParams(action1Text, action2Text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppletPublishOutPageParams) {
            return CheckNpe.checkEqual(((AppletPublishOutPageParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AppletPublishOutPageParams:%s,%s", LIZ());
    }

    public final String getAction1Text() {
        return this.action1Text;
    }

    public final String getAction2Text() {
        return this.action2Text;
    }

    public AppletPublishOutPageParams(String action1Text, String action2Text) {
        Intrinsics.checkNotNullParameter(action1Text, "action1Text");
        Intrinsics.checkNotNullParameter(action2Text, "action2Text");
        this.action1Text = action1Text;
        this.action2Text = action2Text;
    }
}
