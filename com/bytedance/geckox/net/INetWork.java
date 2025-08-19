package com.bytedance.geckox.net;

import android.util.Pair;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import java.util.List;

/* loaded from: classes26.dex */
public interface INetWork {
    Response doGet(String str);

    Response doPost(String str, String str2);

    Response doPost(String str, List<Pair<String, String>> list);

    void downloadFile(String str, long j, BufferOutputStream bufferOutputStream);
}
