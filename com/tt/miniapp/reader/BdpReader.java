package com.tt.miniapp.reader;

import com.tt.miniapp.reader.model.RenderConfig;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface BdpReader {
    public static final Companion Companion = Companion.$$INSTANCE;

    public interface Callback {
        void onFail(int i, String str);

        void onSuccess(JSONObject jSONObject);
    }

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void flipPageInHotZone(boolean z, Callback callback);

    void operateNovelContent(String str, String str2, String str3, String str4, Callback callback);

    void silentRefreshCurrentContent(String str, Callback callback);

    void updateDataComplete(String str, String str2, Callback callback);

    void updateElementConfig(String str, int i, int i2, List<? extends PageElement> list, List<GeneralElement> list2, Callback callback);

    void updateRenderConfig(RenderConfig renderConfig, Callback callback);

    void updateRenderContent(String str, String str2, int i, boolean z, Callback callback);
}
