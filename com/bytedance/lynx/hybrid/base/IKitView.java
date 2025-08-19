package com.bytedance.lynx.hybrid.base;

import X.C593440N9f;
import android.view.View;
import com.bytedance.lynx.hybrid.param.HybridContext;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IKitView {
    void LIZ(C593440N9f c593440N9f);

    void LIZIZ(String str);

    void LIZJ(String str, Map<String, ? extends Object> map);

    void LIZLLL(List<String> list, Map<String, ? extends Object> map);

    void LJ(String str, List<? extends Object> list);

    void LJFF(String str, List<? extends Object> list);

    void LJI(List<String> list, Map<String, ? extends Object> map);

    void destroy(boolean z);

    HybridContext getHybridContext();

    void load();

    void load(String str);

    void onHide();

    void onShow();

    View realView();

    void resetData(Map<String, ? extends Object> map);

    void sendEventByJSON(String str, JSONObject jSONObject);

    void sendEventByMap(String str, Map<String, ? extends Object> map);

    void updateData(Map<String, ? extends Object> map);

    void updateDataByJson(String str);

    void updateDataWithExtra(String str, Map<String, ? extends Object> map);

    void updateGlobalPropsByIncrement(Map<String, ? extends Object> map);

    public static final class DefaultImpls {
        public static /* synthetic */ void destroy$default(IKitView iKitView, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                iKitView.destroy(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroy");
        }
    }
}
