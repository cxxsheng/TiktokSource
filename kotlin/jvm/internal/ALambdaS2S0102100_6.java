package kotlin.jvm.internal;

import X.C0CN9;
import X.C0CNS;
import X.C12M5;
import android.content.Context;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.EditLinkmicPositionDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS2S0102100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0102100_6 aLambdaS2S0102100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS2S0102100_6.i2;
        int i = aLambdaS2S0102100_6.i1;
        long j2 = aLambdaS2S0102100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJZ(i, j, j2, th);
        ExceptionUtils.handleException(((EditLinkmicPositionDialog) aLambdaS2S0102100_6.l0).getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0102100_6 aLambdaS2S0102100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS2S0102100_6.i2;
        int i = aLambdaS2S0102100_6.i1;
        long j2 = aLambdaS2S0102100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJZ(i, j, j2, th);
        ExceptionUtils.handleException((Context) aLambdaS2S0102100_6.l0, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0102100_6 aLambdaS2S0102100_6, Object obj) throws JSONException {
        ((EditLinkmicPositionDialog) aLambdaS2S0102100_6.l0).setMLockStatus(aLambdaS2S0102100_6.i1);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS2S0102100_6.i2;
        int i = aLambdaS2S0102100_6.i1;
        long j2 = aLambdaS2S0102100_6.j3;
        String str = ((C12M5) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJL(i, j, j2, str);
        ((EditLinkmicPositionDialog) aLambdaS2S0102100_6.l0).dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0102100_6 aLambdaS2S0102100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS2S0102100_6.i2;
        int i2 = aLambdaS2S0102100_6.i1;
        long j = aLambdaS2S0102100_6.j3;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJ(i, 2, i2, j, c12m5);
        C0CNS viewInterface = ((C0CN9) aLambdaS2S0102100_6.l0).getViewInterface();
        if (viewInterface != null) {
            DATA data = c12m5.LIZJ;
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse");
            viewInterface.onGetInteractEmojiListSuccess((TalkRoomEmojiListResponse) data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0102100_6 aLambdaS2S0102100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS2S0102100_6.i2;
        int i2 = aLambdaS2S0102100_6.i1;
        long j = aLambdaS2S0102100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIII(i, 2, i2, j, th);
        C0CNS viewInterface = ((C0CN9) aLambdaS2S0102100_6.l0).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onGetInteractEmojiListFailed(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0102100_6(int i, int i2, long j, Context context, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.j3 = j;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0102100_6(int i, int i2, long j, C0CN9 c0cn9, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.j3 = j;
        this.l0 = c0cn9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0102100_6(int i, int i2, long j, EditLinkmicPositionDialog editLinkmicPositionDialog, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.j3 = j;
        this.l0 = editLinkmicPositionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0102100_6(EditLinkmicPositionDialog editLinkmicPositionDialog, int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = editLinkmicPositionDialog;
        this.i1 = i;
        this.i2 = i2;
        this.j3 = j;
    }
}
