package com.ss.android.ugc.aweme.services.video;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IEffectCacheManager {

    public interface LazyNotifier {
        void onEffectInfoLoaded(EffectInfo effectInfo);
    }

    EffectInfo getEffectInfo(String str);

    EffectInfo observeEffectLoad(LifecycleOwner lifecycleOwner, String str, LazyNotifier lazyNotifier);

    void preloadEffectInfo(String str);

    public static final class EffectInfo {
        public final String id;
        public final String name;

        private Object[] getObjects() {
            return new Object[]{this.id, this.name};
        }

        public final EffectInfo copy(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new EffectInfo(id, name);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EffectInfo) {
                return CheckNpe.checkEqual(((EffectInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IEffectCacheManager$EffectInfo:%s,%s", getObjects());
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public EffectInfo(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
        }
    }
}
