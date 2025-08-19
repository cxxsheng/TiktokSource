package com.ss.android.ugc.core.fastloader.preload;

import X.C2269811Dm4;
import com.bytedance.retrofit2.Call;

/* loaded from: classes46.dex */
public interface IPreloadManager {
    public static final C2269811Dm4 LIZ = C2269811Dm4.LIZ;

    <T> T getValidPreloadCache(Call<T> call);
}
