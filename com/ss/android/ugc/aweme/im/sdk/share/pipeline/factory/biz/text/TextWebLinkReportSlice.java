package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.text;

import X.AbstractC1845090y0O;
import X.C1723450uqC;
import X.C1748520vUd;
import X.C1847130y3g;
import X.C1854550yFe;
import X.C20848916bU;
import X.C579520MhP;
import android.util.Pair;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextWebLinkReportSlice extends AbstractC1845090y0O<TextContent> {
    public static volatile TextWebLinkReportSlice LIZIZ;

    public static TextWebLinkReportSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (TextWebLinkReportSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TextWebLinkReportSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return input.LIZ instanceof TextContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(final C579520MhP<TextContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        shareContext.LJFF.add(new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.text.TextWebLinkReportSlice$effect$1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                T t2 = input.LIZ;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent");
                Pair<Boolean, Integer> pairLJFF = C20848916bU.LJFF(((TextContent) t2).getText());
                Iterator<T> it = contractList.iterator();
                while (it.hasNext()) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(C1748520vUd.LIZLLL((IMContact) it.next()));
                    Object second = pairLJFF.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    int iIntValue = ((Number) second).intValue();
                    Object first = pairLJFF.first;
                    Intrinsics.checkNotNullExpressionValue(first, "first");
                    C1854550yFe.LLD(iIntValue, conversationLJII, ((Boolean) first).booleanValue());
                }
            }
        });
    }
}
