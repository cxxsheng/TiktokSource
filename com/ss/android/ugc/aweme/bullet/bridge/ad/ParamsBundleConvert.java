package com.ss.android.ugc.aweme.bullet.bridge.ad;

import X.C1545410qD2;
import X.C1545420qD3;
import X.C1548480qHz;
import X.C1548490qI0;
import X.C1548500qI1;
import X.C1548510qI2;
import X.C1548520qI3;
import X.C1549160qJ5;
import X.C1550010qKS;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ParamsBundleConvert {
    public final IBulletContainer LIZ;
    public final ContainerType LIZIZ;
    public final AdExtraParamsBundle LIZJ;
    public final C1548480qHz LIZLLL;
    public final C1548490qI0 LJ;
    public final int LJFF;
    public final boolean LJI;
    public final String LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContainerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContainerType[] $VALUES;
        public static final ContainerType BULLET_LYNX;
        public static final ContainerType BULLET_WEB;
        public static final ContainerType NONE;
        public static final ContainerType RIFLE_LYNX;
        public static final ContainerType RIFLE_WEB;
        public static final ContainerType SIF_LYNX;
        public static final ContainerType SIF_WEB;

        public static EnumEntries<ContainerType> getEntries() {
            return $ENTRIES;
        }

        public static ContainerType[] values() {
            return (ContainerType[]) $VALUES.clone();
        }

        static {
            ContainerType containerType = new ContainerType("RIFLE_WEB", 0);
            RIFLE_WEB = containerType;
            ContainerType containerType2 = new ContainerType("RIFLE_LYNX", 1);
            RIFLE_LYNX = containerType2;
            ContainerType containerType3 = new ContainerType("SIF_WEB", 2);
            SIF_WEB = containerType3;
            ContainerType containerType4 = new ContainerType("SIF_LYNX", 3);
            SIF_LYNX = containerType4;
            ContainerType containerType5 = new ContainerType("BULLET_WEB", 4);
            BULLET_WEB = containerType5;
            ContainerType containerType6 = new ContainerType("BULLET_LYNX", 5);
            BULLET_LYNX = containerType6;
            ContainerType containerType7 = new ContainerType("NONE", 6);
            NONE = containerType7;
            ContainerType[] containerTypeArr = {containerType, containerType2, containerType3, containerType4, containerType5, containerType6, containerType7};
            $VALUES = containerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr);
        }

        public static ContainerType valueOf(String str) {
            return (ContainerType) Enum.valueOf(ContainerType.class, str);
        }

        public ContainerType(String str, int i) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.bullet.bridge.ad.ParamsBundleConvert$ContainerType r0 = r2.LIZIZ
            int[] r1 = X.C1550010qKS.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            java.lang.String r1 = "webTitle"
            switch(r0) {
                case 1: goto L38;
                case 2: goto L38;
                case 3: goto L25;
                case 4: goto L25;
                case 5: goto L12;
                case 6: goto L12;
                default: goto Lf;
            }
        Lf:
            java.lang.String r0 = ""
        L11:
            return r0
        L12:
            X.0qI0 r0 = r2.LJ
            if (r0 == 0) goto Lf
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r0.LJJI
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L4a
        L21:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto Lf
        L25:
            com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle r0 = r2.LIZJ
            if (r0 == 0) goto Lf
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r0.LJIILIIL
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L4a
        L34:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto Lf
        L38:
            X.0qHz r0 = r2.LIZLLL
            if (r0 == 0) goto Lf
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r0.LJJIIJ
            if (r0 != 0) goto L44
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto Lf
        L44:
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
        L4a:
            if (r0 != 0) goto L11
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.ad.ParamsBundleConvert.LIZ():java.lang.String");
    }

    public ParamsBundleConvert(IBulletContainer iBulletContainer) {
        ISchemaModel kitModel;
        AdExtraParamsBundle adExtraParamsBundle;
        AdExtraParamsBundle adExtraParamsBundle2;
        C1548480qHz c1548480qHz;
        C1548480qHz c1548480qHz2;
        C1548490qI0 c1548490qI0;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        C1548490qI0 c1548490qI02;
        SchemaModelUnion schemaModelUnion;
        this.LIZ = iBulletContainer;
        ContainerType containerType = ContainerType.NONE;
        this.LIZIZ = containerType;
        String value = null;
        if (iBulletContainer != null && (schemaModelUnion = iBulletContainer.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if (kitModel instanceof C1548510qI2) {
            this.LIZIZ = ContainerType.SIF_LYNX;
            if (iBulletContainer != null) {
                c1548490qI02 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class);
            } else {
                c1548490qI02 = null;
            }
            this.LJ = c1548490qI02;
        } else if (kitModel instanceof C1545420qD3) {
            this.LIZIZ = ContainerType.SIF_WEB;
            if (iBulletContainer != null) {
                c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class);
            } else {
                c1548490qI0 = null;
            }
            this.LJ = c1548490qI0;
        } else if (kitModel instanceof C1548500qI1) {
            this.LIZIZ = ContainerType.RIFLE_LYNX;
            if (iBulletContainer != null) {
                c1548480qHz2 = (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
            } else {
                c1548480qHz2 = null;
            }
            this.LIZLLL = c1548480qHz2;
        } else if (kitModel instanceof C1545410qD2) {
            this.LIZIZ = ContainerType.RIFLE_WEB;
            if (iBulletContainer != null) {
                c1548480qHz = (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
            } else {
                c1548480qHz = null;
            }
            this.LIZLLL = c1548480qHz;
        } else if (kitModel instanceof C1548520qI3) {
            this.LIZIZ = ContainerType.BULLET_LYNX;
            if (iBulletContainer != null) {
                adExtraParamsBundle2 = (AdExtraParamsBundle) iBulletContainer.extraSchemaModelOfType(AdExtraParamsBundle.class);
            } else {
                adExtraParamsBundle2 = null;
            }
            this.LIZJ = adExtraParamsBundle2;
        } else if (kitModel instanceof C1549160qJ5) {
            this.LIZIZ = ContainerType.BULLET_WEB;
            if (iBulletContainer != null) {
                adExtraParamsBundle = (AdExtraParamsBundle) iBulletContainer.extraSchemaModelOfType(AdExtraParamsBundle.class);
            } else {
                adExtraParamsBundle = null;
            }
            this.LIZJ = adExtraParamsBundle;
        } else {
            this.LIZIZ = containerType;
        }
        boolean zBooleanValue = false;
        switch (C1550010qKS.LIZ[this.LIZIZ.ordinal()]) {
            case 1:
            case 2:
                C1548480qHz c1548480qHz3 = this.LIZLLL;
                if (c1548480qHz3 != null) {
                    IntegerParam integerParam = c1548480qHz3.LJJIJ;
                    if (integerParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkMode");
                    } else {
                        Integer value2 = integerParam.getValue();
                        iIntValue3 = value2 != null ? value2.intValue() : 0;
                    }
                }
                this.LJFF = iIntValue3;
                C1548480qHz c1548480qHz4 = this.LIZLLL;
                if (c1548480qHz4 != null) {
                    BooleanParam booleanParam = c1548480qHz4.LJJIJLIJ;
                    if (booleanParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
                    } else {
                        Boolean value3 = booleanParam.getValue();
                        if (value3 != null) {
                            zBooleanValue = value3.booleanValue();
                        }
                    }
                }
                this.LJI = zBooleanValue;
                C1548480qHz c1548480qHz5 = this.LIZLLL;
                if (c1548480qHz5 != null) {
                    StringParam stringParam = c1548480qHz5.LJJJ;
                    if (stringParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("secondPagePreloadChannelPrefix");
                    } else {
                        value = stringParam.getValue();
                    }
                }
                this.LJII = value;
                break;
            case 3:
            case 4:
                AdExtraParamsBundle adExtraParamsBundle3 = this.LIZJ;
                if (adExtraParamsBundle3 != null) {
                    IntegerParam integerParam2 = adExtraParamsBundle3.LJIIZILJ;
                    if (integerParam2 != null) {
                        Integer value4 = integerParam2.getValue();
                        iIntValue2 = value4 != null ? value4.intValue() : 0;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("linkMode");
                    }
                }
                this.LJFF = iIntValue2;
                AdExtraParamsBundle adExtraParamsBundle4 = this.LIZJ;
                if (adExtraParamsBundle4 != null) {
                    BooleanParam booleanParam2 = adExtraParamsBundle4.LJIJ;
                    if (booleanParam2 != null) {
                        Boolean value5 = booleanParam2.getValue();
                        if (value5 != null) {
                            zBooleanValue = value5.booleanValue();
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
                    }
                }
                this.LJI = zBooleanValue;
                AdExtraParamsBundle adExtraParamsBundle5 = this.LIZJ;
                if (adExtraParamsBundle5 != null) {
                    StringParam stringParam2 = adExtraParamsBundle5.LJJ;
                    if (stringParam2 != null) {
                        value = stringParam2.getValue();
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("secondPagePreloadChannelPrefix");
                    }
                }
                this.LJII = value;
                break;
            case 5:
            case 6:
                C1548490qI0 c1548490qI03 = this.LJ;
                if (c1548490qI03 != null) {
                    IntegerParam integerParam3 = c1548490qI03.LJJIIJ;
                    if (integerParam3 != null) {
                        Integer value6 = integerParam3.getValue();
                        iIntValue = value6 != null ? value6.intValue() : 0;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("linkMode");
                    }
                }
                this.LJFF = iIntValue;
                C1548490qI0 c1548490qI04 = this.LJ;
                if (c1548490qI04 != null) {
                    BooleanParam booleanParam3 = c1548490qI04.LJJIJIIJI;
                    if (booleanParam3 != null) {
                        Boolean value7 = booleanParam3.getValue();
                        if (value7 != null) {
                            zBooleanValue = value7.booleanValue();
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
                    }
                }
                this.LJI = zBooleanValue;
                C1548490qI0 c1548490qI05 = this.LJ;
                if (c1548490qI05 != null) {
                    StringParam stringParam3 = c1548490qI05.LJJIJL;
                    if (stringParam3 != null) {
                        value = stringParam3.getValue();
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("secondPagePreloadChannelPrefix");
                    }
                }
                this.LJII = value;
                break;
        }
    }
}
