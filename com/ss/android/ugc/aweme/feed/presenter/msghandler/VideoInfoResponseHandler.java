package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1261570ipE;
import X.C1282220jMX;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class VideoInfoResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public final String TAG = "VideoInfoResponseHandler";

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        List<Aweme> items;
        List<BitRate> bitRate;
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        try {
            JSONArray jSONArray = new JSONArray();
            FeedItemList feedItemList = c1020750cYoRequest.LIZ;
            if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                for (Aweme aweme : items) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("group_id", aweme.getAid());
                    jSONObject.put("video_user_id", aweme.authorUserId);
                    jSONObject.put("aweme_type", aweme.getAwemeType());
                    JSONArray jSONArray2 = new JSONArray();
                    Video video = aweme.getVideo();
                    if (video != null && (bitRate = video.getBitRate()) != null) {
                        for (BitRate bitRate2 : bitRate) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("video_quality", bitRate2.getQualityType());
                            jSONObject2.put("bit_rate", bitRate2.getBitRate());
                            jSONObject2.put("gear_name", bitRate2.getGearName());
                            jSONObject2.put("is_bytevc1", bitRate2.isBytevc1);
                            if (aweme.getAwemeType() == 68) {
                                jSONObject2.put("format", "mp3");
                            } else {
                                jSONObject2.put("format", bitRate2.format);
                            }
                            jSONArray2.put(jSONObject2);
                        }
                    }
                    jSONObject.put("bit_rate", jSONArray2);
                    jSONArray.put(jSONObject);
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("video_list", jSONArray);
            C1261570ipE.LJFF(C1282220jMX.LJJJJJ, System.currentTimeMillis(), jSONObject3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.vid172", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
