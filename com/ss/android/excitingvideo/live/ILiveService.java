package com.ss.android.excitingvideo.live;

import X.C21484718vq;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.RawLive;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ILiveService {
    ILiveMessageManager createCustomSceneMessageManager(Context context, long j, String str, Map<String, String> map);

    View createLivePlayerView(Context context, JSONObject jSONObject);

    boolean isLiveAvailable();

    boolean openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject, ILiveStatusListener iLiveStatusListener, List<? extends IJsBridgeMethod> list, View view);

    void preloadPreviewStream(C21484718vq c21484718vq, RawLive rawLive);

    void sendEvent2Live(String str, JSONObject jSONObject);

    public static final class DefaultImpls {
        public static ILiveMessageManager createCustomSceneMessageManager(ILiveService iLiveService, Context context, long j, String str, Map<String, String> map) {
            return null;
        }

        public static View createLivePlayerView(ILiveService iLiveService, Context context, JSONObject jSONObject) {
            return null;
        }

        public static void preloadPreviewStream(ILiveService iLiveService, C21484718vq liveRoom, RawLive rawLive) {
            Intrinsics.checkNotNullParameter(liveRoom, "liveRoom");
            Intrinsics.checkNotNullParameter(rawLive, "rawLive");
        }

        public static void sendEvent2Live(ILiveService iLiveService, String event, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        public static /* synthetic */ boolean openLive$default(ILiveService iLiveService, Activity activity, LiveAd liveAd, JSONObject jSONObject, ILiveStatusListener iLiveStatusListener, List list, View view, int i, Object obj) {
            List list2 = list;
            ILiveStatusListener iLiveStatusListener2 = iLiveStatusListener;
            JSONObject jSONObject2 = jSONObject;
            if (obj == null) {
                View view2 = null;
                if ((i & 4) != 0) {
                    jSONObject2 = null;
                }
                if ((i & 8) != 0) {
                    iLiveStatusListener2 = null;
                }
                if ((i & 16) != 0) {
                    list2 = null;
                }
                if ((i & 32) == 0) {
                    view2 = view;
                }
                return iLiveService.openLive(activity, liveAd, jSONObject2, iLiveStatusListener2, list2, view2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openLive");
        }
    }
}
