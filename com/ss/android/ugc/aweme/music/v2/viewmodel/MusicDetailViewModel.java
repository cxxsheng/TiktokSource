package com.ss.android.ugc.aweme.music.v2.viewmodel;

import X.AbstractC1336680kmN;
import X.C0G0D;
import X.C1332420kfV;
import X.C1334710kjC;
import X.C1334770kjI;
import X.C1336500km5;
import X.C1336690kmO;
import X.C1336710kmQ;
import X.C1336720kmR;
import X.C1336730kmS;
import X.C1338880kpv;
import X.C2244551CmQ;
import X.C432510Gqs;
import X.InterfaceC1335140kjt;
import X.InterfaceC2239708jI;
import Y.AConsumerS115S0100000_28;
import Y.AFunctionS461S0100000_28;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.api.MusicDetailApi;
import com.ss.android.ugc.aweme.music.api.MusicDetailApiCacheHelper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicDetailModel;
import com.ss.android.ugc.aweme.music.model.MusicMultiDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StepMobType;
import com.ss.ugc.aweme.MusicImageBeatsStruct;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS54S0100100_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicDetailViewModel extends C1334770kjI {
    public int c;
    public String k;
    public MusicDetailFragmentData n;
    public final MutableStateFlow<Boolean> b = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final MutableLiveData<MusicMultiDetail> d = new MutableLiveData<>();
    public final MutableLiveData<MusicDetail> f = new MutableLiveData<>();
    public final MutableLiveData<Music> g = new MutableLiveData<>();
    public final MutableLiveData<UnifiedMusicGroupStruct> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1336680kmN> j = new MutableLiveData<>(C1336710kmQ.LIZ);
    public long l = -1;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11417m = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(439));
    public final C1336500km5 e = new C2244551CmQ<MusicDetailModel, InterfaceC2239708jI>() { // from class: X.0km5
        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            MusicDetailViewModel musicDetailViewModel = this.a;
            Object data = this.mModel.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            musicDetailViewModel.al1((MusicDetail) data);
        }

        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            this.a.Zk1(exc);
        }

        {
            bindModel(new MusicDetailModel());
        }
    };

    public final void bl1(Function1<? super C1334710kjC, Unit> function1) {
        Integer activityId;
        if (this.l > 0) {
            C1334710kjC c1334710kjC = new C1334710kjC();
            function1.invoke(c1334710kjC);
            MusicDetailFragmentData musicDetailFragmentData = this.n;
            if (musicDetailFragmentData != null) {
                activityId = musicDetailFragmentData.getActivityId();
            } else {
                activityId = null;
            }
            InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(activityId);
            if (interfaceC1335140kjtLIZIZ != null) {
                interfaceC1335140kjtLIZIZ.LIZ(StepMobType.DETAIL, c1334710kjC);
            }
        }
    }

    public final void cl1(MusicDetailFragmentData pageData) {
        String partnerMusicId;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.n = pageData;
        this.l = SystemClock.elapsedRealtime();
        this.j.setValue(C1336720kmR.LIZ);
        String musicId = pageData.getMusicId();
        if ((musicId == null || musicId.length() == 0) && (partnerMusicId = pageData.getPartnerMusicId()) != null && partnerMusicId.length() != 0) {
            this.k = pageData.getPartnerMusicId();
            sendRequest(pageData.getPartnerMusicId(), pageData.getPartnerName(), 1);
            return;
        }
        if (!pageData.isMultiDetail()) {
            this.k = pageData.getMusicId();
            sendRequest(MusicPageReqUtils.LIZJ(pageData, AFLambdaS386S0000000_28.get$arr$(94)));
            return;
        }
        C1338880kpv c1338880kpvLIZJ = MusicPageReqUtils.LIZJ(pageData, null);
        Object value = MusicDetailApiCacheHelper.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Observable<MusicMultiDetail> observableQueryMusicMultiDetail = ((MusicDetailApi.DetailApi) value).queryMusicMultiDetail(c1338880kpvLIZJ.LJ());
        Intrinsics.checkNotNullExpressionValue(observableQueryMusicMultiDetail, "queryMusicMultiDetail(...)");
        Disposable disposableSubscribe = RxExtKt.LIZ(observableQueryMusicMultiDetail).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(93), 9)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 286), 72), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 287), 72));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Yk1(disposableSubscribe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1(Throwable th) {
        Boolean boolValueOf;
        MusicDetail musicDetail;
        IAVMobService iAVMobServiceProvideMobService;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
        bl1(new ALambdaS54S0100100_28(th, jElapsedRealtime, 2));
        IAVMonitorService iAVMonitorService = (IAVMonitorService) this.f11417m.getValue();
        if (iAVMonitorService != null && (iAVMobServiceProvideMobService = iAVMonitorService.provideMobService()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("resource_type", "music_detail_request");
            String str = this.k;
            String message = GeckoXAdapter.INVALID_BUCKET_ID;
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("resource_id", str);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            if (th != null) {
                message = th.getMessage();
            }
            eventMapBuilderNewBuilder.appendParam("error_msg", message);
            eventMapBuilderNewBuilder.appendParam("status", 1);
            iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
        }
        MutableLiveData<MusicDetail> mutableLiveData = this.f;
        MusicDetailFragmentData musicDetailFragmentData = this.n;
        MusicDetail musicDetail2 = null;
        if (musicDetailFragmentData != null) {
            boolValueOf = Boolean.valueOf(musicDetailFragmentData.isMultiDetail());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            this.j.setValue(new C1336690kmO(null));
            musicDetail2 = new MusicDetail();
        } else {
            try {
                MusicDetail musicDetail3 = new MusicDetail();
                musicDetail3.LJJLJLI((MDMusic) new Gson().fromJson(new Gson().toJson(this.g.getValue()), MDMusic.class));
                musicDetail3.LJJLL(this.h.getValue());
                if (musicDetail3.LJJLIIIJLJLI() != null) {
                    this.c = 1;
                    this.j.setValue(C1336730kmS.LIZ);
                } else {
                    this.j.setValue(new C1336690kmO(null));
                }
                Result.m1866constructorimpl(musicDetail3);
                musicDetail = musicDetail3;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mu.v2.vie1.mus27", "doofai", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                musicDetail = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(musicDetail)) {
                musicDetail2 = musicDetail;
            }
        }
        mutableLiveData.setValue(musicDetail2);
        ToolsLogUtil.d(C432510Gqs.LIZIZ, "[MusicDetailViewModel.kt doOnFailed] tools detail, music crash, _data.value=" + this.f.getValue());
        this.l = -1L;
    }

    public final void al1(MusicDetail musicDetail) {
        JSONObject jSONObject;
        String str;
        UrlModel urlModel;
        List<String> urlList;
        AbstractC1336680kmN c1336690kmO;
        IAVPerformance iAVPerformanceProvideAVPerformance;
        IAVMobService iAVMobServiceProvideMobService;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
        bl1(new ALambdaS54S0100100_28(musicDetail, jElapsedRealtime, 3));
        IAVMonitorService iAVMonitorService = (IAVMonitorService) this.f11417m.getValue();
        if (iAVMonitorService != null && (iAVMobServiceProvideMobService = iAVMonitorService.provideMobService()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("resource_type", "music_detail_request");
            String str2 = this.k;
            if (str2 == null) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            eventMapBuilderNewBuilder.appendParam("resource_id", str2);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("status", 0);
            iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
        }
        IAVMonitorService iAVMonitorService2 = (IAVMonitorService) this.f11417m.getValue();
        if (iAVMonitorService2 != null && (iAVPerformanceProvideAVPerformance = iAVMonitorService2.provideAVPerformance()) != null) {
            iAVPerformanceProvideAVPerformance.step("music_detail_page", "music_onSuccess");
        }
        MDMusic mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI != null) {
            try {
                String extra = mDMusicLJJLIIIJLJLI.getExtra();
                if (extra != null && extra.length() != 0) {
                    jSONObject = new JSONObject(mDMusicLJJLIIIJLJLI.getExtra());
                } else {
                    jSONObject = new JSONObject();
                }
                MusicImageBeatsStruct musicImageBeatsStruct = mDMusicLJJLIIIJLJLI.musicImageBeats;
                if (musicImageBeatsStruct == null || (urlModel = musicImageBeatsStruct.musicImageBeatsUrl) == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    MusicImageBeatsStruct musicImageBeatsStruct2 = mDMusicLJJLIIIJLJLI.musicImageBeats;
                    if (musicImageBeatsStruct2 != null) {
                        str = musicImageBeatsStruct2.musicImageBeatsRaw;
                    } else {
                        str = null;
                    }
                }
                jSONObject.put("image_beats_url", str);
                mDMusicLJJLIIIJLJLI.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.v2.vie1.mus27", "doosu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            MusicDetailFragmentData musicDetailFragmentData = this.n;
            if (musicDetailFragmentData == null || !musicDetailFragmentData.isMultiDetail()) {
                this.c = 1;
            }
        }
        this.f.setValue(musicDetail);
        MusicDetailFragmentData musicDetailFragmentData2 = this.n;
        if (musicDetailFragmentData2 != null && musicDetailFragmentData2.isMultiDetail()) {
            MutableLiveData<AbstractC1336680kmN> mutableLiveData = this.j;
            if (musicDetail.LJJLIIIJLJLI() != null) {
                c1336690kmO = C1336730kmS.LIZ;
            } else {
                c1336690kmO = new C1336690kmO(null);
            }
            mutableLiveData.setValue(c1336690kmO);
        } else {
            this.j.setValue(C1336730kmS.LIZ);
        }
        this.b.setValue(Boolean.TRUE);
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MusicDetailViewModel.kt doOnSuccess] tools detail, music crash, _data.value=");
        sb.append(this.f.getValue());
        ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
        this.l = -1L;
    }
}
