package kotlin.jvm.internal;

import X.AbstractC801020VNp;
import X.C0VMD;
import X.C778190UXu;
import X.C801000VNn;
import X.C801010VNo;
import X.C801030VNq;
import X.InterfaceC787010UnI;
import X.InterfaceC801120VNz;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyManager;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ALambdaS10S2300000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S2300000_19 aLambdaS10S2300000_19, Object obj) {
        AwemeTwiceVerifyManager.AnonymousClass1 anonymousClass1 = (AwemeTwiceVerifyManager.AnonymousClass1) aLambdaS10S2300000_19.l4;
        InterfaceC801120VNz interfaceC801120VNz = (InterfaceC801120VNz) aLambdaS10S2300000_19.l2;
        AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1 awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1 = new AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1(aLambdaS10S2300000_19.s1, aLambdaS10S2300000_19.s0, (Activity) aLambdaS10S2300000_19.l3, anonymousClass1, interfaceC801120VNz);
        HashMap<String, String> map = new HashMap<>();
        map.put("mode", aLambdaS10S2300000_19.s0);
        map.put(Scene.SCENE_SERVICE, aLambdaS10S2300000_19.s1);
        CertService.Companion.get().LJ((Activity) aLambdaS10S2300000_19.l3, "", "", map, true, awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S2300000_19 aLambdaS10S2300000_19, Object obj) {
        InterfaceC801120VNz interfaceC801120VNz;
        int iIntValue;
        AbstractC801020VNp abstractC801020VNp = (AbstractC801020VNp) obj;
        if (abstractC801020VNp instanceof C801030VNq) {
            AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1 awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1 = (AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1) aLambdaS10S2300000_19.l4;
            String str = aLambdaS10S2300000_19.s0;
            String str2 = aLambdaS10S2300000_19.s1;
            InterfaceC801120VNz interfaceC801120VNz2 = (InterfaceC801120VNz) aLambdaS10S2300000_19.l2;
            Activity activity = (Activity) aLambdaS10S2300000_19.l3;
            if (TextUtils.equals(awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1.e, "2")) {
                if (interfaceC801120VNz2 != null) {
                    interfaceC801120VNz2.LIZ();
                }
            } else {
                C0VMD c0vmd = new C0VMD(0);
                String str3 = awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1.e;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c0vmd.LIZLLL = str3;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c0vmd.LIZJ = str;
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c0vmd.LIZIZ = str2;
                AccountProxyService.get().twoStepVerificationService().getClass();
                C801000VNn.LIZIZ(null, c0vmd).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(interfaceC801120VNz2, activity, 14), 40), new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(activity, interfaceC801120VNz2, 15), 40));
            }
        } else if ((abstractC801020VNp instanceof C801010VNo) && (interfaceC801120VNz = (InterfaceC801120VNz) aLambdaS10S2300000_19.l2) != null) {
            C801010VNo c801010VNo = (C801010VNo) abstractC801020VNp;
            Integer num = c801010VNo.LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code:");
            sb.append(c801010VNo.LIZ);
            sb.append(",msg:");
            sb.append(c801010VNo.LIZIZ);
            interfaceC801120VNz.onFailed(iIntValue, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S2300000_19 aLambdaS10S2300000_19, Object obj) {
        Iterator<C778190UXu> it;
        C778190UXu next;
        CheckUserLiveStatusResponse checkUserLiveStatusResponse = (CheckUserLiveStatusResponse) obj;
        List<C778190UXu> data = null;
        if (checkUserLiveStatusResponse != null) {
            data = checkUserLiveStatusResponse.getData();
        }
        String str = "";
        if (data == null) {
            Function1 function1 = (Function1) aLambdaS10S2300000_19.l4;
            String str2 = aLambdaS10S2300000_19.s1;
            if (function1 != null) {
                if (str2 != null) {
                    str = str2;
                }
                function1.invoke(str);
            }
        } else {
            try {
                it = checkUserLiveStatusResponse.getData().iterator();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ut.TopLiveTextHelper$asyncQueryLiveStatus$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (it.hasNext() && (next = it.next()) != null) {
                long jLIZ = next.LIZ();
                InterfaceC787010UnI interfaceC787010UnI = (InterfaceC787010UnI) aLambdaS10S2300000_19.l2;
                Intrinsics.checkNotNull(aLambdaS10S2300000_19.s0);
                if (jLIZ == interfaceC787010UnI.LJ((Aweme) aLambdaS10S2300000_19.l3, r1) && next != null && !CollectionUtils.isEmpty(next.LIZIZ())) {
                    Function1 function12 = (Function1) aLambdaS10S2300000_19.l4;
                    if (function12 != null) {
                        function12.invoke("扭转手机前往至直播间");
                    }
                }
            }
            Function1 function13 = (Function1) aLambdaS10S2300000_19.l4;
            String str3 = aLambdaS10S2300000_19.s1;
            if (function13 != null) {
                if (str3 != null) {
                    str = str3;
                }
                function13.invoke(str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S2300000_19(String str, String str2, Activity activity, AwemeTwiceVerifyManager.AnonymousClass1 anonymousClass1, InterfaceC801120VNz interfaceC801120VNz, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = activity;
        this.l4 = anonymousClass1;
        this.l2 = interfaceC801120VNz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S2300000_19(AwemeTwiceVerifyManager$1$startCheck$2$innerCallback$1 awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1, String str, String str2, InterfaceC801120VNz interfaceC801120VNz, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l4 = awemeTwiceVerifyManager$1$startCheck$2$innerCallback$1;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = interfaceC801120VNz;
        this.l3 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S2300000_19(Function1 function1, Function1<? super String, Unit> function12, String str, InterfaceC787010UnI interfaceC787010UnI, String str2, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l4 = function1;
        this.s1 = function12;
        this.l2 = str;
        this.s0 = interfaceC787010UnI;
        this.l3 = str2;
    }
}
