package com.bytedance.frameworks.baselib.network.http.impl;

import X.C1280640jJz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes21.dex */
public class SerializableHttpCookie implements Serializable {
    public static final long serialVersionUID = 6374381323722046732L;
    public transient C1280640jJz a;
    public long whenCreated = System.currentTimeMillis();
    public static final String TAG = "SerializableHttpCookie";
    public static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    public C1280640jJz getHttpCookie() {
        return this.a;
    }

    public Long getWhenCreated() {
        return Long.valueOf(this.whenCreated);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean hasExpired() {
        long j = this.a.e;
        if (j == -1 || (System.currentTimeMillis() - this.whenCreated) / 1000 <= j) {
            return false;
        }
        return true;
    }

    public String encode() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            char[] cArr = new char[byteArray.length * 2];
            for (int i = 0; i < byteArray.length; i++) {
                int i2 = byteArray[i] & 255;
                int i3 = i * 2;
                char[] cArr2 = HEX_ARRAY;
                cArr[i3] = cArr2[i2 >>> 4];
                cArr[i3 + 1] = cArr2[i2 & 15];
            }
            return new String(cArr);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.SerializableHttpCookie", "enc", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public SerializableHttpCookie(C1280640jJz c1280640jJz) {
        this.a = c1280640jJz;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1280640jJz) {
            return this.a.equals(obj);
        }
        if (obj instanceof SerializableHttpCookie) {
            return this.a.equals(((SerializableHttpCookie) obj).a);
        }
        return false;
    }

    public static SerializableHttpCookie decode(String str) {
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
            }
            final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                final Class[] clsArr = {SerializableHttpCookie.class};
                return (SerializableHttpCookie) new ObjectInputStream(byteArrayInputStream, clsArr) { // from class: X.0jK1
                    public final Set<String> a = new HashSet();

                    @Override // java.io.ObjectInputStream
                    public final Class<?> resolveClass(ObjectStreamClass objectStreamClass) {
                        if (objectStreamClass != null && objectStreamClass.getName() != null) {
                            String name = objectStreamClass.getName();
                            if (((HashSet) this.a).contains(name)) {
                                return super.resolveClass(objectStreamClass);
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(name, true, ClassLoader.getSystemClassLoader().getParent());
                        }
                        return super.resolveClass(objectStreamClass);
                    }

                    {
                        for (Class<?> cls : clsArr) {
                            ((HashSet) this.a).add(cls.getName());
                        }
                    }
                }.readObject();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.SerializableHttpCookie", "dec", "java/io/IOException", ProfileManager.VERSION);
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.im.SerializableHttpCookie", "dec", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.a.f);
        objectOutputStream.writeObject(this.a.k);
        objectOutputStream.writeObject(this.a.a);
        objectOutputStream.writeObject(this.a.b);
        objectOutputStream.writeObject(this.a.d);
        objectOutputStream.writeLong(this.a.e);
        objectOutputStream.writeObject(this.a.g);
        objectOutputStream.writeObject(this.a.h);
        objectOutputStream.writeInt(this.a.l);
        objectOutputStream.writeBoolean(this.a.i);
        objectOutputStream.writeBoolean(this.a.c);
        objectOutputStream.writeBoolean(this.a.j);
        objectOutputStream.writeLong(this.whenCreated);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        String lowerCase;
        C1280640jJz c1280640jJz = new C1280640jJz((String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        this.a = c1280640jJz;
        c1280640jJz.a = (String) objectInputStream.readObject();
        this.a.b = (String) objectInputStream.readObject();
        C1280640jJz c1280640jJz2 = this.a;
        String str = (String) objectInputStream.readObject();
        if (str == null) {
            lowerCase = null;
        } else {
            c1280640jJz2.getClass();
            lowerCase = str.toLowerCase(Locale.US);
        }
        c1280640jJz2.d = lowerCase;
        this.a.e = objectInputStream.readLong();
        this.a.g = (String) objectInputStream.readObject();
        this.a.h = (String) objectInputStream.readObject();
        C1280640jJz c1280640jJz3 = this.a;
        int i = objectInputStream.readInt();
        c1280640jJz3.getClass();
        if (i != 0 && i != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bad version: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        c1280640jJz3.l = i;
        this.a.i = objectInputStream.readBoolean();
        this.a.c = objectInputStream.readBoolean();
        this.a.j = objectInputStream.readBoolean();
        this.whenCreated = objectInputStream.readLong();
    }

    public static int getEffectivePort(String str, int i) {
        if (i != -1) {
            return i;
        }
        if ("http".equalsIgnoreCase(str)) {
            return 80;
        }
        if (!"https".equalsIgnoreCase(str)) {
            return -1;
        }
        return 443;
    }
}
