package kotlin.jvm.internal;

import X.C1430590nDq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C313200C9j;
import X.InterfaceC313180C9h;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.livepkaudience.dialog.PkWithAudienceFeedbackDialog;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS31S2100000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S2100000_6 aLambdaS31S2100000_6, Object obj) {
        C1430590nDq.LJIIJJI((C1430590nDq) aLambdaS31S2100000_6.l2, null, "PermissionDeny", null, "user refused to grant permission", 4);
        C1430590nDq c1430590nDq = (C1430590nDq) aLambdaS31S2100000_6.l2;
        String str = aLambdaS31S2100000_6.s0;
        String str2 = aLambdaS31S2100000_6.s1;
        c1430590nDq.getClass();
        C1430590nDq.LJIIJ(3, str, str2, "fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S2100000_6 aLambdaS31S2100000_6, Object obj) {
        ((TalkRoomFeedbackDialog) aLambdaS31S2100000_6.l2).logSubmitFeedbackSuccess(aLambdaS31S2100000_6.s0, aLambdaS31S2100000_6.s1);
        ((TalkRoomFeedbackDialog) aLambdaS31S2100000_6.l2).onFeedbackClose("finish");
        TalkRoomFeedbackDialog talkRoomFeedbackDialog = (TalkRoomFeedbackDialog) aLambdaS31S2100000_6.l2;
        boolean z = talkRoomFeedbackDialog.isOnlyFeedbackMode;
        int i = R.string.__res_0x7f11b0ba;
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ba);
        } else {
            if (!talkRoomFeedbackDialog.isAnchor) {
                i = R.string.__res_0x7f11b0b9;
            }
            ToastUtil.centerToast(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S2100000_6 aLambdaS31S2100000_6, Object obj) {
        ((PkWithAudienceFeedbackDialog) aLambdaS31S2100000_6.l2).logSubmitFeedbackSuccess(aLambdaS31S2100000_6.s0, aLambdaS31S2100000_6.s1);
        PkWithAudienceFeedbackDialog pkWithAudienceFeedbackDialog = (PkWithAudienceFeedbackDialog) aLambdaS31S2100000_6.l2;
        boolean z = pkWithAudienceFeedbackDialog.isFeedBackMode;
        int i = R.string.__res_0x7f11b0ba;
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ba);
        } else {
            if (!pkWithAudienceFeedbackDialog.isAnchor) {
                i = R.string.__res_0x7f11b0b9;
            }
            ToastUtil.centerToast(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS31S2100000_6 aLambdaS31S2100000_6, Object obj) {
        ECMallFeedComponent eCMallFeedComponent = (ECMallFeedComponent) aLambdaS31S2100000_6.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async save ");
        sb.append(aLambdaS31S2100000_6.s0);
        sb.append(" response success, cacheKey = ");
        sb.append(aLambdaS31S2100000_6.s1);
        StringBuilderCache.release(sb);
        eCMallFeedComponent.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS31S2100000_6 aLambdaS31S2100000_6, Object obj) {
        if (!(((Throwable) obj) instanceof NullPointerException)) {
            ECMallFeedComponent eCMallFeedComponent = (ECMallFeedComponent) aLambdaS31S2100000_6.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("async save ");
            sb.append(aLambdaS31S2100000_6.s0);
            sb.append(" response failed, cacheKey = ");
            sb.append(aLambdaS31S2100000_6.s1);
            StringBuilderCache.release(sb);
            eCMallFeedComponent.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S2100000_6 aLambdaS31S2100000_6, Object obj) {
        ALogger.w("KtvDigitAvatar", " auto timer reply set show_mode to audio");
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null) {
            c311320C2dLIZ.ll1(VideoShowMode.AUDIO);
        }
        InterfaceC313180C9h interfaceC313180C9hGh = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS31S2100000_6.l2).Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            long id = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS31S2100000_6.l2).getMRoom().getId();
            String str = aLambdaS31S2100000_6.s0;
            if (str == null) {
                str = "";
            }
            interfaceC313180C9hGh.LJIIIZ(new C313200C9j(ReplyType.Agree.ordinal(), 2, str, id, aLambdaS31S2100000_6.s1, 32));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2100000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVideoTalkRoomGuestWidget;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2100000_6(TalkRoomFeedbackDialog talkRoomFeedbackDialog, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = talkRoomFeedbackDialog;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2100000_6(ECMallFeedComponent eCMallFeedComponent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = eCMallFeedComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2100000_6(PkWithAudienceFeedbackDialog pkWithAudienceFeedbackDialog, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = pkWithAudienceFeedbackDialog;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2100000_6(C1430590nDq c1430590nDq, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1430590nDq;
        this.s0 = str;
        this.s1 = str2;
    }
}
