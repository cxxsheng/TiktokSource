package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* loaded from: classes17.dex */
public final class ComposersKt {
    public static final Composer Composer(InternalJsonWriter sb, Json json) {
        Intrinsics.checkNotNullParameter(sb, "sb");
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.getConfiguration().getPrettyPrint()) {
            return new ComposerWithPrettyPrint(sb, json);
        }
        return new Composer(sb);
    }
}
