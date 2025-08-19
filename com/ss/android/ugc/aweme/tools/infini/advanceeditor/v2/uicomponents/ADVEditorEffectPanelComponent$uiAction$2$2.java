package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C1826210xVw;
import X.C1G59;
import X.C718060RzN;
import X.InterfaceC724950SPa;
import X.InterfaceC725530SRg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.EffectPanelMode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$2(Object obj) {
        super(0, obj, ADVEditorEffectPanelComponent.class, "cancel", "cancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String name;
        String effectId;
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        Effect effectNi1 = aDVEditorEffectPanelComponent.z0().ni1();
        aDVEditorEffectPanelComponent.we(false);
        String name2 = null;
        if (aDVEditorEffectPanelComponent.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorEffectPanelComponent$cancel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1826210xVw) obj).LIZJ;
            }
        }).getValue() == EffectPanelMode.REPLACE_EFFECT) {
            InterfaceC724950SPa interfaceC724950SPaU0 = aDVEditorEffectPanelComponent.u0();
            BottomBarMenu bottomBarMenu = (BottomBarMenu) aDVEditorEffectPanelComponent.u0().tN().getValue();
            if (bottomBarMenu == null) {
                bottomBarMenu = BottomBarMenu.GRAPHIC_EFFECT;
            }
            interfaceC724950SPaU0.Pr(bottomBarMenu, null);
        } else {
            aDVEditorEffectPanelComponent.u0().Pr(BottomBarMenu.EFFECT, null);
        }
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[cancel] current name:");
        if (effectNi1 != null) {
            name = effectNi1.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" id:");
        if (effectNi1 != null) {
            effectId = effectNi1.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
        InterfaceC725530SRg interfaceC725530SRgA0 = aDVEditorEffectPanelComponent.A0();
        GenericEffectCategoryModel currentCategoryModel = aDVEditorEffectPanelComponent.x0().fp0().getCurrentCategoryModel();
        if (currentCategoryModel != null) {
            name2 = currentCategoryModel.getName();
        }
        interfaceC725530SRgA0.dk0(effectNi1, name2);
    }
}
