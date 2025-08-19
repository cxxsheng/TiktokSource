package com.bytedance.minigame.merge.appbase.media;

import java.util.List;

/* loaded from: classes4.dex */
public interface BdpChooseMediaCallback {
    void onCancel();

    void onFail(Integer num, String str);

    void onSuccess(List<BdpMediaEntity> list);
}
