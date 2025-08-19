package com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.longpress;

import X.AbstractC1061690dcq;
import X.C1050970dLY;
import X.C1053000dOp;
import X.C1058970dYS;
import X.C1061950ddG;
import X.C1061960ddH;
import X.InterfaceC1052380dNp;
import X.InterfaceC1058960dYR;
import X.InterfaceC1061660dcn;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestKt;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.longpress.OpenHunterCommentLongPressPanelMethod;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelCustomParam;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelScene;
import com.ss.android.ugc.aweme.comment.param.CustomData;
import com.ss.android.ugc.aweme.comment.param.CustomItem;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class OpenHunterCommentLongPressPanelMethod extends AbstractC1061690dcq {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(19));

    public static String LIZ(InterfaceC1061660dcn interfaceC1061660dcn) {
        Map<String, Object> businessParams = interfaceC1061660dcn.getBusinessParams();
        Object obj = null;
        if (businessParams == null || businessParams.get("containerID") == null) {
            return null;
        }
        Map<String, Object> businessParams2 = interfaceC1061660dcn.getBusinessParams();
        if (businessParams2 != null) {
            obj = businessParams2.get("containerID");
        }
        return String.valueOf(obj);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Object objFromJson;
        Object objFromJson2;
        Object objFromJson3;
        User user;
        String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        CommentLongPanelCustomParam commentLongPanelCustomParam;
        Object obj;
        String string2;
        Object obj2;
        JSONObject jSONObject;
        Object obj3;
        Object objFromJson4;
        final InterfaceC1061660dcn params = (InterfaceC1061660dcn) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null) {
            Map<String, Object> commentModel = params.getCommentModel();
            if (commentModel != null) {
                try {
                    GsonBuilder gsonBuilder = new GsonBuilder();
                    gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                    objFromJson = gsonBuilder.create().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(commentModel)), Comment.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.com4.lon14.ope31", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentJsbUtils-");
                    sb.append(Comment.class);
                    StringBuilderCache.release(sb);
                    e.getMessage();
                }
            } else {
                objFromJson = null;
            }
            final Comment comment = (Comment) objFromJson;
            if (comment != null) {
                Map<String, Object> awemeInfo = params.getCommentGroupData().getAwemeInfo();
                if (awemeInfo != null) {
                    try {
                        GsonBuilder gsonBuilder2 = new GsonBuilder();
                        gsonBuilder2.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                        objFromJson2 = gsonBuilder2.create().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(awemeInfo)), Aweme.class);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.jsb.com4.lon14.ope31", "h", "java/lang/Exception", ProfileManager.VERSION);
                        Aweme.class.toString();
                        e2.getMessage();
                    }
                } else {
                    objFromJson2 = null;
                }
                try {
                    objFromJson3 = new Gson().fromJson(params.getCustomItem(), new TypeToken<List<? extends List<? extends CustomItem>>>() { // from class: X.0dZq
                    }.getType());
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.hu.jsb.com4.lon14.ope31", "h", "java/lang/Exception", ProfileManager.VERSION);
                    e3.getMessage();
                    objFromJson3 = null;
                }
                CustomData customData = new CustomData();
                customData.setCustomItem((List) objFromJson3);
                List<List<CustomItem>> customItem = customData.getCustomItem();
                if (customItem != null) {
                    Iterator<T> it = customItem.iterator();
                    while (it.hasNext()) {
                        for (CustomItem customItem2 : (List) it.next()) {
                            if (customItem2.getIconUrl() != null) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) customItem2.getIconUrl());
                                lightenImageRequestBuilderLoad.LIZLLL = ownerActivity;
                                lightenImageRequestBuilderLoad.loadBitmap();
                            }
                        }
                    }
                }
                InterfaceC1058960dYR interfaceC1058960dYR = (InterfaceC1058960dYR) this.d.getValue();
                String itemID = params.getCommentGroupData().getItemID();
                String string3 = params.getServiceID().toString();
                String enterFrom = params.getTrackParams().getEnterFrom();
                if (!Intrinsics.areEqual(params.getServiceID().toString(), "0") || objFromJson2 == null) {
                    objFromJson2 = null;
                }
                if (params.getCommentGroupData().getAuthor() != null) {
                    Map<String, Object> author = params.getCommentGroupData().getAuthor();
                    if (author != null) {
                        try {
                            GsonBuilder gsonBuilder3 = new GsonBuilder();
                            gsonBuilder3.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                            objFromJson4 = gsonBuilder3.create().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(author)), User.class);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.hu.jsb.com4.lon14.ope31", "ggraut2", "java/lang/Exception", ProfileManager.VERSION);
                            User.class.toString();
                            e4.getMessage();
                        }
                        user = (User) objFromJson4;
                    } else {
                        objFromJson4 = null;
                        user = (User) objFromJson4;
                    }
                } else {
                    user = null;
                }
                Pair[] pairArr = new Pair[3];
                Map<String, Object> businessParams = params.getBusinessParams();
                String str = "";
                if (businessParams == null || (obj3 = businessParams.get("shareCommentType")) == null || (string = obj3.toString()) == null) {
                    string = "";
                }
                pairArr[0] = TuplesKt.to("share_comment_type", string);
                Map<String, Object> businessParams2 = params.getBusinessParams();
                if (businessParams2 == null || (obj2 = businessParams2.get("yszCoverUrl")) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(obj2)) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                pairArr[1] = TuplesKt.to("ysz_cover_url", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                Map<String, Object> businessParams3 = params.getBusinessParams();
                if (businessParams3 != null && (obj = businessParams3.get("jumpUrl")) != null && (string2 = obj.toString()) != null) {
                    str = string2;
                }
                pairArr[2] = TuplesKt.to("jump_url", str);
                BravoConfig bravoConfig = new BravoConfig(string3, itemID, enterFrom, user, objFromJson2, null, MapsKt__MapsKt.mapOf(pairArr), 32);
                CommentListScene commentListScene = CommentListScene.HYBRID;
                List<String> configItem = params.getConfigItem();
                if (objFromJson3 == null) {
                    commentLongPanelCustomParam = null;
                } else {
                    commentLongPanelCustomParam = new CommentLongPanelCustomParam(CommentLongPanelScene.JSB, customData);
                }
                C1058970dYS c1058970dYSLIZIZ = interfaceC1058960dYR.LIZ(bravoConfig, new BravoCommengLongPanelConfig(-1, commentListScene, comment, configItem, commentLongPanelCustomParam, PrefetchRequestKt.toStringMap(params.getTrackParams().getExtraParams())), new ALambdaS247S0300000_24(comment, this, params, 0)).LIZIZ();
                Function4<String, String, Integer, CommentActionParams, Unit> function4 = new Function4<String, String, Integer, CommentActionParams, Unit>() { // from class: com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.longpress.OpenHunterCommentLongPressPanelMethod.handle.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3, Integer num, CommentActionParams commentActionParams) {
                        CommentLongPanelScene scene;
                        FragmentActivity fragmentActivity;
                        Object obj4;
                        String tag = str2;
                        String str4 = str3;
                        num.intValue();
                        CommentActionParams actionParams = commentActionParams;
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                        final OpenHunterCommentLongPressPanelMethod openHunterCommentLongPressPanelMethod = OpenHunterCommentLongPressPanelMethod.this;
                        Activity activity = ownerActivity;
                        Comment comment2 = comment;
                        final InterfaceC1061660dcn interfaceC1061660dcn = params;
                        openHunterCommentLongPressPanelMethod.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CommentLongPanel#ActionClick: scene = ");
                        CommentLongPanelCustomParam commentLongPanelCustomParam2 = actionParams.LJIJI;
                        String string4 = null;
                        if (commentLongPanelCustomParam2 != null) {
                            scene = commentLongPanelCustomParam2.getScene();
                        } else {
                            scene = null;
                        }
                        sb2.append(scene);
                        sb2.append(", enter_from = ");
                        sb2.append(actionParams.LJIIIZ);
                        sb2.append(", tag = ");
                        sb2.append(tag);
                        sb2.append(", commonId = ");
                        sb2.append(str4);
                        C1053000dOp.LJI(StringBuilderCache.release(sb2));
                        if (Intrinsics.areEqual(tag, "delete")) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_comment", PrefetchRequestKt.toStringMap(interfaceC1061660dcn.getTrackParams().getExtraParams()), "com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.longpress.OpenHunterCommentLongPressPanelMethod", "com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.longpress.OpenHunterCommentLongPressPanelMethod", "onItemClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/CommentActionParams;Landroid/app/Activity;Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/bytedance/ies/ugc/aweme/hunter/jsbmethod/comment/longpress/AbsOpenHunterCommentLongPressPanelMethodIDL$OpenHunterCommentLongPressPanelParamModel;)V", "0");
                            Map<String, Object> businessParams4 = interfaceC1061660dcn.getBusinessParams();
                            if (businessParams4 != null && (obj4 = businessParams4.get("interceptDeleteAction")) != null) {
                                string4 = obj4.toString();
                            }
                            if (Intrinsics.areEqual(string4, "true")) {
                                C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "willDelete", interfaceC1061660dcn.getCommentGroupData().getItemID(), null, comment2.getCid(), null, OpenHunterCommentLongPressPanelMethod.LIZ(interfaceC1061660dcn), null, null, null, null, 1960));
                            } else if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                                CommentService.LIZ.getClass();
                                CommentServiceImpl.LLLL().LJIIL(fragmentActivity, comment2, new InterfaceC1052380dNp() { // from class: X.0dcg
                                    @Override // X.InterfaceC1052380dNp
                                    public final void S6() {
                                        String itemID2 = interfaceC1061660dcn.getCommentGroupData().getItemID();
                                        OpenHunterCommentLongPressPanelMethod openHunterCommentLongPressPanelMethod2 = openHunterCommentLongPressPanelMethod;
                                        InterfaceC1061660dcn interfaceC1061660dcn2 = interfaceC1061660dcn;
                                        openHunterCommentLongPressPanelMethod2.getClass();
                                        C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "delete", itemID2, "failed", null, null, OpenHunterCommentLongPressPanelMethod.LIZ(interfaceC1061660dcn2), null, null, null, null, 1968));
                                    }

                                    @Override // X.InterfaceC1052380dNp
                                    public final void R6(String str5) {
                                        String itemID2 = interfaceC1061660dcn.getCommentGroupData().getItemID();
                                        OpenHunterCommentLongPressPanelMethod openHunterCommentLongPressPanelMethod2 = openHunterCommentLongPressPanelMethod;
                                        InterfaceC1061660dcn interfaceC1061660dcn2 = interfaceC1061660dcn;
                                        openHunterCommentLongPressPanelMethod2.getClass();
                                        C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "delete", itemID2, "success", str5, null, OpenHunterCommentLongPressPanelMethod.LIZ(interfaceC1061660dcn2), null, null, null, null, 1952));
                                    }
                                }, new C1050970dLY(comment2.getAwemeId(), interfaceC1061660dcn.getTrackParams().getEnterFrom(), -1));
                            }
                        } else if (Intrinsics.areEqual(tag, "common")) {
                            C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "customItemClick", interfaceC1061660dcn.getCommentGroupData().getItemID(), null, comment2.getCid(), null, OpenHunterCommentLongPressPanelMethod.LIZ(interfaceC1061660dcn), str4, null, null, null, 1832));
                        }
                        return Unit.INSTANCE;
                    }
                };
                c1058970dYSLIZIZ.getClass();
                c1058970dYSLIZIZ.LIZIZ = function4;
                c1058970dYSLIZIZ.LIZLLL = new ALambdaS247S0300000_24(comment, this, params, 1);
            }
        }
    }
}
