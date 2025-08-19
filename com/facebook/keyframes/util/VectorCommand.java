package com.facebook.keyframes.util;

import X.C1ERG;
import X.C1ISR;
import com.facebook.keyframes.util.VectorCommand;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;

/* loaded from: classes49.dex */
public abstract class VectorCommand {
    public final ArgFormat LIZ;
    public final float[] LIZIZ;
    public float[] LIZJ;

    public enum ArgFormat {
        RELATIVE,
        ABSOLUTE
    }

    public abstract void LIZ(C1ERG c1erg);

    public abstract void LIZIZ(C1ERG c1erg, ArgFormat argFormat, float[] fArr);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'm' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class SVGCommand {
        public static final /* synthetic */ SVGCommand[] $VALUES;
        public static final SVGCommand C;
        public static final SVGCommand L;
        public static final SVGCommand M;
        public static final SVGCommand Q;
        public static final SVGCommand c;
        public static final SVGCommand l;

        /* renamed from: m, reason: collision with root package name */
        public static final SVGCommand f8167m;
        public static final SVGCommand q;
        public final int argCount;
        public final ArgFormat argFormat;

        public static SVGCommand[] values() {
            return (SVGCommand[]) $VALUES.clone();
        }

        static {
            ArgFormat argFormat = ArgFormat.RELATIVE;
            SVGCommand sVGCommand = new SVGCommand("m", 0, argFormat, 2);
            f8167m = sVGCommand;
            ArgFormat argFormat2 = ArgFormat.ABSOLUTE;
            SVGCommand sVGCommand2 = new SVGCommand("M", 1, argFormat2, 2);
            M = sVGCommand2;
            SVGCommand sVGCommand3 = new SVGCommand("q", 2, argFormat, 4);
            q = sVGCommand3;
            SVGCommand sVGCommand4 = new SVGCommand("Q", 3, argFormat2, 4);
            Q = sVGCommand4;
            SVGCommand sVGCommand5 = new SVGCommand("c", 4, argFormat, 6);
            c = sVGCommand5;
            SVGCommand sVGCommand6 = new SVGCommand("C", 5, argFormat2, 6);
            C = sVGCommand6;
            SVGCommand sVGCommand7 = new SVGCommand("l", 6, argFormat, 2);
            l = sVGCommand7;
            SVGCommand sVGCommand8 = new SVGCommand("L", 7, argFormat2, 2);
            L = sVGCommand8;
            $VALUES = new SVGCommand[]{sVGCommand, sVGCommand2, sVGCommand3, sVGCommand4, sVGCommand5, sVGCommand6, sVGCommand7, sVGCommand8};
        }

        public static SVGCommand valueOf(String str) {
            return (SVGCommand) Enum.valueOf(SVGCommand.class, str);
        }

        public SVGCommand(String str, int i, ArgFormat argFormat, int i2) {
            this.argFormat = argFormat;
            this.argCount = i2;
        }
    }

    public final float[] LJ() {
        if (this.LIZJ == null) {
            this.LIZJ = new float[this.LIZIZ.length];
        }
        return this.LIZJ;
    }

