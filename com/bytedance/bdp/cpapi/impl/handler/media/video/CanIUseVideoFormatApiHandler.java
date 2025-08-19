package com.bytedance.bdp.cpapi.impl.handler.media.video;

import X.AbstractC2228091C2i;
import X.C2228101C2j;
import X.C2228111C2k;
import android.app.Application;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CanIUseVideoFormatApiHandler extends AbstractC2228091C2i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanIUseVideoFormatApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2228091C2i
    public final void LIZ(C2228101C2j paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Application applicationContext = this.LIZ.getApplicationContext();
        Settings settings = Settings.BDP_VIDEO_PLAYER_SETTINGS;
        if (!SettingsDAO.getJSONObject(applicationContext, settings).optBoolean("enable_H265", false)) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "API permission denied", 21101, 2, "I").build());
            return;
        }
        if (!Intrinsics.areEqual(paramParser.LIZIZ, "H.265")) {
            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid format", 20000, 99, "D").build());
            return;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(this.LIZ.getApplicationContext(), settings);
        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(\n         …PLAYER_SETTINGS\n        )");
        List<String> listOptListString = MiniAppSettingsHelper.optListString(jSONObject, "H265_block_device_list");
        RegularDeviceInfo regularDeviceInfo = ((DeviceInfoService) this.LIZ.getService(DeviceInfoService.class)).getRegularDeviceInfo();
        if (listOptListString != null && listOptListString.contains(regularDeviceInfo.getModel())) {
            C2228111C2k c2228111C2k = new C2228111C2k();
            c2228111C2k.LIZ.put("result", Boolean.FALSE);
            callbackOk(c2228111C2k.LIZ);
            return;
        }
        ((VideoService) this.LIZ.getService(VideoService.class)).getSupportFormat(new ALambdaS519S0200000_47(paramParser, this, 8), new ALambdaS895S0100000_11(this, 23));
    }
}
