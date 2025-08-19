package com.bytedance.frameworks.baselib.network.http.parser;

import X.C2177341A3d;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Locale;

/* loaded from: classes41.dex */
public class MimeType implements Externalizable {
    public C2177341A3d parameters;
    public String primaryType;
    public String subType;

    public C2177341A3d getParameters() {
        return this.parameters;
    }

    public String getPrimaryType() {
        return this.primaryType;
    }

    public String getSubType() {
        return this.subType;
    }

    public MimeType() {
        this.primaryType = "application";
        this.subType = "*";
        this.parameters = new C2177341A3d();
    }

    public String getBaseType() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.primaryType);
        sb.append("/");
        sb.append(this.subType);
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getBaseType());
        sb.append(this.parameters.toString());
        return StringBuilderCache.release(sb);
    }

    public MimeType(String str) throws MimeTypeParseException {
        LIZIZ(str);
    }

    public boolean match(String str) {
        return match(new MimeType(str));
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(toString());
        objectOutput.flush();
    }

    public String getParameter(String str) {
        return (String) this.parameters.LIZ.get(str.trim().toLowerCase(Locale.ENGLISH));
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        try {
            LIZIZ(objectInput.readUTF());
        } catch (MimeTypeParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.MimeType", "readExternal", "com/bytedance/frameworks/baselib/network/http/parser/MimeTypeParseException", ProfileManager.VERSION);
            throw new IOException(e.toString());
        }
    }

    public void removeParameter(String str) {
        this.parameters.LIZ.remove(str.trim().toLowerCase(Locale.ENGLISH));
    }

    public void setPrimaryType(String str) throws MimeTypeParseException {
        if (LIZ(this.primaryType)) {
            this.primaryType = str.toLowerCase(Locale.ENGLISH);
            return;
        }
        throw new MimeTypeParseException("Primary type is invalid.");
    }

    public void setSubType(String str) throws MimeTypeParseException {
        if (LIZ(this.subType)) {
            this.subType = str.toLowerCase(Locale.ENGLISH);
            return;
        }
        throw new MimeTypeParseException("Sub type is invalid.");
    }

    public static boolean LIZ(String str) {
        int length = str.length();
        if (length <= 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt >= 127 || "()<>@,;:/[]?=\\\"".indexOf(cCharAt) >= 0) {
                return false;
            }
        }
        return true;
    }

    public boolean match(MimeType mimeType) {
        if (this.primaryType.equals(mimeType.getPrimaryType())) {
            if (this.subType.equals("*") || mimeType.getSubType().equals("*") || this.subType.equals(mimeType.getSubType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ(String str) throws MimeTypeParseException {
        int iIndexOf = str.indexOf(47);
        int iIndexOf2 = str.indexOf(59);
        if (iIndexOf < 0) {
            if (iIndexOf2 >= 0) {
                throw new MimeTypeParseException("Unable to find a sub type.");
            }
            throw new MimeTypeParseException("Unable to find a sub type.");
        }
        if (iIndexOf >= 0 && iIndexOf2 < 0) {
            String strTrim = str.substring(0, iIndexOf).trim();
            Locale locale = Locale.ENGLISH;
            this.primaryType = strTrim.toLowerCase(locale);
            this.subType = str.substring(iIndexOf + 1).trim().toLowerCase(locale);
            this.parameters = new C2177341A3d();
        } else if (iIndexOf < iIndexOf2) {
            String strTrim2 = str.substring(0, iIndexOf).trim();
            Locale locale2 = Locale.ENGLISH;
            this.primaryType = strTrim2.toLowerCase(locale2);
            this.subType = str.substring(iIndexOf + 1, iIndexOf2).trim().toLowerCase(locale2);
            this.parameters = new C2177341A3d(str.substring(iIndexOf2));
        } else {
            throw new MimeTypeParseException("Unable to find a sub type.");
        }
        if (LIZ(this.primaryType)) {
            if (LIZ(this.subType)) {
                return;
            } else {
                throw new MimeTypeParseException("Sub type is invalid.");
            }
        }
        throw new MimeTypeParseException("Primary type is invalid.");
    }

    public void setParameter(String str, String str2) {
        this.parameters.LIZ.put(str.trim().toLowerCase(Locale.ENGLISH), str2);
    }

    public MimeType(String str, String str2) throws MimeTypeParseException {
        if (LIZ(str)) {
            Locale locale = Locale.ENGLISH;
            this.primaryType = str.toLowerCase(locale);
            if (LIZ(str2)) {
                this.subType = str2.toLowerCase(locale);
                this.parameters = new C2177341A3d();
                return;
            }
            throw new MimeTypeParseException("Sub type is invalid.");
        }
        throw new MimeTypeParseException("Primary type is invalid.");
    }
}