    public static VectorCommand LIZLLL(String str) {
        SVGCommand sVGCommandValueOf = SVGCommand.valueOf(str.substring(0, 1));
        String[] strArrSplit = str.substring(1).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        int length = strArrSplit.length;
        final float[] fArr = new float[length];
        int length2 = strArrSplit.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            fArr[i2] = Float.parseFloat(strArrSplit[i]);
            i++;
            i2++;
        }
        switch (C1ISR.LIZ[sVGCommandValueOf.ordinal()]) {
            case 1:
            case 2:
                if (sVGCommandValueOf.argCount == length) {
                    final ArgFormat argFormat = sVGCommandValueOf.argFormat;
                    return new VectorCommand(argFormat, fArr) { // from class: X.1ISN
                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZ(C1ERG c1erg) {
                            LIZIZ(c1erg, this.LIZ, this.LIZIZ);
                        }

                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LJFF(VectorCommand vectorCommand, float f, C1ERG c1erg) {
                            if (vectorCommand instanceof C1ISN) {
                                super.LJFF(vectorCommand, f, c1erg);
                                return;
                            }
                            throw new IllegalArgumentException("MoveToCommand should only be interpolated with other instances of MoveToCommand");
                        }

                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZIZ(C1ERG c1erg, VectorCommand.ArgFormat argFormat2, float[] fArr2) {
                            int i3 = C1ISR.LIZIZ[argFormat2.ordinal()];
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    float f = fArr2[0];
                                    float f2 = fArr2[1];
                                    c1erg.LIZ.moveTo(f, f2);
                                    float[] fArr3 = c1erg.LIZIZ;
                                    fArr3[0] = f;
                                    fArr3[1] = f2;
                                    return;
                                }
                                throw new IllegalArgumentException(String.format(Locale.US, "No such argument format %s", argFormat2));
                            }
                            float f3 = fArr2[0];
                            float f4 = fArr2[1];
                            c1erg.LIZ.rMoveTo(f3, f4);
                            c1erg.LIZ(f3, f4);
                        }
                    };
                }
                throw new IllegalArgumentException(String.format(Locale.US, "VectorCommand MoveTo requires two arguments, but got %s", fArr.toString()));
            case 3:
            case 4:
                if (sVGCommandValueOf.argCount == length) {
                    final ArgFormat argFormat2 = sVGCommandValueOf.argFormat;
                    return new VectorCommand(argFormat2, fArr) { // from class: X.1ISQ
                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZ(C1ERG c1erg) {
                            LIZIZ(c1erg, this.LIZ, this.LIZIZ);
                        }

                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZIZ(C1ERG c1erg, VectorCommand.ArgFormat argFormat3, float[] fArr2) {
                            int i3 = C1ISR.LIZIZ[argFormat3.ordinal()];
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    float f = fArr2[0];
                                    float f2 = fArr2[1];
                                    float f3 = fArr2[2];
                                    float f4 = fArr2[3];
                                    c1erg.LIZ.quadTo(f, f2, f3, f4);
                                    float[] fArr3 = c1erg.LIZIZ;
                                    fArr3[0] = f3;
                                    fArr3[1] = f4;
                                    return;
                                }
                                throw new IllegalArgumentException(String.format(Locale.US, "No such argument format %s", argFormat3));
                            }
                            float f5 = fArr2[0];
                            float f6 = fArr2[1];
                            float f7 = fArr2[2];
                            float f8 = fArr2[3];
                            c1erg.LIZ.rQuadTo(f5, f6, f7, f8);
                            c1erg.LIZ(f7, f8);
                        }
                    };
                }
                throw new IllegalArgumentException(String.format(Locale.US, "VectorCommand QuadraticTo requires four arguments, but got %s", fArr.toString()));
            case 5:
            case 6:
                if (sVGCommandValueOf.argCount == length) {
                    final ArgFormat argFormat3 = sVGCommandValueOf.argFormat;
                    return new VectorCommand(argFormat3, fArr) { // from class: X.1ISO
                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZ(C1ERG c1erg) {
                            LIZIZ(c1erg, this.LIZ, this.LIZIZ);
                        }

                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZIZ(C1ERG c1erg, VectorCommand.ArgFormat argFormat4, float[] fArr2) {
                            int i3 = C1ISR.LIZIZ[argFormat4.ordinal()];
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    float f = fArr2[0];
                                    float f2 = fArr2[1];
                                    float f3 = fArr2[2];
                                    float f4 = fArr2[3];
                                    float f5 = fArr2[4];
                                    float f6 = fArr2[5];
                                    c1erg.LIZ.cubicTo(f, f2, f3, f4, f5, f6);
                                    float[] fArr3 = c1erg.LIZIZ;
                                    fArr3[0] = f5;
                                    fArr3[1] = f6;
                                    return;
                                }
                                throw new IllegalArgumentException(String.format(Locale.US, "No such argument format %s", argFormat4));
                            }
                            float f7 = fArr2[0];
                            float f8 = fArr2[1];
                            float f9 = fArr2[2];
                            float f10 = fArr2[3];
                            float f11 = fArr2[4];
                            float f12 = fArr2[5];
                            c1erg.LIZ.rCubicTo(f7, f8, f9, f10, f11, f12);
                            c1erg.LIZ(f11, f12);
                        }
                    };
                }
                throw new IllegalArgumentException(String.format(Locale.US, "VectorCommand CubicTo requires six arguments, but got %s", fArr.toString()));
            case 7:
            case 8:
                if (sVGCommandValueOf.argCount == length) {
                    final ArgFormat argFormat4 = sVGCommandValueOf.argFormat;
                    return new VectorCommand(argFormat4, fArr) { // from class: X.1ISP
                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZ(C1ERG c1erg) {
                            LIZIZ(c1erg, this.LIZ, this.LIZIZ);
                        }

                        @Override // com.facebook.keyframes.util.VectorCommand
                        public final void LIZIZ(C1ERG c1erg, VectorCommand.ArgFormat argFormat5, float[] fArr2) {
                            int i3 = C1ISR.LIZIZ[argFormat5.ordinal()];
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    float f = fArr2[0];
                                    float f2 = fArr2[1];
                                    c1erg.LIZ.lineTo(f, f2);
                                    float[] fArr3 = c1erg.LIZIZ;
                                    fArr3[0] = f;
                                    fArr3[1] = f2;
                                    return;
                                }
                                throw new IllegalArgumentException(String.format(Locale.US, "No such argument format %s", argFormat5));
                            }
                            float f3 = fArr2[0];
                            float f4 = fArr2[1];
                            c1erg.LIZ.rLineTo(f3, f4);
                            c1erg.LIZ(f3, f4);
                        }
                    };
                }
                throw new IllegalArgumentException(String.format(Locale.US, "VectorCommand LineTo requires two arguments, but got %s", fArr.toString()));
            default:
                throw new IllegalArgumentException(String.format(Locale.US, "Unhandled vector command: %s", str));
        }
    }

    public VectorCommand(ArgFormat argFormat, float[] fArr) {
        this.LIZ = argFormat;
        this.LIZIZ = fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[LOOP:0: B:9:0x0020->B:10:0x0022, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJFF(com.facebook.keyframes.util.VectorCommand r8, float r9, X.C1ERG r10) {
        /*
            r7 = this;
            com.facebook.keyframes.util.VectorCommand$ArgFormat r1 = r7.LIZ
            com.facebook.keyframes.util.VectorCommand$ArgFormat r0 = r8.LIZ
            if (r1 != r0) goto L4d
            float[] r2 = r7.LIZIZ
            int r1 = r2.length
            float[] r6 = r8.LIZIZ
            int r0 = r6.length
            if (r1 <= r0) goto L2e
            float[] r1 = r10.LIZIZ
            float[] r0 = r7.LJ()
            LIZJ(r1, r6, r0)
            float[] r5 = r7.LJ()
            r6 = r0
        L1c:
            r8 = r7
            r4 = r2
        L1e:
            int r3 = r5.length
            r2 = 0
        L20:
            if (r2 >= r3) goto L47
            r1 = r4[r2]
            r0 = r6[r2]
            float r0 = r0 - r1
            float r0 = r0 * r9
            float r1 = r1 + r0
            r5[r2] = r1
            int r2 = r2 + 1
            goto L20
        L2e:
            int r1 = r2.length
            int r0 = r6.length
            if (r1 >= r0) goto L42
            float[] r0 = r10.LIZIZ
            float[] r4 = r8.LJ()
            LIZJ(r0, r2, r4)
            float[] r6 = r8.LIZIZ
            float[] r5 = r8.LJ()
            goto L1e
        L42:
            float[] r5 = r7.LJ()
            goto L1c
        L47:
            com.facebook.keyframes.util.VectorCommand$ArgFormat r0 = r7.LIZ
            r8.LIZIZ(r10, r0, r5)
            return
        L4d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Argument format must match between interpolated commands. RELATIVE and ABSOLUTE coordinates should stay consistent"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.keyframes.util.VectorCommand.LJFF(com.facebook.keyframes.util.VectorCommand, float, X.1ERG):void");
    }

    public static void LIZJ(float[] fArr, float[] fArr2, float[] fArr3) {
        if (fArr2.length < fArr3.length) {
            if (fArr2.length == 2) {
                if (fArr3.length == 4) {
                    fArr3[0] = (fArr[0] + fArr2[0]) / 2.0f;
                    fArr3[1] = (fArr[1] + fArr2[1]) / 2.0f;
                    fArr3[2] = fArr2[0];
                    fArr3[3] = fArr2[1];
                    return;
                }
                if (fArr3.length == 6) {
                    float f = fArr[0];
                    fArr3[0] = f + ((fArr2[0] - f) / 3.0f);
                    float f2 = fArr[1];
                    fArr3[1] = f2 + ((fArr2[1] - f2) / 3.0f);
                    float f3 = fArr2[0];
                    fArr3[2] = ((fArr[0] - f3) / 3.0f) + f3;
                    float f4 = fArr2[1];
                    fArr3[3] = ((fArr[1] - f4) / 3.0f) + f4;
                    fArr3[4] = f3;
                    fArr3[5] = f4;
                    return;
                }
                throw new IllegalArgumentException(String.format("Unknown conversion from %d args to %d", Integer.valueOf(fArr2.length), Integer.valueOf(fArr3.length)));
            }
            if (fArr2.length == 4) {
                if (fArr3.length == 6) {
                    float f5 = fArr[0];
                    fArr3[0] = f5 + ((fArr2[0] - f5) * 0.6666667f);
                    float f6 = fArr[1];
                    fArr3[1] = f6 + ((fArr2[1] - f6) * 0.6666667f);
                    float f7 = fArr2[2];
                    fArr3[2] = f7 + ((fArr2[0] - f7) * 0.6666667f);
                    float f8 = fArr2[3];
                    fArr3[3] = f8 + ((fArr2[1] - f8) * 0.6666667f);
                    fArr3[4] = fArr2[2];
                    fArr3[5] = fArr2[3];
                    return;
                }
                throw new IllegalArgumentException(String.format("Unknown conversion from %d args to %d", Integer.valueOf(fArr2.length), Integer.valueOf(fArr3.length)));
            }
            throw new IllegalArgumentException(String.format("Unknown conversion from %d args to %d", Integer.valueOf(fArr2.length), Integer.valueOf(fArr3.length)));
        }
        throw new IllegalArgumentException("convertUp should only be called to convert a lower order argument array to a higher one.");
    }
}
