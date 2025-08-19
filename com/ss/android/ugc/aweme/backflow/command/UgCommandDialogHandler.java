package com.ss.android.ugc.aweme.backflow.command;

import O.O;
import X.AbstractC21647719h2;
import X.C022J;
import X.C0G0D;
import X.C1027220cjF;
import X.C10W6;
import X.C112J;
import X.C112K;
import X.C1155710g4U;
import X.C1350610l8q;
import X.C1350700l8z;
import X.C1350720l91;
import X.C1351010l9U;
import X.C1440650nU4;
import X.C1690690tzM;
import X.C19871912iI;
import X.C2002107m4;
import X.C239100pO;
import X.C562180LuX;
import X.C562210Lua;
import X.C565630M0g;
import X.C5738025l;
import X.C937590aOg;
import X.C997103oM;
import X.InterfaceC20666515nA;
import Y.ACListenerS0S0210000_2;
import Y.ADListenerS17S0210000_28;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.example.ug.explore.api.DialogKey;
import com.example.ug.explore.api.IDialogFrequencyService;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.ProfilePageDialog;
import com.ss.android.ugc.aweme.backflow.clipboard.SearchBackFlowClipboardPermissionTrigger;
import com.ss.android.ugc.aweme.backflow.clipboard.SearchClipboardPermissionDialog;
import com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler;
import com.ss.android.ugc.aweme.backflow.invitefriends.InviteFriendResponseDialog;
import com.ss.android.ugc.aweme.backflow.invitefriends.InviteFriendsResponseNewDialog;
import com.ss.android.ugc.aweme.backflow.poi.SharePoiDialog;
import com.ss.android.ugc.aweme.backflow.searchai.ShareSearchAiDialog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiLiveLocalLifeServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveMobService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.CommandAiSearchInfo;
import com.ss.android.ugc.aweme.share.command.CommandArticleInfo;
import com.ss.android.ugc.aweme.share.command.CommandPoi;
import com.ss.android.ugc.aweme.share.command.CommandPoiGoods;
import com.ss.android.ugc.aweme.share.command.CommandTransVideo;
import com.ss.android.ugc.aweme.share.command.CommandTransVsProStruct;
import com.ss.android.ugc.aweme.share.command.PoiTrackerParams;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.share.command.ShareExtraInfo;
import com.ss.android.ugc.aweme.share_fission.spi.ShareFissionFeedDefaultServiceImpl;
import com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class UgCommandDialogHandler {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public Dialog LIZLLL;
    public boolean LJ;
    public DialogFragment LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public Schema LJIIL;
    public String LJIILIIL;

    public static String LIZLLL(int i) {
        return i != 1 ? i != 2 ? "" : "shaped" : "general";
    }

    public final void LJIIIZ(Dialog dialog) {
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0l8j
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Integer numValueOf;
                String shareUserId;
                Long lValueOf;
                String shareScene;
                String objectId;
                ShareExtraInfo shareExtraInfo;
                UgCommandDialogHandler ugCommandDialogHandler = this.a;
                ugCommandDialogHandler.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("token_form", ugCommandDialogHandler.LJIILIIL);
                Schema schema = ugCommandDialogHandler.LJIIL;
                HashMap<String, String> commonMobParams = null;
                if (schema != null) {
                    numValueOf = Integer.valueOf(schema.getSchemaType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("schema_type", numValueOf);
                Schema schema2 = ugCommandDialogHandler.LJIIL;
                if (schema2 != null) {
                    shareUserId = schema2.getShareUserId();
                } else {
                    shareUserId = null;
                }
                eventMapBuilderNewBuilder.appendParam("share_user_id", shareUserId);
                Schema schema3 = ugCommandDialogHandler.LJIIL;
                if (schema3 != null) {
                    lValueOf = Long.valueOf(schema3.getDid());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("share_device_id", lValueOf);
                Schema schema4 = ugCommandDialogHandler.LJIIL;
                if (schema4 != null) {
                    shareScene = schema4.getShareScene();
                } else {
                    shareScene = null;
                }
                eventMapBuilderNewBuilder.appendParam("share_scene", shareScene);
                Schema schema5 = ugCommandDialogHandler.LJIIL;
                if (schema5 != null && (shareExtraInfo = schema5.getShareExtraInfo()) != null) {
                    objectId = shareExtraInfo.getObjectId();
                } else {
                    objectId = null;
                }
                eventMapBuilderNewBuilder.appendParam("object_id", objectId);
                Schema schema6 = ugCommandDialogHandler.LJIIL;
                if (schema6 != null) {
                    commonMobParams = schema6.getCommonMobParams();
                }
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) commonMobParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_reflow_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler", "com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler", "reportDialogShow", "()V", "0");
            }
        });
        this.LIZLLL = dialog;
    }

    public static boolean LJI(String str) {
        try {
            return Intrinsics.areEqual(Uri.parse(str).getQueryParameter("jump_schema_directly"), ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ugc", "isopscdir3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJFF(String str) {
        boolean zIsNotNullOrEmpty = false;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("extra_params");
            if (queryParameter == null) {
                queryParameter = "";
            }
            zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(new JSONObject(queryParameter).optString("announcement_id"));
            return zIsNotNullOrEmpty;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ugc", "isann1pre1livbac", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            Log.e("ShareCommandActivity", O.C(e.getMessage(), ""));
            return zIsNotNullOrEmpty;
        }
    }

    public static void LJII(String str, HashMap map) {
        if (str != null) {
            try {
                Map map2 = (Map) new Gson().fromJson(str, (Type) Map.class);
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ugc", "pacomi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public UgCommandDialogHandler(Context context, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
    }

    public static void LIZIZ(Context context, boolean z, boolean z2) {
        if (z) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        } else {
            if (z2) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }
            C1350700l8z.LIZ = false;
        }
    }

    public final void LIZ(Context context, Schema schema, String str, String str2) throws JSONException {
        if (schema != null) {
            try {
                String strLJIILIIL = null;
                C19871912iI.LIZ(schema.toString(), null);
                if (str != null) {
                    C1027220cjF.LIZIZ().getShareService().LJII(schema, str, str2, null, "");
                }
                Intent intent = new Intent(context, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.putExtra("from_token", str);
                intent.putExtra("token_request_id", schema.getRid());
                C562210Lua.LIZ(schema);
                if (str != null) {
                    InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                    String schema2 = schema.getSchema();
                    if (schema2 == null) {
                        schema2 = "";
                    }
                    strLJIILIIL = shareService.LJIILIIL(schema, schema2, str, str2);
                }
                intent.setData(Uri.parse(strLJIILIIL));
                if (this.LJ) {
                    intent.putExtra("enter_from", "token");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ugc", "comclact", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJIIIIZZ(Schema schema, String str, String str2, String str3, Context context, boolean z) {
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        LiveShareCommandDialog liveShareCommandDialog = new LiveShareCommandDialog(context, schema, str, str3, str2);
        try {
            try {
                liveShareCommandDialog.setMOnCloseListener(new ACListenerS0S0210000_2(this, z, context, 2));
                if (Intrinsics.areEqual(liveShareCommandDialog.getIsLiving(), Boolean.TRUE)) {
                    liveShareCommandDialog.logLiveShow();
                    liveShareCommandDialog.goToLive("announce_card");
                } else {
                    SchemaDetail schemeDetail = schema.getSchemeDetail();
                    if (schemeDetail != null && schemeDetail.getHasAppointment() == SchemaDetail.HAS_APPOINTMENT) {
                        liveShareCommandDialog.goLiveDynamicPage("share_alert", "announce_card");
                    } else {
                        schema.getSchema();
                        C937590aOg.LIZ();
                        liveShareCommandDialog.goToPersonPage();
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ugc", "prann1pre1livbac", "org/json/JSONException", ProfileManager.VERSION);
            }
        } finally {
            LIZIZ(context, z, false);
        }
    }

    public final void LJIILJJIL(Context context, Schema schema, String str, String str2, String str3, boolean z, boolean z2) {
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        SharePoiDialog sharePoiDialog = new SharePoiDialog(context, schema, str, str2, str3);
        if (z) {
            sharePoiDialog.goToAnchorV3();
            LIZIZ(context, z2, false);
        } else {
            sharePoiDialog.setCloseListener(new ACListenerS0S0210000_2(this, z2, context, 10));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(sharePoiDialog, new ADListenerS17S0210000_28(this, z2, context, 14));
            LJIIIZ(sharePoiDialog);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(sharePoiDialog);
        }
    }

    public final void LJIIL(Context context, Schema schema, String str, String str2, String str3, boolean z, boolean z2) {
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        LiveShareCommandDialog liveShareCommandDialog = new LiveShareCommandDialog(context, schema, str, str3, str2);
        liveShareCommandDialog.setMOnCloseListener(new ACListenerS0S0210000_2(this, z2, context, 8));
        if (z) {
            if (Intrinsics.areEqual(liveShareCommandDialog.getIsLiving(), Boolean.TRUE)) {
                liveShareCommandDialog.goToLive("");
                LIZIZ(context, z2, false);
                return;
            } else {
                liveShareCommandDialog.goToPersonPage();
                LIZIZ(context, z2, false);
                return;
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(liveShareCommandDialog, new ADListenerS17S0210000_28(this, z2, context, 11));
        LJIIIZ(liveShareCommandDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveShareCommandDialog);
    }

    public final void LJIILIIL(Context context, Schema schema, String str, String str2, String str3, boolean z, boolean z2) {
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        LiveMatchChannelInviteCommandDialog liveMatchChannelInviteCommandDialog = new LiveMatchChannelInviteCommandDialog(context, schema, str, str3, str2);
        liveMatchChannelInviteCommandDialog.setMCloseListener(new ACListenerS0S0210000_2(this, z2, context, 9));
        if (z) {
            if (Intrinsics.areEqual(liveMatchChannelInviteCommandDialog.getIsLiving(), Boolean.TRUE)) {
                liveMatchChannelInviteCommandDialog.goToLive();
                LIZIZ(context, z2, false);
                return;
            } else {
                liveMatchChannelInviteCommandDialog.goToPersonPage();
                LIZIZ(context, z2, false);
                return;
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(liveMatchChannelInviteCommandDialog, new ADListenerS17S0210000_28(this, z2, context, 12));
        LJIIIZ(liveMatchChannelInviteCommandDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveMatchChannelInviteCommandDialog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(Context context, Schema schema, String str, String str2, String str3, boolean z, boolean z2) {
        ProfilePageDialog profilePageDialog;
        UrlModel userAvartar;
        String nickName;
        String userId;
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        String schema2 = schema.getSchema();
        if (schema2 == null) {
            schema2 = "";
        }
        if (Intrinsics.areEqual(Uri.parse(schema2).getQueryParameter("share_entry"), "profile_screenshot")) {
            C1350610l8q c1350610l8q = new C1350610l8q();
            SchemaDetail schemeDetail = schema.getSchemeDetail();
            String secUid = null;
            if (schemeDetail != null) {
                userAvartar = schemeDetail.getUserAvartar();
            } else {
                userAvartar = null;
            }
            c1350610l8q.LJ = userAvartar;
            SchemaDetail schemeDetail2 = schema.getSchemeDetail();
            if (schemeDetail2 != null) {
                nickName = schemeDetail2.getNickName();
            } else {
                nickName = null;
            }
            c1350610l8q.LIZLLL = nickName;
            c1350610l8q.LIZ = schema;
            c1350610l8q.LIZIZ = str;
            c1350610l8q.LIZJ = str2;
            c1350610l8q.LJFF = str3;
            SchemaDetail schemeDetail3 = schema.getSchemeDetail();
            if (schemeDetail3 != null) {
                userId = schemeDetail3.getUserId();
            } else {
                userId = null;
            }
            c1350610l8q.LJI = userId;
            SchemaDetail schemeDetail4 = schema.getSchemeDetail();
            if (schemeDetail4 != null) {
                secUid = schemeDetail4.getSecUid();
            }
            c1350610l8q.LJII = secUid;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            InviteFriendResponseDialog inviteFriendResponseDialog = new InviteFriendResponseDialog((Activity) context, c1350610l8q);
            if (z) {
                inviteFriendResponseDialog.goToPersonPage();
                LIZIZ(context, z2, false);
                return;
            } else {
                inviteFriendResponseDialog.setOnCloseListener(new ACListenerS0S0210000_2(this, z2, context, 12));
                profilePageDialog = inviteFriendResponseDialog;
            }
        } else {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ProfilePageDialog profilePageDialog2 = new ProfilePageDialog((Activity) context, schema, str, str2, str3);
            if (z) {
                profilePageDialog2.open();
                LIZIZ(context, z2, false);
                return;
            } else {
                profilePageDialog2.setOnCloseListener(new ACListenerS0S0210000_2(this, z2, context, 13));
                profilePageDialog = profilePageDialog2;
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(profilePageDialog, new ADListenerS17S0210000_28(this, z2, context, 16));
        LJIIIZ(profilePageDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(profilePageDialog);
    }

    public final void LJIILLIIL(Context context, Schema result, String str, String str2, String str3, boolean z, boolean z2) {
        SchemaDetail schemeDetail;
        CommandAiSearchInfo aiSearchInfo;
        SchemaDetail schemeDetail2;
        CommandAiSearchInfo aiSearchInfo2;
        UrlModel cover;
        List<String> urlList;
        SchemaDetail schemeDetail3;
        CommandAiSearchInfo aiSearchInfo3;
        UrlModel cover2;
        List<String> urlList2;
        String str4;
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        ShareSearchAiDialog.Companion.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        String schema = result.getSchema();
        if (schema != null && schema.length() != 0 && (schemeDetail = result.getSchemeDetail()) != null && (aiSearchInfo = schemeDetail.getAiSearchInfo()) != null && aiSearchInfo.getCover() != null && (schemeDetail2 = result.getSchemeDetail()) != null && (aiSearchInfo2 = schemeDetail2.getAiSearchInfo()) != null && (cover = aiSearchInfo2.getCover()) != null && (urlList = cover.getUrlList()) != null && !urlList.isEmpty() && (schemeDetail3 = result.getSchemeDetail()) != null && (aiSearchInfo3 = schemeDetail3.getAiSearchInfo()) != null && (cover2 = aiSearchInfo3.getCover()) != null && (urlList2 = cover2.getUrlList()) != null && (str4 = urlList2.get(0)) != null && str4.length() != 0) {
            ShareSearchAiDialog shareSearchAiDialog = new ShareSearchAiDialog(context, result, str, str2, str3);
            if (z) {
                shareSearchAiDialog.goToSchema();
                LIZIZ(context, z2, false);
                return;
            } else {
                shareSearchAiDialog.setCloseListener(new ACListenerS0S0210000_2(this, z2, context, 14));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareSearchAiDialog, new ADListenerS17S0210000_28(this, z2, context, 18));
                LJIIIZ(shareSearchAiDialog);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareSearchAiDialog);
                return;
            }
        }
        LIZIZ(context, z2, false);
    }

    public final void LJIIZILJ(Context context, Schema result, String str, String str2, String str3, boolean z, boolean z2) {
        SchemaDetail schemeDetail;
        CommandArticleInfo articleInfo;
        SchemaDetail schemeDetail2;
        CommandArticleInfo articleInfo2;
        UrlModel cover;
        List<String> urlList;
        SchemaDetail schemeDetail3;
        CommandArticleInfo articleInfo3;
        UrlModel cover2;
        List<String> urlList2;
        String str4;
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        ShareSearchLongArticleDialog.Companion.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        String schema = result.getSchema();
        if (schema != null && schema.length() != 0 && (schemeDetail = result.getSchemeDetail()) != null && (articleInfo = schemeDetail.getArticleInfo()) != null && articleInfo.getCover() != null && (schemeDetail2 = result.getSchemeDetail()) != null && (articleInfo2 = schemeDetail2.getArticleInfo()) != null && (cover = articleInfo2.getCover()) != null && (urlList = cover.getUrlList()) != null && !urlList.isEmpty() && (schemeDetail3 = result.getSchemeDetail()) != null && (articleInfo3 = schemeDetail3.getArticleInfo()) != null && (cover2 = articleInfo3.getCover()) != null && (urlList2 = cover2.getUrlList()) != null && (str4 = urlList2.get(0)) != null && str4.length() != 0) {
            ShareSearchLongArticleDialog shareSearchLongArticleDialog = new ShareSearchLongArticleDialog(context, result, str, str2, str3);
            if (z) {
                shareSearchLongArticleDialog.goToSchema();
                LIZIZ(context, z2, false);
                return;
            } else {
                shareSearchLongArticleDialog.setCloseListener(new ACListenerS0S0210000_2(this, z2, context, 4));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareSearchLongArticleDialog, new ADListenerS17S0210000_28(this, z2, context, 4));
                LJIIIZ(shareSearchLongArticleDialog);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareSearchLongArticleDialog);
                return;
            }
        }
        LIZIZ(context, z2, false);
    }

    public final void LJIJ(int i, Context context, Schema schema, String str, String str2, String str3, boolean z, boolean z2) {
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        ShareShopWindowDialog shareShopWindowDialog = new ShareShopWindowDialog(context, i, schema, str, str2, str3);
        if (z) {
            shareShopWindowDialog.goToShopWindow();
            LIZIZ(context, z2, false);
        } else {
            shareShopWindowDialog.setCloseListener(new ACListenerS0S0210000_2(this, z2, context, 5));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareShopWindowDialog, new ADListenerS17S0210000_28(this, z2, context, 5));
            LJIIIZ(shareShopWindowDialog);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareShopWindowDialog);
        }
    }

    public final void LJIIJJI(Schema schema, String str, String str2, String str3, boolean z, Context context, boolean z2, boolean z3) {
        UrlModel userAvartar;
        Dialog inviteFriendsResponseNewDialog;
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        C1350610l8q c1350610l8q = new C1350610l8q();
        SchemaDetail schemeDetail = schema.getSchemeDetail();
        String nickName = null;
        if (schemeDetail != null) {
            userAvartar = schemeDetail.getUserAvartar();
        } else {
            userAvartar = null;
        }
        c1350610l8q.LJ = userAvartar;
        SchemaDetail schemeDetail2 = schema.getSchemeDetail();
        if (schemeDetail2 != null) {
            nickName = schemeDetail2.getNickName();
        }
        c1350610l8q.LIZLLL = nickName;
        c1350610l8q.LIZ = schema;
        c1350610l8q.LIZIZ = str;
        c1350610l8q.LIZJ = str2;
        c1350610l8q.LJFF = str3;
        c1350610l8q.LJI = schema.getShareUserId();
        c1350610l8q.LJII = schema.getSecUid();
        if (schema.getSchemaType() == 46) {
            inviteFriendsResponseNewDialog = new InviteFriendsResponseNewDialog(context, c1350610l8q, z2);
        } else {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            InviteFriendResponseDialog inviteFriendResponseDialog = new InviteFriendResponseDialog((Activity) context, c1350610l8q);
            inviteFriendsResponseNewDialog = inviteFriendResponseDialog;
            if (z) {
                inviteFriendResponseDialog.goToPersonPage();
                LIZIZ(context, z3, false);
                return;
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(inviteFriendsResponseNewDialog, new ADListenerS17S0210000_28(this, z3, context, 1));
        LJIIIZ(inviteFriendsResponseNewDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(inviteFriendsResponseNewDialog);
    }

    public final void LJIJI(final Schema schema, String str, String str2, String str3, String str4, boolean z, final Context context, final boolean z2) {
        Activity currentActivity;
        String aid;
        CommandTransVideo video;
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (z2) {
            currentActivity = ActivityStack.getPreviousActivity();
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        final IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
        if (iShareFissionFeedServiceLIZ != null && iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(currentActivity, "") && Intrinsics.areEqual(schema.getShareUserId(), AccountProxyService.userService().getCurUserId()) && iShareFissionFeedServiceLIZ.isShareFissionInnerFeedSchema(schema.getSchema())) {
            ALog.i("ShareCommandActivity", "FissionFeed self reflow");
            LIZIZ(context, z2, true);
            return;
        }
        VideoShareCommandDialog videoShareCommandDialog = new VideoShareCommandDialog(context, str, str2, str3, schema.getShareScene());
        videoShareCommandDialog.setReflowTime(str4);
        videoShareCommandDialog.setOnCloseListener(new ACListenerS0S0210000_2(this, z2, context, 3));
        videoShareCommandDialog.setSchema(schema);
        if (z) {
            videoShareCommandDialog.goToSchema();
            LIZIZ(context, z2, false);
            return;
        }
        String awemeId = null;
        if ((C239100pO.LIZ() == 2 || C239100pO.LIZ() == 3) && currentActivity != null && (currentActivity instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed")) {
                Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
                if (awemeAl1 != null) {
                    aid = awemeAl1.getAid();
                } else {
                    aid = null;
                }
                SchemaDetail schemeDetail = schema.getSchemeDetail();
                if (schemeDetail != null && (video = schemeDetail.getVideo()) != null) {
                    awemeId = video.getAwemeId();
                }
                if (Intrinsics.areEqual(aid, awemeId)) {
                    LIZIZ(context, z2, true);
                    return;
                }
            }
        }
        if (schema.isHidePopup()) {
            videoShareCommandDialog.goToSchema();
            return;
        }
        SchemaDetail schemeDetail2 = schema.getSchemeDetail();
        if (schemeDetail2 != null && schemeDetail2.getVideo() != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(videoShareCommandDialog, new DialogInterface.OnDismissListener() { // from class: X.0l8v
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    IShareFissionFeedService iShareFissionFeedService = iShareFissionFeedServiceLIZ;
                    if (iShareFissionFeedService != null) {
                        iShareFissionFeedService.tryReflowDone(schema.getSchema());
                    }
                    UgCommandDialogHandler ugCommandDialogHandler = this;
                    boolean z3 = z2;
                    Context context2 = context;
                    ugCommandDialogHandler.getClass();
                    UgCommandDialogHandler.LIZIZ(context2, z3, false);
                }
            });
            if (iShareFissionFeedServiceLIZ != null) {
                iShareFissionFeedServiceLIZ.mobReflowDialogShow(schema.getSchema());
            }
            LJIIIZ(videoShareCommandDialog);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(videoShareCommandDialog);
            return;
        }
        C1350720l91.LIZ(1, "empty_schema_video_error", str, str4, schema.getLogPbImprId());
        LIZIZ(context, z2, true);
    }

    public final void LJIJJ(int i, Context context, Schema schema, String str, String str2, String str3, boolean z, boolean z2) {
        Activity currentActivity;
        String aid;
        CommandTransVideo video;
        CommandTransVsProStruct vsPro;
        String roomExtra;
        String str4;
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        VsShareCommandDialog vsShareCommandDialog = new VsShareCommandDialog(context, str, str2, str3, schema, LIZLLL(i));
        vsShareCommandDialog.setOnCloseListener(new ACListenerS0S0210000_2(this, z2, context, 6));
        if (z) {
            vsShareCommandDialog.goToSchema();
            LIZIZ(context, z2, false);
            return;
        }
        if (z2) {
            currentActivity = ActivityStack.getPreviousActivity();
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        String awemeId = null;
        if ((C239100pO.LIZ() == 2 || C239100pO.LIZ() == 3) && currentActivity != null && (currentActivity instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed")) {
                Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
                if (awemeAl1 != null) {
                    aid = awemeAl1.getAid();
                } else {
                    aid = null;
                }
                SchemaDetail schemeDetail = schema.getSchemeDetail();
                if (schemeDetail != null && (video = schemeDetail.getVideo()) != null) {
                    awemeId = video.getAwemeId();
                }
                if (Intrinsics.areEqual(aid, awemeId)) {
                    LIZIZ(context, z2, false);
                    return;
                }
            }
        }
        if (schema.isHidePopup()) {
            vsShareCommandDialog.goToSchema();
            LIZIZ(context, z2, false);
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(vsShareCommandDialog, new ADListenerS17S0210000_28(this, z2, context, 6));
        String strLIZLLL = LIZLLL(i);
        SchemaDetail schemeDetail2 = schema.getSchemeDetail();
        if (schemeDetail2 != null && (vsPro = schemeDetail2.getVsPro()) != null && (roomExtra = vsPro.getRoomExtra()) != null) {
            HashMap<? extends String, ? extends String> map = new HashMap<>();
            if (roomExtra.length() != 0) {
                Map map2 = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), roomExtra, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mT
                }.getType());
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        map.put(key, value);
                    }
                }
            }
            Object obj = map.get("vs_episode_stage");
            if (obj != null) {
                if (Intrinsics.areEqual("live", obj)) {
                    str4 = "vs_livesdk_token_find";
                } else {
                    str4 = "vs_video_token_find";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("from_user_id", schema.getShareUserId());
                eventMapBuilderNewBuilder.appendParam("token_type", str2);
                eventMapBuilderNewBuilder.appendParam("qr_code_type", strLIZLLL);
                eventMapBuilderNewBuilder.appendParam("from_iid", schema.getIid());
                eventMapBuilderNewBuilder.appendParam("request_id", schema.getRid());
                eventMapBuilderNewBuilder.appendParam("token_form", str);
                eventMapBuilderNewBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
                eventMapBuilderNewBuilder.appendParam(map);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler", "com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler", "logVsDialogShow", "(Lcom/ss/android/ugc/aweme/share/command/Schema;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(vsShareCommandDialog);
        LJIIIZ(vsShareCommandDialog);
    }

    public final void LJIIJ(final Schema schema, String desc, final String type, String str, final String tag, boolean z, final Context context, final String command, final boolean z2, int i) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(command, "command");
        Dialog dialog = this.LIZLLL;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (z) {
            LIZ(context, schema, type, command);
            LIZIZ(context, z2, false);
            return;
        }
        if (Intrinsics.areEqual(type, "link")) {
            string = context.getString(R.string.__res_0x7f11817c, "链接");
            Intrinsics.checkNotNull(string);
        } else if (Intrinsics.areEqual(type, "token")) {
            string = context.getString(R.string.__res_0x7f11817c, "口令");
            Intrinsics.checkNotNull(string);
        } else if (i == 2) {
            string = context.getString(R.string.__res_0x7f11817c, "抖音码");
            Intrinsics.checkNotNull(string);
        } else {
            string = context.getString(R.string.__res_0x7f11817c, "二维码");
            Intrinsics.checkNotNull(string);
        }
        ShareCommonCommandDialog shareCommonCommandDialog = new ShareCommonCommandDialog(context, string, desc, str, type, tag, command);
        shareCommonCommandDialog.setOpenListener(new View.OnClickListener() { // from class: X.0LuS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC562130LuS.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC562130LuS viewOnClickListenerC562130LuS, View view) throws JSONException {
                String simpleName;
                viewOnClickListenerC562130LuS.a.LIZ(context, schema, type, command);
                C1350530l8i.LIZIZ("go", schema, tag, type, null, "open");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC562130LuS.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showCommonDialog$1", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showCommonDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        shareCommonCommandDialog.setDismissListener(new View.OnClickListener() { // from class: X.0LuR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC562120LuR.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC562120LuR viewOnClickListenerC562120LuR, View view) {
                String simpleName;
                UgCommandDialogHandler ugCommandDialogHandler = viewOnClickListenerC562120LuR.a;
                boolean z3 = z2;
                Context context2 = context;
                ugCommandDialogHandler.getClass();
                UgCommandDialogHandler.LIZIZ(context2, z3, true);
                C1350530l8i.LIZIZ("cross", schema, tag, type, null, "close");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC562120LuR.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.UgCommandDialogHandler$showCommonDialog$2", "com_ss_android_ugc_aweme_backflow_command_UgCommandDialogHandler$showCommonDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LJIIIZ(shareCommonCommandDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareCommonCommandDialog);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareCommonCommandDialog, new ADListenerS17S0210000_28(this, z2, context, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(final Schema schema, final String type, final int i, final String str, final String command, final boolean z, final String reflowTime, final String url, final boolean z2, String str2) throws JSONException {
        String userId;
        String awemeId;
        String asString;
        IPoiLiveMobService iPoiLiveMobServiceLIZIZ;
        SchemaDetail schemeDetail;
        CommandPoiGoods poiGoodsShareInfo;
        String productId;
        CommandPoi poiShareInfo;
        String poiBackendType;
        String poiId;
        String cityCode;
        String cityCode2;
        CommandPoi poiShareInfo2;
        PoiTrackerParams trackerParams;
        String str3;
        String queryParameter;
        JsonElement jsonElement;
        CommandTransVideo video;
        String title;
        Integer numValueOf;
        String queryParameter2;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(reflowTime, "reflowTime");
        Intrinsics.checkNotNullParameter(url, "url");
        if (schema == null) {
            HashMap map = new HashMap(1);
            map.put("msg", "schema null");
            C1155710g4U.LIZ("start show command dialog", map);
            LIZIZ(this.LIZ, this.LIZIZ, true);
            return;
        }
        this.LJI = C1351010l9U.LIZ(schema, type);
        this.LJIIL = schema;
        this.LJIILIIL = type;
        int schemaType = schema.getSchemaType();
        String str5 = "";
        if (schemaType != 7) {
            if (schemaType != 22) {
                if (schemaType != 39) {
                    if (schemaType == 45) {
                        try {
                            String queryParameter3 = Uri.parse(schema.getSchema()).getQueryParameter("common_extra");
                            if (queryParameter3 == null) {
                                queryParameter3 = "";
                            }
                            this.LJIIJJI = queryParameter3;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ugc", "inbsc", "java/lang/Exception", ProfileManager.VERSION);
                            this.LJIIJJI = "";
                            CrashlyticsWrapper.log(6, "ShareCommandActivity", ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                        }
                    }
                } else {
                    this.LJIIJ = this.LJI;
                    try {
                        queryParameter2 = Uri.parse(schema.getSchema()).getQueryParameter("item_id");
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bac.com9.ugc", "inbsc", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    this.LJIIIZ = queryParameter2;
                }
            } else if (schema.getSchemeDetail() != null) {
                String queryParameter4 = Uri.parse(schema.getSchema()).getQueryParameter("attached_activity_id");
                if (queryParameter4 == null) {
                    queryParameter4 = "";
                }
                this.LJIIIZ = queryParameter4;
                String queryParameter5 = Uri.parse(schema.getSchema()).getQueryParameter("id");
                if (queryParameter5 == null) {
                    queryParameter5 = "";
                }
                this.LJII = queryParameter5;
                SchemaDetail schemeDetail2 = schema.getSchemeDetail();
                Intrinsics.checkNotNull(schemeDetail2);
                if (schemeDetail2.couponInfo != null) {
                    SchemaDetail schemeDetail3 = schema.getSchemeDetail();
                    Intrinsics.checkNotNull(schemeDetail3);
                    CouponInfo couponInfo = schemeDetail3.couponInfo;
                    if (couponInfo == null || (title = couponInfo.getTitle()) == null) {
                        title = "";
                    }
                    if (title.length() > 0) {
                        SchemaDetail schemeDetail4 = schema.getSchemeDetail();
                        Intrinsics.checkNotNull(schemeDetail4);
                        CouponInfo couponInfo2 = schemeDetail4.couponInfo;
                        if (couponInfo2 != null) {
                            numValueOf = Integer.valueOf(couponInfo2.getCouponId());
                        } else {
                            numValueOf = null;
                        }
                        this.LJIIIIZZ = String.valueOf(C0G0D.LJI(numValueOf));
                    }
                }
            }
        } else {
            SchemaDetail schemeDetail5 = schema.getSchemeDetail();
            if (schemeDetail5 != null && schemeDetail5.getPoiName() != null) {
                try {
                    String queryParameter6 = Uri.parse(schema.getSchema()).getQueryParameter("id");
                    if (queryParameter6 == null) {
                        queryParameter6 = "";
                    }
                    this.LJII = queryParameter6;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bac.com9.ugc", "inbsc", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJII = "";
                    CrashlyticsWrapper.log(6, "ShareCommandActivity", ExceptionsKt__ExceptionsKt.stackTraceToString(e3));
                }
            }
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4(schema.getSchema());
        c1440650nU4.LIZLLL("token_form", type);
        c1440650nU4.LIZLLL("from_user_id", schema.getShareUserId());
        schema.setSchema(c1440650nU4.LJ());
        Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler$handleSchema$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:206:0x058c  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x0592  */
            /* JADX WARN: Removed duplicated region for block: B:303:0x0940  */
            /* JADX WARN: Removed duplicated region for block: B:390:0x0c16  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r41) {
                /*
                    Method dump skipped, instructions count: 3672
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.UgCommandDialogHandler$handleSchema$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        if (!z) {
            function1.invoke(Boolean.valueOf(UGClipboardUtils.INSTANCE.canReadClipboard()));
        } else if (!UGClipboardUtils.INSTANCE.canReadClipboard() && PopViewManager.LJFF().isEmpty()) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity)) {
                function1.invoke(Boolean.FALSE);
            } else {
                IDialogFrequencyService iDialogFrequencyServiceLIZLLL = DialogFrequencyServiceImpl.LIZLLL();
                if (iDialogFrequencyServiceLIZLLL != null && !iDialogFrequencyServiceLIZLLL.LIZIZ(DialogKey.DIALOG_CLIPBOARD_READ_PERMISSION)) {
                    function1.invoke(Boolean.TRUE);
                } else {
                    SearchClipboardPermissionDialog.Companion.getClass();
                    SearchClipboardPermissionDialog.callback = function1;
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, validTopActivity, (LifecycleOwner) validTopActivity), SearchBackFlowClipboardPermissionTrigger.LIZ);
                }
            }
        } else {
            function1.invoke(Boolean.TRUE);
        }
        int schemaType2 = schema.getSchemaType();
        if (Intrinsics.areEqual(reflowTime, "cold")) {
            HashMap map2 = new HashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            map2.put("stage", "popup");
            map2.put("time", Long.valueOf(jCurrentTimeMillis));
            map2.put("type", Integer.valueOf(schemaType2));
            C5738025l.LIZ(map2);
        }
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("token_type", this.LJI);
        map3.put("token_form", type);
        map3.put("to_user_id", C10W6.LJII(AccountProxyService.userService().getCurUser()));
        map3.put("schema_type", String.valueOf(schema.getSchemaType()));
        map3.put("from_user_id", schema.getShareUserId());
        SchemaDetail schemeDetail6 = schema.getSchemeDetail();
        if (schemeDetail6 != null) {
            userId = schemeDetail6.getUserId();
        } else {
            userId = null;
        }
        map3.put("be_shared_user_id", userId);
        SchemaDetail schemeDetail7 = schema.getSchemeDetail();
        if (schemeDetail7 != null && (video = schemeDetail7.getVideo()) != null) {
            awemeId = video.getAwemeId();
        } else {
            awemeId = null;
        }
        map3.put("group_id", awemeId);
        if (!StringExtKt.isNotNullOrEmpty(str4)) {
            if (!z) {
                str4 = "popup";
            } else {
                str4 = "search";
            }
        }
        map3.put("enter_method", str4);
        Uri uri = Uri.parse(command);
        if (uri.isOpaque() || (queryParameter = uri.getQueryParameter("meta_params")) == null || queryParameter.length() == 0 || (jsonElement = ((JsonObject) GsonUtil.fromJson(queryParameter, JsonObject.class)).get("scene_type")) == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        map3.put("scene_type", asString);
        String str6 = "live";
        if (Intrinsics.areEqual(this.LJI, "live")) {
            if (schema.getSchemaType() == 49) {
                str6 = "reply";
            }
            map3.put("room_type", str6);
        }
        try {
            if (Intrinsics.areEqual(this.LJI, UGCMonitor.EVENT_COMMENT)) {
                map3.put("comment_id", Uri.parse(schema.getSchema()).getQueryParameter("cid"));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.com9.ugc", "acom1typar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJII(schema.getLinkInfo(), map3);
        LJII(schema.getExtra(), map3);
        LJII(schema.getActivityInfo(), map3);
        try {
            if (schema.getSchemaType() == 70 && (str3 = map3.get("carrier_dep_info")) != null) {
                LJII(str3, map3);
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bac.com9.ugc", "addCarrierDepInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(schema.getActivityInfo()) && Intrinsics.areEqual(type, "pic") && !ShareTC21ServiceImpl.LJFF().LIZ(command)) {
            LJII(C022J.LIZIZ(C022J.LIZ(command), "activity_info"), map3);
        }
        schema.setCommonMobParams(map3);
        map3.putAll(PoiMobServiceImpl.LJJIJIL().LJFF(schema.getSchema()));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiLiveMobService.class, false);
        if (serviceFromMap != null) {
            iPoiLiveMobServiceLIZIZ = (IPoiLiveMobService) serviceFromMap;
        } else {
            iPoiLiveMobServiceLIZIZ = PoiLiveLocalLifeServiceImpl.LIZIZ();
        }
        map3.putAll(iPoiLiveMobServiceLIZIZ.LIZ(schema.getSchema(), command));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) schema.getCommonMobParams());
        eventMapBuilderNewBuilder.appendParam("from_iid", schema.getIid());
        eventMapBuilderNewBuilder.appendParam("request_id", schema.getRid());
        eventMapBuilderNewBuilder.appendParam("token_from", reflowTime);
        eventMapBuilderNewBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("is_search", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("schema_type", String.valueOf(schema.getSchemaType()));
        if (!TextUtils.isEmpty(LIZLLL(i))) {
            eventMapBuilderNewBuilder.appendParam("qr_code_type", LIZLLL(i));
        }
        if (!TextUtils.isEmpty(this.LJII)) {
            eventMapBuilderNewBuilder.appendParam("poi_id", this.LJII);
        }
        if (!TextUtils.isEmpty(this.LJIIJJI)) {
            eventMapBuilderNewBuilder.appendParam("common_extra", this.LJIIJJI);
        }
        if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
            eventMapBuilderNewBuilder.appendParam("coupon_id", this.LJIIIIZZ);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            eventMapBuilderNewBuilder.appendParam("activity_id", this.LJIIIZ);
        }
        if (!TextUtils.isEmpty(this.LJIIJ)) {
            eventMapBuilderNewBuilder.appendParam("activity_name", this.LJIIJ);
        }
        if (schema.getSchemaType() == 7) {
            C562180LuX c562180LuX = SharePoiDialog.Companion;
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            c562180LuX.getClass();
            if (SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
                SchemaDetail schemeDetail8 = schema.getSchemeDetail();
                if (schemeDetail8 == null || (poiShareInfo2 = schemeDetail8.getPoiShareInfo()) == null || (trackerParams = poiShareInfo2.getTrackerParams()) == null || (cityCode2 = trackerParams.getCityCode()) == null) {
                    cityCode2 = "";
                }
                if (PoiServiceImpl.LLJJJJLIIL().LIZ(cityCode2)) {
                    str5 = ProfileManager.VERSION;
                } else {
                    str5 = "0";
                }
            }
            SchemaDetail schemeDetail9 = schema.getSchemeDetail();
            if (schemeDetail9 != null && (poiShareInfo = schemeDetail9.getPoiShareInfo()) != null) {
                PoiTrackerParams trackerParams2 = poiShareInfo.getTrackerParams();
                if (trackerParams2 != null) {
                    poiBackendType = trackerParams2.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
                PoiTrackerParams trackerParams3 = poiShareInfo.getTrackerParams();
                if (trackerParams3 != null) {
                    poiId = trackerParams3.getPoiId();
                } else {
                    poiId = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
                eventMapBuilderNewBuilder = eventMapBuilderNewBuilder;
                PoiTrackerParams trackerParams4 = poiShareInfo.getTrackerParams();
                if (trackerParams4 != null) {
                    cityCode = trackerParams4.getCityCode();
                } else {
                    cityCode = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_city", cityCode);
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str5);
            }
        }
        if (schema.getSchemaType() == 45 && (schemeDetail = schema.getSchemeDetail()) != null && (poiGoodsShareInfo = schemeDetail.getPoiGoodsShareInfo()) != null) {
            PoiTrackerParams trackerParams5 = poiGoodsShareInfo.getTrackerParams();
            if (trackerParams5 != null) {
                productId = trackerParams5.getProductId();
            } else {
                productId = null;
            }
            eventMapBuilderNewBuilder.appendParam("product_id", productId);
        }
        try {
            String queryParameter7 = Uri.parse(schema.getSchema()).getQueryParameter("share_entry");
            if (queryParameter7 != null && !StringsKt__StringsKt.isBlank(queryParameter7)) {
                eventMapBuilderNewBuilder.appendParam("share_entry", queryParameter7);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bac.com9.ugc", "mseatok", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        if (schema.getSchemaType() == 1) {
            if (str != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(command);
                sb.append(" @");
                if (StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb), false, 2, null)) {
                    eventMapBuilderNewBuilder.appendParam("video_type", "publish_video");
                } else {
                    eventMapBuilderNewBuilder.appendParam("video_type", "none_publish_video");
                }
            }
            if (schema.getIsCanShowChat()) {
                eventMapBuilderNewBuilder.appendParam("show_enter_chat", ProfileManager.VERSION);
            }
        }
        final EventMapBuilder eventMapBuilder = eventMapBuilderNewBuilder;
        Task.call(new Callable() { // from class: X.0l90
            /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[PHI: r8
              0x005b: PHI (r8v3 com.ss.android.ugc.aweme.profile.model.User) = 
              (r8v1 com.ss.android.ugc.aweme.profile.model.User)
              (r8v5 com.ss.android.ugc.aweme.profile.model.User)
              (r8v5 com.ss.android.ugc.aweme.profile.model.User)
              (r8v5 com.ss.android.ugc.aweme.profile.model.User)
              (r8v5 com.ss.android.ugc.aweme.profile.model.User)
             binds: [B:21:0x0050, B:9:0x0039, B:11:0x003f, B:13:0x0045, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00b0 A[LOOP:0: B:33:0x00aa->B:35:0x00b0, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0110  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0154  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 382
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1350710l90.call():java.lang.Object");
            }
        }, MobClickHelper.getExecutorService());
    }
}
