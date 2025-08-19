package com.ss.android.ecom.pigeon.conv.datasource;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCreateModel;
import java.util.List;

/* loaded from: classes19.dex */
public interface IConvDataSource<CONV_TYPE> {
    List<CONV_TYPE> LIZ(boolean z, boolean z2);

    void createConversation(IMConversationCreateModel iMConversationCreateModel, IOperationCallback<? super CONV_TYPE> iOperationCallback);

    void destroy();

    void fetchConversationInfo(String str, String str2, IOperationCallback<? super CONV_TYPE> iOperationCallback);

    CONV_TYPE getConversationByID(String str);

    boolean hasData();

    void setObserver(IConvListObserver<? super CONV_TYPE> iConvListObserver);

    void start();

    public static final class DefaultImpls {
        public static /* synthetic */ List getConversationList$default(IConvDataSource iConvDataSource, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                if ((i & 2) != 0) {
                    z2 = false;
                }
                return iConvDataSource.LIZ(z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConversationList");
        }
    }
}
