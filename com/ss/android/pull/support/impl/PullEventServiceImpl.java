package com.ss.android.pull.support.impl;

import X.C450450Hei;
import X.C450470Hek;
import X.InterfaceC451830Hgw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.push.interfaze.AbProvider;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PullEventServiceImpl extends BaseJson implements InterfaceC451830Hgw {
    @Override // X.InterfaceC451830Hgw
    public void onRedBadgeNotShownEvent(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "last_not_shown_red_badge_day_interval_from_cur", i);
        add(jSONObject, "pull_version", ((C450450Hei) C450450Hei.LIZ()).LJI().version);
        LJJ("red_badge_show_failed", jSONObject);
    }

    public final void LJJ(String str, JSONObject jSONObject) throws JSONException {
        String abVersion;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        AbProvider abProvider = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mAbProvider;
        String str2 = "";
        if (abProvider == null) {
            abVersion = "";
        } else {
            abVersion = abProvider.getAbVersion();
        }
        add(jSONObject, "ab_version", ((C450450Hei) C450450Hei.LIZ()).LJ().getAbVersion());
        if (!TextUtils.isEmpty(abVersion)) {
            str2 = abVersion;
        }
        add(jSONObject, "ab_version_libra", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[on event] event name is ");
        sb.append(str);
        sb.append(" params is ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C450470Hek.LIZIZ("PullEventServiceImpl", StringBuilderCache.release(sb));
        PushServiceManager.get().getIAllianceService().onEventV3WithHttp(false, str, jSONObject);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullStartEvent(long j, long j2, int i, int i2, String str, int i3) throws JSONException {
        onPullStartEvent(j, j2, i, i2, str, i3, null, null);
    }

    public final void LJJIII(JSONObject jSONObject, long j, int i, String str, int i2, int i3, int i4, int i5) throws JSONException {
        add(jSONObject, "pull_id", j);
        add(jSONObject, "badge_number", i);
        add(jSONObject, "show_type", str);
        add(jSONObject, "is_foreground", i2);
        add(jSONObject, "is_active", i3);
        add(jSONObject, "scene_id", i4);
        add(jSONObject, "trigger_type", i5);
        add(jSONObject, "pull_version", ((C450450Hei) C450450Hei.LIZ()).LJI().version);
        LJJ("red_badge_show", jSONObject);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullStartEvent(long j, long j2, int i, int i2, String str, int i3, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "pull_id", j);
        add(jSONObject, "request_id", j2);
        add(jSONObject, "is_request", i2);
        add(jSONObject, MiPushCommandMessage.KEY_REASON, str);
        add(jSONObject, "scene_id", i);
        add(jSONObject, "is_active", i3);
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, Scene.SCENE_SERVICE, str2);
            if (!TextUtils.isEmpty(str3)) {
                add(jSONObject, "branch_scene", str3);
            }
        }
        add(jSONObject, "pull_version", ((C450450Hei) C450450Hei.LIZ()).LJI().version);
        LJJ("pull_start", jSONObject);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullRequestEvent(long j, long j2, int i, int i2, int i3, int i4, int i5, String str, String str2) throws JSONException {
        LJJI(null, j, j2, i, i2, i3, i4, i5, str, str2);
    }

    @Override // X.InterfaceC451830Hgw
    public void onRedBadgeShowEvent(long j, int i, String str, int i2, int i3, int i4, int i5, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, Scene.SCENE_SERVICE, str2);
            if (!TextUtils.isEmpty(str3)) {
                add(jSONObject, "branch_scene", str3);
            }
        }
        LJJIII(jSONObject, j, i, str, i2, i3, i4, i5);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullRequestResultEvent(long j, int i, int i2, int i3, String str, int i4, int i5, int i6, String str2, String str3) throws JSONException {
        LJJII(null, j, i, i2, i3, str, i4, i5, i6, str2, str3);
    }

    @Override // X.InterfaceC451830Hgw
    public void onRedBadgeShowEvent(long j, long j2, int i, long j3, int i2, String str, int i3, int i4, int i5, int i6) throws JSONException {
        onRedBadgeShowEvent(j, j2, i, j3, i2, str, i3, i4, i5, i6, null, null);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullRequestEvent(long j, long j2, String str, String str2, long j3, int i, int i2, int i3, int i4, int i5) throws JSONException {
        onPullRequestEvent(j, j2, str, str2, j3, i, i2, i3, i4, i5, null, null);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullRequestResultEvent(long j, long j2, String str, int i, int i2, int i3, String str2, int i4, int i5, int i6) throws JSONException {
        onPullRequestResultEvent(j, j2, str, i, i2, i3, str2, i4, i5, i6, null, null);
    }

    public final void LJJI(final JSONObject jSONObject, long j, long j2, int i, int i2, int i3, int i4, int i5, String str, String str2) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        add(jSONObject, "pull_id", j);
        add(jSONObject, "client_time", j2);
        add(jSONObject, "is_foreground", i);
        add(jSONObject, "is_active", i2);
        add(jSONObject, "scene_id", i3);
        add(jSONObject, "trigger_type", i4);
        add(jSONObject, "api_strategy", i5);
        if (!TextUtils.isEmpty(str)) {
            add(jSONObject, Scene.SCENE_SERVICE, str);
            if (!TextUtils.isEmpty(str2)) {
                add(jSONObject, "branch_scene", str2);
            }
        }
        add(jSONObject, "pull_version", ((C450450Hei) C450450Hei.LIZ()).LJI().version);
        PushServiceManager.get().getPushExternalService().getClientFeatureService().getClientFeatureAsync(new IFeatureCallBack() { // from class: com.ss.android.pull.support.impl.PullEventServiceImpl.1
            @Override // com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack
            public void onFeatureCallBack(JSONObject jSONObject2) throws JSONException {
                if (jSONObject2 != null) {
                    PullEventServiceImpl.this.add(jSONObject, "client_feature", jSONObject2);
                }
                PullEventServiceImpl.this.LJJ("pull_request", jSONObject);
            }
        }, "event_pull_request");
    }

    @Override // X.InterfaceC451830Hgw
    public void onRedBadgeShowEvent(long j, int i, String str, int i2, int i3, int i4, int i5, String str2, String str3, int i6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, Scene.SCENE_SERVICE, str2);
            if (!TextUtils.isEmpty(str3)) {
                add(jSONObject, "branch_scene", str3);
            }
        }
        add(jSONObject, "badge_strategy", i6);
        LJJIII(jSONObject, j, i, str, i2, i3, i4, i5);
    }

    public final void LJJII(JSONObject jSONObject, long j, int i, int i2, int i3, String str, int i4, int i5, int i6, String str2, String str3) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        add(jSONObject, "pull_id", j);
        add(jSONObject, "is_foreground", i);
        add(jSONObject, "is_active", i2);
        add(jSONObject, "result", i3);
        add(jSONObject, MiPushCommandMessage.KEY_REASON, str);
        add(jSONObject, "scene_id", i4);
        add(jSONObject, "trigger_type", i5);
        add(jSONObject, "api_strategy", i6);
        add(jSONObject, "client_time", System.currentTimeMillis());
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, Scene.SCENE_SERVICE, str2);
            if (!TextUtils.isEmpty(str3)) {
                add(jSONObject, "branch_scene", str3);
            }
        }
        add(jSONObject, "pull_version", ((C450450Hei) C450450Hei.LIZ()).LJI().version);
        LJJ("pull_request_result", jSONObject);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullRequestEvent(long j, long j2, String str, String str2, long j3, int i, int i2, int i3, int i4, int i5, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "request_id", j2);
        add(jSONObject, "last_request_time", str);
        add(jSONObject, "expect_cur_request_time", str2);
        LJJI(jSONObject, j, j3, i, i2, i3, i4, i5, str3, str4);
    }

    @Override // X.InterfaceC451830Hgw
    public void onPullRequestResultEvent(long j, long j2, String str, int i, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "request_id", j2);
        add(jSONObject, "last_request_time", str);
        LJJII(jSONObject, j, i, i2, i3, str2, i4, i5, i6, str3, str4);
    }

    @Override // X.InterfaceC451830Hgw
    public void onRedBadgeShowEvent(long j, long j2, int i, long j3, int i2, String str, int i3, int i4, int i5, int i6, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "red_badge_is_open", i);
        add(jSONObject, "rule_id", j3);
        add(jSONObject, "request_id", j2);
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, Scene.SCENE_SERVICE, str2);
            if (!TextUtils.isEmpty(str3)) {
                add(jSONObject, "branch_scene", str3);
            }
        }
        LJJIII(jSONObject, j, i2, str, i3, i4, i5, i6);
    }
}
