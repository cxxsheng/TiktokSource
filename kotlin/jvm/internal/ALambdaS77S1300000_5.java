package kotlin.jvm.internal;

import X.C652340PbZ;
import X.InterfaceC311570C3c;
import android.content.Context;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS77S1300000_5 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S1300000_5 aLambdaS77S1300000_5) {
        final SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = (SoloKtvOrderSongViewModel) aLambdaS77S1300000_5.l3;
        final Context context = (Context) aLambdaS77S1300000_5.l1;
        final C652340PbZ c652340PbZ = (C652340PbZ) aLambdaS77S1300000_5.l2;
        final String str = aLambdaS77S1300000_5.s0;
        InterfaceC311570C3c interfaceC311570C3c = new InterfaceC311570C3c() { // from class: X.0PRW
            @Override // X.InterfaceC311570C3c
            public final void LIZ() {
                ToastUtil.centerToast(R.string.__res_0x7f11af9c);
                C652520Pbr.LIZ.LJIILIIL(2);
            }

            @Override // X.InterfaceC311570C3c
            public final void LIZIZ() {
                ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
                if (currentClient != null) {
                    currentClient.mute("SoloKtvOrderSongViewModel.kt.disconnectSuccess");
                }
                SoloKtvOrderSongViewModel soloKtvOrderSongViewModel2 = soloKtvOrderSongViewModel;
                Context context2 = context;
                C652340PbZ c652340PbZ2 = c652340PbZ;
                String str2 = str;
                soloKtvOrderSongViewModel2.getClass();
                SoloKtvOrderSongViewModel.Zk1(context2, c652340PbZ2, str2);
            }
        };
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.guestDisconnect(CameraPositionSearchWaitTime.DEFAULT, interfaceC311570C3c);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S1300000_5 aLambdaS77S1300000_5) {
        String str;
        Integer num = (Integer) aLambdaS77S1300000_5.l3;
        if (num != null && num.intValue() == 7601) {
            ToastUtil.centerToast("已申请，等待群主审批");
            ((Function1) aLambdaS77S1300000_5.l1).invoke(Integer.valueOf(GroupInfo.UserInGroupStatus.Applied.getValue()));
        } else {
            Long l = (Long) aLambdaS77S1300000_5.l2;
            if (l != null && l.longValue() == 0) {
                ToastUtil.centerToast("成功加群，可在消息页查看");
                ((Function1) aLambdaS77S1300000_5.l1).invoke(Integer.valueOf(GroupInfo.UserInGroupStatus.Engaged.getValue()));
                str = ProfileManager.VERSION;
                KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_join_result", MapsKt__MapsKt.mapOf(TuplesKt.to("user_type", KtvLoggerHelper.LJJIJIIJIL()), TuplesKt.to("if_success", ProfileManager.VERSION)));
                KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_join_result", MapsKt__MapsKt.mapOf(TuplesKt.to("user_type", KtvLoggerHelper.LJJIJIIJIL()), TuplesKt.to("if_success", str)));
                return Unit.INSTANCE;
            }
            ((Function1) aLambdaS77S1300000_5.l1).invoke(Integer.valueOf(GroupInfo.UserInGroupStatus.Clear.getValue()));
            ToastUtil.centerToast(String.valueOf(aLambdaS77S1300000_5.s0));
        }
        str = "0";
        KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_join_result", MapsKt__MapsKt.mapOf(TuplesKt.to("user_type", KtvLoggerHelper.LJJIJIIJIL()), TuplesKt.to("if_success", str)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S1300000_5(SoloKtvOrderSongViewModel soloKtvOrderSongViewModel, Context context, C652340PbZ c652340PbZ, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = soloKtvOrderSongViewModel;
        this.l1 = context;
        this.l2 = c652340PbZ;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S1300000_5(Integer num, Integer num2, Function1<? super Integer, Unit> function1, Long l, String str) {
        super(0);
        this.$t = str;
        this.l3 = num;
        this.l1 = num2;
        this.l2 = function1;
        this.s0 = l;
    }
}
