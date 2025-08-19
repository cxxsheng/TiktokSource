package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public interface ISingleChatAtApi extends ExposeApi {
    void addAIMention(Function1<? super ChatBot, Boolean> function1, String str, Consumer<List<SingleChatAIMember>> consumer, Consumer<Throwable> consumer2);

    boolean canFullScreenChange();

    void dismiss(boolean z);

    Observable<IMMember> getPetAIMentionUser(Message message, String str);

    boolean isShowing();

    void setShowing(boolean z);

    void show(int i);
}
