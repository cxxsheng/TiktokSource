package com.ss.android.ugc.aweme.backflow.command;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommandMessageV2 extends CommandMessage {
    public final String shareScene;

    public final String getShareScene() {
        return this.shareScene;
    }

    public CommandMessageV2() {
        this("", new HashMap(), "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandMessageV2(String objectId, HashMap<String, String> activityInfo, String str) {
        super(objectId, activityInfo);
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        this.shareScene = str;
    }
}
