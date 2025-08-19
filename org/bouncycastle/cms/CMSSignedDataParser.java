package org.bouncycastle.cms;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Generator;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetStringParser;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1SetParser;
import org.bouncycastle.asn1.ASN1StreamParser;
import org.bouncycastle.asn1.BERSequenceGenerator;
import org.bouncycastle.asn1.BERSetParser;
import org.bouncycastle.asn1.BERTaggedObject;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.asn1.cms.ContentInfoParser;
import org.bouncycastle.asn1.cms.SignedDataParser;
import org.bouncycastle.asn1.cms.SignerInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.io.Streams;

/* loaded from: classes41.dex */
public class CMSSignedDataParser extends CMSContentInfoParser {
    public static final CMSSignedHelper HELPER = CMSSignedHelper.INSTANCE;
    public ASN1Set _certSet;
    public ASN1Set _crlSet;
    public boolean _isCertCrlParsed;
    public CMSTypedStream _signedContent;
    public ASN1ObjectIdentifier _signedContentType;
    public SignedDataParser _signedData;
    public SignerInformationStore _signerInfoStore;
    public Set<AlgorithmIdentifier> digestAlgorithms;
    public Map digests;

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider, InputStream inputStream) {
        this(digestCalculatorProvider, (CMSTypedStream) null, inputStream);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081 A[Catch: IOException -> 0x0094, PHI: r2
      0x0081: PHI (r2v2 org.bouncycastle.cms.CMSTypedStream) = (r2v1 org.bouncycastle.cms.CMSTypedStream), (r2v3 org.bouncycastle.cms.CMSTypedStream) binds: [B:17:0x007b, B:13:0x0068] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {IOException -> 0x0094, blocks: (B:3:0x0003, B:4:0x0025, B:6:0x002b, B:7:0x0032, B:9:0x0038, B:10:0x0042, B:12:0x0057, B:14:0x006a, B:23:0x008d, B:24:0x0091, B:22:0x0086, B:19:0x0081, B:16:0x0070, B:18:0x007d), top: B:32:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CMSSignedDataParser(org.bouncycastle.operator.DigestCalculatorProvider r6, org.bouncycastle.cms.CMSTypedStream r7, java.io.InputStream r8) throws org.bouncycastle.cms.CMSException {
        /*
            r5 = this;
            r5.<init>(r8)
            r5._signedContent = r7     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.cms.ContentInfoParser r1 = r5._contentInfo     // Catch: java.io.IOException -> L94
            r0 = 16
            org.bouncycastle.asn1.ASN1Encodable r0 = r1.getContent(r0)     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.cms.SignedDataParser r0 = org.bouncycastle.asn1.cms.SignedDataParser.getInstance(r0)     // Catch: java.io.IOException -> L94
            r5._signedData = r0     // Catch: java.io.IOException -> L94
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.io.IOException -> L94
            r0.<init>()     // Catch: java.io.IOException -> L94
            r5.digests = r0     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.cms.SignedDataParser r0 = r5._signedData     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.ASN1SetParser r4 = r0.getDigestAlgorithms()     // Catch: java.io.IOException -> L94
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.io.IOException -> L94
            r3.<init>()     // Catch: java.io.IOException -> L94
        L25:
            org.bouncycastle.asn1.ASN1Encodable r0 = r4.readObject()     // Catch: java.io.IOException -> L94
            if (r0 == 0) goto L42
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r0 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r0)     // Catch: java.io.IOException -> L94
            r3.add(r0)     // Catch: java.io.IOException -> L94
            org.bouncycastle.operator.DigestCalculator r2 = r6.get(r0)     // Catch: org.bouncycastle.operator.OperatorCreationException -> L25 java.io.IOException -> L94
            if (r2 == 0) goto L25
            java.util.Map r1 = r5.digests     // Catch: org.bouncycastle.operator.OperatorCreationException -> L25 java.io.IOException -> L94
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r0.getAlgorithm()     // Catch: org.bouncycastle.operator.OperatorCreationException -> L25 java.io.IOException -> L94
            r1.put(r0, r2)     // Catch: org.bouncycastle.operator.OperatorCreationException -> L25 java.io.IOException -> L94
            goto L25
        L42:
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r3)     // Catch: java.io.IOException -> L94
            r5.digestAlgorithms = r0     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.cms.SignedDataParser r0 = r5._signedData     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.cms.ContentInfoParser r4 = r0.getEncapContentInfo()     // Catch: java.io.IOException -> L94
            r0 = 4
            org.bouncycastle.asn1.ASN1Encodable r3 = r4.getContent(r0)     // Catch: java.io.IOException -> L94
            boolean r0 = r3 instanceof org.bouncycastle.asn1.ASN1OctetStringParser     // Catch: java.io.IOException -> L94
            if (r0 == 0) goto L6e
            org.bouncycastle.asn1.ASN1OctetStringParser r3 = (org.bouncycastle.asn1.ASN1OctetStringParser) r3     // Catch: java.io.IOException -> L94
            org.bouncycastle.cms.CMSTypedStream r2 = new org.bouncycastle.cms.CMSTypedStream     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = r4.getContentType()     // Catch: java.io.IOException -> L94
            java.io.InputStream r0 = r3.getOctetStream()     // Catch: java.io.IOException -> L94
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L94
            org.bouncycastle.cms.CMSTypedStream r0 = r5._signedContent     // Catch: java.io.IOException -> L94
            if (r0 == 0) goto L81
            r2.drain()     // Catch: java.io.IOException -> L94
            goto L83
        L6e:
            if (r3 == 0) goto L83
            org.bouncycastle.cms.PKCS7TypedStream r2 = new org.bouncycastle.cms.PKCS7TypedStream     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r4.getContentType()     // Catch: java.io.IOException -> L94
            r2.<init>(r0, r3)     // Catch: java.io.IOException -> L94
            org.bouncycastle.cms.CMSTypedStream r0 = r5._signedContent     // Catch: java.io.IOException -> L94
            if (r0 == 0) goto L81
            r2.drain()     // Catch: java.io.IOException -> L94
            goto L83
        L81:
            r5._signedContent = r2     // Catch: java.io.IOException -> L94
        L83:
            if (r7 != 0) goto L86
            goto L8d
        L86:
            org.bouncycastle.cms.CMSTypedStream r0 = r5._signedContent     // Catch: java.io.IOException -> L94
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r0.getContentType()     // Catch: java.io.IOException -> L94
            goto L91
        L8d:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r4.getContentType()     // Catch: java.io.IOException -> L94
        L91:
            r5._signedContentType = r0     // Catch: java.io.IOException -> L94
            return
        L94:
            r3 = move-exception
            org.bouncycastle.cms.CMSException r2 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "io exception: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.CMSSignedDataParser.<init>(org.bouncycastle.operator.DigestCalculatorProvider, org.bouncycastle.cms.CMSTypedStream, java.io.InputStream):void");
    }

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider, CMSTypedStream cMSTypedStream, byte[] bArr) {
        this(digestCalculatorProvider, cMSTypedStream, new ByteArrayInputStream(bArr));
    }

    public CMSSignedDataParser(DigestCalculatorProvider digestCalculatorProvider, byte[] bArr) {
        this(digestCalculatorProvider, new ByteArrayInputStream(bArr));
    }

    public static ASN1Set getASN1Set(ASN1SetParser aSN1SetParser) {
        if (aSN1SetParser == null) {
            return null;
        }
        return ASN1Set.getInstance(aSN1SetParser.toASN1Primitive());
    }

    public static void pipeEncapsulatedOctetString(ContentInfoParser contentInfoParser, OutputStream outputStream) throws IOException {
        ASN1OctetStringParser aSN1OctetStringParser = (ASN1OctetStringParser) contentInfoParser.getContent(4);
        if (aSN1OctetStringParser != null) {
            pipeOctetString(aSN1OctetStringParser, outputStream);
        }
    }

    public static void pipeOctetString(ASN1OctetStringParser aSN1OctetStringParser, OutputStream outputStream) throws IOException {
        OutputStream outputStreamCreateBEROctetOutputStream = CMSUtils.createBEROctetOutputStream(outputStream, 0, true, 0);
        Streams.pipeAll(aSN1OctetStringParser.getOctetStream(), outputStreamCreateBEROctetOutputStream);
        outputStreamCreateBEROctetOutputStream.close();
    }

    private void populateCertCrlSets() throws CMSException {
        if (this._isCertCrlParsed) {
            return;
        }
        this._isCertCrlParsed = true;
        try {
            this._certSet = getASN1Set(this._signedData.getCertificates());
            this._crlSet = getASN1Set(this._signedData.getCrls());
        } catch (IOException e) {
            throw new CMSException("problem parsing cert/crl sets", e);
        }
    }

    public static OutputStream replaceCertificatesAndCRLs(InputStream inputStream, Store store, Store store2, Store store3, OutputStream outputStream) throws IOException {
        SignedDataParser signedDataParser = SignedDataParser.getInstance(new ContentInfoParser((ASN1SequenceParser) new ASN1StreamParser(inputStream).readObject()).getContent(16));
        BERSequenceGenerator bERSequenceGenerator = new BERSequenceGenerator(outputStream);
        bERSequenceGenerator.addObject(CMSObjectIdentifiers.signedData);
        BERSequenceGenerator bERSequenceGenerator2 = new BERSequenceGenerator(bERSequenceGenerator.getRawOutputStream(), 0, true);
        bERSequenceGenerator2.addObject(signedDataParser.getVersion());
        bERSequenceGenerator2.getRawOutputStream().write(signedDataParser.getDigestAlgorithms().toASN1Primitive().getEncoded());
        ContentInfoParser encapContentInfo = signedDataParser.getEncapContentInfo();
        BERSequenceGenerator bERSequenceGenerator3 = new BERSequenceGenerator(bERSequenceGenerator2.getRawOutputStream());
        bERSequenceGenerator3.addObject(encapContentInfo.getContentType());
        pipeEncapsulatedOctetString(encapContentInfo, bERSequenceGenerator3.getRawOutputStream());
        bERSequenceGenerator3.close();
        getASN1Set(signedDataParser.getCertificates());
        getASN1Set(signedDataParser.getCrls());
        if (store != null || store3 != null) {
            ArrayList arrayList = new ArrayList();
            if (store != null) {
                arrayList.addAll(CMSUtils.getCertificatesFromStore(store));
            }
            if (store3 != null) {
                arrayList.addAll(CMSUtils.getAttributeCertificatesFromStore(store3));
            }
            ASN1Set aSN1SetCreateBerSetFromList = CMSUtils.createBerSetFromList(arrayList);
            if (aSN1SetCreateBerSetFromList.size() > 0) {
                bERSequenceGenerator2.getRawOutputStream().write(new DERTaggedObject(false, 0, aSN1SetCreateBerSetFromList).getEncoded());
            }
        }
        if (store2 != null) {
            ASN1Set aSN1SetCreateBerSetFromList2 = CMSUtils.createBerSetFromList(CMSUtils.getCRLsFromStore(store2));
            if (aSN1SetCreateBerSetFromList2.size() > 0) {
                bERSequenceGenerator2.getRawOutputStream().write(new DERTaggedObject(false, 1, aSN1SetCreateBerSetFromList2).getEncoded());
            }
        }
        bERSequenceGenerator2.getRawOutputStream().write(signedDataParser.getSignerInfos().toASN1Primitive().getEncoded());
        bERSequenceGenerator2.close();
        bERSequenceGenerator.close();
        return outputStream;
    }

    public static OutputStream replaceSigners(InputStream inputStream, SignerInformationStore signerInformationStore, OutputStream outputStream) throws IOException {
        SignedDataParser signedDataParser = SignedDataParser.getInstance(new ContentInfoParser((ASN1SequenceParser) new ASN1StreamParser(inputStream).readObject()).getContent(16));
        BERSequenceGenerator bERSequenceGenerator = new BERSequenceGenerator(outputStream);
        bERSequenceGenerator.addObject(CMSObjectIdentifiers.signedData);
        BERSequenceGenerator bERSequenceGenerator2 = new BERSequenceGenerator(bERSequenceGenerator.getRawOutputStream(), 0, true);
        bERSequenceGenerator2.addObject(signedDataParser.getVersion());
        signedDataParser.getDigestAlgorithms().toASN1Primitive();
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        Iterator<SignerInformation> it = signerInformationStore.getSigners().iterator();
        while (it.hasNext()) {
            aSN1EncodableVector.add(CMSSignedHelper.INSTANCE.fixAlgID(it.next().getDigestAlgorithmID()));
        }
        bERSequenceGenerator2.getRawOutputStream().write(new DERSet(aSN1EncodableVector).getEncoded());
        ContentInfoParser encapContentInfo = signedDataParser.getEncapContentInfo();
        BERSequenceGenerator bERSequenceGenerator3 = new BERSequenceGenerator(bERSequenceGenerator2.getRawOutputStream());
        bERSequenceGenerator3.addObject(encapContentInfo.getContentType());
        pipeEncapsulatedOctetString(encapContentInfo, bERSequenceGenerator3.getRawOutputStream());
        bERSequenceGenerator3.close();
        writeSetToGeneratorTagged(bERSequenceGenerator2, signedDataParser.getCertificates(), 0);
        writeSetToGeneratorTagged(bERSequenceGenerator2, signedDataParser.getCrls(), 1);
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
        Iterator<SignerInformation> it2 = signerInformationStore.getSigners().iterator();
        while (it2.hasNext()) {
            aSN1EncodableVector2.add(it2.next().toASN1Structure());
        }
        bERSequenceGenerator2.getRawOutputStream().write(new DERSet(aSN1EncodableVector2).getEncoded());
        bERSequenceGenerator2.close();
        bERSequenceGenerator.close();
        return outputStream;
    }

    public static void writeSetToGeneratorTagged(ASN1Generator aSN1Generator, ASN1SetParser aSN1SetParser, int i) throws IOException {
        ASN1Set aSN1Set = getASN1Set(aSN1SetParser);
        if (aSN1Set != null) {
            boolean z = aSN1SetParser instanceof BERSetParser;
            OutputStream rawOutputStream = aSN1Generator.getRawOutputStream();
            if (z) {
                rawOutputStream.write(new BERTaggedObject(false, i, aSN1Set).getEncoded());
            } else {
                rawOutputStream.write(new DERTaggedObject(false, i, aSN1Set).getEncoded());
            }
        }
    }

    public Store getAttributeCertificates() throws CMSException {
        populateCertCrlSets();
        return HELPER.getAttributeCertificates(this._certSet);
    }

    public Store getCRLs() throws CMSException {
        populateCertCrlSets();
        return HELPER.getCRLs(this._crlSet);
    }

    public Store getCertificates() throws CMSException {
        populateCertCrlSets();
        return HELPER.getCertificates(this._certSet);
    }

    public Set<AlgorithmIdentifier> getDigestAlgorithmIDs() {
        return this.digestAlgorithms;
    }

    public Store getOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier) throws CMSException {
        populateCertCrlSets();
        return HELPER.getOtherRevocationInfo(aSN1ObjectIdentifier, this._crlSet);
    }

    public CMSTypedStream getSignedContent() {
        if (this._signedContent == null) {
            return null;
        }
        return new CMSTypedStream(this._signedContent.getContentType(), CMSUtils.attachDigestsToInputStream(this.digests.values(), this._signedContent.getContentStream()));
    }

    public String getSignedContentTypeOID() {
        return this._signedContentType.getId();
    }

    public SignerInformationStore getSignerInfos() throws CMSException {
        if (this._signerInfoStore == null) {
            populateCertCrlSets();
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            for (Object obj : this.digests.keySet()) {
                map.put(obj, ((DigestCalculator) this.digests.get(obj)).getDigest());
            }
            try {
                ASN1SetParser signerInfos = this._signedData.getSignerInfos();
                while (true) {
                    ASN1Encodable object = signerInfos.readObject();
                    if (object == null) {
                        break;
                    }
                    SignerInfo signerInfo = SignerInfo.getInstance(object.toASN1Primitive());
                    arrayList.add(new SignerInformation(signerInfo, this._signedContentType, null, (byte[]) map.get(signerInfo.getDigestAlgorithm().getAlgorithm())));
                }
                this._signerInfoStore = new SignerInformationStore(arrayList);
            } catch (IOException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("io exception: ");
                sb.append(e.getMessage());
                throw new CMSException(StringBuilderCache.release(sb), e);
            }
        }
        return this._signerInfoStore;
    }

    public int getVersion() {
        return this._signedData.getVersion().intValueExact();
    }
}
