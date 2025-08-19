package com.bytedance.xbridge.cn.gen;

import X.AbstractC1062370ddw;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.OpenHunterCommentPanelSettings;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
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
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class xbridge3_Creator_openHunterCommentPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1062370ddw() { // from class: X.0ddo
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String string;
                final CommentRoot commentRoot;
                final FragmentActivity fragmentActivity;
                Fragment fragment;
                int iIntValue;
                Object next;
                final InterfaceC1062350ddu params = (InterfaceC1062350ddu) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String scene = params.getScene();
                Object obj = params.getExtra().get("hotspot_id");
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                if (Intrinsics.areEqual(scene, "hotspot")) {
                    HotSpotPageInputGroupData hotSpotPageInputGroupData = new HotSpotPageInputGroupData(string, "");
                    if (hotSpotPageInputGroupData.getGroupId().length() == 0) {
                        commentRoot = null;
                    } else {
                        commentRoot = new CommentRoot(hotSpotPageInputGroupData.getGroupId(), "101");
                        commentRoot.setGroupData(hotSpotPageInputGroupData);
                        commentRoot.setGroupDataAccessor(hotSpotPageInputGroupData.createGroupDataAccessor());
                    }
                } else {
                    C1062440de3 c1062440de3 = new C1062440de3(scene);
                    commentRoot = new CommentRoot(c1062440de3.getGroupId(), "1501");
                    commentRoot.setGroupData(c1062440de3);
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final Ref.IntRef intRef = new Ref.IntRef();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    if (((Boolean) OpenHunterCommentPanelSettings.LIZ.getValue()).booleanValue()) {
                        List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
                        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                        Iterator<T> it = fragments.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (!(next instanceof KeyboardFragment)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        fragment = (Fragment) next;
                    } else {
                        List<Fragment> fragments2 = fragmentActivity.getSupportFragmentManager().getFragments();
                        Intrinsics.checkNotNullExpressionValue(fragments2, "getFragments(...)");
                        fragment = (Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments2);
                    }
                    fragmentActivity.hashCode();
                    final CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dIa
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
                    }, CommentPublishScene.HYBRID, fragmentActivity);
                    if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                        commentInputManagerLLJLLIL.LJIILJJIL();
                    } else if (Intrinsics.areEqual(params.getScene(), "danmaku")) {
                        commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_emoji");
                        commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_keyboard");
                        commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_hint");
                        commentInputManagerLLJLLIL.LJIIJ(null, "commentInputManager_checker");
                        intRef.element = 10;
                        commentInputManagerLLJLLIL.LIZLLL(7);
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
                        commentInputManagerLLJLLIL.LJIJ(intRef.element);
                    }
                    commentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0ddt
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
                            if (Intrinsics.areEqual(params.getScene(), "danmaku")) {
                                if (commentInputParam != null) {
                                    InputContent inputContent = new InputContent();
                                    InterfaceC1062350ddu interfaceC1062350ddu = params;
                                    Editable.Factory factory = Editable.Factory.getInstance();
                                    String defaultValue = interfaceC1062350ddu.getDefaultValue();
                                    if (defaultValue != null) {
                                        str = defaultValue;
                                    }
                                    inputContent.setText(factory.newEditable(str));
                                    commentInputParam.setDefaultInputContent(inputContent);
                                } else {
                                    return;
                                }
                            } else if (commentInputParam == null) {
                                return;
                            }
                            C1054510dRG c1054510dRG = commentInputParam.LJFF;
                            if (c1054510dRG != null) {
                                final InterfaceC1062350ddu interfaceC1062350ddu2 = params;
                                c1054510dRG.LIZ(new InterfaceC1051350dMA() { // from class: X.0de2
                                    @Override // X.InterfaceC1051350dMA
                                    public final InterfaceC1051350dMA SE() {
                                        return null;
                                    }

                                    @Override // X.InterfaceC1051350dMA
                                    public final ITrackContext mh() {
                                        return null;
                                    }

                                    @Override // X.InterfaceC1051350dMA
                                    public final InterfaceC1051350dMA referrerTrackNode() {
                                        return null;
                                    }

                                    @Override // X.InterfaceC1051350dMA
                                    public final void nh(C03B7 trackParams, String eventName) {
                                        Map map;
                                        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
                                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        Object obj2 = interfaceC1062350ddu2.getExtra().get("log_extra");
                                        if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                trackParams.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    });
                    commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0ddr
                        @Override // X.AbstractC1054300dQv
                        public final void LIZJ(PublishMobParam publishMobParam) {
                            booleanRef.element = true;
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZIZ(PublishMobParam param) {
                            String string2;
                            Intrinsics.checkNotNullParameter(param, "param");
                            if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                                Object obj2 = params.getExtra().get("refer_string");
                                if (obj2 != null) {
                                    string2 = obj2.toString();
                                } else {
                                    string2 = null;
                                }
                                param.LJIIJJI = string2;
                            }
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LJFF(CommentResponse commentResponse) throws JSONException {
                            String text;
                            JSONObject jSONObject;
                            String jSONString;
                            String jSONString2;
                            if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                                DuxToast.showToast(fragmentActivity.getApplicationContext(), "发布成功", (Drawable) null);
                                String string2 = FormatExtensionKtKt.getString(params.getExtra(), "hotspot_id");
                                if (string2 == null) {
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
                            CompletionBlock<InterfaceC1062410de0> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062410de0.class);
                            InterfaceC1062410de0 interfaceC1062410de0 = (InterfaceC1062410de0) xBaseModelCreateXModel;
                            Comment comment3 = commentResponse.comment;
                            if (comment3 != null) {
                                text = comment3.getText();
                            } else {
                                text = null;
                            }
                            interfaceC1062410de0.setResultText(text);
                            JSONObject jSONObject2 = new JSONObject();
                            Comment comment4 = commentResponse.comment;
                            if (comment4 != null) {
                                jSONObject = FormatExtensionKtKt.toJSONObject(comment4);
                            } else {
                                jSONObject = null;
                            }
                            jSONObject2.put("comment_model", jSONObject);
                            jSONObject2.put("comment_status", 0);
                            interfaceC1062410de0.setExtra(BtmExtKt.toMap(jSONObject2));
                            interfaceC1062410de0.setCloseMethod("confirm");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZLLL(Exception exc, int i, Comment comment) throws JSONException {
                            String text;
                            JSONObject jSONObject;
                            CompletionBlock<InterfaceC1062410de0> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062410de0.class);
                            InterfaceC1062410de0 interfaceC1062410de0 = (InterfaceC1062410de0) xBaseModelCreateXModel;
                            if (comment != null) {
                                text = comment.getText();
                            } else {
                                text = null;
                            }
                            interfaceC1062410de0.setResultText(text);
                            JSONObject jSONObject2 = new JSONObject();
                            if (comment != null) {
                                jSONObject = FormatExtensionKtKt.toJSONObject(comment);
                            } else {
                                jSONObject = null;
                            }
                            jSONObject2.put("comment_model", jSONObject);
                            jSONObject2.put("comment_status", 1);
                            interfaceC1062410de0.setExtra(BtmExtKt.toMap(jSONObject2));
                            interfaceC1062410de0.setCloseMethod("confirm");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    });
                    commentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0ddl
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
                            throw new UnsupportedOperationException("Method not decompiled: X.C1062260ddl.onClickPublishInternal(com.ss.android.ugc.aweme.comment.model.ClickPublishParams):void");
                        }

                        @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                        public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) throws JSONException {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("eventName", "keyboard");
                            jSONObject.put("extraParams", new JSONObject().put("state", "dismissed"));
                            EventCenter.enqueueEvent(new Event("commentPanelJSBEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                            if (booleanRef.element) {
                                return;
                            }
                            CompletionBlock<InterfaceC1062410de0> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1062410de0.class);
                            InterfaceC1062410de0 interfaceC1062410de0 = (InterfaceC1062410de0) xBaseModelCreateXModel;
                            interfaceC1062410de0.setResultText("");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("comment_status", 2);
                            interfaceC1062410de0.setExtra(BtmExtKt.toMap(jSONObject2));
                            interfaceC1062410de0.setCloseMethod("mask");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                        public final void LJ(boolean z, CommentMobParameters commentMobParameters) throws JSONException {
                            Map map;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("eventName", "keyboard");
                            jSONObject.put("extraParams", new JSONObject().put("state", "shown"));
                            EventCenter.enqueueEvent(new Event("commentPanelJSBEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                            if (Intrinsics.areEqual(params.getScene(), "hotspot")) {
                                Object obj2 = params.getExtra().get("log_extra");
                                String string2 = null;
                                if (obj2 instanceof Map) {
                                    map = (Map) obj2;
                                } else {
                                    map = null;
                                }
                                C1062290ddo c1062290ddo = this.LIZ;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                Object obj3 = params.getExtra().get("refer_string");
                                if (obj3 != null) {
                                    string2 = obj3.toString();
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_from", string2);
                                eventMapBuilderNewBuilder.appendParam("enter_method", "click_text_bar");
                                eventMapBuilderNewBuilder.appendParam("comment_category", "original");
                                c1062290ddo.getClass();
                                if (map != null) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                                    }
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hunter.jsbmethod.OpenHunterCommentPanelMethod", "com.bytedance.ies.ugc.aweme.hunter.jsbmethod.OpenHunterCommentPanelMethod$handle$1$3", "onKeyboardDialogShow", "(ZLcom/ss/android/ugc/aweme/comment/statistics/CommentMobParameters;)V", "0");
                            }
                        }
                    });
                    commentInputManagerLLJLLIL.build();
                    commentInputManagerLLJLLIL.LJII(null, null, null);
                }
            }
        };
    }
}
