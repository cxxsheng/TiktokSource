package kotlin.jvm.internal;

import X.C1484910odS;
import X.C1511300pK1;
import X.C1618620s77;
import X.C1FZO;
import X.C20300514Oq;
import X.C21285618Bn;
import X.C2211401Ba3;
import X.C2211411Ba4;
import X.C2238841CdD;
import X.C2321321Fmx;
import X.C2339871Gbm;
import X.C2340811GdI;
import X.C2340821GdJ;
import X.C2341011Gdc;
import X.C2341021Gdd;
import X.C2341281Ge3;
import X.C2341291Ge4;
import X.C2341301Ge5;
import X.C2341311Ge6;
import X.C2341321Ge7;
import X.C2341331Ge8;
import X.C2341391GeE;
import X.C2341401GeF;
import X.C2343131Gh2;
import X.C2343441GhX;
import X.C2343451GhY;
import X.C282480AvT;
import X.C282490AvU;
import X.C780910UdS;
import X.C780930UdU;
import X.C857530Xdk;
import X.C953050anc;
import X.C953060and;
import X.C953080anf;
import X.C953090ang;
import X.InterfaceC2340831GdK;
import X.InterfaceC2341261Ge1;
import X.InterfaceC2341271Ge2;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.bean.ServerTimeExtra;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class ALambdaS0S4100200_51 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public long j6;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4100200_51 aLambdaS0S4100200_51, Object obj) {
        ServerTimeExtra serverTimeExtra;
        C2341321Ge7 c2341321Ge7;
        boolean zAreEqual;
        String str;
        String strLIZIZ;
        Integer numLIZIZ;
        C2341281Ge3 c2341281Ge3;
        C2341321Ge7 c2341321Ge72;
        C2341021Gdd c2341021GddFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        InterfaceC2341261Ge1 interfaceC2341261Ge1;
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1;
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService;
        C2341281Ge3 c2341281Ge3LIZ;
        C2341301Ge5 c2341301Ge5LIZLLL;
        C2341281Ge3 c2341281Ge3LIZ2;
        Map<String, C2341321Ge7> mapLIZIZ;
        C2341321Ge7 c2341321Ge73;
        C2343441GhX c2343441GhXLIZIZ;
        C953050anc c953050ancLIZJ;
        List<C953080anf> listLIZ;
        C2343441GhX c2343441GhXLIZIZ2;
        C2341281Ge3 c2341281Ge3LIZ3;
        Map<String, C2341321Ge7> mapLIZIZ2;
        C2341281Ge3 c2341281Ge3LIZ4;
        C2341301Ge5 c2341301Ge5LIZLLL2;
        String str2 = (String) obj;
        C780910UdS c780910UdS = (C780910UdS) GsonProtectorUtils.fromJson(LiveLifeSaaSUtil.LIZJ(), str2, C780910UdS.class);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS0S4100200_51.j5;
        String strLIZ = null;
        if (c780910UdS != null && (c2341281Ge3LIZ4 = c780910UdS.LIZ()) != null && (c2341301Ge5LIZLLL2 = c2341281Ge3LIZ4.LIZLLL()) != null) {
            serverTimeExtra = new ServerTimeExtra(c2341301Ge5LIZLLL2.LJFF(), c2341301Ge5LIZLLL2.LJ());
        } else {
            serverTimeExtra = null;
        }
        if (c780910UdS != null && (c2341281Ge3LIZ3 = c780910UdS.LIZ()) != null && (mapLIZIZ2 = c2341281Ge3LIZ3.LIZIZ()) != null) {
            c2341321Ge7 = mapLIZIZ2.get("groupon");
        } else {
            c2341321Ge7 = null;
        }
        if (c2341321Ge7 != null && (c2343441GhXLIZIZ2 = c2341321Ge7.LIZIZ()) != null) {
            zAreEqual = Intrinsics.areEqual(c2343441GhXLIZIZ2.LIZIZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str3 = "0";
        if (!zAreEqual || c2341321Ge7 == null || (c953050ancLIZJ = c2341321Ge7.LIZJ()) == null || (listLIZ = c953050ancLIZJ.LIZ()) == null || listLIZ.isEmpty()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        String str4 = aLambdaS0S4100200_51.s3;
        if (c780910UdS != null && (c2341281Ge3LIZ2 = c780910UdS.LIZ()) != null && (mapLIZIZ = c2341281Ge3LIZ2.LIZIZ()) != null && (c2341321Ge73 = mapLIZIZ.get("groupon")) != null && (c2343441GhXLIZIZ = c2341321Ge73.LIZIZ()) != null && Intrinsics.areEqual(c2343441GhXLIZIZ.LIZIZ(), Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        }
        C2340811GdI.LJI(str4, jElapsedRealtime, true, str3, null, aLambdaS0S4100200_51.s0, serverTimeExtra, aLambdaS0S4100200_51.s2, str, null, 1056);
        if (c780910UdS != null && (c2341281Ge3LIZ = c780910UdS.LIZ()) != null && (c2341301Ge5LIZLLL = c2341281Ge3LIZ.LIZLLL()) != null) {
            strLIZIZ = c2341301Ge5LIZLLL.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(aLambdaS0S4100200_51.s3);
        if (fragmentActivityLIZ != null && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            iLiveLocalLifeService.setLifeShareId(fragmentActivityLIZ, strLIZIZ);
        }
        if (c780910UdS != null && (numLIZIZ = c780910UdS.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            C2341281Ge3 c2341281Ge3LIZ5 = c780910UdS.LIZ();
            if (c2341281Ge3LIZ5 == null) {
                InterfaceC2340831GdK interfaceC2340831GdK = (InterfaceC2340831GdK) aLambdaS0S4100200_51.l4;
                LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("201");
                if (interfaceC2340831GdK != null) {
                    interfaceC2340831GdK.onFailed(new Throwable("empty data"));
                }
            } else {
                if (C2321321Fmx.LJI(aLambdaS0S4100200_51.j6, aLambdaS0S4100200_51.s3)) {
                    Map<String, C2341321Ge7> mapLIZIZ3 = c2341281Ge3LIZ5.LIZIZ();
                    if (mapLIZIZ3 != null) {
                        c2341321Ge72 = mapLIZIZ3.get("groupon");
                    } else {
                        c2341321Ge72 = null;
                    }
                    String strLJI = c2341281Ge3LIZ5.LJI();
                    if (strLJI != null) {
                        LiveLifeSaaSUtil.LJI().LIZ(aLambdaS0S4100200_51.j6, C282490AvU.LIZ(strLJI, aLambdaS0S4100200_51.s3));
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(aLambdaS0S4100200_51.s3);
                    if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ2.el1()) != null) {
                        mutableLiveDataEl1.setValue(c780910UdS.LIZ());
                    }
                    C2341391GeE c2341391GeELIZ = c2341281Ge3LIZ5.LIZ();
                    if (c2341391GeELIZ != null && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(aLambdaS0S4100200_51.s3)) != null && (interfaceC2341261Ge1 = liveLocalLifeViewModelLIZ.s) != null) {
                        interfaceC2341261Ge1.LJIIIIZZ(c2341391GeELIZ);
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(aLambdaS0S4100200_51.s3);
                    if (liveLocalLifeViewModelLIZ3 != null) {
                        liveLocalLifeViewModelLIZ3.ol1(str2, Long.valueOf(c780910UdS.LIZ().LJIIIZ()), c780910UdS.LIZ().LIZLLL());
                    }
                    C2339871Gbm.LIZIZ = c2341281Ge3LIZ5.LJIIIZ();
                    C2339871Gbm.LIZ = System.currentTimeMillis();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(aLambdaS0S4100200_51.s3);
                    if (liveLocalLifeViewModelLIZ4 != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ4.fl1()) != null) {
                        c2341281Ge3 = c2341281Ge3LIZ5;
                        c2341021GddFl1.LIZ(c2341281Ge3LIZ5, c2341321Ge72, c2341281Ge3LIZ5.LIZLLL(), aLambdaS0S4100200_51.j5, jElapsedRealtime, c2341281Ge3LIZ5.LJIIIZ(), aLambdaS0S4100200_51.s1, aLambdaS0S4100200_51.j6);
                    } else {
                        c2341281Ge3 = c2341281Ge3LIZ5;
                    }
                } else {
                    c2341281Ge3 = c2341281Ge3LIZ5;
                    LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("205");
                }
                HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_card_api_success");
                InterfaceC2340831GdK interfaceC2340831GdK2 = (InterfaceC2340831GdK) aLambdaS0S4100200_51.l4;
                if (interfaceC2340831GdK2 != null) {
                    String strLJI2 = c2341281Ge3.LJI();
                    C1484910odS c1484910odSLIZJ = c2341281Ge3.LIZJ();
                    C2211401Ba3 c2211401Ba3LJII = c2341281Ge3.LJII();
                    if (c2211401Ba3LJII != null) {
                        strLIZ = c2211401Ba3LJII.LIZ();
                    }
                    interfaceC2340831GdK2.LIZ(new C1618620s77("", strLJI2, c1484910odSLIZJ, strLIZ, c2341281Ge3.LJIIJJI(), c2341281Ge3.LJIIJ(), GsonProtectorUtils.toJson(LiveLifeSaaSUtil.LIZJ(), c2341281Ge3)));
                }
            }
        } else {
            LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("201");
            InterfaceC2340831GdK interfaceC2340831GdK3 = (InterfaceC2340831GdK) aLambdaS0S4100200_51.l4;
            if (interfaceC2340831GdK3 != null) {
                interfaceC2340831GdK3.onFailed(new Throwable("server error"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4100200_51 aLambdaS0S4100200_51, Object obj) throws JSONException {
        com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra serverTimeExtra;
        C2341331Ge8 c2341331Ge8;
        boolean zAreEqual;
        String str;
        String strLIZIZ;
        Integer numLIZIZ;
        C2341331Ge8 c2341331Ge82;
        C2341011Gdc c2341011GdcFl1;
        com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        InterfaceC2341271Ge2 interfaceC2341271Ge2;
        MutableLiveData<C2341291Ge4> mutableLiveDataEl1;
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService;
        C2341291Ge4 c2341291Ge4LIZ;
        C2341311Ge6 c2341311Ge6LIZLLL;
        C2341291Ge4 c2341291Ge4LIZ2;
        Map<String, C2341331Ge8> mapLIZIZ;
        C2341331Ge8 c2341331Ge83;
        C2343451GhY c2343451GhYLIZIZ;
        C953060and c953060andLIZJ;
        List<C953090ang> listLIZ;
        C2343451GhY c2343451GhYLIZIZ2;
        C2341291Ge4 c2341291Ge4LIZ3;
        Map<String, C2341331Ge8> mapLIZIZ2;
        C2341291Ge4 c2341291Ge4LIZ4;
        C2341311Ge6 c2341311Ge6LIZLLL2;
        String str2 = (String) obj;
        C780930UdU c780930UdU = (C780930UdU) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), str2, C780930UdU.class);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS0S4100200_51.j5;
        String strLIZ = null;
        if (c780930UdU != null && (c2341291Ge4LIZ4 = c780930UdU.LIZ()) != null && (c2341311Ge6LIZLLL2 = c2341291Ge4LIZ4.LIZLLL()) != null) {
            serverTimeExtra = new com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra(c2341311Ge6LIZLLL2.LJFF(), c2341311Ge6LIZLLL2.LJ());
        } else {
            serverTimeExtra = null;
        }
        if (c780930UdU != null && (c2341291Ge4LIZ3 = c780930UdU.LIZ()) != null && (mapLIZIZ2 = c2341291Ge4LIZ3.LIZIZ()) != null) {
            c2341331Ge8 = mapLIZIZ2.get("groupon");
        } else {
            c2341331Ge8 = null;
        }
        if (c2341331Ge8 != null && (c2343451GhYLIZIZ2 = c2341331Ge8.LIZIZ()) != null) {
            zAreEqual = Intrinsics.areEqual(c2343451GhYLIZIZ2.LIZIZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str3 = "0";
        if (!zAreEqual || c2341331Ge8 == null || (c953060andLIZJ = c2341331Ge8.LIZJ()) == null || (listLIZ = c953060andLIZJ.LIZ()) == null || listLIZ.isEmpty()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        String str4 = aLambdaS0S4100200_51.s3;
        if (c780930UdU != null && (c2341291Ge4LIZ2 = c780930UdU.LIZ()) != null && (mapLIZIZ = c2341291Ge4LIZ2.LIZIZ()) != null && (c2341331Ge83 = mapLIZIZ.get("groupon")) != null && (c2343451GhYLIZIZ = c2341331Ge83.LIZIZ()) != null && Intrinsics.areEqual(c2343451GhYLIZIZ.LIZIZ(), Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        }
        C2340821GdJ.LJI(str4, jElapsedRealtime, true, str3, null, aLambdaS0S4100200_51.s0, serverTimeExtra, aLambdaS0S4100200_51.s2, str, null, 1056);
        if (c780930UdU != null && (c2341291Ge4LIZ = c780930UdU.LIZ()) != null && (c2341311Ge6LIZLLL = c2341291Ge4LIZ.LIZLLL()) != null) {
            strLIZIZ = c2341311Ge6LIZLLL.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(aLambdaS0S4100200_51.s3);
        if (fragmentActivityLIZ != null && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            iLiveLocalLifeService.setLifeShareId(fragmentActivityLIZ, strLIZIZ);
        }
        if (c780930UdU != null && (numLIZIZ = c780930UdU.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            C2341291Ge4 c2341291Ge4LIZ5 = c780930UdU.LIZ();
            if (c2341291Ge4LIZ5 == null) {
                InterfaceC2340831GdK interfaceC2340831GdK = (InterfaceC2340831GdK) aLambdaS0S4100200_51.l4;
                C2343131Gh2.LJIIL("201");
                if (interfaceC2340831GdK != null) {
                    interfaceC2340831GdK.onFailed(new Throwable("empty data"));
                }
            } else {
                if (C1FZO.LJI(aLambdaS0S4100200_51.j6, aLambdaS0S4100200_51.s3)) {
                    Map<String, C2341331Ge8> mapLIZIZ3 = c2341291Ge4LIZ5.LIZIZ();
                    if (mapLIZIZ3 != null) {
                        c2341331Ge82 = mapLIZIZ3.get("groupon");
                    } else {
                        c2341331Ge82 = null;
                    }
                    String strLJI = c2341291Ge4LIZ5.LJI();
                    if (strLJI != null) {
                        LiveAdOuterService.LJIIL().LIZ(aLambdaS0S4100200_51.j6, C282480AvT.LIZ(strLJI, aLambdaS0S4100200_51.s3));
                    }
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(aLambdaS0S4100200_51.s3);
                    if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ2.el1()) != null) {
                        mutableLiveDataEl1.setValue(c780930UdU.LIZ());
                    }
                    C2341401GeF c2341401GeFLIZ = c2341291Ge4LIZ5.LIZ();
                    if (c2341401GeFLIZ != null && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(aLambdaS0S4100200_51.s3)) != null && (interfaceC2341271Ge2 = liveLocalLifeViewModelLIZ.s) != null) {
                        interfaceC2341271Ge2.LJII(c2341401GeFLIZ);
                    }
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(aLambdaS0S4100200_51.s3);
                    if (liveLocalLifeViewModelLIZ3 != null) {
                        liveLocalLifeViewModelLIZ3.ol1(str2, Long.valueOf(c780930UdU.LIZ().LJIIIZ()), c780930UdU.LIZ().LIZLLL());
                    }
                    C21285618Bn.LIZIZ = c2341291Ge4LIZ5.LJIIIZ();
                    C21285618Bn.LIZ = System.currentTimeMillis();
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(aLambdaS0S4100200_51.s3);
                    if (liveLocalLifeViewModelLIZ4 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ4.fl1()) != null) {
                        c2341011GdcFl1.LIZ(c2341291Ge4LIZ5, c2341331Ge82, c2341291Ge4LIZ5.LIZLLL(), aLambdaS0S4100200_51.j5, jElapsedRealtime, c2341291Ge4LIZ5.LJIIIZ(), aLambdaS0S4100200_51.s1, aLambdaS0S4100200_51.j6);
                    }
                } else {
                    C2343131Gh2.LJIIL("205");
                }
                C2238841CdD.LIZ(new C20300514Oq("live_life_card_api_success"));
                InterfaceC2340831GdK interfaceC2340831GdK2 = (InterfaceC2340831GdK) aLambdaS0S4100200_51.l4;
                if (interfaceC2340831GdK2 != null) {
                    String strLJI2 = c2341291Ge4LIZ5.LJI();
                    C1484910odS c1484910odSLIZJ = c2341291Ge4LIZ5.LIZJ();
                    C2211411Ba4 c2211411Ba4LJII = c2341291Ge4LIZ5.LJII();
                    if (c2211411Ba4LJII != null) {
                        strLIZ = c2211411Ba4LJII.LIZ();
                    }
                    interfaceC2340831GdK2.LIZ(new C1618620s77("", strLJI2, c1484910odSLIZJ, strLIZ, c2341291Ge4LIZ5.LJIIJJI(), c2341291Ge4LIZ5.LJIIJ(), GsonUtil.toJson(c2341291Ge4LIZ5)));
                }
            }
        } else {
            C2343131Gh2.LJIIL("201");
            InterfaceC2340831GdK interfaceC2340831GdK3 = (InterfaceC2340831GdK) aLambdaS0S4100200_51.l4;
            if (interfaceC2340831GdK3 != null) {
                interfaceC2340831GdK3.onFailed(new Throwable("server error"));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4100200_51(long j, String str, String str2, String str3, InterfaceC2340831GdK interfaceC2340831GdK, long j2, String str4, int i) {
        super(1);
        this.$t = i;
        this.j5 = j;
        this.s3 = str;
        this.s0 = str2;
        this.s2 = str3;
        this.l4 = interfaceC2340831GdK;
        this.j6 = j2;
        this.s1 = str4;
    }
}
