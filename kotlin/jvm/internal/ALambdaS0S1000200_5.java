package kotlin.jvm.internal;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS0S1000200_5 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1000200_5 aLambdaS0S1000200_5, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1000200_5.s0;
        long j = aLambdaS0S1000200_5.j2;
        long j2 = aLambdaS0S1000200_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJJ(str, true, j, j2, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ca);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1000200_5 aLambdaS0S1000200_5, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1000200_5.s0;
        long j = aLambdaS0S1000200_5.j2;
        long j2 = aLambdaS0S1000200_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJJ(str, true, j, j2, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ca);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1000200_5 aLambdaS0S1000200_5, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1000200_5.s0;
        long j = aLambdaS0S1000200_5.j2;
        long j2 = aLambdaS0S1000200_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJJ(str, true, j, j2, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ca);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1000200_5 aLambdaS0S1000200_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("msg_id", String.valueOf(aLambdaS0S1000200_5.j2));
        sendEvent.put("msg_show_type", aLambdaS0S1000200_5.s0);
        sendEvent.put("duration", String.valueOf(aLambdaS0S1000200_5.j1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1000200_5(String str, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.j1 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1000200_5(long j, String str, long j2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.j1 = j2;
    }
}
