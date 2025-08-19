package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge;

import X.C1743640vMl;
import X.C1847130y3g;
import X.C1847140y3h;
import X.C579220Mgv;
import X.C579520MhP;
import X.C580520Mj1;
import X.InterfaceC2397151Ily;
import com.bytedance.im.core.exp.ImCopyShareMergeABManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine3;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewMergeMsgCopyReadySendSlice implements SendSliceFactory<ShareMergeContent> {
    public static volatile NewMergeMsgCopyReadySendSlice LIZIZ;
    public final C579220Mgv LIZ = new InterfaceC2397151Ily<C579520MhP<ShareMergeContent>, C579520MhP<ShareMergeContent>>() { // from class: X.0Mgv
        @Override // X.InterfaceC2397151Ily
        public final Observable<C579520MhP<ShareMergeContent>> LIZ(C579520MhP<ShareMergeContent> c579520MhP, C1847130y3g shareContext) {
            C579520MhP<ShareMergeContent> input = c579520MhP;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            String string = shareContext.LIZJ.getExtras().getString("a:mr_share_send_id");
            if (string != null) {
                input.LIZIZ.put("a:mr_share_send_id", string);
            }
            Observable<C579520MhP<ShareMergeContent>> observableJust = Observable.just(input);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
    };

    public static NewMergeMsgCopyReadySendSlice LJ() {
        if (LIZIZ == null) {
            synchronized (NewMergeMsgCopyReadySendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NewMergeMsgCopyReadySendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<ShareMergeContent>, C579520MhP<ShareMergeContent>> LIZLLL() {
        C579220Mgv first = this.LIZ;
        C1847140y3h backend = C1847140y3h.LIZ;
        Intrinsics.checkNotNull(backend, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent>>");
        C1743640vMl backend2 = C1743640vMl.LIZ;
        Intrinsics.checkNotNull(backend2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent>>");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(backend2, "backend2");
        return new PipeLineBackendPipeLine3(first, backend, backend2);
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
        if (!(t2 instanceof ShareMergeContent) || (shareMergeContent = (ShareMergeContent) t2) == null) {
            return false;
        }
        return shareMergeContent.isCopyReady();
    }
}
