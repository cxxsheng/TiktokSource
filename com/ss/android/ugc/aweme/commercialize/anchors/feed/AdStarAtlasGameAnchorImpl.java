package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS485S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AdStarAtlasGameAnchorImpl extends BaseAdFeedAnchor {
    public static volatile AdStarAtlasGameAnchorImpl c;

    public static AdStarAtlasGameAnchorImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdStarAtlasGameAnchorImpl.class) {
                if (c == null) {
                    c = new AdStarAtlasGameAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10018;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor, com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String extra;
        String id;
        String strOptString;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        super.LJIIZILJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        AnchorInfo anchorInfo2 = videoItemParams.getAweme().getAnchorInfo();
        String str = null;
        if (anchorInfo2 != null) {
            extra = anchorInfo2.getExtra();
        } else {
            extra = null;
        }
        AnchorInfo anchorInfo3 = videoItemParams.getAweme().getAnchorInfo();
        if (anchorInfo3 != null) {
            id = anchorInfo3.getId();
        } else {
            id = null;
        }
        AFLambdaS485S0000000_27 aFLambdaS485S0000000_27 = AFLambdaS485S0000000_27.get$arr$(1);
        String str2 = "";
        try {
            jSONArray = new JSONArray(new JSONObject(extra).optString("simple_game_info_msg", ""));
        } catch (Throwable th) {
            th = th;
            strOptString = "";
        }
        if (jSONArray.length() > 0) {
            int length = jSONArray.length();
            String str3 = "";
            strOptString = "";
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("game_attr", "{}"));
                    boolean zAreEqual = Intrinsics.areEqual(jSONObject2.optString("game_platform", ""), "2");
                    if (Intrinsics.areEqual(jSONObject.optString("game_id", ""), id)) {
                        String strOptString2 = jSONObject2.optString("open_schema", "");
                        if (zAreEqual) {
                            strOptString = jSONObject2.optString("game_name", "");
                            str3 = id;
                            str = strOptString2;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = str3;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.f.ads28", "ifhamiga", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    str3 = str2;
                    if (str != null) {
                        return;
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                aFLambdaS485S0000000_27.invoke(str3, strOptString, str);
            }
        }
    }
}
