package com.ss.android.ugc.aweme.im.business.onecardpreviewpage;

import X.C0FQE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1730790v22;
import X.C20464114vc;
import X.C205008153r;
import X.C568800MCl;
import Y.ACListenerS29S1100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.onecard.card.BdpCard;
import com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback;
import com.bytedance.bdp.app.onecard.card.CallHostMethodCallback;
import com.bytedance.bdp.app.onecard.card.CallHostMethodHandler;
import com.bytedance.bdp.app.onecard.card.OneCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.onecardpreviewpage.OneCardPreviewActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class OneCardPreviewActivity extends AppCompatActivity implements CallHostMethodHandler {
    public Conversation b;
    public Map<Integer, View> a = new LinkedHashMap();
    public final C1730790v22 c = new BdpCardLoadCallback() { // from class: X.0v22
        @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
        public final void onStageInfo(String stage, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(stage, "stage");
        }

        @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
        public final void onSuccess(BdpCard bdpCard, String str) {
            Intrinsics.checkNotNullParameter(bdpCard, "bdpCard");
            ((ViewGroup) this.LIZ._$_findCachedViewById(R.id.si9)).addView(bdpCard);
            OneCardPreviewActivity oneCardPreviewActivity = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess:");
            sb.append(str);
            C1745020vOz.LJIIIIZZ(oneCardPreviewActivity, StringBuilderCache.release(sb), 0, 12);
        }

        @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
        public final void onFail(int i, String str, Exception exc) {
            OneCardPreviewActivity oneCardPreviewActivity = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFail: code: ");
            sb.append(i);
            sb.append(", msg: ");
            sb.append(str);
            C1745020vOz.LJIIIIZZ(oneCardPreviewActivity, StringBuilderCache.release(sb), 0, 12);
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C205008153r.LIZ = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.onecardpreviewpage.OneCardPreviewActivity", "com_ss_android_ugc_aweme_im_business_onecardpreviewpage_OneCardPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.onecardpreviewpage.OneCardPreviewActivity", "com_ss_android_ugc_aweme_im_business_onecardpreviewpage_OneCardPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3(String str) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) _$_findCachedViewById(R.id.si9));
        BdpCard bdpCardCreateCard = OneCard.INSTANCE.createCard(this);
        bdpCardCreateCard.setCallHostMethodHandler(this);
        bdpCardCreateCard.load(str, this.c);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = OneCardPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        final String stringExtra = getIntent().getStringExtra("schema");
        if (stringExtra == null) {
            stringExtra = "";
        }
        int intExtra = getIntent().getIntExtra("page_from", -1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d165c);
        PlatformAbility.LIZIZ.getQrCodeScan().LIZLLL();
        if (intExtra == 6) {
            C1723450uqC.LIZ().LJIIIIZZ(C205008153r.LIZ, new IRequestListener<Conversation>() { // from class: X.05OI
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    OneCardPreviewActivity oneCardPreviewActivity = this.a;
                    oneCardPreviewActivity.b = conversation;
                    oneCardPreviewActivity.W3(stringExtra);
                }
            });
        } else {
            W3(stringExtra);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vt9), new ACListenerS29S1100000_2(this, stringExtra, 24));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OneCardPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.bdp.app.onecard.card.CallHostMethodHandler
    public final void callHostMethodAsync(Activity activity, String method, JSONObject jSONObject, CallHostMethodCallback callback) throws JSONException {
        Conversation conversation;
        String conversationId;
        Pair pair;
        String str;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (method.hashCode()) {
            case -1959889439:
                if (method.equals("aweme_getCurrentUserId")) {
                    C20464114vc.LIZ.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("uid", C0FQE.LIZ());
                    OneCardMethodStatus oneCardMethodStatus = OneCardMethodStatus.NORMAL;
                    Pair pair2 = new Pair(oneCardMethodStatus, jSONObject2);
                    if (pair2.getFirst() == oneCardMethodStatus) {
                        callback.onSuccess((JSONObject) pair2.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair2.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair2.getFirst()).getStatusMessage(), (JSONObject) pair2.getSecond());
                        break;
                    }
                }
                break;
            case -761563131:
                if (method.equals("aweme_getCurrentUserSecUid")) {
                    C20464114vc.LIZ.getClass();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("sec_uid", C568800MCl.LIZJ());
                    OneCardMethodStatus oneCardMethodStatus2 = OneCardMethodStatus.NORMAL;
                    Pair pair3 = new Pair(oneCardMethodStatus2, jSONObject3);
                    if (pair3.getFirst() == oneCardMethodStatus2) {
                        callback.onSuccess((JSONObject) pair3.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair3.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair3.getFirst()).getStatusMessage(), (JSONObject) pair3.getSecond());
                        break;
                    }
                }
                break;
            case -94060866:
                if (method.equals("aweme_getSkinMode")) {
                    C20464114vc.LIZ.getClass();
                    Pair pairLIZ = C20464114vc.LIZ();
                    if (pairLIZ.getFirst() == OneCardMethodStatus.NORMAL) {
                        callback.onSuccess((JSONObject) pairLIZ.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pairLIZ.getFirst()).getStatusCode(), ((OneCardMethodStatus) pairLIZ.getFirst()).getStatusMessage(), (JSONObject) pairLIZ.getSecond());
                        break;
                    }
                }
                break;
            case 600602147:
                if (method.equals("aweme_sendImMessage")) {
                    C20464114vc c20464114vc = C20464114vc.LIZ;
                    ALambdaS925S0100000_41 aLambdaS925S0100000_41 = new ALambdaS925S0100000_41(callback, 40);
                    c20464114vc.getClass();
                    C20464114vc.LIZIZ(aLambdaS925S0100000_41, jSONObject);
                    break;
                }
                break;
            case 1441861583:
                if (method.equals("aweme_getConversationInfo") && (conversation = this.b) != null && (conversationId = conversation.getConversationId()) != null) {
                    C20464114vc.LIZ.getClass();
                    JSONObject jSONObject4 = new JSONObject();
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                    if (conversationLJII != null) {
                        jSONObject4.put("conversation_id", conversationId);
                        jSONObject4.put("chat_type", conversationLJII.getConversationType());
                        jSONObject4.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
                        if (PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
                            str = "bluev";
                        } else {
                            str = "";
                        }
                        jSONObject4.put("group_owner_type", str);
                        pair = new Pair(OneCardMethodStatus.NORMAL, jSONObject4);
                    } else {
                        IMLog.LIZJ("ONECARD_GET_CONVERSATION_INFO fail: no conversation");
                        pair = new Pair(OneCardMethodStatus.NO_CONVERSATION, null);
                    }
                    if (pair.getFirst() == OneCardMethodStatus.NORMAL) {
                        callback.onSuccess((JSONObject) pair.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair.getFirst()).getStatusMessage(), (JSONObject) pair.getSecond());
                        break;
                    }
                }
                break;
        }
    }
}
