package com.ss.android.ugc.aweme.backflow.command;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommandMessageV3 extends CommandMessage {
    public String schema;
    public final String shareScene;

    public final String getSchema() {
        return this.schema;
    }

    public final String getShareScene() {
        return this.shareScene;
    }

    public CommandMessageV3() {
        this("", new HashMap(), "", "");
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandMessageV3(String objectId, HashMap<String, String> activityInfo, String schema, String str) {
        super(objectId, activityInfo);
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.schema = schema;
        this.shareScene = str;
    }
}
