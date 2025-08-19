package com.ss.android.ugc.aweme.sticker.util;

import X.C699860RQn;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GenericTemplateExtKt {
    public static final boolean isGenericTemplate(Effect effect) {
        return effect instanceof GenericTemplate;
    }

    public static final boolean isEffectTypeOfGenericTemplate(int i) {
        if (GenericTemplateType.LokiEffect.getIndex() == i) {
            return true;
        }
        return false;
    }

    public static final GenericTemplate toGenericTemplate(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (effect instanceof GenericTemplate) {
            return (GenericTemplate) effect;
        }
        return null;
    }

    public static final boolean isEffectTypeOfGenericTemplate(Integer num) {
        int index = GenericTemplateType.LokiEffect.getIndex();
        if (num != null && index == num.intValue()) {
            return true;
        }
        return false;
    }

    public static final boolean isPixelImageTemplateTypeOfGeneric(CKGenericTemplateModel cKGenericTemplateModel) {
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        return isPixelImageTypeOfGenericTemplate(Integer.valueOf((int) cKGenericTemplateModel.getType()));
    }

    public static final boolean isPixelImageTypeOfGenericTemplate(Integer num) {
        int index = GenericTemplateType.PixelImageTemplate.getIndex();
        if (num != null && index == num.intValue()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Integer num) {
        int index = GenericTemplateType.Xingtu.getIndex();
        if (num == null || index != num.intValue()) {
            int index2 = GenericTemplateType.Vimo.getIndex();
            if (num == null || index2 != num.intValue()) {
                int index3 = GenericTemplateType.PixelPlastic.getIndex();
                if (num != null && index3 == num.intValue()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean isEffectTypeOfGenericTemplate(Effect effect) {
        int type;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            type = (int) genericTemplateModel.getType();
        } else {
            type = -1;
        }
        return isEffectTypeOfGenericTemplate(type);
    }

    public static final boolean isPixelImageTemplateTypeOfGeneric(Effect effect) {
        int type;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            type = (int) genericTemplateModel.getType();
        } else {
            type = -1;
        }
        return isPixelImageTypeOfGenericTemplate(Integer.valueOf(type));
    }

    public static final boolean isTemplateTypeOfGeneric(Effect effect) {
        int type;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            type = (int) genericTemplateModel.getType();
        } else {
            type = -1;
        }
        return LIZIZ(Integer.valueOf(type));
    }

    public static final String toGenericTemplateMvType(int i) {
        if (i == GenericTemplateType.None.getIndex()) {
            return "none";
        }
        if (i == GenericTemplateType.LokiEffect.getIndex()) {
            return "loki_effect";
        }
        if (i == GenericTemplateType.Xingtu.getIndex()) {
            return "xingtu_mv";
        }
        if (i == GenericTemplateType.Vimo.getIndex()) {
            return "jianying_mv";
        }
        if (i == GenericTemplateType.PixelPlastic.getIndex()) {
            return "xiangsu_mv";
        }
        if (i == GenericTemplateType.PixelImageTemplate.getIndex()) {
            return "pic_xiangsu_mv";
        }
        return "default";
    }

    public static final String LIZLLL(int i, boolean z) {
        if (z) {
            if (i == GenericTemplateType.None.getIndex()) {
                return "";
            }
            if (i == GenericTemplateType.PixelPlastic.getIndex()) {
                return "xiangsu_mv";
            }
            if (i == GenericTemplateType.PixelImageTemplate.getIndex()) {
                return "pic_xiangsu_mv";
            }
            return "jianying_mv";
        }
        return toGenericTemplateMvType(i);
    }

    public static final String LIZJ(int i, Long l) {
        if (i == GenericTemplateType.None.getIndex()) {
            return "none";
        }
        if (i == GenericTemplateType.LokiEffect.getIndex()) {
            return "loki_effect";
        }
        if (i == GenericTemplateType.Xingtu.getIndex()) {
            return "xingtu_mv";
        }
        if (i == GenericTemplateType.Vimo.getIndex()) {
            return "jianying_mv";
        }
        if (i == GenericTemplateType.PixelPlastic.getIndex()) {
            long type = GenericTemplateSubType.MusicBeat.getType();
            if (l != null && l.longValue() == type) {
                return "music_mv";
            }
            return "xiangsu_mv";
        }
        if (i == GenericTemplateType.PixelImageTemplate.getIndex()) {
            return "pic_xiangsu_mv";
        }
        return "default";
    }

    public static final String LJ(boolean z, int i, Long l) {
        if (z) {
            if (i == GenericTemplateType.None.getIndex()) {
                return "";
            }
            if (i == GenericTemplateType.PixelPlastic.getIndex()) {
                long type = GenericTemplateSubType.MusicBeat.getType();
                if (l != null && l.longValue() == type) {
                    return "music_mv";
                }
                return "xiangsu_mv";
            }
            if (i == GenericTemplateType.PixelImageTemplate.getIndex()) {
                return "pic_xiangsu_mv";
            }
            return "jianying_mv";
        }
        return LIZJ(i, l);
    }

    public static final Float LIZ(GenericTemplate genericTemplate, float f, float f2) {
        Integer numValueOf;
        Object obj;
        Map<String, Object> business_data;
        String extra = null;
        if (genericTemplate == null) {
            return null;
        }
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            numValueOf = Integer.valueOf((int) genericTemplateModel.getType());
        } else {
            numValueOf = null;
        }
        if (isEffectTypeOfGenericTemplate(numValueOf)) {
            float fLIZ = C699860RQn.LIZ(f, genericTemplate.getExtra());
            if (fLIZ == f) {
                CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    extra = genericTemplateModel2.getExtra();
                }
                fLIZ = C699860RQn.LIZ(f, extra);
            }
            return Float.valueOf(fLIZ);
        }
        CKGenericTemplateModel genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel3 != null && (business_data = genericTemplateModel3.getBusiness_data()) != null) {
            obj = business_data.get(MiPushMessage.KEY_EXTRA);
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            extra = (String) obj;
        }
        return Float.valueOf(C699860RQn.LIZ(f2, extra));
    }
}
