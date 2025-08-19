package com.bytedance.ug.sdk.luckycat.service;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ug.sdk.service.IUgService;
import java.util.List;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyCatLynxPopupService extends IUgService {
    @Deprecated(message = "无使用场景，BULLET融合之后不在支持")
    void closePopup(String str);

    @Deprecated(message = "无使用场景，BULLET融合之后不在支持")
    List<String> getShowingLynxPopup(Activity activity);

    boolean isPopupSchema(String str);

    boolean showPopup(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback, boolean z);

    boolean showPopup(FragmentActivity fragmentActivity, String str, JSONObject jSONObject, ILynxPopupCallback iLynxPopupCallback, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean showPopup$default(ILuckyCatLynxPopupService iLuckyCatLynxPopupService, FragmentActivity fragmentActivity, String str, JSONObject jSONObject, ILynxPopupCallback iLynxPopupCallback, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    iLynxPopupCallback = null;
                }
                if ((i & 16) != 0) {
                    z = false;
                }
                return iLuckyCatLynxPopupService.showPopup(fragmentActivity, str, jSONObject, iLynxPopupCallback, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPopup");
        }
    }
}
