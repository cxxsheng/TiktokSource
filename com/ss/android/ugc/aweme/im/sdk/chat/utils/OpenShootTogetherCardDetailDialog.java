package com.ss.android.ugc.aweme.im.sdk.chat.utils;

import X.C0MLN;
import X.C1723450uqC;
import X.C1731240v2l;
import X.C1732430v4g;
import X.C1745320vPT;
import X.C1754270vdu;
import X.C20433414qf;
import X.C500380Jd3;
import X.C532290KnQ;
import X.C569710MFy;
import X.C569790MGg;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS23S1500000_13;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class OpenShootTogetherCardDetailDialog implements IRouteAction {
    public static final C569710MFy Companion = new Object() { // from class: X.0MFy
    };

    public final void showInvalidToast(Context context) {
        if (context != null) {
            DuxToast.showText(context, R.string.__res_0x7f114ab3);
        }
    }

    private final void jumpToDuosan(Context context, String str) {
        if (context != null && str != null && str.length() != 0) {
            SmartRouter.buildRoute(context, str).open();
        }
    }

    public final void remindFriendToParticipate(Message message, C0MLN c0mln) {
        String conversationId;
        boolean zIsGroupChat;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null) {
            zIsGroupChat = conversationLJII.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        if (c0mln != null) {
            c0mln.LIZJ(message, true);
        }
        if (zIsGroupChat && c0mln != null) {
            c0mln.LIZ();
        }
    }

    public final void goFeed(Message message, Context context) {
        Activity validTopActivity;
        if (!(context instanceof FragmentActivity) || (validTopActivity = (Activity) context) == null) {
            validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || validTopActivity == null) {
                return;
            }
        }
        if (RipsDslKt.getRipsService(validTopActivity, ListLogicApi.class, RipsScene.ChatRoom) == null) {
            return;
        }
        SessionInfo sessionInfoLJIJI = ChatRoomExternalServiceImpl.LIZIZ().LJIJI(validTopActivity);
        if (sessionInfoLJIJI == null) {
            IMLog.LIZJ("sessionInfo=null");
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1732430v4g.LIZLLL(null, ActivityStack.getTopActivity(), message, String.valueOf(message.getMsgId()), true, C532290KnQ.LIZ(conversationId, false, false), sessionInfoLJIJI, CollectionsKt__CollectionsKt.arrayListOf(message), null, false, false, null, null);
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) {
        final C0MLN c0mln;
        boolean z;
        if (context != null) {
            c0mln = (C0MLN) InjectionViewModelKt.LIZIZ(context, "long_click_data_provider");
        } else {
            c0mln = null;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("cid");
        final String queryParameter2 = uri.getQueryParameter("message_id");
        uri.getQueryParameter("client_message_id");
        final String queryParameter3 = uri.getQueryParameter("enable_media_browser");
        final String queryParameter4 = Uri.parse(str).getQueryParameter("enter_from");
        final String queryParameter5 = Uri.parse(str).getQueryParameter("enter_method");
        String queryParameter6 = uri.getQueryParameter("to_new_photo_detail");
        if (queryParameter6 == null) {
            queryParameter6 = "0";
        }
        final boolean zAreEqual = Intrinsics.areEqual(queryParameter6, ProfileManager.VERSION);
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (ShootTogetherHelper.LJIIIIZZ(true)) {
            IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "chat_mix_photo_detail, isActivityInvalid = false return", null);
            return Boolean.FALSE;
        }
        if (queryParameter != null && queryParameter2 != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(queryParameter);
            if (conversationLJII != null) {
                if (conversationLJII.isGroupChat()) {
                    z = true;
                } else {
                    z = false;
                }
                if (ShootTogetherHelper.LJIIJ(queryParameter, z, true, true)) {
                    C1745320vPT.LIZ().LJFF(DataTransferHelperKt.LJFF(queryParameter2), conversationLJII, new IRequestListener<Message>() { // from class: X.0Lr8
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            this.a.showInvalidToast(context);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
                        
                            if (r1 != null) goto L30;
                         */
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onSuccess(com.bytedance.im.core.model.Message r13) {
                            /*
                                r12 = this;
                                com.bytedance.im.core.model.Message r13 = (com.bytedance.im.core.model.Message) r13
                                if (r13 == 0) goto Le2
                                java.lang.String r4 = r3
                                com.ss.android.ugc.aweme.im.sdk.chat.utils.OpenShootTogetherCardDetailDialog r6 = r12.a
                                android.content.Context r5 = r2
                                boolean r11 = r4
                                java.lang.String r8 = r5
                                X.0MLN r10 = r6
                                java.lang.String r9 = r7
                                java.lang.String r7 = r8
                                boolean r0 = r13.isRecalled()
                                r1 = 0
                                if (r0 != 0) goto La5
                                boolean r0 = r13.isDeleted()
                                if (r0 != 0) goto La5
                                boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r13)
                                if (r0 != 0) goto La5
                                com.ss.android.ugc.aweme.im.internal.IChatRoomService r2 = X.C1754270vdu.LIZIZ()
                                r0 = 1
                                com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r2.LJLIL(r13, r0)
                                boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent
                                if (r0 == 0) goto L37
                                r1 = r2
                                com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent) r1
                            L37:
                                r4 = 2131839666(0x7f114ab2, float:1.931259E38)
                                java.lang.String r3 = "1"
                                r2 = 3
                                if (r11 == 0) goto L63
                                if (r1 == 0) goto La1
                                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent
                                if (r0 == 0) goto L65
                                com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent) r1
                                java.lang.Integer r0 = r1.getMixPhotosStatus()
                                if (r0 == 0) goto L99
                                int r0 = r0.intValue()
                                if (r0 != r2) goto L99
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
                                if (r0 == 0) goto L5d
                                r6.goFeed(r13, r5)
                            L5c:
                                return
                            L5d:
                                if (r5 == 0) goto L5c
                                com.bytedance.dux.toast.DuxToast.showText(r5, r4)
                                return
                            L63:
                                if (r1 == 0) goto La1
                            L65:
                                java.lang.Integer r1 = r1.getMixPhotosStatus()
                                if (r1 == 0) goto L9d
                                int r0 = r1.intValue()
                                if (r0 != 0) goto L83
                                X.0LnQ r0 = com.ss.android.ugc.aweme.im.sdk.chat.view.IMShootTogetherCardDetailDialog.Companion
                                if (r9 != 0) goto L77
                                java.lang.String r9 = "chat"
                            L77:
                                if (r7 != 0) goto L7b
                                java.lang.String r7 = "click_chat_notice"
                            L7b:
                                r0.getClass()
                                r0 = 0
                                X.C557770LnQ.LIZIZ(r13, r9, r7, r0)
                                return
                            L83:
                                int r0 = r1.intValue()
                                if (r0 != r2) goto L9d
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
                                if (r0 == 0) goto L93
                                r6.goFeed(r13, r5)
                                return
                            L93:
                                if (r5 == 0) goto L5c
                                com.bytedance.dux.toast.DuxToast.showText(r5, r4)
                                return
                            L99:
                                r6.toNewPhotoDetail(r5, r13, r1, r10)
                                return
                            L9d:
                                r6.showInvalidToast(r5)
                                return
                            La1:
                                r6.showInvalidToast(r5)
                                return
                            La5:
                                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHOOT_TOGETHER
                                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "chat_mix_photo_detail, msgId: "
                                r2.append(r0)
                                r2.append(r4)
                                java.lang.String r0 = " invalid since isRecalled = "
                                r2.append(r0)
                                boolean r0 = r13.isRecalled()
                                r2.append(r0)
                                java.lang.String r0 = ", isDeleted = "
                                r2.append(r0)
                                boolean r0 = r13.isDeleted()
                                r2.append(r0)
                                java.lang.String r0 = ", needCracking = "
                                r2.append(r0)
                                boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r13)
                                r2.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r1)
                                r6.showInvalidToast(r5)
                                return
                            Le2:
                                com.ss.android.ugc.aweme.im.sdk.chat.utils.OpenShootTogetherCardDetailDialog r1 = r12.a
                                android.content.Context r0 = r2
                                r1.showInvalidToast(r0)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C560070Lr8.onSuccess(java.lang.Object):void");
                        }
                    });
                    return Boolean.TRUE;
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chat_mix_photo_detail, isChatAvailable = false return, url = ");
            sb.append(uri);
            sb.append(", conversation = ");
            sb.append(conversationLJII);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return Boolean.FALSE;
        }
        showInvalidToast(context);
        return Boolean.FALSE;
    }

    public final void shareShootCardToFriend(Context context, Message message, NewShootTogetherContent newShootTogetherContent, C0MLN c0mln) {
        if (context instanceof FragmentActivity) {
            C1754270vdu.LJFF().LJJJIL((Activity) context);
            ImTask.callInBackground("NewShootTogetherViewHolder_shareShootCardToFriend", new Callable() { // from class: X.0MFw
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1754270vdu.LJFF().LJJJ();
                    return Unit.INSTANCE;
                }
            });
            C1731240v2l.LJFF(context, newShootTogetherContent, message, null, "click_group_photo_detail", 8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog] */
    public final void toNewPhotoDetail(final Context context, final Message message, final NewShootTogetherContent newShootTogetherContent, final C0MLN c0mln) {
        String jumpSchema;
        if (context != null && (context instanceof FragmentActivity)) {
            StyleInfo styleInfo = newShootTogetherContent.getStyleInfo();
            if (styleInfo != null && styleInfo.showDuoShan()) {
                StyleInfo styleInfo2 = newShootTogetherContent.getStyleInfo();
                String jumpSchema2 = null;
                if (styleInfo2 != null) {
                    jumpSchema = styleInfo2.getJumpSchema();
                } else {
                    jumpSchema = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(jumpSchema) && PlatformAbility.LIZIZ.getApplication().getAppId() != 1349) {
                    StyleInfo styleInfo3 = newShootTogetherContent.getStyleInfo();
                    if (styleInfo3 != null) {
                        jumpSchema2 = styleInfo3.getJumpSchema();
                    }
                    jumpToDuosan(context, jumpSchema2);
                    return;
                }
            }
            String strLIZ = C500380Jd3.LIZ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            IExternalSTService.AIPhotoDetailParticipateParams aIPhotoDetailParticipateParamsLIZ = NewShootTogetherHelper.LIZ(context, message, newShootTogetherContent, "chat", "click_chat_notice", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.utils.OpenShootTogetherCardDetailDialog$toNewPhotoDetail$param$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.shareShootCardToFriend(context, message, newShootTogetherContent, c0mln);
                    return Unit.INSTANCE;
                }
            }, new ALambdaS23S1500000_13(this, (OpenShootTogetherCardDetailDialog) context, (Context) message, (Message) newShootTogetherContent, (NewShootTogetherContent) strLIZ, (String) objectRef, (Ref.ObjectRef<IMNewShootTogetherDetailDialog>) 1), new ALambdaS287S0300000_13(this, message, c0mln, 12), null);
            if (aIPhotoDetailParticipateParamsLIZ == null) {
                return;
            }
            IMNewShootTogetherDetailDialog.Companion.getClass();
            objectRef.element = C569790MGg.LIZ((FragmentActivity) context, aIPhotoDetailParticipateParamsLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void joinShoot(android.content.Context r8, com.bytedance.im.core.model.Message r9, com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11, boolean r12, java.lang.String r13, kotlin.Triple<com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct, com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse, com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse> r14) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.fragment.app.FragmentActivity
            if (r0 != 0) goto L5
            return
        L5:
            androidx.fragment.app.FragmentActivity r8 = (androidx.fragment.app.FragmentActivity) r8
            java.lang.Long r0 = r10.getPlayID()
            if (r0 == 0) goto Le9
            java.lang.Long r0 = r10.getPlayID()
            if (r0 == 0) goto L1d
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Le9
        L1d:
            java.lang.Long r5 = r10.getPlayID()
        L21:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r4 = 0
            r2 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r4, r2, r4)
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            boolean r6 = r0.isSupportMultiLoraPortraitManager()
            if (r12 == 0) goto L4a
            if (r6 != 0) goto L4a
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHOOT_TOGETHER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "rejoin failed, supportMultiLora = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r4)
        L4a:
            X.0MHB r3 = new X.0MHB
            r3.<init>(r8)
            java.lang.String r0 = "chat"
            r3.LIZIZ = r0
            java.lang.String r0 = "click_chat_notice"
            r3.LIZJ = r0
            java.lang.String r0 = r9.getConversationId()
            r3.LJ = r0
            com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem r1 = new com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem
            r1.<init>()
            java.lang.String r0 = r10.getMixStyle()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.setStyleId(r0)
            java.lang.Integer r0 = r10.getPlayProgressDenominator()
            if (r0 == 0) goto L7a
            int r0 = r0.intValue()
            r1.setMemberCount(r0)
        L7a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo r0 = r10.getStyleInfo()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getStyleType()
            if (r0 == 0) goto L8a
            int r2 = X.C0G0H.LIZ(r0)
        L8a:
            r1.setType(r2)
            r3.LJFF = r1
            if (r14 == 0) goto Lab
            java.lang.Object r2 = r14.getThird()
            if (r2 == 0) goto L9e
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LJIILLIIL
            java.lang.String r0 = "lora_model_list_info"
            r1.put(r0, r2)
        L9e:
            java.lang.Object r2 = r14.getFirst()
            if (r2 == 0) goto Lab
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LJIILLIIL
            java.lang.String r0 = "lora_default_model_info"
            r1.put(r0, r2)
        Lab:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r3.LIZLLL = r13
            r3.LJIIJJI = r5
            java.lang.Object r1 = r9.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent) r1
            if (r1 == 0) goto Le7
            java.lang.String r0 = r1.getMixStyle()
        Lc4:
            r3.LJIILIIL = r0
            if (r1 == 0) goto Le4
            java.lang.String r0 = r1.getLoraTaskId()
        Lcc:
            r3.LJIIIIZZ = r0
            if (r1 == 0) goto Ld4
            java.lang.Integer r4 = r1.getPlayProgressDenominator()
        Ld4:
            r3.LJIIL = r4
            X.0CWx r1 = new X.0CWx
            r1.<init>(r12, r11)
            X.0MHN r0 = new X.0MHN
            r0.<init>(r3, r1)
            r0.LIZLLL()
            return
        Le4:
            r0 = r4
            goto Lcc
        Le6:
            r1 = r4
        Le7:
            r0 = r4
            goto Lc4
        Le9:
            long r0 = r9.getMsgId()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.utils.OpenShootTogetherCardDetailDialog.joinShoot(android.content.Context, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent, kotlin.jvm.functions.Function0, boolean, java.lang.String, kotlin.Triple):void");
    }
}
