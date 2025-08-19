package com.ss.android.ecom.pigeon.message.store;

import com.ss.android.ecom.pigeon.conv.channel.IGlobalPigeonMessageObserver;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;

/* loaded from: classes19.dex */
public interface IMsgStore<MSG_TYPE extends IMessageModel> {
    void onDestroy();

    void onStart();

    void registerGlobalMessageListener(IGlobalPigeonMessageObserver<MSG_TYPE> iGlobalPigeonMessageObserver);

    void removeGlobalMessageListener(IGlobalPigeonMessageObserver<MSG_TYPE> iGlobalPigeonMessageObserver);
}
