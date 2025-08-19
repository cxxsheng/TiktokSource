package com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel;

import X.C0OEQ;
import X.C0OHL;
import X.C0OHM;
import X.C0OHO;
import X.C0OHQ;
import X.C0OHR;
import X.C0OHS;
import X.C0OHT;
import X.C2330211G3c;
import X.C620830OGo;
import X.C620850OGq;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECScrollProductCardViewModel extends AbsECScrollProductCardBaseVideModel {
    public final Function2<Long, Boolean, Unit> p;
    public boolean q;
    public boolean r;
    public volatile int s;

    /* renamed from: t, reason: collision with root package name */
    public List<Long> f6823t;
    public final Lazy u;
    public final Lazy v;
    public final ECLiveReplayEventUtils w;

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final void Zk1() {
        this.q = false;
    }

    @Override // X.InterfaceC620860OGr, X.InterfaceC620740OGf
    public final void z2() {
        LJLLILLLL();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final LiveData<PagedList<C620830OGo>> bl1() {
        return (LiveData) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        LJLLILLLL();
        this.n.clear(null);
        this.k.removeReplayProgressListener(this.p);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final JSONObject al1() {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject(this.k.reportParams());
            jSONObject.put("ecom_scene_id", this.j);
            jSONObject.put("episode_id", this.l);
            jSONObject.put("ecom_entrance_form", "replay_live_card");
            jSONObject.put("carrier_type", "replay_live_card");
            jSONObject.put("room_id", this.e.roomId());
            jSONObject.put("anchor_id", this.e.broadcastId());
            Map<String, String> mapReportParams = this.k.reportParams();
            String str = mapReportParams.get("enter_from_merge");
            if (str != null) {
                jSONObject.put("enter_from_merge", str);
            }
            String str2 = mapReportParams.get("enter_method");
            if (str2 != null) {
                jSONObject.put("enter_method", str2);
            }
            String str3 = mapReportParams.get("action_type");
            if (str3 != null) {
                jSONObject.put("action_type", str3);
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.liv101.vie1.ecs76", "gentinf1", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // X.InterfaceC620860OGr
    public final void CI0(int i) {
        this.s = i;
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0OHR, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ECScrollProductCardViewModel.class, "fold", "fold(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$Fold;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHR c0ohr) {
            invoke2(c0ohr);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHR p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) this.receiver;
            if (!eCScrollProductCardViewModel.r) {
                eCScrollProductCardViewModel.setState(new ALambdaS898S0100000_14(eCScrollProductCardViewModel, 75));
            }
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C0OHO, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ECScrollProductCardViewModel.class, "changeFoldAnimState", "changeFoldAnimState(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$FoldAnim;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHO c0oho) {
            invoke2(c0oho);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHO p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) this.receiver;
            eCScrollProductCardViewModel.getClass();
            eCScrollProductCardViewModel.r = p0.LIZ;
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C0OHL, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, ECScrollProductCardViewModel.class, "clickSimpleCard", "clickSimpleCard(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$ClickSimpleCard;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHL c0ohl) {
            invoke2(c0ohl);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHL p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) this.receiver;
            eCScrollProductCardViewModel.w.LIZJ(eCScrollProductCardViewModel.e, p0.LIZ, eCScrollProductCardViewModel.l, eCScrollProductCardViewModel.k.getEcomLiveParams(), eCScrollProductCardViewModel.k.reportParams(), null, null, null);
            long j = 1000;
            long replayProgress = eCScrollProductCardViewModel.k.getReplayProgress() / j;
            C620830OGo c620830OGo = p0.LIZ;
            long j2 = c620830OGo.b;
            long j3 = eCScrollProductCardViewModel.f6822m;
            long j4 = j2 - j3;
            long j5 = c620830OGo.c - j3;
            eCScrollProductCardViewModel.setState(new ALambdaS898S0100000_14(p0, 74));
            if (j4 <= replayProgress && replayProgress <= j5) {
                return;
            }
            if (j4 > 0 && j5 > 0 && j4 < j5) {
                eCScrollProductCardViewModel.k.seekReplayProgress(j4 * j);
                return;
            }
            ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ECScrollProductCardViewModel clickSimpleCard] replayStartTime: ");
            sb.append(eCScrollProductCardViewModel.f6822m);
            sb.append(" progress: ");
            sb.append(replayProgress);
            sb.append(" startTime: ");
            sb.append(j4);
            sb.append(" endTime: ");
            sb.append(j5);
            sb.append(" is error");
            ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<C0OHM, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, ECScrollProductCardViewModel.class, "showSimpleCard", "showSimpleCard(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$ShowSimpleCard;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHM c0ohm) {
            invoke2(c0ohm);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHM p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) this.receiver;
            eCScrollProductCardViewModel.w.LIZLLL(eCScrollProductCardViewModel.e, p0.LIZ, eCScrollProductCardViewModel.l, eCScrollProductCardViewModel.k.getEcomLiveParams(), eCScrollProductCardViewModel.k.reportParams(), null, null, null);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<C0OHQ, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, ECScrollProductCardViewModel.class, "onScrollStateChanged", "onScrollStateChanged(Lcom/bytedance/android/livesdk/livecommerce/livereplay/viewmodel/ECScrollProductCardEvent$OnScrollStateChanged;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0OHQ c0ohq) {
            invoke2(c0ohq);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0OHQ p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ECScrollProductCardViewModel eCScrollProductCardViewModel = (ECScrollProductCardViewModel) this.receiver;
            eCScrollProductCardViewModel.getClass();
            if (p0.LIZ == 1) {
                eCScrollProductCardViewModel.q = false;
            }
        }
    }

    @Override // X.InterfaceC620860OGr
    public final void lv(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f6823t = list;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel
    public final void cl1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECLocalServiceKt.runLocal(new ALambdaS539S0200000_14(context, this, 25));
    }

    @Override // X.InterfaceC620860OGr, X.InterfaceC620740OGf
    public final void nc(NetState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state != NetState.SUCCESS) {
            C2330211G3c.LIZLLL(this, C0OHS.LIZ);
        } else {
            C2330211G3c.LIZLLL(this, C0OHT.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECScrollProductCardViewModel(final ILiveRoomInfo roomInfo, IBTMInfo btmInfo, JSONObject entranceInfo, final int i, int i2, String ecomSceneId, final IECLiveReplayParams params, final String replayId, long j) {
        super(roomInfo, btmInfo, entranceInfo, i, i2, ecomSceneId, params, replayId, j);
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        ECScrollProductCardViewModel$progressListener$1 eCScrollProductCardViewModel$progressListener$1 = new ECScrollProductCardViewModel$progressListener$1(this);
        this.p = eCScrollProductCardViewModel$progressListener$1;
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHR.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass1(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHO.class), Dispatchers.getMain(), new AnonymousClass2(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHL.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass3(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHM.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass4(this));
        C2330211G3c.LIZ(this, Reflection.getOrCreateKotlinClass(C0OHQ.class), Dispatchers.getMain(), new AnonymousClass5(this));
        params.addReplayProgressListener(eCScrollProductCardViewModel$progressListener$1);
        this.q = true;
        this.u = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<C620850OGq>() { // from class: com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.ECScrollProductCardViewModel$requestParams$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C620850OGq invoke() throws JSONException {
                ILiveRoomInfo iLiveRoomInfo = roomInfo;
                JSONObject jSONObject = new JSONObject();
                Map<String, String> mapReportParams = params.reportParams();
                String str = mapReportParams.get("enter_from_merge");
                if (str != null) {
                    jSONObject.put("enter_from_merge", str);
                }
                String str2 = mapReportParams.get("enter_method");
                if (str2 != null) {
                    jSONObject.put("enter_method", str2);
                }
                return new C620850OGq(iLiveRoomInfo, jSONObject, i, new ALambdaS845S0100000_14(this, 134), replayId);
            }
        });
        this.v = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS845S0100000_14(this, 133));
        this.w = new ECLiveReplayEventUtils(this.n);
    }
}
