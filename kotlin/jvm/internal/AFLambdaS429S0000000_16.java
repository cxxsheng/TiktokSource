package kotlin.jvm.internal;

import X.C0QSP;
import X.C0RA8;
import X.C1332060kev;
import X.C1501905na;
import X.C1879380yth;
import X.C674160QPr;
import X.C675940QWn;
import X.C678150Qc6;
import X.C685330Qng;
import X.C704750Rdu;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes9.dex */
public class AFLambdaS429S0000000_16 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(35);
    public final int $t;

    public static AFLambdaS429S0000000_16 get$arr$(int i) {
        AFLambdaS429S0000000_16 aFLambdaS429S0000000_16 = (AFLambdaS429S0000000_16) arr$.get(i);
        if (aFLambdaS429S0000000_16 != null) {
            return aFLambdaS429S0000000_16;
        }
        arr$.compareAndSet(i, null, new AFLambdaS429S0000000_16(i));
        return (AFLambdaS429S0000000_16) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS429S0000000_16(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((MediaData) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        MyMediaModel data = (MyMediaModel) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        return new C674160QPr(data.w);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        C678150Qc6 newK = (C678150Qc6) obj;
        Intrinsics.checkNotNullParameter(newK, "newK");
        int i = newK.LIZ;
        int i2 = newK.LIZJ;
        newK.getClass();
        return new C678150Qc6(i, 40, i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_QUICK, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_PHOTO, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_COMBINE, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_TEXT, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_TEXT, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_PHOTO, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_QUICK, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_CREATION_ALBUM, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_PHOTO, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_QUICK, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND, shootModeApi);
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND, shootModeApi);
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object t1, Object obj) {
        Optional t2 = (Optional) obj;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return new Pair(t1, t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((Context) obj2, "<unused var>");
        return Integer.valueOf(C1501905na.LIZIZ(iIntValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        C0QSP data = (C0QSP) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        return data.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        C0QSP data = (C0QSP) obj;
        C1879380yth editInfo = (C1879380yth) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(editInfo, "editInfo");
        data.LIZLLL(editInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((C685330Qng) obj).a, ((C685330Qng) obj2).a));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((C685330Qng) obj).a, ((C685330Qng) obj2).a));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_STORY, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        shootModeManageApi.Rv0(CameraShootMode.SHOOT_MODE_INSPIRE, shootModeApi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        InterfaceC687510QrC shootModeManageApi = (InterfaceC687510QrC) obj;
        InterfaceC687500QrB shootModeApi = (InterfaceC687500QrB) obj2;
        Intrinsics.checkNotNullParameter(shootModeManageApi, "shootModeManageApi");
        Intrinsics.checkNotNullParameter(shootModeApi, "shootModeApi");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        PixelRequireMaterial data = (PixelRequireMaterial) obj;
        C675940QWn editInfo = (C675940QWn) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(editInfo, "editInfo");
        data.setCrop(editInfo.LIZ);
        data.setSourceStartTime(editInfo.LIZIZ);
        data.setLiveMode(editInfo.LIZJ);
        data.setEdit(true);
        data.setSelected(editInfo.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        C0RA8 sessionKey = (C0RA8) obj;
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camera_kit_");
        sb.append(((AwemeCaptureSessionKey) sessionKey).getStrategyKey());
        return new C704750Rdu(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS429S0000000_16 aFLambdaS429S0000000_16, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(effect, "effect");
        new NewFaceStickerBean();
        effect.getId();
        EventBus.getDefault().post(new C1332060kev(new NewFaceStickerBean()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$32(kotlin.jvm.internal.AFLambdaS429S0000000_16 r0, java.lang.Object r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "slide_left"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L19
            if (r1 != 0) goto L19
        L13:
            r0 = 1
        L14:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L19:
            java.lang.String r0 = "slide_right"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L24
            if (r1 != 0) goto L24
            goto L13
        L24:
            java.lang.String r0 = "slide_up"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L34
            java.lang.String r0 = "click_entrance"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L37
        L34:
            if (r1 != 0) goto L37
            goto L13
        L37:
            java.lang.String r0 = "auto_open"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L43
            if (r1 != 0) goto L43
            r0 = 3
            goto L14
        L43:
            java.lang.String r0 = "single_tap"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L4e
            if (r1 != 0) goto L4e
            goto L13
        L4e:
            r0 = -1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS429S0000000_16.invoke$32(kotlin.jvm.internal.AFLambdaS429S0000000_16, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
