package com.bytedance.ugc.glue.http;

import android.util.Pair;
import java.util.List;

/* loaded from: classes53.dex */
public interface UGCCallbackWithHeader<T> {
    void onResponse(int i, T t2, List<Pair<String, String>> list);
}
