package com.ss.bytertc.engine.utils;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.base.utils.RtcContextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class GetFileData {
    public static ByteBuffer convertDirectBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        if (byteBuffer.isDirect()) {
            return byteBuffer;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
        byteBufferAllocateDirect.position(0);
        byteBufferAllocateDirect.put(byteBuffer);
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    public static ByteBuffer readFile(String str) {
        Context applicationContext = RtcContextUtils.getApplicationContext();
        if (str.startsWith("/assets/") && applicationContext != null) {
            return getAssets(applicationContext, str.substring(8));
        }
        if (str.startsWith("content://") && applicationContext != null) {
            return getOthers(applicationContext, str);
        }
        return null;
    }

    public static ByteBuffer getAssets(Context context, String str) throws IOException {
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            if (inputStreamOpen == null) {
                return null;
            }
            byte[] bArr = new byte[inputStreamOpen.available()];
            int i = inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            if (i <= 0) {
                return null;
            }
            return convertDirectBuffer(ByteBuffer.wrap(bArr));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.GetFileData", "getAssets", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public static ByteBuffer getOthers(Context context, String str) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(str));
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            byte[] bArr = new byte[inputStreamOpenInputStream.available()];
            int i = inputStreamOpenInputStream.read(bArr);
            inputStreamOpenInputStream.close();
            if (i <= 0) {
                return null;
            }
            return convertDirectBuffer(ByteBuffer.wrap(bArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ut.GetFileData", "getOthers", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
