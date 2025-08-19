package com.bytedance.codecx.video;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes48.dex */
public enum CodecXPixelFormat {
    kUnknown(0),
    kArgb(1),
    kBgra(2),
    kRgba(3),
    kRgb24(4),
    kI420(5),
    kNv12(6),
    kNv21(7),
    kRgb(8),
    kNative(9),
    kIYUV(10),
    kYUY2(11),
    kYV12(12),
    kUYVY(13),
    kRGB565(14),
    kMJPEG(15),
    kTexture2D(16),
    kTextureOES(17);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[ordinal()]) {
            case 1:
                return "kArgb";
            case 2:
                return "kBgra";
            case 3:
                return "kRgba";
            case 4:
                return "kI420";
            case 5:
                return "kNv12";
            case 6:
                return "kNv21";
            case 7:
                return "kRgb";
            case 8:
                return "kNative";
            case 9:
                return "kIYUV";
            case 10:
                return "kYUY2";
            case 11:
                return "kYV12";
            case 12:
                return "kUYVY";
            case 13:
                return "kRGB565";
            case 14:
                return "kMJPEG";
            case 15:
                return "kTexture2D";
            case 16:
                return "kTextureOES";
            default:
                return "kUnknown";
        }
    }

    /* renamed from: com.bytedance.codecx.video.CodecXPixelFormat$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat;

        static {
            int[] iArr = new int[CodecXPixelFormat.values().length];
            $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat = iArr;
            try {
                iArr[CodecXPixelFormat.kArgb.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kBgra.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kRgba.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kI420.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kNv12.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kNv21.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kRgb.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kNative.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kIYUV.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kYUY2.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kYV12.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kUYVY.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kRGB565.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
                CatcherTrace.reportThrowable(e13, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kMJPEG.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
                CatcherTrace.reportThrowable(e14, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kTexture2D.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
                CatcherTrace.reportThrowable(e15, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kTextureOES.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
                CatcherTrace.reportThrowable(e16, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXPixelFormat[CodecXPixelFormat.kUnknown.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
                CatcherTrace.reportThrowable(e17, "c.b.codecx.vi.CodecXPixelFormat$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static CodecXPixelFormat fromId(int i) {
        if (i != 3553) {
            if (i != 36197) {
                switch (i) {
                    case 0:
                        return kUnknown;
                    case 1:
                        return kArgb;
                    case 2:
                        return kBgra;
                    case 3:
                        return kRgba;
                    case 4:
                        return kRgb24;
                    case 5:
                        return kI420;
                    case 6:
                        return kNv12;
                    case 7:
                        return kNv21;
                    case 8:
                        return kRgb;
                    case 9:
                        return kNative;
                    case 10:
                        return kIYUV;
                    case 11:
                        return kYUY2;
                    case 12:
                        return kYV12;
                    case 13:
                        return kUYVY;
                    case 14:
                        return kRGB565;
                    case 15:
                        return kMJPEG;
                    case 16:
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        break;
                    default:
                        return kUnknown;
                }
            }
            return kTextureOES;
        }
        return kTexture2D;
    }

    CodecXPixelFormat(int i) {
        this.value = i;
    }
}
