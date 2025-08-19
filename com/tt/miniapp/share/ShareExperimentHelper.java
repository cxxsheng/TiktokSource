package com.tt.miniapp.share;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.util.SettingsUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShareExperimentHelper {
    public static final ShareExperimentHelper INSTANCE = new ShareExperimentHelper();
    public static final Lazy shareEntranceType$delegate = LazyKt__LazyJVMKt.lazy((ShareExperimentHelper$shareEntranceType$2) new Function0<Integer>() { // from class: com.tt.miniapp.share.ShareExperimentHelper$shareEntranceType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_share_to_story_config");
            int iOptInt = 0;
            if (settingJson != null) {
                iOptInt = settingJson.optInt("share_entrance_type", 0);
            }
            return Integer.valueOf(iOptInt);
        }
    });
    public static final Lazy shareChannelConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(283));
    public static final Lazy shareChannelBlockMpids$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(282));
    public static final Lazy shareChannelBlockCategory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(281));

    private final JSONObject getShareChannelBlockCategory() {
        return (JSONObject) shareChannelBlockCategory$delegate.getValue();
    }

    private final JSONObject getShareChannelBlockMpids() {
        return (JSONObject) shareChannelBlockMpids$delegate.getValue();
    }

    private final int getShareEntranceType() {
        return ((Number) shareEntranceType$delegate.getValue()).intValue();
    }

    public final JSONObject getShareChannelConfig() {
        return (JSONObject) shareChannelConfig$delegate.getValue();
    }

    public final boolean isSpiltEnable() {
        JSONObject hostJson = SettingsUtil.getHostJson("bdp_share_option_param_split");
        if (hostJson != null) {
            return hostJson.optBoolean("enable");
        }
        return false;
    }

    public final boolean isVideoMountCheckTalentEnable() {
        JSONObject hostJson = SettingsUtil.getHostJson("bdp_share_option_param_split");
        if (hostJson == null) {
            return true;
        }
        return hostJson.optBoolean("video_mount_check_talent", true);
    }

    public final boolean isShareToDailyEnable(int i) {
        if ((getShareEntranceType() & i) == i) {
            return true;
        }
        return false;
    }

    public final ArrayList<String> getBlockChannels(String str, JSONArray jSONArray) {
        JSONObject shareChannelBlockCategory;
        JSONObject shareChannelBlockMpids;
        JSONArray jSONArrayOptJSONArray;
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null && (shareChannelBlockMpids = getShareChannelBlockMpids()) != null && shareChannelBlockMpids.has(str)) {
            JSONObject shareChannelBlockMpids2 = getShareChannelBlockMpids();
            if (shareChannelBlockMpids2 != null && (jSONArrayOptJSONArray = shareChannelBlockMpids2.optJSONArray(str)) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
            }
        } else if (jSONArray != null && (shareChannelBlockCategory = getShareChannelBlockCategory()) != null) {
            int length2 = jSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String categoryItem = jSONArray.optString(i2);
                while (true) {
                    if (TextUtils.isEmpty(categoryItem)) {
                        break;
                    }
                    JSONArray jSONArrayOptJSONArray2 = shareChannelBlockCategory.optJSONArray(categoryItem);
                    if (jSONArrayOptJSONArray2 != null) {
                        int length3 = jSONArrayOptJSONArray2.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            arrayList.add(jSONArrayOptJSONArray2.optString(i3));
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue(categoryItem, "categoryItem");
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) categoryItem, Constants.ACCEPT_TIME_SEPARATOR_SP, 0, false, 6, (Object) null);
                        if (iLastIndexOf$default >= 0) {
                            categoryItem = categoryItem.substring(0, iLastIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(categoryItem, "substring(...)");
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
