package kotlin.jvm.internal;

import X.C1007370cDE;
import X.C972830bJW;
import X.C973460bKX;
import X.C973550bKg;
import X.C975700bO9;
import X.C976460bPN;
import X.C976630bPe;
import X.C977450bQy;
import X.InterfaceC987530bhE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.render_priority.Scene;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS26S0310000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0310000_23 aLambdaS26S0310000_23, Object obj) {
        ((NearbyC2HomepageRepository) aLambdaS26S0310000_23.l2).LJI((C975700bO9) aLambdaS26S0310000_23.l0, (C976460bPN) aLambdaS26S0310000_23.l1, null, (Throwable) obj);
        if (aLambdaS26S0310000_23.z3) {
            ((C976460bPN) aLambdaS26S0310000_23.l1).report();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S0310000_23 aLambdaS26S0310000_23, Object obj) {
        C977450bQy c977450bQy;
        final GuessLikePageViewModel guessLikePageViewModel = (GuessLikePageViewModel) obj;
        Disposable disposable = ((GuessLikeContainer) aLambdaS26S0310000_23.l2).o;
        if (disposable == null || !disposable.isDisposed()) {
            if (aLambdaS26S0310000_23.z3 && (c977450bQy = (C977450bQy) aLambdaS26S0310000_23.l1) != null) {
                c977450bQy.LJFF((Scene) aLambdaS26S0310000_23.l0, new ALambdaS548S0200000_23((GuessLikeContainer) aLambdaS26S0310000_23.l2, guessLikePageViewModel, 17));
            } else if (C1007370cDE.LIZIZ()) {
                ((GuessLikeContainer) aLambdaS26S0310000_23.l2).LJIJ(guessLikePageViewModel, null, true);
            } else {
                final GuessLikeContainer guessLikeContainer = (GuessLikeContainer) aLambdaS26S0310000_23.l2;
                TimonTransmit.android_view_View_post(guessLikeContainer, new Runnable() { // from class: X.0bnE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        guessLikeContainer.LJIJ(guessLikePageViewModel, null, true);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0310000_23 aLambdaS26S0310000_23, Object obj) {
        List<? extends NearbyC2CardData> list;
        String cardId;
        Object objCreateFailure;
        String cardData;
        C973460bKX c973460bKX = (C973460bKX) obj;
        ((GrouponHomePageRepository) aLambdaS26S0310000_23.l2).LJII((C975700bO9) aLambdaS26S0310000_23.l0, (C976460bPN) aLambdaS26S0310000_23.l1, c973460bKX, null);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(((GrouponHomePageRepository) aLambdaS26S0310000_23.l2).LIZ);
        if (nearbyC2FmpManagerLIZIZ != null && c973460bKX != null && (list = c973460bKX.i) != null) {
            ArrayList arrayList = new ArrayList();
            for (NearbyC2CardData nearbyC2CardData : list) {
                NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard != null && (cardId = nearbyC2DynamicCard.getCardId()) != null) {
                    if (Intrinsics.areEqual(cardId, "life_diamond_entrance_oneness")) {
                        try {
                            NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                            if (nearbyC2DynamicCard2 != null && (cardData = nearbyC2DynamicCard2.getCardData()) != null) {
                                JsonElement jsonElement = new JsonParser().parse(cardData);
                                if (jsonElement.isJsonObject()) {
                                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                                    Set<String> setKeySet = asJsonObject.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                                    for (String str : setKeySet) {
                                        if (Intrinsics.areEqual(str, "card_list")) {
                                            Intrinsics.checkNotNull(asJsonObject);
                                            NearbyC2FmpManager.LIZLLL(arrayList, asJsonObject);
                                        } else {
                                            arrayList.add("MERGE【" + str + (char) 12305);
                                        }
                                    }
                                }
                                objCreateFailure = Unit.INSTANCE;
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.nea53", "homepageDiamondCardListV2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    } else {
                        arrayList.add(cardId);
                    }
                }
            }
            for (InterfaceC987530bhE interfaceC987530bhE : nearbyC2FmpManagerLIZIZ.LJIILL()) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIIJJI(arrayList);
                }
            }
        }
        if (aLambdaS26S0310000_23.z3) {
            ((C976460bPN) aLambdaS26S0310000_23.l1).report();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0310000_23 aLambdaS26S0310000_23, Object obj) {
        List<C976630bPe> list;
        String cardId;
        Object objCreateFailure;
        NearbyC2HomepageResponse nearbyC2HomepageResponse = (NearbyC2HomepageResponse) obj;
        ((NearbyC2HomepageRepository) aLambdaS26S0310000_23.l2).LJI((C975700bO9) aLambdaS26S0310000_23.l0, (C976460bPN) aLambdaS26S0310000_23.l1, nearbyC2HomepageResponse, null);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(((NearbyC2HomepageRepository) aLambdaS26S0310000_23.l2).LIZ);
        if (nearbyC2FmpManagerLIZIZ != null && nearbyC2HomepageResponse != null && (list = nearbyC2HomepageResponse.h) != null) {
            ArrayList arrayList = new ArrayList();
            for (C976630bPe c976630bPe : list) {
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ != null && (cardId = nearbyC2DynamicCardLIZIZ.getCardId()) != null) {
                    if (Intrinsics.areEqual(cardId, "life_diamond_entrance_oneness")) {
                        try {
                            String cardData = c976630bPe.LIZIZ().getCardData();
                            if (cardData != null) {
                                JsonElement jsonElement = new JsonParser().parse(cardData);
                                if (jsonElement.isJsonObject()) {
                                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                                    Set<String> setKeySet = asJsonObject.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                                    for (String str : setKeySet) {
                                        if (Intrinsics.areEqual(str, "card_list")) {
                                            Intrinsics.checkNotNull(asJsonObject);
                                            NearbyC2FmpManager.LIZLLL(arrayList, asJsonObject);
                                        } else {
                                            arrayList.add("MERGE【" + str + (char) 12305);
                                        }
                                    }
                                }
                                objCreateFailure = Unit.INSTANCE;
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.nea53", "homdia1carli", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    } else {
                        arrayList.add(cardId);
                    }
                }
            }
            for (InterfaceC987530bhE interfaceC987530bhE : nearbyC2FmpManagerLIZIZ.LJIILL()) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIIJJI(arrayList);
                }
            }
        }
        if (aLambdaS26S0310000_23.z3) {
            ((C976460bPN) aLambdaS26S0310000_23.l1).report();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0310000_23(GuessLikeContainer guessLikeContainer, boolean z, C977450bQy c977450bQy, Scene scene, int i) {
        super(1);
        this.$t = i;
        this.l2 = guessLikeContainer;
        this.z3 = z;
        this.l1 = c977450bQy;
        this.l0 = scene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0310000_23(GrouponHomePageRepository grouponHomePageRepository, C975700bO9 c975700bO9, C976460bPN c976460bPN, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = grouponHomePageRepository;
        this.l0 = c975700bO9;
        this.l1 = c976460bPN;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0310000_23(NearbyC2HomepageRepository nearbyC2HomepageRepository, C975700bO9 c975700bO9, C976460bPN c976460bPN, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = nearbyC2HomepageRepository;
        this.l0 = c975700bO9;
        this.l1 = c976460bPN;
        this.z3 = z;
    }
}
