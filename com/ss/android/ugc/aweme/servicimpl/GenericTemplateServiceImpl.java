package com.ss.android.ugc.aweme.servicimpl;

import com.ss.android.ugc.aweme.services.template.IGenericTemplateService;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;

/* loaded from: classes5.dex */
public final class GenericTemplateServiceImpl implements IGenericTemplateService {
    public static volatile GenericTemplateServiceImpl LIZ;

    public static GenericTemplateServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (GenericTemplateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GenericTemplateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.template.IGenericTemplateService
    public final String getTemplateTypeMobStr(int i, boolean z, Integer num) {
        Long lValueOf;
        if (num != null) {
            lValueOf = Long.valueOf(num.intValue());
        } else {
            lValueOf = null;
        }
        return GenericTemplateExtKt.LJ(z, i, lValueOf);
    }
}
