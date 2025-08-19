package com.bytedance.xbridge.cn.gen;

import X.AbstractC1062360ddv;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.CommentKeyboardBlankActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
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
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class xbridge3_Creator_openHunterCommentInputView {
    public static IDLXBridgeMethod create() {
        return new AbstractC1062360ddv() { // from class: X.0ddp
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String string;
                final CommentRoot commentRoot;
                final FragmentActivity fragmentActivity;
                int iIntValue;
                Object obj;
                final InterfaceC1062380ddx params = (InterfaceC1062380ddx) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String scene = params.getScene();
                Map<String, Object> extra = params.getExtra();
                if (extra == null || (obj = extra.get("hotspot_id")) == null || (string = obj.toString()) == null) {
                    string = "";
                }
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
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final Ref.IntRef intRef = new Ref.IntRef();
                if (Intrinsics.areEqual(params.getScene(), "welfare")) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && ownerActivity != null) {
                        C1062460de5.LIZ = params;
                        C1062460de5.LIZIZ = callback;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, new Intent(ownerActivity, (Class<?>) CommentKeyboardBlankActivity.class));
                        return;
                    }
                    return;
                }
                Activity ownerActivity2 = bridgeContext.getOwnerActivity();
                if (!(ownerActivity2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) ownerActivity2) == null) {
                    return;
                }
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments);
                fragmentActivity.hashCode();
                AbstractC1055390dSg abstractC1055390dSg = new AbstractC1055390dSg() { // from class: X.0dIZ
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
                };
                CommentPublishScene commentPublishScene = CommentPublishScene.HYBRID;
                final CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, abstractC1055390dSg, commentPublishScene, fragmentActivity);
                if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                    commentInputManagerLLJLLIL.LJIILJJIL();
                    commentInputManagerLLJLLIL.LJIJI(commentPublishScene);
                } else if (Intrinsics.areEqual(params.getScene(), "danmaku")) {
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_emoji");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_keyboard");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_hint");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_checker");
                    intRef.element = 10;
                    commentInputManagerLLJLLIL.LIZLLL(7);
                    commentInputManagerLLJLLIL.LJIJI(commentPublishScene);
                    commentInputManagerLLJLLIL.LJIJ(intRef.element);
                    commentInputManagerLLJLLIL.LIZIZ("添加");
                } else if (Intrinsics.areEqual(params.getScene(), "welfare")) {
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_at");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_emoji");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_image");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_keyboard");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_hint");
                    commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_checker");
                    Number maxLength = params.getMaxLength();
                    if (maxLength != null) {
                        iIntValue = maxLength.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    intRef.element = iIntValue;
                    commentInputManagerLLJLLIL.LIZLLL(8);
                    commentInputManagerLLJLLIL.LJIJI(commentPublishScene);
                    commentInputManagerLLJLLIL.LJIJ(intRef.element);
                }
                commentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0ddy
                    @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                    public final void updateParam(CommentInputParam commentInputParam) {
                        if (commentInputParam != null) {
                            commentInputParam.setCustomKeyBoardTag(params.getScene());
                        }
                        String placeholder = params.getPlaceholder();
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
                        }
                        if (Intrinsics.areEqual(params.getScene(), "danmaku") && commentInputParam != null) {
                            InputContent inputContent = new InputContent();
                            InterfaceC1062380ddx interfaceC1062380ddx = params;
                            Editable.Factory factory = Editable.Factory.getInstance();
                            String defaultValue = interfaceC1062380ddx.getDefaultValue();
                            if (defaultValue != null) {
                                str = defaultValue;
                            }
                            inputContent.setText(factory.newEditable(str));
                            commentInputParam.setDefaultInputContent(inputContent);
                        }
                    }
                });
                commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0ddq
                    @Override // X.AbstractC1054300dQv
                    public final void LIZJ(PublishMobParam publishMobParam) {
                        booleanRef.element = true;
                    }

                    @Override // X.AbstractC1054300dQv
                    public final void LIZIZ(PublishMobParam param) throws JSONException {
                        String string2;
                        String string3;
                        Object obj2;
                        Object obj3;
                        Object obj4;
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                            Map<String, Object> extra2 = params.getExtra();
                            String string4 = null;
                            if (extra2 != null && (obj4 = extra2.get("refer_string")) != null) {
                                string2 = obj4.toString();
                            } else {
                                string2 = null;
                            }
                            param.LJIIJJI = string2;
                            Map<String, String> map = param.LJJZ;
                            JSONObject jSONObject = new JSONObject();
                            InterfaceC1062380ddx interfaceC1062380ddx = params;
                            Map<String, Object> extra3 = interfaceC1062380ddx.getExtra();
                            if (extra3 != null && (obj3 = extra3.get("keyword")) != null) {
                                string3 = obj3.toString();
                            } else {
                                string3 = null;
                            }
                            jSONObject.put("trending_topic", string3);
                            Map<String, Object> extra4 = interfaceC1062380ddx.getExtra();
                            if (extra4 != null && (obj2 = extra4.get("hotspot_id")) != null) {
                                string4 = obj2.toString();
                            }
                            jSONObject.put("ac_sentence_id", string4);
                            map.put("hotspot_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    }

                    @Override // X.AbstractC1054300dQv
                    public final void LJFF(CommentResponse commentResponse) throws JSONException {
                        String text;
                        JSONObject jSONObject;
                        String string2;
                        String jSONString;
                        String jSONString2;
                        if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                            DuxToast.showToast(fragmentActivity.getApplicationContext(), "发布成功", (Drawable) null);
                            Map<String, Object> extra2 = params.getExtra();
                            if (extra2 == null || (string2 = FormatExtensionKtKt.getString(extra2, "hotspot_id")) == null) {
                                string2 = "";
                            }
                            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hot_spot_keva_repo", 1);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("hotspot_search_publish_comments_");
                            sb.append(string2);
                            String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray(StringBuilderCache.release(sb), new String[0]);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("hotspot_search_publish_comments_");
                            sb2.append(string2);
                            String strRelease = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNull(stringArray);
                            Comment comment = commentResponse.comment;
                            if (comment != null) {
                                jSONString = FormatExtensionKtKt.toJSONString(comment);
                            } else {
                                jSONString = null;
                            }
                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray(strRelease, (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, jSONString));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("store keva, comments are ");
                            Comment comment2 = commentResponse.comment;
                            if (comment2 != null) {
                                jSONString2 = FormatExtensionKtKt.toJSONString(comment2);
                            } else {
                                jSONString2 = null;
                            }
                            sb3.append(ArraysKt___ArraysJvmKt.plus(stringArray, jSONString2));
                            StringBuilderCache.release(sb3);
                        }
                        CompletionBlock<InterfaceC1062400ddz> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062400ddz.class);
                        InterfaceC1062400ddz interfaceC1062400ddz = (InterfaceC1062400ddz) xBaseModelCreateXModel;
                        Comment comment3 = commentResponse.comment;
                        if (comment3 != null) {
                            text = comment3.getText();
                        } else {
                            text = null;
                        }
                        interfaceC1062400ddz.setResultText(text);
                        JSONObject jSONObject2 = new JSONObject();
                        Comment comment4 = commentResponse.comment;
                        if (comment4 != null) {
                            jSONObject = FormatExtensionKtKt.toJSONObject(comment4);
                        } else {
                            jSONObject = null;
                        }
                        jSONObject2.put("comment_model", jSONObject);
                        jSONObject2.put("comment_status", 0);
                        interfaceC1062400ddz.setExtra(BtmExtKt.toMap(jSONObject2));
                        interfaceC1062400ddz.setCloseMethod("confirm");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }

                    @Override // X.AbstractC1054300dQv
                    public final void LIZLLL(Exception exc, int i, Comment comment) throws JSONException {
                        String text;
                        JSONObject jSONObject;
                        CompletionBlock<InterfaceC1062400ddz> completionBlock = callback;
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
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                });
                final CommentRoot commentRoot2 = commentRoot;
                commentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0ddm
                    /* JADX WARN: Removed duplicated region for block: B:70:0x0167  */
                    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onClickPublishInternal(com.ss.android.ugc.aweme.comment.model.ClickPublishParams r23) throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 577
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1062270ddm.onClickPublishInternal(com.ss.android.ugc.aweme.comment.model.ClickPublishParams):void");
                    }

                    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                    public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) throws JSONException {
                        if (booleanRef.element) {
                            return;
                        }
                        CompletionBlock<InterfaceC1062400ddz> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062400ddz.class);
                        InterfaceC1062400ddz interfaceC1062400ddz = (InterfaceC1062400ddz) xBaseModelCreateXModel;
                        interfaceC1062400ddz.setResultText("");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("comment_status", 2);
                        interfaceC1062400ddz.setExtra(BtmExtKt.toMap(jSONObject));
                        interfaceC1062400ddz.setCloseMethod("mask");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }

                    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                    public final void LJ(boolean z, CommentMobParameters commentMobParameters) throws JSONException {
                        String string2;
                        String string3;
                        Object obj2;
                        Object obj3;
                        Object obj4;
                        if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Map<String, Object> extra2 = params.getExtra();
                            String string4 = null;
                            if (extra2 != null && (obj4 = extra2.get("refer_string")) != null) {
                                string2 = obj4.toString();
                            } else {
                                string2 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", string2);
                            eventMapBuilderNewBuilder.appendParam("enter_method", "click_text_bar");
                            eventMapBuilderNewBuilder.appendParam("comment_category", "original");
                            JSONObject jSONObject = new JSONObject();
                            InterfaceC1062380ddx interfaceC1062380ddx = params;
                            Map<String, Object> extra3 = interfaceC1062380ddx.getExtra();
                            if (extra3 != null && (obj3 = extra3.get("keyword")) != null) {
                                string3 = obj3.toString();
                            } else {
                                string3 = null;
                            }
                            jSONObject.put("trending_topic", string3);
                            Map<String, Object> extra4 = interfaceC1062380ddx.getExtra();
                            if (extra4 != null && (obj2 = extra4.get("hotspot_id")) != null) {
                                string4 = obj2.toString();
                            }
                            jSONObject.put("ac_sentence_id", string4);
                            eventMapBuilderNewBuilder.appendParam("hotspot_params", BtmExtKt.toMap(jSONObject));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hunter.jsbmethod.OpenHunterCommentInputViewMethod", "com.bytedance.ies.ugc.aweme.hunter.jsbmethod.OpenHunterCommentInputViewMethod$handle$1$3", "onKeyboardDialogShow", "(ZLcom/ss/android/ugc/aweme/comment/statistics/CommentMobParameters;)V", "0");
                        }
                    }
                });
                commentInputManagerLLJLLIL.build();
                commentInputManagerLLJLLIL.LJII(null, null, null);
            }
        };
    }
}
