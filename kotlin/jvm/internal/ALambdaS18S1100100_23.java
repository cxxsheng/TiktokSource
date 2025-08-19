package kotlin.jvm.internal;

import X.C1336730kmS;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.model.CommonEntranceResponse;
import com.ss.android.ugc.aweme.music.model.EffectResponse;
import com.ss.android.ugc.aweme.music.model.FlashMobResponse;
import com.ss.android.ugc.aweme.music.model.InterestEffectResponse;
import com.ss.android.ugc.aweme.music.model.InterestFlashMobResponse;
import com.ss.android.ugc.aweme.music.model.MusicDetailInterestResponse;
import com.ss.android.ugc.aweme.music.model.MusicInterestData;
import com.ss.android.ugc.aweme.music.model.TemplateResponse;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.model.template.MusicTemplateResponse;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS18S1100100_23 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1100100_23 aLambdaS18S1100100_23, Object obj) {
        ((MusicInterestViewModel) aLambdaS18S1100100_23.l1).dl1(aLambdaS18S1100100_23.j2, aLambdaS18S1100100_23.s0, ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1100100_23 aLambdaS18S1100100_23, Object obj) {
        MusicTemplateResponse musicTemplateResponseLIZ;
        InterestFlashMobResponse interestFlashMobResponseLIZ;
        InterestEffectResponse interestEffectResponseLIZ;
        IAVPerformance iAVPerformanceProvideAVPerformance;
        IAVMobService iAVMobServiceProvideMobService;
        IAVPerformance iAVPerformanceProvideAVPerformance2;
        Integer numLIZIZ;
        MusicDetailInterestResponse musicDetailInterestResponse = (MusicDetailInterestResponse) obj;
        if (musicDetailInterestResponse.status_code != 0) {
            ((MusicInterestViewModel) aLambdaS18S1100100_23.l1).dl1(aLambdaS18S1100100_23.j2, aLambdaS18S1100100_23.s0, musicDetailInterestResponse.message);
        } else {
            MusicInterestViewModel musicInterestViewModel = (MusicInterestViewModel) aLambdaS18S1100100_23.l1;
            Intrinsics.checkNotNull(musicDetailInterestResponse);
            String str = aLambdaS18S1100100_23.s0;
            long j = aLambdaS18S1100100_23.j2;
            musicInterestViewModel.getClass();
            TemplateResponse templateResponse = musicDetailInterestResponse.getTemplateResponse();
            InsertCommonEntranceResponse insertCommonEntranceResponseLIZ = null;
            if (templateResponse != null && templateResponse.LIZJ() == 200) {
                musicTemplateResponseLIZ = templateResponse.LIZ();
            } else {
                musicTemplateResponseLIZ = null;
            }
            FlashMobResponse flashMobResponse = musicDetailInterestResponse.getFlashMobResponse();
            if (flashMobResponse != null && flashMobResponse.LIZJ() == 200) {
                interestFlashMobResponseLIZ = flashMobResponse.LIZ();
            } else {
                interestFlashMobResponseLIZ = null;
            }
            EffectResponse effectResponse = musicDetailInterestResponse.getEffectResponse();
            if (effectResponse != null && effectResponse.LIZJ() == 200) {
                interestEffectResponseLIZ = effectResponse.LIZ();
            } else {
                interestEffectResponseLIZ = null;
            }
            CommonEntranceResponse commonEntranceResponse = musicDetailInterestResponse.getCommonEntranceResponse();
            if (commonEntranceResponse != null && (numLIZIZ = commonEntranceResponse.LIZIZ()) != null && numLIZIZ.intValue() == 200) {
                insertCommonEntranceResponseLIZ = commonEntranceResponse.LIZ();
            }
            MusicInterestData musicInterestData = new MusicInterestData(musicTemplateResponseLIZ, interestFlashMobResponseLIZ, interestEffectResponseLIZ, insertCommonEntranceResponseLIZ);
            musicInterestViewModel.b.setValue(musicInterestData);
            musicInterestViewModel.c.setValue(C1336730kmS.LIZ);
            musicInterestViewModel.a.setValue(Boolean.TRUE);
            if (musicInterestData.LJ()) {
                IAVMonitorService iAVMonitorService = (IAVMonitorService) musicInterestViewModel.g.getValue();
                if (iAVMonitorService != null && (iAVPerformanceProvideAVPerformance2 = iAVMonitorService.provideAVPerformance()) != null) {
                    iAVPerformanceProvideAVPerformance2.step("music_detail_interest", "request_success");
                }
            } else {
                IAVMonitorService iAVMonitorService2 = (IAVMonitorService) musicInterestViewModel.g.getValue();
                if (iAVMonitorService2 != null && (iAVPerformanceProvideAVPerformance = iAVMonitorService2.provideAVPerformance()) != null) {
                    iAVPerformanceProvideAVPerformance.end("music_detail_interest", "request_success");
                }
            }
            IAVMonitorService iAVMonitorService3 = (IAVMonitorService) musicInterestViewModel.g.getValue();
            if (iAVMonitorService3 != null && (iAVMobServiceProvideMobService = iAVMonitorService3.provideMobService()) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("resource_type", "music_detail_interest_refresh");
                eventMapBuilderNewBuilder.appendParam("resource_id", str);
                eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
                eventMapBuilderNewBuilder.appendParam("status", !musicInterestData.LJ() ? 1 : 0);
                iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1100100_23(MusicInterestViewModel musicInterestViewModel, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicInterestViewModel;
        this.s0 = str;
        this.j2 = j;
    }
}
