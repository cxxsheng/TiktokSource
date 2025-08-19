package com.tt.miniapphost.ad.flow.domain.model;

import com.bytedance.android.ad.rewarded.api.OnJsEventListener;
import com.tt.miniapp.ad.model.AbsFlowAdResult;

/* loaded from: classes40.dex */
public interface OnFlowAdResult extends OnJsEventListener {
    void onFail(AbsFlowAdResult.Source source, Integer num, String str);

    void onSuccess(FlowAdResult flowAdResult);
}
