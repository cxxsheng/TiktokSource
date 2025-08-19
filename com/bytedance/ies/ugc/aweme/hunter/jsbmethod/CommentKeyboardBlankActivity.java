package com.bytedance.ies.ugc.aweme.hunter.jsbmethod;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.C1062440de3;
import X.C1062460de5;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1062380ddx;
import X.InterfaceC1062400ddz;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageInputGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentKeyboardBlankActivity extends FragmentActivity {
    public static final /* synthetic */ int c = 0;
    public boolean a;
    public int b;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.jsb.com291", "com_bytedance_ies_ugc_aweme_hunter_jsbmethod_CommentKeyboardBlankActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.hu.jsb.com291", "com_bytedance_ies_ugc_aweme_hunter_jsbmethod_CommentKeyboardBlankActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        final CommentRoot commentRoot;
        Object obj;
        String name = CommentKeyboardBlankActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        final InterfaceC1062380ddx interfaceC1062380ddx = C1062460de5.LIZ;
        final CompletionBlock<InterfaceC1062400ddz> completionBlock = C1062460de5.LIZIZ;
        if (interfaceC1062380ddx != null && completionBlock != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 67108864);
            String scene = interfaceC1062380ddx.getScene();
            Map<String, Object> extra = interfaceC1062380ddx.getExtra();
            if (extra == null || (obj = extra.get("hotspot_id")) == null || (string = obj.toString()) == null) {
                string = "";
            }
            int iIntValue = 0;
            if (Intrinsics.areEqual(scene, "hotspot")) {
                HotSpotPageInputGroupData hotSpotPageInputGroupData = new HotSpotPageInputGroupData(string, "");
                if (hotSpotPageInputGroupData.getGroupId().length() == 0) {
                    commentRoot = null;
                } else {
                    commentRoot = new CommentRoot(hotSpotPageInputGroupData.getGroupId(), "101");
                    commentRoot.setGroupData(hotSpotPageInputGroupData);
                }
            } else {
                C1062440de3 c1062440de3 = new C1062440de3(scene);
                commentRoot = new CommentRoot(c1062440de3.getGroupId(), "1501");
                commentRoot.setGroupData(c1062440de3);
            }
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            final CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL((Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments), new AbstractC1055390dSg() { // from class: X.0dIY
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return null;
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return null;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return "trending_page";
                }

                @Override // X.AbstractC1055390dSg
                public final CommentRoot<?> LIZLLL() {
                    return commentRoot;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    return 2;
                }
            }, CommentPublishScene.HYBRID, this);
            commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_at");
            commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_emoji");
            commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_image");
            commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_keyboard");
            commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_hint");
            commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_checker");
            Number maxLength = interfaceC1062380ddx.getMaxLength();
            if (maxLength != null) {
                iIntValue = maxLength.intValue();
            }
            this.b = iIntValue;
            commentInputManagerLLJLLIL.LIZLLL(8);
            commentInputManagerLLJLLIL.LJIJ(this.b);
            commentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0de1
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    if (commentInputParam != null) {
                        commentInputParam.setCustomKeyBoardTag(interfaceC1062380ddx.getScene());
                    }
                    String placeholder = interfaceC1062380ddx.getPlaceholder();
                    String str = "";
                    if (placeholder == null) {
                        placeholder = "";
                    }
                    if (commentInputParam != null) {
                        HintConfig hintConfig = new HintConfig();
                        hintConfig.LIZ = true;
                        hintConfig.LIZIZ = placeholder;
                        hintConfig.LIZJ = placeholder;
                        commentInputParam.setHint(hintConfig);
                        InputContent inputContent = new InputContent();
                        InterfaceC1062380ddx interfaceC1062380ddx2 = interfaceC1062380ddx;
                        Editable.Factory factory = Editable.Factory.getInstance();
                        String defaultValue = interfaceC1062380ddx2.getDefaultValue();
                        if (defaultValue != null) {
                            str = defaultValue;
                        }
                        inputContent.setText(factory.newEditable(str));
                        commentInputParam.setDefaultInputContent(inputContent);
                    }
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dds
                @Override // X.AbstractC1054300dQv
                public final void LIZJ(PublishMobParam publishMobParam) {
                    this.a = true;
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) throws JSONException {
                    String text;
                    JSONObject jSONObject;
                    CompletionBlock<InterfaceC1062400ddz> completionBlock2 = completionBlock;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062400ddz.class);
                    InterfaceC1062400ddz interfaceC1062400ddz = (InterfaceC1062400ddz) xBaseModelCreateXModel;
                    Comment comment = commentResponse.comment;
                    if (comment != null) {
                        text = comment.getText();
                    } else {
                        text = null;
                    }
                    interfaceC1062400ddz.setResultText(text);
                    JSONObject jSONObject2 = new JSONObject();
                    Comment comment2 = commentResponse.comment;
                    if (comment2 != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(comment2);
                    } else {
                        jSONObject = null;
                    }
                    jSONObject2.put("comment_model", jSONObject);
                    jSONObject2.put("comment_status", 0);
                    interfaceC1062400ddz.setExtra(BtmExtKt.toMap(jSONObject2));
                    interfaceC1062400ddz.setCloseMethod("confirm");
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    this.finish();
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) throws JSONException {
                    String text;
                    JSONObject jSONObject;
                    CompletionBlock<InterfaceC1062400ddz> completionBlock2 = completionBlock;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062400ddz.class);
                    InterfaceC1062400ddz interfaceC1062400ddz = (InterfaceC1062400ddz) xBaseModelCreateXModel;
                    if (comment != null) {
                        text = comment.getText();
                    } else {
                        text = null;
                    }
                    interfaceC1062400ddz.setResultText(text);
                    JSONObject jSONObject2 = new JSONObject();
                    if (comment != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(comment);
                    } else {
                        jSONObject = null;
                    }
                    jSONObject2.put("comment_model", jSONObject);
                    jSONObject2.put("comment_status", 1);
                    interfaceC1062400ddz.setExtra(BtmExtKt.toMap(jSONObject2));
                    interfaceC1062400ddz.setCloseMethod("confirm");
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    this.finish();
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0ddn
                /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClickPublishInternal(com.ss.android.ugc.aweme.comment.model.ClickPublishParams r21) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 402
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1062280ddn.onClickPublishInternal(com.ss.android.ugc.aweme.comment.model.ClickPublishParams):void");
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) throws JSONException {
                    if (this.LIZ.a) {
                        return;
                    }
                    CompletionBlock<InterfaceC1062400ddz> completionBlock2 = completionBlock;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062400ddz.class);
                    InterfaceC1062400ddz interfaceC1062400ddz = (InterfaceC1062400ddz) xBaseModelCreateXModel;
                    interfaceC1062400ddz.setResultText("");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("comment_status", 2);
                    interfaceC1062400ddz.setExtra(BtmExtKt.toMap(jSONObject));
                    interfaceC1062400ddz.setCloseMethod("mask");
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    this.LIZ.finish();
                }
            });
            commentInputManagerLLJLLIL.build();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CommentKeyboardBlankActivity_com_bytedance_ies_ugc_aweme_hunter_jsbmethod_CommentKeyboardBlankActivity__onCreate$___twin___");
            transmitHandler.postDelayed(new Runnable() { // from class: X.07l3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    commentInputManagerLLJLLIL.LJII(null, null, null);
                }
            }, 500L);
            return;
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommentKeyboardBlankActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
