package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.anssi.ANSSINamedCurves;
import org.bouncycastle.asn1.cryptlib.CryptlibObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.gm.GMNamedCurves;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;
import org.bouncycastle.crypto.ec.CustomNamedCurves;

/* loaded from: classes41.dex */
public class ECNamedCurveTable {
    public static void addEnumeration(Vector vector, Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            vector.addElement(enumeration.nextElement());
        }
    }

    public static X9ECParameters getByName(String str) {
        X9ECParameters byName = X962NamedCurves.getByName(str);
        if (byName != null) {
            return byName;
        }
        X9ECParameters byName2 = SECNamedCurves.getByName(str);
        if (byName2 != null) {
            return byName2;
        }
        X9ECParameters byName3 = NISTNamedCurves.getByName(str);
        if (byName3 != null) {
            return byName3;
        }
        X9ECParameters byName4 = TeleTrusTNamedCurves.getByName(str);
        if (byName4 != null) {
            return byName4;
        }
        X9ECParameters byName5 = ANSSINamedCurves.getByName(str);
        if (byName5 != null) {
            return byName5;
        }
        X9ECParameters byNameX9 = ECGOST3410NamedCurves.getByNameX9(str);
        return byNameX9 == null ? GMNamedCurves.getByName(str) : byNameX9;
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        X9ECParameters byOID = X962NamedCurves.getByOID(aSN1ObjectIdentifier);
        if (byOID != null) {
            return byOID;
        }
        X9ECParameters byOID2 = SECNamedCurves.getByOID(aSN1ObjectIdentifier);
        if (byOID2 != null) {
            return byOID2;
        }
        X9ECParameters byOID3 = TeleTrusTNamedCurves.getByOID(aSN1ObjectIdentifier);
        if (byOID3 != null) {
            return byOID3;
        }
        X9ECParameters byOID4 = ANSSINamedCurves.getByOID(aSN1ObjectIdentifier);
        if (byOID4 != null) {
            return byOID4;
        }
        X9ECParameters byOIDX9 = ECGOST3410NamedCurves.getByOIDX9(aSN1ObjectIdentifier);
        return byOIDX9 == null ? GMNamedCurves.getByOID(aSN1ObjectIdentifier) : byOIDX9;
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String name = X962NamedCurves.getName(aSN1ObjectIdentifier);
        if (name != null) {
            return name;
        }
        String name2 = SECNamedCurves.getName(aSN1ObjectIdentifier);
        if (name2 != null) {
            return name2;
        }
        String name3 = NISTNamedCurves.getName(aSN1ObjectIdentifier);
        if (name3 != null) {
            return name3;
        }
        String name4 = TeleTrusTNamedCurves.getName(aSN1ObjectIdentifier);
        if (name4 != null) {
            return name4;
        }
        String name5 = ANSSINamedCurves.getName(aSN1ObjectIdentifier);
        if (name5 != null) {
            return name5;
        }
        String name6 = ECGOST3410NamedCurves.getName(aSN1ObjectIdentifier);
        if (name6 != null) {
            return name6;
        }
        String name7 = GMNamedCurves.getName(aSN1ObjectIdentifier);
        return name7 == null ? CustomNamedCurves.getName(aSN1ObjectIdentifier) : name7;
    }

    public static Enumeration getNames() {
        Vector vector = new Vector();
        addEnumeration(vector, X962NamedCurves.getNames());
        addEnumeration(vector, SECNamedCurves.getNames());
        addEnumeration(vector, NISTNamedCurves.getNames());
        addEnumeration(vector, TeleTrusTNamedCurves.getNames());
        addEnumeration(vector, ANSSINamedCurves.getNames());
        addEnumeration(vector, ECGOST3410NamedCurves.getNames());
        addEnumeration(vector, GMNamedCurves.getNames());
        return vector.elements();
    }

    public static ASN1ObjectIdentifier getOID(String str) {
        ASN1ObjectIdentifier oid = X962NamedCurves.getOID(str);
        if (oid != null) {
            return oid;
        }
        ASN1ObjectIdentifier oid2 = SECNamedCurves.getOID(str);
        if (oid2 != null) {
            return oid2;
        }
        ASN1ObjectIdentifier oid3 = NISTNamedCurves.getOID(str);
        if (oid3 != null) {
            return oid3;
        }
        ASN1ObjectIdentifier oid4 = TeleTrusTNamedCurves.getOID(str);
        if (oid4 != null) {
            return oid4;
        }
        ASN1ObjectIdentifier oid5 = ANSSINamedCurves.getOID(str);
        if (oid5 != null) {
            return oid5;
        }
        ASN1ObjectIdentifier oid6 = ECGOST3410NamedCurves.getOID(str);
        if (oid6 != null) {
            return oid6;
        }
        ASN1ObjectIdentifier oid7 = GMNamedCurves.getOID(str);
        return (oid7 == null && str.equals("curve25519")) ? CryptlibObjectIdentifiers.curvey25519 : oid7;
    }
}
