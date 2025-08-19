package com.ss.android.ugc.aweme.goldbooster.commontaskcard;

import X.C1030560cod;
import X.C1138760fd9;
import X.C2008107n2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BubbleInfo;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class FeedTaskCarsSceneServiceImpl implements IFeedTaskGuideSceneService {
    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public boolean isUseNewFeedCardFrame() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public JSONObject getAnchorJSONObject() throws JSONException {
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        String taskKey;
        int iIntValue;
        String text;
        String strLIZ;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardClientData feedEventCardClientData2;
        BubbleInfo bubbleInfo;
        FeedEventCardInfo feedEventCardInfo3;
        FeedEventCardClientData feedEventCardClientData3;
        BubbleInfo bubbleInfo2;
        FeedEventCardInfo feedEventCardInfo4;
        FeedEventCardClientData feedEventCardClientData4;
        BubbleInfo bubbleInfo3;
        Integer position;
        FeedEventCardInfo feedEventCardInfo5;
        FeedEventCardClientData feedEventCardClientData5;
        BubbleInfo bubbleInfo4;
        Aweme aweme = FeedTaskCardCallback.j;
        String taskKey2 = null;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedEventCardClientData = feedEventCardInfo.clientData) == null || feedEventCardClientData.getBubbleInfo() == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Aweme aweme2 = FeedTaskCardCallback.j;
        if (aweme2 != null && (feedEventCardInfo5 = aweme2.feedEventCardInfo) != null && (feedEventCardClientData5 = feedEventCardInfo5.clientData) != null && (bubbleInfo4 = feedEventCardClientData5.getBubbleInfo()) != null) {
            taskKey = bubbleInfo4.getTaskKey();
        } else {
            taskKey = null;
        }
        jSONObject.put("positions", taskKey);
        Aweme aweme3 = FeedTaskCardCallback.j;
        if (aweme3 != null && (feedEventCardInfo4 = aweme3.feedEventCardInfo) != null && (feedEventCardClientData4 = feedEventCardInfo4.clientData) != null && (bubbleInfo3 = feedEventCardClientData4.getBubbleInfo()) != null && (position = bubbleInfo3.getPosition()) != null) {
            iIntValue = position.intValue();
        } else {
            iIntValue = 1;
        }
        jSONObject.put("targetPosition", iIntValue);
        Aweme aweme4 = FeedTaskCardCallback.j;
        if (aweme4 != null && (feedEventCardInfo3 = aweme4.feedEventCardInfo) != null && (feedEventCardClientData3 = feedEventCardInfo3.clientData) != null && (bubbleInfo2 = feedEventCardClientData3.getBubbleInfo()) != null) {
            text = bubbleInfo2.getText();
        } else {
            text = null;
        }
        jSONObject.put("scrollText", text);
        Aweme aweme5 = FeedTaskCardCallback.j;
        if (aweme5 != null) {
            strLIZ = C1030560cod.LIZ(aweme5);
        } else {
            strLIZ = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(strLIZ, "luckycat_tv_live_card", false, 2, null)) {
            Aweme aweme6 = FeedTaskCardCallback.j;
            if (aweme6 != null && (feedEventCardInfo2 = aweme6.feedEventCardInfo) != null && (feedEventCardClientData2 = feedEventCardInfo2.clientData) != null && (bubbleInfo = feedEventCardClientData2.getBubbleInfo()) != null) {
                taskKey2 = bubbleInfo.getTaskKey();
            }
            jSONObject.put("redirect_task_key", taskKey2);
            jSONObject.put("is_feed_redirect", true);
            return jSONObject;
        }
        jSONObject.put("is_feed_redirect", false);
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public void notifyFeedTaskCardInsert(int i) {
        C1138760fd9.LIZ(1, "start", Integer.valueOf(i), null, null, false, 56);
        EventBusWrapper.post(new C2008107n2(i));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public void registerFeedTaskCardScene(String cardKey, Function1<? super FeedGuideSceneInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FeedTaskCardCallback.h.put(cardKey, callback);
    }
}
