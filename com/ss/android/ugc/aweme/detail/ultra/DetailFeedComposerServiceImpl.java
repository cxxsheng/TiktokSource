package com.ss.android.ugc.aweme.detail.ultra;

import com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailFeedComposerServiceImpl implements IDetailFeedComposerService {
    public static volatile DetailFeedComposerServiceImpl LIZ;

    public static DetailFeedComposerServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DetailFeedComposerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedComposerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.ultra.IDetailFeedComposerService
    public final UltraOperatorWrapper LIZIZ(Function1 operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        return new UltraOperatorWrapper(operator);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011d  */
    @Override // com.ss.android.ugc.aweme.detail.ultra.IDetailFeedComposerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl LIZ(com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams r11, kotlin.jvm.functions.Function2 r12) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.DetailFeedComposerServiceImpl.LIZ(com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams, kotlin.jvm.functions.Function2):com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
    }
}
