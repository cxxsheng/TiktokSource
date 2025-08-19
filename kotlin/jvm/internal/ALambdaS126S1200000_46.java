package kotlin.jvm.internal;

import X.C1791600wc7;
import X.C1BN7;
import X.C1BQV;
import X.C1BRW;
import X.C2185491AYm;
import X.C2190471AhO;
import X.C2196331Aqq;
import X.C2197561Asp;
import X.C2207911BMs;
import X.InterfaceC1006720cCB;
import X.InterfaceC1790950wb4;
import X.InterfaceC21636619fF;
import X.InterfaceC2190111Ago;
import X.InterfaceC2208551BPe;
import X.InterfaceC790530Usy;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketFollowViewModel;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ALambdaS126S1200000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        InterfaceC2190111Ago it = (InterfaceC2190111Ago) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.ka0(aLambdaS126S1200000_46.s0, (SongListInfo) aLambdaS126S1200000_46.l2, (PlaylistChangeActionEnum) aLambdaS126S1200000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        ((C2190471AhO) aLambdaS126S1200000_46.l2).Zk1(aLambdaS126S1200000_46.s0, (List) aLambdaS126S1200000_46.l1, false);
        MutableLiveData<String> mutableLiveData = ((C2190471AhO) aLambdaS126S1200000_46.l2).g;
        String errorMsg = null;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            errorMsg = apiServerException.getErrorMsg();
        }
        mutableLiveData.postValue(errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        C2185491AYm it = (C2185491AYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveData) ((RedPacketFollowViewModel) aLambdaS126S1200000_46.l2).a.getValue()).setValue(it);
        ((LiveData) ((RedPacketFollowViewModel) aLambdaS126S1200000_46.l2).c.getValue()).setValue(aLambdaS126S1200000_46.s0);
        ((Function1) aLambdaS126S1200000_46.l1).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        GuideUseLunaDialogInfoResponse guideUseLunaDialogInfoResponse = (GuideUseLunaDialogInfoResponse) obj;
        if (guideUseLunaDialogInfoResponse != null && guideUseLunaDialogInfoResponse.status_code == 0) {
            ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).setDiversionSongStrategy(Integer.valueOf(guideUseLunaDialogInfoResponse.getSongStrategy()));
            ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).onGuideUseDialogInfoLoadSuccess(guideUseLunaDialogInfoResponse);
        } else {
            ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).setDiversionSongStrategy(null);
            C2197561Asp.LIZJ(((C2196331Aqq) aLambdaS126S1200000_46.l1).LJ, ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).getConfig().LJIILIIL, ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).getConfig().LJIIL, aLambdaS126S1200000_46.s0, ((C2196331Aqq) aLambdaS126S1200000_46.l1).LIZLLL, Long.valueOf(System.currentTimeMillis() - ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).getDialogCreatTime()));
            ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).onGuideUseDialogInfoLoadFail();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).setDiversionSongStrategy(null);
        C2197561Asp.LIZJ(((C2196331Aqq) aLambdaS126S1200000_46.l1).LJ, ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).getConfig().LJIILIIL, ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).getConfig().LJIIL, aLambdaS126S1200000_46.s0, ((C2196331Aqq) aLambdaS126S1200000_46.l1).LIZLLL, Long.valueOf(System.currentTimeMillis() - ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).getDialogCreatTime()));
        ((BaseGuideUseLunaNewStyleDialog) aLambdaS126S1200000_46.l2).onGuideUseDialogInfoLoadFail();
        EnsureManager.ensureNotReachHere("music_get_artist_task_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        Object obj2;
        String str;
        C1791600wc7 result = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!result.LJ()) {
            if (result.LIZ == 3) {
                ((InterfaceC1006720cCB) aLambdaS126S1200000_46.l2).LIZ(null, PinTopFailedReason.HIT_STRATEGY_CONTROL, result.LIZIZ);
            } else {
                ((InterfaceC1006720cCB) aLambdaS126S1200000_46.l2).LIZ(null, PinTopFailedReason.COMPONENT_ID_NOT_REGISTER, result.LIZIZ);
            }
        } else {
            Map<Object, Object> mapLJIIJ = ((InterfaceC1790950wb4) aLambdaS126S1200000_46.l1).LJIIJ();
            if (mapLJIIJ != null) {
                obj2 = mapLJIIJ.get("tab_id");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                str = aLambdaS126S1200000_46.s0;
            }
            final PzPinTopTask pzPinTopTask = new PzPinTopTask((InterfaceC1790950wb4) aLambdaS126S1200000_46.l1, str, aLambdaS126S1200000_46.s0, null);
            final InterfaceC1006720cCB interfaceC1006720cCB = (InterfaceC1006720cCB) aLambdaS126S1200000_46.l2;
            pzPinTopTask.LJIIIZ(new InterfaceC2208551BPe() { // from class: X.1BPf
                @Override // X.InterfaceC2208551BPe
                public final void LIZ(PinTopFailedReason reason, String str2) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    PinTopFailedReason pinTopFailedReason = PinTopFailedReason.SUCCESS;
                    if (reason != pinTopFailedReason) {
                        interfaceC1006720cCB.LIZ(null, reason, str2);
                    } else {
                        interfaceC1006720cCB.LIZ(pzPinTopTask, pinTopFailedReason, null);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS126S1200000_46 aLambdaS126S1200000_46, Object obj) {
        C1BQV c1bqv;
        ((Number) obj).intValue();
        InterfaceC790530Usy interfaceC790530Usy = ((MFTopTabComponent) aLambdaS126S1200000_46.l2).k;
        if (interfaceC790530Usy != null) {
            interfaceC790530Usy.LIZ(12, aLambdaS126S1200000_46.s0);
        }
        C1BN7 c1bn7 = ((C2207911BMs) aLambdaS126S1200000_46.l1).LJI;
        InterfaceC21636619fF.LIZ.getClass();
        IEnterTabPredict.SCENE scene = IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP;
        Fragment fragment = ((MFTopTabComponent) aLambdaS126S1200000_46.l2).getFragment();
        LifecycleOwner viewLifecycleOwner = null;
        if (fragment != null) {
            viewLifecycleOwner = fragment.getViewLifecycleOwner();
        }
        if (!C1BRW.LIZ(c1bn7, scene, viewLifecycleOwner) && (c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
            c1bqv.LJJJZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S1200000_46(String str, SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = songListInfo;
        this.l1 = playlistChangeActionEnum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS126S1200000_46(BaseGuideUseLunaNewStyleDialog baseGuideUseLunaNewStyleDialog, BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog2, C2196331Aqq c2196331Aqq, String str) {
        super(1);
        this.$t = str;
        this.l2 = baseGuideUseLunaNewStyleDialog;
        this.l1 = baseGuideUseLunaNewStyleDialog2;
        this.s0 = c2196331Aqq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S1200000_46(InterfaceC1006720cCB interfaceC1006720cCB, InterfaceC1790950wb4 interfaceC1790950wb4, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC1006720cCB;
        this.l1 = interfaceC1790950wb4;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S1200000_46(MFTopTabComponent mFTopTabComponent, String str, C2207911BMs c2207911BMs, int i) {
        super(1);
        this.$t = i;
        this.l2 = mFTopTabComponent;
        this.s0 = str;
        this.l1 = c2207911BMs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS126S1200000_46(RedPacketFollowViewModel redPacketFollowViewModel, RedPacketFollowViewModel redPacketFollowViewModel2, String str, Function1<? super C2185491AYm, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = redPacketFollowViewModel;
        this.s0 = redPacketFollowViewModel2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS126S1200000_46(C2190471AhO c2190471AhO, C2190471AhO c2190471AhO2, String str, List<DspMusicItemStruct> list) {
        super(1);
        this.$t = list;
        this.l2 = c2190471AhO;
        this.s0 = c2190471AhO2;
        this.l1 = str;
    }
}
