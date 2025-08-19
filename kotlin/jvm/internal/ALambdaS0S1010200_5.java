package kotlin.jvm.internal;

import X.C0CB7;
import X.C12M5;
import X.C309430Bxq;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS0S1010200_5 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public String s0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1010200_5 aLambdaS0S1010200_5, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010200_5.s0;
        boolean z = aLambdaS0S1010200_5.z1;
        long j = aLambdaS0S1010200_5.j3;
        long j2 = aLambdaS0S1010200_5.j2;
        String str2 = ((C12M5) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIL(j, j2, str, str2, z);
        C0CB7.LJJIJLIJ(aLambdaS0S1010200_5.s0, null, aLambdaS0S1010200_5.z1);
        if (aLambdaS0S1010200_5.z1) {
            if (Intrinsics.areEqual(aLambdaS0S1010200_5.s0, C309430Bxq.LJJJJZI())) {
                ToastUtil.centerToast(R.string.__res_0x7f11b098);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11b09e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1010200_5 aLambdaS0S1010200_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010200_5.s0;
        boolean z = aLambdaS0S1010200_5.z1;
        long j = aLambdaS0S1010200_5.j3;
        long j2 = aLambdaS0S1010200_5.j2;
        String str2 = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIL(j, j2, str, str2, z);
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            Intrinsics.checkNotNull(data);
            if (!TextUtils.isEmpty(((IEnlargeGuestInviteResponse) data).getPrompts())) {
                DATA data2 = c12m5.LIZJ;
                Intrinsics.checkNotNull(data2);
                ToastUtil.centerToast(((IEnlargeGuestInviteResponse) data2).getPrompts());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1010200_5 aLambdaS0S1010200_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S1010200_5.s0;
        boolean z = aLambdaS0S1010200_5.z1;
        long j = aLambdaS0S1010200_5.j3;
        long j2 = aLambdaS0S1010200_5.j2;
        String str2 = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIL(j, j2, str, str2, z);
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            Intrinsics.checkNotNull(data);
            if (!TextUtils.isEmpty(((IEnlargeGuestInviteResponse) data).getPrompts())) {
                DATA data2 = c12m5.LIZJ;
                Intrinsics.checkNotNull(data2);
                ToastUtil.centerToast(((IEnlargeGuestInviteResponse) data2).getPrompts());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS0S1010200_5 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            r7 = r9
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r0 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.String r1 = r8.s0
            boolean r2 = r8.z1
            long r3 = r8.j3
            long r5 = r8.j2
            r0.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJIJJ(r1, r2, r3, r5, r7)
            boolean r0 = r7 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L3c
            r1 = r7
            com.bytedance.android.live.base.exception.ApiServerException r1 = (com.bytedance.android.live.base.exception.ApiServerException) r1
            java.lang.String r0 = r1.getPrompt()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3c
            java.lang.String r0 = r1.getPrompt()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L2b:
            boolean r0 = r8.z1
            if (r0 == 0) goto L39
            java.lang.String r1 = "设为主咖"
        L31:
            java.lang.String r0 = "ttlive_link_video"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            java.lang.String r1 = "取消主咖失败。 roomId = $roomId, toUid = $toUid "
            goto L31
        L3c:
            boolean r0 = r8.z1
            if (r0 == 0) goto L47
            r0 = 2131865802(0x7f11b0ca, float:1.93656E38)
        L43:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L2b
        L47:
            r0 = 2131865804(0x7f11b0cc, float:1.9365604E38)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S1010200_5.invoke$2(kotlin.jvm.internal.ALambdaS0S1010200_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS0S1010200_5 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            r7 = r9
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r0 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.String r1 = r8.s0
            boolean r2 = r8.z1
            long r3 = r8.j3
            long r5 = r8.j2
            r0.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJIJJ(r1, r2, r3, r5, r7)
            boolean r0 = r7 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L3c
            r1 = r7
            com.bytedance.android.live.base.exception.ApiServerException r1 = (com.bytedance.android.live.base.exception.ApiServerException) r1
            java.lang.String r0 = r1.getPrompt()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3c
            java.lang.String r0 = r1.getPrompt()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L2b:
            boolean r0 = r8.z1
            if (r0 == 0) goto L39
            java.lang.String r1 = "设为主咖"
        L31:
            java.lang.String r0 = "ttlive_link_video"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            java.lang.String r1 = "取消主咖失败。 roomId = $roomId, toUid = $toUid "
            goto L31
        L3c:
            boolean r0 = r8.z1
            if (r0 == 0) goto L47
            r0 = 2131865802(0x7f11b0ca, float:1.93656E38)
        L43:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L2b
        L47:
            r0 = 2131865804(0x7f11b0cc, float:1.9365604E38)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S1010200_5.invoke$4(kotlin.jvm.internal.ALambdaS0S1010200_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1010200_5(String str, boolean z, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
        this.j3 = j;
        this.j2 = j2;
    }
}
