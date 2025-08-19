package kotlin.jvm.internal;

import X.C1297240jkl;
import X.C1297660jlR;
import X.C2187091Abw;
import X.C2194581Ao1;
import X.C2195711Apq;
import X.C2195741Apt;
import X.C2196101AqT;
import X.C2196111AqU;
import X.InterfaceC1659530tB6;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import Y.AConsumerS133S0100000_46;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionBannerExportService;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.service.TransferService;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMCheckMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaStatus;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabPageExtensionsFactory;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabPageExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS121S0400000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS121S0400000_46 aLambdaS121S0400000_46, Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            C2187091Abw.LIZJ(zBooleanValue, ((ProfileNaviState) aLambdaS121S0400000_46.l1).isFirstCreate());
            ((ProfileNaviPublishFragment) aLambdaS121S0400000_46.l3).wV();
            ((Function0) aLambdaS121S0400000_46.l2).invoke();
        } else {
            Function0 function0 = (Function0) aLambdaS121S0400000_46.l0;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS121S0400000_46 aLambdaS121S0400000_46, Object obj) {
        String str;
        C2196101AqT c2196101AqT = (C2196101AqT) obj;
        if (c2196101AqT != null) {
            str = c2196101AqT.LIZ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            MusicDiversionBannerExportService musicDiversionBannerExportService = (MusicDiversionBannerExportService) aLambdaS121S0400000_46.l3;
            GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS121S0400000_46.l2;
            HashMap map = (HashMap) aLambdaS121S0400000_46.l0;
            musicDiversionBannerExportService.getClass();
            MusicDiversionBannerExportService.LIZLLL(str, guideUseLunaScene, c2196101AqT, map, false);
        } else {
            MusicDiversionBannerExportService musicDiversionBannerExportService2 = (MusicDiversionBannerExportService) aLambdaS121S0400000_46.l3;
            GuideUseLunaScene guideUseLunaScene2 = (GuideUseLunaScene) aLambdaS121S0400000_46.l2;
            C2196111AqU c2196111AqU = (C2196111AqU) aLambdaS121S0400000_46.l1;
            HashMap map2 = (HashMap) aLambdaS121S0400000_46.l0;
            musicDiversionBannerExportService2.getClass();
            MusicDiversionBannerExportService.LIZJ(guideUseLunaScene2, c2196111AqU, c2196101AqT, map2, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS121S0400000_46 aLambdaS121S0400000_46, Object obj) {
        boolean z;
        Boolean value;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        int iIntValue = ((Number) obj).intValue();
        boolean z2 = true;
        if (iIntValue > 0) {
            if (SettingsManager.getInstance().getBooleanValue("playlet_cold_start_auto_close_skylight", false) && !Intrinsics.areEqual(PlayletTabLogger.LJII.getValue(), Boolean.TRUE)) {
                SharedPrefHelper sharedPrefHelper = ((PlayletTabPageExtensionsFactory) aLambdaS121S0400000_46.l2).a;
                if (sharedPrefHelper != null && sharedPrefHelper.LJ("PlayletTabPageSkyLightShown", false)) {
                    PlayletTabPageExtensionsFactory$getSkyViewProvider$1 playletTabPageExtensionsFactory$getSkyViewProvider$1 = (PlayletTabPageExtensionsFactory$getSkyViewProvider$1) aLambdaS121S0400000_46.l3;
                    InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aLambdaS121S0400000_46.l0;
                    playletTabPageExtensionsFactory$getSkyViewProvider$1.getClass();
                    PlayletTabPageExtensionsFactory$getSkyViewProvider$1.LJJIIZ(interfaceC1659530tB6, false);
                    z = false;
                } else {
                    PlayletTabPageExtensionsFactory$getSkyViewProvider$1 playletTabPageExtensionsFactory$getSkyViewProvider$12 = (PlayletTabPageExtensionsFactory$getSkyViewProvider$1) aLambdaS121S0400000_46.l3;
                    InterfaceC1659530tB6 interfaceC1659530tB62 = (InterfaceC1659530tB6) aLambdaS121S0400000_46.l0;
                    playletTabPageExtensionsFactory$getSkyViewProvider$12.getClass();
                    PlayletTabPageExtensionsFactory$getSkyViewProvider$1.LJJIIZ(interfaceC1659530tB62, true);
                    SharedPrefHelper sharedPrefHelper2 = ((PlayletTabPageExtensionsFactory) aLambdaS121S0400000_46.l2).a;
                    if (sharedPrefHelper2 != null && (sharedPreferences = sharedPrefHelper2.LIZ) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("PlayletTabPageSkyLightShown", true)) != null) {
                        editorPutBoolean.commit();
                    }
                }
            } else {
                PlayletTabPageExtensionsFactory$getSkyViewProvider$1 playletTabPageExtensionsFactory$getSkyViewProvider$13 = (PlayletTabPageExtensionsFactory$getSkyViewProvider$1) aLambdaS121S0400000_46.l3;
                InterfaceC1659530tB6 interfaceC1659530tB63 = (InterfaceC1659530tB6) aLambdaS121S0400000_46.l0;
                playletTabPageExtensionsFactory$getSkyViewProvider$13.getClass();
                PlayletTabPageExtensionsFactory$getSkyViewProvider$1.LJJIIZ(interfaceC1659530tB63, true);
            }
            z = true;
        } else {
            z = false;
        }
        PlayletXTabSkyLightView playletXTabSkyLightView = ((PlayletTabPageExtensionsFactory) aLambdaS121S0400000_46.l2).g;
        if (playletXTabSkyLightView != null) {
            Map<String, String> map = (Map) aLambdaS121S0400000_46.l1;
            MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LIZJ;
            if (mutableLiveData != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (iIntValue <= 0 || !z) {
                z2 = false;
            }
            playletXTabSkyLightView.LJ(map, value, Boolean.valueOf(z2), null);
        }
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJIIIZ == 0) {
            c1297660jlRLIZIZ.LJIIIZ = jCurrentTimeMillis;
        }
        if (C1297240jkl.LIZIZ("homepage_playlet_stream").LJIIJJI >= 0) {
            C1297240jkl.LIZIZ("homepage_playlet_stream").LIZ();
            C1297240jkl.LIZIZ("homepage_playlet_stream").LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS121S0400000_46 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS121S0400000_46.invoke$2(kotlin.jvm.internal.ALambdaS121S0400000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS121S0400000_46 aLambdaS121S0400000_46, Object obj) {
        IPlayable lunaOriginData;
        NetMediaStatus netMediaStatus;
        Integer status;
        boolean z;
        int iIntValue;
        Integer status2;
        Integer status3;
        Object next;
        MDLunaDataSource mDLunaDataSource;
        NetMCheckMediaResponse netMCheckMediaResponse = (NetMCheckMediaResponse) obj;
        C2194581Ao1 current = ((InterfaceC2194801AoN) aLambdaS121S0400000_46.l2).getCurrent();
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (Intrinsics.areEqual(lunaOriginData, (IPlayable) aLambdaS121S0400000_46.l0)) {
            C2195711Apq c2195711Apq = (C2195711Apq) aLambdaS121S0400000_46.l3;
            Intrinsics.checkNotNull(netMCheckMediaResponse);
            String playId = ((IPlayable) aLambdaS121S0400000_46.l0).getPlayId();
            c2195711Apq.getClass();
            List<NetMediaStatus> listLJJLIIIJLJLI = netMCheckMediaResponse.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                Iterator<T> it = listLJJLIIIJLJLI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((NetMediaStatus) next).getId(), playId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                netMediaStatus = (NetMediaStatus) next;
            } else {
                netMediaStatus = null;
            }
            ((C2195711Apq) aLambdaS121S0400000_46.l3).getClass();
            if (netMediaStatus != null) {
                status = netMediaStatus.getStatus();
            } else {
                status = null;
            }
            if (status != null && (status2 = netMediaStatus.getStatus()) != null && status2.intValue() != 0 && (status3 = netMediaStatus.getStatus()) != null && status3.intValue() != 40) {
                z = false;
            } else {
                z = true;
            }
            if (netMediaStatus != null) {
                C2195711Apq c2195711Apq2 = (C2195711Apq) aLambdaS121S0400000_46.l3;
                StatusInfo statusInfo = netMCheckMediaResponse.getStatusInfo();
                if (statusInfo != null) {
                    statusInfo.getLogId();
                }
                c2195711Apq2.getClass();
                Integer riskResult = netMediaStatus.getRiskResult();
                if (riskResult != null) {
                    iIntValue = riskResult.intValue();
                } else {
                    iIntValue = -1;
                }
                c2195711Apq2.f = iIntValue;
            }
            ((C2195711Apq) aLambdaS121S0400000_46.l3).c = new C2195741Apt((IPlayable) aLambdaS121S0400000_46.l0, z);
            if (!z) {
                C2195711Apq c2195711Apq3 = (C2195711Apq) aLambdaS121S0400000_46.l3;
                if (netMediaStatus != null) {
                    netMediaStatus.getStatus();
                }
                C2195741Apt c2195741Apt = c2195711Apq3.c;
                if (c2195741Apt != null && !c2195741Apt.LIZJ) {
                    c2195741Apt.LIZJ = true;
                }
                ((InterfaceC2194661Ao9) aLambdaS121S0400000_46.l1).pause(C2195711Apq.i);
                if (((C2195711Apq) aLambdaS121S0400000_46.l3).c != null) {
                    ((InterfaceC2194801AoN) aLambdaS121S0400000_46.l2).LJI(-1);
                }
                C2195711Apq c2195711Apq4 = (C2195711Apq) aLambdaS121S0400000_46.l3;
                InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) aLambdaS121S0400000_46.l2;
                IPlayable iPlayable = (IPlayable) aLambdaS121S0400000_46.l0;
                c2195711Apq4.getClass();
                if (ActivityStack.isAppBackGround()) {
                    if (c2195711Apq4.d && interfaceC2194801AoN.LJI(-1)) {
                        interfaceC2194801AoN.LJJJI(null);
                    }
                } else {
                    c2195711Apq4.b = Observable.just(iPlayable).delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(c2195711Apq4, interfaceC2194801AoN, 149), 112), new AConsumerS133S0100000_46((Function1) AFLambdaS382S0000000_24.get$arr$(107), 112));
                }
                ((C2195711Apq) aLambdaS121S0400000_46.l3).e = false;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S0400000_46(PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory, PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory2, PlayletTabPageExtensionsFactory$getSkyViewProvider$1 playletTabPageExtensionsFactory$getSkyViewProvider$1, InterfaceC1659530tB6 interfaceC1659530tB6, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = playletTabPageExtensionsFactory;
        this.l3 = playletTabPageExtensionsFactory2;
        this.l0 = playletTabPageExtensionsFactory$getSkyViewProvider$1;
        this.l1 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0400000_46(TransferSendParams transferSendParams, FragmentActivity fragmentActivity, TransferService transferService, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l2 = transferSendParams;
        this.l0 = fragmentActivity;
        this.l3 = transferService;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0400000_46(InterfaceC2194801AoN interfaceC2194801AoN, IPlayable iPlayable, C2195711Apq c2195711Apq, InterfaceC2194661Ao9 interfaceC2194661Ao9, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC2194801AoN;
        this.l0 = iPlayable;
        this.l3 = c2195711Apq;
        this.l1 = interfaceC2194661Ao9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S0400000_46(ProfileNaviState profileNaviState, ProfileNaviState profileNaviState2, ProfileNaviPublishFragment profileNaviPublishFragment, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l1 = profileNaviState;
        this.l3 = profileNaviState2;
        this.l2 = profileNaviPublishFragment;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S0400000_46(MusicDiversionBannerExportService musicDiversionBannerExportService, MusicDiversionBannerExportService musicDiversionBannerExportService2, GuideUseLunaScene guideUseLunaScene, C2196111AqU c2196111AqU, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = musicDiversionBannerExportService;
        this.l2 = musicDiversionBannerExportService2;
        this.l1 = guideUseLunaScene;
        this.l0 = c2196111AqU;
    }
}
