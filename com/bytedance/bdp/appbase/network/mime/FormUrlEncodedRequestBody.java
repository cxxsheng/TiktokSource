package com.bytedance.bdp.appbase.network.mime;

import com.bytedance.bdp.appbase.network.DigestUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class FormUrlEncodedRequestBody extends BdpRequestBody {
    public final ByteArrayOutputStream LIZ = new ByteArrayOutputStream();

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String contentType() {
        return "application/x-www-form-urlencoded; charset=UTF-8";
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String fileName() {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final long length() {
        return this.LIZ.size();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String md5() {
        return DigestUtil.INSTANCE.md5Hex(this.LIZ.toByteArray());
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final void writeTo(OutputStream output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.write(this.LIZ.toByteArray());
    }

    public final void LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            addField((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void addField(String name, String value) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.LIZ.size() > 0) {
            this.LIZ.write(38);
        }
        try {
            String resultName = URLEncoder.encode(name, "UTF-8");
            String resultValue = URLEncoder.encode(value, "UTF-8");
            ByteArrayOutputStream byteArrayOutputStream = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(resultName, "resultName");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = resultName.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byteArrayOutputStream.write(bytes);
            this.LIZ.write(61);
            ByteArrayOutputStream byteArrayOutputStream2 = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(resultValue, "resultValue");
            Charset charsetForName2 = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
            byte[] bytes2 = resultValue.getBytes(charsetForName2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byteArrayOutputStream2.write(bytes2);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.mim.for33", "afie", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
