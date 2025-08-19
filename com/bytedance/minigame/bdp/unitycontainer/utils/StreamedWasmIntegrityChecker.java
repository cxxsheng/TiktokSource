package com.bytedance.minigame.bdp.unitycontainer.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes50.dex */
public class StreamedWasmIntegrityChecker {
    public int LEB128Number;
    public int LEB128Shift;
    public int lastStateReadedBytes;
    public int sectionSize;
    public final int versionCodeLength = 4;
    public final byte[] magicNumber = {0, 97, 115, 109};
    public WasmCheckState lastState = WasmCheckState.UNINIT;

    public enum WasmCheckState {
        ERROR,
        UNINIT,
        MAGIC_NUMBER,
        MAGIC_NUMBER_DONE,
        VERSION_CODE,
        SECTION_START,
        SECTION_ID_DONE,
        SECTION_LENGTH,
        SECTION_LENGTH_DONE,
        SECTION_CONTENT
    }

    public boolean isSectionComplete() {
        if (this.lastState == WasmCheckState.SECTION_START) {
            return true;
        }
        return false;
    }

    public void reset() {
        this.lastState = WasmCheckState.UNINIT;
        this.lastStateReadedBytes = 0;
        this.LEB128Shift = 0;
        this.LEB128Number = 0;
        this.sectionSize = 0;
    }

    public StreamedWasmIntegrityChecker() {
        reset();
    }

    /* renamed from: com.bytedance.minigame.bdp.unitycontainer.utils.StreamedWasmIntegrityChecker$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState;

        static {
            int[] iArr = new int[WasmCheckState.values().length];
            $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState = iArr;
            try {
                iArr[WasmCheckState.UNINIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.MAGIC_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.MAGIC_NUMBER_DONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.VERSION_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.SECTION_START.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.SECTION_ID_DONE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.SECTION_LENGTH.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.SECTION_LENGTH_DONE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[WasmCheckState.SECTION_CONTENT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.b.mi.bd.uni8.ut.StreamedWasmIntegrityChecker$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private WasmCheckState parseLEB128(byte b) {
        int i = this.LEB128Number;
        int i2 = this.LEB128Shift;
        this.LEB128Number = i | ((b & Byte.MAX_VALUE) << i2);
        this.LEB128Shift = i2 + 7;
        if ((b & 128) == 0) {
            return WasmCheckState.SECTION_LENGTH_DONE;
        }
        return WasmCheckState.SECTION_LENGTH;
    }

    public void parse(byte[] bArr, int i, int i2) {
        while (i < i2) {
            byte b = bArr[i];
            switch (AnonymousClass1.$SwitchMap$com$bytedance$minigame$bdp$unitycontainer$utils$StreamedWasmIntegrityChecker$WasmCheckState[this.lastState.ordinal()]) {
                case 1:
                    byte[] bArr2 = this.magicNumber;
                    int i3 = this.lastStateReadedBytes;
                    if (b == bArr2[i3]) {
                        this.lastStateReadedBytes = i3 + 1;
                        this.lastState = WasmCheckState.MAGIC_NUMBER;
                        break;
                    } else {
                        this.lastState = WasmCheckState.ERROR;
                        break;
                    }
                case 2:
                    int i4 = this.lastStateReadedBytes;
                    byte[] bArr3 = this.magicNumber;
                    if (i4 <= bArr3.length && b == bArr3[i4]) {
                        int i5 = i4 + 1;
                        this.lastStateReadedBytes = i5;
                        if (i5 == bArr3.length) {
                            this.lastStateReadedBytes = 0;
                            this.lastState = WasmCheckState.MAGIC_NUMBER_DONE;
                            break;
                        }
                    } else {
                        this.lastState = WasmCheckState.ERROR;
                        break;
                    }
                    break;
                case 3:
                    this.lastState = WasmCheckState.VERSION_CODE;
                    this.lastStateReadedBytes = 1;
                    break;
                case 4:
                    int i6 = this.lastStateReadedBytes;
                    if (i6 > 4) {
                        this.lastState = WasmCheckState.ERROR;
                        break;
                    } else {
                        int i7 = i6 + 1;
                        this.lastStateReadedBytes = i7;
                        if (i7 == 4) {
                            this.lastState = WasmCheckState.SECTION_START;
                            this.lastStateReadedBytes = 0;
                            break;
                        }
                    }
                    break;
                case 5:
                    this.lastState = WasmCheckState.SECTION_ID_DONE;
                    break;
                case 6:
                    this.LEB128Shift = 0;
                    this.LEB128Number = 0;
                    this.lastState = parseLEB128(b);
                    break;
                case 7:
                    this.lastState = parseLEB128(b);
                    break;
                case 8:
                    int i8 = this.LEB128Number;
                    this.sectionSize = i8;
                    if (i8 == 0) {
                        this.lastState = WasmCheckState.SECTION_START;
                        break;
                    } else {
                        this.lastStateReadedBytes = 1;
                        this.lastState = WasmCheckState.SECTION_CONTENT;
                        break;
                    }
                case 9:
                    int iMin = Math.min(i2 - i, this.sectionSize - this.lastStateReadedBytes);
                    int i9 = this.lastStateReadedBytes + iMin;
                    this.lastStateReadedBytes = i9;
                    i += iMin - 1;
                    if (i9 == this.sectionSize) {
                        this.lastState = WasmCheckState.SECTION_START;
                        break;
                    }
                    break;
            }
            if (this.lastState == WasmCheckState.ERROR) {
                return;
            } else {
                i++;
            }
        }
    }
}
