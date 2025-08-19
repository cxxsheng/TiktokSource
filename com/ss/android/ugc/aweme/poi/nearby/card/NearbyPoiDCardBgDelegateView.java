package com.ss.android.ugc.aweme.poi.nearby.card;

import X.C09E0;
import X.C1010530cIK;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011200cJP;
import X.C1011450cJo;
import X.C1011460cJp;
import X.C1011470cJq;
import X.C1012160cKx;
import X.C1012970cMG;
import X.C2197008cP;
import X.C2401111IsM;
import X.C510840Jtv;
import X.InterfaceC1010510cII;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayerLoaderConfig;
import com.ss.android.ugc.aweme.poi.widget.PoiGradientColorView;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyPoiDCardBgDelegateView implements InterfaceC1010510cII {
    public static final SparseArray<String[]> LIZLLL;
    public DCard LIZ;
    public PoiGradientColorView LIZIZ;
    public NearbyFeedCardVM.ResumePauseReason LIZJ;

    static {
        SparseArray<String[]> sparseArray = new SparseArray<>();
        sparseArray.put(1, new String[]{"#FFD5A5", "#FFF3D5"});
        sparseArray.put(2, new String[]{"#91E6C2", "#E5FFDC"});
        sparseArray.put(3, new String[]{"#AED8FF", "#CEFDFF"});
        sparseArray.put(4, new String[]{"#D5CFFF", "#FEE9FF"});
        LIZLLL = sparseArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1010510cII
    public final void LIZ(Fragment fragment) {
        MutableLiveData<NearbyFeedCardVM.ResumePauseReason> mutableLiveData;
        if (fragment != 0 && (fragment instanceof QViewModelOwner)) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            if (nearbyFeedCardVM != null && (mutableLiveData = nearbyFeedCardVM.h) != null) {
                mutableLiveData.observe(fragment, new C510840Jtv(new ALambdaS907S0100000_23(this, 451)));
            }
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0cJj
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    DCard dCard = this.a.LIZ;
                    if (dCard != null) {
                        dCard.LIZ();
                    }
                    this.a.LIZ = null;
                }
            });
        }
    }

    public final void LIZJ(NearbyFeedCardVM.ResumePauseReason resumePauseReason) {
        int i = C1012970cMG.LIZ[resumePauseReason.ordinal()];
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            DCard dCard = this.LIZ;
                            if (dCard != null) {
                                dCard.LIZIZ(DCard.HideReason.PAGE_PAUSE);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    DCard dCard2 = this.LIZ;
                    if (dCard2 == null) {
                        return;
                    }
                    dCard2.LIZIZ(DCard.HideReason.PAGE_UNSELECT);
                    return;
                }
                DCard dCard3 = this.LIZ;
                if (dCard3 == null) {
                    return;
                }
                dCard3.LIZJ(DCard.ShowReason.PAGE_RESUME, -1);
                return;
            }
            DCard dCard4 = this.LIZ;
            if (dCard4 == null) {
                return;
            }
            dCard4.LIZJ(DCard.ShowReason.PAGE_SELECT, -1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1010510cII
    public final void LIZIZ(int i, Aweme aweme, String str, final ViewGroup rootView, final C1010530cIK listener, Float f) {
        PoiGradientColorView poiGradientColorView;
        Activity activity;
        Object obj;
        C2197008cP c2197008cP;
        DCardLynxLayer dCardLynxLayerLIZ;
        long jCurrentTimeMillis;
        String aid;
        View view;
        C1011150cJK c1011150cJK;
        C1011470cJq c1011470cJq;
        Aweme aweme2;
        String cardJson;
        Object objCreateFailure;
        int i2 = i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (i2 == 0) {
            i2 = 1;
        }
        Context context = rootView.getContext();
        int i3 = 0;
        AttributeSet attributeSet = null;
        if (context != null) {
            poiGradientColorView = this.LIZIZ;
            if (poiGradientColorView == null) {
                poiGradientColorView = new PoiGradientColorView(context, attributeSet, 6, i3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiGradientColorView, new ViewGroup.LayoutParams(-1, -1));
                poiGradientColorView.setScaleType(ImageView.ScaleType.FIT_XY);
                Float fValueOf = Float.valueOf(0.0f);
                Float fValueOf2 = Float.valueOf(0.0f);
                if (fValueOf != null) {
                    poiGradientColorView.a = fValueOf.floatValue();
                }
                if (fValueOf2 != null) {
                    poiGradientColorView.b = fValueOf2.floatValue();
                }
                poiGradientColorView.invalidate();
                Float fValueOf3 = Float.valueOf(1.0f);
                Float fValueOf4 = Float.valueOf(1.0f);
                if (fValueOf3 != null) {
                    poiGradientColorView.c = fValueOf3.floatValue();
                }
                if (fValueOf4 != null) {
                    poiGradientColorView.d = fValueOf4.floatValue();
                }
                poiGradientColorView.invalidate();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootView);
                rootView.addView(poiGradientColorView, 0);
            }
        } else {
            poiGradientColorView = null;
        }
        this.LIZIZ = poiGradientColorView;
        if (GeckoUtils.isGeckoBundleExists("multi_poi_card_performance")) {
            if (str != null) {
                Context context2 = rootView.getContext();
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                } else {
                    activity = null;
                }
                NearbyLifeCardStruct nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct();
                if (nearbyLifeCardStruct != null) {
                    NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
                    int length = nearbyLifeCardTypeArrValues.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            break;
                        }
                        NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i4];
                        if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                            if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                                break;
                            }
                            Serializable serializable = nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                            if (serializable != null) {
                                if (!(serializable instanceof NearbyMultiPoiDetailCard)) {
                                    serializable = null;
                                }
                                obj = (NearbyMultiPoiDetailCard) serializable;
                            } else {
                                try {
                                    objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyMultiPoiDetailCard.class);
                                    if (objCreateFailure != null) {
                                        nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                                    } else {
                                        objCreateFailure = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.nea102", "lolyv", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                obj = (Serializable) objCreateFailure;
                            }
                        } else {
                            i4++;
                        }
                    }
                    obj = null;
                } else {
                    obj = null;
                }
                if (activity != null && obj != null) {
                    Map<String, Object> mapLJFF = C1012160cKx.LJFF(new JSONObject(FormatExtensionKtKt.toJSONString(nearbyLifeCardStruct)));
                    HashMap map = (HashMap) mapLJFF;
                    map.remove("cardDataMap");
                    map.put("card_detail", FormatExtensionKtKt.toJSONObject(obj));
                    Long cardInsertTime = nearbyLifeCardStruct.getCardInsertTime();
                    if (cardInsertTime != null) {
                        jCurrentTimeMillis = cardInsertTime.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    map.put("insert_time", Long.valueOf(jCurrentTimeMillis));
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("aid", aweme.getAid()), TuplesKt.to("awemeType", Integer.valueOf(aweme.getAwemeType())));
                    C1011150cJK c1011150cJK2 = new C1011150cJK();
                    C1011190cJO c1011190cJO = new C1011190cJO();
                    DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig = new DCardLynxLayerLoaderConfig();
                    dCardLynxLayerLoaderConfig.LIZ = str;
                    dCardLynxLayerLoaderConfig.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("common_biz_data", mapLJFF), TuplesKt.to("aweme", mapMapOf));
                    if (f != null) {
                        float fFloatValue = f.floatValue();
                        C1011450cJo c1011450cJo = new C1011450cJo();
                        c1011450cJo.LIZ = Float.valueOf(fFloatValue);
                        dCardLynxLayerLoaderConfig.LIZIZ = c1011450cJo;
                    }
                    c1011190cJO.LIZJ = dCardLynxLayerLoaderConfig;
                    C1011460cJp c1011460cJp = new C1011460cJp();
                    c1011460cJp.LIZIZ = new Function3<DCardLynxLayer.LoadStatus, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.poi.nearby.card.NearbyPoiDCardBgDelegateView$loadLynxView$config$1$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(DCardLynxLayer.LoadStatus loadStatus, String str2, String str3) {
                            C2197008cP c2197008cP2;
                            DCardLynxLayer dCardLynxLayerLIZ2;
                            DCardLynxLayer.LoadStatus status = loadStatus;
                            Intrinsics.checkNotNullParameter(status, "status");
                            if (status.isFailed()) {
                                ViewGroup viewGroup = rootView;
                                if (viewGroup != null) {
                                    DCard dCard = this.LIZ;
                                    if (dCard != null && (dCardLynxLayerLIZ2 = C1012160cKx.LIZ(dCard)) != null) {
                                        c2197008cP2 = dCardLynxLayerLIZ2.LJIIJJI;
                                    } else {
                                        c2197008cP2 = null;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2197008cP2);
                                }
                                listener.LIZ();
                            }
                            if (status.isSucceed()) {
                                listener.LIZ();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c1011190cJO.LIZLLL = c1011460cJp;
                    List<? extends C1011200cJP> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1011190cJO);
                    Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
                    c1011150cJK2.LIZIZ = listListOf;
                    C1011470cJq c1011470cJq2 = new C1011470cJq();
                    c1011470cJq2.LIZ = "MultiPoiDetail_bg";
                    c1011470cJq2.LIZIZ = aweme;
                    c1011150cJK2.LIZ = c1011470cJq2;
                    String aid2 = aweme.getAid();
                    DCard dCard = this.LIZ;
                    if (dCard != null && (c1011150cJK = dCard.LIZIZ) != null && (c1011470cJq = c1011150cJK.LIZ) != null && (aweme2 = c1011470cJq.LIZIZ) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!Intrinsics.areEqual(aid2, aid)) {
                        DCard dCard2 = this.LIZ;
                        if (dCard2 != null) {
                            dCard2.LIZ();
                        }
                        this.LIZ = null;
                    }
                    if (this.LIZ == null) {
                        DCard dCardLIZ = DCardFactory.LIZ(activity, c1011150cJK2);
                        this.LIZ = dCardLIZ;
                        DCardLynxLayer dCardLynxLayerLIZ2 = C1012160cKx.LIZ(dCardLIZ);
                        if (dCardLynxLayerLIZ2 != null && (view = dCardLynxLayerLIZ2.LJIIJJI) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView, view);
                            rootView.addView(view);
                        }
                        NearbyFeedCardVM.ResumePauseReason resumePauseReason = this.LIZJ;
                        if (resumePauseReason != null) {
                            LIZJ(resumePauseReason);
                        }
                    }
                } else {
                    DCard dCard3 = this.LIZ;
                    if (dCard3 != null && (dCardLynxLayerLIZ = C1012160cKx.LIZ(dCard3)) != null) {
                        c2197008cP = dCardLynxLayerLIZ.LJIIJJI;
                    } else {
                        c2197008cP = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView, c2197008cP);
                }
            }
            PoiGradientColorView poiGradientColorView2 = this.LIZIZ;
            String str2 = String.format("/material/bg%s.jpg", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            if (poiGradientColorView2 != null) {
                poiGradientColorView2.LJI(0, 0, -1);
            }
            C2401111IsM.LIZIZ.LLFZ(poiGradientColorView2, "multi_poi_card_performance", str2);
            return;
        }
        PoiGradientColorView poiGradientColorView3 = this.LIZIZ;
        SparseArray<String[]> sparseArray = LIZLLL;
        String[] strArr = sparseArray.get(i2);
        if (strArr == null) {
            String[] strArr2 = sparseArray.get(1);
            Intrinsics.checkNotNullExpressionValue(strArr2, "get(...)");
            strArr = strArr2;
        }
        if (poiGradientColorView3 == null) {
            return;
        }
        poiGradientColorView3.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strArr[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strArr[1]), null);
    }
}
