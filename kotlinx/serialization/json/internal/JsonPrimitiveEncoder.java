package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;

/* loaded from: classes17.dex */
public final class JsonPrimitiveEncoder extends AbstractJsonTreeEncoder {
    public JsonElement content;

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public JsonElement getCurrent() {
        JsonElement jsonElement = this.content;
        if (jsonElement != null) {
            return jsonElement;
        }
        "Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString();
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonPrimitiveEncoder(Json json, Function1<? super JsonElement, Unit> nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        pushTag("primitive");
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public void putElement(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (key == "primitive") {
            if (this.content == null) {
                this.content = element;
                getNodeConsumer().invoke(element);
                return;
            } else {
                "Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString();
                throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
            }
        }
        "This output can only consume primitives with 'primitive' tag".toString();
        throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
    }
}
