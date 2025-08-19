package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.file;

import X.C1847130y3g;
import X.C1847140y3h;
import X.C579520MhP;
import X.C580100MiL;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadFileSlice implements SendSliceFactory<FileContent> {
    public static volatile UploadFileSlice LIZ;

    public static UploadFileSlice LJ() {
        if (LIZ == null) {
            synchronized (UploadFileSlice.class) {
                if (LIZ == null) {
                    LIZ = new UploadFileSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<FileContent>, C579520MhP<FileContent>> LIZLLL() {
        C1847140y3h c1847140y3h = C1847140y3h.LIZ;
        Intrinsics.checkNotNull(c1847140y3h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent>>");
        return C580100MiL.LIZ(c1847140y3h, new MonitorPipeLine<C579520MhP<FileContent>, C579520MhP<FileContent>>() { // from class: X.0MiH
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<FileContent>> LIZLLL(C579520MhP<FileContent> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<FileContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Iterator it = ((ArrayList) C1748520vUd.LJ(shareContext.LJ)).iterator();
                while (it.hasNext()) {
                    C1754270vdu.LIZIZ().LJJIJLIJ((String) it.next(), (FileContent) input.LIZ, shareContext.LIZ);
                }
                Observable<C579520MhP<FileContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return content.LIZ instanceof FileContent;
    }
}
