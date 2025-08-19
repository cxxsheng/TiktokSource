package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card;

import X.AbstractC2204171B8i;
import X.AbstractC2204541B9t;
import X.C1234460i7V;
import X.C1B9M;
import X.C1B9X;
import X.C1B9Y;
import X.C1B9Z;
import X.C1BA1;
import X.C1BA9;
import X.C1BAG;
import X.C1BAK;
import X.C1BAL;
import X.C1BB1;
import X.C1BB2;
import X.C1BB3;
import X.C1BB4;
import X.C1BB5;
import X.C1BB7;
import X.C1BB9;
import X.C1BBC;
import X.C21294018Et;
import X.C2204351B9a;
import X.C2204551B9u;
import X.C2204601B9z;
import X.C2204621BAb;
import X.C2204761BAp;
import X.C2204781BAr;
import X.C2204831BAw;
import X.C2204851BAy;
import X.C2204931BBg;
import X.C2205121BBz;
import X.C2205621BDx;
import X.C404750FnC;
import X.C489701oi;
import X.C608702Iw;
import X.InterfaceC2201071AyU;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.dislike.DislikeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CardConfig {
    public final Set<String> LIZ;
    public final C1B9X LIZIZ;
    public final C2204621BAb LIZJ;
    public final C2204351B9a LIZLLL;
    public final C1BBC LJ;
    public final C1B9Z LJFF;
    public final C1B9Y LJI;
    public final DislikeConfig LJII;
    public final List<AbsCard> LJIIIIZZ;
    public final List<Function0<C2Card>> LJIIIZ;
    public final Map<C1BAG, List<C1B9M>> LJIIJ;
    public final Map<C1BAG, List<AbstractC2204541B9t>> LJIIJJI;
    public final C1BB4 LJIIL;
    public final List<Pair<Function1<C2CardContext, Unit>, Set<String>>> LJIILIIL;
    public final List<Pair<Function1<C2CardContext, Unit>, Function1<Aweme, Boolean>>> LJIILJJIL;
    public final boolean LJIILL;
    public final C2204931BBg LJIILLIIL;
    public final C2205621BDx LJIIZILJ;
    public final boolean LJIJ;
    public final int LJIJI;

    public CardConfig() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardConfig)) {
            return false;
        }
        CardConfig cardConfig = (CardConfig) obj;
        return Intrinsics.areEqual(this.LIZ, cardConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, cardConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, cardConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, cardConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, cardConfig.LJ) && Intrinsics.areEqual(this.LJFF, cardConfig.LJFF) && Intrinsics.areEqual(this.LJI, cardConfig.LJI) && Intrinsics.areEqual(this.LJII, cardConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, cardConfig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, cardConfig.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, cardConfig.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, cardConfig.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, cardConfig.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, cardConfig.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, cardConfig.LJIILJJIL) && this.LJIILL == cardConfig.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, cardConfig.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, cardConfig.LJIIZILJ) && this.LJIJ == cardConfig.LJIJ && this.LJIJI == cardConfig.LJIJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL.hashCode()) * 31;
        C2205621BDx c2205621BDx = this.LJIIZILJ;
        return ((((iHashCode + (c2205621BDx == null ? 0 : c2205621BDx.hashCode())) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + this.LJIJI;
    }

    public final String toString() {
        return "CardConfig(supportCardType=" + this.LIZ + ", coverConfig=" + this.LIZIZ + ", genreConfig=" + this.LIZJ + ", anchorConfig=" + this.LIZLLL + ", reasonConfig=" + this.LJ + ", titleConfig=" + this.LJFF + ", interactiveConfig=" + this.LJI + ", dislikeConfig=" + this.LJII + ", customCards=" + this.LJIIIIZZ + ", archCards=" + this.LJIIIZ + ", sectionPresenterMap=" + this.LJIIJ + ", sectionOperatorMap=" + this.LJIIJJI + ", routeConfig=" + this.LJIIL + ", routeInterceptors=" + this.LJIILIIL + ", filterRouteInterceptors=" + this.LJIILJJIL + ", userNewArchCard=" + this.LJIILL + ", oldCardConfig=" + this.LJIILLIIL + ", suggestWordConfig=" + this.LJIIZILJ + ", useDefaultSkeletonBg=" + this.LJIJ + ", skeletonBgRsc=" + this.LJIJI + ')';
    }

    public static final class Builder {
        public final C2Scene LIZ;
        public Set<String> LIZIZ;
        public C1B9X LIZJ;
        public C2204621BAb LIZLLL;
        public final C2204351B9a LJ;
        public C1BBC LJFF;
        public C1B9Z LJI;
        public C1B9Y LJII;
        public DislikeConfig LJIIIIZZ;
        public final List<AbsCard> LJIIIZ;
        public final List<Function0<C2Card>> LJIIJ;
        public final HashMap<C1BAG, List<C1B9M>> LJIIJJI;
        public final HashMap<C1BAG, List<AbstractC2204541B9t>> LJIIL;
        public final Lazy LJIILIIL;
        public final Lazy LJIILJJIL;
        public final Lazy LJIILL;
        public boolean LJIILLIIL;
        public C1BB4 LJIIZILJ;
        public boolean LJIJ;
        public int LJIJI;
        public final C2204931BBg LJIJJ;

        public final void LJI(Function0<? extends C2Card> card) {
            Intrinsics.checkNotNullParameter(card, "card");
            ((ArrayList) this.LJIIJ).add(card);
        }

        public final void LJIIJ(List<String> cardTypes) {
            Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
            this.LIZIZ = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.toList(cardTypes));
        }

        public final void LJIIIZ(Function1<? super C1BB3, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C1BB3 c1bb3 = new C1BB3();
            builder.invoke(c1bb3);
            this.LJIIZILJ = new C1BB4(c1bb3.LIZJ, c1bb3.LIZ, c1bb3.LIZIZ, c1bb3.LIZLLL);
        }

        public final void LJ(Function1<? super C2204851BAy, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C2204851BAy c2204851BAy = new C2204851BAy();
            builder.invoke(c2204851BAy);
            HashMap<C1BAG, List<C1B9M>> map = this.LJIIJJI;
            C1BA9 c1ba9 = C1BA9.LIZ;
            map.put(c1ba9, c2204851BAy.LIZ.LIZIZ);
            ArrayList<AbstractC2204541B9t> arrayList = c2204851BAy.LIZIZ.LIZ;
            if (arrayList != null) {
                this.LJIIL.put(c1ba9, arrayList);
            }
            boolean z = c2204851BAy.LIZLLL;
            C1234460i7V c1234460i7V = c2204851BAy.LIZJ;
            c1234460i7V.getClass();
            this.LJII = new C1B9Y(z, new C608702Iw(c1234460i7V.LIZ(), null));
        }

        public final void LJFF(Function1<? super C1BB5, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C1BB5 c1bb5 = new C1BB5();
            builder.invoke(c1bb5);
            HashMap<C1BAG, List<C1B9M>> map = this.LJIIJJI;
            C2204761BAp c2204761BAp = C2204761BAp.LIZ;
            map.put(c2204761BAp, c1bb5.LIZ.LIZIZ);
            ArrayList<AbstractC2204541B9t> arrayList = c1bb5.LIZIZ.LIZ;
            if (arrayList != null) {
                this.LJIIL.put(c2204761BAp, arrayList);
            }
            this.LJFF = new C1BBC(c1bb5.LIZJ);
        }

        public final void LJIIJJI(Function1<? super C1BB2, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C1BB2 c1bb2 = new C1BB2();
            builder.invoke(c1bb2);
            HashMap<C1BAG, List<C1B9M>> map = this.LJIIJJI;
            C2204781BAr c2204781BAr = C2204781BAr.LIZ;
            map.put(c2204781BAr, c1bb2.LIZ.LIZIZ);
            ArrayList<AbstractC2204541B9t> arrayList = c1bb2.LIZIZ.LIZ;
            if (arrayList != null) {
                this.LJIIL.put(c2204781BAr, arrayList);
            }
            int i = c1bb2.LIZLLL;
            boolean z = c1bb2.LJ;
            C404750FnC c404750FnC = c1bb2.LIZJ;
            c404750FnC.getClass();
            this.LJI = new C1B9Z(i, z, new C608702Iw(c404750FnC.LIZ(), null));
        }

        public final void LIZJ(Function1<? super DislikeConfig.Builder, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            DislikeConfig.Builder builder2 = new DislikeConfig.Builder(this.LIZ);
            builder.invoke(builder2);
            this.LJIIJJI.put(C1BAK.LIZ, builder2.LIZ.LIZIZ);
            boolean z = builder2.LIZJ;
            boolean z2 = builder2.LIZLLL;
            boolean z3 = builder2.LJ;
            boolean z4 = builder2.LJFF;
            Integer num = builder2.LJI;
            Function1<? super Aweme, Boolean> function1 = builder2.LJII;
            Function2<? super Aweme, ? super InterfaceC2201071AyU, Boolean> function2 = builder2.LJIIIIZZ;
            Function1<? super Aweme, ? extends List<C2205121BBz>> function12 = builder2.LJIIIZ;
            Function1<? super Rect, Unit> function13 = builder2.LJIIL;
            C2Scene c2Scene = builder2.LIZIZ;
            C1BB7 c1bb7 = (C1BB7) C489701oi.LIZIZ(c2Scene.getValue(), C1BB7.class, "feed_back_action_groups", builder2.LJIIJ);
            C2Scene c2Scene2 = builder2.LIZIZ;
            this.LJIIIIZZ = new DislikeConfig(z, z2, z3, z4, num, function1, function2, function12, function13, c1bb7, ((Boolean) C489701oi.LIZIZ(c2Scene2.getValue(), Boolean.class, "c2_action_panel_dismiss_on_back", Boolean.valueOf(builder2.LJIIJJI))).booleanValue());
        }

        public Builder(C2Scene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.LIZ = scene;
            this.LIZIZ = CollectionsKt___CollectionsKt.toMutableSet(C1BB9.LIZ);
            this.LIZJ = new C1B9X();
            int i = 0;
            this.LIZLLL = new C2204621BAb(0);
            this.LJ = new C2204351B9a();
            this.LJFF = new C1BBC(true);
            this.LJI = new C1B9Z(i);
            this.LJII = new C1B9Y(i);
            this.LJIIIIZZ = new DislikeConfig(i);
            this.LJIIIZ = new ArrayList();
            this.LJIIJ = new ArrayList();
            this.LJIIJJI = new HashMap<>();
            this.LJIIL = new HashMap<>();
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(131));
            this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(393));
            this.LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(392));
            this.LJIILLIIL = true;
            this.LJIIZILJ = new C1BB4();
            this.LJIJ = true;
            this.LJIJI = -1;
            this.LJIJJ = new C1BA1().LIZ();
        }

        public final void LIZIZ(Function1<? super C2204831BAw, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C2204831BAw c2204831BAw = new C2204831BAw(this.LIZ);
            builder.invoke(c2204831BAw);
            HashMap<C1BAG, List<C1B9M>> map = this.LJIIJJI;
            C2204551B9u c2204551B9u = C2204551B9u.LIZ;
            map.put(c2204551B9u, c2204831BAw.LIZ.LIZIZ);
            ArrayList<AbstractC2204541B9t> arrayList = c2204831BAw.LIZIZ.LIZ;
            if (arrayList != null) {
                this.LJIIL.put(c2204551B9u, arrayList);
            }
            C2204601B9z c2204601B9z = new C2204601B9z(c2204831BAw.LJFF, c2204831BAw.LJ);
            C2Scene c2Scene = c2204831BAw.LIZLLL;
            boolean zBooleanValue = ((Boolean) C489701oi.LIZIZ(c2Scene.getValue(), Boolean.class, "cover_base_color", Boolean.valueOf(c2204831BAw.LJI))).booleanValue();
            Integer num = (Integer) C489701oi.LIZIZ(c2204831BAw.LIZLLL.getValue(), Integer.class, "cover_sr_scale_type", null);
            C2Scene c2Scene2 = c2204831BAw.LIZLLL;
            boolean zBooleanValue2 = ((Boolean) C489701oi.LIZIZ(c2Scene2.getValue(), Boolean.class, "cover_pre_attach_drawee", Boolean.valueOf(c2204831BAw.LJII))).booleanValue();
            Function1<? super Aweme, ? extends UrlModel> function1 = c2204831BAw.LJIIIIZZ;
            C2Scene c2Scene3 = c2204831BAw.LIZLLL;
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue3 = ((Boolean) C489701oi.LIZIZ(c2Scene3.getValue(), Boolean.class, "cover_show_animation", bool)).booleanValue();
            boolean zBooleanValue4 = ((Boolean) C489701oi.LIZIZ(c2204831BAw.LIZLLL.getValue(), Boolean.class, "cover_heic_thumbnail", bool)).booleanValue();
            boolean zBooleanValue5 = ((Boolean) C489701oi.LIZIZ(c2204831BAw.LIZLLL.getValue(), Boolean.class, "cover_image_crop_opt", bool)).booleanValue();
            HashMap<String, Integer[]> map2 = c2204831BAw.LJIIIZ;
            C21294018Et c21294018Et = c2204831BAw.LIZJ;
            c21294018Et.getClass();
            this.LIZJ = new C1B9X(c2204601B9z, zBooleanValue, num, zBooleanValue2, function1, zBooleanValue3, zBooleanValue4, zBooleanValue5, map2, new C608702Iw(c21294018Et.LIZIZ(), c21294018Et.LIZ()));
        }

        public final void LIZLLL(Function1<? super C1BB1, Unit> builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            C1BB1 c1bb1 = new C1BB1(this.LIZ);
            builder.invoke(c1bb1);
            HashMap<C1BAG, List<C1B9M>> map = this.LJIIJJI;
            C1BAL c1bal = C1BAL.LIZ;
            map.put(c1bal, c1bb1.LIZ.LIZIZ);
            ArrayList<AbstractC2204541B9t> arrayList = c1bb1.LIZIZ.LIZ;
            if (arrayList != null) {
                this.LJIIL.put(c1bal, arrayList);
            }
            C2Scene c2Scene = c1bb1.LIZJ;
            boolean zBooleanValue = ((Boolean) C489701oi.LIZIZ(c2Scene.getValue(), Boolean.class, "show_video_icon", Boolean.valueOf(c1bb1.LIZLLL))).booleanValue();
            C2Scene c2Scene2 = c1bb1.LIZJ;
            boolean zBooleanValue2 = ((Boolean) C489701oi.LIZIZ(c2Scene2.getValue(), Boolean.class, "show_photo_icon", Boolean.valueOf(c1bb1.LJ))).booleanValue();
            C2Scene c2Scene3 = c1bb1.LIZJ;
            boolean zBooleanValue3 = ((Boolean) C489701oi.LIZIZ(c2Scene3.getValue(), Boolean.class, "show_slides_as_video", Boolean.valueOf(c1bb1.LJFF))).booleanValue();
            C2Scene c2Scene4 = c1bb1.LIZJ;
            boolean zBooleanValue4 = ((Boolean) C489701oi.LIZIZ(c2Scene4.getValue(), Boolean.class, "show_video_use_new_icon", Boolean.FALSE)).booleanValue();
            C2Scene c2Scene5 = c1bb1.LIZJ;
            boolean zBooleanValue5 = ((Boolean) C489701oi.LIZIZ(c2Scene5.getValue(), Boolean.class, "show_text_icon", Boolean.valueOf(c1bb1.LJI))).booleanValue();
            C2Scene c2Scene6 = c1bb1.LIZJ;
            this.LIZLLL = new C2204621BAb(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, ((Boolean) C489701oi.LIZIZ(c2Scene6.getValue(), Boolean.class, "show_long_article_icon", Boolean.valueOf(c1bb1.LJII))).booleanValue());
        }

        public final void LIZ(String[] cardTypes, Function0<? extends AbstractC2204171B8i> presenter) {
            Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
            Intrinsics.checkNotNullParameter(presenter, "presenter");
            ((ArrayList) this.LJIILIIL.getValue()).add(TuplesKt.to(presenter, ArraysKt___ArraysKt.toSet(cardTypes)));
        }

        public final void LJII(Function1<? super Aweme, Boolean> function1, Function1<? super C2CardContext, Unit> onClick) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            ((ArrayList) this.LJIILL.getValue()).add(TuplesKt.to(onClick, function1));
        }

        public final void LJIIIIZZ(String[] cardTypes, Function1<? super C2CardContext, Unit> onClick) {
            Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            ((ArrayList) this.LJIILJJIL.getValue()).add(TuplesKt.to(onClick, ArraysKt___ArraysKt.toSet(cardTypes)));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CardConfig(int i) {
        int i2 = 0;
        this(SetsKt__SetsKt.emptySet(), new C1B9X(), new C2204621BAb(0), new C2204351B9a(), new C1BBC(true), new C1B9Z(i2), new C1B9Y(i2), new DislikeConfig(i2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), new C1BB4(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, new C1BA1().LIZ(), null, true, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CardConfig(Set<String> supportCardType, C1B9X coverConfig, C2204621BAb genreConfig, C2204351B9a anchorConfig, C1BBC reasonConfig, C1B9Z titleConfig, C1B9Y interactiveConfig, DislikeConfig dislikeConfig, List<? extends AbsCard> customCards, List<? extends Function0<? extends C2Card>> archCards, Map<C1BAG, ? extends List<C1B9M>> sectionPresenterMap, Map<C1BAG, ? extends List<? extends AbstractC2204541B9t>> sectionOperatorMap, C1BB4 routeConfig, List<? extends Pair<? extends Function1<? super C2CardContext, Unit>, ? extends Set<String>>> routeInterceptors, List<? extends Pair<? extends Function1<? super C2CardContext, Unit>, ? extends Function1<? super Aweme, Boolean>>> filterRouteInterceptors, boolean z, C2204931BBg oldCardConfig, C2205621BDx c2205621BDx, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(supportCardType, "supportCardType");
        Intrinsics.checkNotNullParameter(coverConfig, "coverConfig");
        Intrinsics.checkNotNullParameter(genreConfig, "genreConfig");
        Intrinsics.checkNotNullParameter(anchorConfig, "anchorConfig");
        Intrinsics.checkNotNullParameter(reasonConfig, "reasonConfig");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(interactiveConfig, "interactiveConfig");
        Intrinsics.checkNotNullParameter(dislikeConfig, "dislikeConfig");
        Intrinsics.checkNotNullParameter(customCards, "customCards");
        Intrinsics.checkNotNullParameter(archCards, "archCards");
        Intrinsics.checkNotNullParameter(sectionPresenterMap, "sectionPresenterMap");
        Intrinsics.checkNotNullParameter(sectionOperatorMap, "sectionOperatorMap");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        Intrinsics.checkNotNullParameter(routeInterceptors, "routeInterceptors");
        Intrinsics.checkNotNullParameter(filterRouteInterceptors, "filterRouteInterceptors");
        Intrinsics.checkNotNullParameter(oldCardConfig, "oldCardConfig");
        this.LIZ = supportCardType;
        this.LIZIZ = coverConfig;
        this.LIZJ = genreConfig;
        this.LIZLLL = anchorConfig;
        this.LJ = reasonConfig;
        this.LJFF = titleConfig;
        this.LJI = interactiveConfig;
        this.LJII = dislikeConfig;
        this.LJIIIIZZ = customCards;
        this.LJIIIZ = archCards;
        this.LJIIJ = sectionPresenterMap;
        this.LJIIJJI = sectionOperatorMap;
        this.LJIIL = routeConfig;
        this.LJIILIIL = routeInterceptors;
        this.LJIILJJIL = filterRouteInterceptors;
        this.LJIILL = z;
        this.LJIILLIIL = oldCardConfig;
        this.LJIIZILJ = c2205621BDx;
        this.LJIJ = z2;
        this.LJIJI = i;
    }
}
