package com.ss.android.ugc.aweme.video.util;

import X.C030N;
import X.C1760580vo5;
import X.C19315810an;
import X.C19929112rW;
import X.C20101313eC;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplier;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class VideoFeatureSupplier implements IVideoFeatureSupplier {
    @Override // com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplier
    public Map<String, Object> getVideoFeature(String str, Object obj) throws JSONException {
        Aweme awemeById;
        String uid;
        int i;
        int i2;
        PortraitType portraitType;
        boolean z;
        boolean z2;
        String strLIZIZ;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (obj instanceof Aweme) {
            C20101313eC.LIZ("TAG_video_model", "use aweme from businessContext, sourceId = " + str);
            awemeById = (Aweme) obj;
        } else {
            C20101313eC.LIZ("TAG_video_model", "use aweme from aweme service, sourceId = " + str);
            awemeById = AwemeService.LJIJI().getAwemeById(str);
        }
        if (awemeById == null) {
            return linkedHashMap;
        }
        linkedHashMap.put("is_follow", Integer.valueOf(C19315810an.LIZIZ(awemeById.getAuthor()) ? 1 : 0));
        linkedHashMap.put("is_followed", Integer.valueOf(C19315810an.LJIIJ(awemeById.getAuthor()) ? 1 : 0));
        User author = awemeById.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(curUserId)) {
            linkedHashMap.put("is_my", Integer.valueOf(Intrinsics.areEqual(uid, curUserId) ? 1 : 0));
        }
        linkedHashMap.put("aweme_t", Integer.valueOf(awemeById.getAwemeType()));
        boolean zIsEcomAweme = awemeById.isEcomAweme();
        if (awemeById.isLifeItem) {
            i = 2;
        } else {
            i = 0;
        }
        int i3 = (zIsEcomAweme ? 1 : 0) | i;
        if (awemeById.isSeriesAweme()) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        linkedHashMap.put("content_t", Integer.valueOf(i3 | i2));
        if (PlayerSettingCenter.getScPortraitsConfig().LIZLLL()) {
            C030N scPortraitsConfig = PlayerSettingCenter.getScPortraitsConfig();
            String strLIZ = scPortraitsConfig.LIZ();
            int iLIZIZ = scPortraitsConfig.LIZIZ();
            List<String> listLIZJ = scPortraitsConfig.LIZJ();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("group_id", awemeById.getAid());
                if (iLIZIZ != 1) {
                    if (iLIZIZ != 2) {
                        portraitType = PortraitType.ALL;
                    } else {
                        portraitType = PortraitType.VIDEO;
                    }
                } else {
                    portraitType = PortraitType.USER;
                }
                PortraitCenterService.LJIIJ.getClass();
                ConcurrentHashMap<String, C1760580vo5> concurrentHashMapLJIIJ = C19929112rW.LIZ().LJIIJ(strLIZ, portraitType, jSONObject);
                if (concurrentHashMapLJIIJ != null && (!concurrentHashMapLJIIJ.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (listLIZJ != null && (!listLIZJ.isEmpty())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        for (Map.Entry<String, C1760580vo5> entry : concurrentHashMapLJIIJ.entrySet()) {
                            String key = entry.getKey();
                            C1760580vo5 value = entry.getValue();
                            if (value != null && (strLIZIZ = value.LIZIZ()) != null) {
                                if (strLIZIZ.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && listLIZJ.contains(key)) {
                                    linkedHashMap.put(key, strLIZIZ);
                                }
                            }
                            C20101313eC.LIZ("TAG_video_model", "videoId = " + awemeById.getAid() + ", video meta info key =" + key + " ,value = " + value + ' ');
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.uti.VideoFeatureSupplier", "getVideoFeature", "org/json/JSONException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return linkedHashMap;
    }
}
