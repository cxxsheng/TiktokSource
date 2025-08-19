package com.tt.miniapp.reader;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.reader.model.NovelDataApiResult;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IBdpReaderService extends IBdpService {
    StatefulNativeComponent createComponent(MiniAppContext miniAppContext);

    NovelDataApiResult deleteNovelData(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4);

    void deleteSharedPreferences(String str);

    boolean isSupportReader();

    NovelDataApiResult readNovelData(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, JSONObject jSONObject);

    NovelDataApiResult writeNovelData(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2);
}
