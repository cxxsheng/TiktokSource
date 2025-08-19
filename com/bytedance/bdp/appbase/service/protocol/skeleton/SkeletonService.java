package com.bytedance.bdp.appbase.service.protocol.skeleton;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SkeletonService extends ContextService<BdpAppContext> {
    public boolean showLoading;

    public abstract boolean enableSkeleton(SchemaInfo schemaInfo);

    public abstract int getSkeletonStrategy();

    public abstract boolean isSkeletonShowLoadingIcon();

    public abstract boolean isStartPageSkeleton();

    public abstract void loadSkeleton();

    public abstract void removeSkeleton();

    public final boolean getShowLoading() {
        return this.showLoading;
    }

    public final void setShowLoading(boolean z) {
        this.showLoading = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showLoading = true;
    }
}
