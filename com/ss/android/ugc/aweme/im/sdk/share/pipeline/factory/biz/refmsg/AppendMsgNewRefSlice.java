package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.refmsg;

import X.AbstractC1845090y0O;
import X.C1748690vUu;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AppendMsgNewRefSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile AppendMsgNewRefSlice LIZIZ;

    public static AppendMsgNewRefSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (AppendMsgNewRefSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AppendMsgNewRefSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        SharePackage sharePackage = shareContext.LIZJ;
        if (!(t2 instanceof RefContent) && C1748690vUu.LIZ(sharePackage.getExtras().getString("msg"))) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        TextContent textContentObtain = TextContent.obtain(shareContext.LIZJ.getExtras().getString("msg"));
        textContentObtain.isShareText = true;
        textContentObtain.setShareId(shareContext.LIZJ.getExtras().getString("share_id"));
        List<BaseContent> list = input.LIZLLL;
        Intrinsics.checkNotNull(textContentObtain);
        list.add(textContentObtain);
    }
}
