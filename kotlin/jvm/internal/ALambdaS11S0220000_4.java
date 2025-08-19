package kotlin.jvm.internal;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS6S0300000_4;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH$playVideo$1$1$1$2;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.pad.PadRecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.pad.PadRecommendVideoVH$playVideo$1$3$1$2;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS11S0220000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0220000_4 aLambdaS11S0220000_4) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        ((RecommendVideoVH) aLambdaS11S0220000_4.l1).o2(aLambdaS11S0220000_4.z3, aLambdaS11S0220000_4.z2);
        RecommendVideoVH recommendVideoVH = (RecommendVideoVH) aLambdaS11S0220000_4.l1;
        Aweme aweme = recommendVideoVH.k;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            Aweme aweme2 = (Aweme) aLambdaS11S0220000_4.l0;
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) recommendVideoVH.f.LIZ;
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            recommendVideoPresenter.p0(aid);
            Aweme aweme3 = recommendVideoVH.k;
            Intrinsics.checkNotNull(aweme3);
            InfoPanelModuleKt.LIZLLL(recommendVideoVH, true, albumInfoStruct, aweme3, false);
            DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recommendVideoVH.itemView, R.id.luj), R.id.xmf);
            if (duxButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(duxButton, recommendVideoVH, 256));
            }
            ALambdaS227S0300000_4 aLambdaS227S0300000_4 = new ALambdaS227S0300000_4(recommendVideoVH, albumInfoStruct, aweme2, 31);
            recommendVideoVH.o = LifecycleOwnerKt.getLifecycleScope(recommendVideoVH.e).launchWhenResumed(new RecommendVideoVH$playVideo$1$1$1$2(recommendVideoVH, aLambdaS227S0300000_4, null));
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recommendVideoVH.itemView, R.id.luj), R.id.v04);
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS6S0300000_4(duxImageView, recommendVideoVH, aLambdaS227S0300000_4, 56));
            }
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recommendVideoVH.itemView, R.id.luj), R.id.v1c);
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS6S0300000_4(duxTextView, recommendVideoVH, aLambdaS227S0300000_4, 57));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0220000_4 aLambdaS11S0220000_4) {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        PadRecommendVideoVH padRecommendVideoVH = (PadRecommendVideoVH) aLambdaS11S0220000_4.l1;
        padRecommendVideoVH.b = true;
        padRecommendVideoVH.c = false;
        ((RecommendVideoPresenter) padRecommendVideoVH.f.LIZ).i0().Yk1(padRecommendVideoVH.A, true);
        ((PadRecommendVideoVH) aLambdaS11S0220000_4.l1).o2(aLambdaS11S0220000_4.z3, aLambdaS11S0220000_4.z2);
        PadRecommendVideoVH padRecommendVideoVH2 = (PadRecommendVideoVH) aLambdaS11S0220000_4.l1;
        Aweme aweme = padRecommendVideoVH2.k;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            Aweme aweme2 = (Aweme) aLambdaS11S0220000_4.l0;
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) padRecommendVideoVH2.f.LIZ;
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            recommendVideoPresenter.p0(aid);
            Aweme aweme3 = padRecommendVideoVH2.k;
            Intrinsics.checkNotNull(aweme3);
            InfoPanelModuleKt.LIZLLL(padRecommendVideoVH2, true, albumInfoStruct, aweme3, false);
            DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padRecommendVideoVH2.itemView, R.id.luj), R.id.xmf);
            if (duxButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS18S0200000_4(duxButton, padRecommendVideoVH2, 259));
            }
            ALambdaS327S0300000_4 aLambdaS327S0300000_4 = new ALambdaS327S0300000_4(padRecommendVideoVH2, albumInfoStruct, aweme2, 1);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padRecommendVideoVH2.itemView, R.id.luj), R.id.v1c);
            if (textView != null) {
                textView.setText("重播");
            }
            padRecommendVideoVH2.o = LifecycleOwnerKt.getLifecycleScope(padRecommendVideoVH2.e).launchWhenResumed(new PadRecommendVideoVH$playVideo$1$3$1$2(aLambdaS327S0300000_4, null));
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padRecommendVideoVH2.itemView, R.id.luj), R.id.v04);
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS4S0300000_2(duxImageView, padRecommendVideoVH2, aLambdaS327S0300000_4, 120));
            }
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padRecommendVideoVH2.itemView, R.id.luj), R.id.v1c);
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS4S0300000_2(duxTextView, padRecommendVideoVH2, aLambdaS327S0300000_4, BuildConfig.VERSION_CODE));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0220000_4(RecommendVideoVH recommendVideoVH, boolean z, boolean z2, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = recommendVideoVH;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0220000_4(PadRecommendVideoVH padRecommendVideoVH, boolean z, boolean z2, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = padRecommendVideoVH;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = aweme;
    }
}
