package org.bouncycastle.asn1.isismtt.x509;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.DirectoryString;

/* loaded from: classes41.dex */
public class ProfessionInfo extends ASN1Object {
    public static final ASN1ObjectIdentifier Notar;
    public static final ASN1ObjectIdentifier Notariatsverwalter;
    public static final ASN1ObjectIdentifier Notariatsverwalterin;
    public static final ASN1ObjectIdentifier Notarin;
    public static final ASN1ObjectIdentifier Notarvertreter;
    public static final ASN1ObjectIdentifier Notarvertreterin;
    public static final ASN1ObjectIdentifier Patentanwalt;
    public static final ASN1ObjectIdentifier Patentanwltin;
    public static final ASN1ObjectIdentifier Rechtsanwalt;
    public static final ASN1ObjectIdentifier Rechtsanwltin;
    public static final ASN1ObjectIdentifier Rechtsbeistand;
    public static final ASN1ObjectIdentifier Steuerberater;
    public static final ASN1ObjectIdentifier Steuerberaterin;
    public static final ASN1ObjectIdentifier Steuerbevollmchtigte;
    public static final ASN1ObjectIdentifier Steuerbevollmchtigter;
    public static final ASN1ObjectIdentifier VereidigteBuchprferin;
    public static final ASN1ObjectIdentifier VereidigterBuchprfer;
    public static final ASN1ObjectIdentifier Wirtschaftsprfer;
    public static final ASN1ObjectIdentifier Wirtschaftsprferin;
    public ASN1OctetString addProfessionInfo;
    public NamingAuthority namingAuthority;
    public ASN1Sequence professionItems;
    public ASN1Sequence professionOIDs;
    public String registrationNumber;

    static {
        StringBuilder sb = StringBuilderCache.get();
        ASN1ObjectIdentifier aSN1ObjectIdentifier = NamingAuthority.id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern;
        sb.append(aSN1ObjectIdentifier);
        sb.append(".1");
        Rechtsanwltin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aSN1ObjectIdentifier);
        sb2.append(".2");
        Rechtsanwalt = new ASN1ObjectIdentifier(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(aSN1ObjectIdentifier);
        sb3.append(".3");
        Rechtsbeistand = new ASN1ObjectIdentifier(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(aSN1ObjectIdentifier);
        sb4.append(".4");
        Steuerberaterin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(aSN1ObjectIdentifier);
        sb5.append(".5");
        Steuerberater = new ASN1ObjectIdentifier(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(aSN1ObjectIdentifier);
        sb6.append(".6");
        Steuerbevollmchtigte = new ASN1ObjectIdentifier(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(aSN1ObjectIdentifier);
        sb7.append(".7");
        Steuerbevollmchtigter = new ASN1ObjectIdentifier(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(aSN1ObjectIdentifier);
        sb8.append(".8");
        Notarin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(aSN1ObjectIdentifier);
        sb9.append(".9");
        Notar = new ASN1ObjectIdentifier(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(aSN1ObjectIdentifier);
        sb10.append(".10");
        Notarvertreterin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(aSN1ObjectIdentifier);
        sb11.append(".11");
        Notarvertreter = new ASN1ObjectIdentifier(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(aSN1ObjectIdentifier);
        sb12.append(".12");
        Notariatsverwalterin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb12));
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(aSN1ObjectIdentifier);
        sb13.append(".13");
        Notariatsverwalter = new ASN1ObjectIdentifier(StringBuilderCache.release(sb13));
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(aSN1ObjectIdentifier);
        sb14.append(".14");
        Wirtschaftsprferin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb14));
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append(aSN1ObjectIdentifier);
        sb15.append(".15");
        Wirtschaftsprfer = new ASN1ObjectIdentifier(StringBuilderCache.release(sb15));
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append(aSN1ObjectIdentifier);
        sb16.append(".16");
        VereidigteBuchprferin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb16));
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append(aSN1ObjectIdentifier);
        sb17.append(".17");
        VereidigterBuchprfer = new ASN1ObjectIdentifier(StringBuilderCache.release(sb17));
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append(aSN1ObjectIdentifier);
        sb18.append(".18");
        Patentanwltin = new ASN1ObjectIdentifier(StringBuilderCache.release(sb18));
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append(aSN1ObjectIdentifier);
        sb19.append(".19");
        Patentanwalt = new ASN1ObjectIdentifier(StringBuilderCache.release(sb19));
    }

