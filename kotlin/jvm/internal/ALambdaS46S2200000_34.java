package kotlin.jvm.internal;

import X.C1736990vC2;
import X.C1747290vSe;
import X.C1747320vSh;
import X.C1754270vdu;
import X.C559630LqQ;
import Y.ACallableS4S2200000_34;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.internal.INotificationService;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS46S2200000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S2200000_34 aLambdaS46S2200000_34) {
        C1736990vC2 c1736990vC2 = (C1736990vC2) aLambdaS46S2200000_34.l3;
        List list = (List) aLambdaS46S2200000_34.l2;
        String str = aLambdaS46S2200000_34.s0;
        String str2 = aLambdaS46S2200000_34.s1;
        c1736990vC2.getClass();
        ImTask.callInBackground("CommonResourceLoader_loadRemoteResourcesInner", new ACallableS4S2200000_34(list, str2, str, c1736990vC2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S2200000_34 aLambdaS46S2200000_34) throws Exception {
        Fragment fragment;
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJ();
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.pus.TextPushGuideViewHolderV2$bindCommon$1$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, true, 4);
            if (ImPushGuideUnificationExp.LIZIZ().getNotice_use_psort()) {
                INotificationService iNotificationServiceLJII = C1754270vdu.LJII();
                Context context = ((C1747290vSe) aLambdaS46S2200000_34.l3).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1747290vSe c1747290vSe = (C1747290vSe) aLambdaS46S2200000_34.l3;
                C1747320vSh c1747320vSh = c1747290vSe.R4;
                if (c1747320vSh != null) {
                    fragment = c1747320vSh.e;
                } else {
                    fragment = null;
                }
                iNotificationServiceLJII.LIZLLL(context, fragment, c1747290vSe.S4, aLambdaS46S2200000_34.s0, c1747290vSe.T4);
            } else {
                PushService.createIPushApibyMonsterPlugin(false).openSystemNotificationSettings("text_push_guide", new IPushPermissionRequestCallback() { // from class: X.0JjW
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                    public final void onPermissionDenied() {
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                    public final void onPermissionGranted() {
                        PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
                    }
                });
            }
        }
        if (aLambdaS46S2200000_34.s1 != null) {
            PushService.createIPushApibyMonsterPlugin(false).tryOpenNotificationPermission(aLambdaS46S2200000_34.s1, "banner", "default", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", PermissionScene.SCENE_FIRST_SEND_MESSAGE.getScene()), TuplesKt.to("group_id", ((TextPushGuideContent) aLambdaS46S2200000_34.l2).getGroupId()), TuplesKt.to("rule_id", ((TextPushGuideContent) aLambdaS46S2200000_34.l2).getRuleId())), new IPushPermissionRequestCallback() { // from class: X.0JjV
                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionDenied() {
                }

                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionGranted() {
                    PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
                }
            });
            return Unit.INSTANCE;
        }
        throw new Exception("pushGuideParamsStr is null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S2200000_34(C1736990vC2 c1736990vC2, C1736990vC2 c1736990vC22, List<CommonResources> list, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l3 = c1736990vC2;
        this.l2 = c1736990vC22;
        this.s0 = list;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S2200000_34(String str, TextPushGuideContent textPushGuideContent, C1747290vSe c1747290vSe, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.l2 = textPushGuideContent;
        this.l3 = c1747290vSe;
        this.s0 = str2;
    }
}
