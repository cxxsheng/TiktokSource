package com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.monitor;

import X.AbstractC1845090y0O;
import X.C1744080vNT;
import X.C1744120vNX;
import X.C1748520vUd;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendMessageLinkSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile SendMessageLinkSlice LIZIZ;

    public static SendMessageLinkSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (SendMessageLinkSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SendMessageLinkSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ImAbSendMessageCheckExperiment.LIZ();
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZIZ()) {
            List<IMContact> list = shareContext.LJ;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String strLIZLLL = C1748520vUd.LIZLLL((IMContact) it.next());
                if (strLIZLLL != null) {
                    arrayList.add(strLIZLLL);
                }
            }
            C1744080vNT.LIZIZ(shareContext.LIZJ, arrayList, LinkScene.SHARE_ENGINE);
        }
        C1744080vNT.LJI(shareContext.LIZJ, input.LIZ, LinkScene.SHARE_ENGINE);
        Iterator<T> it2 = input.LIZLLL.iterator();
        while (it2.hasNext()) {
            C1744080vNT.LJI(shareContext.LIZJ, it2.next(), LinkScene.SHARE_ENGINE);
        }
    }
}
