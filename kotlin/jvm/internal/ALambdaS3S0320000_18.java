package kotlin.jvm.internal;

import X.AbstractC747520TDv;
import X.C1395270mIs;
import X.C1G59;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.PublishPageSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PaymentSettingItem;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ALambdaS3S0320000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0320000_18 aLambdaS3S0320000_18) {
        PublishData publishData = (PublishData) aLambdaS3S0320000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS3S0320000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS3S0320000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        final boolean z = aLambdaS3S0320000_18.z4;
        final boolean z2 = aLambdaS3S0320000_18.z3;
        return new PaymentSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDP
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                if (z) {
                    return DisplayPosition.PUBLISH_EXTEND_AREA;
                }
                if (z2) {
                    return DisplayPosition.ADVANCE_SETTINGS_PANEL;
                }
                return DisplayPosition.NONE;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0320000_18 aLambdaS3S0320000_18) {
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "playLive() seek done");
        C1395270mIs.LIZLLL(0L, new ALambdaS3S0320000_18((InfiniWindowsPreviewComponent) aLambdaS3S0320000_18.l2, (InterfaceC741680SwN) aLambdaS3S0320000_18.l0, aLambdaS3S0320000_18.z3, (InfiniWindow) aLambdaS3S0320000_18.l1, aLambdaS3S0320000_18.z4, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0320000_18 aLambdaS3S0320000_18) {
        if (((InfiniWindowsPreviewComponent) aLambdaS3S0320000_18.l2).x0((InterfaceC741680SwN) aLambdaS3S0320000_18.l0) != InfiniWindowsPreviewApi.LivePlayState.ToPlayAnim && ((InfiniWindowsPreviewComponent) aLambdaS3S0320000_18.l2).x0((InterfaceC741680SwN) aLambdaS3S0320000_18.l0) != InfiniWindowsPreviewApi.LivePlayState.ToPlay) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playLive() cancel cause livePlayState = ");
            sb.append(((InfiniWindowsPreviewComponent) aLambdaS3S0320000_18.l2).x0((InterfaceC741680SwN) aLambdaS3S0320000_18.l0));
            C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        } else {
            ((InterfaceC741680SwN) aLambdaS3S0320000_18.l0).getEditor().LJIJJ.invoke().LJIIJ().play();
            boolean z = aLambdaS3S0320000_18.z3;
            InfiniWindowsPreviewComponent.E0((InfiniWindowsPreviewComponent) aLambdaS3S0320000_18.l2, (InterfaceC741680SwN) aLambdaS3S0320000_18.l0, z, (InfiniWindow) aLambdaS3S0320000_18.l1, aLambdaS3S0320000_18.z4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0320000_18(PublishPageSettingsManager publishPageSettingsManager, boolean z, boolean z2, PublishData publishData, PageApi pageApi, int i) {
        super(0);
        this.$t = i;
        this.l2 = publishPageSettingsManager;
        this.z4 = z;
        this.z3 = z2;
        this.l1 = publishData;
        this.l0 = pageApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0320000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN interfaceC741680SwN, boolean z, InfiniWindow infiniWindow, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniWindowsPreviewComponent;
        this.l0 = interfaceC741680SwN;
        this.z3 = z;
        this.l1 = infiniWindow;
        this.z4 = z2;
    }
}
