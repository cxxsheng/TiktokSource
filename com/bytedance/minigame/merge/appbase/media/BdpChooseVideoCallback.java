package com.bytedance.minigame.merge.appbase.media;

import java.util.List;

/* loaded from: classes30.dex */
public interface BdpChooseVideoCallback {
    void onCancel();

    void onFail(String str);

    void onSuccess(List<BdpMediaEntity> list);
}
