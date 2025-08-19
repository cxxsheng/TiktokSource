package com.bytedance.android.livesdk.livecommerce.promotion.card;

import X.C0OIG;
import X.C0OJX;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.utils.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class IPromotionUIConfig {
    public static final Companion Companion = new Companion();
    public static final Lazy<C0OIG> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(172));
    public static final Lazy<C0OIG> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(173));

    public static final class Design {

        @SerializedName("bg_color")
        public final String LIZ;

        @SerializedName("radius")
        public final float[] LIZIZ;

        @SerializedName("font_size")
        public final float LIZJ;

        @SerializedName("font_sp")
        public final boolean LIZLLL;

        @SerializedName("font_weight")
        public final int LJ;

        @SerializedName("font_color")
        public final String LJFF;

        @SerializedName("line_spacing_extra")
        public final float LJI;

        @SerializedName("drawable_scale")
        public final float LJII;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Design(bgColor=");
            sb.append(this.LIZ);
            sb.append(", radius=");
            sb.append(Arrays.toString(this.LIZIZ));
            sb.append(", fontSize=");
            sb.append(this.LIZJ);
            sb.append(", fontUseSp=");
            sb.append(this.LIZLLL);
            sb.append(", fontWeight=");
            sb.append(this.LJ);
            sb.append(", fontColor=");
            sb.append(this.LJFF);
            sb.append(", lineSpacingExtra=");
            sb.append(this.LJI);
            sb.append(", drawableScale=");
            sb.append(this.LJII);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBgColor() {
            return this.LIZ;
        }

        public final float getDrawableScale() {
            return this.LJII;
        }

        public final String getFontColor() {
            return this.LJFF;
        }

        public final float getFontSize() {
            return this.LIZJ;
        }

        public final boolean getFontUseSp() {
            return this.LIZLLL;
        }

        public final int getFontWeight() {
            return this.LJ;
        }

        public final float getLineSpacingExtra() {
            return this.LJI;
        }

        public final float[] getRadius() {
            return this.LIZIZ;
        }

        public Design() {
            this(null, null, 0.0f, true, 0, null, 0.0f, 1.0f);
        }

        public final int hashCode() {
            int iHashCode;
            int iHashCode2;
            int i;
            String str = this.LIZ;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode * 31;
            float[] fArr = this.LIZIZ;
            if (fArr != null) {
                iHashCode2 = Arrays.hashCode(fArr);
            } else {
                iHashCode2 = 0;
            }
            int iFloatToIntBits = (((i2 + iHashCode2) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
            if (this.LIZLLL) {
                i = 1231;
            } else {
                i = 1237;
            }
            int i3 = (((iFloatToIntBits + i) * 31) + this.LJ) * 31;
            String str2 = this.LJFF;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            return ((((i3 + iHashCode3) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII);
        }

        public static Design LIZ(Design design) {
            return new Design(null, design.LIZIZ, design.LIZJ, design.LIZLLL, design.LJ, design.LJFF, design.LJI, design.LJII);
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(Design.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig.Design");
            Design design = (Design) obj;
            if (!Intrinsics.areEqual(this.LIZ, design.LIZ)) {
                return false;
            }
            float[] fArr = this.LIZIZ;
            if (fArr != null) {
                float[] fArr2 = design.LIZIZ;
                if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                    return false;
                }
            } else if (design.LIZIZ != null) {
                return false;
            }
            if (this.LIZJ != design.LIZJ || this.LIZLLL != design.LIZLLL || this.LJ != design.LJ || this.LJI != design.LJI || this.LJII != design.LJII) {
                return false;
            }
            return Intrinsics.areEqual(this.LJFF, design.LJFF);
        }

        public Design(String str, float[] fArr, float f, boolean z, int i, String str2, float f2, float f3) {
            this.LIZ = str;
            this.LIZIZ = fArr;
            this.LIZJ = f;
            this.LIZLLL = z;
            this.LJ = i;
            this.LJFF = str2;
            this.LJI = f2;
            this.LJII = f3;
        }
    }

    public static final class Layout {

        @SerializedName("width")
        public final int LIZ;

        @SerializedName("height")
        public final int LIZIZ;

        @SerializedName("top_padding")
        public final Integer LIZJ;

        @SerializedName("right_padding")
        public final Integer LIZLLL;

        @SerializedName("bottom_padding")
        public final Integer LJ;

        @SerializedName("left_padding")
        public final Integer LJFF;

        @SerializedName("top_margin")
        public final Integer LJI;

        @SerializedName("right_margin")
        public final Integer LJII;

        @SerializedName("bottom_margin")
        public final Integer LJIIIIZZ;

        @SerializedName("left_margin")
        public final Integer LJIIIZ;

        @SerializedName("left_to_left")
        public final PromotionCardModuleName LJIIJ;

        @SerializedName("left_to_right")
        public final PromotionCardModuleName LJIIJJI;

        @SerializedName("right_to_left")
        public final PromotionCardModuleName LJIIL;

        @SerializedName("right_to_right")
        public final PromotionCardModuleName LJIILIIL;

        @SerializedName("top_to_top")
        public final PromotionCardModuleName LJIILJJIL;

        @SerializedName("top_to_bottom")
        public final PromotionCardModuleName LJIILL;

        @SerializedName("bottom_to_top")
        public final PromotionCardModuleName LJIILLIIL;

        @SerializedName("bottom_to_bottom")
        public final PromotionCardModuleName LJIIZILJ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Layout) {
                return CheckNpe.checkEqual(((Layout) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("IPromotionUIConfig$Layout:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public final PromotionCardModuleName getBottomToBottom() {
            return this.LJIIZILJ;
        }

        public final PromotionCardModuleName getBottomToTop() {
            return this.LJIILLIIL;
        }

        public final int getHeight() {
            return this.LIZIZ;
        }

        public final PromotionCardModuleName getLeftToLeft() {
            return this.LJIIJ;
        }

        public final PromotionCardModuleName getLeftToRight() {
            return this.LJIIJJI;
        }

        public final Integer getMarginBottom() {
            return this.LJIIIIZZ;
        }

        public final Integer getMarginLeft() {
            return this.LJIIIZ;
        }

        public final Integer getMarginRight() {
            return this.LJII;
        }

        public final Integer getMarginTop() {
            return this.LJI;
        }

        public final Integer getPaddingBottom() {
            return this.LJ;
        }

        public final Integer getPaddingLeft() {
            return this.LJFF;
        }

        public final Integer getPaddingRight() {
            return this.LIZLLL;
        }

        public final Integer getPaddingTop() {
            return this.LIZJ;
        }

        public final PromotionCardModuleName getRightToLeft() {
            return this.LJIIL;
        }

        public final PromotionCardModuleName getRightToRight() {
            return this.LJIILIIL;
        }

        public final PromotionCardModuleName getTopToBottom() {
            return this.LJIILL;
        }

        public final PromotionCardModuleName getTopToTop() {
            return this.LJIILJJIL;
        }

        public final int getWidth() {
            return this.LIZ;
        }

        public Layout() {
            this(0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public final boolean needClearConstraint(Map<PromotionCardModuleName, Integer> moduleIdMap) {
            Intrinsics.checkNotNullParameter(moduleIdMap, "moduleIdMap");
            PromotionCardModuleName promotionCardModuleName = this.LJIIJ;
            if (promotionCardModuleName == null || moduleIdMap.get(promotionCardModuleName) == null) {
                PromotionCardModuleName promotionCardModuleName2 = this.LJIIJJI;
                if (promotionCardModuleName2 == null || moduleIdMap.get(promotionCardModuleName2) == null) {
                    PromotionCardModuleName promotionCardModuleName3 = this.LJIIL;
                    if (promotionCardModuleName3 == null || moduleIdMap.get(promotionCardModuleName3) == null) {
                        PromotionCardModuleName promotionCardModuleName4 = this.LJIILIIL;
                        if (promotionCardModuleName4 == null || moduleIdMap.get(promotionCardModuleName4) == null) {
                            PromotionCardModuleName promotionCardModuleName5 = this.LJIILJJIL;
                            if (promotionCardModuleName5 == null || moduleIdMap.get(promotionCardModuleName5) == null) {
                                PromotionCardModuleName promotionCardModuleName6 = this.LJIILL;
                                if (promotionCardModuleName6 == null || moduleIdMap.get(promotionCardModuleName6) == null) {
                                    PromotionCardModuleName promotionCardModuleName7 = this.LJIILLIIL;
                                    if (promotionCardModuleName7 == null || moduleIdMap.get(promotionCardModuleName7) == null) {
                                        PromotionCardModuleName promotionCardModuleName8 = this.LJIIZILJ;
                                        if (promotionCardModuleName8 != null && moduleIdMap.get(promotionCardModuleName8) != null) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }

        public Layout(int i, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, PromotionCardModuleName promotionCardModuleName, PromotionCardModuleName promotionCardModuleName2, PromotionCardModuleName promotionCardModuleName3, PromotionCardModuleName promotionCardModuleName4, PromotionCardModuleName promotionCardModuleName5, PromotionCardModuleName promotionCardModuleName6, PromotionCardModuleName promotionCardModuleName7, PromotionCardModuleName promotionCardModuleName8) {
            this.LIZ = i;
            this.LIZIZ = i2;
            this.LIZJ = num;
            this.LIZLLL = num2;
            this.LJ = num3;
            this.LJFF = num4;
            this.LJI = num5;
            this.LJII = num6;
            this.LJIIIIZZ = num7;
            this.LJIIIZ = num8;
            this.LJIIJ = promotionCardModuleName;
            this.LJIIJJI = promotionCardModuleName2;
            this.LJIIL = promotionCardModuleName3;
            this.LJIILIIL = promotionCardModuleName4;
            this.LJIILJJIL = promotionCardModuleName5;
            this.LJIILL = promotionCardModuleName6;
            this.LJIILLIIL = promotionCardModuleName7;
            this.LJIIZILJ = promotionCardModuleName8;
        }

        public static Layout copy$default(Layout layout, int i, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, PromotionCardModuleName promotionCardModuleName, PromotionCardModuleName promotionCardModuleName2, PromotionCardModuleName promotionCardModuleName3, PromotionCardModuleName promotionCardModuleName4, PromotionCardModuleName promotionCardModuleName5, PromotionCardModuleName promotionCardModuleName6, PromotionCardModuleName promotionCardModuleName7, PromotionCardModuleName promotionCardModuleName8, int i3, Object obj) {
            PromotionCardModuleName promotionCardModuleName9 = promotionCardModuleName8;
            PromotionCardModuleName promotionCardModuleName10 = promotionCardModuleName7;
            PromotionCardModuleName promotionCardModuleName11 = promotionCardModuleName3;
            PromotionCardModuleName promotionCardModuleName12 = promotionCardModuleName2;
            PromotionCardModuleName promotionCardModuleName13 = promotionCardModuleName;
            Integer num9 = num8;
            PromotionCardModuleName promotionCardModuleName14 = promotionCardModuleName6;
            Integer num10 = num7;
            Integer num11 = num6;
            Integer num12 = num5;
            Integer num13 = num4;
            PromotionCardModuleName promotionCardModuleName15 = promotionCardModuleName5;
            Integer num14 = num3;
            Integer num15 = num2;
            Integer num16 = num;
            PromotionCardModuleName promotionCardModuleName16 = promotionCardModuleName4;
            int i4 = i2;
            int i5 = i;
            if ((i3 & 1) != 0) {
                i5 = layout.LIZ;
            }
            if ((i3 & 2) != 0) {
                i4 = layout.LIZIZ;
            }
            if ((i3 & 4) != 0) {
                num16 = layout.LIZJ;
            }
            if ((i3 & 8) != 0) {
                num15 = layout.LIZLLL;
            }
            if ((i3 & 16) != 0) {
                num14 = layout.LJ;
            }
            if ((i3 & 32) != 0) {
                num13 = layout.LJFF;
            }
            if ((i3 & 64) != 0) {
                num12 = layout.LJI;
            }
            if ((i3 & 128) != 0) {
                num11 = layout.LJII;
            }
            if ((i3 & 256) != 0) {
                num10 = layout.LJIIIIZZ;
            }
            if ((i3 & 512) != 0) {
                num9 = layout.LJIIIZ;
            }
            if ((i3 & 1024) != 0) {
                promotionCardModuleName13 = layout.LJIIJ;
            }
            if ((i3 & 2048) != 0) {
                promotionCardModuleName12 = layout.LJIIJJI;
            }
            if ((i3 & 4096) != 0) {
                promotionCardModuleName11 = layout.LJIIL;
            }
            if ((i3 & 8192) != 0) {
                promotionCardModuleName16 = layout.LJIILIIL;
            }
            if ((i3 & 16384) != 0) {
                promotionCardModuleName15 = layout.LJIILJJIL;
            }
            if ((32768 & i3) != 0) {
                promotionCardModuleName14 = layout.LJIILL;
            }
            if ((65536 & i3) != 0) {
                promotionCardModuleName10 = layout.LJIILLIIL;
            }
            if ((i3 & 131072) != 0) {
                promotionCardModuleName9 = layout.LJIIZILJ;
            }
            layout.getClass();
            Integer num17 = num15;
            Integer num18 = num14;
            return new Layout(i5, i4, num16, num17, num18, num13, num12, num11, num10, num9, promotionCardModuleName13, promotionCardModuleName12, promotionCardModuleName11, promotionCardModuleName16, promotionCardModuleName15, promotionCardModuleName14, promotionCardModuleName10, promotionCardModuleName9);
        }
    }

    public static final class Style {

        @SerializedName("design")
        public final Design LIZ;

        @SerializedName("visibility")
        public final int LIZIZ;

        @SerializedName("layout")
        public final Layout LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Style)) {
                return false;
            }
            Style style = (Style) obj;
            return Intrinsics.areEqual(this.LIZ, style.LIZ) && this.LIZIZ == style.LIZIZ && Intrinsics.areEqual(this.LIZJ, style.LIZJ);
        }

        public final int hashCode() {
            Design design = this.LIZ;
            int iHashCode = (((design == null ? 0 : design.hashCode()) * 31) + this.LIZIZ) * 31;
            Layout layout = this.LIZJ;
            return iHashCode + (layout != null ? layout.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Style(design=");
            sb.append(this.LIZ);
            sb.append(", visibility=");
            sb.append(this.LIZIZ);
            sb.append(", layout=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Design getDesign() {
            return this.LIZ;
        }

        public final Layout getLayout() {
            return this.LIZJ;
        }

        public final int getVisibility() {
            return this.LIZIZ;
        }

        public Style() {
            this(null, -1, null);
        }

        public final Boolean isVisibility() {
            int i = this.LIZIZ;
            if (i != 0) {
                if (i != 1) {
                    return null;
                }
                return Boolean.FALSE;
            }
            return Boolean.TRUE;
        }

        public Style(Design design, int i, Layout layout) {
            this.LIZ = design;
            this.LIZIZ = i;
            this.LIZJ = layout;
        }

        public static Style copy$default(Style style, Design design, int i, Layout layout, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                design = style.LIZ;
            }
            if ((i2 & 2) != 0) {
                i = style.LIZIZ;
            }
            if ((i2 & 4) != 0) {
                layout = style.LIZJ;
            }
            style.getClass();
            return new Style(design, i, layout);
        }
    }

    public static final class Companion {
        public static C0OIG LIZ() {
            return IPromotionUIConfig.LIZ.getValue();
        }

        public static C0OIG LIZIZ(String jsonStr) {
            Object obj;
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JSONObject jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(jsonStr);
                if (jSONObjectOrNull != null) {
                    Iterator<String> itKeys = jSONObjectOrNull.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            objCreateFailure = (Style) GsonHelper.get().fromJson(jSONObjectOrNull.optString(next), Style.class);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro17.car.ipr1", "pauiconmod", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Style style = (Style) objCreateFailure;
                        if (style != null) {
                            C0OJX c0ojx = PromotionCardModuleName.Companion;
                            Intrinsics.checkNotNull(next);
                            c0ojx.getClass();
                            linkedHashMap.put(C0OJX.LIZ(next), style);
                        }
                    }
                } else {
                    Companion companion = IPromotionUIConfig.Companion;
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere("UI config of promotion card cannot be parsed.");
                }
                Result.m1866constructorimpl(linkedHashMap);
                obj = linkedHashMap;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.pro17.car.ipr1", "pauiconmod", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                obj = objCreateFailure2;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            if (thM1869exceptionOrNullimpl != null) {
                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            Map map = (Map) obj2;
            if (map == null) {
                return null;
            }
            return new C0OIG(map);
        }
    }
}
