package kotlin.jvm.internal;

import X.C0UIY;
import X.C0V2G;
import X.C0V2H;
import X.C0VHP;
import X.C0VHQ;
import X.C109X;
import X.C1138570fcq;
import X.C795340V1t;
import X.C811760Vm7;
import android.app.Activity;
import android.content.res.Configuration;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.MaybeEmitter;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS111S0201000_19 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS111S0201000_19 aLambdaS111S0201000_19) {
        ((IAccountService.ILoginOrLogoutListener) aLambdaS111S0201000_19.l0).onAccountResult(1, true, aLambdaS111S0201000_19.i2, (User) aLambdaS111S0201000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS111S0201000_19 aLambdaS111S0201000_19) {
        ((IAccountService.ILoginOrLogoutListener) aLambdaS111S0201000_19.l0).onAccountResult(1, true, aLambdaS111S0201000_19.i2, (User) aLambdaS111S0201000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS111S0201000_19 aLambdaS111S0201000_19) {
        LayoutParamsExtKt.setLayoutMarginEnd((View) aLambdaS111S0201000_19.l1, aLambdaS111S0201000_19.i2);
        ((Function0) aLambdaS111S0201000_19.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S0201000_19 aLambdaS111S0201000_19) throws JSONException {
        String str;
        MaybeEmitter maybeEmitter = (MaybeEmitter) aLambdaS111S0201000_19.l0;
        int i = aLambdaS111S0201000_19.i2;
        C0V2H c0v2h = (C0V2H) aLambdaS111S0201000_19.l1;
        if (c0v2h != null) {
            str = c0v2h.errorMsg;
        } else {
            str = null;
        }
        Scene scene = Scene.LOGIN;
        Step step = Step.QR_CODE_LOGIN;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("check_qr_status", true);
        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, (C0V2H) aLambdaS111S0201000_19.l1));
        ((MaybeEmitter) aLambdaS111S0201000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S0201000_19 aLambdaS111S0201000_19) {
        String str;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        MaybeEmitter maybeEmitter = (MaybeEmitter) aLambdaS111S0201000_19.l0;
        int i = aLambdaS111S0201000_19.i2;
        C795340V1t c795340V1t = (C795340V1t) aLambdaS111S0201000_19.l1;
        if (c795340V1t == null || (str = c795340V1t.errorMsg) == null) {
            str = "";
        }
        Scene scene = Scene.LOGIN;
        Step step = Step.ONE_KEY_SIM_SERIAL_LOGIN;
        if (c795340V1t != null && (jSONObject2 = c795340V1t.result) != null) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
        } else {
            jSONObject = null;
        }
        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, (C795340V1t) aLambdaS111S0201000_19.l1));
        ((MaybeEmitter) aLambdaS111S0201000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S0201000_19 aLambdaS111S0201000_19) throws JSONException {
        String str;
        C0VHP c0vhp = C0VHQ.LIZ;
        int i = aLambdaS111S0201000_19.i2;
        C0V2G c0v2g = (C0V2G) aLambdaS111S0201000_19.l1;
        String str2 = null;
        if (c0v2g != null) {
            str = c0v2g.errorMsg;
        } else {
            str = null;
        }
        c0vhp.LJI(1, i, str);
        MaybeEmitter maybeEmitter = (MaybeEmitter) aLambdaS111S0201000_19.l0;
        int i2 = aLambdaS111S0201000_19.i2;
        C0V2G c0v2g2 = (C0V2G) aLambdaS111S0201000_19.l1;
        if (c0v2g2 != null) {
            str2 = c0v2g2.errorMsg;
        }
        Scene scene = Scene.LOGIN;
        Step step = Step.QR_CODE_LOGIN;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("get_qr_code", true);
        maybeEmitter.onError(new NetworkException(i2, str2, scene, step, jSONObject, (C0V2G) aLambdaS111S0201000_19.l1));
        ((MaybeEmitter) aLambdaS111S0201000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS111S0201000_19 aLambdaS111S0201000_19) {
        try {
            int i = ((Configuration) aLambdaS111S0201000_19.l1).orientation;
            int i2 = aLambdaS111S0201000_19.i2;
            if (i != i2 && i2 == 3) {
                if (!ArraysKt___ArraysKt.contains(C811760Vm7.LIZ, ((Activity) aLambdaS111S0201000_19.l0).getClass().getName())) {
                    C109X.LIZ("PadCommonServiceImpl", "onConfigurationChanged：setOrientationForBehind Phone Mode currentOrientation = " + aLambdaS111S0201000_19.i2 + ",set portrait");
                    Activity activity = (Activity) aLambdaS111S0201000_19.l0;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 1);
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.PadCommonServiceImpl$setOrientationForBehind$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("PadCommonServiceImpl", "cannot set Orientation : " + e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS111S0201000_19 r9) {
        /*
            java.lang.Object r0 = r9.l0
            java.util.List r0 = (java.util.List) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r7 = r0.iterator()
        L10:
            boolean r0 = r7.hasNext()
            java.lang.String r8 = "getListenerTag(...)"
            if (r0 == 0) goto L51
            java.lang.Object r6 = r7.next()
            r5 = r6
            com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener r5 = (com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener) r5
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r5.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r3 = com.ss.android.ugc.aweme.account.model.AccountListenerWorkType.DURING_LOGIN_MAIN_THREAD
            if (r0 != r3) goto L3e
            java.lang.String r2 = r5.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r8)
            com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r1 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.LOGIN
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r5.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZIZ(r2, r1, r0)
            if (r0 != 0) goto L4d
        L3e:
            java.lang.String r1 = r5.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.LOGIN
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZ(r1, r0, r3)
            if (r0 == 0) goto L10
        L4d:
            r4.add(r6)
            goto L10
        L51:
            int r7 = r9.i2
            java.lang.Object r6 = r9.l1
            com.ss.android.ugc.aweme.profile.model.User r6 = (com.ss.android.ugc.aweme.profile.model.User) r6
            java.util.Iterator r5 = r4.iterator()
        L5b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener r4 = (com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener) r4
            com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings r0 = com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings.LIZ
            java.lang.String r3 = r4.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r8)
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r4.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            java.lang.String r2 = r0.toString()
            kotlin.jvm.internal.ALambdaS111S0201000_19 r1 = new kotlin.jvm.internal.ALambdaS111S0201000_19
            r0 = 4
            r1.<init>(r4, r7, r6, r0)
            java.lang.String r0 = "module_store_login_listener"
            com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings.LIZIZ(r0, r3, r2, r1)
            goto L5b
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS111S0201000_19.invoke$5(kotlin.jvm.internal.ALambdaS111S0201000_19):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS111S0201000_19 aLambdaS111S0201000_19) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS111S0201000_19.l1).c, R.id._2vm_res_0x7f0abb73);
        TextView textView2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            textView = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS111S0201000_19.l1).c, R.id._2vn_res_0x7f0abb74);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) {
            textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        int i = C0UIY.LIZ[((VideoPendantCircleStyle) aLambdaS111S0201000_19.l0).ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('+');
                    sb.append(aLambdaS111S0201000_19.i2);
                    textView.setText(StringBuilderCache.release(sb));
                }
                ((EnhanceViewBlock) aLambdaS111S0201000_19.l1).LJJIJL(textView, new C1138570fcq(0.3f, 1.3f, 0.3f, 1.0f), 167L, 383L, 300L, 100L, null);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('+');
                sb2.append(aLambdaS111S0201000_19.i2);
                textView2.setText(StringBuilderCache.release(sb2));
            }
            ((EnhanceViewBlock) aLambdaS111S0201000_19.l1).LJJIJL(textView2, new C1138570fcq(0.26f, 2.0f, 0.48f, 1.0f), 333L, 1167L, 1333L, 200L, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0201000_19(MaybeEmitter maybeEmitter, MaybeEmitter<C795340V1t> maybeEmitter2, int i, C795340V1t c795340V1t) {
        super(0);
        this.$t = c795340V1t;
        this.l0 = maybeEmitter;
        this.i2 = maybeEmitter2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0201000_19(Configuration configuration, int i, Activity activity, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = configuration;
        this.i2 = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0201000_19(MaybeEmitter maybeEmitter, MaybeEmitter<C0V2H> maybeEmitter2, int i, C0V2H c0v2h) {
        super(0);
        this.$t = c0v2h;
        this.l0 = maybeEmitter;
        this.i2 = maybeEmitter2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0201000_19(List list, List<IAccountService.ILoginOrLogoutListener> list2, int i, User user) {
        super(0);
        this.$t = user;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0201000_19(IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener, int i, User user, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iLoginOrLogoutListener;
        this.i2 = i;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0201000_19(View view, View view2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = view;
        this.i2 = view2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0201000_19(EnhanceViewBlock enhanceViewBlock, VideoPendantCircleStyle videoPendantCircleStyle, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = enhanceViewBlock;
        this.l0 = videoPendantCircleStyle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0201000_19(int i, int i2, C0V2G c0v2g, MaybeEmitter<C0V2G> maybeEmitter) {
        super(0);
        this.$t = maybeEmitter;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = c0v2g;
    }
}
