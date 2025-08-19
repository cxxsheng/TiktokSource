package com.bytedance.kmp.aweme;

import X.C0EMM;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CategoryGroup {
    public static final Companion Companion = new Companion();
    public final FrontendCategoryStruct LIZ;
    public final FrontendCategoryStruct LIZIZ;
    public final FrontendCategoryStruct LIZJ;

    public static final class Companion {
        public final KSerializer<CategoryGroup> serializer() {
            return C0EMM.LIZ;
        }
    }

    public CategoryGroup() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public CategoryGroup(int i, FrontendCategoryStruct frontendCategoryStruct, FrontendCategoryStruct frontendCategoryStruct2, FrontendCategoryStruct frontendCategoryStruct3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = frontendCategoryStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = frontendCategoryStruct2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = frontendCategoryStruct3;
        }
    }
}
