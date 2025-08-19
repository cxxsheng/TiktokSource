package com.ss.android.ugc.effectmanager.knadapt;

import X.C2317361FgZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes47.dex */
public final class KNJsonConverter implements IAndroidJsonConverter {
    public final IJsonConverter jsonConverter;

    @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
    public <T> String convertObjToJson(T t2) {
        return this.jsonConverter.convertObjToJson(t2);
    }

    public KNJsonConverter(IJsonConverter jsonConverter) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        this.jsonConverter = jsonConverter;
    }

    @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
    public <T> T convertJsonToObj(ByteReadStream stream, Class<T> cls) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) this.jsonConverter.convertJsonToObj(new C2317361FgZ(stream), cls);
    }

    @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
    public <T> T convertJsonToObj(String json, Class<T> cls) throws Throwable {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(cls, "cls");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        Throwable th = null;
        try {
            IJsonConverter iJsonConverter = this.jsonConverter;
            byte[] bytes2 = json.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            T t2 = (T) iJsonConverter.convertJsonToObj(new ByteArrayInputStream(bytes2), cls);
            CloseableKt.closeFinally(byteArrayInputStream, null);
            return t2;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.eff2.knadapt.KNJsonConverter", "con1jtobj", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(byteArrayInputStream, th);
                throw th;
            }
        }
    }
}
