package com.bytedance.pangle.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes21.dex */
public final class h {
    public static void a(ReadableByteChannel readableByteChannel, WritableByteChannel writableByteChannel) throws IOException {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4096);
        while (readableByteChannel.read(byteBufferAllocateDirect) != -1) {
            byteBufferAllocateDirect.flip();
            while (byteBufferAllocateDirect.hasRemaining()) {
                writableByteChannel.write(byteBufferAllocateDirect);
            }
            byteBufferAllocateDirect.clear();
        }
    }

    public static void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file.isFile() && file.canRead()) {
                if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(str);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                FileChannel channel = fileInputStream.getChannel();
                FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()));
                channel.close();
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                fileInputStream.close();
                fileOutputStream.close();
            }
        }
    }

    public static boolean a(String str, File file, StringBuilder sb) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(ByteBuffer.wrap(str.getBytes()));
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            fileOutputStream.close();
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.uti.h", "a", "java/io/IOException", ProfileManager.VERSION);
            sb.append(e.getMessage());
            return false;
        }
    }
}