    public ProfessionInfo(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() > 5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bad sequence size: ");
            sb.append(aSN1Sequence.size());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        Enumeration objects = aSN1Sequence.getObjects();
        Object objNextElement = (ASN1Encodable) objects.nextElement();
        if (objNextElement instanceof ASN1TaggedObject) {
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objNextElement;
            if (aSN1TaggedObject.getTagNo() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Bad tag number: ");
                sb2.append(aSN1TaggedObject.getTagNo());
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            this.namingAuthority = NamingAuthority.getInstance(aSN1TaggedObject, true);
            objNextElement = objects.nextElement();
        }
        this.professionItems = ASN1Sequence.getInstance(objNextElement);
        if (objects.hasMoreElements()) {
            Object objNextElement2 = objects.nextElement();
            if (objNextElement2 instanceof ASN1Sequence) {
                this.professionOIDs = ASN1Sequence.getInstance(objNextElement2);
            } else if (objNextElement2 instanceof DERPrintableString) {
                this.registrationNumber = DERPrintableString.getInstance(objNextElement2).getString();
            } else {
                if (!(objNextElement2 instanceof ASN1OctetString)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Bad object encountered: ");
                    sb3.append(objNextElement2.getClass());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                }
                this.addProfessionInfo = ASN1OctetString.getInstance(objNextElement2);
            }
        }
        if (objects.hasMoreElements()) {
            ASN1Encodable aSN1Encodable = (ASN1Encodable) objects.nextElement();
            if (aSN1Encodable instanceof DERPrintableString) {
                this.registrationNumber = DERPrintableString.getInstance(aSN1Encodable).getString();
            } else {
                if (!(aSN1Encodable instanceof DEROctetString)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Bad object encountered: ");
                    sb4.append(aSN1Encodable.getClass());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb4));
                }
                this.addProfessionInfo = (ASN1OctetString) aSN1Encodable;
            }
        }
        if (objects.hasMoreElements()) {
            ASN1Encodable aSN1Encodable2 = (ASN1Encodable) objects.nextElement();
            if (aSN1Encodable2 instanceof DEROctetString) {
                this.addProfessionInfo = (ASN1OctetString) aSN1Encodable2;
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Bad object encountered: ");
            sb5.append(aSN1Encodable2.getClass());
            throw new IllegalArgumentException(StringBuilderCache.release(sb5));
        }
    }

    public ProfessionInfo(NamingAuthority namingAuthority, DirectoryString[] directoryStringArr, ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr, String str, ASN1OctetString aSN1OctetString) {
        this.namingAuthority = namingAuthority;
        this.professionItems = new DERSequence(directoryStringArr);
        if (aSN1ObjectIdentifierArr != null) {
            this.professionOIDs = new DERSequence(aSN1ObjectIdentifierArr);
        }
        this.registrationNumber = str;
        this.addProfessionInfo = aSN1OctetString;
    }

    public static ProfessionInfo getInstance(Object obj) {
        if (obj == null || (obj instanceof ProfessionInfo)) {
            return (ProfessionInfo) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new ProfessionInfo((ASN1Sequence) obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal object in getInstance: ");
        sb.append(obj.getClass().getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public ASN1OctetString getAddProfessionInfo() {
        return this.addProfessionInfo;
    }

    public NamingAuthority getNamingAuthority() {
        return this.namingAuthority;
    }

    public DirectoryString[] getProfessionItems() {
        DirectoryString[] directoryStringArr = new DirectoryString[this.professionItems.size()];
        Enumeration objects = this.professionItems.getObjects();
        int i = 0;
        while (objects.hasMoreElements()) {
            directoryStringArr[i] = DirectoryString.getInstance(objects.nextElement());
            i++;
        }
        return directoryStringArr;
    }

    public ASN1ObjectIdentifier[] getProfessionOIDs() {
        ASN1Sequence aSN1Sequence = this.professionOIDs;
        int i = 0;
        if (aSN1Sequence == null) {
            return new ASN1ObjectIdentifier[0];
        }
        ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = new ASN1ObjectIdentifier[aSN1Sequence.size()];
        Enumeration objects = this.professionOIDs.getObjects();
        while (objects.hasMoreElements()) {
            aSN1ObjectIdentifierArr[i] = ASN1ObjectIdentifier.getInstance(objects.nextElement());
            i++;
        }
        return aSN1ObjectIdentifierArr;
    }

    public String getRegistrationNumber() {
        return this.registrationNumber;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(5);
        NamingAuthority namingAuthority = this.namingAuthority;
        if (namingAuthority != null) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, namingAuthority));
        }
        aSN1EncodableVector.add(this.professionItems);
        ASN1Sequence aSN1Sequence = this.professionOIDs;
        if (aSN1Sequence != null) {
            aSN1EncodableVector.add(aSN1Sequence);
        }
        String str = this.registrationNumber;
        if (str != null) {
            aSN1EncodableVector.add(new DERPrintableString(str, true));
        }
        ASN1OctetString aSN1OctetString = this.addProfessionInfo;
        if (aSN1OctetString != null) {
            aSN1EncodableVector.add(aSN1OctetString);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
