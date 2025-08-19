package kotlin.jvm.internal;

import X.AbstractC813420Von;
import X.C0V1C;
import X.C0VCP;
import X.C0VQK;
import X.C0VVH;
import X.C794710Uzi;
import X.C795340V1t;
import X.C801500VPl;
import X.C802650VTw;
import X.C805850Vca;
import X.C807040VeV;
import X.C807250Veq;
import X.C812800Vnn;
import X.C812910Vny;
import X.C813270VoY;
import X.C813280VoZ;
import X.C813300Vob;
import X.C813660VpB;
import X.C814700Vqr;
import X.InterfaceC792930Uwq;
import X.InterfaceC792940Uwr;
import X.InterfaceC812560VnP;
import X.InterfaceC812920Vnz;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.sdk.bdticketguard.AttestationLocalException;
import com.bytedance.android.sdk.bdticketguard.AttestationRemoteException;
import com.bytedance.android.sdk.bdticketguard.AttestationResult;
import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnv2;
import com.ss.android.ugc.aweme.account.business.ui.KeyBoardAnimation;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.MaybeEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS138S0400000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS138S0400000_19 aLambdaS138S0400000_19) {
        C794710Uzi c794710Uzi;
        MaybeEmitter maybeEmitter = (MaybeEmitter) aLambdaS138S0400000_19.l0;
        int i = ((Ref.IntRef) aLambdaS138S0400000_19.l1).element;
        C0V1C c0v1c = (C0V1C) aLambdaS138S0400000_19.l3;
        String str = c0v1c.LIZLLL;
        Scene scene = Scene.LOGIN;
        Step step = Step.ONE_KEY_VALIDATE_LOGIN;
        JSONObject jSONObject = (JSONObject) aLambdaS138S0400000_19.l2;
        BaseApiResponse baseApiResponse = null;
        if ((c0v1c instanceof C794710Uzi) && (c794710Uzi = (C794710Uzi) c0v1c) != null) {
            baseApiResponse = c794710Uzi.LJIIIZ;
        }
        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, baseApiResponse));
        ((MaybeEmitter) aLambdaS138S0400000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS138S0400000_19 aLambdaS138S0400000_19) throws JSONException {
        Activity activity = (Activity) aLambdaS138S0400000_19.l0;
        C801500VPl c801500VPl = (C801500VPl) aLambdaS138S0400000_19.l3;
        Bundle bundle = (Bundle) aLambdaS138S0400000_19.l1;
        C0VQK c0vqk = (C0VQK) ((Ref.ObjectRef) aLambdaS138S0400000_19.l2).element;
        if (TTTokenManager.LIZ) {
            AccountSwitcher.LJIIIIZZ(activity, c801500VPl, bundle, c0vqk);
        } else {
            PushSwitchAccountManager.LIZJ("TTTokenManager not init", null, null);
            AccountProxyService.get().addTokenInitListener(new C802650VTw(activity, c801500VPl, bundle, c0vqk));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS138S0400000_19 aLambdaS138S0400000_19) {
        AccountLog.LIZJ("TrustedEnv2", "Fetched timed out after 1 second");
        ((Function1) aLambdaS138S0400000_19.l2).invoke((BaseAccountFlowFragment) aLambdaS138S0400000_19.l0);
        AccountIntegratedMobUtils.LJI(0, false, true, false);
        AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "end", TrustedEnv2.LIZIZ, ((List) aLambdaS138S0400000_19.l3).size(), Integer.valueOf(((List) aLambdaS138S0400000_19.l1).size()), 0, false, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS138S0400000_19 aLambdaS138S0400000_19) {
        ((View) aLambdaS138S0400000_19.l0).setVisibility(8);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) aLambdaS138S0400000_19.l2)).topMargin = UnitUtils.dp2px(62.0d);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aLambdaS138S0400000_19.l2;
        layoutParams.topToBottom = -1;
        layoutParams.topToTop = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aLambdaS138S0400000_19.l1, layoutParams);
        KeyBoardAnimation keyBoardAnimation = (KeyBoardAnimation) aLambdaS138S0400000_19.l3;
        if (keyBoardAnimation.LIZJ) {
            keyBoardAnimation.LIZJ = false;
            keyBoardAnimation.LIZIZ.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S0400000_19 aLambdaS138S0400000_19) {
        if (((Function0) aLambdaS138S0400000_19.l0).invoke() != null && !((Boolean) ((Function0) aLambdaS138S0400000_19.l3).invoke()).booleanValue() && ((Boolean) ((Function0) aLambdaS138S0400000_19.l2).invoke()).booleanValue()) {
            ((Function1) aLambdaS138S0400000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(NitaOptAB.OPEN_ALL));
        } else {
            ((Function1) aLambdaS138S0400000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(128));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS138S0400000_19 aLambdaS138S0400000_19) {
        if (!FeedLargeScreenAdaption.LIZJ() || !C807040VeV.LIZJ.contains((FeedRightMenu) aLambdaS138S0400000_19.l3)) {
            C807040VeV c807040VeV = C807040VeV.LIZ;
            FeedRightMenu feedRightMenu = (FeedRightMenu) aLambdaS138S0400000_19.l3;
            c807040VeV.getClass();
            InterfaceC792940Uwr interfaceC792940Uwr = (InterfaceC792940Uwr) ((LinkedHashMap) C807040VeV.LIZIZ).get(feedRightMenu);
            if (interfaceC792940Uwr != null) {
                interfaceC792940Uwr.LIZ((View) aLambdaS138S0400000_19.l2);
            }
        }
        View root = (View) aLambdaS138S0400000_19.l2;
        View view = (View) aLambdaS138S0400000_19.l0;
        FeedRightMenu type = (FeedRightMenu) aLambdaS138S0400000_19.l3;
        C807250Veq c807250Veq = (C807250Veq) aLambdaS138S0400000_19.l1;
        C814700Vqr c814700Vqr = PadFeedRightAreaSizeHelper.LIZ;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC792930Uwq interfaceC792930Uwq = (InterfaceC792930Uwq) ((Map) PadFeedRightAreaSizeHelper.LIZJ.getValue()).get(type);
        if (interfaceC792930Uwq != null) {
            interfaceC792930Uwq.LIZJ(PadUISizeChangeFrom.VIEW_CREATED, root, view, c807250Veq);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error type ");
            sb.append(type);
            sb.append(" view ");
            sb.append(root);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            CrashlyticsWrapper.log("PadFeedRightAreaSizeHelper", message);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S0400000_19 aLambdaS138S0400000_19) {
        InterfaceC812920Vnz interfaceC812920VnzLJJ;
        InterfaceC812560VnP interfaceC812560VnPLIZ;
        int i;
        MainTicketGuardManager mainTicketGuardManager = (MainTicketGuardManager) aLambdaS138S0400000_19.l3;
        C813300Vob c813300Vob = (C813300Vob) aLambdaS138S0400000_19.l2;
        C813280VoZ c813280VoZ = (C813280VoZ) aLambdaS138S0400000_19.l1;
        AbstractC813420Von abstractC813420Von = (AbstractC813420Von) aLambdaS138S0400000_19.l0;
        mainTicketGuardManager.getClass();
        String strLIZLLL = abstractC813420Von.LIZLLL();
        String str = c813280VoZ.LIZ;
        String str2 = c813280VoZ.LIZIZ;
        String str3 = c813280VoZ.LIZJ;
        String str4 = c813280VoZ.LIZLLL;
        TicketGuardManager ticketGuardManager = C812800Vnn.LIZ;
        Integer numValueOf = null;
        if (ticketGuardManager != null && (interfaceC812920VnzLJJ = ticketGuardManager.LJJ()) != null && (interfaceC812560VnPLIZ = interfaceC812920VnzLJJ.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doAttestationRequest, network impl: ");
            sb.append(interfaceC812560VnPLIZ.getClass().getName());
            sb.append(", initParam: ");
            sb.append(interfaceC812920VnzLJJ.getClass().getName());
            C812910Vny.LIZIZ("TicketGuardNetworkHelper", StringBuilderCache.release(sb));
            C813270VoY c813270VoY = c813280VoZ.LJ;
            HashMap map = new HashMap();
            map.put("bd-ticket-guard-attest-certs", str4);
            if (c813270VoY != null && (!c813270VoY.LIZJ.isEmpty())) {
                for (Map.Entry<String, String> entry : c813270VoY.LIZJ.entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            HashMap map2 = new HashMap();
            map2.put("bd-ticket-guard-ree-public-key", str2);
            map2.put("bd-ticket-guard-client-cert", str3);
            ArrayList arrayList = new ArrayList(map2.size());
            for (Map.Entry entry2 : map2.entrySet()) {
                arrayList.add(new C0VVH((String) entry2.getKey(), (String) entry2.getValue()));
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (c813270VoY != null && (!c813270VoY.LIZIZ.isEmpty())) {
                mutableList.addAll(c813270VoY.LIZIZ);
            }
            try {
                C805850Vca c805850VcaLIZ = interfaceC812560VnPLIZ.LIZ("https://security.snssdk.com/passport/ticket_guard/verify_pub_key/", mutableList, map);
                if (c805850VcaLIZ != null && (i = c805850VcaLIZ.LIZ) >= 200 && i < 300) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = null;
                    C813660VpB c813660VpB = new C813660VpB(TuplesKt.to("X-Tt-Logid", new ALambdaS946S0100000_9(objectRef, 0)), TuplesKt.to("bd-ticket-guard-verify-public-key-result", new Function2<String, String, Unit>() { // from class: com.bytedance.android.sdk.bdticketguard.TicketGuardNetworkHelper$doAttestationRequestSync$httpHeaderParser$2
                        {
                            super(2);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Integer] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str5, String str6) {
                            objectRef2.element = Integer.valueOf(Integer.parseInt(str6));
                            return Unit.INSTANCE;
                        }
                    }));
                    List<C0VVH> list = c805850VcaLIZ.LIZIZ;
                    if (list != null) {
                        for (C0VVH it : list) {
                            Intrinsics.checkExpressionValueIsNotNull(it, "it");
                            String str5 = it.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(str5, "it.name");
                            String str6 = it.LIZIZ;
                            Intrinsics.checkExpressionValueIsNotNull(str6, "it.value");
                            c813660VpB.LIZ(str5, str6);
                        }
                    }
                    Integer num = (Integer) objectRef2.element;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            return new AttestationResult(str, str2, strLIZLLL, (String) objectRef.element, null);
                        }
                        throw new AttestationRemoteException(c813300Vob, iIntValue, (String) objectRef.element);
                    }
                    throw new AttestationLocalException(c813300Vob, -1204, "no attest result", null);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request failed. code: ");
                if (c805850VcaLIZ != null) {
                    numValueOf = Integer.valueOf(c805850VcaLIZ.LIZ);
                }
                sb2.append(numValueOf);
                throw new AttestationLocalException(c813300Vob, -1203, StringBuilderCache.release(sb2), null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardNetworkHelper", "doAttestationRequestSync", "java/lang/Exception", ProfileManager.VERSION);
                throw new AttestationLocalException(c813300Vob, -1202, "network exception", e);
            }
        }
        throw new AttestationLocalException(c813300Vob, -1201, "no network implementation", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S0400000_19(Function1 function1, Function1<? super BaseAccountFlowFragment, Unit> function12, BaseAccountFlowFragment baseAccountFlowFragment, List<String> list, List<? extends BaseLoginMethod> list2) {
        super(0);
        this.$t = list2;
        this.l2 = function1;
        this.l0 = function12;
        this.l3 = baseAccountFlowFragment;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S0400000_19(Activity activity, Activity activity2, C801500VPl c801500VPl, Bundle bundle, Ref.ObjectRef<C0VQK> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = activity;
        this.l3 = activity2;
        this.l1 = c801500VPl;
        this.l2 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S0400000_19(MaybeEmitter maybeEmitter, MaybeEmitter<C795340V1t> maybeEmitter2, Ref.IntRef intRef, C0V1C c0v1c, JSONObject jSONObject) {
        super(0);
        this.$t = jSONObject;
        this.l0 = maybeEmitter;
        this.l1 = maybeEmitter2;
        this.l3 = intRef;
        this.l2 = c0v1c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0400000_19(FeedRightMenu feedRightMenu, View view, View view2, C807250Veq c807250Veq, int i) {
        super(0);
        this.$t = i;
        this.l3 = feedRightMenu;
        this.l2 = view;
        this.l0 = view2;
        this.l1 = c807250Veq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0400000_19(View view, ConstraintLayout.LayoutParams layoutParams, View view2, KeyBoardAnimation keyBoardAnimation, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l2 = layoutParams;
        this.l1 = view2;
        this.l3 = keyBoardAnimation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0400000_19(MainTicketGuardManager mainTicketGuardManager, C813300Vob c813300Vob, C813280VoZ c813280VoZ, AbstractC813420Von abstractC813420Von, int i) {
        super(0);
        this.$t = i;
        this.l3 = mainTicketGuardManager;
        this.l2 = c813300Vob;
        this.l1 = c813280VoZ;
        this.l0 = abstractC813420Von;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S0400000_19(Function0 function0, Function0<LiveEndInfo> function02, Function0<Boolean> function03, Function0<Boolean> function04, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = function0;
        this.l3 = function02;
        this.l2 = function03;
        this.l1 = function04;
    }
}
