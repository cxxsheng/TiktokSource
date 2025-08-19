package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single;

import X.C1AK7;
import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes6.dex */
public interface ISingleServiceCombineLogic extends ExposeApi {
    void checkConversation();

    C1AK7<IMUser> getUpdateUserRemoteLiveData();

    boolean isInputMenuShow();

    void onStrangerViewHolderAttach(Context context, Message message, boolean z);

    Boolean shouldMenuShowReport(Context context, boolean z);

    Boolean showReportWarningIfShould(Context context, Message message, View view);
}
