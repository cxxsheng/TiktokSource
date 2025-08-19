package com.bytedance.kmp.aweme;

import X.C366690EJc;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TabSettingStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final BrandTabStruct LIZIZ;
    public final EnterpriseTabStruct LIZJ;
    public final AggregationTabStruct LIZLLL;
    public final PrivateTabStruct LJ;
    public final ShopTabStruct LJFF;
    public final ShowVarietyTabStruct LJI;

    public static final class Companion {
        public final KSerializer<TabSettingStruct> serializer() {
            return C366690EJc.LIZ;
        }
    }

    public TabSettingStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public TabSettingStruct(int i, Boolean bool, BrandTabStruct brandTabStruct, EnterpriseTabStruct enterpriseTabStruct, AggregationTabStruct aggregationTabStruct, PrivateTabStruct privateTabStruct, ShopTabStruct shopTabStruct, ShowVarietyTabStruct showVarietyTabStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366690EJc.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = brandTabStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = enterpriseTabStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = aggregationTabStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = privateTabStruct;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = shopTabStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = showVarietyTabStruct;
        }
    }
}
