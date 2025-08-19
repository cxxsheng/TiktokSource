package com.bytedance.android.livesdk.widgetdescriptor.template;

import X.C1567305y8;
import X.C1633506La;
import X.C1633606Lb;
import X.C1634506Lk;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.template.TemplateLogger;
import com.bytedance.android.livesdk.widgetdescriptor.template.utils.TemplateDataOperator;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveTemplateContext implements ITemplateContext {
    public final Room LIZ;
    public final C1567305y8 LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // com.bytedance.android.live.core.tetris.template.ITemplateContext
    public final boolean canUseTemplate() {
        return LIZ();
    }

    public final boolean LIZ() {
        return ((Boolean) this.LJI.getValue()).booleanValue();
    }

    public final C1633506La LIZIZ() {
        return (C1633506La) this.LJFF.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.template.ITemplateContext
    public final boolean isTemplateComponentSwitchOpen(String funcId) {
        Intrinsics.checkNotNullParameter(funcId, "funcId");
        if (LIZ() && LIZIZ().LIZJ(funcId)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.template.ITemplateContext
    public final boolean canTemplateElementLoad(String funcId) {
        C1633606Lb c1633606Lb;
        Intrinsics.checkNotNullParameter(funcId, "funcId");
        if (!LIZ()) {
            return false;
        }
        C1633506La c1633506LaLIZIZ = LIZIZ();
        c1633506LaLIZIZ.getClass();
        TemplateDataOperator templateDataOperator = c1633506LaLIZIZ.LIZIZ;
        templateDataOperator.getClass();
        if (templateDataOperator.LIZ) {
            c1633606Lb = (C1633606Lb) templateDataOperator.LIZIZ.getValue();
        } else {
            c1633606Lb = (C1633606Lb) templateDataOperator.LIZJ.getValue();
        }
        if (!c1633606Lb.LIZIZ.contains(funcId) || !c1633506LaLIZIZ.LIZJ(funcId)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.template.ITemplateContext
    public final boolean hasFuncId(String funcId) {
        C1633606Lb c1633606Lb;
        Intrinsics.checkNotNullParameter(funcId, "funcId");
        C1633506La c1633506LaLIZIZ = LIZIZ();
        c1633506LaLIZIZ.getClass();
        TemplateDataOperator templateDataOperator = c1633506LaLIZIZ.LIZIZ;
        templateDataOperator.getClass();
        if (templateDataOperator.LIZ) {
            c1633606Lb = (C1633606Lb) templateDataOperator.LIZIZ.getValue();
        } else {
            c1633606Lb = (C1633606Lb) templateDataOperator.LIZJ.getValue();
        }
        return c1633606Lb.LIZIZ.contains(funcId);
    }

    @Override // com.bytedance.android.live.core.tetris.template.ITemplateContext
    public final boolean needHideOldElement(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        if (LIZ()) {
            C1633506La c1633506LaLIZIZ = LIZIZ();
            c1633506LaLIZIZ.getClass();
            if (c1633506LaLIZIZ.LIZ(elementType).LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("old element hide, element_tag = ");
                sb.append(elementType.getTag());
                TemplateLogger.log(StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.template.ITemplateContext
    public final ElementConstraint.Anchor replaceAnchorIfNeed(ElementConstraint.Anchor origin) {
        ContainerType containerType;
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (LIZ()) {
            C1633506La c1633506LaLIZIZ = LIZIZ();
            ElementType elementType = origin.getAnchorType();
            c1633506LaLIZIZ.getClass();
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            if (c1633506LaLIZIZ.LIZ(elementType).LIZ) {
                C1633506La c1633506LaLIZIZ2 = LIZIZ();
                c1633506LaLIZIZ2.getClass();
                C1634506Lk c1634506LkLIZ = c1633506LaLIZIZ2.LIZ(origin.getAnchorType());
                if (c1634506LkLIZ.LIZ && (containerType = c1634506LkLIZ.LIZIZ) != null) {
                    Intrinsics.checkNotNull(containerType);
                    return new ElementConstraint.Anchor(containerType);
                }
                return origin;
            }
            return origin;
        }
        return origin;
    }

    public LiveTemplateContext(DataCenter dataCenter, Room room, C1567305y8 layerContext) {
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZ = room;
        this.LIZIZ = layerContext;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LIZJ = zBooleanValue;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 503));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, BuildConfig.VERSION_CODE));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 502));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 501));
    }
}
