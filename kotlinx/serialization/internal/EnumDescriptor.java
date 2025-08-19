package kotlinx.serialization.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.internal.EnumDescriptor;

/* loaded from: classes17.dex */
public final class EnumDescriptor extends PluginGeneratedSerialDescriptor {
    public final Lazy elementDescriptors$delegate;
    public final SerialKind kind;

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.SerialDescriptor
    public SerialKind getKind() {
        return this.kind;
    }

    private final SerialDescriptor[] getElementDescriptors() {
        return (SerialDescriptor[]) this.elementDescriptors$delegate.getValue();
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        int iHashCode;
        int iHashCode2 = getSerialName().hashCode();
        int i = 1;
        for (String str : SerialDescriptorKt.getElementNames(this)) {
            int i2 = i * 31;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            i = i2 + iHashCode;
        }
        return (iHashCode2 * 31) + i;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public String toString() {
        Iterable<String> elementNames = SerialDescriptorKt.getElementNames(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSerialName());
        sb.append('(');
        return CollectionsKt___CollectionsKt.joinToString$default(elementNames, ", ", StringBuilderCache.release(sb), ")", 0, null, null, 56, null);
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor getElementDescriptor(int i) {
        return getElementDescriptors()[i];
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        if (serialDescriptor.getKind() == SerialKind.ENUM.INSTANCE && Intrinsics.areEqual(getSerialName(), serialDescriptor.getSerialName()) && Intrinsics.areEqual(Platform_commonKt.cachedSerialNames(this), Platform_commonKt.cachedSerialNames(serialDescriptor))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumDescriptor(final String name, final int i) {
        super(name, null, i, 2, null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.kind = SerialKind.ENUM.INSTANCE;
        this.elementDescriptors$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.0bHO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnumDescriptor.elementDescriptors_delegate$lambda$0(i, name, this);
            }
        });
    }

    public static final SerialDescriptor[] elementDescriptors_delegate$lambda$0(int i, String name, EnumDescriptor this$0) {
        Intrinsics.checkNotNullParameter(name, "$name");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i];
        for (int i2 = 0; i2 < i; i2++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append('.');
            sb.append(this$0.getElementName(i2));
            serialDescriptorArr[i2] = SerialDescriptorsKt.buildSerialDescriptor$default(StringBuilderCache.release(sb), StructureKind.OBJECT.INSTANCE, new SerialDescriptor[0], null, 8, null);
        }
        return serialDescriptorArr;
    }
}
