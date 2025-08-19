package com.bytedance.grecorder.graphics.opengl.gles;

import X.C1784290wQK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.FloatBuffer;

/* loaded from: classes30.dex */
public class Drawable2d {
    public static final FloatBuffer FULL_RECTANGLE_BUF;
    public static final float[] FULL_RECTANGLE_COORDS;
    public static FloatBuffer FULL_RECTANGLE_TEX_BUF;
    public static final float[] FULL_RECTANGLE_TEX_COORDS_180 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public static final FloatBuffer RECTANGLE_BUF;
    public static final float[] RECTANGLE_COORDS;
    public static final FloatBuffer RECTANGLE_TEX_BUF;
    public static final float[] RECTANGLE_TEX_COORDS;
    public static final FloatBuffer TRIANGLE_BUF;
    public static final float[] TRIANGLE_COORDS;
    public static final FloatBuffer TRIANGLE_TEX_BUF;
    public static final float[] TRIANGLE_TEX_COORDS;
    public final String TAG = "Drawable2d";
    public int mCoordsPerVertex;
    public final float[] mFullRectangleTexCoords;
    public Prefab mPrefab;
    public FloatBuffer mTexCoordArray;
    public int mTexCoordStride;
    public FloatBuffer mVertexArray;
    public int mVertexCount;
    public int mVertexStride;

    public enum Prefab {
        TRIANGLE,
        RECTANGLE,
        FULL_RECTANGLE
    }

    public int getCoordsPerVertex() {
        return this.mCoordsPerVertex;
    }

    public FloatBuffer getTexCoordArray() {
        return this.mTexCoordArray;
    }

    public int getTexCoordStride() {
        return this.mTexCoordStride;
    }

    public FloatBuffer getVertexArray() {
        return this.mVertexArray;
    }

    public int getVertexCount() {
        return this.mVertexCount;
    }

    public int getVertexStride() {
        return this.mVertexStride;
    }

