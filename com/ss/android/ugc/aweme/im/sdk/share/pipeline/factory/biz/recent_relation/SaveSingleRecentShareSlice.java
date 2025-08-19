package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.recent_relation;

import X.AbstractC1845060y0L;
import X.C1847130y3g;
import X.C579520MhP;
import Y.ACallableS423S0100000_36;
import bolts.Task;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SaveSingleRecentShareSlice extends AbstractC1845060y0L<BaseContent> {
    public static volatile SaveSingleRecentShareSlice LIZIZ;

    public static SaveSingleRecentShareSlice LJI() {
        if (LIZIZ == null) {
            synchronized (SaveSingleRecentShareSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SaveSingleRecentShareSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC1845060y0L
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        IMChatShareHelper iMChatShareHelper = IMChatShareHelper.LIZ;
        List<IMContact> list = shareContext.LJ;
        iMChatShareHelper.getClass();
        Task.call(new ACallableS423S0100000_36(list, 19), ImThreadManager.LJFF());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        IMContact.UserSource userSource;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (shareContext.LJ.size() != 1) {
            return false;
        }
        IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(shareContext.LJ, 0);
        if (iMContact != null) {
            userSource = iMContact.getUserSource();
        } else {
            userSource = null;
        }
        if (userSource == IMContact.UserSource.Flow) {
            return false;
        }
        return true;
    }
}
