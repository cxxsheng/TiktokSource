package kotlin.jvm.internal;

import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarWidget;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.component.DouyinPrivacyDialogUIComponent;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class ALambdaS120S0110000_6 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S0110000_6 aLambdaS120S0110000_6) {
        DouyinPrivacyDialogUIComponent.LIZIZ().LIZ().LJI((PrivacyPolicyDialogNew) aLambdaS120S0110000_6.l0, aLambdaS120S0110000_6.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|2|(2:26|(1:31))|6|(1:25)(1:10)|11|(2:13|(1:15)(1:24))|16|(1:18)(12:21|(1:23)|20|49|32|(1:34)|35|(1:37)|40|(1:46)|47|48)|19|20|49|32|(0)|35|(0)|40|(2:42|46)|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e5, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.b.a.l.liv1.dig6.dig20", "readig3av", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.e("KtvDigitAvatar", "从sp中读取avatar数据出错. avatarData=".concat(r8), r9);
        r7 = new java.util.LinkedHashMap();
        r7.put(com.tt.miniapp.audio.background.BgAudioManagerClient.API_CALLBACK_EXCEPTION, r9.toString());
        r7.put("avatar_data", r8);
        X.C0CB7.LJLJJL("avatar_deserialize_from_sp_exception", r7);
        com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        r10 = new org.json.JSONObject();
        r10.put(com.tt.miniapp.audio.background.BgAudioManagerClient.API_CALLBACK_EXCEPTION, r9.toString());
        r10.put("avatar_data", r8);
        X.C0CKT.LJIJJ(com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData.AvatarDeserializeFromSpExceptionMonitorData, r10, 0, null, false, 28);
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1 A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #0 {all -> 0x00e5, blocks: (B:32:0x00b4, B:35:0x00d2, B:37:0x00e1), top: B:49:0x00b4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS120S0110000_6 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS120S0110000_6.invoke$0(kotlin.jvm.internal.ALambdaS120S0110000_6):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0110000_6(boolean z, VideoDigitAvatarWidget videoDigitAvatarWidget, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = videoDigitAvatarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0110000_6(boolean z, PrivacyPolicyDialogNew privacyPolicyDialogNew, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = privacyPolicyDialogNew;
    }
}
