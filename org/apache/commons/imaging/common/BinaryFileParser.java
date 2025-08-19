package org.apache.commons.imaging.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class BinaryFileParser {
    public static final Logger LOGGER = Logger.getLogger(BinaryFileParser.class.getName());
    public ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;

    public ByteOrder getByteOrder() {
        return this.byteOrder;
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.byteOrder = byteOrder;
    }

    public final void debugNumber(String str, int i, int i2) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    debugNumber(printWriter, str, i, i2);
                    printWriter.flush();
                    stringWriter.flush();
                    LOGGER.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage(), (Throwable) e);
        }
    }

    public final void debugNumber(PrintWriter printWriter, String str, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(i);
        sb.append(" (");
        printWriter.print(StringBuilderCache.release(sb));
        int i3 = i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 > 0) {
                printWriter.print(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            int i5 = i3 & 255;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) i5);
            sb2.append(" [");
            sb2.append(i5);
            sb2.append("]");
            printWriter.print(StringBuilderCache.release(sb2));
            i3 >>= 8;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(") [0x");
        sb3.append(Integer.toHexString(i));
        sb3.append(", ");
        sb3.append(Integer.toBinaryString(i));
        sb3.append("]");
        printWriter.println(StringBuilderCache.release(sb3));
        printWriter.flush();
    }
}
