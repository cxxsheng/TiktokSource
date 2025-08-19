package kotlin.jvm.internal;

import X.C0J50;
import X.InterfaceC2257751DIk;
import android.app.Activity;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MenuToastView;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class ALambdaS78S1300000_6 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S1300000_6 aLambdaS78S1300000_6) {
        IHostCheckLive iHostCheckLiveLIZLLL = ((LiveInnerFeedHelper) aLambdaS78S1300000_6.l3).LIZLLL();
        if (iHostCheckLiveLIZLLL != null) {
            iHostCheckLiveLIZLLL.LIZLLL(aLambdaS78S1300000_6.s0, (TenantPublishers) aLambdaS78S1300000_6.l2, (InterfaceC2257751DIk) aLambdaS78S1300000_6.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S1300000_6 aLambdaS78S1300000_6) {
        Activity currentActivity = ((BdpAppContext) aLambdaS78S1300000_6.l1).getCurrentActivity();
        if (currentActivity != null) {
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS78S1300000_6.l1;
            MenuToastView menuToastView = new MenuToastView(currentActivity, bdpAppContext, aLambdaS78S1300000_6.s0, (Integer) aLambdaS78S1300000_6.l2, (MiniGameMenuToastService.MenuToastType) aLambdaS78S1300000_6.l3);
            C0J50 miniAppContainerView = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppContainerView();
            if (miniAppContainerView != null) {
                miniAppContainerView.addView(menuToastView);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showMenuToast at ");
            sb.append(System.currentTimeMillis());
            BdpLogger.i("MenuToastView", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S1300000_6(BdpAppContext bdpAppContext, String str, Integer num, MiniGameMenuToastService.MenuToastType menuToastType, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = num;
        this.l3 = menuToastType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S1300000_6(LiveInnerFeedHelper liveInnerFeedHelper, String str, TenantPublishers tenantPublishers, InterfaceC2257751DIk interfaceC2257751DIk, int i) {
        super(0);
        this.$t = i;
        this.l3 = liveInnerFeedHelper;
        this.s0 = str;
        this.l2 = tenantPublishers;
        this.l1 = interfaceC2257751DIk;
    }
}
