package com.googlecode.mp4parser.boxes.cenc;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes41.dex */
public class CencDecryptingSampleList extends AbstractList<Sample> {
    public String encryptionAlgo;
    public RangeStartMap<Integer, SecretKey> keys;
    public List<Sample> parent;
    public List<CencSampleAuxiliaryDataFormat> sencInfo;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.parent.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (this.keys.get(Integer.valueOf(i)) != null) {
            Sample sample = this.parent.get(i);
            ByteBuffer byteBufferAsByteBuffer = sample.asByteBuffer();
            byteBufferAsByteBuffer.rewind();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferAsByteBuffer.limit());
            CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = this.sencInfo.get(i);
            Cipher cipher = getCipher(this.keys.get(Integer.valueOf(i)), cencSampleAuxiliaryDataFormat.iv);
            try {
                CencSampleAuxiliaryDataFormat.Pair[] pairArr = cencSampleAuxiliaryDataFormat.pairs;
                if (pairArr != null && pairArr.length > 0) {
                    for (CencSampleAuxiliaryDataFormat.Pair pair : pairArr) {
                        int iClear = pair.clear();
                        int iL2i = CastUtils.l2i(pair.encrypted());
                        byte[] bArr = new byte[iClear];
                        byteBufferAsByteBuffer.get(bArr);
                        byteBufferAllocate.put(bArr);
                        if (iL2i > 0) {
                            byte[] bArr2 = new byte[iL2i];
                            byteBufferAsByteBuffer.get(bArr2);
                            byteBufferAllocate.put(cipher.update(bArr2));
                        }
                    }
                    if (byteBufferAsByteBuffer.remaining() > 0) {
                        System.err.println("Decrypted sample but still data remaining: " + sample.getSize());
                    }
                    byteBufferAllocate.put(cipher.doFinal());
                } else {
                    int iLimit = byteBufferAsByteBuffer.limit();
                    byte[] bArr3 = new byte[iLimit];
                    byteBufferAsByteBuffer.get(bArr3);
                    if ("cbc1".equals(this.encryptionAlgo)) {
                        int i2 = (iLimit / 16) * 16;
                        byteBufferAllocate.put(cipher.doFinal(bArr3, 0, i2));
                        byteBufferAllocate.put(bArr3, i2, iLimit - i2);
                    } else if ("cenc".equals(this.encryptionAlgo)) {
                        byteBufferAllocate.put(cipher.doFinal(bArr3));
                    }
                }
                byteBufferAsByteBuffer.rewind();
                byteBufferAllocate.rewind();
                return new SampleImpl(byteBufferAllocate);
            } catch (BadPaddingException e) {
                throw new RuntimeException(e);
            } catch (IllegalBlockSizeException e2) {
                throw new RuntimeException(e2);
            }
        }
        return this.parent.get(i);
    }

    public Cipher getCipher(SecretKey secretKey, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        try {
            if ("cenc".equals(this.encryptionAlgo)) {
                Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                cipher.init(2, secretKey, new IvParameterSpec(bArr2));
                return cipher;
            }
            if ("cbc1".equals(this.encryptionAlgo)) {
                Cipher cipher2 = Cipher.getInstance("AES/CBC/NoPadding");
                cipher2.init(2, secretKey, new IvParameterSpec(bArr2));
                return cipher2;
            }
            throw new RuntimeException("Only cenc & cbc1 is supported as encryptionAlgo");
        } catch (InvalidAlgorithmParameterException e) {
            throw new RuntimeException(e);
        } catch (InvalidKeyException e2) {
            throw new RuntimeException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchPaddingException e4) {
            throw new RuntimeException(e4);
        }
    }

    public CencDecryptingSampleList(SecretKey secretKey, List<Sample> list, List<CencSampleAuxiliaryDataFormat> list2) {
        this(new RangeStartMap(0, secretKey), list, list2, "cenc");
    }

    public CencDecryptingSampleList(RangeStartMap<Integer, SecretKey> rangeStartMap, List<Sample> list, List<CencSampleAuxiliaryDataFormat> list2, String str) {
        new RangeStartMap();
        this.sencInfo = list2;
        this.keys = rangeStartMap;
        this.parent = list;
        this.encryptionAlgo = str;
    }
}
