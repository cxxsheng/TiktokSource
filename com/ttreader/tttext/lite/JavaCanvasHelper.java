package com.ttreader.tttext.lite;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ttreader.tttext.lite.TTTextDefinition;
import java.io.IOException;

/* loaded from: classes43.dex */
public class JavaCanvasHelper {
    public Canvas canvas_;
    public boolean is_bold_;
    public boolean is_italic_;
    public boolean is_underline_;
    public final Paint paint_ = new Paint();

    public void clear() {
    }

    public void endPaint() {
    }

    public void startPaint() {
    }

    public void restore() {
        this.canvas_.restore();
    }

    public void save() {
        this.canvas_.save();
    }

    /* renamed from: com.ttreader.tttext.lite.JavaCanvasHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp;
        public static final /* synthetic */ int[] $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType;

        static {
            int[] iArr = new int[TTTextDefinition.PathType.values().length];
            $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType = iArr;
            try {
                iArr[TTTextDefinition.PathType.kLines.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType[TTTextDefinition.PathType.kArc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType[TTTextDefinition.PathType.kBezier.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType[TTTextDefinition.PathType.kMoveTo.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType[TTTextDefinition.PathType.kMultiPath.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[TTTextDefinition.CanvasOp.values().length];
            $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp = iArr2;
            try {
                iArr2[TTTextDefinition.CanvasOp.kStartPaint.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kEndPaint.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kSave.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kRestore.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kClear.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kTranslate.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kScale.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kRotate.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kSkew.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kClipRect.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kClearRect.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kFillRect.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawArc.ordinal()] = 13;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawLine.ordinal()] = 14;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawOval.ordinal()] = 15;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawPath.ordinal()] = 16;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawRect.ordinal()] = 17;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawText.ordinal()] = 18;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawArcTo.ordinal()] = 19;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawColor.ordinal()] = 20;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawImage.ordinal()] = 21;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawCircle.ordinal()] = 22;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawGlyphs.ordinal()] = 23;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawImageRect.ordinal()] = 24;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawRunDelegate.ordinal()] = 25;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawBackgroundDelegate.ordinal()] = 26;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawBlockRegion.ordinal()] = 27;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[TTTextDefinition.CanvasOp.kDrawRoundRect.ordinal()] = 28;
            } catch (NoSuchFieldError unused33) {
            }
        }
    }

    public void drawColor(BBufferInputStream bBufferInputStream) {
        bBufferInputStream.readInt();
    }

    public void drawBackgroundDelegate(BBufferInputStream bBufferInputStream) {
        bBufferInputStream.readInt();
        ReadPaint(bBufferInputStream);
    }

    public JavaCanvasHelper(Canvas canvas) {
        this.canvas_ = canvas;
    }

    public void rotate(BBufferInputStream bBufferInputStream) {
        this.canvas_.rotate(bBufferInputStream.readFloat());
    }

    public void scale(BBufferInputStream bBufferInputStream) {
        this.canvas_.scale(bBufferInputStream.readFloat(), bBufferInputStream.readFloat());
    }

    public void clearRect(BBufferInputStream bBufferInputStream) {
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
    }

    public void drawBuffer(byte[] bArr) {
        BBufferInputStream bBufferInputStream = new BBufferInputStream(bArr);
        while (bBufferInputStream.available() > 0) {
            try {
                drawOp(TTTextDefinition.GetCanvasOp(bBufferInputStream.readByte()), bBufferInputStream);
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
    }

    public void drawOval(BBufferInputStream bBufferInputStream) {
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        ReadPaint(bBufferInputStream);
    }

    public void drawPath(BBufferInputStream bBufferInputStream) {
        Path path = new Path();
        ReadPath(path, bBufferInputStream);
        path.close();
        this.canvas_.drawPath(path, ReadPaint(bBufferInputStream));
    }

    public void skew(BBufferInputStream bBufferInputStream) {
        this.canvas_.skew(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
    }

    public void translate(BBufferInputStream bBufferInputStream) {
        this.canvas_.translate(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
    }

    public void clipRect(BBufferInputStream bBufferInputStream) {
        this.canvas_.clipRect(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
    }

    public void drawArc(BBufferInputStream bBufferInputStream) {
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        bBufferInputStream.readInt();
        ReadPaint(bBufferInputStream);
    }

    public void drawArcTo(BBufferInputStream bBufferInputStream) {
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        ReadPaint(bBufferInputStream);
    }

    public void drawCircle(BBufferInputStream bBufferInputStream) {
        this.canvas_.drawCircle(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), ReadPaint(bBufferInputStream));
    }

    public void drawGlyphs(BBufferInputStream bBufferInputStream) {
        TTTextDefinition.FontWeight fontWeight;
        TTTextDefinition.FontStyle fontStyle;
        long j = bBufferInputStream.readLong();
        int i = bBufferInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            bBufferInputStream.readInt();
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        }
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        Paint paintReadPaint = ReadPaint(bBufferInputStream);
        int i3 = (int) j;
        if (this.is_bold_) {
            fontWeight = TTTextDefinition.FontWeight.kBold_700;
        } else {
            fontWeight = TTTextDefinition.FontWeight.kNormal_400;
        }
        if (this.is_italic_) {
            fontStyle = TTTextDefinition.FontStyle.kItalic;
        } else {
            fontStyle = TTTextDefinition.FontStyle.kNormal;
        }
        JavaFontManager.ApplyFont(paintReadPaint, i3, fontWeight, fontStyle);
    }

    public void drawLine(BBufferInputStream bBufferInputStream) {
        this.canvas_.drawLine(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), ReadPaint(bBufferInputStream));
    }

    public void drawRect(BBufferInputStream bBufferInputStream) {
        this.canvas_.drawRect(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), ReadPaint(bBufferInputStream));
    }

    public void drawRoundRect(BBufferInputStream bBufferInputStream) {
        float fDp2Px = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px2 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px3 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px4 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px5 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        this.canvas_.drawRoundRect(fDp2Px, fDp2Px2, fDp2Px3, fDp2Px4, fDp2Px5, fDp2Px5, ReadPaint(bBufferInputStream));
    }

    public void drawRunDelegate(BBufferInputStream bBufferInputStream) {
        bBufferInputStream.readInt();
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        ReadPaint(bBufferInputStream);
    }

    public void drawText(BBufferInputStream bBufferInputStream) {
        TTTextDefinition.FontWeight fontWeight;
        TTTextDefinition.FontStyle fontStyle;
        long j = bBufferInputStream.readLong();
        String strReadCString = bBufferInputStream.ReadCString();
        float fDp2Px = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px2 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        Paint paintReadPaint = ReadPaint(bBufferInputStream);
        int i = (int) j;
        if (this.is_bold_) {
            fontWeight = TTTextDefinition.FontWeight.kBold_700;
        } else {
            fontWeight = TTTextDefinition.FontWeight.kNormal_400;
        }
        if (this.is_italic_) {
            fontStyle = TTTextDefinition.FontStyle.kItalic;
        } else {
            fontStyle = TTTextDefinition.FontStyle.kNormal;
        }
        JavaFontManager.ApplyFont(paintReadPaint, i, fontWeight, fontStyle);
        this.canvas_.drawText(strReadCString, fDp2Px, fDp2Px2, paintReadPaint);
    }

    public void fillRect(BBufferInputStream bBufferInputStream) {
        int i = bBufferInputStream.readInt();
        float fDp2Px = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px2 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px3 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px4 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.canvas_.drawRect(fDp2Px, fDp2Px2, fDp2Px3, fDp2Px4, paint);
    }

    public Paint ReadPaint(BBufferInputStream bBufferInputStream) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        this.paint_.setAntiAlias(true);
        this.paint_.setStrokeWidth(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
        this.paint_.setColor(bBufferInputStream.readInt());
        this.paint_.setTextSize(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
        byte b = bBufferInputStream.readByte();
        int i = b & 3;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.paint_.setStyle(Paint.Style.FILL_AND_STROKE);
                }
            } else {
                this.paint_.setStyle(Paint.Style.STROKE);
            }
        } else {
            this.paint_.setStyle(Paint.Style.FILL);
        }
        if ((b & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.is_bold_ = z;
        if ((b & 8) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.is_italic_ = z2;
        if ((b & 16) <= 0) {
            z3 = false;
        }
        this.is_underline_ = z3;
        return this.paint_;
    }

    public void drawImage(BBufferInputStream bBufferInputStream) {
        int i = bBufferInputStream.readInt();
        byte[] bArr = new byte[i];
        bBufferInputStream.read(bArr, 0, i);
        float fDp2Px = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px2 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px3 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px4 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        Paint paintReadPaint = ReadPaint(bBufferInputStream);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, i);
        this.canvas_.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight()), new Rect((int) fDp2Px, (int) fDp2Px2, (int) fDp2Px3, (int) fDp2Px4), paintReadPaint);
    }

    public void drawImgRect(BBufferInputStream bBufferInputStream) {
        int i = bBufferInputStream.readInt();
        byte[] bArr = new byte[i];
        bBufferInputStream.read(bArr, 0, i);
        float fDp2Px = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px2 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px3 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px4 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px5 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px6 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px7 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        float fDp2Px8 = TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
        Paint paintReadPaint = ReadPaint(bBufferInputStream);
        this.canvas_.drawBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, i), new Rect((int) fDp2Px, (int) fDp2Px2, (int) fDp2Px3, (int) fDp2Px4), new Rect((int) fDp2Px5, (int) fDp2Px6, (int) fDp2Px7, (int) fDp2Px8), paintReadPaint);
    }

    public void ReadPath(Path path, BBufferInputStream bBufferInputStream) {
        int i = AnonymousClass1.$SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$PathType[TTTextDefinition.GetPathType(bBufferInputStream.readInt()).ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            int i3 = bBufferInputStream.readInt();
                            while (i2 < i3) {
                                ReadPath(path, bBufferInputStream);
                                i2++;
                            }
                            return;
                        }
                        return;
                    }
                    path.moveTo(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
                    return;
                }
                int i4 = bBufferInputStream.readInt();
                PointF[] pointFArr = new PointF[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    pointFArr[i5] = new PointF(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
                }
                if (i4 == 2) {
                    PointF pointF = pointFArr[0];
                    float f = pointF.x;
                    float f2 = pointF.y;
                    PointF pointF2 = pointFArr[1];
                    path.quadTo(f, f2, pointF2.x, pointF2.y);
                    return;
                }
                if (i4 >= 3) {
                    PointF pointF3 = pointFArr[0];
                    float f3 = pointF3.x;
                    float f4 = pointF3.y;
                    PointF pointF4 = pointFArr[1];
                    float f5 = pointF4.x;
                    float f6 = pointF4.y;
                    PointF pointF5 = pointFArr[2];
                    path.cubicTo(f3, f4, f5, f6, pointF5.x, pointF5.y);
                    return;
                }
                return;
            }
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            TTTextUtils.Dp2Px(bBufferInputStream.readFloat());
            return;
        }
        int i6 = bBufferInputStream.readInt();
        while (i2 < i6) {
            path.lineTo(TTTextUtils.Dp2Px(bBufferInputStream.readFloat()), TTTextUtils.Dp2Px(bBufferInputStream.readFloat()));
            i2++;
        }
    }

    public void drawOp(TTTextDefinition.CanvasOp canvasOp, BBufferInputStream bBufferInputStream) {
        switch (AnonymousClass1.$SwitchMap$com$ttreader$tttext$lite$TTTextDefinition$CanvasOp[canvasOp.ordinal()]) {
            case 1:
                startPaint();
                break;
            case 2:
                endPaint();
                break;
            case 3:
                save();
                break;
            case 4:
                restore();
                break;
            case 5:
                clear();
                break;
            case 6:
                translate(bBufferInputStream);
                break;
            case 7:
                scale(bBufferInputStream);
                break;
            case 8:
                rotate(bBufferInputStream);
                break;
            case 9:
                skew(bBufferInputStream);
                break;
            case 10:
                clipRect(bBufferInputStream);
                break;
            case 11:
                clearRect(bBufferInputStream);
                break;
            case 12:
                fillRect(bBufferInputStream);
                break;
            case 13:
                drawArc(bBufferInputStream);
                break;
            case 14:
                drawLine(bBufferInputStream);
                break;
            case 15:
                drawOval(bBufferInputStream);
                break;
            case 16:
                drawPath(bBufferInputStream);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                drawRect(bBufferInputStream);
                break;
            case 18:
                drawText(bBufferInputStream);
                break;
            case 19:
                drawArcTo(bBufferInputStream);
                break;
            case 20:
                drawColor(bBufferInputStream);
                break;
            case 21:
                drawImage(bBufferInputStream);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                drawCircle(bBufferInputStream);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                drawGlyphs(bBufferInputStream);
                break;
            case 24:
                drawImgRect(bBufferInputStream);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                drawRunDelegate(bBufferInputStream);
                break;
            case 26:
                drawBackgroundDelegate(bBufferInputStream);
                break;
            case 28:
                drawRoundRect(bBufferInputStream);
                break;
        }
    }
}
