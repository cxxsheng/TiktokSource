package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class DataConvertKt {
    public static final String LIZ(TemplateResponseItem templateResponseItem) {
        Intrinsics.checkNotNullParameter(templateResponseItem, "<this>");
        return LIZIZ(templateResponseItem.getExtra(), "template_vid_features");
    }

    public static final String LIZIZ(String str, String str2) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return new JSONObject(str).optString(str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.mo.DataConvertKt", "parseFeatures", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final NewMvItem toNewMvItem(TemplateResponseItem templateResponseItem, int i, String mvRequestId) {
        Intrinsics.checkNotNullParameter(templateResponseItem, "<this>");
        Intrinsics.checkNotNullParameter(mvRequestId, "mvRequestId");
        if (templateResponseItem.getVideo() != null) {
            long id = templateResponseItem.getId();
            Video video = templateResponseItem.getVideo();
            Intrinsics.checkNotNull(video);
            boolean zIsCollected = templateResponseItem.isCollected();
            User author = templateResponseItem.getAuthor();
            Music music = templateResponseItem.getMusic();
            String title = templateResponseItem.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            String description = templateResponseItem.getDescription();
            if (description == null) {
                description = "";
            }
            String templateUrl = templateResponseItem.getTemplateUrl();
            if (templateUrl == null) {
                templateUrl = "";
            }
            int fragmentCount = templateResponseItem.getFragmentCount();
            long usageAmount = templateResponseItem.getUsageAmount();
            String extra = templateResponseItem.getExtra();
            if (extra == null) {
                extra = "STRING_NOT_SET";
            }
            String sdkVersion = templateResponseItem.getSdkVersion();
            if (sdkVersion == null) {
                sdkVersion = "";
            }
            int itemType = templateResponseItem.getItemType();
            String md5 = templateResponseItem.getMd5();
            String shareId = templateResponseItem.getShareId();
            String clientKey = templateResponseItem.getClientKey();
            String nleTemplateUrl = templateResponseItem.getNleTemplateUrl();
            if (nleTemplateUrl != null) {
                str = nleTemplateUrl;
            }
            CutsameDataItem cutsameDataItem = new CutsameDataItem(author, music, title, description, templateUrl, fragmentCount, usageAmount, extra, sdkVersion, itemType, md5, shareId, clientKey, str, templateResponseItem.getNleTemplateMd5(), templateResponseItem.getFreePaidTemplate(), templateResponseItem.getPaidTemplateTips(), templateResponseItem.getPaidTemplateTipsColor(), null);
            ArrayList<String> challengeIds = templateResponseItem.getChallengeIds();
            if (challengeIds == null) {
                challengeIds = new ArrayList<>();
            }
            return new NewMvItem(i, id, video, zIsCollected, null, cutsameDataItem, challengeIds, mvRequestId, false, templateResponseItem.getLokiId(), null, LIZ(templateResponseItem));
        }
        throw new IllegalArgumentException();
    }
}