    public String toString() {
        if (this.mPrefab != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Drawable2d: ");
            sb.append(this.mPrefab);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        return "[Drawable2d: ...]";
    }

    /* renamed from: com.bytedance.grecorder.graphics.opengl.gles.Drawable2d$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$grecorder$graphics$opengl$gles$Drawable2d$Prefab;

        static {
            int[] iArr = new int[Prefab.values().length];
            $SwitchMap$com$bytedance$grecorder$graphics$opengl$gles$Drawable2d$Prefab = iArr;
            try {
                iArr[Prefab.TRIANGLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.gre3.gra3.ope44.gle.Drawable2d$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$grecorder$graphics$opengl$gles$Drawable2d$Prefab[Prefab.RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gre3.gra3.ope44.gle.Drawable2d$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$grecorder$graphics$opengl$gles$Drawable2d$Prefab[Prefab.FULL_RECTANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.gre3.gra3.ope44.gle.Drawable2d$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    static {
        float[] fArr = {0.0f, 0.57735026f, -0.5f, -0.28867513f, 0.5f, -0.28867513f};
        TRIANGLE_COORDS = fArr;
        float[] fArr2 = {0.5f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        TRIANGLE_TEX_COORDS = fArr2;
        TRIANGLE_BUF = C1784290wQK.LIZJ(fArr);
        TRIANGLE_TEX_BUF = C1784290wQK.LIZJ(fArr2);
        float[] fArr3 = {-0.5f, -0.5f, 0.5f, -0.5f, -0.5f, 0.5f, 0.5f, 0.5f};
        RECTANGLE_COORDS = fArr3;
        float[] fArr4 = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        RECTANGLE_TEX_COORDS = fArr4;
        RECTANGLE_BUF = C1784290wQK.LIZJ(fArr3);
        RECTANGLE_TEX_BUF = C1784290wQK.LIZJ(fArr4);
        float[] fArr5 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_COORDS = fArr5;
        FULL_RECTANGLE_BUF = C1784290wQK.LIZJ(fArr5);
    }

    public Drawable2d(Prefab prefab, int i) {
        RecorderLog.ILogger iLogger;
        RecorderLog.ILogger iLogger2;
        float[] fArr = {1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f};
        this.mFullRectangleTexCoords = fArr;
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("Drawable2d", "#Drawable2d");
        }
        int i2 = AnonymousClass1.$SwitchMap$com$bytedance$grecorder$graphics$opengl$gles$Drawable2d$Prefab[prefab.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown shape ");
                    sb.append(prefab);
                    RecorderLog.LJFF("Drawable2d", new RuntimeException(StringBuilderCache.release(sb)));
                } else {
                    if (i == 2) {
                        float[] fArr2 = FULL_RECTANGLE_TEX_COORDS_180;
                        FULL_RECTANGLE_TEX_BUF = C1784290wQK.LIZJ(fArr2);
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("rotateTexture:");
                            sb2.append(i);
                            String strRelease = StringBuilderCache.release(sb2);
                            if (RecorderLog.LIZJ() && (iLogger2 = RecorderLog.LIZ) != null) {
                                iLogger2.d("ByteREC[Java]", strRelease, null);
                            }
                            C1784290wQK.LJ("use FULL_RECTANGLE_TEX_COORDS_180", fArr2);
                        }
                    } else {
                        C1784290wQK.LJ("Before：rotateTexture", fArr);
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    fArr[0] = fArr[2];
                                    fArr[1] = fArr[3];
                                    fArr[2] = fArr[6];
                                    fArr[3] = fArr[7];
                                    fArr[6] = fArr[4];
                                    fArr[7] = fArr[5];
                                    fArr[4] = f;
                                    fArr[5] = f2;
                                }
                            } else {
                                float f3 = fArr[0];
                                fArr[0] = fArr[6];
                                fArr[6] = f3;
                                float f4 = fArr[1];
                                fArr[1] = fArr[7];
                                fArr[7] = f4;
                                float f5 = fArr[2];
                                fArr[2] = fArr[4];
                                fArr[4] = f5;
                                float f6 = fArr[3];
                                fArr[3] = fArr[5];
                                fArr[5] = f6;
                            }
                        } else {
                            float f7 = fArr[0];
                            float f8 = fArr[1];
                            fArr[0] = fArr[4];
                            fArr[1] = fArr[5];
                            fArr[4] = fArr[6];
                            fArr[5] = fArr[7];
                            fArr[6] = fArr[2];
                            fArr[7] = fArr[3];
                            fArr[2] = f7;
                            fArr[3] = f8;
                        }
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("rotateTexture:");
                            sb3.append(i);
                            String strRelease2 = StringBuilderCache.release(sb3);
                            if (RecorderLog.LIZJ() && (iLogger = RecorderLog.LIZ) != null) {
                                iLogger.d("ByteREC[Java]", strRelease2, null);
                            }
                        }
                        C1784290wQK.LJ("After：rotateTexture", fArr);
                        FULL_RECTANGLE_TEX_BUF = C1784290wQK.LIZJ(fArr);
                    }
                    this.mVertexArray = FULL_RECTANGLE_BUF;
                    this.mTexCoordArray = FULL_RECTANGLE_TEX_BUF;
                    this.mCoordsPerVertex = 2;
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("Drawable2d", "#mCoordsPerVertex * SIZEOF_FLOAT");
                    }
                    this.mVertexStride = this.mCoordsPerVertex * 4;
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("Drawable2d", "FULL_RECTANGLE_COORDS.length / mCoordsPerVertex");
                    }
                    this.mVertexCount = FULL_RECTANGLE_COORDS.length / this.mCoordsPerVertex;
                }
            } else {
                this.mVertexArray = RECTANGLE_BUF;
                this.mTexCoordArray = RECTANGLE_TEX_BUF;
                this.mCoordsPerVertex = 2;
                this.mVertexStride = 8;
                this.mVertexCount = RECTANGLE_COORDS.length / 2;
            }
        } else {
            this.mVertexArray = TRIANGLE_BUF;
            this.mTexCoordArray = TRIANGLE_TEX_BUF;
            this.mCoordsPerVertex = 2;
            this.mVertexStride = 8;
            this.mVertexCount = TRIANGLE_COORDS.length / 2;
        }
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("Drawable2d", "mTexCoordStride = 2 * SIZEOF_FLOAT");
        }
        this.mTexCoordStride = 8;
        this.mPrefab = prefab;
    }
}
