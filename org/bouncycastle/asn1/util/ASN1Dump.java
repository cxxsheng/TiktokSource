package org.bouncycastle.asn1.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1External;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.BERApplicationSpecific;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.BERSet;
import org.bouncycastle.asn1.BERTaggedObject;
import org.bouncycastle.asn1.DERApplicationSpecific;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERGraphicString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.DERT61String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.DERVideotexString;
import org.bouncycastle.asn1.DERVisibleString;
import org.bouncycastle.asn1.DLApplicationSpecific;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

/* loaded from: classes41.dex */
public class ASN1Dump {
    public static void _dumpAsString(String str, boolean z, ASN1Primitive aSN1Primitive, StringBuffer stringBuffer) {
        StringBuilder sb;
        BigInteger value;
        String str2;
        String strOutputApplicationSpecific;
        String time;
        StringBuilder sb2;
        int length;
        String strLineSeparator = Strings.lineSeparator();
        if (aSN1Primitive instanceof ASN1Sequence) {
            Enumeration objects = ((ASN1Sequence) aSN1Primitive).getObjects();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("    ");
            String strRelease = StringBuilderCache.release(sb3);
            stringBuffer.append(str);
            stringBuffer.append(aSN1Primitive instanceof BERSequence ? "BER Sequence" : aSN1Primitive instanceof DERSequence ? "DER Sequence" : "Sequence");
            while (true) {
                stringBuffer.append(strLineSeparator);
                while (objects.hasMoreElements()) {
                    Object objNextElement = objects.nextElement();
                    if (objNextElement == null || objNextElement.equals(DERNull.INSTANCE)) {
                        break;
                    } else {
                        _dumpAsString(strRelease, z, objNextElement instanceof ASN1Primitive ? (ASN1Primitive) objNextElement : ((ASN1Encodable) objNextElement).toASN1Primitive(), stringBuffer);
                    }
                }
                return;
                stringBuffer.append(strRelease);
                stringBuffer.append("NULL");
            }
        } else {
            if (aSN1Primitive instanceof ASN1TaggedObject) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str);
                sb4.append("    ");
                String strRelease2 = StringBuilderCache.release(sb4);
                stringBuffer.append(str);
                stringBuffer.append(aSN1Primitive instanceof BERTaggedObject ? "BER Tagged [" : "Tagged [");
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
                stringBuffer.append(Integer.toString(aSN1TaggedObject.getTagNo()));
                stringBuffer.append(']');
                if (!aSN1TaggedObject.isExplicit()) {
                    stringBuffer.append(" IMPLICIT ");
                }
                stringBuffer.append(strLineSeparator);
                _dumpAsString(strRelease2, z, aSN1TaggedObject.getObject(), stringBuffer);
                return;
            }
            if (!(aSN1Primitive instanceof ASN1Set)) {
                if (aSN1Primitive instanceof ASN1OctetString) {
                    ASN1OctetString aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                    if (aSN1Primitive instanceof BEROctetString) {
                        sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("BER Constructed Octet String[");
                        length = aSN1OctetString.getOctets().length;
                    } else {
                        sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("DER Octet String[");
                        length = aSN1OctetString.getOctets().length;
                    }
                    sb2.append(length);
                    sb2.append("] ");
                    stringBuffer.append(StringBuilderCache.release(sb2));
                    if (z) {
                        strOutputApplicationSpecific = dumpBinaryDataAsString(str, aSN1OctetString.getOctets());
                        stringBuffer.append(strOutputApplicationSpecific);
                        return;
                    }
                    stringBuffer.append(strLineSeparator);
                    return;
                }
                if (aSN1Primitive instanceof ASN1ObjectIdentifier) {
                    sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("ObjectIdentifier(");
                    sb.append(((ASN1ObjectIdentifier) aSN1Primitive).getId());
                } else if (aSN1Primitive instanceof ASN1Boolean) {
                    sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("Boolean(");
                    sb.append(((ASN1Boolean) aSN1Primitive).isTrue());
                } else {
                    if (!(aSN1Primitive instanceof ASN1Integer)) {
                        if (aSN1Primitive instanceof DERBitString) {
                            ASN1BitString aSN1BitString = (ASN1BitString) aSN1Primitive;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append("DER Bit String[");
                            sb5.append(aSN1BitString.getBytes().length);
                            sb5.append(", ");
                            sb5.append(aSN1BitString.getPadBits());
                            sb5.append("] ");
                            stringBuffer.append(StringBuilderCache.release(sb5));
                            if (z) {
                                strOutputApplicationSpecific = dumpBinaryDataAsString(str, aSN1BitString.getBytes());
                            }
                            stringBuffer.append(strLineSeparator);
                            return;
                        }
                        if (aSN1Primitive instanceof DERIA5String) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("IA5String(");
                            time = ((DERIA5String) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERUTF8String) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("UTF8String(");
                            time = ((DERUTF8String) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERPrintableString) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("PrintableString(");
                            time = ((DERPrintableString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERVisibleString) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("VisibleString(");
                            time = ((DERVisibleString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERBMPString) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("BMPString(");
                            time = ((DERBMPString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERT61String) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("T61String(");
                            time = ((DERT61String) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERGraphicString) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("GraphicString(");
                            time = ((DERGraphicString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof DERVideotexString) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("VideotexString(");
                            time = ((DERVideotexString) aSN1Primitive).getString();
                        } else if (aSN1Primitive instanceof ASN1UTCTime) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("UTCTime(");
                            time = ((ASN1UTCTime) aSN1Primitive).getTime();
                        } else if (aSN1Primitive instanceof ASN1GeneralizedTime) {
                            sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("GeneralizedTime(");
                            time = ((ASN1GeneralizedTime) aSN1Primitive).getTime();
                        } else {
                            if (aSN1Primitive instanceof BERApplicationSpecific) {
                                str2 = "BER";
                            } else if (aSN1Primitive instanceof DERApplicationSpecific) {
                                str2 = "DER";
                            } else if (aSN1Primitive instanceof DLApplicationSpecific) {
                                str2 = "";
                            } else if (aSN1Primitive instanceof ASN1Enumerated) {
                                sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append("DER Enumerated(");
                                value = ((ASN1Enumerated) aSN1Primitive).getValue();
                            } else {
                                if (aSN1Primitive instanceof ASN1External) {
                                    ASN1External aSN1External = (ASN1External) aSN1Primitive;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(str);
                                    sb6.append("External ");
                                    sb6.append(strLineSeparator);
                                    stringBuffer.append(StringBuilderCache.release(sb6));
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(str);
                                    sb7.append("    ");
                                    String strRelease3 = StringBuilderCache.release(sb7);
                                    if (aSN1External.getDirectReference() != null) {
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append(strRelease3);
                                        sb8.append("Direct Reference: ");
                                        sb8.append(aSN1External.getDirectReference().getId());
                                        sb8.append(strLineSeparator);
                                        stringBuffer.append(StringBuilderCache.release(sb8));
                                    }
                                    if (aSN1External.getIndirectReference() != null) {
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append(strRelease3);
                                        sb9.append("Indirect Reference: ");
                                        sb9.append(aSN1External.getIndirectReference().toString());
                                        sb9.append(strLineSeparator);
                                        stringBuffer.append(StringBuilderCache.release(sb9));
                                    }
                                    if (aSN1External.getDataValueDescriptor() != null) {
                                        _dumpAsString(strRelease3, z, aSN1External.getDataValueDescriptor(), stringBuffer);
                                    }
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append(strRelease3);
                                    sb10.append("Encoding: ");
                                    sb10.append(aSN1External.getEncoding());
                                    sb10.append(strLineSeparator);
                                    stringBuffer.append(StringBuilderCache.release(sb10));
                                    _dumpAsString(strRelease3, z, aSN1External.getExternalContent(), stringBuffer);
                                    return;
                                }
                                sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append(aSN1Primitive.toString());
                                sb.append(strLineSeparator);
                                strOutputApplicationSpecific = StringBuilderCache.release(sb);
                            }
                            strOutputApplicationSpecific = outputApplicationSpecific(str2, str, z, aSN1Primitive, strLineSeparator);
                        }
                        sb.append(time);
                        sb.append(") ");
                        sb.append(strLineSeparator);
                        strOutputApplicationSpecific = StringBuilderCache.release(sb);
                        stringBuffer.append(strOutputApplicationSpecific);
                        return;
                    }
                    sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("Integer(");
                    value = ((ASN1Integer) aSN1Primitive).getValue();
                    sb.append(value);
                }
                sb.append(")");
                sb.append(strLineSeparator);
                strOutputApplicationSpecific = StringBuilderCache.release(sb);
                stringBuffer.append(strOutputApplicationSpecific);
                return;
            }
            Enumeration objects2 = ((ASN1Set) aSN1Primitive).getObjects();
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(str);
            sb11.append("    ");
            String strRelease4 = StringBuilderCache.release(sb11);
            stringBuffer.append(str);
            stringBuffer.append(aSN1Primitive instanceof BERSet ? "BER Set" : aSN1Primitive instanceof DERSet ? "DER Set" : "Set");
            while (true) {
                stringBuffer.append(strLineSeparator);
                while (objects2.hasMoreElements()) {
                    Object objNextElement2 = objects2.nextElement();
                    if (objNextElement2 == null) {
                        break;
                    } else {
                        _dumpAsString(strRelease4, z, objNextElement2 instanceof ASN1Primitive ? (ASN1Primitive) objNextElement2 : ((ASN1Encodable) objNextElement2).toASN1Primitive(), stringBuffer);
                    }
                }
                return;
                stringBuffer.append(strRelease4);
                stringBuffer.append("NULL");
            }
        }
    }

