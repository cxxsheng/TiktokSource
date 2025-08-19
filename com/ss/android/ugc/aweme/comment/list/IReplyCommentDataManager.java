package com.ss.android.ugc.aweme.comment.list;

import X.AbstractC1045160dCB;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;

/* loaded from: classes18.dex */
public interface IReplyCommentDataManager {

    public static final class DefaultImpls {
        public static ICommentItem getFirstLevelCommentItem(IReplyCommentDataManager iReplyCommentDataManager, String str) {
            return null;
        }
    }

    Comment Ba0(String str);

    boolean Bt(String str, String str2);

    int L21(String str);

    String Mu();

    List<Comment> QH(String str);

    AbstractC1045160dCB Tc1();

    void db0();

    void eM0();

    ICommentItem fw(String str);

    List<ICommentItem> getAdapterData();

    void qk0(int i);

    void u40(int i, String str);

    int wU0(String str);

    List<Comment> yk1();

    void yq(String str);
}
