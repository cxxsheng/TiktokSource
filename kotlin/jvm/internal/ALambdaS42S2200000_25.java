package kotlin.jvm.internal;

import X.C1039703vE;
import X.C1105140ekv;
import X.C1105170eky;
import X.C1105530elY;
import X.C853280XSp;
import X.InterfaceC1106530enA;
import X.InterfaceC1107500eoj;
import android.content.Context;
import android.net.Uri;
import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimation$3$1;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimationOpt$1;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieHambOptExp;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showAnimation$3$1;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showAnimationOpt$1;
import com.ss.android.ugc.campaign.coin.pendant.UnloginStateManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardPushNotification;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS42S2200000_25 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S2200000_25 aLambdaS42S2200000_25) {
        if (HomeTabLottieHambOptExp.LIZ()) {
            MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS42S2200000_25.l3;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mPFBottomTabComponent.getActivity()), null, null, new MPFBottomTabComponent$showAnimationOpt$1(mPFBottomTabComponent, aLambdaS42S2200000_25.s1, aLambdaS42S2200000_25.s0, null, (C853280XSp) aLambdaS42S2200000_25.l2, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(((MPFBottomTabComponent) aLambdaS42S2200000_25.l3).getActivity()), null, null, new MPFBottomTabComponent$showAnimation$3$1((MPFBottomTabComponent) aLambdaS42S2200000_25.l3, aLambdaS42S2200000_25.s1, aLambdaS42S2200000_25.s0, (C853280XSp) aLambdaS42S2200000_25.l2, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S2200000_25 aLambdaS42S2200000_25) {
        if (HomeTabLottieHambOptExp.LIZ()) {
            MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS42S2200000_25.l3;
            String str = aLambdaS42S2200000_25.s1;
            String str2 = aLambdaS42S2200000_25.s0;
            C853280XSp c853280XSp = (C853280XSp) aLambdaS42S2200000_25.l2;
            boolean z = MFTopTabComponent.K;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mFTopTabComponent.getActivity()), null, null, new MFTopTabComponent$showAnimationOpt$1(mFTopTabComponent, str, str2, null, c853280XSp, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(((MFTopTabComponent) aLambdaS42S2200000_25.l3).getActivity()), null, null, new MFTopTabComponent$showAnimation$3$1((MFTopTabComponent) aLambdaS42S2200000_25.l3, aLambdaS42S2200000_25.s1, aLambdaS42S2200000_25.s0, (C853280XSp) aLambdaS42S2200000_25.l2, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S2200000_25 aLambdaS42S2200000_25) throws JSONException {
        int iIntValue;
        List<C1105140ekv> listLIZJ;
        C1105140ekv c1105140ekv;
        Integer numLIZ;
        List<C1105140ekv> listLIZJ2;
        C1105140ekv c1105140ekv2;
        Integer numLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema is ");
        sb.append(aLambdaS42S2200000_25.s0);
        ALog.i("BasePushNotification", StringBuilderCache.release(sb));
        SmartRouter.buildRoute(((RewardPushNotification) aLambdaS42S2200000_25.l3).getContext(), aLambdaS42S2200000_25.s0).open();
        C1105170eky c1105170eky = (C1105170eky) aLambdaS42S2200000_25.l2;
        int iIntValue2 = 0;
        if (c1105170eky != null && (listLIZJ2 = c1105170eky.LIZJ()) != null && (c1105140ekv2 = listLIZJ2.get(0)) != null && (numLIZIZ = c1105140ekv2.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        C1105170eky c1105170eky2 = (C1105170eky) aLambdaS42S2200000_25.l2;
        if (c1105170eky2 != null && (listLIZJ = c1105170eky2.LIZJ()) != null && (c1105140ekv = listLIZJ.get(0)) != null && (numLIZ = c1105140ekv.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        }
        C1105530elY.LIZ(iIntValue, iIntValue2, "main_btn", aLambdaS42S2200000_25.s1, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S2200000_25 aLambdaS42S2200000_25) {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA == null || !interfaceC1106530enA.isLogin()) {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(aLambdaS42S2200000_25.s0) && loaderUtil.isNotNullOrEmpty(aLambdaS42S2200000_25.s1)) {
                ((InterfaceC1107500eoj) aLambdaS42S2200000_25.l2).setProgress(0.0f);
                InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(3)};
                TextView timerMask = ((InterfaceC1107500eoj) aLambdaS42S2200000_25.l2).getTimerMask();
                if (timerMask != null) {
                    timerMask.setFilters(inputFilterArr);
                }
                TextView timerMask2 = ((InterfaceC1107500eoj) aLambdaS42S2200000_25.l2).getTimerMask();
                if (timerMask2 != null) {
                    timerMask2.setEllipsize(TextUtils.TruncateAt.END);
                }
                ((InterfaceC1107500eoj) aLambdaS42S2200000_25.l2).LJIIJ(aLambdaS42S2200000_25.s1);
                ((UnloginStateManager) aLambdaS42S2200000_25.l3).LJII = true;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a A[EDGE_INSN: B:46:0x010a->B:61:? BREAK  A[LOOP:1: B:22:0x00af->B:51:0x0113]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117 A[EDGE_INSN: B:60:0x0117->B:53:0x0117 BREAK  A[LOOP:0: B:19:0x00a5->B:61:?, LOOP_LABEL: LOOP:0: B:19:0x00a5->B:61:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS42S2200000_25 r9) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS42S2200000_25.invoke$2(kotlin.jvm.internal.ALambdaS42S2200000_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2200000_25(Uri uri, Context context, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = uri;
        this.l2 = context;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2200000_25(MPFBottomTabComponent mPFBottomTabComponent, String str, String str2, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l3 = mPFBottomTabComponent;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2200000_25(String str, RewardPushNotification rewardPushNotification, C1105170eky c1105170eky, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = rewardPushNotification;
        this.l2 = c1105170eky;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2200000_25(MFTopTabComponent mFTopTabComponent, String str, String str2, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l3 = mFTopTabComponent;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2200000_25(String str, String str2, InterfaceC1107500eoj interfaceC1107500eoj, UnloginStateManager unloginStateManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = interfaceC1107500eoj;
        this.l3 = unloginStateManager;
    }
}
