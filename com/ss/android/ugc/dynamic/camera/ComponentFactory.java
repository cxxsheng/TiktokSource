package com.ss.android.ugc.dynamic.camera;

import X.C0RFJ;
import X.C1391150mCE;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C700910RUo;
import X.InterfaceC1394160mH5;
import X.InterfaceC697230RGk;
import com.bytedance.creativex.recorder.beauty.CKCoreBeautyComponent;
import com.bytedance.creativex.recorder.beauty.RecordBeautyLogicComponent;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ComponentFactory {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0RFJ] */
    public static C0RFJ LIZJ(final ObjectContainer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(LivePhotoEditExperiments.DEFAULT);
        return new StickerCoreLogicComponent<InterfaceC697230RGk>(aFLambdaS371S0000000_16, it) { // from class: X.0RFJ

            /* renamed from: J, reason: collision with root package name */
            public final C0RFJ f2065J;

            @Override // com.bytedance.als.LogicComponent
            public final InterfaceC383470Ety getApiComponent() {
                return this.f2065J;
            }

            {
                Intrinsics.checkNotNullParameter(it, "diContainer");
                this.f2065J = this;
            }
        };
    }

    public static CKCoreBeautyComponent LIZIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return new CKCoreBeautyComponent(new C1391850mDM(0, true, true, 2, true, true, true, false, false, false, false, false, false, false, false, false, false, ToolRecordUnifyDeleteEffectFile.LIZ(2), false, false, false, false, null, false, -16842258, 1), new C1391890mDQ(AFLambdaS305S0000000_9.get$arr$(816), null, "composer1", BeautyGsonUtils.LIZ(), null, 50), new C1391150mCE(null, null, null, null, null, null, false, false, 255), diContainer);
    }

    public static RecordBeautyLogicComponent LIZ(DynamicVideoRecordActivity context, ObjectContainer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(context, "context");
        BeautyContext beautyContext = BeautyContext.INSTANCE;
        beautyContext.setIsInDouyinRegion(true);
        beautyContext.setContext(context);
        RecordBeautyLogicComponent recordBeautyLogicComponent = new RecordBeautyLogicComponent(it, true, new ALambdaS847S0100000_16(it, 1108), AFLambdaS371S0000000_16.get$arr$(499), new InterfaceC1394160mH5() { // from class: X.0RUp
            @Override // X.InterfaceC1394160mH5
            public final void LIZ() {
            }

            @Override // X.InterfaceC1394160mH5
            public final void LIZIZ() {
            }
        }, C700910RUo.LIZ, null, AFLambdaS383S0000000_25.get$arr$(620));
        recordBeautyLogicComponent.zL0();
        return recordBeautyLogicComponent;
    }
}
