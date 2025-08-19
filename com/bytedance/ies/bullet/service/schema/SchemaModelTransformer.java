package com.bytedance.ies.bullet.service.schema;

import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SchemaModelTransformer {
    public static final SchemaModelTransformer INSTANCE = new SchemaModelTransformer();

    public final void transform(BDXContainerModel containerModel) {
        Intrinsics.checkNotNullParameter(containerModel, "containerModel");
        if (!containerModel.LIZIZ().isSet()) {
            UIColorParam uIColorParam = containerModel.LJIILIIL;
            if (uIColorParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingBgColorOld");
                uIColorParam = null;
            }
            Intrinsics.checkNotNullParameter(uIColorParam, "<set-?>");
            containerModel.LIZIZ = uIColorParam;
        }
    }

    public final void transform(BDXPageModel pageModel) {
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        if (!pageModel.isAdjustPan().isSet()) {
            pageModel.setAdjustPan(pageModel.getEnableImmersionKeyboardControl());
        }
        if (pageModel.getStatusBarBgColor().isSet()) {
            pageModel.setStatusBarColor(pageModel.getStatusBarBgColor());
        }
        if (!pageModel.getStatusFontMode().isSet()) {
            pageModel.setStatusFontMode(pageModel.getStatusFontDark());
        }
        if (!pageModel.getTransStatusBar().isSet()) {
            pageModel.setTransStatusBar(pageModel.getShouldFullScreen());
        }
        if (Intrinsics.areEqual(pageModel.getTransStatusBar().getValue(), Boolean.TRUE)) {
            pageModel.setHideNavBar(pageModel.getTransStatusBar());
        }
    }

    public static void LIZ(BulletContext bulletContext, ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        if (bulletContext.getSchemaModelUnion().LIZIZ != null) {
            return;
        }
        BDXContainerModel bDXContainerModel = (BDXContainerModel) com.bytedance.ies.bullet.service.sdk.SchemaService.Companion.getInstance().generateSchemaModel(schemaData, BDXContainerModel.class);
        if (bDXContainerModel != null) {
            INSTANCE.transform(bDXContainerModel);
        }
        bulletContext.getSchemaModelUnion().LIZIZ = bDXContainerModel;
    }

    public static void LIZIZ(BulletContext bulletContext, ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        if (bulletContext.getSchemaModelUnion().LIZJ != null) {
            return;
        }
        BDXPageModel bDXPageModel = (BDXPageModel) com.bytedance.ies.bullet.service.sdk.SchemaService.Companion.getInstance().generateSchemaModel(schemaData, BDXPageModel.class);
        if (bDXPageModel != null) {
            INSTANCE.transform(bDXPageModel);
        }
        bulletContext.getSchemaModelUnion().LIZJ = bDXPageModel;
    }
}
