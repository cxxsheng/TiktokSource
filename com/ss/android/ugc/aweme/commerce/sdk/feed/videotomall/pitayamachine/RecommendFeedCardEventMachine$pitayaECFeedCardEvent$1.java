package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class RecommendFeedCardEventMachine$pitayaECFeedCardEvent$1 implements Runnable {
    public static final RecommendFeedCardEventMachine$pitayaECFeedCardEvent$1 a = new RecommendFeedCardEventMachine$pitayaECFeedCardEvent$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PitayaCoreFactory.getCore("1128").registerMessageHandler("aweme_ecom_feed_card", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedCardEventMachine$pitayaECFeedCardEvent$1.1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                RecommendFeedCardEventMachine.LIZ.postValue(message);
                MutableLiveData<JSONObject> mutableLiveData = RecommendFeedCardEventMachine.LIZ;
                return null;
            }
        });
    }
}
