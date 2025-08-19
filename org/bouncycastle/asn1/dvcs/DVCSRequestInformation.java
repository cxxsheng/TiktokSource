package org.bouncycastle.asn1.dvcs;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.PolicyInformation;

/* loaded from: classes41.dex */
public class DVCSRequestInformation extends ASN1Object {
    public GeneralNames dataLocations;
    public GeneralNames dvcs;
    public Extensions extensions;
    public BigInteger nonce;
    public PolicyInformation requestPolicy;
    public DVCSTime requestTime;
    public GeneralNames requester;
    public ServiceType service;
    public int version;

    public DVCSRequestInformation(ASN1Sequence aSN1Sequence) {
        int i;
        this.version = 1;
        if (aSN1Sequence.getObjectAt(0) instanceof ASN1Integer) {
            this.version = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).intValueExact();
            i = 1;
        } else {
            this.version = 1;
            i = 0;
        }
        this.service = ServiceType.getInstance(aSN1Sequence.getObjectAt(i));
        for (int i2 = i + 1; i2 < aSN1Sequence.size(); i2++) {
            ASN1Encodable objectAt = aSN1Sequence.getObjectAt(i2);
            if (objectAt instanceof ASN1Integer) {
                this.nonce = ASN1Integer.getInstance(objectAt).getValue();
            } else if ((objectAt instanceof ASN1GeneralizedTime) || !(objectAt instanceof ASN1TaggedObject)) {
                this.requestTime = DVCSTime.getInstance(objectAt);
            } else {
                ASN1TaggedObject aSN1TaggedObject = ASN1TaggedObject.getInstance(objectAt);
                int tagNo = aSN1TaggedObject.getTagNo();
                if (tagNo == 0) {
                    this.requester = GeneralNames.getInstance(aSN1TaggedObject, false);
                } else if (tagNo == 1) {
                    this.requestPolicy = PolicyInformation.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, false));
                } else if (tagNo == 2) {
                    this.dvcs = GeneralNames.getInstance(aSN1TaggedObject, false);
                } else if (tagNo == 3) {
                    this.dataLocations = GeneralNames.getInstance(aSN1TaggedObject, false);
                } else {
                    if (tagNo != 4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unknown tag number encountered: ");
                        sb.append(tagNo);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    this.extensions = Extensions.getInstance(aSN1TaggedObject, false);
                }
            }
        }
    }

    public static DVCSRequestInformation getInstance(Object obj) {
        if (obj instanceof DVCSRequestInformation) {
            return (DVCSRequestInformation) obj;
        }
        if (obj != null) {
            return new DVCSRequestInformation(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public static DVCSRequestInformation getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z));
    }

    public GeneralNames getDVCS() {
        return this.dvcs;
    }

    public GeneralNames getDataLocations() {
        return this.dataLocations;
    }

    public Extensions getExtensions() {
        return this.extensions;
    }

    public BigInteger getNonce() {
        return this.nonce;
    }

    public PolicyInformation getRequestPolicy() {
        return this.requestPolicy;
    }

    public DVCSTime getRequestTime() {
        return this.requestTime;
    }

    public GeneralNames getRequester() {
        return this.requester;
    }

    public ServiceType getService() {
        return this.service;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(9);
        int i = this.version;
        if (i != 1) {
            aSN1EncodableVector.add(new ASN1Integer(i));
        }
        aSN1EncodableVector.add(this.service);
        BigInteger bigInteger = this.nonce;
        if (bigInteger != null) {
            aSN1EncodableVector.add(new ASN1Integer(bigInteger));
        }
        DVCSTime dVCSTime = this.requestTime;
        if (dVCSTime != null) {
            aSN1EncodableVector.add(dVCSTime);
        }
        int[] iArr = {0, 1, 2, 3, 4};
        ASN1Encodable[] aSN1EncodableArr = {this.requester, this.requestPolicy, this.dvcs, this.dataLocations, this.extensions};
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            ASN1Encodable aSN1Encodable = aSN1EncodableArr[i2];
            if (aSN1Encodable != null) {
                aSN1EncodableVector.add(new DERTaggedObject(false, i3, aSN1Encodable));
            }
            i2++;
        } while (i2 < 5);
        return new DERSequence(aSN1EncodableVector);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DVCSRequestInformation {\n");
        if (this.version != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("version: ");
            sb.append(this.version);
            sb.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("service: ");
        sb2.append(this.service);
        sb2.append("\n");
        stringBuffer.append(StringBuilderCache.release(sb2));
        if (this.nonce != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("nonce: ");
            sb3.append(this.nonce);
            sb3.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb3));
        }
        if (this.requestTime != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("requestTime: ");
            sb4.append(this.requestTime);
            sb4.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb4));
        }
        if (this.requester != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("requester: ");
            sb5.append(this.requester);
            sb5.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb5));
        }
        if (this.requestPolicy != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("requestPolicy: ");
            sb6.append(this.requestPolicy);
            sb6.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb6));
        }
        if (this.dvcs != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("dvcs: ");
            sb7.append(this.dvcs);
            sb7.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb7));
        }
        if (this.dataLocations != null) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("dataLocations: ");
            sb8.append(this.dataLocations);
            sb8.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb8));
        }
        if (this.extensions != null) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("extensions: ");
            sb9.append(this.extensions);
            sb9.append("\n");
            stringBuffer.append(StringBuilderCache.release(sb9));
        }
        stringBuffer.append("}\n");
        return stringBuffer.toString();
    }
}