    public static String calculateAscString(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = i; i3 != i + i2; i3++) {
            byte b = bArr[i3];
            if (b >= 32 && b <= 126) {
                stringBuffer.append((char) b);
            }
        }
        return stringBuffer.toString();
    }

    public static String dumpAsString(Object obj) {
        return dumpAsString(obj, false);
    }

    public static String dumpAsString(Object obj, boolean z) {
        ASN1Primitive aSN1Primitive;
        StringBuffer stringBuffer = new StringBuffer();
        if (obj instanceof ASN1Primitive) {
            aSN1Primitive = (ASN1Primitive) obj;
        } else {
            if (!(obj instanceof ASN1Encodable)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown object type ");
                sb.append(obj.toString());
                return StringBuilderCache.release(sb);
            }
            aSN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
        }
        _dumpAsString("", z, aSN1Primitive, stringBuffer);
        return stringBuffer.toString();
    }

    public static String dumpBinaryDataAsString(String str, byte[] bArr) {
        String strCalculateAscString;
        String strLineSeparator = Strings.lineSeparator();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("    ");
        String strRelease = StringBuilderCache.release(sb);
        stringBuffer.append(strLineSeparator);
        for (int i = 0; i < bArr.length; i += 32) {
            int length = bArr.length - i;
            stringBuffer.append(strRelease);
            if (length > 32) {
                stringBuffer.append(Strings.fromByteArray(Hex.encode(bArr, i, 32)));
                stringBuffer.append("    ");
                strCalculateAscString = calculateAscString(bArr, i, 32);
            } else {
                stringBuffer.append(Strings.fromByteArray(Hex.encode(bArr, i, bArr.length - i)));
                for (int length2 = bArr.length - i; length2 != 32; length2++) {
                    stringBuffer.append("  ");
                }
                stringBuffer.append("    ");
                strCalculateAscString = calculateAscString(bArr, i, bArr.length - i);
            }
            stringBuffer.append(strCalculateAscString);
            stringBuffer.append(strLineSeparator);
        }
        return stringBuffer.toString();
    }

    public static String outputApplicationSpecific(String str, String str2, boolean z, ASN1Primitive aSN1Primitive, String str3) {
        ASN1ApplicationSpecific aSN1ApplicationSpecific = ASN1ApplicationSpecific.getInstance(aSN1Primitive);
        StringBuffer stringBuffer = new StringBuffer();
        if (!aSN1ApplicationSpecific.isConstructed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            sb.append(" ApplicationSpecific[");
            sb.append(aSN1ApplicationSpecific.getApplicationTag());
            sb.append("] (");
            sb.append(Strings.fromByteArray(Hex.encode(aSN1ApplicationSpecific.getContents())));
            sb.append(")");
            sb.append(str3);
            return StringBuilderCache.release(sb);
        }
        try {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(aSN1ApplicationSpecific.getObject(16));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(str);
            sb2.append(" ApplicationSpecific[");
            sb2.append(aSN1ApplicationSpecific.getApplicationTag());
            sb2.append("]");
            sb2.append(str3);
            stringBuffer.append(StringBuilderCache.release(sb2));
            Enumeration objects = aSN1Sequence.getObjects();
            while (objects.hasMoreElements()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append("    ");
                _dumpAsString(StringBuilderCache.release(sb3), z, (ASN1Primitive) objects.nextElement(), stringBuffer);
            }
        } catch (IOException e) {
            stringBuffer.append(e);
        }
        return stringBuffer.toString();
    }
}
