package org.apache.commons.imaging;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class FormatCompliance {
    public static final Logger LOGGER = Logger.getLogger(FormatCompliance.class.getName());
    public final List<String> comments = new ArrayList();
    public final String description;
    public final boolean failOnError;

    public static FormatCompliance getDefault() {
        return new FormatCompliance("ignore", false);
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        dump(new PrintWriter(stringWriter));
        return stringWriter.getBuffer().toString();
    }

    public void addComment(String str) throws ImageReadException {
        this.comments.add(str);
        if (!this.failOnError) {
        } else {
            throw new ImageReadException(str);
        }
    }

    private String getValueDescription(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" (");
        sb.append(Integer.toHexString(i));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public void dump(PrintWriter printWriter) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Format Compliance: ");
        sb.append(this.description);
        printWriter.println(StringBuilderCache.release(sb));
        if (this.comments.isEmpty()) {
            printWriter.println("\tNo comments.");
        } else {
            int i = 0;
            while (i < this.comments.size()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\t");
                int i2 = i + 1;
                sb2.append(i2);
                sb2.append(": ");
                sb2.append(this.comments.get(i));
                printWriter.println(StringBuilderCache.release(sb2));
                i = i2;
            }
        }
        printWriter.println("");
        printWriter.flush();
    }

    public FormatCompliance(String str, boolean z) {
        this.description = str;
        this.failOnError = z;
    }

    public void addComment(String str, int i) throws ImageReadException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(getValueDescription(i));
        addComment(StringBuilderCache.release(sb));
    }

    public boolean compare(String str, int i, int i2) {
        return compare(str, new int[]{i}, i2);
    }

    public boolean compare(String str, int[] iArr, int i) throws ImageReadException {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append(str);
        sb.append(": Unexpected value: (valid: ");
        if (iArr.length > 1) {
            sb.append('{');
        }
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(getValueDescription(iArr[i3]));
        }
        if (iArr.length > 1) {
            sb.append('}');
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(", actual: ");
        sb2.append(getValueDescription(i));
        sb2.append(")");
        sb.append(StringBuilderCache.release(sb2));
        addComment(sb.toString());
        return false;
    }

    public boolean compareBytes(String str, byte[] bArr, byte[] bArr2) throws ImageReadException {
        if (bArr.length != bArr2.length) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": Unexpected length: (expected: ");
            sb.append(bArr.length);
            sb.append(", actual: ");
            sb.append(bArr2.length);
            sb.append(")");
            addComment(StringBuilderCache.release(sb));
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(": Unexpected value: (expected: ");
                sb2.append(getValueDescription(bArr[i]));
                sb2.append(", actual: ");
                sb2.append(getValueDescription(bArr2[i]));
                sb2.append(")");
                addComment(StringBuilderCache.release(sb2));
                return false;
            }
        }
        return true;
    }

    public boolean checkBounds(String str, int i, int i2, int i3) throws ImageReadException {
        if (i3 >= i && i3 <= i2) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": bounds check: ");
        sb.append(i);
        sb.append(" <= ");
        sb.append(i3);
        sb.append(" <= ");
        sb.append(i2);
        sb.append(": false");
        addComment(StringBuilderCache.release(sb));
        return false;
    }
}
