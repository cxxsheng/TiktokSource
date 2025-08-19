package org.bouncycastle.voms;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.x509.Attribute;
import org.bouncycastle.asn1.x509.IetfAttrSyntax;
import org.bouncycastle.cert.X509AttributeCertificateHolder;

/* loaded from: classes41.dex */
public class VOMSAttribute {
    public X509AttributeCertificateHolder myAC;
    public String myHostPort;
    public String myVo;
    public List myStringList = new ArrayList();
    public List myFQANs = new ArrayList();

    /* loaded from: classes3.dex */
    public class FQAN {
        public String capability;
        public String fqan;
        public String group;
        public String role;

        public FQAN(String str) {
            this.fqan = str;
        }

        public FQAN(String str, String str2, String str3) {
            this.group = str;
            this.role = str2;
            this.capability = str3;
        }

        public String getCapability() {
            if (this.group == null && this.fqan != null) {
                split();
            }
            return this.capability;
        }

        public String getFQAN() {
            String str = this.fqan;
            if (str != null) {
                return str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.group);
            sb.append("/Role=");
            String str2 = this.role;
            String strRelease = "";
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            if (this.capability != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("/Capability=");
                sb2.append(this.capability);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb);
            this.fqan = strRelease2;
            return strRelease2;
        }

        public String getGroup() {
            if (this.group == null && this.fqan != null) {
                split();
            }
            return this.group;
        }

        public String getRole() {
            if (this.group == null && this.fqan != null) {
                split();
            }
            return this.role;
        }

        public void split() {
            String strSubstring;
            this.fqan.getClass();
            int iIndexOf = this.fqan.indexOf("/Role=");
            if (iIndexOf < 0) {
                return;
            }
            this.group = this.fqan.substring(0, iIndexOf);
            int i = iIndexOf + 6;
            int iIndexOf2 = this.fqan.indexOf("/Capability=", i);
            String str = this.fqan;
            String strSubstring2 = iIndexOf2 < 0 ? str.substring(i) : str.substring(i, iIndexOf2);
            String str2 = null;
            if (strSubstring2.length() == 0) {
                strSubstring2 = null;
            }
            this.role = strSubstring2;
            if (iIndexOf2 >= 0 && (strSubstring = this.fqan.substring(iIndexOf2 + 12)) != null && strSubstring.length() != 0) {
                str2 = strSubstring;
            }
            this.capability = str2;
        }

        public String toString() {
            return getFQAN();
        }
    }

    public VOMSAttribute(X509AttributeCertificateHolder x509AttributeCertificateHolder) {
        if (x509AttributeCertificateHolder == null) {
            throw new IllegalArgumentException("VOMSAttribute: AttributeCertificate is NULL");
        }
        this.myAC = x509AttributeCertificateHolder;
        Attribute[] attributes = x509AttributeCertificateHolder.getAttributes(new ASN1ObjectIdentifier("1.3.6.1.4.1.8005.100.100.4"));
        if (attributes == null) {
            return;
        }
        for (int i = 0; i != attributes.length; i++) {
            try {
                IetfAttrSyntax ietfAttrSyntax = IetfAttrSyntax.getInstance(attributes[i].getAttributeValues()[0]);
                String string = ((DERIA5String) ietfAttrSyntax.getPolicyAuthority().getNames()[0].getName()).getString();
                int iIndexOf = string.indexOf("://");
                if (iIndexOf < 0 || iIndexOf == string.length() - 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Bad encoding of VOMS policyAuthority : [");
                    sb.append(string);
                    sb.append("]");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                this.myVo = string.substring(0, iIndexOf);
                this.myHostPort = string.substring(iIndexOf + 3);
                if (ietfAttrSyntax.getValueType() != 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("VOMS attribute values are not encoded as octet strings, policyAuthority = ");
                    sb2.append(string);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                ASN1OctetString[] aSN1OctetStringArr = (ASN1OctetString[]) ietfAttrSyntax.getValues();
                for (int i2 = 0; i2 != aSN1OctetStringArr.length; i2++) {
                    String str = new String(aSN1OctetStringArr[i2].getOctets());
                    FQAN fqan = new FQAN(str);
                    if (!this.myStringList.contains(str)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("/");
                        sb3.append(this.myVo);
                        sb3.append("/");
                        if (str.startsWith(StringBuilderCache.release(sb3))) {
                            this.myStringList.add(str);
                            this.myFQANs.add(fqan);
                        }
                    }
                }
            } catch (IllegalArgumentException e) {
                throw e;
            } catch (Exception unused) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Badly encoded VOMS extension in AC issued by ");
                sb4.append(x509AttributeCertificateHolder.getIssuer());
                throw new IllegalArgumentException(StringBuilderCache.release(sb4));
            }
        }
    }

    public X509AttributeCertificateHolder getAC() {
        return this.myAC;
    }

    public List getFullyQualifiedAttributes() {
        return this.myStringList;
    }

    public String getHostPort() {
        return this.myHostPort;
    }

    public List getListOfFQAN() {
        return this.myFQANs;
    }

    public String getVO() {
        return this.myVo;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VO      :");
        sb.append(this.myVo);
        sb.append("\nHostPort:");
        sb.append(this.myHostPort);
        sb.append("\nFQANs   :");
        sb.append(this.myFQANs);
        return StringBuilderCache.release(sb);
    }
}
