package com.ss.android.ugc.aweme.port;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public interface ICreativeMemoriesComposerBridgeService {
    Object buildCreationDataFromComposer(Object obj, Intent intent);

    void startComposer(FragmentActivity fragmentActivity, String str, String str2, BridgeCallback bridgeCallback);

    public static final class MemoryResource {
        public final String LIZ;
        public final boolean LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MemoryResource) {
                return CheckNpe.checkEqual(((MemoryResource) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ICreativeMemoriesComposerBridgeService$MemoryResource:%s,%s", LIZ());
        }

        public final String getUri() {
            return this.LIZ;
        }

        public final boolean isVideo() {
            return this.LIZIZ;
        }

        public MemoryResource(String uri, boolean z) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ = uri;
            this.LIZIZ = z;
        }
    }
}
