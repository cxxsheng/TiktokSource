package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.ElementMarker;

/* loaded from: classes17.dex */
public final class JsonElementMarker {
    public boolean isUnmarkedNull;
    public final ElementMarker origin;

    public final boolean isUnmarkedNull$kotlinx_serialization_json() {
        return this.isUnmarkedNull;
    }

    public final int nextUnmarkedIndex$kotlinx_serialization_json() {
        return this.origin.nextUnmarkedIndex();
    }

    public final void mark$kotlinx_serialization_json(int i) {
        this.origin.mark(i);
    }

    public JsonElementMarker(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.origin = new ElementMarker(descriptor, new JsonElementMarker$origin$1(this));
    }

    public final boolean readIfAbsent(SerialDescriptor serialDescriptor, int i) {
        boolean z;
        if (!serialDescriptor.isElementOptional(i) && serialDescriptor.getElementDescriptor(i).isNullable()) {
            z = true;
        } else {
            z = false;
        }
        this.isUnmarkedNull = z;
        return z;
    }
}
