package com.ttreader.tthtmlparser.dyreader;

/* loaded from: classes43.dex */
public class TTEpubDefinition {
    public static final LinkStyle[] link_ordinal_ = LinkStyle.values();
    public static final PathType[] path_ordinal_ = PathType.values();
    public static final PageRelayout[] page_relayout_ = PageRelayout.values();
    public static final PaintOp[] paint_op_ = PaintOp.values();
    public static final TomatoTextType[] text_type_ = TomatoTextType.values();

    public enum ColorType {
        kArgb,
        kConstArgb,
        kUserDefined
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
    public enum ImageFilter {
        kAuto,
        kReverse,
        kMask,
        kMultiplyMask,
        kMultiplyReverse,
        kSrcIn,
        kOpacity
    }

    /* loaded from: classes30.dex */
    public enum LinkStyle {
        kNone,
        kUnderline
    }

    public enum PageRelayout {
        kUndefined,
        kRelayout,
        kSuccess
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

    public enum PathType {
        kLines,
        kArc,
        kBezier,
        kMoveTo,
        kMultiPath
    }

    public static class ResourceAttributes {
        public float fontAscent;
        public float fontDescent;
        public float fontSize;
        public ImageFilter imageFilter;
        public boolean isBackgroundImg;
        public boolean isClickable;
        public boolean isFloatElement;
        public boolean isFootnote;
        public boolean isInline;
        public boolean isNinePatch;
        public float maxHeight;
        public float maxWidth;
        public TomatoObjectFit objectFit;
        public float originHeight;
        public float originWidth;
        public ScaleType scaleType;
        public Color tintColor;
        public VerticalAlign verticalAlign;
    }

    /* loaded from: classes30.dex */
    public enum ResourceType {
        kDefault,
        kCss
    }

    /* loaded from: classes30.dex */
    public enum ScaleType {
        kCenterCrop,
        kBottomCrop,
        kRightCrop,
        kLeftCrop,
        kTopCrop,
        kFitCenter,
        kFitXY
    }

    public enum ThemeColorType {
        kNormal,
        kLink,
        kBackground,
        kBlock,
        kFootnote,
        kPressedLink
    }

    /* loaded from: classes30.dex */
    public enum TomatoObjectFit {
        kNone,
        kSize,
        kLine,
        kPage,
        kScreen
    }

    public enum TomatoTextType {
        kUndefined,
        kText,
        kCode
    }

    public enum VerticalAlign {
        kBaseLine,
        kSuperScript,
        kSubScript,
        kTop,
        kBottom,
        kMiddle
    }

    public static PageRelayout GetPageRelayout(int i) {
        return page_relayout_[i];
    }

    public static PathType GetPathType(int i) {
        return path_ordinal_[i];
    }

    public static LinkStyle GetLinkStyle(int i) {
        if (i >= 0) {
            LinkStyle[] linkStyleArr = link_ordinal_;
            if (i < linkStyleArr.length) {
                return linkStyleArr[i];
            }
        }
        return LinkStyle.kNone;
    }

    public static PaintOp GetPaintOp(int i) {
        if (i >= 0) {
            PaintOp[] paintOpArr = paint_op_;
            if (i < paintOpArr.length) {
                return paintOpArr[i];
            }
        }
        return PaintOp.kEnd;
    }

    public static TomatoTextType GetTomatoTextType(int i) {
        if (i >= 0) {
            TomatoTextType[] tomatoTextTypeArr = text_type_;
            if (i < tomatoTextTypeArr.length) {
                return tomatoTextTypeArr[i];
            }
        }
        return TomatoTextType.kUndefined;
    }

    public static class Color {
        public final ColorType type;
        public final int value;

        public Color(ColorType colorType, int i) {
            this.type = colorType;
            this.value = i;
        }
    }
}
