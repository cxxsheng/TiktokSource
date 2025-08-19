package javax.jmdns.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes43.dex */
public final class DNSOutgoing extends DNSMessage {
    public static boolean USE_DOMAIN_NAME_COMPRESSION = true;
    public final MessageOutputStream _additionalsAnswersBytes;
    public final MessageOutputStream _answersBytes;
    public final MessageOutputStream _authoritativeAnswersBytes;
    public InetSocketAddress _destination;
    public int _maxUDPPayload;
    public Map<String, Integer> _names;
    public final MessageOutputStream _questionsBytes;

    public InetSocketAddress getDestination() {
        return this._destination;
    }

    public int getMaxUDPPayload() {
        return this._maxUDPPayload;
    }

    public int availableSpace() {
        return ((((this._maxUDPPayload - 12) - this._questionsBytes.size()) - this._answersBytes.size()) - this._authoritativeAnswersBytes.size()) - this._additionalsAnswersBytes.size();
    }

    public byte[] data() {
        int id;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this._names.clear();
        MessageOutputStream messageOutputStream = new MessageOutputStream(this._maxUDPPayload, this);
        if (this._multicast) {
            id = 0;
        } else {
            id = getId();
        }
        messageOutputStream.writeShort(id);
        messageOutputStream.writeShort(getFlags());
        messageOutputStream.writeShort(getNumberOfQuestions());
        messageOutputStream.writeShort(getNumberOfAnswers());
        messageOutputStream.writeShort(getNumberOfAuthorities());
        messageOutputStream.writeShort(getNumberOfAdditionals());
        Iterator<DNSQuestion> it = this._questions.iterator();
        while (it.hasNext()) {
            messageOutputStream.writeQuestion(it.next());
        }
        Iterator<DNSRecord> it2 = this._answers.iterator();
        while (it2.hasNext()) {
            messageOutputStream.writeRecord(it2.next(), jCurrentTimeMillis);
        }
        Iterator<DNSRecord> it3 = this._authoritativeAnswers.iterator();
        while (it3.hasNext()) {
            messageOutputStream.writeRecord(it3.next(), jCurrentTimeMillis);
        }
        Iterator<DNSRecord> it4 = this._additionals.iterator();
        while (it4.hasNext()) {
            messageOutputStream.writeRecord(it4.next(), jCurrentTimeMillis);
        }
        byte[] byteArray = messageOutputStream.toByteArray();
        try {
            messageOutputStream.close();
        } catch (IOException unused) {
        }
        return byteArray;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (isQuery()) {
            str = "dns[query:";
        } else {
            str = "dns[response:";
        }
        sb.append(str);
        sb.append(" id=0x");
        sb.append(Integer.toHexString(getId()));
        if (getFlags() != 0) {
            sb.append(", flags=0x");
            sb.append(Integer.toHexString(getFlags()));
            if (isResponse()) {
                sb.append(":r");
            }
            if (isAuthoritativeAnswer()) {
                sb.append(":aa");
            }
            if (isTruncated()) {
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
        sb.append("\nnames=");
        sb.append(this._names);
        sb.append("]");
        return sb.toString();
    }

    public void setDestination(InetSocketAddress inetSocketAddress) {
        this._destination = inetSocketAddress;
    }

    public static class MessageOutputStream extends ByteArrayOutputStream {
        public final int _offset;
        public final DNSOutgoing _out;

        public void writeByte(int i) {
            write(i & 255);
        }

        @Override // java.io.ByteArrayOutputStream
        public void writeBytes(byte[] bArr) {
            if (bArr != null) {
                writeBytes(bArr, 0, bArr.length);
            }
        }

        public void writeName(String str) {
            writeName(str, true);
        }

        public void writeInt(int i) {
            writeShort(i >> 16);
            writeShort(i);
        }

        public void writeShort(int i) {
            writeByte(i >> 8);
            writeByte(i);
        }

        public static int indexOfSeparator(String str) {
            int iIndexOf;
            int i = 0;
            while (true) {
                iIndexOf = str.indexOf(46, i);
                if (iIndexOf < 0) {
                    return -1;
                }
                if (iIndexOf == 0 || str.charAt(iIndexOf - 1) != '\\') {
                    break;
                }
                i = iIndexOf + 1;
            }
            return iIndexOf;
        }

        public void writeQuestion(DNSQuestion dNSQuestion) {
            writeName(dNSQuestion.getName());
            writeShort(dNSQuestion.getRecordType().indexValue());
            writeShort(dNSQuestion.getRecordClass().indexValue());
        }

        public MessageOutputStream(int i, DNSOutgoing dNSOutgoing) {
            this(i, dNSOutgoing, 0);
        }

        public void writeName(String str, boolean z) {
            while (true) {
                int iIndexOfSeparator = indexOfSeparator(str);
                if (iIndexOfSeparator < 0) {
                    iIndexOfSeparator = str.length();
                }
                if (iIndexOfSeparator <= 0) {
                    writeByte(0);
                    return;
                }
                String strReplace = str.substring(0, iIndexOfSeparator).replace("\\.", ".");
                if (z && DNSOutgoing.USE_DOMAIN_NAME_COMPRESSION) {
                    Integer num = this._out._names.get(str);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        writeByte((iIntValue >> 8) | 192);
                        writeByte(iIntValue & 255);
                        return;
                    }
                    this._out._names.put(str, Integer.valueOf(size() + this._offset));
                    writeUTF(strReplace, 0, strReplace.length());
                } else {
                    writeUTF(strReplace, 0, strReplace.length());
                }
                str = str.substring(iIndexOfSeparator);
                if (str.startsWith(".")) {
                    str = str.substring(1);
                }
            }
        }

        public void writeRecord(DNSRecord dNSRecord, long j) {
            int i;
            int remainingTTL;
            writeName(dNSRecord.getName());
            writeShort(dNSRecord.getRecordType().indexValue());
            int iIndexValue = dNSRecord.getRecordClass().indexValue();
            if (dNSRecord.isUnique() && this._out.isMulticast()) {
                i = 32768;
            } else {
                i = 0;
            }
            writeShort(iIndexValue | i);
            if (j == 0) {
                remainingTTL = dNSRecord.getTTL();
            } else {
                remainingTTL = dNSRecord.getRemainingTTL(j);
            }
            writeInt(remainingTTL);
            MessageOutputStream messageOutputStream = new MessageOutputStream(512, this._out, this._offset + size() + 2);
            dNSRecord.write(messageOutputStream);
            byte[] byteArray = messageOutputStream.toByteArray();
            writeShort(byteArray.length);
            write(byteArray, 0, byteArray.length);
        }

        public MessageOutputStream(int i, DNSOutgoing dNSOutgoing, int i2) {
            super(i);
            this._out = dNSOutgoing;
            this._offset = i2;
        }

        public void writeBytes(String str, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                writeByte(str.charAt(i + i3));
            }
        }

        public void writeBytes(byte[] bArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                writeByte(bArr[i + i3]);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void writeUTF(java.lang.String r8, int r9, int r10) {
            /*
                r7 = this;
                r4 = 0
                r6 = 0
                r5 = 0
            L3:
                r3 = 127(0x7f, float:1.78E-43)
                r2 = 2047(0x7ff, float:2.868E-42)
                r1 = 1
                if (r6 >= r10) goto L21
                int r0 = r9 + r6
                char r0 = r8.charAt(r0)
                if (r0 < r1) goto L1e
                if (r0 > r3) goto L19
                int r5 = r5 + 1
            L16:
                int r6 = r6 + 1
                goto L3
            L19:
                if (r0 <= r2) goto L1e
                int r5 = r5 + 3
                goto L16
            L1e:
                int r5 = r5 + 2
                goto L16
            L21:
                r7.writeByte(r5)
            L24:
                if (r4 >= r10) goto L67
                int r0 = r9 + r4
                char r5 = r8.charAt(r0)
                if (r5 < r1) goto L54
                if (r5 > r3) goto L36
                r7.writeByte(r5)
            L33:
                int r4 = r4 + 1
                goto L24
            L36:
                if (r5 <= r2) goto L54
                int r0 = r5 >> 12
                r0 = r0 & 15
                r0 = r0 | 224(0xe0, float:3.14E-43)
                r7.writeByte(r0)
                int r0 = r5 >> 6
                r0 = r0 & 63
                r0 = r0 | 128(0x80, float:1.794E-43)
                r7.writeByte(r0)
                int r0 = r5 >> 0
                r0 = r0 & 63
                r0 = r0 | 128(0x80, float:1.794E-43)
                r7.writeByte(r0)
                goto L33
            L54:
                int r0 = r5 >> 6
                r0 = r0 & 31
                r0 = r0 | 192(0xc0, float:2.69E-43)
                r7.writeByte(r0)
                int r0 = r5 >> 0
                r0 = r0 & 63
                r0 = r0 | 128(0x80, float:1.794E-43)
                r7.writeByte(r0)
                goto L33
            L67:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.DNSOutgoing.MessageOutputStream.writeUTF(java.lang.String, int, int):void");
        }
    }

    public DNSOutgoing(int i) {
        this(i, true, 1460);
    }

    public String print(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(print());
        if (z) {
            sb.append(print(data()));
        }
        return sb.toString();
    }

    public void addAuthorativeAnswer(DNSRecord dNSRecord) throws IOException {
        MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
        messageOutputStream.writeRecord(dNSRecord, 0L);
        byte[] byteArray = messageOutputStream.toByteArray();
        messageOutputStream.close();
        if (byteArray.length < availableSpace()) {
            this._authoritativeAnswers.add(dNSRecord);
            this._authoritativeAnswersBytes.write(byteArray, 0, byteArray.length);
            return;
        }
        throw new IOException("message full");
    }

    public void addQuestion(DNSQuestion dNSQuestion) throws IOException {
        MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
        messageOutputStream.writeQuestion(dNSQuestion);
        byte[] byteArray = messageOutputStream.toByteArray();
        messageOutputStream.close();
        if (byteArray.length < availableSpace()) {
            this._questions.add(dNSQuestion);
            this._questionsBytes.write(byteArray, 0, byteArray.length);
            return;
        }
        throw new IOException("message full");
    }

    public DNSOutgoing(int i, boolean z) {
        this(i, z, 1460);
    }

    public void addAnswer(DNSIncoming dNSIncoming, DNSRecord dNSRecord) {
        if (dNSIncoming == null || !dNSRecord.suppressedBy(dNSIncoming)) {
            addAnswer(dNSRecord, 0L);
        }
    }

    public void addAdditionalAnswer(DNSIncoming dNSIncoming, DNSRecord dNSRecord) throws IOException {
        MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
        messageOutputStream.writeRecord(dNSRecord, 0L);
        byte[] byteArray = messageOutputStream.toByteArray();
        messageOutputStream.close();
        if (byteArray.length < availableSpace()) {
            this._additionals.add(dNSRecord);
            this._additionalsAnswersBytes.write(byteArray, 0, byteArray.length);
            return;
        }
        throw new IOException("message full");
    }

    public void addAnswer(DNSRecord dNSRecord, long j) throws IOException {
        if (dNSRecord != null) {
            if (j == 0 || !dNSRecord.isExpired(j)) {
                MessageOutputStream messageOutputStream = new MessageOutputStream(512, this);
                messageOutputStream.writeRecord(dNSRecord, j);
                byte[] byteArray = messageOutputStream.toByteArray();
                messageOutputStream.close();
                if (byteArray.length < availableSpace()) {
                    this._answers.add(dNSRecord);
                    this._answersBytes.write(byteArray, 0, byteArray.length);
                    return;
                }
                throw new IOException("message full");
            }
        }
    }

    public DNSOutgoing(int i, boolean z, int i2) {
        int i3;
        super(i, 0, z);
        this._names = new HashMap();
        if (i2 > 0) {
            i3 = i2;
        } else {
            i3 = 1460;
        }
        this._maxUDPPayload = i3;
        this._questionsBytes = new MessageOutputStream(i2, this);
        this._answersBytes = new MessageOutputStream(i2, this);
        this._authoritativeAnswersBytes = new MessageOutputStream(i2, this);
        this._additionalsAnswersBytes = new MessageOutputStream(i2, this);
    }
}
