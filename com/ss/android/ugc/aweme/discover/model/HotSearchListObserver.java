package com.ss.android.ugc.aweme.discover.model;

import X.C02G0;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes.dex */
public class HotSearchListObserver implements Observer<C02G0<String, Object>> {
    public IHotSearchListListener listener;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C02G0 c02g0 = (C02G0) obj;
        if (this.listener != null && c02g0 != null) {
            String str = (String) c02g0.LIZ("key_operated_search_list");
            c02g0.LIZ("key_operated_real_search_word");
            c02g0.LIZ("key_log_pb");
            if (ABManager.getInstance().getIntValue(true, "search_carousel", 31744, 0) == 1) {
                if (!TextUtils.isEmpty(str)) {
                    this.listener.LIZ();
                    return;
                }
                IHotSearchListListener iHotSearchListListener = this.listener;
                c02g0.LIZ("key_hot_search_list");
                c02g0.LIZ("ad_search_list");
                iHotSearchListListener.LIZIZ();
                return;
            }
            this.listener.LIZ();
        }
    }
}
