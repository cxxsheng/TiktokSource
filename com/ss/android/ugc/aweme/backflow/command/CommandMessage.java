package com.ss.android.ugc.aweme.backflow.command;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class CommandMessage implements Serializable {
    public final HashMap<String, String> activityInfo;
    public final String objectId;

    public final HashMap<String, String> getActivityInfo() {
        return this.activityInfo;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public CommandMessage(String objectId, HashMap<String, String> activityInfo) {
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        this.objectId = objectId;
        this.activityInfo = activityInfo;
    }
}
