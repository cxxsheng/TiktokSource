package com.ss.android.ugc.aweme.sticker.generic.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes2.dex */
public abstract class GenericEffectCategoryModel {
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static final class ADVGenericEffectCategoryModel extends GenericEffectCategoryModel {
        public final EffectCategoryModel LJFF;

        public final EffectCategoryModel getCategoryModel() {
            return this.LJFF;
        }

        public final int hashCode() {
            return Objects.hash(this.LJFF);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("GenericEffectCategoryModel$ADVGenericEffectCategoryModel:%s", this.LJFF);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ADVGenericEffectCategoryModel)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((ADVGenericEffectCategoryModel) obj).LJFF}, new Object[]{this.LJFF});
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ADVGenericEffectCategoryModel(EffectCategoryModel categoryModel) {
            String str;
            List<String> url_list;
            Intrinsics.checkNotNullParameter(categoryModel, "categoryModel");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(categoryModel.getId());
            String name = categoryModel.getName();
            String key = categoryModel.getKey();
            UrlModel icon = categoryModel.getIcon();
            if (icon != null && (url_list = icon.getUrl_list()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
            } else {
                str = null;
            }
            categoryModel.getIcon();
            super(longOrNull, name, key, str, categoryModel.getExtra(), 32);
            this.LJFF = categoryModel;
        }
    }

    public Long getId() {
        return this.LIZ;
    }

    public final String getKey() {
        return this.LIZJ;
    }

    public String getName() {
        return this.LIZIZ;
    }

    public GenericEffectCategoryModel(Long l, String str, String str2, String str3, String str4, int i) {
        l = (i & 1) != 0 ? null : l;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
