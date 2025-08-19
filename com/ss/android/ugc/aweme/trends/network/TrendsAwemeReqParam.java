package com.ss.android.ugc.aweme.trends.network;

import X.AbstractC1338910kpy;
import X.C02O2;
import X.C1031303ts;
import X.C1334720kjD;
import X.C1334740kjF;
import X.C1334750kjG;
import X.C1338970kq4;
import X.C1AC5;
import X.C1AC6;
import X.C1AC7;
import X.C1AC8;
import X.C1AC9;
import X.C1ACA;
import X.C1ACB;
import X.C1ACC;
import X.C621202Nr;
import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* loaded from: classes22.dex */
public final class TrendsAwemeReqParam extends AbstractC1338910kpy implements C02O2 {
    public static final C1334720kjD LJIJJ;
    public static final /* synthetic */ KProperty<Object>[] LJIJJLI;
    public static final Lazy<TrendsAwemeReqParam> LJIL;
    public static final Lazy<List<String>> LJJ;
    public final /* synthetic */ C621202Nr LJIILJJIL;
    public final C1338970kq4 LJIILL;
    public final C1338970kq4 LJIILLIIL;
    public final C1338970kq4 LJIIZILJ;
    public final C1338970kq4 LJIJ;
    public final C1338970kq4 LJIJI;

    public TrendsAwemeReqParam() {
        this(0);
    }

    @Override // X.C02O2
    public final Object LIZIZ(Object v, String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        return this.LJIILJJIL.LIZIZ(v, k, type);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0kjD] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(TrendsAwemeReqParam.class, "originalItem", "getOriginalItem()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(TrendsAwemeReqParam.class, "rhapRetrieverNames", "getRhapRetrieverNames()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(TrendsAwemeReqParam.class, "cursor", "getCursor()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TrendsAwemeReqParam.class, "count", "getCount()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TrendsAwemeReqParam.class, "insertItemIds", "getInsertItemIds()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TrendsAwemeReqParam.class, "videoCoverShrink", "getVideoCoverShrink()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(TrendsAwemeReqParam.class, "trendsOuterGameId", "getTrendsOuterGameId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(TrendsAwemeReqParam.class, "trendsOuterMapId", "getTrendsOuterMapId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        LJIJJLI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5};
        LJIJJ = new Object() { // from class: X.0kjD
        };
        LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(693));
        LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(694));
    }

    public /* synthetic */ TrendsAwemeReqParam(int i) {
        this(new LinkedHashMap());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsAwemeReqParam(Map<String, Object> map) {
        String strLIZ;
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
        this.LJIILJJIL = C621202Nr.LIZ;
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
        int i = C1AC8.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4("original_item", orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJIILL = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
        int i2 = C1AC9.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("rhap_retriever_names", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJIILLIIL = c1338970kq42;
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Long.class);
        int i3 = C1AC5.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    if (LIZJ("cursor", orCreateKotlinClass3) == null) {
                        LIZ(0L, "cursor", orCreateKotlinClass3);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(0L, "cursor", orCreateKotlinClass3);
            }
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("cursor", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJIIZILJ = c1338970kq43;
        C1334750kjG c1334750kjG = C1334740kjF.LIZ;
        Integer numValueOf = Integer.valueOf(c1334750kjG.LIZLLL());
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i4 = C1AC6.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    if (LIZJ("count", orCreateKotlinClass4) == null) {
                        LIZ(numValueOf, "count", orCreateKotlinClass4);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(numValueOf, "count", orCreateKotlinClass4);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("count", orCreateKotlinClass4));
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
        int i5 = C1ACA.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("insert_item_ids", orCreateKotlinClass5));
        if (c1334750kjG.LIZJ()) {
            strLIZ = C1031303ts.LIZ();
        } else {
            strLIZ = null;
        }
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
        int i6 = C1AC7.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    if (strLIZ != null && LIZJ("video_cover_shrink", orCreateKotlinClass6) == null) {
                        LIZ(strLIZ, "video_cover_shrink", orCreateKotlinClass6);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (strLIZ != null) {
                LIZ(strLIZ, "video_cover_shrink", orCreateKotlinClass6);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("video_cover_shrink", orCreateKotlinClass6));
        PropertyInitMode propertyInitMode7 = this.LIZ;
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(String.class);
        int i7 = C1ACB.LIZ[propertyInitMode7.ordinal()];
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("trends_outer_game_id", orCreateKotlinClass7);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJIJ = c1338970kq44;
        PropertyInitMode propertyInitMode8 = this.LIZ;
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
        int i8 = C1ACC.LIZ[propertyInitMode8.ordinal()];
        if (i8 != 1 && i8 != 2 && i8 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4("trends_outer_map_id", orCreateKotlinClass8);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIJI = c1338970kq45;
    }
}
