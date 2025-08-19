package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge;

import X.C1847130y3g;
import X.C1847140y3h;
import X.C579520MhP;
import X.C580400Mip;
import X.C580430Mis;
import X.C580450Miu;
import X.C580520Mj1;
import X.InterfaceC2397151Ily;
import com.bytedance.im.core.exp.ImCopyShareMergeABManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine4;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewMergeMsgSendSlice implements SendSliceFactory<ShareMergeContent> {
    public static volatile boolean LIZLLL;
    public static volatile NewMergeMsgSendSlice LJ;
    public final C580450Miu LIZ = C580450Miu.LIZ;
    public final C580400Mip LIZIZ = C580400Mip.LIZ;
    public final C580430Mis LIZJ = C580430Mis.LIZ;

    public static NewMergeMsgSendSlice LJ() {
        if (LJ == null) {
            synchronized (NewMergeMsgSendSlice.class) {
                if (LJ == null) {
                    LJ = new NewMergeMsgSendSlice();
                }
            }
        }
        return LJ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<ShareMergeContent>, C579520MhP<ShareMergeContent>> LIZLLL() {
        C1847140y3h first = C1847140y3h.LIZ;
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent>>");
        C580400Mip backend = this.LIZIZ;
        C580450Miu backend2 = this.LIZ;
        C580430Mis backend3 = this.LIZJ;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(backend2, "backend2");
        Intrinsics.checkNotNullParameter(backend3, "backend3");
        return new PipeLineBackendPipeLine4(first, backend, backend2, backend3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        ShareMergeContent shareMergeContent;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        ImCopyShareMergeABManager.ShareMergeRefactorConfig shareMergeRefactorConfig = C580520Mj1.LIZ;
        if (!C580520Mj1.LIZIZ) {
            return false;
        }
        T t2 = content.LIZ;
        if (!(t2 instanceof ShareMergeContent) || (shareMergeContent = (ShareMergeContent) t2) == null || !shareMergeContent.isCopy()) {
            return false;
        }
        return !shareMergeContent.isCopyReady();
    }
}
