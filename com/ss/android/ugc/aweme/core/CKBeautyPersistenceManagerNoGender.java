package com.ss.android.ugc.aweme.core;

import X.C1391640mD1;
import X.C1391680mD5;
import X.C1391850mDM;
import X.C1392060mDh;
import X.InterfaceC1392220mDx;
import X.InterfaceC1392280mE3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class CKBeautyPersistenceManagerNoGender extends C1392060mDh {
    public final String LIZJ;
    public final InterfaceC1392220mDx LIZLLL;
    public final InterfaceC1392280mE3 LJ;
    public final Lazy LJFF;

    public final BeautyCategoryGender LJIILIIL() {
        return (BeautyCategoryGender) this.LJFF.getValue();
    }

    @Override // X.C1392060mDh
    public final void LJIIJJI(C1391680mD5 category, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.LJIIJJI(category, gender);
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_beauty_mode_tag");
        this.LIZLLL.setString(StringBuilderCache.release(sb), category.LIZ.LIZIZ);
    }

    @Override // X.C1392060mDh, X.InterfaceC1392160mDr
    public final String LIZ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        String str = this.LIZJ;
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_beauty_for_album_beauty_tag_");
        sb.append(resourceId);
        String strRelease = StringBuilderCache.release(sb);
        String string = this.LIZLLL.getString(strRelease);
        if (string.length() == 0 && 1 != 0) {
            String strLIZ = super.LIZ(LJIILIIL(), itemBeauty);
            if (strLIZ == null) {
                return null;
            }
            this.LIZLLL.setString(strRelease, strLIZ);
            return strLIZ;
        }
        return string;
    }

    @Override // X.C1392060mDh, X.InterfaceC1392160mDr
    public final String LIZIZ(BeautyCategoryGender gender, String modeId) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_beauty_for_mode_tag_opti");
        String string = this.LIZLLL.getString(StringBuilderCache.release(sb));
        if (string.length() == 0 && 1 != 0) {
            String str2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("common_selected_beauty_for_mode_tag_");
            sb2.append(modeId);
            String strRelease = StringBuilderCache.release(sb2);
            String string2 = this.LIZLLL.getString(strRelease);
            if (string2.length() == 0) {
                String strLIZIZ = super.LIZIZ(LJIILIIL(), modeId);
                if (strLIZIZ == null) {
                    return null;
                }
                this.LIZLLL.setString(strRelease, strLIZIZ);
                return strLIZIZ;
            }
            return string2;
        }
        return string;
    }

    @Override // X.C1392060mDh, X.InterfaceC1392160mDr
    public final String LIZJ(BeautyCategoryGender gender, C1391640mD1 itemBeauty) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        String str = this.LIZJ;
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_item_for_collection_when_none_style_");
        sb.append(resourceId);
        String strRelease = StringBuilderCache.release(sb);
        String string = this.LIZLLL.getString(strRelease);
        if (string.length() == 0 && 1 != 0) {
            String strLIZJ = super.LIZJ(LJIILIIL(), itemBeauty);
            if (strLIZJ == null) {
                return null;
            }
            this.LIZLLL.setString(strRelease, strLIZJ);
            return strLIZJ;
        }
        return string;
    }

    @Override // X.C1392060mDh, X.InterfaceC1392160mDr
    public final float LIZLLL(C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZJ;
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_item_value_when_none_style_");
        sb.append(resourceId);
        Float fValueOf = Float.valueOf(this.LIZLLL.getFloat(StringBuilderCache.release(sb)));
        if (fValueOf.floatValue() == -1.0f && !(!true)) {
            Float fValueOf2 = Float.valueOf(super.LIZLLL(itemBeauty, LJIILIIL()));
            if (fValueOf2.floatValue() == -1.0f) {
                return -1.0f;
            }
            float fFloatValue = fValueOf2.floatValue();
            LJIIIIZZ(itemBeauty, LJIILIIL(), fFloatValue);
            return fFloatValue;
        }
        return fValueOf.floatValue();
    }

    @Override // X.C1392060mDh, X.InterfaceC1392160mDr
    public final float LJFF(C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = this.LIZJ;
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_item_beauty_value_tag_");
        sb.append(resourceId);
        Float fValueOf = Float.valueOf(this.LIZLLL.getFloat(StringBuilderCache.release(sb)));
        if (fValueOf.floatValue() == -1.0f && !(!true)) {
            Float fValueOf2 = Float.valueOf(super.LJFF(itemBeauty, LJIILIIL()));
            if (fValueOf2.floatValue() == -1.0f) {
                return -1.0f;
            }
            float fFloatValue = fValueOf2.floatValue();
            LJII(itemBeauty, LJIILIIL(), fFloatValue);
            return fFloatValue;
        }
        return fValueOf.floatValue();
    }

    @Override // X.C1392060mDh
    public final void LJII(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.LJII(itemBeauty, gender, f);
        String str = this.LIZJ;
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_item_beauty_value_tag_");
        sb.append(resourceId);
        this.LIZLLL.setFloat(StringBuilderCache.release(sb), f);
    }

    @Override // X.C1392060mDh
    public final void LJIIIIZZ(C1391640mD1 itemBeauty, BeautyCategoryGender gender, float f) {
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.LJIIIIZZ(itemBeauty, gender, f);
        String str = this.LIZJ;
        String resourceId = itemBeauty.LIZ.getResourceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_item_value_when_none_style_");
        sb.append(resourceId);
        this.LIZLLL.setFloat(StringBuilderCache.release(sb), f);
    }

    @Override // X.C1392060mDh
    public final void LJIIJ(C1391640mD1 collection, C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.LJIIJ(collection, itemBeauty, gender);
        String resourceId = collection.LIZ.getResourceId();
        if (StringsKt__StringsKt.isBlank(resourceId)) {
            return;
        }
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_beauty_for_album_beauty_tag_");
        sb.append(resourceId);
        this.LIZLLL.setString(StringBuilderCache.release(sb), itemBeauty.LIZ.getResourceId());
    }

    @Override // X.C1392060mDh
    public final void LJIIL(C1391640mD1 collection, C1391640mD1 itemBeauty, BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.LJIIL(collection, itemBeauty, gender);
        String resourceId = collection.LIZ.getResourceId();
        if (StringsKt__StringsKt.isBlank(resourceId)) {
            return;
        }
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_item_for_collection_when_none_style_");
        sb.append(resourceId);
        this.LIZLLL.setString(StringBuilderCache.release(sb), itemBeauty.LIZ.getResourceId());
    }

    @Override // X.C1392060mDh
    public final void LJIIIZ(C1391640mD1 c1391640mD1, C1391680mD5 mode, BeautyCategoryGender gender) {
        String resourceId;
        Effect effect;
        String resourceId2;
        Effect effect2;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.LJIIIZ(c1391640mD1, mode, gender);
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("common_selected_beauty_for_mode_tag_opti");
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1392220mDx interfaceC1392220mDx = this.LIZLLL;
        String str2 = "";
        if (c1391640mD1 == null || (effect2 = c1391640mD1.LIZ) == null || (resourceId = effect2.getResourceId()) == null) {
            resourceId = "";
        }
        interfaceC1392220mDx.setString(strRelease, resourceId);
        String str3 = mode.LIZ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("common_selected_beauty_for_mode_tag_");
        sb2.append(str3);
        String strRelease2 = StringBuilderCache.release(sb2);
        InterfaceC1392220mDx interfaceC1392220mDx2 = this.LIZLLL;
        if (c1391640mD1 != null && (effect = c1391640mD1.LIZ) != null && (resourceId2 = effect.getResourceId()) != null) {
            str2 = resourceId2;
        }
        interfaceC1392220mDx2.setString(strRelease2, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKBeautyPersistenceManagerNoGender(String key, InterfaceC1392220mDx beautyKeva, InterfaceC1392280mE3 context, C1391850mDM abBeautyConfig) {
        super(key, beautyKeva);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(beautyKeva, "beautyKeva");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(abBeautyConfig, "abBeautyConfig");
        this.LIZJ = key;
        this.LIZLLL = beautyKeva;
        this.LJ = context;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 235));
    }
}
