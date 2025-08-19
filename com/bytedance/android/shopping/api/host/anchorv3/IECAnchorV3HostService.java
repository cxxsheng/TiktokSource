package com.bytedance.android.shopping.api.host.anchorv3;

import android.graphics.Bitmap;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECAnchorV3HostService {
    Boolean getAnchorV3FirstLiveGuide(boolean z);

    Boolean getExifPermissionEnabled();

    String getJump2ThirdPermissionDateMap(String str);

    Boolean getLiveWindowGuideVisited(boolean z);

    Integer getMainColorByPalette(Bitmap bitmap);

    String getShoppingDescString();

    String getShouldShowLawHintMap(String str);

    @Deprecated(message = "delete")
    boolean isHuaWeiFoldale();

    void notifyCollectionChanged();

    void reportBack(String str, String str2, boolean z, JSONObject jSONObject);

    public static final class DefaultImpls {
        public static /* synthetic */ void reportBack$default(IECAnchorV3HostService iECAnchorV3HostService, String str, String str2, boolean z, JSONObject jSONObject, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    jSONObject = null;
                }
                iECAnchorV3HostService.reportBack(str, str2, z, jSONObject);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportBack");
        }
    }
}
