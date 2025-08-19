package com.ss.android.ecom.pigeon.conv.store;

import X.InterfaceC1099990ecc;
import com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import java.util.List;

/* loaded from: classes19.dex */
public interface IConvStore<CONV_TYPE extends IConversationModel> {
    void LIZ(IConvListObserver<? super CONV_TYPE> iConvListObserver);

    void LIZIZ(IConvListObserver<? super CONV_TYPE> iConvListObserver);

    List<CONV_TYPE> LIZJ(int i);

    CONV_TYPE LIZLLL(IMProxyConversation iMProxyConversation);

    void LJ(InterfaceC1099990ecc interfaceC1099990ecc);

    List<CONV_TYPE> getAllConversation();

    CONV_TYPE getConversation(String str);

    int getInboxType();

    void onDestroy();

    void onStart();
}
