package com.ss.android.ugc.aweme.legoImp.task;

import Y.ACallableS414S0100000_27;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallbackListProvider;
import com.ss.android.ugc.aweme.legoImp.task.InitServiceSettingTask;
import com.ss.android.ugc.aweme.services.SettingMainServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TTSettingJSONObjectCallbackListProviderImpl implements TTSettingJSONObjectCallbackListProvider {
    public static volatile TTSettingJSONObjectCallbackListProviderImpl LIZ;

    public static TTSettingJSONObjectCallbackListProviderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TTSettingJSONObjectCallbackListProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new TTSettingJSONObjectCallbackListProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallbackListProvider
    public final List<TTSettingJSONObjectCallback> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TTSettingJSONObjectCallback() { // from class: X.0jhW
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                if (ABManager.getInstance().getBooleanValue(true, "is_async_setting", 31744, true)) {
                    Task.call(new ACallableS414S0100000_27(jSONObject, 22), ThreadPoolHelper.getIOExecutor());
                } else {
                    SettingMainServiceImpl.createSettingMainServicebyMonsterPlugin(false).tryUpdateAppSetting(jSONObject);
                    new InitServiceSettingTask().LIZ(jSONObject);
                }
            }
        });
        return arrayList;
    }
}
