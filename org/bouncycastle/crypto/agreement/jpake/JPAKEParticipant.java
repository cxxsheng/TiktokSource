package org.bouncycastle.crypto.agreement.jpake;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public class JPAKEParticipant {
    public BigInteger b;
    public final Digest digest;
    public final BigInteger g;
    public BigInteger gx1;
    public BigInteger gx2;
    public BigInteger gx3;
    public BigInteger gx4;
    public final BigInteger p;
    public final String participantId;
    public String partnerParticipantId;
    public char[] password;
    public final BigInteger q;
    public final SecureRandom random;
    public int state;
    public BigInteger x1;
    public BigInteger x2;

    public JPAKEParticipant(String str, char[] cArr) {
        this(str, cArr, JPAKEPrimeOrderGroups.NIST_3072);
    }

    public JPAKEParticipant(String str, char[] cArr, JPAKEPrimeOrderGroup jPAKEPrimeOrderGroup) {
        this(str, cArr, jPAKEPrimeOrderGroup, new SHA256Digest(), CryptoServicesRegistrar.getSecureRandom());
    }

    public JPAKEParticipant(String str, char[] cArr, JPAKEPrimeOrderGroup jPAKEPrimeOrderGroup, Digest digest, SecureRandom secureRandom) {
        JPAKEUtil.validateNotNull(str, "participantId");
        JPAKEUtil.validateNotNull(cArr, "password");
        JPAKEUtil.validateNotNull(jPAKEPrimeOrderGroup, "p");
        JPAKEUtil.validateNotNull(digest, "digest");
        JPAKEUtil.validateNotNull(secureRandom, "random");
        if (cArr.length == 0) {
            throw new IllegalArgumentException("Password must not be empty.");
        }
        this.participantId = str;
        this.password = Arrays.copyOf(cArr, cArr.length);
        this.p = jPAKEPrimeOrderGroup.getP();
        this.q = jPAKEPrimeOrderGroup.getQ();
        this.g = jPAKEPrimeOrderGroup.getG();
        this.digest = digest;
        this.random = secureRandom;
        this.state = 0;
    }

    public BigInteger calculateKeyingMaterial() {
        int i = this.state;
        if (i >= 50) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key already calculated for ");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i < 40) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Round2 payload must be validated prior to creating key for ");
            sb2.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        BigInteger bigIntegerCalculateS = JPAKEUtil.calculateS(this.password);
        Arrays.fill(this.password, (char) 0);
        this.password = null;
        BigInteger bigIntegerCalculateKeyingMaterial = JPAKEUtil.calculateKeyingMaterial(this.p, this.q, this.gx4, this.x2, bigIntegerCalculateS, this.b);
        this.x1 = null;
        this.x2 = null;
        this.b = null;
        this.state = 50;
        return bigIntegerCalculateKeyingMaterial;
    }

    public JPAKERound1Payload createRound1PayloadToSend() {
        if (this.state >= 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Round1 payload already created for ");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.x1 = JPAKEUtil.generateX1(this.q, this.random);
        this.x2 = JPAKEUtil.generateX2(this.q, this.random);
        this.gx1 = JPAKEUtil.calculateGx(this.p, this.g, this.x1);
        this.gx2 = JPAKEUtil.calculateGx(this.p, this.g, this.x2);
        BigInteger[] bigIntegerArrCalculateZeroKnowledgeProof = JPAKEUtil.calculateZeroKnowledgeProof(this.p, this.q, this.g, this.gx1, this.x1, this.participantId, this.digest, this.random);
        BigInteger[] bigIntegerArrCalculateZeroKnowledgeProof2 = JPAKEUtil.calculateZeroKnowledgeProof(this.p, this.q, this.g, this.gx2, this.x2, this.participantId, this.digest, this.random);
        this.state = 10;
        return new JPAKERound1Payload(this.participantId, this.gx1, this.gx2, bigIntegerArrCalculateZeroKnowledgeProof, bigIntegerArrCalculateZeroKnowledgeProof2);
    }

    public JPAKERound2Payload createRound2PayloadToSend() {
        int i = this.state;
        if (i >= 30) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Round2 payload already created for ");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i < 20) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Round1 payload must be validated prior to creating Round2 payload for ");
            sb2.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        BigInteger bigIntegerCalculateGA = JPAKEUtil.calculateGA(this.p, this.gx1, this.gx3, this.gx4);
        BigInteger bigIntegerCalculateX2s = JPAKEUtil.calculateX2s(this.q, this.x2, JPAKEUtil.calculateS(this.password));
        BigInteger bigIntegerCalculateA = JPAKEUtil.calculateA(this.p, this.q, bigIntegerCalculateGA, bigIntegerCalculateX2s);
        BigInteger[] bigIntegerArrCalculateZeroKnowledgeProof = JPAKEUtil.calculateZeroKnowledgeProof(this.p, this.q, bigIntegerCalculateGA, bigIntegerCalculateA, bigIntegerCalculateX2s, this.participantId, this.digest, this.random);
        this.state = 30;
        return new JPAKERound2Payload(this.participantId, bigIntegerCalculateA, bigIntegerArrCalculateZeroKnowledgeProof);
    }

    public JPAKERound3Payload createRound3PayloadToSend(BigInteger bigInteger) {
        int i = this.state;
        if (i >= 60) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Round3 payload already created for ");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i >= 50) {
            BigInteger bigIntegerCalculateMacTag = JPAKEUtil.calculateMacTag(this.participantId, this.partnerParticipantId, this.gx1, this.gx2, this.gx3, this.gx4, bigInteger, this.digest);
            this.state = 60;
            return new JPAKERound3Payload(this.participantId, bigIntegerCalculateMacTag);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Keying material must be calculated prior to creating Round3 payload for ");
        sb2.append(this.participantId);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public int getState() {
        return this.state;
    }

    public void validateRound1PayloadReceived(JPAKERound1Payload jPAKERound1Payload) throws CryptoException {
        if (this.state >= 20) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Validation already attempted for round1 payload for");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.partnerParticipantId = jPAKERound1Payload.getParticipantId();
        this.gx3 = jPAKERound1Payload.getGx1();
        this.gx4 = jPAKERound1Payload.getGx2();
        BigInteger[] knowledgeProofForX1 = jPAKERound1Payload.getKnowledgeProofForX1();
        BigInteger[] knowledgeProofForX2 = jPAKERound1Payload.getKnowledgeProofForX2();
        JPAKEUtil.validateParticipantIdsDiffer(this.participantId, jPAKERound1Payload.getParticipantId());
        JPAKEUtil.validateGx4(this.gx4);
        JPAKEUtil.validateZeroKnowledgeProof(this.p, this.q, this.g, this.gx3, knowledgeProofForX1, jPAKERound1Payload.getParticipantId(), this.digest);
        JPAKEUtil.validateZeroKnowledgeProof(this.p, this.q, this.g, this.gx4, knowledgeProofForX2, jPAKERound1Payload.getParticipantId(), this.digest);
        this.state = 20;
    }

    public void validateRound2PayloadReceived(JPAKERound2Payload jPAKERound2Payload) throws CryptoException {
        int i = this.state;
        if (i >= 40) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Validation already attempted for round2 payload for");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i < 20) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Round1 payload must be validated prior to validating Round2 payload for ");
            sb2.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        BigInteger bigIntegerCalculateGA = JPAKEUtil.calculateGA(this.p, this.gx3, this.gx1, this.gx2);
        this.b = jPAKERound2Payload.getA();
        BigInteger[] knowledgeProofForX2s = jPAKERound2Payload.getKnowledgeProofForX2s();
        JPAKEUtil.validateParticipantIdsDiffer(this.participantId, jPAKERound2Payload.getParticipantId());
        JPAKEUtil.validateParticipantIdsEqual(this.partnerParticipantId, jPAKERound2Payload.getParticipantId());
        JPAKEUtil.validateGa(bigIntegerCalculateGA);
        JPAKEUtil.validateZeroKnowledgeProof(this.p, this.q, bigIntegerCalculateGA, this.b, knowledgeProofForX2s, jPAKERound2Payload.getParticipantId(), this.digest);
        this.state = 40;
    }

    public void validateRound3PayloadReceived(JPAKERound3Payload jPAKERound3Payload, BigInteger bigInteger) throws CryptoException {
        int i = this.state;
        if (i >= 70) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Validation already attempted for round3 payload for");
            sb.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i < 50) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Keying material must be calculated validated prior to validating Round3 payload for ");
            sb2.append(this.participantId);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        JPAKEUtil.validateParticipantIdsDiffer(this.participantId, jPAKERound3Payload.getParticipantId());
        JPAKEUtil.validateParticipantIdsEqual(this.partnerParticipantId, jPAKERound3Payload.getParticipantId());
        JPAKEUtil.validateMacTag(this.participantId, this.partnerParticipantId, this.gx1, this.gx2, this.gx3, this.gx4, bigInteger, this.digest, jPAKERound3Payload.getMacTag());
        this.gx1 = null;
        this.gx2 = null;
        this.gx3 = null;
        this.gx4 = null;
        this.state = 70;
    }
}
