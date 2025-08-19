package org.bouncycastle.crypto.params;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.util.Integers;

/* loaded from: classes30.dex */
public class SkeinParameters implements CipherParameters {
    public Hashtable parameters;

    public static class Builder {
        public Hashtable parameters = new Hashtable();

        public Builder() {
        }

        public Builder(Hashtable hashtable) {
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                Object objNextElement = enumerationKeys.nextElement();
                this.parameters.put(objNextElement, hashtable.get(objNextElement));
            }
        }

        public Builder(SkeinParameters skeinParameters) {
            Enumeration enumerationKeys = skeinParameters.parameters.keys();
            while (enumerationKeys.hasMoreElements()) {
                Object objNextElement = enumerationKeys.nextElement();
                this.parameters.put(objNextElement, skeinParameters.parameters.get(objNextElement));
            }
        }

        public SkeinParameters build() {
            return new SkeinParameters(this.parameters);
        }

        public Builder set(int i, byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            }
            if (i != 0) {
                if (i < 4 || i >= 63 || i == 48) {
                    throw new IllegalArgumentException("Parameter types must be in the range 0,5..47,49..62.");
                }
                if (i == 4) {
                    throw new IllegalArgumentException("Parameter type 4 is reserved for internal use.");
                }
            }
            this.parameters.put(Integers.valueOf(i), bArr);
            return this;
        }

        public Builder setKey(byte[] bArr) {
            set(0, bArr);
            return this;
        }

        public Builder setKeyIdentifier(byte[] bArr) {
            set(16, bArr);
            return this;
        }

        public Builder setNonce(byte[] bArr) {
            set(20, bArr);
            return this;
        }

        public Builder setPersonalisation(Date date, String str, String str2) throws IOException {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, "UTF-8");
                outputStreamWriter.write(new SimpleDateFormat("YYYYMMDD").format(date));
                outputStreamWriter.write(" ");
                outputStreamWriter.write(str);
                outputStreamWriter.write(" ");
                outputStreamWriter.write(str2);
                outputStreamWriter.close();
                set(8, byteArrayOutputStream.toByteArray());
                return this;
            } catch (IOException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Byte I/O failed: ");
                sb.append(e);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }

        public Builder setPersonalisation(Date date, Locale locale, String str, String str2) throws IOException {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, "UTF-8");
                outputStreamWriter.write(new SimpleDateFormat("YYYYMMDD", locale).format(date));
                outputStreamWriter.write(" ");
                outputStreamWriter.write(str);
                outputStreamWriter.write(" ");
                outputStreamWriter.write(str2);
                outputStreamWriter.close();
                set(8, byteArrayOutputStream.toByteArray());
                return this;
            } catch (IOException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Byte I/O failed: ");
                sb.append(e);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }

        public Builder setPersonalisation(byte[] bArr) {
            set(8, bArr);
            return this;
        }

        public Builder setPublicKey(byte[] bArr) {
            set(12, bArr);
            return this;
        }
    }

    public SkeinParameters() {
        this(new Hashtable());
    }

    public SkeinParameters(Hashtable hashtable) {
        this.parameters = hashtable;
    }

    public byte[] getKey() {
        return (byte[]) this.parameters.get(Integers.valueOf(0));
    }

    public byte[] getKeyIdentifier() {
        return (byte[]) this.parameters.get(Integers.valueOf(16));
    }

    public byte[] getNonce() {
        return (byte[]) this.parameters.get(Integers.valueOf(20));
    }

    public Hashtable getParameters() {
        return this.parameters;
    }

    public byte[] getPersonalisation() {
        return (byte[]) this.parameters.get(Integers.valueOf(8));
    }

    public byte[] getPublicKey() {
        return (byte[]) this.parameters.get(Integers.valueOf(12));
    }
}
