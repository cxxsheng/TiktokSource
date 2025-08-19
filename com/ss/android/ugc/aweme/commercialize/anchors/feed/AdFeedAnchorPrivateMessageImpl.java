package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import X.C1075290dym;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AdFeedAnchorPrivateMessageImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorPrivateMessageImpl c;

    public static AdFeedAnchorPrivateMessageImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorPrivateMessageImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorPrivateMessageImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10025;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor, com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        super.LJIIZILJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        String strOptString = null;
        try {
            String str = anchorInfo.extra;
            if (str != null) {
                objCreateFailure = new JSONObject(str);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.f.adf5", "bimedis5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suffix_info");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("text");
            }
            String strOptString2 = jSONObject.optString("poi_distance");
            boolean zOptBoolean = jSONObject.optBoolean("is_same_city");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content:");
            sb.append(strOptString);
            sb.append(",poi_distance:");
            sb.append(strOptString2);
            sb.append(",is_same_city:");
            sb.append(zOptBoolean);
            linkedHashMap.put("distance", StringBuilderCache.release(sb));
            C1075290dym.LJ(10025, "othershow", videoItemParams, anchorInfo, "anchor", "distance", linkedHashMap);
        }
    }
}
