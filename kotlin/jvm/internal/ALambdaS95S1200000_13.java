package kotlin.jvm.internal;

import X.C16ET;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20716815vH;
import X.C558890LpE;
import X.C559630LqQ;
import X.C577040MdP;
import X.InterfaceC1849290y7A;
import X.InterfaceC576170Mc0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerTopAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerTopAvatarState;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager;
import com.ss.android.ugc.aweme.im.business.landingpage.LoadingActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlTextAddBtmExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS95S1200000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        StrangerTopAvatarState setState = (StrangerTopAvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy((UrlModel) aLambdaS95S1200000_13.l1, aLambdaS95S1200000_13.s0, ((StrangerTopAvatarCellLogic) aLambdaS95S1200000_13.l2).getPaddingTopByConv(), ((StrangerTopAvatarCellLogic) aLambdaS95S1200000_13.l2).clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        List<String> list = C20716815vH.LIZ;
        String str = aLambdaS95S1200000_13.s0;
        C20716815vH.LIZLLL(LiveAudienceAvatarConfig.DEFAULT);
        C1726060uuP.LIZIZ(str, "safe_jump_to_web");
        DmtStatusViewDialog dmtStatusViewDialog = (DmtStatusViewDialog) aLambdaS95S1200000_13.l2;
        if (dmtStatusViewDialog != null) {
            dmtStatusViewDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        UrlModel avatarThumb;
        IMUser iMUser = (IMUser) obj;
        HashMap<String, UrlModel> map = ((C558890LpE) aLambdaS95S1200000_13.l2).e;
        String str = aLambdaS95S1200000_13.s0;
        UrlModel avatarThumb2 = null;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        map.put(str, avatarThumb);
        Function1 function1 = (Function1) aLambdaS95S1200000_13.l1;
        if (function1 != null) {
            if (iMUser != null) {
                avatarThumb2 = iMUser.getAvatarThumb();
            }
            function1.invoke(avatarThumb2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        String string;
        String str = aLambdaS95S1200000_13.s0;
        Message currentMsg = ((InterfaceC576170Mc0) aLambdaS95S1200000_13.l2).getCurrentMsg();
        if (currentMsg != null) {
            string = Long.valueOf(currentMsg.getRefMsgId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string)) {
            IMLog2.LJIIJ(IMModuleTag.PETAI, "wwwww textSireCell get pet ai name success", null);
            ((Function0) aLambdaS95S1200000_13.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        ((FriendWidgetInfoManager) aLambdaS95S1200000_13.l2).LJFF.getAndSet(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchWidgetFriendInfo failed:");
        sb.append(((List) aLambdaS95S1200000_13.l1).size());
        sb.append(", ");
        sb.append(aLambdaS95S1200000_13.s0);
        sb.append(", ");
        sb.append(((Throwable) obj).getMessage());
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        LoadingActivity loadingActivity = (LoadingActivity) aLambdaS95S1200000_13.l2;
        Activity activity = (Activity) aLambdaS95S1200000_13.l1;
        loadingActivity.getClass();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            List<String> list = C20716815vH.LIZ;
            C20716815vH.LIZJ((Activity) aLambdaS95S1200000_13.l1, aLambdaS95S1200000_13.s0);
            ((LoadingActivity) aLambdaS95S1200000_13.l2).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        String uid;
        String str;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("continued_chat_type", aLambdaS95S1200000_13.s0);
        c1849320y7D.LJJIFFI("notice_type", aLambdaS95S1200000_13.s0);
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game");
        SessionInfo sessionInfo = ((BaseNoticeCardViewHolder) aLambdaS95S1200000_13.l2).n4;
        String conversationId = null;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        if (Intrinsics.areEqual((Boolean) aLambdaS95S1200000_13.l1, Boolean.TRUE)) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        SessionInfo sessionInfo2 = ((BaseNoticeCardViewHolder) aLambdaS95S1200000_13.l2).n4;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("show_type", "card");
        C1866710yZG.LJFF("continued_chat_notice_show", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[EDGE_INSN: B:37:0x009c->B:38:0x00a8 BREAK  A[LOOP:1: B:31:0x0084->B:48:0x0084]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS95S1200000_13 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse r7 = (com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse) r7
            java.util.List r2 = r7.LJJLIIIJLJLI()
            if (r2 != 0) goto L17
            X.0Lft r0 = new X.0Lft
            java.lang.String r1 = ""
            r2 = r1
            r3 = r1
            r4 = r1
            r5 = r1
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r0)
        L17:
            java.lang.Object r4 = r6.l1
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse r4 = (com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse) r4
            if (r4 == 0) goto L9c
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity r0 = (com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity) r0
            r0.getClass()
            java.util.List r0 = r7.LJJLIIIJLJLI()
            if (r0 == 0) goto L9c
            int r0 = r0.size()
            if (r0 <= 0) goto L9c
            java.util.List r0 = r7.LJJLIIIJLJLI()
            r3 = 0
            if (r0 == 0) goto L78
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L3f:
            java.util.List r0 = r4.LJJLIIIJLJLI()
            if (r0 == 0) goto L4d
            int r0 = r0.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L4d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L9c
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.List r0 = r7.LJJLIIIJLJLI()
            if (r0 == 0) goto L7a
            java.util.Iterator r1 = r0.iterator()
        L62:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.next()
            X.0Lft r0 = (X.C553100Lft) r0
            java.lang.String r0 = r0.LIZLLL()
            if (r0 == 0) goto L62
            r3.add(r0)
            goto L62
        L78:
            r1 = r3
            goto L3f
        L7a:
            java.util.List r0 = r4.LJJLIIIJLJLI()
            if (r0 == 0) goto La8
            java.util.Iterator r1 = r0.iterator()
        L84:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r1.next()
            X.0Lft r0 = (X.C553100Lft) r0
            java.lang.String r0 = r0.LIZLLL()
            if (r0 == 0) goto L84
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L84
        L9c:
            java.lang.String r0 = r6.s0
            X.C553310LgE.LJFF(r7, r0)
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity r0 = (com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity) r0
            r0.X3(r2)
        La8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS95S1200000_13.invoke$3(kotlin.jvm.internal.ALambdaS95S1200000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        String schema;
        String rid;
        String strLJIILIIL;
        String shareUserId;
        String shareUserId2;
        Pair pair = (Pair) obj;
        List<String> list = C20716815vH.LIZ;
        Context context = (Context) aLambdaS95S1200000_13.l1;
        Schema schema2 = (Schema) pair.getFirst();
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        String str = (String) second;
        Integer numValueOf = null;
        if (schema2 != null) {
            schema = schema2.getSchema();
        } else {
            schema = null;
        }
        if (StringExtKt.isNotNullOrEmpty(schema)) {
            try {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getReflow().LJIIIIZZ();
                Intent intent = new Intent();
                if (schema2 != null) {
                    rid = schema2.getRid();
                } else {
                    rid = null;
                }
                intent.putExtra("token_request_id", rid);
                if (schema2 == null) {
                    strLJIILIIL = null;
                } else {
                    InterfaceC1849290y7A shopping = platformAbility.getShopping();
                    String schema3 = schema2.getSchema();
                    if (schema3 == null) {
                        schema3 = "";
                    }
                    strLJIILIIL = shopping.LJIILIIL(schema2, schema3, "link", str);
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLJIILIIL).buildUpon();
                if (schema2 != null) {
                    shareUserId = schema2.getShareUserId();
                } else {
                    shareUserId = null;
                }
                builderBuildUpon.appendQueryParameter("from_uid", shareUserId);
                builderBuildUpon.appendQueryParameter("label", "inner_url_click");
                if (schema2 != null) {
                    shareUserId2 = schema2.getShareUserId();
                } else {
                    shareUserId2 = null;
                }
                builderBuildUpon.appendQueryParameter("share_user_id", shareUserId2);
                if (schema2 != null) {
                    numValueOf = Integer.valueOf(schema2.getSchemaType());
                }
                builderBuildUpon.appendQueryParameter("share_schema_type", String.valueOf(numValueOf));
                builderBuildUpon.appendQueryParameter("need_out_animation", "4");
                builderBuildUpon.appendQueryParameter("not_in_need_out", ProfileManager.VERSION);
                C20716815vH.LIZ(builderBuildUpon, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snssdk");
                sb.append(C1740710vI2.LIZ());
                intent.setData(builderBuildUpon.scheme(StringBuilderCache.release(sb)).build());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                C20716815vH.LIZLLL("native_page");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.saf3", "jutnat", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
            }
        } else {
            List<String> list2 = C20716815vH.LIZ;
            String str2 = aLambdaS95S1200000_13.s0;
            C20716815vH.LIZLLL(LiveAudienceAvatarConfig.DEFAULT);
            C1726060uuP.LIZIZ(str2, "safe_jump_to_web");
        }
        DmtStatusViewDialog dmtStatusViewDialog = (DmtStatusViewDialog) aLambdaS95S1200000_13.l2;
        if (dmtStatusViewDialog != null) {
            dmtStatusViewDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS95S1200000_13 aLambdaS95S1200000_13, Object obj) {
        String queryParameter;
        String schema;
        String strLJIILIIL;
        String shareUserId;
        String shareUserId2;
        Integer numValueOf;
        Pair pair = (Pair) obj;
        LoadingActivity loadingActivity = (LoadingActivity) aLambdaS95S1200000_13.l2;
        Activity activity = (Activity) aLambdaS95S1200000_13.l1;
        loadingActivity.getClass();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            String str = "";
            if (!ImUrlTextAddBtmExp.LIZ() || (queryParameter = Uri.parse(aLambdaS95S1200000_13.s0).getQueryParameter("source_btm_token")) == null) {
                queryParameter = "";
            }
            List<String> list = C20716815vH.LIZ;
            Activity context = (Activity) aLambdaS95S1200000_13.l1;
            Schema schema2 = (Schema) pair.getFirst();
            Object second = pair.getSecond();
            Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
            String urlOrigin = (String) second;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(urlOrigin, "urlOrigin");
            String rid = null;
            if (schema2 != null) {
                schema = schema2.getSchema();
            } else {
                schema = null;
            }
            if (StringExtKt.isNotNullOrEmpty(schema)) {
                try {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getReflow().LJIIIIZZ();
                    if (schema2 != null) {
                        InterfaceC1849290y7A shopping = platformAbility.getShopping();
                        String schema3 = schema2.getSchema();
                        if (schema3 != null) {
                            str = schema3;
                        }
                        strLJIILIIL = shopping.LJIILIIL(schema2, str, "link", urlOrigin);
                    } else {
                        strLJIILIIL = null;
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(strLJIILIIL).buildUpon();
                    if (ImUrlTextAddBtmExp.LIZ() && queryParameter.length() > 0) {
                        builderBuildUpon.appendQueryParameter("source_btm_token", queryParameter);
                    }
                    if (schema2 != null) {
                        shareUserId = schema2.getShareUserId();
                    } else {
                        shareUserId = null;
                    }
                    builderBuildUpon.appendQueryParameter("from_uid", shareUserId);
                    builderBuildUpon.appendQueryParameter("label", "inner_url_click");
                    if (schema2 != null) {
                        shareUserId2 = schema2.getShareUserId();
                    } else {
                        shareUserId2 = null;
                    }
                    builderBuildUpon.appendQueryParameter("share_user_id", shareUserId2);
                    if (schema2 != null) {
                        numValueOf = Integer.valueOf(schema2.getSchemaType());
                    } else {
                        numValueOf = null;
                    }
                    builderBuildUpon.appendQueryParameter("share_schema_type", String.valueOf(numValueOf));
                    C20716815vH.LIZ(builderBuildUpon, urlOrigin);
                    C16ET c16etLIZ = C1726060uuP.LIZ(builderBuildUpon.toString(), "safe_jump_to_native");
                    if (schema2 != null) {
                        rid = schema2.getRid();
                    }
                    c16etLIZ.LIZJ.putExtra("token_request_id", rid);
                    c16etLIZ.LIZIZ();
                    C20716815vH.LIZLLL("native_page");
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.saf3", "jutnatinac", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                }
                ((LoadingActivity) aLambdaS95S1200000_13.l2).finish();
            } else {
                List<String> list2 = C20716815vH.LIZ;
                C20716815vH.LIZJ((Activity) aLambdaS95S1200000_13.l1, aLambdaS95S1200000_13.s0);
                ((LoadingActivity) aLambdaS95S1200000_13.l2).finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S1200000_13(String str, String str2, InterfaceC576170Mc0 interfaceC576170Mc0, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = interfaceC576170Mc0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1200000_13(RecommendWallpaperResponse recommendWallpaperResponse, ChatBGSettingActivity chatBGSettingActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recommendWallpaperResponse;
        this.l2 = chatBGSettingActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1200000_13(UrlModel urlModel, String str, StrangerTopAvatarCellLogic strangerTopAvatarCellLogic, int i) {
        super(1);
        this.$t = i;
        this.l1 = urlModel;
        this.s0 = str;
        this.l2 = strangerTopAvatarCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S1200000_13(String str, String str2, BaseNoticeCardViewHolder<C577040MdP<? extends SystemContent>> baseNoticeCardViewHolder, Boolean bool) {
        super(1);
        this.$t = bool;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = baseNoticeCardViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S1200000_13(FriendWidgetInfoManager friendWidgetInfoManager, FriendWidgetInfoManager friendWidgetInfoManager2, List<String> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = friendWidgetInfoManager;
        this.l1 = friendWidgetInfoManager2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1200000_13(Context context, String str, DmtStatusViewDialog dmtStatusViewDialog, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = dmtStatusViewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1200000_13(LoadingActivity loadingActivity, Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = loadingActivity;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S1200000_13(C558890LpE c558890LpE, C558890LpE c558890LpE2, String str, Function1<? super UrlModel, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c558890LpE;
        this.s0 = c558890LpE2;
        this.l1 = str;
    }
}
