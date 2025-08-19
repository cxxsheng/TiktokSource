package com.bytedance.common.wschannel.server;

import android.content.Context;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.server.IEnableObserver;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public class MainChannelManager {
    public static volatile ChannelManager sInstance;

    public static ChannelManager inst(Context context) {
        if (sInstance == null) {
            synchronized (ChannelManager.class) {
                if (sInstance == null) {
                    sInstance = createChannelManager(context);
                }
            }
        }
        return sInstance;
    }

    public static ChannelManager createChannelManager(Context context) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("wschannel");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        ChannelKeeper channelKeeper = new ChannelKeeper();
        MainMsgHandler mainMsgHandler = new MainMsgHandler(context, channelKeeper);
        ChannelManager channelManager = new ChannelManager(context, pthreadHandlerThreadV2.getLooper(), new IWsChannelSaver() { // from class: com.bytedance.common.wschannel.server.MainChannelManager.2
            @Override // com.bytedance.common.wschannel.server.IWsChannelSaver
            public void saveWsChannels(Map<Integer, IWsApp> map) {
            }

            @Override // com.bytedance.common.wschannel.server.IWsChannelSaver
            public Map<Integer, IWsApp> loadWsChannels() {
                return Collections.emptyMap();
            }
        }, channelKeeper, mainMsgHandler, new IEnableObserver() { // from class: com.bytedance.common.wschannel.server.MainChannelManager.1
            @Override // com.bytedance.common.wschannel.server.IEnableObserver
            public boolean isEnable() {
                return true;
            }

            @Override // com.bytedance.common.wschannel.server.IEnableObserver
            public void setEnableListener(IEnableObserver.OnWsChannelEnableChangedObserver onWsChannelEnableChangedObserver) {
            }

            @Override // com.bytedance.common.wschannel.server.IEnableObserver
            public void startLoad() {
            }
        });
        mainMsgHandler.setChannelManager(channelManager);
        return channelManager;
    }
}
