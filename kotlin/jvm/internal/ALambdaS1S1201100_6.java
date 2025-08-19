package kotlin.jvm.internal;

import X.C0CB2;
import X.C0CB7;
import X.C0CKL;
import X.C12M5;
import X.C309430Bxq;
import X.C312410C6i;
import X.C941030aUE;
import X.InterfaceC313470CAk;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS1S1201100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1201100_6 aLambdaS1S1201100_6, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS1S1201100_6.i3;
        Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int iIntValue = numLIZ.intValue();
        String str = C312410C6i.LIZ.LIZ;
        long j = aLambdaS1S1201100_6.j4;
        Intrinsics.checkNotNull(c941030aUE);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLFF(i, iIntValue, str, j, c941030aUE);
        ((SelfDisciplineWidget) aLambdaS1S1201100_6.l2).onSetStatusSuccessV2(aLambdaS1S1201100_6.i3, aLambdaS1S1201100_6.s0, ((Long) aLambdaS1S1201100_6.l1).longValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1201100_6 aLambdaS1S1201100_6, Object obj) throws JSONException {
        String strLJJLI;
        List<IAnchorLinkUserBridge> linkedUsers;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers2;
        InterfaceC313470CAk viewInterface;
        C12M5 c12m5 = (C12M5) obj;
        if (Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), aLambdaS1S1201100_6.s0) && aLambdaS1S1201100_6.i3 == 0) {
            C0CKL.LJIILJJIL(C0CKL.LJFF);
        }
        ((AudioManagerPresenter) aLambdaS1S1201100_6.l2).g = false;
        LinkSecurityManager.LIZIZ(aLambdaS1S1201100_6.s0, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_API);
        if (((AudioManagerPresenter) aLambdaS1S1201100_6.l2).getViewInterface() != null && (viewInterface = ((AudioManagerPresenter) aLambdaS1S1201100_6.l2).getViewInterface()) != null) {
            viewInterface.onSilenceSuccess(aLambdaS1S1201100_6.s0);
        }
        InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - aLambdaS1S1201100_6.j4, aLambdaS1S1201100_6.s0, c12m5.logId);
        String str = aLambdaS1S1201100_6.s0;
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iSilenceResponseBridge != null && (linkedUsers2 = iSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
        } else {
            strLJJLI = null;
        }
        ISilenceResponseBridge iSilenceResponseBridge2 = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge2 != null && (linkerContentMap = iSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLJLLL(str, "", strLJJLI, string);
        ISilenceResponseBridge iSilenceResponseBridge3 = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge3 != null && (linkedUsers = iSilenceResponseBridge3.getLinkedUsers()) != null && (linkUserInfoCenterV2 = ((AudioManagerPresenter) aLambdaS1S1201100_6.l2).i) != null) {
            linkUserInfoCenterV2.A(linkedUsers, ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((ISilenceResponseBridge) c12m5.LIZJ).getVersion(), "silence");
        }
        C0CB2 c0cb2 = (C0CB2) aLambdaS1S1201100_6.l1;
        if (c0cb2 != null) {
            c0cb2.onSuccess();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1201100_6(int i, long j, SelfDisciplineWidget selfDisciplineWidget, String str, Long l, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.j4 = j;
        this.l2 = selfDisciplineWidget;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1201100_6(String str, int i, AudioManagerPresenter audioManagerPresenter, long j, C0CB2 c0cb2, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i3 = i;
        this.l2 = audioManagerPresenter;
        this.j4 = j;
        this.l1 = c0cb2;
    }
}
