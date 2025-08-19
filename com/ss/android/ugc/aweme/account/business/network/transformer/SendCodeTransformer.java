package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.AbstractC794140Uyn;
import X.C0HV3;
import X.C0V19;
import X.C0VFW;
import X.C0VP9;
import X.C425701eO;
import X.C794130Uym;
import X.C794160Uyp;
import X.InterfaceC793810UyG;
import X.InterfaceC794120Uyl;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeTransformer;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SendCodeTransformer implements MaybeOnSubscribe<C0V19<C0VFW>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;

    public final void onVoiceCodeHandledSuccessEvent() {
        onFailureEvent(2015, "请使用语音验证码登录");
        AccountMobHelper.LJIJ(this.LIZ, String.valueOf(this.LIZJ), "user_click", "voice", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "success"), TuplesKt.to("phone_number_cnt", String.valueOf(((String) this.LJIJI.getValue()).length())), TuplesKt.to("phone_country", String.valueOf(C425701eO.LIZ(86, (String) this.LJIJ.getValue())))));
    }

    public final void onSuccessEvent() {
        String str;
        String string;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        String strValueOf = String.valueOf(this.LIZJ);
        if (this.LJIIIIZZ) {
            str = "resend";
        } else {
            str = "user_click";
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "success"), TuplesKt.to("phone_number_cnt", String.valueOf(((String) this.LJIJI.getValue()).length())), TuplesKt.to("phone_country", String.valueOf(C425701eO.LIZ(86, (String) this.LJIJ.getValue()))), TuplesKt.to("uid_type", iAccountUserServiceUserService.getCommonEnterpriseAccountSource()));
        int i = this.LIZJ;
        if (i == 41 || i == 40 || i == 38 || i == 39) {
            mapHashMapOf.put("mobile_type", "second");
        }
        Bundle arguments = this.LIZ.getArguments();
        if (arguments == null || (string = arguments.getString("group_id")) == null) {
            string = "";
        }
        if (string.length() > 0) {
            mapHashMapOf.put("group_id", string);
        }
        AccountMobHelper.LJIJ(baseAccountFlowFragment, strValueOf, str, "text", mapHashMapOf);
    }

    public static boolean LIZ(BaseApiResponse baseApiResponse) {
        InterfaceC794120Uyl interfaceC794120UylLJIILL;
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ() || !baseApiResponse.rawErrorCodeList.contains(2015)) {
            return false;
        }
        IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
        C0VP9 c0vp9 = (C0VP9) IESAccountSaasKit.LIZ(C0VP9.class);
        if (c0vp9 == null || (interfaceC794120UylLJIILL = c0vp9.LJIILL()) == null || !interfaceC794120UylLJIILL.LIZ(2015)) {
            return false;
        }
        return true;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeTransformer$subscribe$5", f = "SendCodeTransformer.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeTransformer$subscribe$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C794130Uym $originCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(C794130Uym c794130Uym, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$originCallback = c794130Uym;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SendCodeTransformer.this.new AnonymousClass5(this.$originCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            Object objLJJI = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLJJI);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLJJI);
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                if (interfaceC793810UyG != null) {
                    SendCodeTransformer sendCodeTransformer = SendCodeTransformer.this;
                    String str = sendCodeTransformer.LIZIZ;
                    int i2 = sendCodeTransformer.LIZJ;
                    String str2 = sendCodeTransformer.LJFF;
                    int i3 = sendCodeTransformer.LJII;
                    String str3 = sendCodeTransformer.LJI;
                    String str4 = sendCodeTransformer.LJIIIZ;
                    String str5 = sendCodeTransformer.LJIIJ;
                    Integer num = sendCodeTransformer.LJIILIIL;
                    String string2 = null;
                    if (num != null) {
                        string = num.toString();
                    } else {
                        string = null;
                    }
                    Integer num2 = SendCodeTransformer.this.LJIILJJIL;
                    if (num2 != null) {
                        string2 = num2.toString();
                    }
                    SendCodeTransformer sendCodeTransformer2 = SendCodeTransformer.this;
                    C794160Uyp c794160Uyp = new C794160Uyp(str, i2, str2, i3, str3, str4, str5, string, string2, sendCodeTransformer2.LJIILL, sendCodeTransformer2.LJIILLIIL, null, null, null, null, null, 507904);
                    this.label = 1;
                    objLJJI = interfaceC793810UyG.LJJI(c794160Uyp, null, this);
                    if (objLJJI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0V19 c0v19 = (C0V19) objLJJI;
            if (c0v19 != null) {
                if (c0v19.success) {
                    LJFF(c0v19);
                } else {
                    LIZLLL(c0v19, c0v19.error);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Uym, X.0Uyn] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C0VFW>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("old_mobile", C0HV3.LIZ(this.LJIIJ)));
        Integer num = this.LJIILIIL;
        if (num != null) {
            mapMutableMapOf.put("need_confirm_risk_scene", String.valueOf(num.intValue()));
        }
        Integer num2 = this.LJIILJJIL;
        if (num2 != null) {
            mapMutableMapOf.put("confirm_risk", String.valueOf(num2.intValue()));
        }
        String str = this.LJIILL;
        if (str != null) {
            mapMutableMapOf.put("not_login_ticket", str);
        }
        String str2 = this.LJIILLIIL;
        if (str2 != null) {
            mapMutableMapOf.put("verify_ticket", str2);
        }
        ?? r8 = new AbstractC794140Uyn() { // from class: X.0Uym
            @Override // X.AbstractC795540V2n
            public final void LJ(BaseApiResponse baseApiResponse) {
                int i;
                String str3;
                if (baseApiResponse != null) {
                    i = baseApiResponse.error;
                } else {
                    i = -10000;
                }
                if (baseApiResponse != null) {
                    str3 = baseApiResponse.errorMsg;
                } else {
                    str3 = null;
                }
                SendCodeTransformer sendCodeTransformer = this;
                LJIIIIZZ(new NetworkException(i, str3, sendCodeTransformer.LIZLLL, sendCodeTransformer.LJ, null, baseApiResponse));
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C0VFW> c0v19) {
                if (c0v19 != null) {
                    emitter.onSuccess(c0v19);
                    this.getClass();
                    if (SendCodeTransformer.LIZ(c0v19)) {
                        this.onVoiceCodeHandledSuccessEvent();
                    } else {
                        this.onSuccessEvent();
                    }
                } else {
                    SendCodeTransformer sendCodeTransformer = this;
                    LJIIIIZZ(new NetworkException(-1, "no data", sendCodeTransformer.LIZLLL, sendCodeTransformer.LJ, null, c0v19));
                }
                emitter.onComplete();
            }

            public final void LJIIIIZZ(NetworkException networkException) {
                Bundle arguments;
                if (C800460VLl.LJFF().LIZLLL((String) this.LJIIZILJ.getValue()) && (arguments = this.LIZ.getArguments()) != null) {
                    arguments.putBoolean("bind_conflict_opt", false);
                }
                SendCodeTransformer sendCodeTransformer = this;
                if (sendCodeTransformer.LJIIL) {
                    String str3 = sendCodeTransformer.LJIIJJI;
                    int errorCode = networkException.getErrorCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SendCodeTransformer Error:");
                    sb.append(networkException.getMessage());
                    C0VHP.LJII(1, errorCode, str3, StringBuilderCache.release(sb));
                }
                emitter.onError(networkException);
                if (networkException.getBaseApiResponse() != null) {
                    SendCodeTransformer sendCodeTransformer2 = this;
                    BaseApiResponse baseApiResponse = networkException.getBaseApiResponse();
                    sendCodeTransformer2.getClass();
                    if (SendCodeTransformer.LIZ(baseApiResponse)) {
                        this.onVoiceCodeHandledFailEvent(networkException.getErrorCode(), networkException.getErrorMsg());
                        return;
                    }
                }
                this.onFailureEvent(networkException.getErrorCode(), networkException.getErrorMsg());
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C0VFW> c0v19, int i) throws JSONException {
                String str3;
                String str4;
                T t2;
                JSONObject jSONObject;
                JSONObject jSONObjectOptJSONObject;
                C0VFW c0vfw;
                JSONObject jSONObject2 = new JSONObject();
                if (c0v19 == null || (c0vfw = (C0VFW) c0v19.LIZ) == null || (str3 = c0vfw.LJII) == null) {
                    str3 = "";
                }
                jSONObject2.put("next_url", str3);
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                    try {
                        jSONObject2.put(MiPushMessage.KEY_DESC, jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC));
                        if (i != 1091 && i != 1093) {
                            if (i != 2030 && i != 2064 && i != 2122) {
                                if (i != 2027 && i != 2028) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("errorCode is ");
                                    sb.append(i);
                                    AccountLog.LIZJ("SendCodeTransformer", StringBuilderCache.release(sb));
                                } else {
                                    jSONObject2.put("lock_until", jSONObjectOptJSONObject.optInt("lock_until"));
                                }
                            } else {
                                jSONObject2.put("data", jSONObjectOptJSONObject);
                                jSONObject2.put("url_path", "/passport/mobile/send_code/v1/");
                            }
                        } else {
                            jSONObject2.put("sec_info", jSONObjectOptJSONObject.optString("sec_info"));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.tra19.SendCodeTransformer$subscribe$originCallback$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getErrorMsg :");
                        sb2.append(e.getStackTrace());
                        StringBuilderCache.release(sb2);
                    }
                }
                jSONObject2.put("from_network_scene", "send_sms");
                if (c0v19 != null) {
                    str4 = c0v19.errorMsg;
                } else {
                    str4 = null;
                }
                SendCodeTransformer sendCodeTransformer = this;
                LJIIIIZZ(new NetworkException(i, str4, sendCodeTransformer.LIZLLL, sendCodeTransformer.LJ, jSONObject2, c0v19));
                emitter.onComplete();
            }
        };
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ()) {
            BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJI(this.LIZIZ, this.LIZJ, this.LJFF, this.LJII, this.LJI, this.LJIIIZ, mapMutableMapOf, r8);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new AnonymousClass5(r8, null), 3, null);
        }
    }

    public final void onVoiceCodeHandledFailEvent(int i, String str) {
        onFailureEvent(2015, "请使用语音验证码登录");
        AccountMobHelper.LJIJ(this.LIZ, String.valueOf(this.LIZJ), "user_click", "voice", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "fail"), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("fail_info", String.valueOf(str)), TuplesKt.to("phone_number_cnt", String.valueOf(((String) this.LJIJI.getValue()).length())), TuplesKt.to("phone_country", String.valueOf(C425701eO.LIZ(86, (String) this.LJIJ.getValue())))));
    }

    public final void onFailureEvent(int i, String str) {
        String str2;
        String string;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        String strValueOf = String.valueOf(this.LIZJ);
        if (this.LJIIIIZZ) {
            str2 = "resend";
        } else {
            str2 = "user_click";
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "fail"), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("fail_info", str), TuplesKt.to("phone_number_cnt", String.valueOf(((String) this.LJIJI.getValue()).length())), TuplesKt.to("phone_country", String.valueOf(C425701eO.LIZ(86, (String) this.LJIJ.getValue()))), TuplesKt.to("uid_type", iAccountUserServiceUserService.getCommonEnterpriseAccountSource()));
        int i2 = this.LIZJ;
        if (i2 == 41 || i2 == 40 || i2 == 38) {
            mapHashMapOf.put("mobile_type", "second");
        }
        Bundle arguments = this.LIZ.getArguments();
        if (arguments == null || (string = arguments.getString("group_id")) == null) {
            string = "";
        }
        if (string.length() > 0) {
            mapHashMapOf.put("group_id", string);
        }
        AccountMobHelper.LJIJ(baseAccountFlowFragment, strValueOf, str2, "text", mapHashMapOf);
    }

    public SendCodeTransformer(BaseAccountFlowFragment fragment, String phoneNumber, int i, Scene scene, Step step, String ticket, String shareTicket, int i2, boolean z, String unusableMobileTicket, String oldPhoneNumber, String enterFrom, boolean z2, Integer num, Integer num2, String str, String str2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(shareTicket, "shareTicket");
        Intrinsics.checkNotNullParameter(unusableMobileTicket, "unusableMobileTicket");
        Intrinsics.checkNotNullParameter(oldPhoneNumber, "oldPhoneNumber");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = fragment;
        this.LIZIZ = phoneNumber;
        this.LIZJ = i;
        this.LIZLLL = scene;
        this.LJ = step;
        this.LJFF = ticket;
        this.LJI = shareTicket;
        this.LJII = i2;
        this.LJIIIIZZ = z;
        this.LJIIIZ = unusableMobileTicket;
        this.LJIIJ = oldPhoneNumber;
        this.LJIIJJI = enterFrom;
        this.LJIIL = z2;
        this.LJIILIIL = num;
        this.LJIILJJIL = num2;
        this.LJIILL = str;
        this.LJIILLIIL = str2;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 189));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 191));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, BuildConfig.VERSION_CODE));
    }
}
