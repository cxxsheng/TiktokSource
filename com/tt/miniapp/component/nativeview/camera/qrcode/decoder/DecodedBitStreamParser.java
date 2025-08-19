package com.tt.miniapp.component.nativeview.camera.qrcode.decoder;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapp.component.nativeview.camera.qrcode.BitSource;
import com.tt.miniapp.component.nativeview.camera.qrcode.CharacterSetECI;
import com.tt.miniapp.component.nativeview.camera.qrcode.DecodeHintType;
import com.tt.miniapp.component.nativeview.camera.qrcode.DecoderResult;
import com.tt.miniapp.component.nativeview.camera.qrcode.FormatException;
import com.tt.miniapp.component.nativeview.camera.qrcode.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes30.dex */
public final class DecodedBitStreamParser {
    public static final char[] ALPHANUMERIC_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: com.tt.miniapp.component.nativeview.camera.qrcode.decoder.DecodedBitStreamParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.tt.m.com3.na.cam1.qr.dec.DecodedBitStreamParser$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static char toAlphaNumericChar(int i) throws FormatException {
        char[] cArr = ALPHANUMERIC_CHARS;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }

    public static int parseECIValue(BitSource bitSource) throws FormatException {
        int bits = bitSource.readBits(8);
        if ((bits & 128) == 0) {
            return bits & NitaOptAB.OPEN_ALL;
        }
        if ((bits & 192) == 128) {
            return bitSource.readBits(8) | ((bits & 63) << 8);
        }
        if ((bits & 224) == 192) {
            return bitSource.readBits(16) | ((bits & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }

    public static void decodeHanziSegment(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        int i2;
        if (i * 13 <= bitSource.available()) {
            byte[] bArr = new byte[i * 2];
            int i3 = 0;
            while (i > 0) {
                int bits = bitSource.readBits(13);
                int i4 = (bits % 96) | ((bits / 96) << 8);
                if (i4 < 959) {
                    i2 = 41377;
                } else {
                    i2 = 42657;
                }
                int i5 = i4 + i2;
                bArr[i3] = (byte) ((i5 >> 8) & 255);
                bArr[i3 + 1] = (byte) (i5 & 255);
                i3 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.dec5", "dechan10seg", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void decodeKanjiSegment(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        int i2;
        if (i * 13 <= bitSource.available()) {
            byte[] bArr = new byte[i * 2];
            int i3 = 0;
            while (i > 0) {
                int bits = bitSource.readBits(13);
                int i4 = (bits % 192) | ((bits / 192) << 8);
                if (i4 < 7936) {
                    i2 = 33088;
                } else {
                    i2 = 49472;
                }
                int i5 = i4 + i2;
                bArr[i3] = (byte) (i5 >> 8);
                bArr[i3 + 1] = (byte) i5;
                i3 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "SJIS"));
                return;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.dec5", "deckanseg", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void decodeNumericSegment(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (bitSource.available() >= 10) {
                int bits = bitSource.readBits(10);
                if (bits < 1000) {
                    sb.append(toAlphaNumericChar(bits / 100));
                    sb.append(toAlphaNumericChar((bits / 10) % 10));
                    sb.append(toAlphaNumericChar(bits % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (bitSource.available() >= 7) {
                int bits2 = bitSource.readBits(7);
                if (bits2 < 100) {
                    sb.append(toAlphaNumericChar(bits2 / 10));
                    sb.append(toAlphaNumericChar(bits2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
        if (i != 1) {
            return;
        }
        if (bitSource.available() >= 4) {
            int bits3 = bitSource.readBits(4);
            if (bits3 < 10) {
                sb.append(toAlphaNumericChar(bits3));
                return;
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void decodeAlphanumericSegment(com.tt.miniapp.component.nativeview.camera.qrcode.BitSource r5, java.lang.StringBuilder r6, int r7, boolean r8) throws com.tt.miniapp.component.nativeview.camera.qrcode.FormatException {
        /*
            int r4 = r6.length()
        L4:
            r3 = 1
            if (r7 <= r3) goto L2d
            int r1 = r5.available()
            r0 = 11
            if (r1 < r0) goto L28
            int r1 = r5.readBits(r0)
            int r0 = r1 / 45
            char r0 = toAlphaNumericChar(r0)
            r6.append(r0)
            int r0 = r1 % 45
            char r0 = toAlphaNumericChar(r0)
            r6.append(r0)
            int r7 = r7 + (-2)
            goto L4
        L28:
            com.tt.miniapp.component.nativeview.camera.qrcode.FormatException r0 = com.tt.miniapp.component.nativeview.camera.qrcode.FormatException.getFormatInstance()
            throw r0
        L2d:
            if (r7 != r3) goto L41
            int r1 = r5.available()
            r0 = 6
            if (r1 < r0) goto L6d
            int r0 = r5.readBits(r0)
            char r0 = toAlphaNumericChar(r0)
            r6.append(r0)
        L41:
            if (r8 == 0) goto L6c
        L43:
            int r0 = r6.length()
            if (r4 >= r0) goto L6c
            char r0 = r6.charAt(r4)
            r2 = 37
            if (r0 != r2) goto L63
            int r0 = r6.length()
            int r0 = r0 - r3
            if (r4 >= r0) goto L66
            int r1 = r4 + 1
            char r0 = r6.charAt(r1)
            if (r0 != r2) goto L66
            r6.deleteCharAt(r1)
        L63:
            int r4 = r4 + 1
            goto L43
        L66:
            r0 = 29
            r6.setCharAt(r4, r0)
            goto L63
        L6c:
            return
        L6d:
            com.tt.miniapp.component.nativeview.camera.qrcode.FormatException r0 = com.tt.miniapp.component.nativeview.camera.qrcode.FormatException.getFormatInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.qrcode.decoder.DecodedBitStreamParser.decodeAlphanumericSegment(com.tt.miniapp.component.nativeview.camera.qrcode.BitSource, java.lang.StringBuilder, int, boolean):void");
    }

    public static DecoderResult decode(byte[] bArr, Version version, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode modeForBits;
        BitSource bitSource = new BitSource(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i = 1;
        ArrayList arrayList = new ArrayList(1);
        String string = null;
        int bits = -1;
        int bits2 = -1;
        boolean z = false;
        CharacterSetECI characterSetECIByValue = null;
        while (true) {
            try {
                if (bitSource.available() < 4) {
                    modeForBits = Mode.TERMINATOR;
                } else {
                    modeForBits = Mode.forBits(bitSource.readBits(4));
                }
                int[] iArr = AnonymousClass1.$SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode;
                switch (iArr[modeForBits.ordinal()]) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                        z = true;
                        break;
                    case 8:
                        if (bitSource.available() >= 16) {
                            bits = bitSource.readBits(8);
                            bits2 = bitSource.readBits(8);
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 9:
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(parseECIValue(bitSource));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 10:
                        int bits3 = bitSource.readBits(4);
                        int bits4 = bitSource.readBits(modeForBits.getCharacterCountBits(version));
                        if (bits3 == i) {
                            decodeHanziSegment(bitSource, sb, bits4);
                            break;
                        }
                        break;
                    default:
                        int bits5 = bitSource.readBits(modeForBits.getCharacterCountBits(version));
                        int i2 = iArr[modeForBits.ordinal()];
                        if (i2 != i) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 == 4) {
                                        decodeKanjiSegment(bitSource, sb, bits5);
                                        break;
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                } else {
                                    decodeByteSegment(bitSource, sb, bits5, characterSetECIByValue, arrayList, map);
                                    break;
                                }
                            } else {
                                decodeAlphanumericSegment(bitSource, sb, bits5, z);
                                break;
                            }
                        } else {
                            decodeNumericSegment(bitSource, sb, bits5);
                            break;
                        }
                }
                if (modeForBits != Mode.TERMINATOR) {
                    i = 1;
                } else {
                    String string2 = sb.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (errorCorrectionLevel != null) {
                        string = errorCorrectionLevel.toString();
                    }
                    return new DecoderResult(bArr, string2, arrayList, string, bits, bits2);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.dec5", "dec", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw FormatException.getFormatInstance();
            }
        }
    }

    public static void decodeByteSegment(BitSource bitSource, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        String strName;
        if (i * 8 <= bitSource.available()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) bitSource.readBits(8);
            }
            if (characterSetECI == null) {
                strName = StringUtils.guessEncoding(bArr, map);
            } else {
                strName = characterSetECI.name();
            }
            try {
                sb.append(new String(bArr, strName));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.dec5", "decbytseg", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }
}
