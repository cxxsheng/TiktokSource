package com.ss.android.ugc.aweme.im.chat.markdown;

import X.C1746720vRj;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMMarkdownAccessServiceImpl implements IIMMarkdownAccessService {
    public static volatile IMMarkdownAccessServiceImpl LIZIZ;

    public static IMMarkdownAccessServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (IMMarkdownAccessServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMMarkdownAccessServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.chat.markdown.IIMMarkdownAccessService
    public final C1746720vRj LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new C1746720vRj(msg);
    }
}
