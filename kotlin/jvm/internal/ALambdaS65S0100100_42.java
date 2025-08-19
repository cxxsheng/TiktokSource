package kotlin.jvm.internal;

import X.C1298900jnR;
import X.C1489200okN;
import X.C16D1;
import X.C16D7;
import X.C20529915Ew;
import X.C20605015dF;
import X.C20617115fC;
import X.C20618515fQ;
import X.C20619115fW;
import X.C20620315fi;
import X.C20779816Cz;
import X.InterfaceC410620Fwf;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductResponse;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.invite.multiselect.MultiSelectPanelModel;
import com.ss.android.ugc.aweme.poi.model.PoiFeedApiDuration;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS65S0100100_42 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S0100100_42 aLambdaS65S0100100_42, Object obj) {
        List<C20605015dF> results = (List) obj;
        Intrinsics.checkNotNullParameter(results, "results");
        MultiSelectPanelModel multiSelectPanelModel = (MultiSelectPanelModel) aLambdaS65S0100100_42.l0;
        multiSelectPanelModel.LIZLLL = results;
        multiSelectPanelModel.LIZIZ(aLambdaS65S0100100_42.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0100100_42 aLambdaS65S0100100_42, Object obj) {
        int iIntValue;
        String strLIZLLL;
        Integer numLIZ;
        InFeedProductResponse inFeedProductResponse = (InFeedProductResponse) obj;
        SystemClock.uptimeMillis();
        InFeedProductRepository inFeedProductRepository = (InFeedProductRepository) aLambdaS65S0100100_42.l0;
        boolean zLIZIZ = true;
        inFeedProductRepository.f++;
        C20620315fi page = inFeedProductResponse.getPage();
        if (page != null && (numLIZ = page.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        inFeedProductRepository.h = iIntValue;
        InFeedProductRepository inFeedProductRepository2 = (InFeedProductRepository) aLambdaS65S0100100_42.l0;
        C20619115fW extra = inFeedProductResponse.getExtra();
        if (extra != null) {
            strLIZLLL = extra.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        inFeedProductRepository2.i = strLIZLLL;
        List<InFeedProductV2> cardsV2 = inFeedProductResponse.getCardsV2();
        if (cardsV2 != null && !cardsV2.isEmpty()) {
            ((InFeedProductRepository) aLambdaS65S0100100_42.l0).LJJI(inFeedProductResponse.getCardsV2(), inFeedProductResponse.getExtra(), false);
            ((ArrayList) ((InFeedProductRepository) aLambdaS65S0100100_42.l0).j).addAll(inFeedProductResponse.getCardsV2());
            C1298900jnR c1298900jnR = ((InFeedProductRepository) aLambdaS65S0100100_42.l0).e;
            c1298900jnR.a = 1;
            c1298900jnR.post(null, null);
        } else {
            C1298900jnR c1298900jnR2 = ((InFeedProductRepository) aLambdaS65S0100100_42.l0).e;
            c1298900jnR2.a = 0;
            c1298900jnR2.post(null, null);
        }
        try {
            InFeedProductRepository inFeedProductRepository3 = (InFeedProductRepository) aLambdaS65S0100100_42.l0;
            if (inFeedProductRepository3.z) {
                Consumer<C20617115fC> consumer = inFeedProductRepository3.l;
                if (consumer != null) {
                    Boolean bool = Boolean.TRUE;
                    List<InFeedProductV2> list = inFeedProductRepository3.j;
                    C20620315fi page2 = inFeedProductResponse.getPage();
                    if (page2 != null) {
                        zLIZIZ = page2.LIZIZ();
                    }
                    consumer.accept(new C20617115fC(zLIZIZ, false, list, bool));
                }
                C20618515fQ c20618515fQ = (C20618515fQ) ((InFeedProductRepository) aLambdaS65S0100100_42.l0).o.getValue();
                List<InFeedProductV2> list2 = ((InFeedProductRepository) aLambdaS65S0100100_42.l0).j;
                c20618515fQ.getClass();
                C20618515fQ.LIZ(list2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.dat.rep3.InFeedProductRepository$loadProductFeed$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                str = message;
            }
            ECExceptionMonitor.ensureNotReachHere(str);
        }
        InFeedProductRepository inFeedProductRepository4 = (InFeedProductRepository) aLambdaS65S0100100_42.l0;
        inFeedProductRepository4.n = false;
        if (inFeedProductRepository4.v) {
            inFeedProductRepository4.x = System.currentTimeMillis();
            ((InFeedProductRepository) aLambdaS65S0100100_42.l0).v = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0100100_42 aLambdaS65S0100100_42, Object obj) {
        String imprId;
        RecommendList recommendList = (RecommendList) obj;
        if (recommendList != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS65S0100100_42.j1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch ");
            sb.append(recommendList.getUserList().size());
            sb.append(" recommended users cost ");
            sb.append(jCurrentTimeMillis);
            sb.append(" ms");
            C20529915Ew.LIZ(StringBuilderCache.release(sb));
            MultiSelectPanelModel multiSelectPanelModel = (MultiSelectPanelModel) aLambdaS65S0100100_42.l0;
            List<User> userList = recommendList.getUserList();
            Intrinsics.checkNotNullExpressionValue(userList, "getUserList(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
            int i = 0;
            for (User user : userList) {
                C20605015dF c20605015dF = new C20605015dF();
                c20605015dF.LIZ = 8;
                IMUser.Companion companion = IMUser.Companion;
                Intrinsics.checkNotNull(user);
                c20605015dF.LIZJ = companion.fromUser(user);
                Bundle bundle = new Bundle();
                int i2 = i + 1;
                bundle.putInt("imprOrder", i);
                LogPbBean logPb = recommendList.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                bundle.putString("reqId", imprId);
                bundle.putString("recReason", user.getRecommendReason());
                bundle.putString("recUserType", RelationService.INSTANCE.recommendService().LJIIIIZZ(user));
                c20605015dF.LIZIZ = bundle;
                arrayList.add(c20605015dF);
                i = i2;
            }
            multiSelectPanelModel.LJ = arrayList;
            ((MultiSelectPanelModel) aLambdaS65S0100100_42.l0).LIZIZ(aLambdaS65S0100100_42.j1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS65S0100100_42 aLambdaS65S0100100_42, Object obj) {
        Exception exc;
        long nextCursor;
        int totalDuration;
        Throwable th = (Throwable) obj;
        ((C20779816Cz) aLambdaS65S0100100_42.l0).k = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS65S0100100_42.j1;
        ((C20779816Cz) aLambdaS65S0100100_42.l0).LJIJJ(0, "", "0", th.getMessage(), Long.valueOf(jElapsedRealtime));
        TradeDouDurationManager.LJI = jElapsedRealtime;
        TradeDouDurationManager.LJIIIIZZ = "0";
        TradeDouDurationManager.LJIIJ = 0;
        TradeDouDurationManager.LIZ();
        C1489200okN.LIZ.getClass();
        C1489200okN.LIZIZ = null;
        MutableLiveData<PoiAwemeFeedResponse> mutableLiveData = C16D1.LIZ;
        PoiAwemeFeedResponse value = mutableLiveData.getValue();
        if (value != null) {
            PoiFeedApiDuration poiFeedApiDurationLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
            if (poiFeedApiDurationLJJLIIIJLLLLLLLZ != null) {
                totalDuration = poiFeedApiDurationLJJLIIIJLLLLLLLZ.getTotalDuration();
            } else {
                totalDuration = 0;
            }
            C16D7.LJFF = totalDuration;
        }
        ((C20779816Cz) aLambdaS65S0100100_42.l0).mIsLoading = false;
        PoiAwemeFeedResponse value2 = mutableLiveData.getValue();
        if (value2 != null && value2.getAwemes().size() != 0) {
            C20779816Cz c20779816Cz = (C20779816Cz) aLambdaS65S0100100_42.l0;
            PoiAwemeFeedResponse value3 = mutableLiveData.getValue();
            if (value3 != null) {
                nextCursor = value3.getNextCursor();
            } else {
                nextCursor = 2;
            }
            c20779816Cz.h = nextCursor;
            ((C20779816Cz) aLambdaS65S0100100_42.l0).handleData(mutableLiveData.getValue());
            C16D7.LIZJ = SystemClock.elapsedRealtime();
            List<InterfaceC410620Fwf> list = ((C20779816Cz) aLambdaS65S0100100_42.l0).mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if (interfaceC410620Fwf != null) {
                        interfaceC410620Fwf.onSuccess();
                    }
                }
            }
            if (((C20779816Cz) aLambdaS65S0100100_42.l0).n) {
                C16D1.LIZ.setValue(null);
            }
        } else {
            List<InterfaceC410620Fwf> list2 = ((C20779816Cz) aLambdaS65S0100100_42.l0).mNotifyListeners;
            if (list2 != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf2 : list2) {
                    if (interfaceC410620Fwf2 != null) {
                        if (th instanceof Exception) {
                            exc = (Exception) th;
                        } else {
                            exc = null;
                        }
                        interfaceC410620Fwf2.onFailed(exc);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S0100100_42 aLambdaS65S0100100_42, Object obj) {
        String str;
        String str2;
        int totalDuration;
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) obj;
        C20779816Cz c20779816Cz = (C20779816Cz) aLambdaS65S0100100_42.l0;
        int totalDuration2 = 0;
        c20779816Cz.k = false;
        c20779816Cz.h = poiAwemeFeedResponse.getNextCursor();
        C16D7.LIZJ = SystemClock.elapsedRealtime();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS65S0100100_42.j1;
        C20779816Cz c20779816Cz2 = (C20779816Cz) aLambdaS65S0100100_42.l0;
        c20779816Cz2.mIsLoading = false;
        if (poiAwemeFeedResponse.status_code == 0) {
            BaseResponse.ServerTimeExtra serverTimeExtra = poiAwemeFeedResponse.extra;
            if (serverTimeExtra != null) {
                str2 = serverTimeExtra.logid;
            } else {
                str2 = null;
            }
            c20779816Cz2.LJIJJ(poiAwemeFeedResponse.getAwemes().size(), str2, ProfileManager.VERSION, poiAwemeFeedResponse.status_msg, Long.valueOf(jElapsedRealtime));
            String str3 = TradeDouDurationManager.LIZ;
            TradeDouDurationManager.LJIIIIZZ = ProfileManager.VERSION;
            TradeDouDurationManager.LJIIJ = poiAwemeFeedResponse.getAwemes().size();
            PoiFeedApiDuration poiFeedApiDurationLJJLIIIJLLLLLLLZ = poiAwemeFeedResponse.LJJLIIIJLLLLLLLZ();
            if (poiFeedApiDurationLJJLIIIJLLLLLLLZ != null) {
                totalDuration = poiFeedApiDurationLJJLIIIJLLLLLLLZ.getTotalDuration();
            } else {
                totalDuration = 0;
            }
            C16D7.LJI = totalDuration;
        } else {
            BaseResponse.ServerTimeExtra serverTimeExtra2 = poiAwemeFeedResponse.extra;
            if (serverTimeExtra2 != null) {
                str = serverTimeExtra2.logid;
            } else {
                str = null;
            }
            c20779816Cz2.LJIJJ(0, str, "0", poiAwemeFeedResponse.status_msg, Long.valueOf(jElapsedRealtime));
            String str4 = TradeDouDurationManager.LIZ;
            TradeDouDurationManager.LJIIIIZZ = "0";
            TradeDouDurationManager.LJIIJ = 0;
        }
        TradeDouDurationManager.LJI = jElapsedRealtime;
        TradeDouDurationManager.LIZ();
        PoiAwemeFeedResponse value = C16D1.LIZ.getValue();
        if (value != null) {
            List<Aweme> awemes = value.getAwemes();
            List<Aweme> awemes2 = poiAwemeFeedResponse.getAwemes();
            awemes2.addAll(0, awemes);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : awemes2) {
                if (hashSet.add(((Aweme) obj2).getAid())) {
                    arrayList.add(obj2);
                }
            }
            poiAwemeFeedResponse.LJLIIL(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        }
        MutableLiveData<PoiAwemeFeedResponse> mutableLiveData = C16D1.LIZ;
        PoiAwemeFeedResponse value2 = mutableLiveData.getValue();
        if (value2 != null) {
            PoiFeedApiDuration poiFeedApiDurationLJJLIIIJLLLLLLLZ2 = value2.LJJLIIIJLLLLLLLZ();
            if (poiFeedApiDurationLJJLIIIJLLLLLLLZ2 != null) {
                totalDuration2 = poiFeedApiDurationLJJLIIIJLLLLLLLZ2.getTotalDuration();
            }
            C16D7.LJFF = totalDuration2;
        }
        if (((C20779816Cz) aLambdaS65S0100100_42.l0).n) {
            mutableLiveData.setValue(null);
        }
        C1489200okN.LIZ.getClass();
        C1489200okN.LIZIZ = null;
        ((C20779816Cz) aLambdaS65S0100100_42.l0).handleData(poiAwemeFeedResponse);
        List<InterfaceC410620Fwf> list = ((C20779816Cz) aLambdaS65S0100100_42.l0).mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    interfaceC410620Fwf.onSuccess();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0100100_42(C20779816Cz c20779816Cz, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20779816Cz;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0100100_42(MultiSelectPanelModel multiSelectPanelModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiSelectPanelModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0100100_42(long j, MultiSelectPanelModel multiSelectPanelModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = multiSelectPanelModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0100100_42(long j, InFeedProductRepository inFeedProductRepository, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = inFeedProductRepository;
    }
}
