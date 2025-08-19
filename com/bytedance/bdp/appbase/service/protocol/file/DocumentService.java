package com.bytedance.bdp.appbase.service.protocol.file;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class DocumentService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public interface ResultLessCallback {
        void onFailed(int i, String str);

        void onSucceed();
    }

    public abstract void openDocument(String str, String str2, String str3, ResultLessCallback resultLessCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
