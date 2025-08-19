package kotlin.jvm.internal;

import X.C12M5;
import X.C309430Bxq;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS0S2000200_5 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS0S2000200_5 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            X.12M5 r9 = (X.C12M5) r9
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r0 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.String r5 = r8.s1
            r7 = 1
            long r1 = r8.j3
            long r3 = r8.j2
            java.lang.String r6 = r9.logId
            r0.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJIL(r1, r3, r5, r6, r7)
            DATA r0 = r9.LIZJ
            if (r0 == 0) goto L37
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse r0 = (com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse) r0
            java.lang.String r0 = r0.getPrompts()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L37
            DATA r0 = r9.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse r0 = (com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse) r0
            java.lang.String r0 = r0.getPrompts()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L34:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L37:
            java.lang.String r1 = r8.s1
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L34
            java.lang.String r1 = r8.s0
            java.lang.String r0 = "add"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L54
            r0 = 2131865797(0x7f11b0c5, float:1.936559E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L34
        L54:
            r0 = 2131865758(0x7f11b09e, float:1.936551E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S2000200_5.invoke$0(kotlin.jvm.internal.ALambdaS0S2000200_5, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2000200_5 aLambdaS0S2000200_5, Object obj) throws JSONException {
        String prompts;
        String prompts2;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS0S2000200_5.s1;
        long j = aLambdaS0S2000200_5.j3;
        long j2 = aLambdaS0S2000200_5.j2;
        String str2 = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIL(j, j2, str, str2, true);
        IEnlargeGuestInviteResponse iEnlargeGuestInviteResponse = (IEnlargeGuestInviteResponse) c12m5.LIZJ;
        if (iEnlargeGuestInviteResponse != null && (prompts = iEnlargeGuestInviteResponse.getPrompts()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(prompts)) {
            IEnlargeGuestInviteResponse iEnlargeGuestInviteResponse2 = (IEnlargeGuestInviteResponse) c12m5.LIZJ;
            if (iEnlargeGuestInviteResponse2 != null) {
                prompts2 = iEnlargeGuestInviteResponse2.getPrompts();
            } else {
                prompts2 = null;
            }
            ToastUtil.centerToast(prompts2);
        } else if (!Intrinsics.areEqual(aLambdaS0S2000200_5.s1, C309430Bxq.LJJJJZI())) {
            if (TextUtils.equals(aLambdaS0S2000200_5.s0, "add")) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0c5);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11b09e);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS0S2000200_5 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            X.12M5 r9 = (X.C12M5) r9
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r0 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.String r5 = r8.s1
            r7 = 1
            long r1 = r8.j3
            long r3 = r8.j2
            java.lang.String r6 = r9.logId
            r0.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJIL(r1, r3, r5, r6, r7)
            DATA r0 = r9.LIZJ
            if (r0 == 0) goto L37
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse r0 = (com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse) r0
            java.lang.String r0 = r0.getPrompts()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L37
            DATA r0 = r9.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse r0 = (com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse) r0
            java.lang.String r0 = r0.getPrompts()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L34:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L37:
            java.lang.String r1 = r8.s1
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L34
            java.lang.String r1 = r8.s0
            java.lang.String r0 = "add"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L54
            r0 = 2131865797(0x7f11b0c5, float:1.936559E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L34
        L54:
            r0 = 2131865758(0x7f11b09e, float:1.936551E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S2000200_5.invoke$2(kotlin.jvm.internal.ALambdaS0S2000200_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2000200_5(String str, long j, long j2, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.j3 = j;
        this.j2 = j2;
        this.s0 = str2;
    }
}
