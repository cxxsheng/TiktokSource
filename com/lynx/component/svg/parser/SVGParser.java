package com.lynx.component.svg.parser;

import X.AbstractC2347411Gnw;
import X.AbstractC2347881Goh;
import X.AbstractC2368961Hhb;
import X.AbstractC2369101Hhp;
import X.C2213001Bcd;
import X.C2338591GZi;
import X.C2347891Goi;
import X.C2347901Goj;
import X.C2347911Gok;
import X.C2368681Hh9;
import X.C2368791HhK;
import X.C2368801HhL;
import X.C2369001Hhf;
import X.C2369021Hhh;
import X.C2369071Hhm;
import X.C2369151Hhu;
import X.InterfaceC2369061Hhl;
import X.InterfaceC2369131Hhs;
import android.util.Xml;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.parser.PreserveAspectRatio;
import com.lynx.component.svg.parser.SVG;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.UnitUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.xml.sax.Attributes;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes49.dex */
public final class SVGParser {
    public SVG LIZ;
    public InterfaceC2369061Hhl LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;

    /* JADX WARN: Code restructure failed: missing block: B:585:0x07c9, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0267 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(java.lang.String r29, java.lang.String r30, java.lang.String r31, X.C2213001Bcd r32) throws com.lynx.component.svg.parser.SVGParseException {
        /*
            Method dump skipped, instructions count: 2976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.parser.SVGParser.LJIJJLI(java.lang.String, java.lang.String, java.lang.String, X.1Bcd):void");
    }

    public enum SVGElem {
        svg,
        circle,
        clipPath,
        defs,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        use,
        UNSUPPORTED;

        public static final Map<String, SVGElem> cache = new HashMap();

        static {
            for (SVGElem sVGElem : values()) {
                if (sVGElem != UNSUPPORTED) {
                    cache.put(sVGElem.name(), sVGElem);
                }
            }
        }

        public static SVGElem fromString(String str) {
            SVGElem sVGElem = cache.get(str);
            if (sVGElem != null) {
                return sVGElem;
            }
            return UNSUPPORTED;
        }
    }

    public enum SVGAttr {
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        public static final Map<String, SVGAttr> cache = new HashMap();

        static {
            for (SVGAttr sVGAttr : values()) {
                if (sVGAttr != UNSUPPORTED) {
                    cache.put(sVGAttr.name().replace('_', '-'), sVGAttr);
                }
            }
        }

        public static SVGAttr fromString(String str) {
            SVGAttr sVGAttr = cache.get(str);
            if (sVGAttr != null) {
                return sVGAttr;
            }
            return UNSUPPORTED;
        }
    }

    public static C2347911Gok LJIIIZ(String str) throws SVGParseException {
        try {
            return new C2347911Gok(ColorUtils.parse(str));
        } catch (Exception e) {
            throw new SVGParseException(e.toString());
        }
    }

    public static AbstractC2347881Goh LJIIJ(String str) {
        str.getClass();
        if (!str.equals("none")) {
            if (!str.equals("currentColor")) {
                try {
                    return LJIIIZ(str);
                } catch (SVGParseException unused) {
                    return null;
                }
            }
            return C2347901Goj.a;
        }
        return C2347911Gok.c;
    }

    public static float LJIIL(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return LJIIJJI(length, str);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f A[PHI: r1
      0x000f: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0007, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Float LJIILL(java.lang.String r2) {
        /*
            float r2 = LJIIL(r2)     // Catch: com.lynx.component.svg.parser.SVGParseException -> L15
            r1 = 0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto Lf
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L10
        Lf:
            r2 = r1
        L10:
            java.lang.Float r0 = java.lang.Float.valueOf(r2)     // Catch: com.lynx.component.svg.parser.SVGParseException -> L15
            return r0
        L15:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.parser.SVGParser.LJIILL(java.lang.String):java.lang.Float");
    }

    public static C2368801HhL LJIILJJIL(C2368791HhK c2368791HhK) {
        int i = c2368791HhK.LIZIZ;
        if (i <= c2368791HhK.LIZJ - 4 && c2368791HhK.LIZ.substring(i, i + 4).equals("auto")) {
            c2368791HhK.LIZIZ += 4;
            return new C2368801HhL();
        }
        return c2368791HhK.LJII();
    }

    public final SVG LIZJ(InputStream inputStream) throws IOException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            LJIJI(inputStream);
            return this.LIZ;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    public static AbstractC2347881Goh LJIILLIIL(String str) {
        if (str.startsWith("url(")) {
            int iIndexOf = str.indexOf(")");
            AbstractC2347881Goh abstractC2347881GohLJIIJ = null;
            if (iIndexOf != -1) {
                String strTrim = str.substring(4, iIndexOf).trim();
                String strTrim2 = str.substring(iIndexOf + 1).trim();
                if (strTrim2.length() > 0) {
                    abstractC2347881GohLJIIJ = LJIIJ(strTrim2);
                }
                return new C2347891Goi(strTrim, abstractC2347881GohLJIIJ);
            }
            return new C2347891Goi(str.substring(4).trim(), null);
        }
        return LJIIJ(str);
    }

    public static C2368801HhL LJIILIIL(String str) throws SVGParseException {
        if (str.length() != 0) {
            int length = str.length();
            SVG.Unit unitValueOf = SVG.Unit.px;
            int i = length - 1;
            char cCharAt = str.charAt(i);
            try {
                if (cCharAt == '%') {
                    unitValueOf = SVG.Unit.percent;
                } else {
                    if (str.endsWith("rpx")) {
                        unitValueOf = SVG.Unit.rpx;
                    } else if (str.endsWith("rem")) {
                        unitValueOf = SVG.Unit.rem;
                    } else {
                        if (str.endsWith("em")) {
                            unitValueOf = SVG.Unit.em;
                            length -= 2;
                        } else if (length > 2 && Character.isLetter(cCharAt)) {
                            i = length - 2;
                            if (Character.isLetter(str.charAt(i))) {
                                try {
                                    unitValueOf = SVG.Unit.valueOf(str.substring(i).toLowerCase(Locale.US));
                                } catch (IllegalArgumentException unused) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Invalid length unit specifier: ");
                                    sb.append(str);
                                    throw new SVGParseException(StringBuilderCache.release(sb));
                                }
                            }
                        }
                        return new C2368801HhL(LJIIJJI(length, str), unitValueOf);
                    }
                    length -= 3;
                    return new C2368801HhL(LJIIJJI(length, str), unitValueOf);
                }
                return new C2368801HhL(LJIIJJI(length, str), unitValueOf);
            } catch (NumberFormatException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Invalid length value: ");
                sb2.append(str);
                throw new SVGParseException(StringBuilderCache.release(sb2), e);
            }
            length = i;
        } else {
            throw new SVGParseException("Invalid length value (empty string)");
        }
    }

    public final void LJIJI(InputStream inputStream) throws XmlPullParserException, SVGParseException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            C2213001Bcd c2213001Bcd = new C2213001Bcd(xmlPullParserNewPullParser);
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", true);
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            xmlPullParserNewPullParser.setInput(inputStream, "utf-8");
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                if (eventType != 0) {
                    if (eventType != 2) {
                        if (eventType == 3) {
                            String name = xmlPullParserNewPullParser.getName();
                            if (xmlPullParserNewPullParser.getPrefix() != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(xmlPullParserNewPullParser.getPrefix());
                                sb.append(':');
                                sb.append(name);
                                name = StringBuilderCache.release(sb);
                            }
                            LIZIZ(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name);
                        } else {
                            continue;
                        }
                    } else {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(xmlPullParserNewPullParser.getPrefix());
                            sb2.append(':');
                            sb2.append(name2);
                            name2 = StringBuilderCache.release(sb2);
                        }
                        LJIJJLI(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2, c2213001Bcd);
                    }
                } else {
                    this.LIZ = new SVG();
                }
            }
        } catch (XmlPullParserException e) {
            throw new SVGParseException("XML parser problem", e);
        } catch (Exception e2) {
            throw new SVGParseException("unexpected error", e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix LJIJ(java.lang.String r19) throws com.lynx.component.svg.parser.SVGParseException {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.parser.SVGParser.LJIJ(java.lang.String):android.graphics.Matrix");
    }

    public static void LIZ(String str, Object... objArr) {
        LLog.d("SVGParser", String.format(str, objArr));
    }

    public static void LJII(InterfaceC2369131Hhs interfaceC2369131Hhs, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (SVGAttr.fromString(attributes.getLocalName(i)) == SVGAttr.transform) {
                interfaceC2369131Hhs.LIZ(LJIJ(attributes.getValue(i)));
            }
        }
    }

    public static float LJIIJJI(int i, String str) throws SVGParseException {
        float fLIZ = new C2369021Hhh().LIZ(0, i, str);
        if (!Float.isNaN(fLIZ)) {
            return fLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid float value: ");
        sb.append(str);
        throw new SVGParseException(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(AbstractC2368961Hhb abstractC2368961Hhb, Attributes attributes) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String qName = attributes.getQName(i);
            if (!qName.equals("id") && !qName.equals("xml:id")) {
                if (qName.equals("xml:space")) {
                    String strTrim = attributes.getValue(i).trim();
                    if ("default".equals(strTrim)) {
                        abstractC2368961Hhb.LIZLLL = Boolean.FALSE;
                        return;
                    } else {
                        if ("preserve".equals(strTrim)) {
                            abstractC2368961Hhb.LIZLLL = Boolean.TRUE;
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Invalid value for \"xml:space\" attribute: ");
                        sb.append(strTrim);
                        throw new SVGParseException(StringBuilderCache.release(sb));
                    }
                }
            } else {
                abstractC2368961Hhb.LIZJ = attributes.getValue(i).trim();
                return;
            }
        }
    }

    public static void LJIIZILJ(AbstractC2347411Gnw abstractC2347411Gnw, String str) throws SVGParseException {
        PreserveAspectRatio.Scale scale;
        C2368791HhK c2368791HhK = new C2368791HhK(str);
        c2368791HhK.LJIIJJI();
        String strLJIIIIZZ = c2368791HhK.LJIIIIZZ();
        if ("defer".equals(strLJIIIIZZ)) {
            c2368791HhK.LJIIJJI();
            strLJIIIIZZ = c2368791HhK.LJIIIIZZ();
        }
        PreserveAspectRatio.Alignment alignment = (PreserveAspectRatio.Alignment) ((HashMap) C2368681Hh9.LIZ).get(strLJIIIIZZ);
        c2368791HhK.LJIIJJI();
        if (!c2368791HhK.LJ()) {
            String strLJIIIIZZ2 = c2368791HhK.LJIIIIZZ();
            strLJIIIIZZ2.getClass();
            if (!strLJIIIIZZ2.equals("meet")) {
                if (strLJIIIIZZ2.equals("slice")) {
                    scale = PreserveAspectRatio.Scale.slice;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid preserveAspectRatio definition: ");
                    sb.append(str);
                    throw new SVGParseException(StringBuilderCache.release(sb));
                }
            } else {
                scale = PreserveAspectRatio.Scale.meet;
            }
        } else {
            scale = null;
        }
        abstractC2347411Gnw.LJIIIIZZ = new PreserveAspectRatio(alignment, scale);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0025, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.AbstractC2368821HhN r4, X.C2213001Bcd r5) throws com.lynx.component.svg.parser.SVGParseException {
        /*
            r2 = 0
        L1:
            int r0 = r5.getLength()
            if (r2 >= r0) goto L8e
            java.lang.String r0 = r5.getValue(r2)
            java.lang.String r3 = r0.trim()
            int[] r1 = X.C2369151Hhu.LIZIZ
            java.lang.String r0 = r5.getLocalName(r2)
            com.lynx.component.svg.parser.SVGParser$SVGAttr r0 = com.lynx.component.svg.parser.SVGParser.SVGAttr.fromString(r0)
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 6
            if (r1 == r0) goto L50
            switch(r1) {
                case 19: goto L2f;
                case 20: goto L49;
                case 21: goto L28;
                default: goto L25;
            }
        L25:
            int r2 = r2 + 1
            goto L1
        L28:
            com.lynx.component.svg.parser.SVG$GradientSpread r0 = com.lynx.component.svg.parser.SVG.GradientSpread.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L6b
            r4.LJIIIZ = r0     // Catch: java.lang.IllegalArgumentException -> L6b
            goto L25
        L2f:
            java.lang.String r0 = "objectBoundingBox"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.LJII = r0
            goto L25
        L3c:
            java.lang.String r0 = "userSpaceOnUse"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L86
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.LJII = r0
            goto L25
        L49:
            android.graphics.Matrix r0 = LJIJ(r3)
            r4.LJIIIIZZ = r0
            goto L25
        L50:
            java.lang.String r1 = ""
            java.lang.String r0 = r5.getURI(r2)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L68
            java.lang.String r1 = "http://www.w3.org/1999/xlink"
            java.lang.String r0 = r5.getURI(r2)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
        L68:
            r4.LJIIJ = r3
            goto L25
        L6b:
            com.lynx.component.svg.parser.SVGParseException r2 = new com.lynx.component.svg.parser.SVGParseException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid spreadMethod attribute. \""
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "\" is not a valid value."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L86:
            com.lynx.component.svg.parser.SVGParseException r1 = new com.lynx.component.svg.parser.SVGParseException
            java.lang.String r0 = "Invalid value for attribute gradientUnits"
            r1.<init>(r0)
            throw r1
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.parser.SVGParser.LJ(X.1HhN, X.1Bcd):void");
    }

    public static void LJIIIIZZ(AbstractC2369101Hhp abstractC2369101Hhp, C2213001Bcd c2213001Bcd) throws SVGParseException {
        for (int i = 0; i < c2213001Bcd.getLength(); i++) {
            String strTrim = c2213001Bcd.getValue(i).trim();
            int i2 = C2369151Hhu.LIZIZ[SVGAttr.fromString(c2213001Bcd.getLocalName(i)).ordinal()];
            if (i2 != 7) {
                if (i2 == 57) {
                    C2368791HhK c2368791HhK = new C2368791HhK(strTrim);
                    c2368791HhK.LJIIJJI();
                    float px = UnitUtils.toPx(c2368791HhK.LJIIIIZZ(), 0.0f);
                    c2368791HhK.LJIIJ();
                    float px2 = UnitUtils.toPx(c2368791HhK.LJIIIIZZ(), 0.0f);
                    c2368791HhK.LJIIJ();
                    float px3 = UnitUtils.toPx(c2368791HhK.LJIIIIZZ(), 0.0f);
                    c2368791HhK.LJIIJ();
                    float px4 = UnitUtils.toPx(c2368791HhK.LJIIIIZZ(), 0.0f);
                    if (!Float.isNaN(px) && !Float.isNaN(px2) && !Float.isNaN(px3) && !Float.isNaN(px4)) {
                        if (px3 >= 0.0f) {
                            if (px4 >= 0.0f) {
                                abstractC2369101Hhp.LJIIIZ = new C2338591GZi(px, px2, px3, px4);
                            } else {
                                throw new SVGParseException("Invalid viewBox. height cannot be negative");
                            }
                        } else {
                            throw new SVGParseException("Invalid viewBox. width cannot be negative");
                        }
                    } else {
                        throw new SVGParseException("Invalid viewBox definition - should have four numbers");
                    }
                } else {
                    continue;
                }
            } else {
                LJIIZILJ(abstractC2369101Hhp, strTrim);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.AbstractC2368961Hhb r11, org.xml.sax.Attributes r12) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.parser.SVGParser.LJI(X.1Hhb, org.xml.sax.Attributes):void");
    }

    public final void LIZIZ(String str, String str2, String str3) throws SVGParseException {
        if (this.LIZJ) {
            int i = this.LIZLLL - 1;
            this.LIZLLL = i;
            if (i == 0) {
                this.LIZJ = false;
                return;
            }
            return;
        }
        if (!"http://www.w3.org/2000/svg".equals(str) && !"".equals(str)) {
            return;
        }
        if (str2.length() <= 0) {
            str2 = str3;
        }
        int i2 = C2369151Hhu.LIZ[SVGElem.fromString(str2).ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
            switch (i2) {
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                case 18:
                    break;
                default:
                    return;
            }
        }
        Object obj = this.LIZIZ;
        if (obj != null) {
            this.LIZIZ = ((C2369071Hhm) obj).LIZIZ;
            return;
        }
        throw new SVGParseException(String.format("Unbalanced end element </%s> found", str2));
    }

    public static void LJFF(C2369001Hhf c2369001Hhf, C2213001Bcd c2213001Bcd, String str) throws SVGParseException {
        for (int i = 0; i < c2213001Bcd.getLength(); i++) {
            if (SVGAttr.fromString(c2213001Bcd.getLocalName(i)) == SVGAttr.points) {
                C2368791HhK c2368791HhK = new C2368791HhK(c2213001Bcd.getValue(i));
                ArrayList arrayList = new ArrayList();
                c2368791HhK.LJIIJJI();
                while (!c2368791HhK.LJ()) {
                    float fLJI = c2368791HhK.LJI();
                    if (!Float.isNaN(fLJI)) {
                        c2368791HhK.LJIIJ();
                        float fLJI2 = c2368791HhK.LJI();
                        if (!Float.isNaN(fLJI2)) {
                            c2368791HhK.LJIIJ();
                            arrayList.add(Float.valueOf(fLJI));
                            arrayList.add(Float.valueOf(fLJI2));
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Invalid <");
                            sb.append(str);
                            sb.append("> points attribute. There should be an even number of coordinates.");
                            throw new SVGParseException(StringBuilderCache.release(sb));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Invalid <");
                        sb2.append(str);
                        sb2.append("> points attribute. Non-coordinate content found in list.");
                        throw new SVGParseException(StringBuilderCache.release(sb2));
                    }
                }
                c2369001Hhf.LJIIIIZZ = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    c2369001Hhf.LJIIIIZZ[i2] = ((Float) it.next()).floatValue();
                    i2++;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(com.lynx.component.svg.parser.SVG.Style r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.parser.SVGParser.LJIJJ(com.lynx.component.svg.parser.SVG$Style, java.lang.String, java.lang.String):void");
    }
}
