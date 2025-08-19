package com.lynx.component.svg.parser;

import X.AbstractC2347881Goh;
import X.AbstractC2368961Hhb;
import X.C1904790zYg;
import X.C2338581GZh;
import X.C2338591GZi;
import X.C2347911Gok;
import X.C2368781HhJ;
import X.C2368801HhL;
import X.C2368981Hhd;
import X.C2369011Hhg;
import X.InterfaceC2369061Hhl;
import android.graphics.Canvas;
import android.graphics.Picture;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public final class SVG {
    public C2368981Hhd LIZ;
    public final Map<String, AbstractC2368961Hhb> LIZIZ = new HashMap();
    public C2338581GZh LIZJ;

    /* loaded from: classes48.dex */
    public enum GradientSpread {
        pad,
        reflect,
        repeat
    }

    public enum Unit {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent,
        rpx,
        rem
    }

    public static class Style implements Cloneable {
        public VectorEffect A;
        public RenderQuality B;
        public long a;
        public AbstractC2347881Goh b;
        public FillRule c;
        public Float d;
        public AbstractC2347881Goh e;
        public Float f;
        public C2368801HhL g;
        public LineCap h;
        public LineJoin i;
        public Float j;
        public C2368801HhL[] k;
        public C2368801HhL l;

        /* renamed from: m, reason: collision with root package name */
        public Float f8284m;
        public C2347911Gok n;
        public Boolean o;
        public C2369011Hhg p;
        public Boolean q;
        public Boolean r;
        public AbstractC2347881Goh s;

        /* renamed from: t, reason: collision with root package name */
        public Float f8285t;
        public String u;
        public FillRule v;
        public AbstractC2347881Goh w;
        public Float x;
        public AbstractC2347881Goh y;
        public Float z;

        /* loaded from: classes42.dex */
        public enum FillRule {
            NonZero,
            EvenOdd
        }

        public enum LineCap {
            Butt,
            Round,
            Square
        }

        public enum LineJoin {
            Miter,
            Round,
            Bevel
        }

        public enum RenderQuality {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* loaded from: classes42.dex */
        public enum VectorEffect {
            None,
            NonScalingStroke
        }

        public final Object clone() {
            Style style = (Style) super.clone();
            C2368801HhL[] c2368801HhLArr = this.k;
            if (c2368801HhLArr != null) {
                style.k = (C2368801HhL[]) c2368801HhLArr.clone();
            }
            return style;
        }

        public static Style LIZ() {
            Style style = new Style();
            style.a = -1L;
            C2347911Gok c2347911Gok = C2347911Gok.b;
            style.b = c2347911Gok;
            FillRule fillRule = FillRule.NonZero;
            style.c = fillRule;
            Float fValueOf = Float.valueOf(1.0f);
            style.d = fValueOf;
            style.e = null;
            style.f = fValueOf;
            style.g = new C2368801HhL();
            style.h = LineCap.Butt;
            style.i = LineJoin.Miter;
            style.j = Float.valueOf(4.0f);
            style.k = null;
            style.l = new C2368801HhL();
            style.f8284m = fValueOf;
            style.n = c2347911Gok;
            Boolean bool = Boolean.TRUE;
            style.o = bool;
            style.p = null;
            style.q = bool;
            style.r = bool;
            style.s = c2347911Gok;
            style.f8285t = fValueOf;
            style.u = null;
            style.v = fillRule;
            style.w = null;
            style.x = fValueOf;
            style.y = null;
            style.z = fValueOf;
            style.A = VectorEffect.None;
            style.B = RenderQuality.auto;
            return style;
        }
    }

    public final C2338591GZi LIZ() {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        float fLIZ;
        Unit unit5;
        C2368981Hhd c2368981Hhd = this.LIZ;
        C2368801HhL c2368801HhL = c2368981Hhd.LJIIL;
        C2368801HhL c2368801HhL2 = c2368981Hhd.LJIILIIL;
        if (c2368801HhL != null && !c2368801HhL.LJIIIZ() && (unit = c2368801HhL.b) != (unit2 = Unit.percent) && unit != (unit3 = Unit.em) && unit != (unit4 = Unit.ex)) {
            C2338581GZh c2338581GZh = this.LIZJ;
            float fLIZ2 = c2368801HhL.LIZ(c2338581GZh.LIZIZ, c2338581GZh.LIZJ);
            if (c2368801HhL2 != null) {
                if (!c2368801HhL2.LJIIIZ() && (unit5 = c2368801HhL2.b) != unit2 && unit5 != unit3 && unit5 != unit4) {
                    C2338581GZh c2338581GZh2 = this.LIZJ;
                    fLIZ = c2368801HhL2.LIZ(c2338581GZh2.LIZIZ, c2338581GZh2.LIZJ);
                } else {
                    return new C2338591GZi(-1.0f, -1.0f, -1.0f, -1.0f);
                }
            } else {
                C2338591GZi c2338591GZi = this.LIZ.LJIIIZ;
                if (c2338591GZi != null) {
                    fLIZ = (c2338591GZi.LIZLLL * fLIZ2) / c2338591GZi.LIZJ;
                } else {
                    fLIZ = fLIZ2;
                }
            }
            return new C2338591GZi(0.0f, 0.0f, fLIZ2, fLIZ);
        }
        return new C2338591GZi(-1.0f, -1.0f, -1.0f, -1.0f);
    }

    public static SVG LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFromString():");
        sb.append(str);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        return new SVGParser().LIZJ(new ByteArrayInputStream(str.getBytes()));
    }

    public final AbstractC2368961Hhb LJFF(String str) {
        String strSubstring;
        if (str == null) {
            return null;
        }
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        String strReplace = str.replace("\\\n", "").replace("\\A", "\n");
        if (strReplace.length() <= 1 || !strReplace.startsWith("#") || (strSubstring = strReplace.substring(1)) == null || strSubstring.length() == 0) {
            return null;
        }
        if (strSubstring.equals(this.LIZ.LIZJ)) {
            return this.LIZ;
        }
        if (((HashMap) this.LIZIZ).containsKey(strSubstring)) {
            return (AbstractC2368961Hhb) ((HashMap) this.LIZIZ).get(strSubstring);
        }
        AbstractC2368961Hhb abstractC2368961HhbLIZIZ = LIZIZ(this.LIZ, strSubstring);
        ((HashMap) this.LIZIZ).put(strSubstring, abstractC2368961HhbLIZIZ);
        return abstractC2368961HhbLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC2368961Hhb LIZIZ(InterfaceC2369061Hhl interfaceC2369061Hhl, String str) {
        AbstractC2368961Hhb abstractC2368961HhbLIZIZ;
        AbstractC2368961Hhb abstractC2368961Hhb = (AbstractC2368961Hhb) interfaceC2369061Hhl;
        if (str.equals(abstractC2368961Hhb.LIZJ)) {
            return abstractC2368961Hhb;
        }
        for (Object obj : interfaceC2369061Hhl.getChildren()) {
            if (obj instanceof AbstractC2368961Hhb) {
                AbstractC2368961Hhb abstractC2368961Hhb2 = (AbstractC2368961Hhb) obj;
                if (str.equals(abstractC2368961Hhb2.LIZJ)) {
                    return abstractC2368961Hhb2;
                }
                if ((obj instanceof InterfaceC2369061Hhl) && (abstractC2368961HhbLIZIZ = LIZIZ((InterfaceC2369061Hhl) obj, str)) != null) {
                    return abstractC2368961HhbLIZIZ;
                }
            }
        }
        return null;
    }

    public final Picture LJ(C2338581GZh c2338581GZh, C1904790zYg c1904790zYg) {
        C2368801HhL c2368801HhL;
        C2338591GZi c2338591GZi;
        this.LIZJ = c2338581GZh;
        C2368981Hhd c2368981Hhd = this.LIZ;
        if (c2368981Hhd == null) {
            LLog.e("SVG", " bad format SVG, rootElement is null");
            return null;
        }
        C2338591GZi c2338591GZi2 = c2368981Hhd.LJIIIZ;
        if (c2338581GZh != null && (c2338591GZi = c2338581GZh.LIZ) != null) {
            return LIZLLL((int) Math.ceil(c2338591GZi.LIZ + c2338591GZi.LIZJ), (int) Math.ceil(c2338591GZi.LIZIZ + c2338591GZi.LIZLLL), c2338581GZh, c1904790zYg);
        }
        C2368801HhL c2368801HhL2 = c2368981Hhd.LJIIL;
        if (c2368801HhL2 != null) {
            Unit unit = c2368801HhL2.b;
            Unit unit2 = Unit.percent;
            if (unit != unit2 && (c2368801HhL = c2368981Hhd.LJIILIIL) != null && c2368801HhL.b != unit2) {
                return LIZLLL((int) Math.ceil(c2368801HhL2.LIZ(c2338581GZh.LIZIZ, c2338581GZh.LIZJ)), (int) Math.ceil(this.LIZ.LJIILIIL.LIZ(c2338581GZh.LIZIZ, c2338581GZh.LIZJ)), c2338581GZh, c1904790zYg);
            }
            if (c2338591GZi2 != null) {
                return LIZLLL((int) Math.ceil(c2368801HhL2.LIZ(c2338581GZh.LIZIZ, c2338581GZh.LIZJ)), (int) Math.ceil((c2338591GZi2.LIZLLL * r1) / c2338591GZi2.LIZJ), c2338581GZh, c1904790zYg);
            }
        }
        C2368801HhL c2368801HhL3 = c2368981Hhd.LJIILIIL;
        if (c2368801HhL3 != null && c2338591GZi2 != null) {
            return LIZLLL((int) Math.ceil((c2338591GZi2.LIZJ * r2) / c2338591GZi2.LIZLLL), (int) Math.ceil(c2368801HhL3.LIZ(c2338581GZh.LIZIZ, c2338581GZh.LIZJ)), c2338581GZh, c1904790zYg);
        }
        return LIZLLL(512, 512, c2338581GZh, c1904790zYg);
    }

    public final Picture LIZLLL(int i, int i2, C2338581GZh c2338581GZh, C1904790zYg c1904790zYg) {
        this.LIZJ = c2338581GZh;
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        if (c2338581GZh != null) {
            if (c2338581GZh.LIZ == null) {
                c2338581GZh = new C2338581GZh(c2338581GZh);
            }
            C2368781HhJ c2368781HhJ = new C2368781HhJ(canvasBeginRecording, c2338581GZh.LIZIZ, c1904790zYg);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beforeRenderDocument(),  svg hasCode:");
            sb.append(this);
            LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
            c2368781HhJ.LJJIIJ(this, c2338581GZh);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AfterRenderDocument(),svg hasCode:");
            sb2.append(this);
            LLog.i("lynx_UISvg", StringBuilderCache.release(sb2));
            picture.endRecording();
            return picture;
        }
        c2338581GZh = new C2338581GZh(14.0f, 14.0f);
        c2338581GZh.LIZ = new C2338591GZi(0.0f, 0.0f, i, i2);
        C2368781HhJ c2368781HhJ2 = new C2368781HhJ(canvasBeginRecording, c2338581GZh.LIZIZ, c1904790zYg);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("beforeRenderDocument(),  svg hasCode:");
        sb3.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb3));
        c2368781HhJ2.LJJIIJ(this, c2338581GZh);
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("AfterRenderDocument(),svg hasCode:");
        sb22.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb22));
        picture.endRecording();
        return picture;
    }
}
