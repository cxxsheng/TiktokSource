package com.bytedance.common.network;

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
    public MimeTypeParameterList parameters;
    public String primaryType;
    public String subType;

    public MimeTypeParameterList getParameters() {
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
        this.parameters = new MimeTypeParameterList();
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
        parse(str);
    }

    public String getParameter(String str) {
        return this.parameters.get(str);
    }

    public void removeParameter(String str) {
        this.parameters.remove(str);
    }

    public boolean match(String str) {
        return match(new MimeType(str));
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(toString());
        objectOutput.flush();
    }

    public static boolean isTokenChar(char c) {
        if (c > ' ' && c < 127 && "()<>@,;:/[]?=\\\"".indexOf(c) < 0) {
            return true;
        }
        return false;
    }

    private boolean isValidToken(String str) {
        int length = str.length();
        if (length <= 0) {
            return false;
        }
        int i = 0;
        while (isTokenChar(str.charAt(i))) {
            i++;
            if (i >= length) {
                return true;
            }
        }
        return false;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        try {
            parse(objectInput.readUTF());
        } catch (MimeTypeParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.n.MimeType", "readExternal", "com/bytedance/common/network/MimeTypeParseException", ProfileManager.VERSION);
            throw new IOException(e.toString());
        }
    }

    public void setPrimaryType(String str) throws MimeTypeParseException {
        if (isValidToken(this.primaryType)) {
            this.primaryType = str.toLowerCase(Locale.ENGLISH);
            return;
        }
        throw new MimeTypeParseException("Primary type is invalid.");
    }

    public void setSubType(String str) throws MimeTypeParseException {
        if (isValidToken(this.subType)) {
            this.subType = str.toLowerCase(Locale.ENGLISH);
            return;
        }
        throw new MimeTypeParseException("Sub type is invalid.");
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

    private void parse(String str) throws MimeTypeParseException {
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
            this.parameters = new MimeTypeParameterList();
        } else if (iIndexOf < iIndexOf2) {
            String strTrim2 = str.substring(0, iIndexOf).trim();
            Locale locale2 = Locale.ENGLISH;
            this.primaryType = strTrim2.toLowerCase(locale2);
            this.subType = str.substring(iIndexOf + 1, iIndexOf2).trim().toLowerCase(locale2);
            this.parameters = new MimeTypeParameterList(str.substring(iIndexOf2));
        } else {
            throw new MimeTypeParseException("Unable to find a sub type.");
        }
        if (isValidToken(this.primaryType)) {
            if (isValidToken(this.subType)) {
                return;
            } else {
                throw new MimeTypeParseException("Sub type is invalid.");
            }
        }
        throw new MimeTypeParseException("Primary type is invalid.");
    }

    public void setParameter(String str, String str2) {
        this.parameters.set(str, str2);
    }

    public MimeType(String str, String str2) throws MimeTypeParseException {
        if (isValidToken(str)) {
            Locale locale = Locale.ENGLISH;
            this.primaryType = str.toLowerCase(locale);
            if (isValidToken(str2)) {
                this.subType = str2.toLowerCase(locale);
                this.parameters = new MimeTypeParameterList();
                return;
            }
            throw new MimeTypeParseException("Sub type is invalid.");
        }
        throw new MimeTypeParseException("Primary type is invalid.");
    }
}
