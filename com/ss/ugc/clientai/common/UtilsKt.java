package com.ss.ugc.clientai.common;

import X.C20011013Bh;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class UtilsKt {
    public static final byte[] md5(ByteBuffer md5) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(md5, "$this$md5");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        md5.mark();
        messageDigest.update(md5);
        md5.reset();
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
        return bArrDigest;
    }

    public static final String toHex(byte[] toHex) {
        Intrinsics.checkNotNullParameter(toHex, "$this$toHex");
        return ArraysKt___ArraysKt.joinToString$default(toHex, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS363S0000000_10.get$arr$(46), 30, (Object) null);
    }

    public static final int readFileToBuffer(File path, ByteBuffer buffer) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        try {
            FileInputStream fileInputStream = new FileInputStream(path);
            FileChannel channel = fileInputStream.getChannel();
            int i = channel.read(buffer);
            channel.close();
            fileInputStream.close();
            buffer.flip();
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.cli2.com.UtilsKt", "readFileToBuffer", "java/lang/Exception", ProfileManager.VERSION);
            C20011013Bh.LIZIZ().LIZIZ("ml#core", "read file failed: " + e);
            return -1;
        }
    }

    public static final int writeFileFromBuffer(File path, ByteBuffer buffer) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        try {
            buffer.rewind();
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
            int iWrite = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(buffer);
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            fileOutputStream.close();
            return iWrite;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.cli2.com.UtilsKt", "writeFileFromBuffer", "java/lang/Exception", ProfileManager.VERSION);
            C20011013Bh.LIZIZ().LIZIZ("ml#core", "write file failed: " + e);
            return -1;
        }
    }
}
