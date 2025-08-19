package com.ss.android.ugc.aweme.im.innerstream.api;

import X.C1731570v3I;
import X.C1731580v3J;
import X.C1731640v3P;
import X.C1731660v3R;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import java.util.List;

/* loaded from: classes29.dex */
public interface IInnerStreamService {
    C1731640v3P LIZ(Message message, boolean z);

    void LIZIZ(DetailFeedRouter detailFeedRouter);

    void LIZJ(List list, Message message);

    C1731580v3J LIZLLL(Message message, Message message2, List list, boolean z, boolean z2, int[] iArr);

    C1731570v3I LJ(FragmentActivity fragmentActivity, String str, Message message, List list, boolean z, boolean z2, int[] iArr);

    C1731660v3R LJFF(int i, Message message);
}
