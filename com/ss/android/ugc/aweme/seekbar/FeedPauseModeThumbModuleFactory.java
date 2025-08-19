package com.ss.android.ugc.aweme.seekbar;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeKeyFrameAB;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedPauseModeThumbModuleFactory implements IFeedPauseModeBizModuleFactory {
    public static FeedPauseModeThumbModuleFactory LJJIIJ() {
        return new FeedPauseModeThumbModuleFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final IFeedPauseModeBizModule createModule() {
        return new IFeedPauseModeBizModule() { // from class: X.03bq
            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final InterfaceC904903Yu LIZLLL() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.ModuleName name() {
                return IFeedPauseModeBizModule.ModuleName.KEY_FRAMES;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.PositionType position() {
                return IFeedPauseModeBizModule.PositionType.BOTTOM_BAR;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final C03XX LIZJ() {
                return new FeedPauseModeThumbPresenter();
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0977, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return viewInflate;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final boolean LIZIZ(VideoItemParams params) {
                Aweme aweme;
                Video video;
                List<JsonElement> videoThumbs;
                JsonElement jsonElement;
                String string;
                Aweme aweme2;
                Integer num;
                Intrinsics.checkNotNullParameter(params, "params");
                if (C21629519e6.LJJLIIJ(params.getAweme()) && (aweme = params.getAweme()) != null && (video = aweme.getVideo()) != null && (videoThumbs = video.getVideoThumbs()) != null && videoThumbs.size() != 0 && (jsonElement = videoThumbs.get(0)) != null && (string = jsonElement.toString()) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        if (!TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObject, "img_url"))) {
                            int i = JSONObjectProtectorUtils.getInt(jSONObject, "img_x_size");
                            int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "img_y_size");
                            if (i > 0 && i2 > 0 && (aweme2 = params.getAweme()) != null && (num = aweme2.duration) != null && num.intValue() >= 30000) {
                                return true;
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.see.FeedPauseModeThumbModule", "hasThumb", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final boolean LJJII(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Lazy lazy = FeedPauseModeKeyFrameAB.LIZ;
        return ((Boolean) FeedPauseModeKeyFrameAB.LIZ.getValue()).booleanValue();
    }
}
