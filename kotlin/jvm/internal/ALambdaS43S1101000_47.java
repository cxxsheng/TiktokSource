package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.parser.normal.delegate.DrawLineInvokeProxy;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS43S1101000_47 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S1101000_47 aLambdaS43S1101000_47) {
        return Integer.valueOf(((DrawLineInvokeProxy) aLambdaS43S1101000_47.l1).getTarget().getColor(aLambdaS43S1101000_47.s0, aLambdaS43S1101000_47.i2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S1101000_47 aLambdaS43S1101000_47) {
        int iIntValue;
        int iIntValue2;
        ArrayList arrayList = new ArrayList();
        HashMap<Integer, ArrayList<VideoComponent>> map = VideoComponentExistsChecker.videosExistMap;
        int i = aLambdaS43S1101000_47.i2;
        synchronized (map) {
            ArrayList<VideoComponent> arrayList2 = map.get(Integer.valueOf(i));
            if (arrayList2 != null) {
                arrayList = new ArrayList(arrayList2);
            }
        }
        if (arrayList.size() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(arrayList.size());
            sb.append(" video components on page");
            BdpLogger.d("VideoComponentExistsChecker", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            VideoComponentExistsChecker.VideoFeedBackParams videoFeedBackParams = new VideoComponentExistsChecker.VideoFeedBackParams(VideoComponentExistsChecker.VideoPlayState.ERROR.getState(), "", 0, 0, new VideoComponentExistsChecker.VideoNetParams("", 0, 0), false);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                VideoComponent videoComponent = (VideoComponent) it.next();
                String videoSrc$miniapp_basic_release = videoComponent.getVideoSrc$miniapp_basic_release();
                if (videoSrc$miniapp_basic_release == null) {
                    videoSrc$miniapp_basic_release = "";
                }
                videoFeedBackParams.setVideoSrc(videoSrc$miniapp_basic_release);
                videoFeedBackParams.setPlayState(VideoComponentExistsChecker.INSTANCE.formatState(videoComponent).getState());
                Integer videoHeight$miniapp_basic_release = videoComponent.getVideoHeight$miniapp_basic_release();
                if (videoHeight$miniapp_basic_release != null) {
                    iIntValue = videoHeight$miniapp_basic_release.intValue();
                } else {
                    iIntValue = 0;
                }
                videoFeedBackParams.setVideoHeight(iIntValue);
                Integer videoWidth$miniapp_basic_release = videoComponent.getVideoWidth$miniapp_basic_release();
                if (videoWidth$miniapp_basic_release != null) {
                    iIntValue2 = videoWidth$miniapp_basic_release.intValue();
                } else {
                    iIntValue2 = 0;
                }
                videoFeedBackParams.setVideoWidth(iIntValue2);
                VideoComponentExistsChecker.VideoNetParams netParams = VideoComponentExistsChecker.videoNetParamsSetSource.get(Integer.valueOf(videoComponent.getComponentId()));
                if (netParams == null) {
                    netParams = videoFeedBackParams.getNetParams();
                }
                videoFeedBackParams.setNetParams(netParams);
                videoFeedBackParams.setAdComponent(videoComponent.isAdComponent());
                videoFeedBackParams.reportDiagnosePoint((BdpAppContext) aLambdaS43S1101000_47.l1, aLambdaS43S1101000_47.s0, jCurrentTimeMillis);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S1101000_47(DrawLineInvokeProxy drawLineInvokeProxy, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = drawLineInvokeProxy;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S1101000_47(BdpAppContext bdpAppContext, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.i2 = i;
    }
}
