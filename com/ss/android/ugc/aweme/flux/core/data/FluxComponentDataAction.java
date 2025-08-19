package com.ss.android.ugc.aweme.flux.core.data;

import X.C791940UvF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class FluxComponentDataAction {
    public static final C791940UvF Companion = new Object() { // from class: X.0UvF
    };
    public final Set<String> set;

    public final Set<String> getSet() {
        return this.set;
    }

    public static final class BindComponentsData extends FluxComponentDataAction {
        public BindComponentsData() {
            this(SetsKt__SetsKt.emptySet());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BindComponentsData(Set<String> set) {
            super(set);
            Intrinsics.checkNotNullParameter(set, "set");
        }
    }

    public static final class CreateComponentsData extends FluxComponentDataAction {
        public CreateComponentsData() {
            this(SetsKt__SetsKt.emptySet());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateComponentsData(Set<String> set) {
            super(set);
            Intrinsics.checkNotNullParameter(set, "set");
        }
    }

    public static final class DestroyComponentsData extends FluxComponentDataAction {
        public DestroyComponentsData() {
            this(SetsKt__SetsKt.emptySet());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DestroyComponentsData(Set<String> set) {
            super(set);
            Intrinsics.checkNotNullParameter(set, "set");
        }
    }

    public static final class DisplayComponentsData extends FluxComponentDataAction {
        public DisplayComponentsData() {
            this(SetsKt__SetsKt.emptySet());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayComponentsData(Set<String> set) {
            super(set);
            Intrinsics.checkNotNullParameter(set, "set");
        }
    }

    public static final class HideComponentsData extends FluxComponentDataAction {
        public HideComponentsData() {
            this(SetsKt__SetsKt.emptySet());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HideComponentsData(Set<String> set) {
            super(set);
            Intrinsics.checkNotNullParameter(set, "set");
        }
    }

    public static final class UnbindComponentsData extends FluxComponentDataAction {
        public UnbindComponentsData() {
            this(SetsKt__SetsKt.emptySet());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnbindComponentsData(Set<String> set) {
            super(set);
            Intrinsics.checkNotNullParameter(set, "set");
        }
    }

    public final FluxComponentLifecycle.Event toEvent() {
        if (this instanceof CreateComponentsData) {
            return FluxComponentLifecycle.Event.ON_CREATE;
        }
        if (this instanceof BindComponentsData) {
            return FluxComponentLifecycle.Event.ON_BIND;
        }
        if (this instanceof DisplayComponentsData) {
            return FluxComponentLifecycle.Event.ON_DISPLAY;
        }
        if (this instanceof HideComponentsData) {
            return FluxComponentLifecycle.Event.ON_HIDE;
        }
        if (this instanceof UnbindComponentsData) {
            return FluxComponentLifecycle.Event.ON_UNBIND;
        }
        if (this instanceof DestroyComponentsData) {
            return FluxComponentLifecycle.Event.ON_DESTROY;
        }
        throw new NoWhenBranchMatchedException();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(", (");
        sb.append(this.set);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FluxComponentDataAction(Set<String> set) {
        this.set = set;
    }
}
