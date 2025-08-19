package javax.jmdns.impl;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSLabel;
import javax.jmdns.impl.constants.DNSOptionCode;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public final class DNSIncoming extends DNSMessage {
    public static final String TAG = "DNSIncoming";
    public static boolean USE_DOMAIN_NAME_FORMAT_FOR_SRV_TARGET = true;
    public static final char[] _nibbleToHex = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final MessageInputStream _messageInputStream;
    public final DatagramPacket _packet;
    public final long _receivedTime;
    public int _senderUDPPayload;

    /* renamed from: javax_jmdns_impl_DNSIncoming_-402775911_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1848x28c5c6ef(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-402775911);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public int getSenderUDPPayload() {
        return this._senderUDPPayload;
    }

    public static class MessageInputStream extends ByteArrayInputStream {
        public static final String TAG = MessageInputStream.class.getSimpleName();
        public final Map<Integer, String> _names;

        public int readByte() {
            return read();
        }

        public int readUnsignedByte() {
            return read() & 255;
        }

        public int readInt() {
            return (readUnsignedShort() << 16) | readUnsignedShort();
        }

        public String readNonNameString() {
            return readUTF(readUnsignedByte());
        }

        public int readUnsignedShort() {
            return (readUnsignedByte() << 8) | readUnsignedByte();
        }

        public synchronized int peek() {
            int i;
            int i2 = ((ByteArrayInputStream) this).pos;
            if (i2 < ((ByteArrayInputStream) this).count) {
                i = ((ByteArrayInputStream) this).buf[i2] & 255;
            } else {
                i = -1;
            }
            return i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public String readName() {
            HashMap map = new HashMap();
            StringBuilder sb = new StringBuilder();
            while (true) {
                int unsignedByte = readUnsignedByte();
                if (unsignedByte == 0) {
                    break;
                }
                int i = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.labelForByte(unsignedByte).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            String str = TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Unsupported DNS label type: '");
                            sb2.append(Integer.toHexString(unsignedByte & 192));
                            sb2.append("'");
                            JmdnsLogger.warn(str, StringBuilderCache.release(sb2));
                        } else {
                            JmdnsLogger.debug(TAG, "Extended label are not currently supported.");
                        }
                    } else {
                        int iLabelValue = (DNSLabel.labelValue(unsignedByte) << 8) | readUnsignedByte();
                        String str2 = this._names.get(Integer.valueOf(iLabelValue));
                        if (str2 == null) {
                            String str3 = TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Bad domain name: possible circular name detected. Bad offset: 0x");
                            sb3.append(Integer.toHexString(iLabelValue));
                            sb3.append(" at 0x");
                            sb3.append(Integer.toHexString(((ByteArrayInputStream) this).pos - 2));
                            JmdnsLogger.warn(str3, StringBuilderCache.release(sb3));
                            str2 = "";
                        }
                        sb.append(str2);
                        Iterator it = map.values().iterator();
                        while (it.hasNext()) {
                            ((StringBuilder) it.next()).append(str2);
                        }
                    }
                } else {
                    int i2 = ((ByteArrayInputStream) this).pos - 1;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(readUTF(unsignedByte));
                    sb4.append(".");
                    String strRelease = StringBuilderCache.release(sb4);
                    sb.append(strRelease);
                    Iterator it2 = map.values().iterator();
                    while (it2.hasNext()) {
                        ((StringBuilder) it2.next()).append(strRelease);
                    }
                    map.put(Integer.valueOf(i2), new StringBuilder(strRelease));
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                this._names.put(entry.getKey(), ((StringBuilder) entry.getValue()).toString());
            }
            return sb.toString();
        }

        public byte[] readBytes(int i) {
            byte[] bArr = new byte[i];
            read(bArr, 0, i);
            return bArr;
        }

        public String readUTF(int i) {
            int i2;
            int unsignedByte;
            StringBuilder sb = new StringBuilder(i);
            int i3 = 0;
            while (i3 < i) {
                int unsignedByte2 = readUnsignedByte();
                switch (unsignedByte2 >> 4) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    default:
                        i2 = (unsignedByte2 & 63) << 4;
                        unsignedByte = readUnsignedByte() & 15;
                        unsignedByte2 = i2 | unsignedByte;
                        i3++;
                        break;
                    case 12:
                    case 13:
                        i2 = (unsignedByte2 & 31) << 6;
                        unsignedByte = readUnsignedByte() & 63;
                        unsignedByte2 = i2 | unsignedByte;
                        i3++;
                        break;
                    case 14:
                        unsignedByte2 = ((unsignedByte2 & 15) << 12) | ((readUnsignedByte() & 63) << 6) | (readUnsignedByte() & 63);
                        i3++;
                        i3++;
                        break;
                }
                sb.append((char) unsignedByte2);
                i3++;
            }
            return sb.toString();
        }

        public MessageInputStream(byte[] bArr, int i) {
            this(bArr, 0, i);
        }

        public MessageInputStream(byte[] bArr, int i, int i2) {
            super(bArr, i, i2);
            this._names = new HashMap();
        }
    }

    public int elapseSinceArrival() {
        return (int) (System.currentTimeMillis() - this._receivedTime);
    }

    public DNSIncoming clone() {
        DNSIncoming dNSIncoming = new DNSIncoming(getFlags(), getId(), isMulticast(), this._packet, this._receivedTime);
        dNSIncoming._senderUDPPayload = this._senderUDPPayload;
        dNSIncoming._questions.addAll(this._questions);
        dNSIncoming._answers.addAll(this._answers);
        dNSIncoming._authoritativeAnswers.addAll(this._authoritativeAnswers);
        dNSIncoming._additionals.addAll(this._additionals);
        return dNSIncoming;
    }

    private DNSQuestion readQuestion() {
        String name = this._messageInputStream.readName();
        DNSRecordType dNSRecordTypeTypeForIndex = DNSRecordType.typeForIndex(this._messageInputStream.readUnsignedShort());
        if (dNSRecordTypeTypeForIndex == DNSRecordType.TYPE_IGNORE) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not find record type: ");
            sb.append(print(true));
            JmdnsLogger.warn(str, StringBuilderCache.release(sb));
        }
        int unsignedShort = this._messageInputStream.readUnsignedShort();
        DNSRecordClass dNSRecordClassClassForIndex = DNSRecordClass.classForIndex(unsignedShort);
        return DNSQuestion.newQuestion(name, dNSRecordTypeTypeForIndex, dNSRecordClassClassForIndex, dNSRecordClassClassForIndex.isUnique(unsignedShort));
    }

    /* renamed from: javax.jmdns.impl.DNSIncoming$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSLabel;
        public static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode;
        public static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSRecordType;

        static {
            int[] iArr = new int[DNSRecordType.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSRecordType = iArr;
            try {
                iArr[DNSRecordType.TYPE_A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_AAAA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_CNAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_PTR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_TXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_SRV.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_HINFO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_OPT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[DNSOptionCode.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode = iArr2;
            try {
                iArr2[DNSOptionCode.Owner.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.LLQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.NSID.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.UL.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSOptionCode[DNSOptionCode.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr3 = new int[DNSLabel.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSLabel = iArr3;
            try {
                iArr3[DNSLabel.Standard.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.Compressed.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.Extended.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSLabel[DNSLabel.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (isQuery()) {
            str = "dns[query,";
        } else {
            str = "dns[response,";
        }
        sb.append(str);
        if (this._packet.getAddress() != null) {
            sb.append(m1848x28c5c6ef(this._packet.getAddress()));
        }
        sb.append(':');
        sb.append(this._packet.getPort());
        sb.append(", length=");
        sb.append(this._packet.getLength());
        sb.append(", id=0x");
        sb.append(Integer.toHexString(getId()));
        if (getFlags() != 0) {
            sb.append(", flags=0x");
            sb.append(Integer.toHexString(getFlags()));
            if ((getFlags() & 32768) != 0) {
                sb.append(":r");
            }
            if ((getFlags() & 1024) != 0) {
                sb.append(":aa");
            }
            if ((getFlags() & 512) != 0) {
                sb.append(":tc");
            }
        }
        if (getNumberOfQuestions() > 0) {
            sb.append(", questions=");
            sb.append(getNumberOfQuestions());
        }
        if (getNumberOfAnswers() > 0) {
            sb.append(", answers=");
            sb.append(getNumberOfAnswers());
        }
        if (getNumberOfAuthorities() > 0) {
            sb.append(", authorities=");
            sb.append(getNumberOfAuthorities());
        }
        if (getNumberOfAdditionals() > 0) {
            sb.append(", additionals=");
            sb.append(getNumberOfAdditionals());
        }
        if (getNumberOfQuestions() > 0) {
            sb.append("\nquestions:");
            for (DNSQuestion dNSQuestion : this._questions) {
                sb.append("\n\t");
                sb.append(dNSQuestion);
            }
        }
        if (getNumberOfAnswers() > 0) {
            sb.append("\nanswers:");
            for (DNSRecord dNSRecord : this._answers) {
                sb.append("\n\t");
                sb.append(dNSRecord);
            }
        }
        if (getNumberOfAuthorities() > 0) {
            sb.append("\nauthorities:");
            for (DNSRecord dNSRecord2 : this._authoritativeAnswers) {
                sb.append("\n\t");
                sb.append(dNSRecord2);
            }
        }
        if (getNumberOfAdditionals() > 0) {
            sb.append("\nadditionals:");
            for (DNSRecord dNSRecord3 : this._additionals) {
                sb.append("\n\t");
                sb.append(dNSRecord3);
            }
        }
        sb.append(']');
        return sb.toString();
    }

    private String _hexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            char[] cArr = _nibbleToHex;
            sb.append(cArr[i / 16]);
            sb.append(cArr[i % 16]);
        }
        return sb.toString();
    }

    public void append(DNSIncoming dNSIncoming) {
        if (isQuery() && isTruncated() && dNSIncoming.isQuery()) {
            this._questions.addAll(dNSIncoming.getQuestions());
            this._answers.addAll(dNSIncoming.getAnswers());
            this._authoritativeAnswers.addAll(dNSIncoming.getAuthorities());
            this._additionals.addAll(dNSIncoming.getAdditionals());
            return;
        }
        throw new IllegalArgumentException();
    }

    public String print(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(print());
        if (z) {
            int length = this._packet.getLength();
            byte[] bArr = new byte[length];
            System.arraycopy(this._packet.getData(), 0, bArr, 0, length);
            sb.append(print(bArr));
        }
        return sb.toString();
    }

    private boolean isIPv4MappedIPv6Address(byte[] bArr) {
        if (bArr[0] != 0 || bArr[1] != 0 || bArr[2] != 0 || bArr[3] != 0 || bArr[4] != 0 || bArr[5] != 0 || bArr[6] != 0 || bArr[7] != 0 || bArr[8] != 0 || bArr[9] != 0 || bArr[10] != -1 || bArr[11] != -1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DNSIncoming(DatagramPacket datagramPacket) throws IOException {
        boolean z;
        int i = 0;
        if (datagramPacket.getPort() == DNSConstants.MDNS_PORT) {
            z = true;
        } else {
            z = false;
        }
        super(0, 0, z);
        this._packet = datagramPacket;
        InetAddress address = datagramPacket.getAddress();
        MessageInputStream messageInputStream = new MessageInputStream(datagramPacket.getData(), datagramPacket.getLength());
        this._messageInputStream = messageInputStream;
        this._receivedTime = System.currentTimeMillis();
        this._senderUDPPayload = 1460;
        try {
            try {
                setId(messageInputStream.readUnsignedShort());
                setFlags(messageInputStream.readUnsignedShort());
                if (getOperationCode() <= 0) {
                    int unsignedShort = messageInputStream.readUnsignedShort();
                    int unsignedShort2 = messageInputStream.readUnsignedShort();
                    int unsignedShort3 = messageInputStream.readUnsignedShort();
                    int unsignedShort4 = messageInputStream.readUnsignedShort();
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DNSIncoming() questions:");
                    sb.append(unsignedShort);
                    sb.append(" answers:");
                    sb.append(unsignedShort2);
                    sb.append(" authorities:");
                    sb.append(unsignedShort3);
                    sb.append(" additionals:");
                    sb.append(unsignedShort4);
                    JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                    if ((unsignedShort * 5) + ((unsignedShort2 + unsignedShort3 + unsignedShort4) * 11) <= datagramPacket.getLength()) {
                        if (unsignedShort > 0) {
                            int i2 = 0;
                            do {
                                this._questions.add(readQuestion());
                                i2++;
                            } while (i2 < unsignedShort);
                        }
                        if (unsignedShort2 > 0) {
                            int i3 = 0;
                            do {
                                DNSRecord answer = readAnswer(address);
                                if (answer != null) {
                                    this._answers.add(answer);
                                }
                                i3++;
                            } while (i3 < unsignedShort2);
                        }
                        if (unsignedShort3 > 0) {
                            int i4 = 0;
                            do {
                                DNSRecord answer2 = readAnswer(address);
                                if (answer2 != null) {
                                    this._authoritativeAnswers.add(answer2);
                                }
                                i4++;
                            } while (i4 < unsignedShort3);
                        }
                        if (unsignedShort4 > 0) {
                            do {
                                DNSRecord answer3 = readAnswer(address);
                                if (answer3 != null) {
                                    this._additionals.add(answer3);
                                }
                                i++;
                            } while (i < unsignedShort4);
                        }
                        if (this._messageInputStream.available() <= 0) {
                            try {
                                this._messageInputStream.close();
                                return;
                            } catch (Exception unused) {
                                JmdnsLogger.warn(TAG, "MessageInputStream close error");
                                return;
                            }
                        }
                        throw new IOException("Received a message with the wrong length.");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("questions:");
                    sb2.append(unsignedShort);
                    sb2.append(" answers:");
                    sb2.append(unsignedShort2);
                    sb2.append(" authorities:");
                    sb2.append(unsignedShort3);
                    sb2.append(" additionals:");
                    sb2.append(unsignedShort4);
                    throw new IOException(StringBuilderCache.release(sb2));
                }
                throw new IOException("Received a message with a non standard operation code. Currently unsupported in the specification.");
            } catch (Throwable th) {
                try {
                    this._messageInputStream.close();
                    throw th;
                } catch (Exception unused2) {
                    JmdnsLogger.warn(TAG, "MessageInputStream close error");
                    throw th;
                }
            }
        } catch (Exception e) {
            String str2 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DNSIncoming() dump ");
            sb3.append(print(true));
            sb3.append("\n exception ");
            JmdnsLogger.warn(str2, StringBuilderCache.release(sb3), e);
            IOException iOException = new IOException("DNSIncoming corrupted message");
            iOException.initCause(e);
            throw iOException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0318  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private javax.jmdns.impl.DNSRecord readAnswer(java.net.InetAddress r21) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.DNSIncoming.readAnswer(java.net.InetAddress):javax.jmdns.impl.DNSRecord");
    }

    public DNSIncoming(int i, int i2, boolean z, DatagramPacket datagramPacket, long j) {
        super(i, i2, z);
        this._packet = datagramPacket;
        this._messageInputStream = new MessageInputStream(datagramPacket.getData(), datagramPacket.getLength());
        this._receivedTime = j;
    }
}
