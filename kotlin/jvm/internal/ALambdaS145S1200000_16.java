package kotlin.jvm.internal;

import X.C1339120kqJ;
import X.C701330RWe;
import X.InterfaceC690810QwW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.TakePhotoFlowMachine;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicComponent;
import com.ss.android.vesdk.VEUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS145S1200000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S1200000_16 aLambdaS145S1200000_16) {
        RecordFollowingShootComponent.A0((RecordFollowingShootComponent) aLambdaS145S1200000_16.l2, aLambdaS145S1200000_16.s0, ((VEUtils.VEVideoFileInfo) aLambdaS145S1200000_16.l1).duration);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS145S1200000_16 aLambdaS145S1200000_16) {
        String str = aLambdaS145S1200000_16.s0;
        if (str != null) {
            ((RecordPresetResourceLoader) aLambdaS145S1200000_16.l2).LJIJJ((AVMusic) aLambdaS145S1200000_16.l1, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS145S1200000_16 aLambdaS145S1200000_16) {
        ((RecommendMusicComponent) aLambdaS145S1200000_16.l2).u0().LLILLJJLI(aLambdaS145S1200000_16.s0, (MusicModel) aLambdaS145S1200000_16.l1, "");
        ((RecommendMusicComponent) aLambdaS145S1200000_16.l2).r = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS145S1200000_16 aLambdaS145S1200000_16) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("take photo by main shoot from ");
        sb.append(C701330RWe.LJJJLIIL(((TakePhotoFlowMachine) aLambdaS145S1200000_16.l2).LJI()));
        sb.append(", shootSource: ");
        sb.append((InterfaceC690810QwW) aLambdaS145S1200000_16.l1);
        sb.append(", context.temporarilyWorking: ");
        sb.append(((TakePhotoFlowMachine) aLambdaS145S1200000_16.l2).a.LIZLLL);
        ToolsLogUtil.i(c1339120kqJ, "TakePhotoFlowMachine", StringBuilderCache.release(sb));
        ((TakePhotoFlowMachine) aLambdaS145S1200000_16.l2).LJFF().Gd1(true, false);
        ((TakePhotoFlowMachine) aLambdaS145S1200000_16.l2).LJFF().V0(aLambdaS145S1200000_16.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1200000_16(RecommendMusicComponent recommendMusicComponent, String str, MusicModel musicModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = recommendMusicComponent;
        this.s0 = str;
        this.l1 = musicModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1200000_16(String str, RecordPresetResourceLoader recordPresetResourceLoader, AVMusic aVMusic, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = recordPresetResourceLoader;
        this.l1 = aVMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1200000_16(TakePhotoFlowMachine takePhotoFlowMachine, InterfaceC690810QwW interfaceC690810QwW, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = takePhotoFlowMachine;
        this.l1 = interfaceC690810QwW;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS145S1200000_16(RecordFollowingShootComponent recordFollowingShootComponent, String str, VEUtils.VEVideoFileInfo vEVideoFileInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordFollowingShootComponent;
        this.s0 = str;
        this.l1 = vEVideoFileInfo;
    }
}
