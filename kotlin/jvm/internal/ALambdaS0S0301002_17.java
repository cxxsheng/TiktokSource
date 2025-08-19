package kotlin.jvm.internal;

import X.C733290Siq;
import X.C759160TjT;
import X.InterfaceC738070SqY;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS0S0301002_17 extends Lambda implements Function1 {
    public final int $t;
    public float f4;
    public float f5;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0301002_17 aLambdaS0S0301002_17, Object obj) {
        boolean z;
        int i;
        CreationData creationData;
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF412;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF413;
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        StickerItemModel stickerItemModel = (StickerItemModel) aLambdaS0S0301002_17.l0;
        float f = stickerItemModel.scale;
        float f2 = stickerItemModel.rotateAngle;
        int i2 = stickerItemModel.startTime;
        int i3 = stickerItemModel.endTime;
        int i4 = stickerItemModel.uiStartTime;
        int i5 = stickerItemModel.uiEndTime;
        CreationData creationData2 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).h;
        if (creationData2 != null && !CreationReviewerExtKt.Z(creationData2)) {
            z = true;
        } else {
            z = false;
        }
        if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
            i = ((Ref.IntRef) aLambdaS0S0301002_17.l1).element;
        } else {
            i = 0;
        }
        EditStickerAdaptApi editStickerAdaptApiX0 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if ((editStickerAdaptApiX0 != null && (stickerEnvironmentConfigF413 = editStickerAdaptApiX0.F41()) != null && stickerEnvironmentConfigF413.LIZ()) || ((creationData = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).h) != null && CreationReviewerExtKt.F(creationData))) {
            z2 = true;
        } else {
            z2 = false;
        }
        EditStickerAdaptApi editStickerAdaptApiX02 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if (editStickerAdaptApiX02 != null && (stickerEnvironmentConfigF412 = editStickerAdaptApiX02.F41()) != null && stickerEnvironmentConfigF412.LIZ()) {
            z3 = false;
        } else {
            z3 = true;
        }
        EditStickerAdaptApi editStickerAdaptApiX03 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if (editStickerAdaptApiX03 != null && (stickerEnvironmentConfigF41 = editStickerAdaptApiX03.F41()) != null && stickerEnvironmentConfigF41.LIZ()) {
            z4 = false;
        } else {
            z4 = true;
        }
        EditStickerAdaptApi editStickerAdaptApiX04 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if (editStickerAdaptApiX04 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiX04.jy()) != null && (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
        StickerItemModel stickerItemModel2 = (StickerItemModel) aLambdaS0S0301002_17.l0;
        return C733290Siq.LIZ(config, aLambdaS0S0301002_17.f4, aLambdaS0S0301002_17.f5, 0.0f, 0.0f, f2, f, 0.0f, 0.0f, 0.0f, i2, i3, i4, i5, aLambdaS0S0301002_17.i3, i, z, stickerItemModel2.editable, false, z2, stickerItemModel2.enableRotate, stickerItemModel2.enableMoveHorizontal, null, z3, z4, zLIZLLL, -875553156, 1991);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0301002_17 aLambdaS0S0301002_17, Object obj) {
        boolean z;
        int i;
        CreationData creationData;
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF41;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF412;
        EditStickerAdaptApi.StickerEnvironmentConfig stickerEnvironmentConfigF413;
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        StickerItemModel stickerItemModel = (StickerItemModel) aLambdaS0S0301002_17.l0;
        float f = stickerItemModel.scale;
        float f2 = stickerItemModel.rotateAngle;
        int i2 = stickerItemModel.startTime;
        int i3 = stickerItemModel.endTime;
        int i4 = stickerItemModel.uiStartTime;
        int i5 = stickerItemModel.uiEndTime;
        CreationData creationData2 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).h;
        if (creationData2 != null && !CreationReviewerExtKt.Z(creationData2)) {
            z = true;
        } else {
            z = false;
        }
        if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
            i = ((Ref.IntRef) aLambdaS0S0301002_17.l1).element;
        } else {
            i = 0;
        }
        EditStickerAdaptApi editStickerAdaptApiX0 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if ((editStickerAdaptApiX0 != null && (stickerEnvironmentConfigF413 = editStickerAdaptApiX0.F41()) != null && stickerEnvironmentConfigF413.LIZ()) || ((creationData = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).h) != null && CreationReviewerExtKt.F(creationData))) {
            z2 = true;
        } else {
            z2 = false;
        }
        EditStickerAdaptApi editStickerAdaptApiX02 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if (editStickerAdaptApiX02 != null && (stickerEnvironmentConfigF412 = editStickerAdaptApiX02.F41()) != null && stickerEnvironmentConfigF412.LIZ()) {
            z3 = false;
        } else {
            z3 = true;
        }
        EditStickerAdaptApi editStickerAdaptApiX03 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if (editStickerAdaptApiX03 != null && (stickerEnvironmentConfigF41 = editStickerAdaptApiX03.F41()) != null && stickerEnvironmentConfigF41.LIZ()) {
            z4 = false;
        } else {
            z4 = true;
        }
        EditStickerAdaptApi editStickerAdaptApiX04 = ((TextStickerRestoreComponent) aLambdaS0S0301002_17.l2).x0();
        if (editStickerAdaptApiX04 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiX04.jy()) != null && (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
        StickerItemModel stickerItemModel2 = (StickerItemModel) aLambdaS0S0301002_17.l0;
        return C733290Siq.LIZ(config, aLambdaS0S0301002_17.f4, aLambdaS0S0301002_17.f5, 0.0f, 0.0f, f2, f, 0.0f, 0.0f, 0.0f, i2, i3, i4, i5, aLambdaS0S0301002_17.i3, i, z, stickerItemModel2.editable, false, z2, stickerItemModel2.enableRotate, stickerItemModel2.enableMoveHorizontal, null, z3, z4, zLIZLLL, -875553156, 1991);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0301002_17(StickerItemModel stickerItemModel, TextStickerRestoreComponent textStickerRestoreComponent, Ref.IntRef intRef, float f, float f2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = stickerItemModel;
        this.l2 = textStickerRestoreComponent;
        this.l1 = intRef;
        this.f4 = f;
        this.f5 = f2;
        this.i3 = i;
    }
}
