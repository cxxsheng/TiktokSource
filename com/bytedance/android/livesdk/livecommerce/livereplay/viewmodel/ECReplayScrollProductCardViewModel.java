package com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel;

import X.C0OHL;
import X.C0OHM;
import X.C0OHO;
import X.C0OHQ;
import X.C0OHR;
import X.C0OHS;
import X.C0OHT;
import X.C2330211G3c;
import X.C620830OGo;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.android.livesdk.livecommerce.livereplay.repository.NetState;
import com.bytedance.android.livesdk.livecommerce.livereplay.utils.ECLiveReplayEventUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS159S0101000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECReplayScrollProductCardViewModel extends AbsECScrollProductCardBaseVideModel {
    public boolean p;
    public final Lazy q;
    public final Lazy r;
    public final ECLiveReplayEventUtils s;

    @Override // X.InterfaceC620860OGr
    public final void CI0(int i) {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final void Zk1() {
    }

    @Override // X.InterfaceC620860OGr
    public final void lv(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC620860OGr, X.InterfaceC620740OGf
    public final void z2() {
        LJLLILLLL();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final LiveData<PagedList<C620830OGo>> bl1() {
        return (LiveData) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        LJLLILLLL();
        this.n.clear(null);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final JSONObject al1() {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject(this.k.reportParams());
            jSONObject.put("is_replay_default_product", 1);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.liv101.vie1.ecr2", "gentinf1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        return (JSONObject) obj2;
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0OHR, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ECReplayScrollProductCardViewModel.class, "fold", "fold(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$Fold;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHR c0ohr) {
            invoke2(c0ohr);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHR p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECReplayScrollProductCardViewModel eCReplayScrollProductCardViewModel = (ECReplayScrollProductCardViewModel) this.receiver;
            if (!eCReplayScrollProductCardViewModel.p) {
                eCReplayScrollProductCardViewModel.setState(new ALambdaS898S0100000_14(eCReplayScrollProductCardViewModel, 73));
            }
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C0OHO, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ECReplayScrollProductCardViewModel.class, "changeFoldAnimState", "changeFoldAnimState(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$FoldAnim;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHO c0oho) {
            invoke2(c0oho);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHO p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECReplayScrollProductCardViewModel eCReplayScrollProductCardViewModel = (ECReplayScrollProductCardViewModel) this.receiver;
            eCReplayScrollProductCardViewModel.getClass();
            eCReplayScrollProductCardViewModel.p = p0.LIZ;
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C0OHL, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, ECReplayScrollProductCardViewModel.class, "clickSimpleCard", "clickSimpleCard(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$ClickSimpleCard;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHL c0ohl) {
            invoke2(c0ohl);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHL p0) {
            String pageId;
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECReplayScrollProductCardViewModel eCReplayScrollProductCardViewModel = (ECReplayScrollProductCardViewModel) this.receiver;
            eCReplayScrollProductCardViewModel.getClass();
            View view = p0.LIZIZ;
            Integer numValueOf = null;
            if (view != null) {
                pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(view));
            } else {
                pageId = null;
            }
            ECLiveReplayEventUtils eCLiveReplayEventUtils = eCReplayScrollProductCardViewModel.s;
            ILiveRoomInfo iLiveRoomInfo = eCReplayScrollProductCardViewModel.e;
            C620830OGo c620830OGo = p0.LIZ;
            String str = eCReplayScrollProductCardViewModel.l;
            JSONObject ecomLiveParams = eCReplayScrollProductCardViewModel.k.getEcomLiveParams();
            Map<String, String> mapReportParams = eCReplayScrollProductCardViewModel.k.reportParams();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a1.b3390.c11834.d45925_i");
            ECUIPromotion eCUIPromotion = p0.LIZ.a;
            if (eCUIPromotion != null) {
                numValueOf = Integer.valueOf(eCUIPromotion.getIronIndex());
            }
            sb.append(numValueOf);
            eCLiveReplayEventUtils.LIZJ(iLiveRoomInfo, c620830OGo, str, ecomLiveParams, mapReportParams, "live_fragment_replay", StringBuilderCache.release(sb), pageId);
            eCReplayScrollProductCardViewModel.setState(new ALambdaS898S0100000_14(p0, 72));
            IECLiveReplayParams iECLiveReplayParams = eCReplayScrollProductCardViewModel.k;
            C620830OGo c620830OGo2 = p0.LIZ;
            iECLiveReplayParams.seekReplayVideo(c620830OGo2.a, c620830OGo2.h, c620830OGo2.i, c620830OGo2.f1914m);
            IECLiveReplayParams iECLiveReplayParams2 = eCReplayScrollProductCardViewModel.k;
            C620830OGo c620830OGo3 = p0.LIZ;
            iECLiveReplayParams2.LIZ(c620830OGo3.g, c620830OGo3.a);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<C0OHM, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, ECReplayScrollProductCardViewModel.class, "showSimpleCard", "showSimpleCard(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$ShowSimpleCard;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHM c0ohm) {
            invoke2(c0ohm);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHM p0) {
            String pageId;
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECReplayScrollProductCardViewModel eCReplayScrollProductCardViewModel = (ECReplayScrollProductCardViewModel) this.receiver;
            eCReplayScrollProductCardViewModel.getClass();
            View view = p0.LIZIZ;
            Integer numValueOf = null;
            if (view != null) {
                pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(view));
            } else {
                pageId = null;
            }
            ECLiveReplayEventUtils eCLiveReplayEventUtils = eCReplayScrollProductCardViewModel.s;
            ILiveRoomInfo iLiveRoomInfo = eCReplayScrollProductCardViewModel.e;
            C620830OGo c620830OGo = p0.LIZ;
            String str = eCReplayScrollProductCardViewModel.l;
            JSONObject ecomLiveParams = eCReplayScrollProductCardViewModel.k.getEcomLiveParams();
            Map<String, String> mapReportParams = eCReplayScrollProductCardViewModel.k.reportParams();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a1.b3390.c11834.d45925_i");
            ECUIPromotion eCUIPromotion = p0.LIZ.a;
            if (eCUIPromotion != null) {
                numValueOf = Integer.valueOf(eCUIPromotion.getIronIndex());
            }
            sb.append(numValueOf);
            eCLiveReplayEventUtils.LIZLLL(iLiveRoomInfo, c620830OGo, str, ecomLiveParams, mapReportParams, "live_fragment_replay", StringBuilderCache.release(sb), pageId);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECReplayScrollProductCardViewModel$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<C0OHQ, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, ECReplayScrollProductCardViewModel.class, "onScrollStateChanged", "onScrollStateChanged(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$OnScrollStateChanged;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHQ c0ohq) {
            invoke2(c0ohq);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHQ p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final void cl1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECLocalServiceKt.runLocal(new ALambdaS539S0200000_14(context, this, 24));
    }

    @Override // X.InterfaceC620860OGr, X.InterfaceC620740OGf
    public final void nc(NetState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state != NetState.SUCCESS && state != NetState.LOAD_MORE_ERROR) {
            C2330211G3c.LIZLLL(this, C0OHS.LIZ);
        } else {
            C2330211G3c.LIZLLL(this, C0OHT.LIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel, X.InterfaceC620740OGf
    public final void DX0(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
        setState(new ALambdaS487S0200000_14(eCUIPromotion, explainPlaybackVideoInfo, 18));
        this.k.seekReplayVideo(eCUIPromotion, explainPlaybackVideoInfo, eCReplayVideo, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECReplayScrollProductCardViewModel(ILiveRoomInfo roomInfo, IBTMInfo btmInfo, JSONObject entranceInfo, int i, int i2, String ecomSceneId, IECLiveReplayParams params, String replayId, long j) {
        super(roomInfo, btmInfo, entranceInfo, i, i2, ecomSceneId, params, replayId, j);
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHR.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass1(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHO.class), Dispatchers.getMain(), new AnonymousClass2(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHL.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass3(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHM.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass4(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHQ.class), Dispatchers.getMain(), new AnonymousClass5(this));
        this.q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS159S0101000_14(params, i, 0));
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS845S0100000_14(this, 132));
        this.s = new ECLiveReplayEventUtils(this.n);
    }
}
