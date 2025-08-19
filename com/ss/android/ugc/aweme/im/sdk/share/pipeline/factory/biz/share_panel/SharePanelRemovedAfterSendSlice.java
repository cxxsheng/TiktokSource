package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.share_panel;

import X.AbstractC1845060y0L;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SharePanelRemovedAfterSendSlice extends AbstractC1845060y0L<BaseContent> {
    public static volatile SharePanelRemovedAfterSendSlice LIZIZ;

    public static SharePanelRemovedAfterSendSlice LJI() {
        if (LIZIZ == null) {
            synchronized (SharePanelRemovedAfterSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SharePanelRemovedAfterSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return true;
    }

    @Override // X.AbstractC1845060y0L
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        List<IMContact> list = shareContext.LJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ImSharePanelPopoverHelper.LIZ.getClass();
            if (ImSharePanelPopoverHelper.LIZJ((IMContact) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            ImSharePanelPopoverHelper.LIZ.getClass();
            ImSharePanelPopoverHelper.LJ(arrayList);
        }
    }
}
