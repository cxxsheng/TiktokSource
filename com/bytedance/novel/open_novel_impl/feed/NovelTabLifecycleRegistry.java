package com.bytedance.novel.open_novel_impl.feed;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NovelTabLifecycleRegistry extends LifecycleRegistry {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelTabLifecycleRegistry(FragmentActivity provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        setCurrentState(Lifecycle.State.RESUMED);
    }
}
