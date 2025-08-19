package kotlin.jvm.internal;

import X.C0LU0;
import X.C21463518sQ;
import X.C21465418sj;
import X.InterfaceC21466318ss;
import X.InterfaceC21560819Jj;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdResult;
import com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ALambdaS45S1400000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S1400000_44 aLambdaS45S1400000_44) {
        ((AbsLynxAdButtonViewComponent) aLambdaS45S1400000_44.l4).LJLJLLL((BulletContainerView) aLambdaS45S1400000_44.l3, aLambdaS45S1400000_44.s0, (Bundle) aLambdaS45S1400000_44.l1, (ContextProviderFactory) aLambdaS45S1400000_44.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S1400000_44 aLambdaS45S1400000_44) {
        Activity activity = (Activity) aLambdaS45S1400000_44.l1;
        C0LU0 c0lu0 = (C0LU0) aLambdaS45S1400000_44.l2;
        C21465418sj c21465418sj = (C21465418sj) aLambdaS45S1400000_44.l3;
        final OnFlowAdResult onFlowAdResult = (OnFlowAdResult) aLambdaS45S1400000_44.l4;
        final String str = aLambdaS45S1400000_44.s0;
        C21463518sQ.LIZ(activity, c0lu0, c21465418sj, new InterfaceC21466318ss() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService$getAd$1$1$1
            @Override // X.InterfaceC21466318ss
            public void onSuccess(InterfaceC21560819Jj adView) {
                Intrinsics.checkNotNullParameter(adView, "adView");
                onFlowAdResult.onSuccess(new FlowAdResult(str, AdType.APP_FLOW_AD, AbsFlowAdResult.Source.PRELOAD, adView));
            }

            @Override // X.InterfaceC21466318ss
            public void onError(Integer num, String str2) {
                onFlowAdResult.onFail(AbsFlowAdResult.Source.PRELOAD, num, str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S1400000_44 aLambdaS45S1400000_44) {
        Activity activity = (Activity) aLambdaS45S1400000_44.l1;
        C0LU0 c0lu0 = (C0LU0) aLambdaS45S1400000_44.l4;
        C21465418sj c21465418sj = (C21465418sj) aLambdaS45S1400000_44.l2;
        final OnFlowAdResult onFlowAdResult = (OnFlowAdResult) aLambdaS45S1400000_44.l3;
        final String str = aLambdaS45S1400000_44.s0;
        C21463518sQ.LIZ(activity, c0lu0, c21465418sj, new InterfaceC21466318ss() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService$getAd$2$onSuccess$1$1
            @Override // X.InterfaceC21466318ss
            public void onSuccess(InterfaceC21560819Jj adView) {
                Intrinsics.checkNotNullParameter(adView, "adView");
                onFlowAdResult.onSuccess(new FlowAdResult(str, AdType.APP_FLOW_AD, AbsFlowAdResult.Source.REQUEST, adView));
            }

            @Override // X.InterfaceC21466318ss
            public void onError(Integer num, String str2) {
                onFlowAdResult.onFail(AbsFlowAdResult.Source.REQUEST, num, str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S1400000_44 aLambdaS45S1400000_44) {
        Activity activity = (Activity) aLambdaS45S1400000_44.l1;
        C0LU0 c0lu0 = (C0LU0) aLambdaS45S1400000_44.l4;
        C21465418sj c21465418sj = (C21465418sj) aLambdaS45S1400000_44.l2;
        final OnFlowAdResult onFlowAdResult = (OnFlowAdResult) aLambdaS45S1400000_44.l3;
        final String str = aLambdaS45S1400000_44.s0;
        C21463518sQ.LIZ(activity, c0lu0, c21465418sj, new InterfaceC21466318ss() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService$getAd$4$onSuccess$1$1
            @Override // X.InterfaceC21466318ss
            public void onSuccess(InterfaceC21560819Jj adView) {
                Intrinsics.checkNotNullParameter(adView, "adView");
                onFlowAdResult.onSuccess(new FlowAdResult(str, AdType.APP_FLOW_AD_FORCE, AbsFlowAdResult.Source.REQUEST, adView));
            }

            @Override // X.InterfaceC21466318ss
            public void onError(Integer num, String str2) {
                onFlowAdResult.onFail(AbsFlowAdResult.Source.REQUEST, num, str2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S1400000_44(AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent, BulletContainerView bulletContainerView, String str, Bundle bundle, ContextProviderFactory contextProviderFactory, int i) {
        super(0);
        this.$t = i;
        this.l4 = absLynxAdButtonViewComponent;
        this.l3 = bulletContainerView;
        this.s0 = str;
        this.l1 = bundle;
        this.l2 = contextProviderFactory;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS45S1400000_44(android.app.Activity r3, X.C0LU0 r4, X.C21465418sj r5, com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult r6, java.lang.String r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            int r8 = 1 - r8
            if (r8 == 0) goto L16
            r1 = r2
            r1.l1 = r3
            r1.l4 = r4
            r1.l2 = r5
            r1.l3 = r6
            r1.s0 = r7
            r0 = 0
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l3 = r5
            r1.l4 = r6
            r1.s0 = r7
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS45S1400000_44.<init>(android.app.Activity, X.0LU0, X.18sj, com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult, java.lang.String, int):void");
    }
}
