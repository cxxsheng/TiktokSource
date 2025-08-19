package com.ss.android.ugc.aweme.im.bridge;

import X.C0FF8;
import X.C16LP;
import X.C16LQ;
import X.C16LR;
import X.C553401yz;
import X.ComponentCallbacks2C1729540v01;
import Y.ACallableS429S0100000_42;
import Y.AContinuationS192S0300000_42;
import android.app.Activity;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import java.util.List;
import kotlin.jvm.internal.ALambdaS118S0400000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareAwemeIMMethod extends C16LQ implements StatefulMethod {
    public long d;

    public static void LJ(C16LP c16lp, Aweme aweme) throws JSONException {
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = c16lp.toJSON().optJSONObject("imExtra");
        String aid = null;
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("track_data")) != null) {
            obj = jSONObjectOptJSONObject.get("enter_from");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(String.valueOf(obj), "coin_colllect_like")) {
            ICoinFriendDiggTaskService iCoinFriendDiggTaskServiceLJI = CoinFriendDiggTaskServiceImpl.LJI();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            iCoinFriendDiggTaskServiceLJI.LJFF(aid);
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Aweme awemeLIZ;
        C16LP params = (C16LP) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = System.currentTimeMillis();
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            awemeLIZ = ComponentCallbacks2C1729540v01.a.LIZ(params.getItemId());
        } else {
            awemeLIZ = AwemePreloadMemoryCacheModel.a.LIZ(params.getItemId());
        }
        if (awemeLIZ != null) {
            LIZLLL(params, awemeLIZ, callback);
        } else {
            Task.call(new ACallableS429S0100000_42(params, 9), ImThreadManager.LJFF()).continueWith(new AContinuationS192S0300000_42(this, params, callback, 1), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LIZLLL(final C16LP c16lp, final Aweme aweme, final CompletionBlock<C16LR> completionBlock) {
        String platform = c16lp.getPlatform();
        if (Intrinsics.areEqual(platform, "chat_merge")) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                SharePackage aweme2 = ShareProxyService.shareService().parseAweme(AppContextManager.INSTANCE.getApplicationContext(), aweme, 0, "im", "im");
                if (!AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(currentActivity, "", "click_shareim_button");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, null, 6, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, null, "not login", null);
                    return;
                }
                Bundle extras = aweme2.getExtras();
                JSONObject json = c16lp.toJSON();
                if (c16lp.getCustomToast() != null) {
                    extras.putBoolean("hideToast", true);
                }
                JSONObject jSONObjectOptJSONObject = json.optJSONObject("imExtra");
                if (jSONObjectOptJSONObject != null) {
                    extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                }
                IMProxy.get().getContactSelectPanelService().enterChooseContactForShareAwemeImMethod(7, currentActivity, aweme2, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod$doShareImAction$shareCallback$1
                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
                        Intrinsics.checkNotNullParameter(contractList, "contractList");
                        String customToast = c16lp.getCustomToast();
                        if (customToast != null) {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), customToast).show();
                        }
                    }
                }, new Callback() { // from class: X.16LO
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) throws JSONException {
                        RelationPanelData relationPanelData = (RelationPanelData) obj;
                        if (relationPanelData != null && relationPanelData.getShareStatus() == 1) {
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C16LR.class)), null, 2, null);
                            C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, null, null, null);
                            ShareAwemeIMMethod shareAwemeIMMethod = this;
                            C16LP c16lp2 = c16lp;
                            Aweme aweme3 = aweme;
                            shareAwemeIMMethod.getClass();
                            ShareAwemeIMMethod.LJ(c16lp2, aweme3);
                            return;
                        }
                        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, null, "CANCEL_CODE", null);
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -7, null, null, 6, null);
                    }
                });
                ShareUtilImpl.LJJJLIIL().recordLastShareType("chat_merge");
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(platform, "chat_content_text")) {
            return;
        }
        Number chatType = c16lp.getChatType();
        if (Intrinsics.areEqual((Object) chatType, (Object) 1)) {
            String uid = c16lp.getUid();
            String secUid = c16lp.getSecUid();
            if (uid != null && uid.length() > 0) {
                IMUser iMUser = new IMUser();
                iMUser.setUid(uid);
                LIZJ(c16lp, iMUser, aweme, completionBlock);
                return;
            } else {
                if (secUid != null && secUid.length() > 0) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZIZ = secUid;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ShareAwemeIMMethod-openFastReplyFragment";
                    IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS118S0400000_42(this, (ShareAwemeIMMethod) c16lp, (C16LP) aweme, (Aweme) completionBlock, (CompletionBlock<C16LR>) 1));
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "invalid uid and secUid", null, 4, null);
                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, null, "invalid uid and secUid", null);
                return;
            }
        }
        if (Intrinsics.areEqual((Object) chatType, (Object) 2)) {
            String cid = c16lp.getCid();
            if (StringUtilKt.isNotNullOrEmpty(cid)) {
                IMConversation iMConversation = new IMConversation();
                iMConversation.setConversationId(cid);
                LIZJ(c16lp, iMConversation, aweme, completionBlock);
                return;
            } else {
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "invalid cid", null, 4, null);
                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(c16lp.toJSON()), "invalid cid", null);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "unknown type", null, 4, null);
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(c16lp.toJSON()), "unknown type", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final X.C16LP r19, com.ss.android.ugc.aweme.im.service.model.IMContact r20, final com.ss.android.ugc.aweme.feed.model.Aweme r21, final com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.C16LR> r22) {
        /*
            r18 = this;
            r13 = r21
            int r1 = r13.getAwemeType()
            r0 = 2
            r7 = 0
            r2 = 0
            if (r1 != r0) goto Lde
            java.util.List r0 = r13.getImageInfos()
            java.util.List r1 = X.C0G0D.LIZ(r0)
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
            if (r0 != 0) goto Lf6
            java.lang.Object r0 = r1.get(r7)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r15 = r0.getLabelThumb()
        L23:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r2 = r0.getCurrentActivity()
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ldb
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            if (r2 == 0) goto Ldb
            com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod$openFastReplyFragmentInner$1$callback$1 r1 = new com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod$openFastReplyFragmentInner$1$callback$1
            r0 = r22
            r6 = r19
            r3 = r18
            r1.<init>()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            org.json.JSONObject r3 = r6.toJSON()
            java.lang.String r0 = "imExtra"
            org.json.JSONObject r0 = r3.optJSONObject(r0)
            if (r0 == 0) goto L69
            java.lang.String r3 = "track_data"
            org.json.JSONObject r4 = r0.optJSONObject(r3)
            if (r4 == 0) goto L69
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
            r5.put(r3, r0)
            java.lang.String r3 = "enter_from"
            java.lang.Object r0 = r4.get(r3)
            java.lang.String r0 = r0.toString()
            r5.put(r3, r0)
        L69:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r0 = r0.getShareService()
            X.0y58 r12 = new X.0y58
            java.lang.String r14 = r6.getChatName()
            java.lang.String r16 = "分享作品，并给 "
            java.lang.String r17 = " 捎句话"
            r12.<init>(r13, r14, r15, r16, r17)
            com.ss.android.ugc.aweme.im.service.model.UIParams r4 = r12.LIZIZ
            java.lang.Boolean r3 = r6.getHideQuickEmojiReply()
            if (r3 == 0) goto Ldc
            boolean r3 = r3.booleanValue()
        L8a:
            r8 = 1
            r3 = r3 ^ 1
            r4.setCanShowStaticEmoji(r3)
            com.ss.android.ugc.aweme.im.service.model.UIParams r4 = r12.LIZIZ
            java.lang.Boolean r3 = r6.getEnableClearBtn()
            if (r3 == 0) goto L9c
            boolean r7 = r3.booleanValue()
        L9c:
            r4.setCanShowClear(r7)
            com.ss.android.ugc.aweme.im.service.model.UIParams r4 = r12.LIZIZ
            java.lang.String r3 = r6.getDefaultContent()
            r4.setEditTextStr(r3)
            r12.LJFF = r5
            X.0var r5 = new X.0var
            com.ss.android.ugc.aweme.im.service.IIMService r3 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r3 = r3.getShareService()
            X.0v66 r4 = r3.LJZL(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r3 = 5
            r5.<init>(r4, r3)
            r12.LIZJ = r5
            java.lang.String r7 = r6.getChatName()
            X.0v61 r3 = new X.0v61
            r4 = 0
            r5 = 0
            java.lang.String r8 = "分享"
            java.lang.String r9 = "作品"
            r11 = 399(0x18f, float:5.59E-43)
            r6 = r5
            r10 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12.LIZLLL = r3
            r3 = r20
            r0.LJJLIIIJILLIZJL(r2, r12, r3, r1)
        Ldb:
            return
        Ldc:
            r3 = 0
            goto L8a
        Lde:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r13.getVideo()
            if (r0 == 0) goto Lea
            com.ss.android.ugc.aweme.base.model.UrlModel r15 = r0.getCover()
            if (r15 != 0) goto L23
        Lea:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r13.getVideo()
            if (r0 == 0) goto Lf6
            com.ss.android.ugc.aweme.base.model.UrlModel r15 = r0.getOriginCover()
            goto L23
        Lf6:
            r15 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod.LIZJ(X.16LP, com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void");
    }
}
