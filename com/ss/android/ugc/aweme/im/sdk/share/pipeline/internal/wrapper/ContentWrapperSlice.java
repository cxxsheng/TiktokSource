package com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.wrapper;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ContentWrapperSlice extends AbstractC579130Mgm<BaseContent> {
    public static volatile ContentWrapperSlice LIZIZ;

    public static ContentWrapperSlice LJI() {
        if (LIZIZ == null) {
            synchronized (ContentWrapperSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ContentWrapperSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Object obj = input.getExtras().get("share_cur_content");
        if (obj instanceof BaseContent) {
            return (BaseContent) obj;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        try {
            return input.getExtras().get("share_cur_content") instanceof BaseContent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pip1.in.wr.con63", "res5", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return false;
        }
    }
}
