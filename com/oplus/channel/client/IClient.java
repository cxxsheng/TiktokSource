package com.oplus.channel.client;

import com.oplus.channel.client.ClientProxy;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public interface IClient {
    ClientProxy.ActionIdentify getRequestActionIdentify(byte[] bArr);

    void observe(String str, byte[] bArr, Function1<? super byte[], Unit> function1);

    void observes(HashMap<String, byte[]> map);

    @Deprecated(message = "it is replace with fun observes(ids: HashMap<String, ByteArray?>)")
    void observes(List<String> list);

    void replaceObserve(String str, byte[] bArr, Function1<? super byte[], Unit> function1);

    void request(byte[] bArr);

    void requestOnce(byte[] bArr, Function1<? super byte[], Unit> function1);

    void unObserve(String str);
}
