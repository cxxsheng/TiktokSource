package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.MultiCardRecorder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class NearbyMultiPoiDetailDCardVHDelegateProvider implements IPoiDCardVHDelegateProvider {
    public static NearbyMultiPoiDetailDCardVHDelegateProvider LIZJ() {
        return new NearbyMultiPoiDetailDCardVHDelegateProvider();
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final DCardVHDelegate LIZIZ(final VideoViewHolderProducerParams params, final DCardVH viewHolder, final Aweme aweme, final PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        return new DCardVHDelegate(params, viewHolder, aweme, poiDCardStruct) { // from class: X.0cHu
            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final void LJIIIZ() {
                super.LJIIIZ();
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final C1011590cK2 LIZJ() {
                return new C1011590cK2() { // from class: X.0cHp
                    {
                        super(this.LIZIZ);
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C1011590cK2
                    public void onJsEvent(Js2NativeEvent event) throws JSONException {
                        String string;
                        NearbyLifeCardStruct nearbyLifeCardStruct;
                        Aweme aweme2;
                        String aid;
                        boolean z;
                        List<SimplePoiInfoStruct> simplePoiInfos;
                        SimplePoiInfoStruct simplePoiInfoStruct;
                        String cardJson;
                        Object objCreateFailure;
                        int i;
                        int i2;
                        Intrinsics.checkNotNullParameter(event, "event");
                        XReadableMap params2 = event.getParams();
                        Object obj = null;
                        if (params2 != null) {
                            string = params2.getString("event");
                        } else {
                            string = null;
                        }
                        Aweme aweme3 = this.LIZIZ.LJ;
                        if (aweme3 != null && (nearbyLifeCardStruct = aweme3.getNearbyLifeCardStruct()) != null && (aweme2 = this.LIZIZ.LJ) != null && (aid = aweme2.getAid()) != null && string != null) {
                            boolean z2 = false;
                            switch (string.hashCode()) {
                                case -1768615008:
                                    if (string.equals("clickSeeMore")) {
                                        MultiCardRecorder multiCardRecorder = MultiCardRecorder.LIZJ;
                                        multiCardRecorder.getClass();
                                        MultiCardRecorder.ConsumeRecord consumeRecordLJII = multiCardRecorder.LJII(nearbyLifeCardStruct);
                                        if (consumeRecordLJII != null) {
                                            consumeRecordLJII.setClickedMore(1);
                                            multiCardRecorder.LJIILIIL();
                                            break;
                                        }
                                    }
                                    break;
                                case 3202370:
                                    if (string.equals("hide")) {
                                        XReadableMap params3 = event.getParams();
                                        if (params3 != null) {
                                            i2 = params3.getInt("stayDuration");
                                        } else {
                                            i2 = 0;
                                        }
                                        XReadableMap params4 = event.getParams();
                                        if (params4 != null) {
                                            z2 = params4.getBoolean("hasClickAfterLastShow");
                                        }
                                        long j = i2;
                                        C1003920c7f.LIZJ(j, aid, z2);
                                        MultiCardRecorder.LIZJ.LIZLLL(nearbyLifeCardStruct, j, z2);
                                        break;
                                    }
                                    break;
                                case 3529469:
                                    if (string.equals("show")) {
                                        XReadableMap params5 = event.getParams();
                                        if (params5 != null) {
                                            i = params5.getInt("visiblePoiCount");
                                        } else {
                                            i = 3;
                                        }
                                        C1003920c7f.LIZLLL(aid);
                                        MultiCardRecorder.LIZJ.LJIILL(i, nearbyLifeCardStruct);
                                        break;
                                    }
                                    break;
                                case 906438562:
                                    if (string.equals("clickPoi")) {
                                        XReadableMap params6 = event.getParams();
                                        if (params6 != null) {
                                            z = params6.getBoolean("needOpenPoi");
                                        } else {
                                            z = false;
                                        }
                                        XReadableMap params7 = event.getParams();
                                        if (params7 != null) {
                                            int i3 = params7.getInt("index");
                                            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
                                            int length = nearbyLifeCardTypeArrValues.length;
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 < length) {
                                                    NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i4];
                                                    if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                                                        if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = nearbyLifeCardStruct.getCardJson()) != null && cardJson.length() != 0) {
                                                            Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                                                            if (obj2 != null) {
                                                                if (obj2 instanceof NearbyMultiPoiDetailCard) {
                                                                    obj = obj2;
                                                                }
                                                                obj = (NearbyMultiPoiDetailCard) obj;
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
                                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.mod.nea111", "ojse", "java/lang/Throwable", ProfileManager.VERSION);
                                                                    objCreateFailure = ResultKt.createFailure(th);
                                                                    Result.m1866constructorimpl(objCreateFailure);
                                                                }
                                                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                                                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                                                    obj = objCreateFailure;
                                                                }
                                                                obj = (Serializable) obj;
                                                            }
                                                        }
                                                    } else {
                                                        i4++;
                                                    }
                                                }
                                            }
                                            NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
                                            if (nearbyMultiPoiDetailCard != null && (simplePoiInfos = nearbyMultiPoiDetailCard.getSimplePoiInfos()) != null && (simplePoiInfoStruct = (SimplePoiInfoStruct) CollectionsKt___CollectionsKt.getOrNull(simplePoiInfos, i3)) != null) {
                                                MultiCardRecorder.LIZJ.LJ(nearbyLifeCardStruct);
                                                if (z) {
                                                    C1010630cIU c1010630cIU = C1010630cIU.LIZ;
                                                    Context context = this.LIZIZ.LIZIZ.I;
                                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                    c1010630cIU.getClass();
                                                    C1010630cIU.LIZIZ(context, simplePoiInfoStruct, nearbyLifeCardStruct);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    break;
                            }
                        }
                    }

                    @Override // X.C1011590cK2
                    public final void LIZ(String scene, InterfaceC1012060cKn params2, CompletionBlock<InterfaceC1012110cKs> callback) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(params2, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        Aweme aweme2 = this.LIZIZ.LJ;
                        if (Intrinsics.areEqual(scene, "MultiPoiDetail_dc") && aweme2 != null) {
                            C1010630cIU c1010630cIU = C1010630cIU.LIZ;
                            Context context = this.LIZIZ.LIZIZ.I;
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c1010630cIU.getClass();
                            C1010630cIU.LIZLLL(context, aweme2);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1012110cKs.class), null, 2, null);
                            return;
                        }
                        super.LIZ(scene, params2, callback);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final void LJFF() {
                super.LJFF();
                Fragment fragment = this.LIZIZ.o4.LJ;
                C788130Up6.LIZ.getClass();
                InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, fragment);
                if (interfaceC1676930tdA != null) {
                    interfaceC1676930tdA.zP0(1.0f, "NearbyMultiPoiDetailDCardVHDelegate_onPagerPaused");
                }
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final void LJI() {
                super.LJI();
                Fragment fragment = this.LIZIZ.o4.LJ;
                C788130Up6.LIZ.getClass();
                InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, fragment);
                if (interfaceC1676930tdA != null) {
                    interfaceC1676930tdA.zP0(0.5f, "NearbyMultiPoiDetailDCardVHDelegate_onPagerResumed");
                }
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final void LJIIIIZZ(int i) {
                super.LJIIIIZZ(i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params, viewHolder, aweme, poiDCardStruct);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final boolean LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        if (Intrinsics.areEqual(poiDCardStruct.scene, "MultiPoiDetail_dc")) {
            return true;
        }
        return false;
    }
}
