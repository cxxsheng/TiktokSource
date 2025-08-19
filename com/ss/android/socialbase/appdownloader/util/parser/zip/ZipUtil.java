package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.util.parser.zip.UnsupportedZipFeatureException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.zip.CRC32;

/* loaded from: classes49.dex */
public abstract class ZipUtil {
    public static final byte[] DOS_TIME_MIN = ZipLong.getBytes(8448);

    public static long adjustToLong(int i) {
        return i < 0 ? i + 4294967296L : i;
    }

    public static boolean canHandleEntryData(ZipEntry zipEntry) {
        if (supportsEncryptionOf(zipEntry) && supportsMethodOf(zipEntry)) {
            return true;
        }
        return false;
    }

    public static byte[] copy(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        return null;
    }

    public static Date fromDosTime(ZipLong zipLong) {
        return new Date(dosToJavaTime(zipLong.getValue()));
    }

    public static boolean supportsEncryptionOf(ZipEntry zipEntry) {
        return !zipEntry.getGeneralPurposeBit().usesEncryption();
    }

    public static ZipLong toDosTime(Date date) {
        return new ZipLong(toDosTime(date.getTime()));
    }

    public static void checkRequestedFeatures(ZipEntry zipEntry) throws UnsupportedZipFeatureException {
        if (supportsEncryptionOf(zipEntry)) {
            if (supportsMethodOf(zipEntry)) {
                return;
            } else {
                throw new UnsupportedZipFeatureException(UnsupportedZipFeatureException.Feature.METHOD, zipEntry);
            }
        }
        throw new UnsupportedZipFeatureException(UnsupportedZipFeatureException.Feature.ENCRYPTION, zipEntry);
    }

    public static boolean supportsMethodOf(ZipEntry zipEntry) {
        if (zipEntry.getMethod() != 0 && zipEntry.getMethod() != 8) {
            return false;
        }
        return true;
    }

    public static byte[] toDosTime(long j) {
        byte[] bArr = new byte[4];
        toDosTime(j, bArr, 0);
        return bArr;
    }

    public static long dosToJavaTime(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static String getUnicodeStringIfOriginalMatches(AbstractUnicodeExtraField abstractUnicodeExtraField, byte[] bArr) {
        if (abstractUnicodeExtraField != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            if (crc32.getValue() == abstractUnicodeExtraField.getNameCRC32()) {
                try {
                    return ZipEncodingHelper.UTF8_ZIP_ENCODING.decode(abstractUnicodeExtraField.getUnicodeName());
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.zip6", "guni7strifori1mat2", "java/io/IOException", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    public static void toDosTime(long j, byte[] bArr, int i) {
        toDosTime(Calendar.getInstance(), j, bArr, i);
    }

    public static void setNameAndCommentFromExtraFields(ZipEntry zipEntry, byte[] bArr, byte[] bArr2) {
        String unicodeStringIfOriginalMatches;
        AbstractUnicodeExtraField abstractUnicodeExtraField = (AbstractUnicodeExtraField) zipEntry.getExtraField(UnicodePathExtraField.UPATH_ID);
        String name = zipEntry.getName();
        String unicodeStringIfOriginalMatches2 = getUnicodeStringIfOriginalMatches(abstractUnicodeExtraField, bArr);
        if (unicodeStringIfOriginalMatches2 != null && !name.equals(unicodeStringIfOriginalMatches2)) {
            zipEntry.setName(unicodeStringIfOriginalMatches2);
        }
        if (bArr2 != null && bArr2.length > 0 && (unicodeStringIfOriginalMatches = getUnicodeStringIfOriginalMatches((AbstractUnicodeExtraField) zipEntry.getExtraField(UnicodeCommentExtraField.UCOM_ID), bArr2)) != null) {
            zipEntry.setComment(unicodeStringIfOriginalMatches);
        }
    }

    public static void toDosTime(Calendar calendar, long j, byte[] bArr, int i) {
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < 1980) {
            byte[] bArr2 = DOS_TIME_MIN;
            System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
        } else {
            ZipLong.putLong((calendar.get(13) >> 1) | ((r3 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5), bArr, i);
        }
    }
}
