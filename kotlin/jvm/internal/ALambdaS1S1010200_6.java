package kotlin.jvm.internal;

import X.C0CB7;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS1S1010200_6 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1010200_6 aLambdaS1S1010200_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS1S1010200_6.s0;
        if (str == null) {
            str = "";
        }
        boolean z = aLambdaS1S1010200_6.z1;
        long j = aLambdaS1S1010200_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJ(j, str, th, z);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c7);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主咖邀请回复失败。accept=");
        sb.append(aLambdaS1S1010200_6.z1);
        sb.append(",roomId=");
        sb.append(aLambdaS1S1010200_6.j2);
        sb.append(", toUid=");
        sb.append(aLambdaS1S1010200_6.s0);
        ALogger.e("ttlive_link_video", StringBuilderCache.release(sb), th);
        C0CB7.LJJIL(aLambdaS1S1010200_6.s0, th, aLambdaS1S1010200_6.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1010200_6 aLambdaS1S1010200_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS1S1010200_6.s0;
        boolean z = aLambdaS1S1010200_6.z1;
        long j = aLambdaS1S1010200_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJ(j, str, th, z);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c7);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主咖邀请回复失败。accept=");
        sb.append(aLambdaS1S1010200_6.z1);
        sb.append(",roomId=");
        sb.append(aLambdaS1S1010200_6.j2);
        sb.append(", toUid=");
        sb.append(aLambdaS1S1010200_6.s0);
        ALogger.e("ttlive_link_video", StringBuilderCache.release(sb), th);
        C0CB7.LJJIL(aLambdaS1S1010200_6.s0, th, aLambdaS1S1010200_6.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS1S1010200_6 r5, java.lang.Object r6) throws org.json.JSONException {
        /*
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r4 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.String r3 = r5.s0
            boolean r2 = r5.z1
            long r0 = r5.j3
            r4.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJJ(r0, r3, r6, r2)
            boolean r0 = r6 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L56
            r1 = r6
            com.bytedance.android.live.base.exception.ApiServerException r1 = (com.bytedance.android.live.base.exception.ApiServerException) r1
            java.lang.String r0 = r1.getPrompt()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L56
            java.lang.String r0 = r1.getPrompt()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L28:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "主咖邀请回复失败。accept="
            r2.append(r0)
            boolean r0 = r5.z1
            r2.append(r0)
            java.lang.String r0 = "  roomId="
            r2.append(r0)
            long r0 = r5.j2
            r2.append(r0)
            java.lang.String r0 = "  toUid="
            r2.append(r0)
            java.lang.String r0 = r5.s0
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "ttlive_link_video"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1, r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            r0 = 2131865799(0x7f11b0c7, float:1.9365594E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S1010200_6.invoke$2(kotlin.jvm.internal.ALambdaS1S1010200_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS1S1010200_6 r5, java.lang.Object r6) throws org.json.JSONException {
        /*
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r4 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            java.lang.String r3 = r5.s0
            boolean r2 = r5.z1
            long r0 = r5.j3
            r4.getClass()
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LJJ(r0, r3, r6, r2)
            boolean r0 = r6 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L56
            r1 = r6
            com.bytedance.android.live.base.exception.ApiServerException r1 = (com.bytedance.android.live.base.exception.ApiServerException) r1
            java.lang.String r0 = r1.getPrompt()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L56
            java.lang.String r0 = r1.getPrompt()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L28:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "主咖邀请回复失败。accept="
            r2.append(r0)
            boolean r0 = r5.z1
            r2.append(r0)
            java.lang.String r0 = "  roomId="
            r2.append(r0)
            long r0 = r5.j2
            r2.append(r0)
            java.lang.String r0 = "  toUid="
            r2.append(r0)
            java.lang.String r0 = r5.s0
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "ttlive_link_video"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1, r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            r0 = 2131865799(0x7f11b0c7, float:1.9365594E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S1010200_6.invoke$3(kotlin.jvm.internal.ALambdaS1S1010200_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1010200_6(String str, boolean z, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
        this.j3 = j;
        this.j2 = j2;
    }
}
