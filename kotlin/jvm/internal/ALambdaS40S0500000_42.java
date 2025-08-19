package kotlin.jvm.internal;

import X.C17PT;
import X.C19914512pA;
import X.C20648215kD;
import X.C20648415kF;
import X.C20853216cB;
import X.InterfaceC20739115ys;
import Y.AFunctionS474S0100000_42;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragmentViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleHelloMsgPreviewDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleTopicDialog;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleHelloMsgPreviewInfo;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopic;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicUpdateResponse;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.d;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.link.ShareLinkManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.push.permission_dialog.modelview.UnSelectDialogFragment;
import com.ss.android.ugc.push.permission_dialog.optionalview.OptionalDialogFragment;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS40S0500000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS40S0500000_42(MiniGameBaseLibDependImpl miniGameBaseLibDependImpl, MiniGameBaseLibDependImpl miniGameBaseLibDependImpl2, Context context, SharePackage sharePackage, Ref.ObjectRef<JSONObject> objectRef, MpResultCallback mpResultCallback) {
        super(1);
        this.$t = mpResultCallback;
        this.l4 = miniGameBaseLibDependImpl;
        this.l1 = miniGameBaseLibDependImpl2;
        this.l3 = context;
        this.l2 = sharePackage;
        this.l0 = objectRef;
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C17PT) aLambdaS40S0500000_42.l4).sl0((HashMap) aLambdaS40S0500000_42.l3).toObservable().onErrorResumeNext(Observable.empty()).map(new AFunctionS474S0100000_42(new ALambdaS226S0300000_3((Ref.IntRef) aLambdaS40S0500000_42.l0, (Ref.LongRef) aLambdaS40S0500000_42.l1, (Ref.IntRef) aLambdaS40S0500000_42.l2, 4), 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((RotatingDrawable) aLambdaS40S0500000_42.l2).stop();
        ((DuxButton) aLambdaS40S0500000_42.l1).setVisibility(8);
        if (!zBooleanValue) {
            ((FrameLayout) aLambdaS40S0500000_42.l0).setVisibility(8);
            ((UnSelectDialogFragment) aLambdaS40S0500000_42.l4).initGuideNotice((View) aLambdaS40S0500000_42.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((RotatingDrawable) aLambdaS40S0500000_42.l2).stop();
        ((DuxButton) aLambdaS40S0500000_42.l1).setVisibility(8);
        if (!zBooleanValue) {
            ((FrameLayout) aLambdaS40S0500000_42.l0).setVisibility(8);
            ((OptionalDialogFragment) aLambdaS40S0500000_42.l4).initGuideNotice((View) aLambdaS40S0500000_42.l3, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) {
        FragmentTransaction fragmentTransactionBeginTransaction = ((ShoppingAIGuideAggrFragmentViewModel) aLambdaS40S0500000_42.l4).Yk1().getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.show((Fragment) aLambdaS40S0500000_42.l0);
        fragmentTransactionBeginTransaction.hide((Fragment) aLambdaS40S0500000_42.l2);
        fragmentTransactionBeginTransaction.setMaxLifecycle((Fragment) aLambdaS40S0500000_42.l0, Lifecycle.State.RESUMED);
        fragmentTransactionBeginTransaction.setMaxLifecycle((Fragment) aLambdaS40S0500000_42.l2, Lifecycle.State.STARTED);
        fragmentTransactionBeginTransaction.commit();
        ((View) aLambdaS40S0500000_42.l1).setAlpha(1.0f);
        ((AnimatorSet) aLambdaS40S0500000_42.l3).start();
        ((ShoppingAIGuideAggrFragmentViewModel) aLambdaS40S0500000_42.l4).d = (InterfaceC20739115ys) ((Fragment) aLambdaS40S0500000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) throws JSONException {
        String str = (String) obj;
        C20648215kD.LJ(((ShareLinkConfig) aLambdaS40S0500000_42.l0).getMonitorModel(), "share_link_short_link", null, 6);
        LoadingDialog loadingDialog = (LoadingDialog) aLambdaS40S0500000_42.l2;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        ShareLinkConfig shareLinkConfig = (ShareLinkConfig) aLambdaS40S0500000_42.l0;
        Context context = (Context) aLambdaS40S0500000_42.l1;
        Intrinsics.checkNotNull(str);
        ShareLinkManager.LIZ(shareLinkConfig, context, str, (Function1) aLambdaS40S0500000_42.l3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shorten success, link:");
        sb.append(str);
        CrashlyticsWrapper.log(4, "ShareLinkManager", StringBuilderCache.release(sb));
        C20648415kF.LIZLLL(((ShareLinkConfig) aLambdaS40S0500000_42.l0).getSchemaType(), System.currentTimeMillis() - ShareLinkManager.LIZ, "link", "request_success");
        C19914512pA.LIZIZ((Map) aLambdaS40S0500000_42.l4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) {
        FragmentManager supportFragmentManager;
        AIDoubleTopicUpdateResponse aIDoubleTopicUpdateResponse = (AIDoubleTopicUpdateResponse) obj;
        ((PopupToast) aLambdaS40S0500000_42.l3).dismiss();
        Activity activityFindActivity = ((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).findActivity();
        if (((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).getMode() == 1) {
            if (aIDoubleTopicUpdateResponse.LJJLIIIJLJLI() == null) {
                IMLog2.LIZ(IMModuleTag.CHAT_ROOM, "updateAIDoubleTopics no hello msg", null);
                DuxToast.showText(activityFindActivity, "操作失败，请稍后重试");
            } else {
                FragmentActivity fragmentActivity = (FragmentActivity) activityFindActivity;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    ((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).hideUI(false, null);
                    C20853216cB c20853216cB = AIDoubleHelloMsgPreviewDialog.Companion;
                    Conversation conversation = (Conversation) aLambdaS40S0500000_42.l1;
                    AIDoubleHelloMsgPreviewInfo info = aIDoubleTopicUpdateResponse.b;
                    Intrinsics.checkNotNull(info);
                    IMUser botUser = (IMUser) aLambdaS40S0500000_42.l0;
                    AIDoubleTopicResponse aIDoubleTopicResponse = new AIDoubleTopicResponse();
                    aIDoubleTopicResponse.setTopics((List) aLambdaS40S0500000_42.l2);
                    c20853216cB.getClass();
                    Intrinsics.checkNotNullParameter(conversation, "conversation");
                    Intrinsics.checkNotNullParameter(info, "info");
                    Intrinsics.checkNotNullParameter(botUser, "botUser");
                    AIDoubleHelloMsgPreviewDialog aIDoubleHelloMsgPreviewDialog = new AIDoubleHelloMsgPreviewDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("key_conversation", conversation);
                    bundle.putSerializable("key_content", info);
                    bundle.putSerializable("key_bot_user", botUser);
                    bundle.putSerializable("key_topic_response", aIDoubleTopicResponse);
                    aIDoubleHelloMsgPreviewDialog.setArguments(bundle);
                    aIDoubleHelloMsgPreviewDialog.show(supportFragmentManager, "AIDoubleHelloMsgPreviewDialog");
                } else {
                    ((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).hideUI(true, "open hellomsg preview, not supportFragmentManager");
                }
            }
        } else if (((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).getMode() == 2) {
            ((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).hideUI(false, null);
            DuxToast.showText(activityFindActivity, "更新完成");
            if (activityFindActivity != null) {
                ((AIDoubleTopicDialog) aLambdaS40S0500000_42.l4).goManagePage(activityFindActivity, (IMUser) aLambdaS40S0500000_42.l0, (Conversation) aLambdaS40S0500000_42.l1, (List) aLambdaS40S0500000_42.l2, "afterChange");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) throws JSONException {
        IMUser iMUser = (IMUser) obj;
        BaseLibDependImpl baseLibDependImpl = (BaseLibDependImpl) aLambdaS40S0500000_42.l4;
        Context context = (Context) aLambdaS40S0500000_42.l1;
        SharePackage sharePackage = (SharePackage) aLambdaS40S0500000_42.l3;
        JSONObject jSONObject = (JSONObject) ((Ref.ObjectRef) aLambdaS40S0500000_42.l2).element;
        MpResultCallback mpResultCallback = (MpResultCallback) aLambdaS40S0500000_42.l0;
        baseLibDependImpl.getClass();
        if (iMUser == null) {
            BaseLibDependImpl.LJI(false, "query user info error", mpResultCallback);
        } else {
            boolean zOptBoolean = jSONObject.optBoolean("is_friend");
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("default_message");
            if (zOptBoolean) {
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJJLIIL(context, iMUser, sharePackage, new d(baseLibDependImpl, iMUser, strOptString, mpResultCallback));
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("aweType", 700);
                jSONObject2.putOpt("text", strOptString2);
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LIZIZ(1, iMUser.getUid(), iMUser.getSecUid(), "", 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), new LinkedHashMap(), new ALambdaS69S1300000_42(baseLibDependImpl, iMUser, strOptString, mpResultCallback, 5));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS40S0500000_42 aLambdaS40S0500000_42, Object obj) throws JSONException {
        final IMUser iMUser = (IMUser) obj;
        final MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = (MiniGameBaseLibDependImpl) aLambdaS40S0500000_42.l4;
        Context context = (Context) aLambdaS40S0500000_42.l1;
        SharePackage sharePackage = (SharePackage) aLambdaS40S0500000_42.l3;
        JSONObject jSONObject = (JSONObject) ((Ref.ObjectRef) aLambdaS40S0500000_42.l2).element;
        final MpResultCallback mpResultCallback = (MpResultCallback) aLambdaS40S0500000_42.l0;
        miniGameBaseLibDependImpl.getClass();
        if (iMUser == null) {
            MiniGameBaseLibDependImpl.LIZLLL(false, "query user info error", mpResultCallback);
        } else {
            boolean zOptBoolean = jSONObject.optBoolean("is_friend");
            final String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("default_message");
            if (zOptBoolean) {
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJJLIIL(context, iMUser, sharePackage, new Callback() { // from class: X.15eh
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj2) throws JSONException {
                        MiniGameBaseLibDependImpl miniGameBaseLibDependImpl2 = miniGameBaseLibDependImpl;
                        IMUser iMUser2 = iMUser;
                        String str = strOptString;
                        miniGameBaseLibDependImpl2.getClass();
                        MiniGameBaseLibDependImpl.LJII(iMUser2, str);
                        if (!((Boolean) obj2).booleanValue()) {
                            MiniGameBaseLibDependImpl miniGameBaseLibDependImpl3 = miniGameBaseLibDependImpl;
                            MpResultCallback mpResultCallback2 = mpResultCallback;
                            miniGameBaseLibDependImpl3.getClass();
                            MiniGameBaseLibDependImpl.LIZLLL(false, "send card message error", mpResultCallback2);
                            return;
                        }
                        MiniGameBaseLibDependImpl miniGameBaseLibDependImpl4 = miniGameBaseLibDependImpl;
                        MpResultCallback mpResultCallback3 = mpResultCallback;
                        miniGameBaseLibDependImpl4.getClass();
                        MiniGameBaseLibDependImpl.LIZLLL(true, "send card message succeed!!", mpResultCallback3);
                    }
                });
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("aweType", 700);
                jSONObject2.putOpt("text", strOptString2);
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LIZIZ(1, iMUser.getUid(), iMUser.getSecUid(), "", 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), new LinkedHashMap(), new ALambdaS69S1300000_42(miniGameBaseLibDependImpl, iMUser, strOptString, mpResultCallback, 6));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS40S0500000_42(ShareLinkConfig shareLinkConfig, ShareLinkConfig shareLinkConfig2, LoadingDialog loadingDialog, Context context, Function1<? super String, Unit> function1, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l0 = shareLinkConfig;
        this.l2 = shareLinkConfig2;
        this.l1 = loadingDialog;
        this.l3 = context;
        this.l4 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS40S0500000_42(C17PT c17pt, C17PT c17pt2, HashMap<String, String> map, Ref.IntRef intRef, Ref.LongRef longRef, Ref.IntRef intRef2) {
        super(1);
        this.$t = intRef2;
        this.l4 = c17pt;
        this.l3 = c17pt2;
        this.l0 = map;
        this.l1 = intRef;
        this.l2 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS40S0500000_42(PopupToast popupToast, PopupToast popupToast2, AIDoubleTopicDialog aIDoubleTopicDialog, Conversation conversation, IMUser iMUser, List<AIDoubleTopic> list) {
        super(1);
        this.$t = list;
        this.l3 = popupToast;
        this.l4 = popupToast2;
        this.l1 = aIDoubleTopicDialog;
        this.l0 = conversation;
        this.l2 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0500000_42(ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel, Fragment fragment, Fragment fragment2, View view, AnimatorSet animatorSet, int i) {
        super(1);
        this.$t = i;
        this.l4 = shoppingAIGuideAggrFragmentViewModel;
        this.l0 = fragment;
        this.l2 = fragment2;
        this.l1 = view;
        this.l3 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0500000_42(RotatingDrawable rotatingDrawable, DuxButton duxButton, FrameLayout frameLayout, OptionalDialogFragment optionalDialogFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = rotatingDrawable;
        this.l1 = duxButton;
        this.l0 = frameLayout;
        this.l4 = optionalDialogFragment;
        this.l3 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS40S0500000_42(BaseLibDependImpl baseLibDependImpl, BaseLibDependImpl baseLibDependImpl2, Context context, SharePackage sharePackage, Ref.ObjectRef<JSONObject> objectRef, MpResultCallback mpResultCallback) {
        super(1);
        this.$t = mpResultCallback;
        this.l4 = baseLibDependImpl;
        this.l1 = baseLibDependImpl2;
        this.l3 = context;
        this.l2 = sharePackage;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0500000_42(RotatingDrawable rotatingDrawable, DuxButton duxButton, FrameLayout frameLayout, UnSelectDialogFragment unSelectDialogFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = rotatingDrawable;
        this.l1 = duxButton;
        this.l0 = frameLayout;
        this.l4 = unSelectDialogFragment;
        this.l3 = view;
    }
}
