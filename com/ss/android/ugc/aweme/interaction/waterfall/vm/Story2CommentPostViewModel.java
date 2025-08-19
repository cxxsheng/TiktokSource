package com.ss.android.ugc.aweme.interaction.waterfall.vm;

import X.C1059750dZi;
import X.InterfaceC1051330dM8;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.interaction.waterfall.bean.Story2CommentPostStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2CommentPostViewModel extends QViewModel {
    public final MutableLiveData<C1059750dZi> a = new MutableLiveData<>();
    public final Map<String, C1059750dZi> b = new LinkedHashMap();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(542));
    public Function0<? extends View> e;

    public final InterfaceC1051330dM8 Yk1() {
        return (InterfaceC1051330dM8) this.d.getValue();
    }

    public final boolean Zk1(Comment comment) {
        Story2CommentPostStatus story2CommentPostStatus;
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1059750dZi c1059750dZi = (C1059750dZi) ((LinkedHashMap) this.b).get(comment.getFakeId());
        if (c1059750dZi != null) {
            story2CommentPostStatus = c1059750dZi.LIZIZ;
        } else {
            story2CommentPostStatus = null;
        }
        if (story2CommentPostStatus == Story2CommentPostStatus.STATUS_FAILED) {
            return true;
        }
        return false;
    }

    public final boolean al1(Comment comment) {
        Story2CommentPostStatus story2CommentPostStatus;
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1059750dZi c1059750dZi = (C1059750dZi) ((LinkedHashMap) this.b).get(comment.getFakeId());
        if (c1059750dZi != null) {
            story2CommentPostStatus = c1059750dZi.LIZIZ;
        } else {
            story2CommentPostStatus = null;
        }
        if (story2CommentPostStatus == Story2CommentPostStatus.STATUS_RETRY) {
            return true;
        }
        return false;
    }
}
