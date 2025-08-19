package com.ss.android.ugc.aweme.feed.model;

import X.C0G80;
import X.C1008460cEz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.feed.api.FeedSelfseeNoticeApi;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class FeedSelfseeNoticeModel extends C0G80<NoticeResponse> {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        final String str = (String) objArr[0];
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.feed.model.FeedSelfseeNoticeModel.1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return FeedSelfseeNoticeApi.LIZ.getNotice(str).get();
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.fee332", "trinot", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw ModelChecker.getCompatibleException(e);
                }
            }
        }, 0);
        return true;
    }
}
