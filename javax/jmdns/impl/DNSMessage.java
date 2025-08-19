package javax.jmdns.impl;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes43.dex */
public abstract class DNSMessage {
    public int _flags;
    public int _id;
    public boolean _multicast;
    public final List<DNSQuestion> _questions = Collections.synchronizedList(new LinkedList());
    public final List<DNSRecord> _answers = Collections.synchronizedList(new LinkedList());
    public final List<DNSRecord> _authoritativeAnswers = Collections.synchronizedList(new LinkedList());
    public final List<DNSRecord> _additionals = Collections.synchronizedList(new LinkedList());

    public Collection<? extends DNSRecord> getAdditionals() {
        return this._additionals;
    }

    public Collection<? extends DNSRecord> getAnswers() {
        return this._answers;
    }

    public Collection<? extends DNSRecord> getAuthorities() {
        return this._authoritativeAnswers;
    }

    public int getFlags() {
        return this._flags;
    }

    public Collection<? extends DNSQuestion> getQuestions() {
        return this._questions;
    }

    public boolean isMulticast() {
        return this._multicast;
    }

    public int getOperationCode() {
        return (this._flags & 30720) >> 11;
    }

    public int getId() {
        if (this._multicast) {
            return 0;
        }
        return this._id;
    }

    public int getNumberOfAdditionals() {
        return getAdditionals().size();
    }

    public int getNumberOfAnswers() {
        return getAnswers().size();
    }

    public int getNumberOfAuthorities() {
        return getAuthorities().size();
    }

    public int getNumberOfQuestions() {
        return getQuestions().size();
    }

    public boolean isAuthoritativeAnswer() {
        if ((this._flags & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean isQuery() {
        if ((this._flags & 32768) == 0) {
            return true;
        }
        return false;
    }

    public boolean isResponse() {
        if ((this._flags & 32768) == 32768) {
            return true;
        }
        return false;
    }

    public boolean isTruncated() {
        if ((this._flags & 512) != 0) {
            return true;
        }
        return false;
    }

    public boolean isValidResponseCode() {
        if ((this._flags & 15) == 0) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        if (getNumberOfQuestions() + getNumberOfAnswers() + getNumberOfAuthorities() + getNumberOfAdditionals() == 0) {
            return true;
        }
        return false;
    }

    public List<DNSRecord> getAllAnswers() {
        ArrayList arrayList = new ArrayList(this._answers.size() + this._authoritativeAnswers.size() + this._additionals.size());
        arrayList.addAll(this._answers);
        arrayList.addAll(this._authoritativeAnswers);
        arrayList.addAll(this._additionals);
        return arrayList;
    }

    public String print() {
        StringBuilder sb = new StringBuilder(CameraPositionSearchWaitTime.DEFAULT);
        sb.append(toString());
        sb.append("\n");
        for (DNSQuestion dNSQuestion : this._questions) {
            sb.append("\tquestion:      ");
            sb.append(dNSQuestion);
            sb.append("\n");
        }
        for (DNSRecord dNSRecord : this._answers) {
            sb.append("\tanswer:        ");
            sb.append(dNSRecord);
            sb.append("\n");
        }
        for (DNSRecord dNSRecord2 : this._authoritativeAnswers) {
            sb.append("\tauthoritative: ");
            sb.append(dNSRecord2);
            sb.append("\n");
        }
        for (DNSRecord dNSRecord3 : this._additionals) {
            sb.append("\tadditional:    ");
            sb.append(dNSRecord3);
            sb.append("\n");
        }
        return sb.toString();
    }

    public void setFlags(int i) {
        this._flags = i;
    }

    public void setId(int i) {
        this._id = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[LOOP:2: B:15:0x0057->B:48:?, LOOP_START, PHI: r1
      0x0057: PHI (r1v3 int) = (r1v1 int), (r1v4 int) binds: [B:14:0x0055, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[LOOP:0: B:3:0x000a->B:43:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String print(byte[] r10) {
        /*
            r9 = this;
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r0 = 4000(0xfa0, float:5.605E-42)
            r4.<init>(r0)
            int r5 = r10.length
            r8 = 0
            r3 = 0
        La:
            if (r3 >= r5) goto La2
            int r0 = r5 - r3
            r7 = 32
            int r6 = java.lang.Math.min(r7, r0)
            r0 = 16
            if (r3 >= r0) goto L8d
            r4.append(r7)
        L1b:
            r4.append(r7)
        L1e:
            r4.append(r7)
            java.lang.String r0 = java.lang.Integer.toHexString(r3)
            r4.append(r0)
            r0 = 58
            r4.append(r0)
            r1 = 0
        L2e:
            if (r1 >= r6) goto L55
            int r0 = r1 % 8
            if (r0 != 0) goto L37
            r4.append(r7)
        L37:
            int r2 = r3 + r1
            r0 = r10[r2]
            r0 = r0 & 240(0xf0, float:3.36E-43)
            int r0 = r0 >> 4
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r4.append(r0)
            r0 = r10[r2]
            r0 = r0 & 15
            int r0 = r0 >> r8
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r4.append(r0)
            int r1 = r1 + 1
            goto L2e
        L55:
            if (r1 >= r7) goto L68
        L57:
            int r0 = r1 % 8
            if (r0 != 0) goto L5e
            r4.append(r7)
        L5e:
            java.lang.String r0 = "  "
            r4.append(r0)
            int r1 = r1 + 1
            if (r1 >= r7) goto L68
            goto L57
        L68:
            java.lang.String r0 = "    "
            r4.append(r0)
            r2 = 0
        L6e:
            if (r2 >= r6) goto L92
            int r0 = r2 % 8
            if (r0 != 0) goto L77
            r4.append(r7)
        L77:
            int r0 = r3 + r2
            r0 = r10[r0]
            r1 = r0 & 255(0xff, float:3.57E-43)
            if (r1 <= r7) goto L8a
            r0 = 127(0x7f, float:1.78E-43)
            if (r1 >= r0) goto L8a
            char r0 = (char) r1
        L84:
            r4.append(r0)
            int r2 = r2 + 1
            goto L6e
        L8a:
            r0 = 46
            goto L84
        L8d:
            r0 = 256(0x100, float:3.59E-43)
            if (r3 >= r0) goto L1e
            goto L1b
        L92:
            java.lang.String r0 = "\n"
            r4.append(r0)
            int r3 = r3 + 32
            r0 = 2048(0x800, float:2.87E-42)
            if (r3 < r0) goto La
            java.lang.String r0 = "....\n"
            r4.append(r0)
        La2:
            java.lang.String r0 = r4.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.DNSMessage.print(byte[]):java.lang.String");
    }

    public DNSMessage(int i, int i2, boolean z) {
        this._flags = i;
        this._id = i2;
        this._multicast = z;
    }
}
