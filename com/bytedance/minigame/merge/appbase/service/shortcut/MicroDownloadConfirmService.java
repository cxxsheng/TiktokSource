package com.bytedance.minigame.merge.appbase.service.shortcut;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class MicroDownloadConfirmService extends ContextService<BdpAppContext> {
    public abstract void checkMicroDownload(String str, MicroDownloadConfirmListener microDownloadConfirmListener);

    public abstract void dismiss();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroDownloadConfirmService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
