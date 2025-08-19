package org.bouncycastle.jcajce.spec;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.security.spec.AlgorithmParameterSpec;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;

/* loaded from: classes30.dex */
public class SkeinParameterSpec implements AlgorithmParameterSpec {
    public Map parameters;

    public static class Builder {
        public Map parameters = new HashMap();

        public Builder() {
        }

        public Builder(SkeinParameterSpec skeinParameterSpec) {
            for (Object obj : skeinParameterSpec.parameters.keySet()) {
                this.parameters.put(obj, skeinParameterSpec.parameters.get(obj));
            }
        }

        public SkeinParameterSpec build() {
            return new SkeinParameterSpec(this.parameters);
        }

        public Builder set(int i, byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            }
            if (i != 0 && (i <= 4 || i >= 63 || i == 48)) {
                throw new IllegalArgumentException("Parameter types must be in the range 0,5..47,49..62.");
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

    public SkeinParameterSpec() {
        this(new HashMap());
    }

    public SkeinParameterSpec(Map map) {
        this.parameters = Collections.unmodifiableMap(map);
    }

    public byte[] getKey() {
        return Arrays.clone((byte[]) this.parameters.get(Integers.valueOf(0)));
    }

    public byte[] getKeyIdentifier() {
        return Arrays.clone((byte[]) this.parameters.get(Integers.valueOf(16)));
    }

    public byte[] getNonce() {
        return Arrays.clone((byte[]) this.parameters.get(Integers.valueOf(20)));
    }

    public Map getParameters() {
        return this.parameters;
    }

    public byte[] getPersonalisation() {
        return Arrays.clone((byte[]) this.parameters.get(Integers.valueOf(8)));
    }

    public byte[] getPublicKey() {
        return Arrays.clone((byte[]) this.parameters.get(Integers.valueOf(12)));
    }
}
