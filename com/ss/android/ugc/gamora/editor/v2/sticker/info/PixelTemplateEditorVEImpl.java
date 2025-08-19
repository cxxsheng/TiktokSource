package com.ss.android.ugc.gamora.editor.v2.sticker.info;

import X.C733160Sid;
import X.C733190Sig;
import X.InterfaceC735020Sld;
import X.InterfaceC737490Spc;
import Y.AConsumerS104S0100000_17;
import android.graphics.RectF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PixelTemplateEditorVEImpl extends InfoStickerEditorVEImpl implements InterfaceC735020Sld {
    public final PublishSubject<C733160Sid> A;
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> B;
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> C;

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl, X.InterfaceC734980SlZ
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LIZLLL() {
        return this.C;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl, X.InterfaceC734980SlZ
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LJIJ() {
        return this.B;
    }

    @Override // X.InterfaceC735020Sld
    public final int LJIIL() {
        return ABManager.getInstance().getIntValue(true, "note_multi_slot_template_magnetic_distance", 31744, 5);
    }

    @Override // X.InterfaceC735020Sld
    public final float LJIIJ(String packUuid, String slotUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        return LJIJJ().getEditor().LJJZZI(packUuid, slotUuid);
    }

    @Override // X.InterfaceC735020Sld
    public final float LJIIJJI(String packUuid, String slotUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        return LJIJJ().getEditor().LJJJJLI(packUuid, slotUuid);
    }

    @Override // X.InterfaceC735020Sld
    public final void V2(String stickerUuid, String packUuid) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InterfaceC737490Spc interfaceC737490SpcLJIIJ = LJIJJ().LJIIJ();
        if (interfaceC737490SpcLJIIJ != null) {
            interfaceC737490SpcLJIIJ.V2(stickerUuid, packUuid);
        }
    }

    @Override // X.InterfaceC735020Sld
    public final RectF LJ(String packUuid, String slotUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        float[] fArrLJIL = LJIJJ().getEditor().LJIL(packUuid, slotUuid);
        return new RectF(fArrLJIL[0], fArrLJIL[3], fArrLJIL[2], fArrLJIL[1]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelTemplateEditorVEImpl(ObjectContainer diContainer, FragmentActivity activity) {
        super(diContainer, activity);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PublishSubject<C733160Sid> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.A = publishSubjectCreate;
        publishSubjectCreate.throttleWithTimeout(1L, TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(324), 38));
        this.B = new Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.PixelTemplateEditorVEImpl$singleFingerSticker$1
            {
                super(11);
            }

            @Override // kotlin.jvm.functions.Function11
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, String str2) {
                C733190Sig c733190Sig;
                BaseSticker sticker = baseSticker;
                num.intValue();
                String stickerUuid = str;
                f.floatValue();
                f2.floatValue();
                float fFloatValue = f3.floatValue();
                float fFloatValue2 = f4.floatValue();
                float fFloatValue3 = f5.floatValue();
                float fFloatValue4 = f6.floatValue();
                boolean zBooleanValue = bool.booleanValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                if (str3 != null) {
                    PixelTemplateEditorVEImpl pixelTemplateEditorVEImpl = this.this$0;
                    pixelTemplateEditorVEImpl.LJIJJ().getEditor();
                    pixelTemplateEditorVEImpl.LJIJI(sticker, str3, zBooleanValue);
                    pixelTemplateEditorVEImpl.LJJ(str3, stickerUuid, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, zBooleanValue);
                    if (zBooleanValue && (sticker instanceof C733190Sig) && (c733190Sig = (C733190Sig) sticker) != null) {
                        pixelTemplateEditorVEImpl.LJIL(c733190Sig, fFloatValue3, fFloatValue4);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.C = new Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.PixelTemplateEditorVEImpl$twoFingersSticker$1
            {
                super(11);
            }

            @Override // kotlin.jvm.functions.Function11
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, String str2) {
                C733190Sig c733190Sig;
                BaseSticker sticker = baseSticker;
                num.intValue();
                String stickerUuid = str;
                f.floatValue();
                f2.floatValue();
                float fFloatValue = f3.floatValue();
                float fFloatValue2 = f4.floatValue();
                float fFloatValue3 = f5.floatValue();
                float fFloatValue4 = f6.floatValue();
                boolean zBooleanValue = bool.booleanValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                if (str3 != null) {
                    PixelTemplateEditorVEImpl pixelTemplateEditorVEImpl = this.this$0;
                    pixelTemplateEditorVEImpl.LJIJJ().getEditor();
                    pixelTemplateEditorVEImpl.LJIJI(sticker, str3, zBooleanValue);
                    pixelTemplateEditorVEImpl.LJJ(str3, stickerUuid, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, zBooleanValue);
                    if (zBooleanValue && (sticker instanceof C733190Sig) && (c733190Sig = (C733190Sig) sticker) != null) {
                        pixelTemplateEditorVEImpl.LJIL(c733190Sig, fFloatValue3, fFloatValue4);
                    }
                }
                return Unit.INSTANCE;
            }
        };
    }

    public final void LJIL(C733190Sig c733190Sig, float f, float f2) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = !z;
        if (f2 < 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (f2 > 1.0f) {
            z3 = true;
        }
        this.A.onNext(new C733160Sid(c733190Sig, z2, z3, z4));
    }

    public final void LJJ(String str, String str2, float f, float f2, float f3, float f4, boolean z) {
        if (z) {
            LJIJJ().getEditor().LJLIIIL(f, f2, f3, f4, str, str2);
        } else {
            LJIJJ().getEditor().LLD(f, f2, f3, f4, str, str2);
        }
    }
}
