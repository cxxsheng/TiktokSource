package kotlin.jvm.internal;

import X.C0PQD;
import X.C0PRG;
import X.C0PVC;
import X.C0PW4;
import X.C0PWP;
import X.C12M5;
import X.C269880Ab9;
import X.C309360Bxj;
import X.C650070PVa;
import X.C661500PqL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponse;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponseUserInfo;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS6S0200001_15 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0200001_15 aLambdaS6S0200001_15, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        MusicPanel musicPanel = (MusicPanel) aLambdaS6S0200001_15.l0;
        float f = aLambdaS6S0200001_15.f2;
        Intrinsics.checkNotNull(th);
        C0PQD.LJIIL(musicPanel, f, th);
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS6S0200001_15.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KSong reportScore: api back error, message: ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        c0prg.getClass();
        C0PRG.LJJJIL(musicPanel2, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportScore: api back error, message: ");
        sb2.append(th.getMessage());
        String strRelease2 = StringBuilderCache.release(sb2);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("KtvComponentMidiViewModel");
        sb3.append(" :");
        sb3.append(strRelease2);
        sb3.append(", invoke class :");
        sb3.append(KtvComponentMidiViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S0200001_15 aLambdaS6S0200001_15, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        MusicPanel musicPanel = (MusicPanel) aLambdaS6S0200001_15.l0;
        float f = aLambdaS6S0200001_15.f2;
        Intrinsics.checkNotNull(th);
        C0PQD.LJIIL(musicPanel, f, th);
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS6S0200001_15.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ktv reportScore: api back error, message: ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        c0prg.getClass();
        C0PRG.LJJJIL(musicPanel2, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportScore: api back error, message: ");
        sb2.append(th.getMessage());
        String strRelease2 = StringBuilderCache.release(sb2);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("KtvMidiStageViewModel");
        sb3.append(" :");
        sb3.append(strRelease2);
        sb3.append(", invoke class :");
        sb3.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("reportScore: api back error, message: ");
        sb4.append(th.getMessage());
        ALogger.i("midi-check", StringBuilderCache.release(sb4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0200001_15 aLambdaS6S0200001_15, Object obj) throws JSONException {
        String component_not_high_score_ending_text;
        boolean z;
        String uri;
        double dDoubleValue;
        double dDoubleValue2;
        C650070PVa c650070PVa;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String ownerUserIdString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        C12M5 c12m5 = (C12M5) obj;
        MusicPanel musicPanel = (MusicPanel) aLambdaS6S0200001_15.l0;
        Boolean if_sing_for_enough_time = ((ReportMidiScoreResponse) c12m5.LIZJ).getIf_sing_for_enough_time();
        Boolean bool = Boolean.TRUE;
        C0PQD.LJIILIIL(musicPanel, Intrinsics.areEqual(if_sing_for_enough_time, bool), Intrinsics.areEqual(((ReportMidiScoreResponse) c12m5.LIZJ).is_high_score_singing(), bool), ((ReportMidiScoreResponse) c12m5.LIZJ).getRank(), aLambdaS6S0200001_15.f2);
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS6S0200001_15.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KSong reportScore: api back success.  result: ");
        sb.append(c12m5);
        String strRelease = StringBuilderCache.release(sb);
        c0prg.getClass();
        C0PRG.LJJJIL(musicPanel2, strRelease);
        if (Intrinsics.areEqual(((ReportMidiScoreResponse) c12m5.LIZJ).getIf_sing_for_enough_time(), bool)) {
            Long rank = ((ReportMidiScoreResponse) c12m5.LIZJ).getRank();
            ReportMidiScoreResponseUserInfo userInfo = ((ReportMidiScoreResponse) c12m5.LIZJ).getUserInfo();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportScore success ");
            sb2.append(c12m5);
            sb2.append(".data");
            C661500PqL.LIZIZ("KtvComponentUIWidget", StringBuilderCache.release(sb2));
            if (rank != null && userInfo != null) {
                boolean zAreEqual = Intrinsics.areEqual(((ReportMidiScoreResponse) c12m5.LIZJ).is_high_score_singing(), bool);
                ReportMidiScoreResponse reportMidiScoreResponse = (ReportMidiScoreResponse) c12m5.LIZJ;
                if (zAreEqual) {
                    component_not_high_score_ending_text = reportMidiScoreResponse.getHigh_score_feedback_text();
                } else {
                    component_not_high_score_ending_text = reportMidiScoreResponse.getComponent_not_high_score_ending_text();
                }
                String str = "";
                if (component_not_high_score_ending_text == null) {
                    component_not_high_score_ending_text = "";
                }
                OrderInfo orderInfoLJJ = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJJ();
                if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && interactiveSongUserInfo.getHitMidiRecordABTest() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
                    str = ownerUserIdString;
                }
                IImageModel avatar = userInfo.getAvatar();
                String uri2 = null;
                if (avatar != null) {
                    uri = avatar.getUri();
                } else {
                    uri = null;
                }
                Long lValueOf = Long.valueOf(C0PVC.LJI(userInfo.getUidString()));
                String secUid = userInfo.getSecUid();
                String nickName = userInfo.getNickName();
                long jLongValue = rank.longValue();
                String strLJIJJ = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIJJ();
                float f = aLambdaS6S0200001_15.f2;
                Long lValueOf2 = Long.valueOf(((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIILIIL());
                long j = KtExtFunsKt.parseLong(str);
                Double high_score_song_threshold = ((ReportMidiScoreResponse) c12m5.LIZJ).getHigh_score_song_threshold();
                if (high_score_song_threshold != null) {
                    dDoubleValue = high_score_song_threshold.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                C0PW4 c0pw4 = new C0PW4(uri, lValueOf, secUid, nickName, jLongValue, strLJIJJ, f, zAreEqual, component_not_high_score_ending_text, z, lValueOf2, j, 0L, dDoubleValue);
                KtvContext.L1.getClass();
                KtvContext ktvContextLJI = C0PWP.LJI();
                if (ktvContextLJI != null) {
                    ktvContextLJI.Ol1(c0pw4);
                }
                KtvComponentMidiViewModel ktvComponentMidiViewModel = (KtvComponentMidiViewModel) aLambdaS6S0200001_15.l1;
                IImageModel avatar2 = userInfo.getAvatar();
                if (avatar2 != null) {
                    uri2 = avatar2.getUri();
                }
                String uidString = userInfo.getUidString();
                String secUid2 = userInfo.getSecUid();
                String nickName2 = userInfo.getNickName();
                long jLongValue2 = rank.longValue();
                String strLJIJJ2 = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIJJ();
                float f2 = aLambdaS6S0200001_15.f2;
                long jLJIILIIL = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIILIIL();
                Double high_score_song_threshold2 = ((ReportMidiScoreResponse) c12m5.LIZJ).getHigh_score_song_threshold();
                if (high_score_song_threshold2 != null) {
                    dDoubleValue2 = high_score_song_threshold2.doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                ktvComponentMidiViewModel.getClass();
                C661500PqL.LIZIZ("KtvComponentMidiViewModel", "sendMidiFeedbackSei");
                JSONObject data = C0PVC.LIZIZ(uri2, uidString, secUid2, nickName2, jLongValue2, strLJIJJ2, f2, zAreEqual, component_not_high_score_ending_text, z, jLJIILIIL, str, dDoubleValue2);
                BaseCoreViewModel baseCoreViewModel = ktvComponentMidiViewModel.r;
                if (baseCoreViewModel != null) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    KtvRoomAnchorController ktvRoomAnchorController = baseCoreViewModel.p;
                    if (ktvRoomAnchorController != null && (c650070PVa = ktvRoomAnchorController.LJ) != null) {
                        c650070PVa.LIZ("ktv_midi_feedback_sei", data);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0200001_15 aLambdaS6S0200001_15, Object obj) throws JSONException {
        String not_high_score_feedback_text;
        boolean z;
        String ownerUserIdString;
        String uri;
        double dDoubleValue;
        C650070PVa c650070PVa;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InteractiveSongUserInfo interactiveSongUserInfo;
        C12M5 c12m5 = (C12M5) obj;
        MusicPanel musicPanel = (MusicPanel) aLambdaS6S0200001_15.l0;
        Boolean if_sing_for_enough_time = ((ReportMidiScoreResponse) c12m5.LIZJ).getIf_sing_for_enough_time();
        Boolean bool = Boolean.TRUE;
        C0PQD.LJIILIIL(musicPanel, Intrinsics.areEqual(if_sing_for_enough_time, bool), Intrinsics.areEqual(((ReportMidiScoreResponse) c12m5.LIZJ).is_high_score_singing(), bool), ((ReportMidiScoreResponse) c12m5.LIZJ).getRank(), aLambdaS6S0200001_15.f2);
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS6S0200001_15.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ktv reportScore: api back success.  result: ");
        sb.append(c12m5);
        String strRelease = StringBuilderCache.release(sb);
        c0prg.getClass();
        C0PRG.LJJJIL(musicPanel2, strRelease);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvMidiStageViewModel");
        sb2.append(" :");
        sb2.append("reportScore: api back success");
        sb2.append(", invoke class :");
        sb2.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("reportScore: api back success:");
        sb3.append(((ReportMidiScoreResponse) c12m5.LIZJ).getIf_sing_for_enough_time());
        ALogger.i("webcast_start_ktv_selected_order_tab", StringBuilderCache.release(sb3));
        if (Intrinsics.areEqual(((ReportMidiScoreResponse) c12m5.LIZJ).getIf_sing_for_enough_time(), bool)) {
            Long rank = ((ReportMidiScoreResponse) c12m5.LIZJ).getRank();
            ReportMidiScoreResponseUserInfo userInfo = ((ReportMidiScoreResponse) c12m5.LIZJ).getUserInfo();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("reportScore: api back success:");
            sb4.append(rank);
            sb4.append("---");
            sb4.append(userInfo);
            ALogger.i("midi-check", StringBuilderCache.release(sb4));
            if (rank != null && userInfo != null) {
                boolean zAreEqual = Intrinsics.areEqual(((ReportMidiScoreResponse) c12m5.LIZJ).is_high_score_singing(), bool);
                ReportMidiScoreResponse reportMidiScoreResponse = (ReportMidiScoreResponse) c12m5.LIZJ;
                if (zAreEqual) {
                    not_high_score_feedback_text = reportMidiScoreResponse.getHigh_score_feedback_text();
                } else {
                    not_high_score_feedback_text = reportMidiScoreResponse.getNot_high_score_feedback_text();
                }
                if (not_high_score_feedback_text == null) {
                    not_high_score_feedback_text = "";
                }
                OrderInfo orderInfoLJJ = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJJ();
                if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && interactiveSongUserInfo.getHitMidiRecordABTest() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                IImageModel avatar = userInfo.getAvatar();
                String uri2 = null;
                if (avatar != null) {
                    uri = avatar.getUri();
                } else {
                    uri = null;
                }
                ((KtvMidiStageViewModel) aLambdaS6S0200001_15.l1).a.Ol1(new C0PW4(uri, Long.valueOf(C0PVC.LJI(userInfo.getUidString())), userInfo.getSecUid(), userInfo.getNickName(), rank.longValue(), ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIJJ(), aLambdaS6S0200001_15.f2, zAreEqual, not_high_score_feedback_text, z, Long.valueOf(((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIILIIL()), KtExtFunsKt.parseLong(ownerUserIdString), 0L, 0.0d));
                KtvMidiStageViewModel ktvMidiStageViewModel = (KtvMidiStageViewModel) aLambdaS6S0200001_15.l1;
                IImageModel avatar2 = userInfo.getAvatar();
                if (avatar2 != null) {
                    uri2 = avatar2.getUri();
                }
                String uidString = userInfo.getUidString();
                String secUid = userInfo.getSecUid();
                String nickName = userInfo.getNickName();
                long jLongValue = rank.longValue();
                String strLJIJJ = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIJJ();
                float f = aLambdaS6S0200001_15.f2;
                long jLJIILIIL = ((MusicPanel) aLambdaS6S0200001_15.l0).getMusic().LJIILIIL();
                Double high_score_song_threshold = ((ReportMidiScoreResponse) c12m5.LIZJ).getHigh_score_song_threshold();
                if (high_score_song_threshold != null) {
                    dDoubleValue = high_score_song_threshold.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                ktvMidiStageViewModel.getClass();
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("sendMidiFeedbackSei");
                sb5.append(", invoke class :");
                sb5.append(KtvMidiStageViewModel.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb5));
                ALogger.i("midi-check", "sendMidiFeedbackSei");
                JSONObject data = C0PVC.LIZIZ(uri2, uidString, secUid, nickName, jLongValue, strLJIJJ, f, zAreEqual, not_high_score_feedback_text, z, jLJIILIIL, ownerUserIdString, dDoubleValue);
                BaseCoreViewModel baseCoreViewModel = ktvMidiStageViewModel.f;
                if (baseCoreViewModel != null) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    KtvRoomAnchorController ktvRoomAnchorController = baseCoreViewModel.p;
                    if (ktvRoomAnchorController != null && (c650070PVa = ktvRoomAnchorController.LJ) != null) {
                        c650070PVa.LIZ("ktv_midi_feedback_sei", data);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0200001_15(MusicPanel musicPanel, float f, KtvMidiStageViewModel ktvMidiStageViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.f2 = f;
        this.l1 = ktvMidiStageViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0200001_15(MusicPanel musicPanel, float f, KtvComponentMidiViewModel ktvComponentMidiViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.f2 = f;
        this.l1 = ktvComponentMidiViewModel;
    }
}
