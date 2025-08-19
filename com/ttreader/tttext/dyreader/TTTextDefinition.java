package com.ttreader.tttext.dyreader;

/* loaded from: classes43.dex */
public final class TTTextDefinition {
    public static final FontWeight[] LIZ = FontWeight.values();
    public static final FontStyle[] LIZIZ = FontStyle.values();
    public static final ThemeColorType[] LIZJ;
    public static final CanvasOp[] LIZLLL;
    public static final PathType[] LJ;
    public static final PaintOp[] LJFF;

    public enum CanvasOp {
        kStartPaint,
        kEndPaint,
        kSave,
        kRestore,
        kTranslate,
        kScale,
        kRotate,
        kSkew,
        kClipRect,
        kClear,
        kClearRect,
        kFillRect,
        kDrawColor,
        kDrawLine,
        kDrawRect,
        kDrawOval,
        kDrawCircle,
        kDrawArc,
        kDrawPath,
        kDrawArcTo,
        kDrawText,
        kDrawGlyphs,
        kDrawRunDelegate,
        kDrawImage,
        kDrawImageRect,
        kDrawBackgroundDelegate,
        kDrawBlockRegion,
        kDrawTexture
    }

    public enum CharacterVerticalAlign {
        kBaseLine,
        kSuperScript,
        kSubScript,
        kTop,
        kBottom,
        kMiddle
    }

    public enum FontStyle {
        kUndefined,
        kNormal,
        kItalic
    }

    public enum FontWeight {
        kUndefined,
        kThin_100,
        kExtraLight_200,
        kLight_300,
        kNormal_400,
        kMedium_500,
        kSemiBold_600,
        kBold_700,
        kExtraBold_800,
        kBlack_900
    }

    /* loaded from: classes30.dex */
    public enum InlinePunctuationCompressType {
        kDisable,
        kEnable,
        kConditional
    }

    public enum LayoutResult {
        kNormal,
        kRelayoutPage,
        kRelayoutLine,
        kBreakPage,
        kBreakColumn,
        kParagraphEnd
    }

    /* loaded from: classes30.dex */
    public enum LinkStyle {
        kNone,
        kUnderline
    }

    public enum PaintOp {
        kStartIncremental,
        kStart,
        kEnd,
        kFillStyle,
        kStrokeWidth,
        kColor,
        kTextSize,
        kBold,
        kItalic,
        kFont
    }

    public enum ParagraphHorizontalAlign {
        kLeft,
        kCenter,
        kRight,
        kJustify,
        kDistributed
    }

    public enum ParagraphVerticalAlign {
        kTop,
        kCenter,
        kBaseline,
        kBottom
    }

    public enum PathType {
        kLines,
        kArc,
        kBezier,
        kMoveTo,
        kMultiPath
    }

    public enum ThemeColorType {
        kNormal,
        kLink,
        kBackground,
        kBlock,
        kFootnote,
        kPressedLink
    }

    static {
        LinkStyle.values();
        LIZJ = ThemeColorType.values();
        LIZLLL = CanvasOp.values();
        LJ = PathType.values();
        CharacterVerticalAlign.values();
        ParagraphHorizontalAlign.values();
        ParagraphVerticalAlign.values();
        LayoutResult.values();
        LJFF = PaintOp.values();
    }
}
