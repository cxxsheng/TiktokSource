package com.ttreader.tthtmlparser.dyreader;

import android.graphics.Typeface;
import androidx.core.view.ViewCompat;
import com.ttreader.tttext.dyreader.TTTextDefinition;

/* loaded from: classes43.dex */
public class TTEpubLayoutConfig {
    public boolean autoFirstLineIndent;
    public boolean clearImageIndent;
    public boolean constraintImageSize;
    public boolean css_line_height_;
    public boolean darkTheme;
    public boolean enableHyphenate;
    public float height;
    public boolean hideFanqieTypeImageNode;
    public float insetBottom;
    public float insetLeft;
    public float insetRight;
    public float insetTop;
    public float lineSpace;
    public boolean line_height_round_to_even;
    public float paragraphSpace;
    public boolean punctuation_compress_;
    public float screenHeight;
    public float screenWidth;
    public Typeface textFont;
    public float textFontSize;
    public float titleAfterOffset;
    public float titleBeforeOffset;
    public float titleFontSize;
    public float titleLineSpace;
    public float width;
    public float dpi = 160.0f;
    public int textColor = ViewCompat.MEASURED_STATE_MASK;
    public String defaultCss = "";
    public String preferCss = "";
    public Alignment textAlignment = Alignment.kJustify;
    public String chapterID = "";
    public boolean continuousLayout = true;
    public float line_height_scale_ = 1.4f;
    public boolean line_gap_split_ = true;
    public TTTextDefinition.InlinePunctuationCompressType inline_punctuation_compress_ = TTTextDefinition.InlinePunctuationCompressType.kDisable;
    public float punctuation_compress_rate_ = 0.5f;
    public boolean line_break_simplify_ = true;
    public int line_break_limit_ = 4;
    public float font_px_to_em_scale = 23.0f;
    public float font_size_limit_em = 1.5f;

    public enum Alignment {
        kLeft,
        kCenter,
        kRight,
        kJustify,
        kDistribute
    }

    /* renamed from: com.ttreader.tthtmlparser.dyreader.TTEpubLayoutConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ttreader$tthtmlparser$dyreader$TTEpubLayoutConfig$Alignment;

        static {
            int[] iArr = new int[Alignment.values().length];
            $SwitchMap$com$ttreader$tthtmlparser$dyreader$TTEpubLayoutConfig$Alignment = iArr;
            try {
                iArr[Alignment.kLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ttreader$tthtmlparser$dyreader$TTEpubLayoutConfig$Alignment[Alignment.kRight.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ttreader$tthtmlparser$dyreader$TTEpubLayoutConfig$Alignment[Alignment.kCenter.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ttreader$tthtmlparser$dyreader$TTEpubLayoutConfig$Alignment[Alignment.kJustify.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public String ToCssString() {
        StringBuilder sb = new StringBuilder("body{");
        float f = this.textFontSize;
        if (f != 0.0f) {
            sb.append(String.format("font-size:%fpx;", Float.valueOf(TTEpubUtils.Px2Dp(f))));
        }
        int i = this.textColor;
        sb.append(String.format("color:#%08x;", Integer.valueOf((i >>> 24) | (i << 8))));
        int i2 = AnonymousClass1.$SwitchMap$com$ttreader$tthtmlparser$dyreader$TTEpubLayoutConfig$Alignment[this.textAlignment.ordinal()];
        String str = "left";
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        str = "justify";
                    }
                } else {
                    str = "center";
                }
            } else {
                str = "right";
            }
        }
        sb.append(String.format("text-align:%s;", str));
        sb.append(String.format("line-space:%fpx;paragraph-space:%fpx;", Float.valueOf(TTEpubUtils.Px2Dp(this.lineSpace)), Float.valueOf(TTEpubUtils.Px2Dp(this.paragraphSpace))));
        sb.append("}h1,h2,h3,h4,h5,h6{");
        float f2 = this.titleFontSize;
        if (f2 != 0.0f) {
            sb.append(String.format("font-size:%fpx;", Float.valueOf(TTEpubUtils.Px2Dp(f2))));
        }
        float f3 = this.titleLineSpace;
        if (f3 != 0.0f) {
            sb.append(String.format("line-space:%fpx;", Float.valueOf(TTEpubUtils.Px2Dp(f3))));
        }
        sb.append("}p{");
        if (this.autoFirstLineIndent) {
            sb.append("text-indent:2em;");
        }
        sb.append("}h1{");
        float f4 = this.titleBeforeOffset;
        if (f4 > 0.0f) {
            sb.append(String.format("margin-top:%fpx;", Float.valueOf(TTEpubUtils.Px2Dp(f4))));
        }
        float f5 = this.titleAfterOffset;
        if (f5 > 0.0f) {
            sb.append(String.format("margin-bottom:%fpx;", Float.valueOf(TTEpubUtils.Px2Dp(f5))));
        }
        sb.append("}");
        String str2 = this.defaultCss;
        if (str2 != null) {
            sb.append(str2);
        }
        return sb.toString();
    }
}
