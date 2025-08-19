package kotlin.jvm.internal;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.instantanchor.ECInstantAnchorImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS3S1600000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1600000_1 aLambdaS3S1600000_1) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECInstantAnchorImpl$onPageSelect$2_invoke");
        final ECInstantAnchorImpl eCInstantAnchorImpl = (ECInstantAnchorImpl) aLambdaS3S1600000_1.l6;
        final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS3S1600000_1.l5;
        final CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) aLambdaS3S1600000_1.l3;
        final QUIModuleBusinessScene qUIModuleBusinessScene = (QUIModuleBusinessScene) aLambdaS3S1600000_1.l4;
        final View view = (View) aLambdaS3S1600000_1.l1;
        final Aweme aweme = (Aweme) aLambdaS3S1600000_1.l2;
        final String str = aLambdaS3S1600000_1.s0;
        transmitHandler.post(new Runnable(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene, view, aweme, str) { // from class: X.03DQ
            public CallbackRunnable _d_p;
            public final /* synthetic */ VideoItemParams b;
            public final /* synthetic */ CommonAnchorBasicInfoStruct c;
            public final /* synthetic */ View d;
            public final /* synthetic */ Aweme e;
            public final /* synthetic */ String f;

            {
                this.d = view;
                this.e = aweme;
                this.f = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ(this.b, this.c, this.d, this.e, this.f);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1600000_1 aLambdaS3S1600000_1) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECInstantAnchorImpl$onPageSelect$4_invoke");
        final ECInstantAnchorImpl eCInstantAnchorImpl = (ECInstantAnchorImpl) aLambdaS3S1600000_1.l6;
        final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS3S1600000_1.l5;
        final CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) aLambdaS3S1600000_1.l3;
        final QUIModuleBusinessScene qUIModuleBusinessScene = (QUIModuleBusinessScene) aLambdaS3S1600000_1.l4;
        final View view = (View) aLambdaS3S1600000_1.l1;
        final Aweme aweme = (Aweme) aLambdaS3S1600000_1.l2;
        final String str = aLambdaS3S1600000_1.s0;
        transmitHandler.post(new Runnable(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene, view, aweme, str) { // from class: X.03DR
            public CallbackRunnable _d_p;
            public final /* synthetic */ VideoItemParams b;
            public final /* synthetic */ CommonAnchorBasicInfoStruct c;
            public final /* synthetic */ View d;
            public final /* synthetic */ Aweme e;
            public final /* synthetic */ String f;

            {
                this.d = view;
                this.e = aweme;
                this.f = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ(this.b, this.c, this.d, this.e, this.f);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1600000_1(ECInstantAnchorImpl eCInstantAnchorImpl, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene, View view, Aweme aweme, String str, int i) {
        super(0);
        this.$t = i;
        this.l6 = eCInstantAnchorImpl;
        this.l5 = videoItemParams;
        this.l3 = commonAnchorBasicInfoStruct;
        this.l4 = qUIModuleBusinessScene;
        this.l1 = view;
        this.l2 = aweme;
        this.s0 = str;
    }
}
