package com.ss.android.ugc.aweme.backflow.command;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommandMessageV1 extends CommandMessage {
    public String schema;

    public final String getSchema() {
        return this.schema;
    }

    public CommandMessageV1() {
        this("", new HashMap(), "");
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandMessageV1(String objectId, HashMap<String, String> activityInfo, String schema) {
        super(objectId, activityInfo);
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.schema = schema;
    }
}
