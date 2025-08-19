package kotlin.jvm.internal;

import X.C1022180cb7;
import X.C1750190vXK;
import X.C1D5G;
import X.C20640015it;
import X.InterfaceC1005100c9Z;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneUnreadTipsBubbleIntervalSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ALambdaS55S0001000_42 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0001000_42(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0001000_42 aLambdaS55S0001000_42, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("attitude", aLambdaS55S0001000_42.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S0001000_42 aLambdaS55S0001000_42, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("attitude", aLambdaS55S0001000_42.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS55S0001000_42 aLambdaS55S0001000_42, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("attitude", aLambdaS55S0001000_42.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS55S0001000_42 aLambdaS55S0001000_42, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("attitude", aLambdaS55S0001000_42.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0001000_42 aLambdaS55S0001000_42, Object obj) {
        C1D5G mPFHomeTabBubbleAbility;
        ImPlaneEntranceView v = (ImPlaneEntranceView) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        int i = aLambdaS55S0001000_42.i0;
        DuxBadgeView duxBadgeView = v.g;
        if (duxBadgeView != null) {
            duxBadgeView.LJJIFFI(i);
        }
        if (!Intrinsics.areEqual(v.a, "homepage_home") && !Intrinsics.areEqual(v.a, "homepage_familiar")) {
            if (Intrinsics.areEqual(v.a, "homepage_profile")) {
                v.D1(i);
            }
        } else {
            Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            IMKevaConfig.Companion.getClass();
            long imPlaneUnreadTipsBubbleShowTs = jCurrentTimeMillis - C1750190vXK.LIZ().getImPlaneUnreadTipsBubbleShowTs();
            if ((C1750190vXK.LIZ().getImPlaneUnreadTipsBubbleShowTimes() >= ((C20640015it) ImPlaneUnreadTipsBubbleIntervalSetting.LIZIZ.getValue()).LIZIZ() || imPlaneUnreadTipsBubbleShowTs >= ((C20640015it) r1.getValue()).LIZ() * 1000) && (mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility()) != null) {
                mPFHomeTabBubbleAbility.Cb0(new C1022180cb7(HomePageLeftEntranceList.HOMEPAGE_LEFT_AIRPLANE.getId(), "新消息可以在这里查看", 5), new InterfaceC1005100c9Z() { // from class: X.0vXm
                    @Override // X.InterfaceC1005100c9Z
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onDismiss() {
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onFail(String failMessage) {
                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onShow() {
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setImPlaneUnreadTipsBubbleShowTs(System.currentTimeMillis());
                        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
                        IMKevaConfig iMKevaConfigLIZ2 = C1750190vXK.LIZ();
                        int imPlaneUnreadTipsBubbleShowTimes = iMKevaConfigLIZ2.getImPlaneUnreadTipsBubbleShowTimes();
                        iMKevaConfigLIZ2.setImPlaneUnreadTipsBubbleShowTimes(imPlaneUnreadTipsBubbleShowTimes + 1);
                        iMKevaConfigLIZ.setImPlaneUnreadTipsBubbleShowTimes(imPlaneUnreadTipsBubbleShowTimes);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
