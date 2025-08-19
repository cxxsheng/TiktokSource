package kotlin.jvm.internal;

import X.C0RAP;
import X.C536610KuO;
import X.C536640KuR;
import X.C677720QbP;
import X.C680160QfL;
import X.C685260QnZ;
import X.C687030QqQ;
import X.C687130Qqa;
import X.C692450QzA;
import X.C705190Rec;
import X.InterfaceC676000QWt;
import X.InterfaceC687120QqZ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.BuiltInCameraFunctionApiKt;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumSelectSize;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene;
import com.ss.android.ugc.aweme.tools.infini.flow.IMEmojiEditFlowControl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class ALambdaS120S0101000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(C536610KuO c536610KuO, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c536610KuO;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(C536640KuR c536640KuR, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c536640KuR;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = videoPublishEditModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(ScanGuideScene scanGuideScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = scanGuideScene;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(NewBottomTabScene newBottomTabScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = newBottomTabScene;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        ((ScanGuideScene) aLambdaS120S0101000_16.l0).LLJJIJIIJIL((Bitmap) obj, aLambdaS120S0101000_16.i1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(ImageAdjustMobClick.LJII((CreationData) aLambdaS120S0101000_16.l0, aLambdaS120S0101000_16.i1).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        C0RAP it = (C0RAP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C705190Rec.LIZ(aLambdaS120S0101000_16.i1, it, (SurfaceView) aLambdaS120S0101000_16.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        C0RAP it = (C0RAP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return BuiltInCameraFunctionApiKt.builtInCameraFunctionApi(it, ((ICaptureSessionProtoService) aLambdaS120S0101000_16.l0).getCameraController(), aLambdaS120S0101000_16.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJI = ImageAdjustMobClick.LJI(aLambdaS120S0101000_16.i1, (VideoPublishEditModel) aLambdaS120S0101000_16.l0);
        C677720QbP.LIZ(eventMapBuilderLJI, (VideoPublishEditModel) aLambdaS120S0101000_16.l0, "adjust");
        creativeMobEvent.appendParam(eventMapBuilderLJI.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("value", aLambdaS120S0101000_16.i1);
        creativeMobEvent.appendParam("creation_id", ((CKRecordBeautyComponent) aLambdaS120S0101000_16.l0).getShortVideoContext().F);
        creativeMobEvent.appendParam("shoot_way", ((CKRecordBeautyComponent) aLambdaS120S0101000_16.l0).getShortVideoContext().getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        C687130Qqa setState = (C687130Qqa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C687130Qqa.LIZ(setState, new UIEvent(new Pair((CameraShootMode) aLambdaS120S0101000_16.l0, Integer.valueOf(aLambdaS120S0101000_16.i1))), null, null, null, null, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        C687030QqQ setState = (C687030QqQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(new Pair((CameraShootMode) aLambdaS120S0101000_16.l0, Integer.valueOf(aLambdaS120S0101000_16.i1)));
        UIEvent<Boolean> uIEvent2 = setState.LIZIZ;
        UIEvent<Pair<InterfaceC687120QqZ, Boolean>> uIEvent3 = setState.LIZJ;
        setState.getClass();
        return new C687030QqQ(uIEvent, uIEvent2, uIEvent3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((C692450QzA) aLambdaS120S0101000_16.l0).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((C692450QzA) aLambdaS120S0101000_16.l0).getShortVideoContext().F);
        Effect effect = ((C692450QzA) aLambdaS120S0101000_16.l0).s;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        creativeMobEvent.appendParam("enter_from", ((C692450QzA) aLambdaS120S0101000_16.l0).getShortVideoContext().getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("record_cnt", ((C692450QzA) aLambdaS120S0101000_16.l0).D0());
        creativeMobEvent.appendParam("duration", aLambdaS120S0101000_16.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(13);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setHintText(((C536640KuR) aLambdaS120S0101000_16.l0).LIZ().getString(R.string.__res_0x7f118980, Integer.valueOf(((C536640KuR) aLambdaS120S0101000_16.l0).LJIIIZ)));
        C536640KuR c536640KuR = (C536640KuR) aLambdaS120S0101000_16.l0;
        album.setMinSelectSize(new AlbumSelectSize(c536640KuR.LJ, c536640KuR.LJFF, c536640KuR.LIZ().getString(R.string.__res_0x7f1189bd)));
        album.setRequestCode(aLambdaS120S0101000_16.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C685260QnZ) aLambdaS120S0101000_16.l0).LIZJ().F);
        creativeMobEvent.appendParam("shoot_way", ((C685260QnZ) aLambdaS120S0101000_16.l0).LIZJ().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((C685260QnZ) aLambdaS120S0101000_16.l0).LIZJ().getEditReportModel().getDraftId());
        if (aLambdaS120S0101000_16.i1 == 0) {
            str = "off";
        } else {
            str = "on";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        String string;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        C536610KuO c536610KuO = (C536610KuO) aLambdaS120S0101000_16.l0;
        int i = c536610KuO.LJII;
        int i2 = c536610KuO.LJIIIIZZ;
        Activity activityLIZ = c536610KuO.LIZ();
        if (activityLIZ != null) {
            string = activityLIZ.getString(R.string.__res_0x7f116727);
        } else {
            string = null;
        }
        album.setMinSelectSize(new AlbumSelectSize(i, i2, string));
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setHintText("最多选择一张图片");
        album.setRequestCode(aLambdaS120S0101000_16.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((NewBottomTabScene) aLambdaS120S0101000_16.l0).e.F);
        creativeMobEvent.appendParam("shoot_way", ((NewBottomTabScene) aLambdaS120S0101000_16.l0).e.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_enter_from", ((NewBottomTabScene) aLambdaS120S0101000_16.l0).e.getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("enter_from", ((NewBottomTabScene) aLambdaS120S0101000_16.l0).e.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("tab_name", "inspiration");
        creativeMobEvent.appendParam("tab_position", aLambdaS120S0101000_16.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS120S0101000_16 aLambdaS120S0101000_16, Object obj) {
        boolean zTi0;
        int iPD;
        int i;
        int i2;
        Map<String, String> map;
        int size;
        InterfaceC733950Sju interfaceC733950SjuM6;
        List<BaseSticker> listLJJIIJZLJL;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        IMEmojiEditFlowControl iMEmojiEditFlowControl = (IMEmojiEditFlowControl) aLambdaS120S0101000_16.l0;
        C680160QfL c680160QfL = iMEmojiEditFlowControl.e;
        KProperty<?>[] kPropertyArr = IMEmojiEditFlowControl.g;
        int i3 = 1;
        InterfaceC676000QWt interfaceC676000QWt = (InterfaceC676000QWt) c680160QfL.getValue(iMEmojiEditFlowControl, kPropertyArr[1]);
        if (interfaceC676000QWt != null) {
            zTi0 = interfaceC676000QWt.ti0();
        } else {
            zTi0 = false;
        }
        IMEmojiEditFlowControl iMEmojiEditFlowControl2 = (IMEmojiEditFlowControl) aLambdaS120S0101000_16.l0;
        InterfaceC676000QWt interfaceC676000QWt2 = (InterfaceC676000QWt) iMEmojiEditFlowControl2.e.getValue(iMEmojiEditFlowControl2, kPropertyArr[1]);
        if (interfaceC676000QWt2 != null) {
            iPD = interfaceC676000QWt2.PD();
        } else {
            iPD = 0;
        }
        if (zTi0 && iPD > 0) {
            i = 1;
        } else {
            i = 0;
        }
        IMEmojiEditFlowControl iMEmojiEditFlowControl3 = (IMEmojiEditFlowControl) aLambdaS120S0101000_16.l0;
        List<InfiniPackData> packData = ((CreationData) iMEmojiEditFlowControl3.d.getValue(iMEmojiEditFlowControl3, kPropertyArr[0])).getEditorData().getPackData();
        IMEmojiEditFlowControl iMEmojiEditFlowControl4 = (IMEmojiEditFlowControl) aLambdaS120S0101000_16.l0;
        int i4 = 0;
        int i5 = 0;
        for (InfiniPackData infiniPackData : packData) {
            if (infiniPackData.getEditedData().isCropped()) {
                i5 = 1;
            }
            InterfaceC732660Shp editStickerServiceApi = ((InterfaceC730710Seg) iMEmojiEditFlowControl4.f.getValue(iMEmojiEditFlowControl4, IMEmojiEditFlowControl.g[2])).hf0().getEditStickerServiceApi();
            if (editStickerServiceApi != null && (interfaceC733950SjuM6 = editStickerServiceApi.M6(infiniPackData.getUuid())) != null && (listLJJIIJZLJL = interfaceC733950SjuM6.LJJIIJZLJL(2)) != null) {
                size = listLJJIIJZLJL.size();
            } else {
                size = 0;
            }
            i4 += size;
        }
        if (i4 > iPD) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (i == 0 && i5 == 0 && i2 == 0) {
            i3 = 0;
        }
        creativeMobEvent.appendParam("is_add_text", i2);
        creativeMobEvent.appendParam("is_corp", i5);
        creativeMobEvent.appendParam("is_ai_script", i);
        creativeMobEvent.appendParam("is_edit", i3);
        creativeMobEvent.appendParam("cnt", aLambdaS120S0101000_16.i1);
        IMEmojiEditFlowControl iMEmojiEditFlowControl5 = (IMEmojiEditFlowControl) aLambdaS120S0101000_16.l0;
        Map<String, Map<String, String>> composerMob = ((CreationData) iMEmojiEditFlowControl5.d.getValue(iMEmojiEditFlowControl5, IMEmojiEditFlowControl.g[0])).getPassThroughData().getComposerMob();
        if (composerMob != null && (map = composerMob.get("add_pic_to_emoji")) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(int i, CKRecordBeautyComponent cKRecordBeautyComponent, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = cKRecordBeautyComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(int i, SurfaceView surfaceView, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(CreationData creationData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(CameraShootMode cameraShootMode, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = cameraShootMode;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(ICaptureSessionProtoService iCaptureSessionProtoService, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iCaptureSessionProtoService;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(IMEmojiEditFlowControl iMEmojiEditFlowControl, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iMEmojiEditFlowControl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(C692450QzA c692450QzA, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c692450QzA;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0101000_16(C685260QnZ c685260QnZ, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c685260QnZ;
        this.i1 = i;
    }
}
