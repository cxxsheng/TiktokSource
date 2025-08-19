package kotlin.jvm.internal;

import X.C0AQ0;
import X.C0BB1;
import X.C0BB2;
import X.C0BB4;
import X.C0C7H;
import X.C0CB7;
import X.C0CIJ;
import X.C0CMZ;
import X.C12M5;
import X.C1621630sBy;
import X.C308500BwL;
import X.C309430Bxq;
import X.InterfaceC316810CNg;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfoKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.dynamic.DynamicTeamFightWidget;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.livepkaudience.presenter.LinkPkAudioManagerPresenter;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IUpdateTeamfightTeamResponse;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS14S1101000_6 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S1101000_6 aLambdaS14S1101000_6, Object obj) {
        C0BB2 c0bb2 = (C0BB2) obj;
        String str = aLambdaS14S1101000_6.s0;
        c0bb2.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0bb2.LIZJ = str;
        C0BB1 c0bb1 = (C0BB1) aLambdaS14S1101000_6.l1;
        if (c0bb1.LIZLLL == aLambdaS14S1101000_6.i2) {
            C0BB4 c0bb4 = c0bb1.LIZIZ;
            Intrinsics.checkNotNull(c0bb2);
            c0bb4.lj(c0bb2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S1101000_6 aLambdaS14S1101000_6, Object obj) {
        String strLIZ;
        InterfaceC316810CNg viewInterface;
        C12M5 c12m5 = (C12M5) obj;
        if (UserIdCompat.Companion.compareEqual(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString(), aLambdaS14S1101000_6.s0) && aLambdaS14S1101000_6.i2 == 0) {
            C0CMZ.LJI(C0CMZ.LIZJ);
        }
        LinkSecurityManager.LIZIZ(aLambdaS14S1101000_6.s0, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.PK_WITH_AUDIENCE_SILENCE_API);
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = (LinkPkAudioManagerPresenter) aLambdaS14S1101000_6.l1;
        linkPkAudioManagerPresenter.e = false;
        if (linkPkAudioManagerPresenter.getViewInterface() != null && (viewInterface = ((LinkPkAudioManagerPresenter) aLambdaS14S1101000_6.l1).getViewInterface()) != null) {
            viewInterface.onSilenceSuccess(aLambdaS14S1101000_6.s0);
        }
        String str = aLambdaS14S1101000_6.s0;
        str.toString();
        List<IAnchorLinkUserBridge> linkedUsers = ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
        if (linkedUsers != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        } else {
            strLIZ = null;
        }
        C0CB7.LJLJLLL(str, "", strLIZ, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1101000_6 aLambdaS14S1101000_6, Object obj) throws JSONException {
        C0CIJ c0cij;
        LiveFloatView floatView;
        Long l = (Long) obj;
        LiveFloatWindow liveFloatWindowLLF = ((LinkmicOnlineFloatWindowManager) aLambdaS14S1101000_6.l1).LLF();
        View contentView = null;
        if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
            long j = aLambdaS14S1101000_6.i2;
            Intrinsics.checkNotNull(l);
            int iLongValue = (int) (j - l.longValue());
            String hint = aLambdaS14S1101000_6.s0;
            Intrinsics.checkNotNullParameter(hint, "hint");
            if (iLongValue == 5) {
                TextView textView = c0cij.f1441m;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ViewGroup viewGroup = c0cij.i;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            }
            TextView textView2 = c0cij.j;
            if (textView2 != null) {
                textView2.setText(hint);
            }
            TextView textView3 = c0cij.k;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b29, Integer.valueOf(iLongValue)));
            }
        }
        if (((int) l.longValue()) == aLambdaS14S1101000_6.i2) {
            IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicOnlineFloatWindowManager) aLambdaS14S1101000_6.l1, 0L, null, false, 2, null);
            ((LinkmicOnlineFloatWindowManager) aLambdaS14S1101000_6.l1).LJLJL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1101000_6 aLambdaS14S1101000_6, Object obj) {
        String str;
        ILinkMicTeamFightInfo linkMicTeamFightInfo;
        Object obj2;
        C12M5 c12m5 = (C12M5) obj;
        C308500BwL c308500BwL = C308500BwL.LIZ;
        if (((DynamicTeamFightWidget) aLambdaS14S1101000_6.l1).isAnchor()) {
            str = "anchor";
        } else if (C0C7H.LJIIJ().LJIIL()) {
            str = "guest";
        } else {
            str = "user";
        }
        IUpdateTeamfightTeamResponse iUpdateTeamfightTeamResponse = (IUpdateTeamfightTeamResponse) c12m5.LIZJ;
        if (iUpdateTeamfightTeamResponse != null) {
            linkMicTeamFightInfo = iUpdateTeamfightTeamResponse.getLinkMicTeamFightInfo();
        } else {
            linkMicTeamFightInfo = null;
        }
        int i = aLambdaS14S1101000_6.i2;
        String str2 = aLambdaS14S1101000_6.s0;
        if (linkMicTeamFightInfo != null) {
            HashMap map = new HashMap();
            int iLJJJI = C309430Bxq.LJJJI() - 1;
            if (iLJJJI < 0) {
                iLJJJI = ILinkMicTeamFightInfoKt.fightPlayers(linkMicTeamFightInfo).size();
            }
            map.put("guest_cnt", String.valueOf(iLJJJI));
            map.put("setting_time", String.valueOf(linkMicTeamFightInfo.getDuration()));
            if (str2 != null) {
                map.put("to_guest_id", str2);
            }
            String str3 = "blue";
            if (i == 1) {
                obj2 = "blue";
            } else {
                obj2 = "red";
            }
            map.put("to_guest_side", obj2);
            if (i == 1) {
                str3 = "red";
            }
            map.put("to_guest_newside", str3);
            map.put("user_type", str);
            C308500BwL.LJIIJ(map);
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
            C308500BwL.LJIIIZ(c308500BwL, map, linkMicTeamFightInfo, false, 4);
            MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_microset_click", map, IRoom.class);
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b0df));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1101000_6(LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = linkmicOnlineFloatWindowManager;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1101000_6(String str, C0BB1 c0bb1, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = c0bb1;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1101000_6(DynamicTeamFightWidget dynamicTeamFightWidget, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = dynamicTeamFightWidget;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1101000_6(String str, int i, LinkPkAudioManagerPresenter linkPkAudioManagerPresenter, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = linkPkAudioManagerPresenter;
    }
}
