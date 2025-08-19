package kotlin.jvm.internal;

import X.C0RGI;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.tools.infini.flow.ImMessageEditFlowControl;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS12S0300100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        ImEditOutData imEditOutData = (ImEditOutData) obj;
        if (imEditOutData != null) {
            imEditOutData.setSendStartTime(aLambdaS12S0300100_16.j3);
        }
        ((ImMessageEditFlowControl) aLambdaS12S0300100_16.l2).LIZIZ(imEditOutData, (List) aLambdaS12S0300100_16.l1, (IFlowResultCallback) aLambdaS12S0300100_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        List selectUserIdList = (List) obj;
        Intrinsics.checkNotNullParameter(selectUserIdList, "selectUserIdList");
        ImMessageEditFlowControl imMessageEditFlowControl = (ImMessageEditFlowControl) aLambdaS12S0300100_16.l2;
        imMessageEditFlowControl.LIZ((Serializable) aLambdaS12S0300100_16.l1, new ALambdaS12S0300100_16(aLambdaS12S0300100_16.j3, (long) imMessageEditFlowControl, (ImMessageEditFlowControl) selectUserIdList, (List<String>) aLambdaS12S0300100_16.l0, (IFlowResultCallback) 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        Disposable disposable;
        ((Function1) aLambdaS12S0300100_16.l2).invoke(Long.valueOf(aLambdaS12S0300100_16.j3));
        Function1 function1 = (Function1) aLambdaS12S0300100_16.l0;
        RecommendMusicModule recommendMusicModule = RecommendMusicModule.LIZ;
        recommendMusicModule.getClass();
        C0RGI c0rgi = RecommendMusicModule.LIZJ;
        function1.invoke(c0rgi);
        Function1 function12 = (Function1) aLambdaS12S0300100_16.l1;
        recommendMusicModule.getClass();
        function12.invoke(c0rgi);
        Disposable disposable2 = RecommendMusicModule.LIZLLL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = RecommendMusicModule.LIZLLL) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[7];
        String species = ((CommonScanItem) aLambdaS12S0300100_16.l0).getSpecies();
        String str = "";
        if (species == null) {
            species = "";
        }
        pairArr[0] = TuplesKt.to("reality_type", species);
        String label = ((CommonScanItem) aLambdaS12S0300100_16.l0).getLabel();
        if (label != null) {
            str = label;
        }
        pairArr[1] = TuplesKt.to("reality_tag_name", str);
        pairArr[2] = TuplesKt.to("track_id", String.valueOf(((CommonScanItem) aLambdaS12S0300100_16.l0).getTrack_id()));
        pairArr[3] = TuplesKt.to("enter_from", ScanMobHelper.LIZIZ());
        pairArr[4] = TuplesKt.to("reality_id", ScanMobHelper.LJI);
        pairArr[5] = TuplesKt.to("duration", String.valueOf(aLambdaS12S0300100_16.j3 - ScanMobHelper.LIZJ));
        pairArr[6] = TuplesKt.to("reality_duration", String.valueOf(aLambdaS12S0300100_16.j3 - ScanMobHelper.LIZLLL));
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Long l = (Long) aLambdaS12S0300100_16.l2;
        long j = aLambdaS12S0300100_16.j3;
        Long l2 = (Long) aLambdaS12S0300100_16.l1;
        if (l != null) {
            mapMutableMapOf.put("show_duration", String.valueOf(j - l.longValue()));
            if (l2 != null) {
                mapMutableMapOf.put("ve_result_duration", String.valueOf(l2.longValue() - l.longValue()));
            }
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        boolean z;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", ((Effect) aLambdaS12S0300100_16.l0).getEffectId());
        creativeMobEvent.appendParam("first_frame_time", ((RecordStickerEntrancePresenter) aLambdaS12S0300100_16.l2).LIZIZ.getEditReportModel().getFirstFrameTime());
        creativeMobEvent.appendParam("panel_info_invoke_time", ((PropInfoData) aLambdaS12S0300100_16.l1).getPanelInfoInvokeTime());
        creativeMobEvent.appendParam("panel_info_invoke_time1", ((PropInfoData) aLambdaS12S0300100_16.l1).getPanelInfoInvokeTime1());
        creativeMobEvent.appendParam("receive_panel_info_time1", ((PropInfoData) aLambdaS12S0300100_16.l1).getReceivePanelInfoTime1());
        creativeMobEvent.appendParam("receive_panel_info_time2", ((PropInfoData) aLambdaS12S0300100_16.l1).getReceivePanelInfoTime2());
        creativeMobEvent.appendParam("receive_panel_info_time", ((PropInfoData) aLambdaS12S0300100_16.l1).getReceivePanelInfoTime());
        creativeMobEvent.appendParam("set_sticker_duration", ((PropInfoData) aLambdaS12S0300100_16.l1).getSetStickerTime());
        if (RecordStickerEntrancePresenter.LJIILIIL) {
            RecordStickerEntrancePresenter.LJIILIIL = false;
            z = true;
        } else {
            z = false;
        }
        creativeMobEvent.appendParam("cold_start", Boolean.valueOf(z));
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("duration", aLambdaS12S0300100_16.j3);
        creativeMobEvent.appendParam("shoot_way", ((RecordStickerEntrancePresenter) aLambdaS12S0300100_16.l2).LIZIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((RecordStickerEntrancePresenter) aLambdaS12S0300100_16.l2).LIZIZ.F);
        PerfStepMonitorAddParamHelperKt.LJFF(creativeMobEvent, ((RecordStickerEntrancePresenter) aLambdaS12S0300100_16.l2).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PhotoMvGoNextImpl.Companion companion = PhotoMvGoNextImpl.LJJIII;
            PhotoMvGoNextImpl photoMvGoNextImpl = (PhotoMvGoNextImpl) aLambdaS12S0300100_16.l2;
            FragmentActivity fragmentActivity = photoMvGoNextImpl.LIZ;
            AlbumPreMusicComponent albumPreMusicComponent = (AlbumPreMusicComponent) aLambdaS12S0300100_16.l0;
            ShortVideoContext shortVideoContext = photoMvGoNextImpl.LJIIL;
            if (shortVideoContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                shortVideoContext = null;
            }
            MvCreateVideoData mvCreateVideoData = (MvCreateVideoData) aLambdaS12S0300100_16.l1;
            PhotoMvGoNextImpl photoMvGoNextImpl2 = (PhotoMvGoNextImpl) aLambdaS12S0300100_16.l2;
            boolean z = photoMvGoNextImpl2.LIZJ;
            boolean z2 = photoMvGoNextImpl2.LIZLLL;
            MvThemeData mvThemeData = photoMvGoNextImpl2.LJIIIIZZ;
            FaceStickerBean faceStickerBean = photoMvGoNextImpl2.LJIILJJIL;
            boolean z3 = photoMvGoNextImpl2.LJIL;
            List<? extends MediaModel> list = photoMvGoNextImpl2.LJIJI;
            MusicModel musicModel = photoMvGoNextImpl2.LJIIJ;
            String str = photoMvGoNextImpl2.LJIIJJI;
            boolean z4 = photoMvGoNextImpl2.LJIJ;
            TextStickerData textStickerData = photoMvGoNextImpl2.LJIIZILJ;
            boolean z5 = photoMvGoNextImpl2.LJIILLIIL;
            boolean z6 = photoMvGoNextImpl2.LJFF;
            boolean z7 = photoMvGoNextImpl2.LJI;
            PhotoMvGoNextImpl.PhotoMvGoNextListener photoMvGoNextListener = photoMvGoNextImpl2.LJIILIIL;
            Function0<Boolean> function0 = photoMvGoNextImpl2.LJJII;
            companion.getClass();
            PhotoMvGoNextImpl.Companion.LIZ(fragmentActivity, albumPreMusicComponent, shortVideoContext, mvCreateVideoData, z, true, z2, mvThemeData, faceStickerBean, z3, list, musicModel, str, z4, textStickerData, z5, z6, z7, photoMvGoNextListener, function0);
        } else {
            PhotoMvGoNextImpl.PhotoMvGoNextListener photoMvGoNextListener2 = ((PhotoMvGoNextImpl) aLambdaS12S0300100_16.l2).LJIILIIL;
            if (photoMvGoNextListener2 != null) {
                photoMvGoNextListener2.onFinish();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS12S0300100_16 aLambdaS12S0300100_16, Object obj) {
        boolean z;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", ((Effect) aLambdaS12S0300100_16.l0).getEffectId());
        creativeMobEvent.appendParam("first_frame_time", ((ShortVideoContext) aLambdaS12S0300100_16.l2).getEditReportModel().getFirstFrameTime());
        creativeMobEvent.appendParam("panel_info_invoke_time", ((PropInfoData) aLambdaS12S0300100_16.l1).getPanelInfoInvokeTime());
        creativeMobEvent.appendParam("panel_info_invoke_time1", ((PropInfoData) aLambdaS12S0300100_16.l1).getPanelInfoInvokeTime1());
        creativeMobEvent.appendParam("receive_panel_info_time1", ((PropInfoData) aLambdaS12S0300100_16.l1).getReceivePanelInfoTime1());
        creativeMobEvent.appendParam("receive_panel_info_time2", ((PropInfoData) aLambdaS12S0300100_16.l1).getReceivePanelInfoTime2());
        creativeMobEvent.appendParam("receive_panel_info_time", ((PropInfoData) aLambdaS12S0300100_16.l1).getReceivePanelInfoTime());
        creativeMobEvent.appendParam("set_sticker_duration", ((PropInfoData) aLambdaS12S0300100_16.l1).getSetStickerTime());
        RecordDockBarEffectSlotItem.n.getClass();
        if (RecordDockBarEffectSlotItem.p) {
            RecordDockBarEffectSlotItem.p = false;
            z = true;
        } else {
            z = false;
        }
        creativeMobEvent.appendParam("cold_start", Boolean.valueOf(z));
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("duration", aLambdaS12S0300100_16.j3);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS12S0300100_16.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS12S0300100_16.l2).F);
        PerfStepMonitorAddParamHelperKt.LJFF(creativeMobEvent, (ShortVideoContext) aLambdaS12S0300100_16.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS12S0300100_16) (LINE:84017159) kotlin.jvm.internal.ALambdaS12S0300100_16.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS12S0300100_16(Function1 function1, Function1<? super Long, Unit> function12, long j, Function1<? super C0RGI, Unit> function13, Function1<? super C0RGI, Unit> function14) {
        Object obj;
        super(1);
        this.$t = function14;
        this.l2 = function1;
        this.j3 = function12;
        this.l0 = obj;
        this.l1 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0300100_16(ImMessageEditFlowControl imMessageEditFlowControl, Serializable serializable, long j, IFlowResultCallback iFlowResultCallback, int i) {
        super(1);
        this.$t = i;
        this.l2 = imMessageEditFlowControl;
        this.l1 = serializable;
        this.j3 = j;
        this.l0 = iFlowResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0300100_16(Effect effect, RecordStickerEntrancePresenter recordStickerEntrancePresenter, PropInfoData propInfoData, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.l2 = recordStickerEntrancePresenter;
        this.l1 = propInfoData;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0300100_16(CommonScanItem commonScanItem, long j, Long l, Long l2, int i) {
        super(1);
        this.$t = i;
        this.l0 = commonScanItem;
        this.j3 = j;
        this.l2 = l;
        this.l1 = l2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0300100_16(Effect effect, ShortVideoContext shortVideoContext, PropInfoData propInfoData, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.l2 = shortVideoContext;
        this.l1 = propInfoData;
        this.j3 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS12S0300100_16) (LINE:84344835) kotlin.jvm.internal.ALambdaS12S0300100_16.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS12S0300100_16) (LINE:84344837) kotlin.jvm.internal.ALambdaS12S0300100_16.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS12S0300100_16, kotlin.jvm.internal.Lambda] */
    public ALambdaS12S0300100_16(long j, long j2, ImMessageEditFlowControl imMessageEditFlowControl, List<String> list, IFlowResultCallback iFlowResultCallback) {
        long j3;
        Object obj;
        lambda.$t = iFlowResultCallback;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = imMessageEditFlowControl;
        lambda.l0 = list;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0300100_16(long j, PhotoMvGoNextImpl photoMvGoNextImpl, AlbumPreMusicComponent albumPreMusicComponent, MvCreateVideoData mvCreateVideoData, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = photoMvGoNextImpl;
        this.l0 = albumPreMusicComponent;
        this.l1 = mvCreateVideoData;
    }
}
