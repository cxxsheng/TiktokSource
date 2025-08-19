package com.ss.android.ugc.aweme.hamlet.impl.publisher;

import java.io.Serializable;

/* loaded from: classes5.dex */
public interface IHamletPublishCallback extends Serializable {
    void onFinish(String str);

    void onProgress(int i);

    void onStageUpdate(String str, String str2);

    void onStart(String str);
}
