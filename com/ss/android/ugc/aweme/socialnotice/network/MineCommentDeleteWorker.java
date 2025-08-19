package com.ss.android.ugc.aweme.socialnotice.network;

import X.C158T;
import Y.AConsumerS135S0100000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MineCommentDeleteWorker {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BaseNotice notice) {
        Comment comment;
        Observable<BaseCommentResponse> observableError;
        Intrinsics.checkNotNullParameter(notice, "notice");
        CommentNotice commentNotice = notice.getCommentNotice();
        if (commentNotice != null && (comment = commentNotice.getComment()) != null) {
            try {
                observableError = C158T.b.deleteMineComment(comment.getCid());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.api.not4", "delmin1com1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                observableError = Observable.error(e);
            }
            observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS497S0200000_24(notice, comment, 169), 92), new AConsumerS135S0100000_48((Function1) AFLambdaS388S0000000_30.get$arr$(338), 92));
        }
    }
}
