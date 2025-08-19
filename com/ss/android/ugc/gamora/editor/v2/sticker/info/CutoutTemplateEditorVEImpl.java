package com.ss.android.ugc.gamora.editor.v2.sticker.info;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CutoutTemplateEditorVEImpl extends InfoStickerEditorVEImpl {
    public final Function4<BaseSticker, Integer, String, String, Unit> A;
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> B;
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> C;

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl, X.InterfaceC734980SlZ
    public final Function4<BaseSticker, Integer, String, String, Unit> LIZJ() {
        return this.A;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl, X.InterfaceC734980SlZ
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LIZLLL() {
        return this.C;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl, X.InterfaceC734980SlZ
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LJIJ() {
        return this.B;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutoutTemplateEditorVEImpl(ObjectContainer diContainer, FragmentActivity activity) {
        super(diContainer, activity);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.A = new Function4<BaseSticker, Integer, String, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.CutoutTemplateEditorVEImpl$mirrorXSticker$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, String str2) {
                BaseSticker sticker = baseSticker;
                num.intValue();
                String stickerUuid = str;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                if (str3 != null) {
                    this.this$0.LJIJJ().getEditor().LJL(str3, stickerUuid);
                }
                return Unit.INSTANCE;
            }
        };
        this.B = new Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.CutoutTemplateEditorVEImpl$singleFingerSticker$1
            {
                super(11);
            }

            @Override // kotlin.jvm.functions.Function11
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, String str2) {
                BaseSticker sticker = baseSticker;
                num.intValue();
                String stickerUuid = str;
                f.floatValue();
                f2.floatValue();
                float fFloatValue = f3.floatValue();
                float fFloatValue2 = f4.floatValue();
                f5.floatValue();
                f6.floatValue();
                boolean zBooleanValue = bool.booleanValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                if (str3 != null) {
                    CutoutTemplateEditorVEImpl cutoutTemplateEditorVEImpl = this.this$0;
                    cutoutTemplateEditorVEImpl.LJIJJ().getEditor();
                    cutoutTemplateEditorVEImpl.LJIJI(sticker, str3, zBooleanValue);
                    cutoutTemplateEditorVEImpl.LJIL(str3, stickerUuid, fFloatValue, fFloatValue2, null, null, zBooleanValue);
                }
                return Unit.INSTANCE;
            }
        };
        this.C = new Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.CutoutTemplateEditorVEImpl$twoFingersSticker$1
            {
                super(11);
            }

            @Override // kotlin.jvm.functions.Function11
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, String str2) {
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
                    CutoutTemplateEditorVEImpl cutoutTemplateEditorVEImpl = this.this$0;
                    cutoutTemplateEditorVEImpl.LJIJJ().getEditor();
                    cutoutTemplateEditorVEImpl.LJIJI(sticker, str3, zBooleanValue);
                    cutoutTemplateEditorVEImpl.LJIL(str3, stickerUuid, fFloatValue, fFloatValue2, Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue4), zBooleanValue);
                }
                return Unit.INSTANCE;
            }
        };
    }

    public final void LJIL(String str, String str2, float f, float f2, Float f3, Float f4, boolean z) {
        if (z) {
            LJIJJ().getEditor().LJJJJI(str, str2);
        } else {
            LJIJJ().getEditor().LJJIII(f, f2, f3, f4, str, str2);
        }
    }
}
