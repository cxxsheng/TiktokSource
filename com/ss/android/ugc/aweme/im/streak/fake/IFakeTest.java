package com.ss.android.ugc.aweme.im.streak.fake;

import X.C15NO;
import com.bytedance.im.core.model.Conversation;
import java.util.List;

/* loaded from: classes54.dex */
public interface IFakeTest {
    boolean isTestConversation(long j);

    void notifyResult(Conversation conversation, List<C15NO> list);

    void start();
}
