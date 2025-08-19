package com.bytedance.im.core.internal.utils;

import O.O;
import X.C20411614n9;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.GroupCheckUserInfoFallbackConfig;
import com.bytedance.im.core.abtest.StrangerMsgPullReasonConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.LogEliminator;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkDeleteConversationOptAB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImUnReadGroupOwnerMsgFallbackSettingSettings;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.ConversationErrorUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConversationBaseInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.repair.handler.PullConversationMsgHandler;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public class CommonUtil extends MultiInstanceBaseObject implements ICommonUtil {
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    public static final Date c = new Date();
    public final C20411614n9 a;

    public static String k3(int i) {
        if (i == 0) {
            return "init";
        }
        if (i == 6) {
            return "token";
        }
        if (i == 2) {
            return "cursor";
        }
        if (i == 3) {
            return "net";
        }
        if (i == 4) {
            return "manual";
        }
        switch (i) {
            case 8:
                return "poll";
            case 9:
                return "migrate";
            case 10:
                return "enterchat";
            default:
                return "other";
        }
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long addProperty(long j, long j2) {
        return j | j2;
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final String getSafeString(String str) {
        return str == null ? "" : str;
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final boolean hasProperty(long j, long j2) {
        return (j & j2) == j2;
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long removeProperty(long j, long j2) {
        return j & j2;
    }

    public final boolean l3() {
        return getSPUtils().a.getBoolean("mark_conv_delete", false);
    }

    public final boolean h3() {
        try {
            return getIMClient().getOptions().unreadConfig.a;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "enabizunrcou", "java/lang/Exception", ProfileManager.VERSION);
            logi("enableBizUnreadCount exception");
            return false;
        }
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final boolean isStrangerSyncOptimization() {
        if (getSPUtils().X3()) {
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!context.isPigeon()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final int[] c1() {
        int[] iArr = getIMClient().getOptions().initInboxType;
        if (iArr == null) {
            getIMClient().getBusinessDepend().LIZ("getInboxes_null", "getInboxes");
            return getIMClient().getOptions().supportInboxType;
        }
        return iArr;
    }

    public final boolean m3() {
        boolean z;
        if (!this.imSdkContext.isPigeon() && getCommonUtil().l3()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("judgeMarkDelConvSecond: ");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long convertToKB(long j) {
        return j / 1024;
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long getLong(String str) {
        return getLong(str, 0L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14n9] */
    public CommonUtil(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new ITaskRunnable() { // from class: X.14n9
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z;
                final CommonUtil commonUtil = this.a;
                SimpleDateFormat simpleDateFormat = CommonUtil.b;
                if (!commonUtil.imSdkContext.isPigeon()) {
                    if (!commonUtil.getSPUtils().a.getBoolean("mark_conv_delete", false)) {
                        SPUtils sPUtils = commonUtil.getSPUtils();
                        sPUtils.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IMSDK_SPUtils setMarkConvDelete:");
                        sb.append(true);
                        sPUtils.logi(StringBuilderCache.release(sb));
                        sPUtils.a.putBoolean("mark_conv_delete", true);
                    }
                } else if (commonUtil.getSPUtils().a.getBoolean("mark_conv_delete", false)) {
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14nE
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            CommonUtil commonUtil2 = commonUtil;
                            SimpleDateFormat simpleDateFormat2 = CommonUtil.b;
                            return Boolean.valueOf(commonUtil2.getIMConversationDaoDelegate().LJJ(false));
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14nB
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            CommonUtil commonUtil2 = commonUtil;
                            SimpleDateFormat simpleDateFormat2 = CommonUtil.b;
                            commonUtil2.getClass();
                            if (((Boolean) obj).booleanValue()) {
                                SPUtils sPUtils2 = commonUtil2.getSPUtils();
                                sPUtils2.getClass();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("IMSDK_SPUtils setMarkConvDelete:");
                                sb2.append(false);
                                sPUtils2.logi(StringBuilderCache.release(sb2));
                                sPUtils2.a.putBoolean("mark_conv_delete", false);
                            }
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("CommonUtil_migrateMarkDelConv", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
                    dbTaskParams.LJFF = iTaskCallback;
                    commonUtil.executeDB(dbTaskParams);
                }
                boolean z2 = !commonUtil.imSdkContext.isPigeon();
                IMSdkContext context = commonUtil.imSdkContext;
                Intrinsics.checkNotNullParameter(context, "context");
                if (ImUnReadGroupOwnerMsgFallbackSettingSettings.LIZ(context).length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                final String str = "un_read_group_owner_msg_opt";
                if (!commonUtil.getSPUtils().E3("un_read_group_owner_msg_opt")) {
                    if (z2) {
                        commonUtil.getSPUtils().I4("un_read_group_owner_msg_opt", true);
                    }
                } else if (!z2 && z) {
                    ITaskRunnable iTaskRunnable2 = new ITaskRunnable() { // from class: X.14nA
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            CommonUtil commonUtil2 = commonUtil;
                            SimpleDateFormat simpleDateFormat2 = CommonUtil.b;
                            String strLIZ = ImUnReadGroupOwnerMsgFallbackSettingSettings.LIZ(commonUtil2.imSdkContext);
                            if (TextUtils.isEmpty(strLIZ)) {
                                commonUtil2.loge("the fallback key is empty");
                                return Boolean.FALSE;
                            }
                            return Boolean.valueOf(commonUtil2.getIMConversationDaoDelegate().removeAllTargetLocalExt(Arrays.asList((Object[]) strLIZ.split("&").clone())));
                        }
                    };
                    ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14nF
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            CommonUtil commonUtil2 = commonUtil;
                            String str2 = str;
                            SimpleDateFormat simpleDateFormat2 = CommonUtil.b;
                            commonUtil2.getClass();
                            if (((Boolean) obj).booleanValue()) {
                                commonUtil2.getSPUtils().I4(str2, false);
                            }
                        }
                    };
                    DbTaskParams dbTaskParams2 = new DbTaskParams("CommonUtil_migrateUnReadGroupOwnerOpt", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable2);
                    dbTaskParams2.LJFF = iTaskCallback2;
                    commonUtil.executeDB(dbTaskParams2);
                }
                SPUtils sPUtils2 = commonUtil.getSPUtils();
                boolean z3 = sPUtils2.a.getBoolean("previous_last_msg_exp", false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMSDK_SPUtils getPreviousLastMsgExpStatus value:");
                sb2.append(z3);
                sPUtils2.logi(StringBuilderCache.release(sb2));
                SPUtils sPUtils3 = commonUtil.getSPUtils();
                sPUtils3.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMSDK_SPUtils setPreviousLastMsgExpStatus value:");
                sb3.append(true);
                sPUtils3.logi(StringBuilderCache.release(sb3));
                sPUtils3.a.putBoolean("previous_last_msg_exp", true);
                try {
                    SPUtils sPUtils4 = commonUtil.getSPUtils();
                    if (!sPUtils4.a.getBoolean(sPUtils4.f4("first_process_error_conv_new"), true)) {
                        SPUtils sPUtils5 = commonUtil.getSPUtils();
                        sPUtils5.getClass();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("IMSDK_SPUtils setKeyFirstProcessErrorConv: ");
                        sb4.append(true);
                        sPUtils5.logi(StringBuilderCache.release(sb4));
                        sPUtils5.a.putBoolean(sPUtils5.f4("first_process_error_conv_new"), true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "pralercon8", "java/lang/Exception", ProfileManager.VERSION);
                    commonUtil.getIMPerfMonitor().monitorInterceptInsertConv(e, "processAllErrorConvException");
                }
                final ConversationErrorUtils conversationErrorUtils = commonUtil.getConversationErrorUtils();
                IMSdkContext context2 = conversationErrorUtils.imSdkContext;
                Intrinsics.checkNotNullParameter(context2, "context");
                ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
                GroupCheckUserInfoFallbackConfig groupCheckUserInfoFallbackConfig = new GroupCheckUserInfoFallbackConfig();
                aBSettingsManager.getClass();
                if (((GroupCheckUserInfoFallbackConfig) ABSettingsManager.LIZLLL(context2, "im_sdk_group_check_user_info_fallback", groupCheckUserInfoFallbackConfig, true)).LIZIZ()) {
                    SPUtils sPUtils6 = conversationErrorUtils.getSPUtils();
                    sPUtils6.a.putBoolean(sPUtils6.f4("key_error_group_clear"), false);
                    conversationErrorUtils.getIMHandlerCenter().runInMainThread(new Runnable() { // from class: com.bytedance.im.core.internal.utils.ConversationErrorUtils$processHistoryGroupError$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws NumberFormatException {
                            final ConversationErrorUtils conversationErrorUtils2 = conversationErrorUtils;
                            SPUtils sPUtils7 = conversationErrorUtils2.getSPUtils();
                            String string = sPUtils7.a.getString(sPUtils7.f4("mark_del_error_conv"), "");
                            if (!Intrinsics.areEqual(string, "")) {
                                Intrinsics.checkNotNull(string);
                                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
                                ArrayList arrayList = new ArrayList();
                                for (String str2 : strArr) {
                                    if (!Intrinsics.areEqual(str2, "")) {
                                        long j = Long.parseLong(str2);
                                        int i = IMEnum.ConversationType.GROUP_CHAT;
                                        if (!arrayList.contains(new ConversationBaseInfo(str2, j, i))) {
                                            arrayList.add(new ConversationBaseInfo(str2, j, i));
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    conversationErrorUtils2.a = arrayList.size();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        final ConversationBaseInfo conversationBaseInfo = (ConversationBaseInfo) it.next();
                                        new PullConversationMsgHandler(conversationErrorUtils2.imSdkContext, new IRequestListener<MessageBody>() { // from class: com.bytedance.im.core.internal.utils.ConversationErrorUtils$fixAllConvsMsg$1
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError error) {
                                                Intrinsics.checkNotNullParameter(error, "error");
                                                ConversationErrorUtils conversationErrorUtils3 = conversationErrorUtils2;
                                                String conversationId = conversationBaseInfo.LIZ;
                                                Intrinsics.checkNotNullExpressionValue(conversationId, "conversationId");
                                                conversationErrorUtils3.g3(conversationId);
                                            }

                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onSuccess(MessageBody messageBody) {
                                                MessageBody messageBody2 = messageBody;
                                                if (messageBody2 != null) {
                                                    if (ImSdkWaitCheckerOptAB.LIZ(conversationErrorUtils2.imSdkContext)) {
                                                        conversationErrorUtils2.getDelayTaskWrapperManager().a.k3(0, 500L, null, messageBody2);
                                                    } else {
                                                        conversationErrorUtils2.getWaitChecker().j3(0, messageBody2, null);
                                                    }
                                                }
                                                ConversationErrorUtils conversationErrorUtils3 = conversationErrorUtils2;
                                                String conversationId = conversationBaseInfo.LIZ;
                                                Intrinsics.checkNotNullExpressionValue(conversationId, "conversationId");
                                                conversationErrorUtils3.g3(conversationId);
                                            }
                                        }).G3(0, conversationBaseInfo.LIZIZ, conversationBaseInfo.LIZJ, 0L, conversationBaseInfo.LIZ);
                                    }
                                }
                            }
                        }
                    });
                }
                commonUtil.n3(new Runnable() { // from class: X.14nC
                    @Override // java.lang.Runnable
                    public final void run() {
                        final CommonUtil commonUtil2 = commonUtil;
                        SimpleDateFormat simpleDateFormat2 = CommonUtil.b;
                        commonUtil2.getClass();
                        commonUtil2.executeDB(new DbTaskParams("CommonUtil_migrateLastHintMessage", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14nD
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                CommonUtil commonUtil3 = commonUtil2;
                                SimpleDateFormat simpleDateFormat3 = CommonUtil.b;
                                commonUtil3.logi("rollback last hint message");
                                commonUtil3.getIMConversationDaoDelegate().LLLL();
                                return null;
                            }
                        }));
                    }
                }, "im_message_not_float_and_not_hint", commonUtil.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint());
                commonUtil.getGroupMemberHelper().h3();
                commonUtil.n3(new Runnable() { // from class: X.14nG
                    @Override // java.lang.Runnable
                    public final void run() {
                        CommonUtil commonUtil2 = commonUtil;
                        SimpleDateFormat simpleDateFormat2 = CommonUtil.b;
                        commonUtil2.getClass();
                        ((DeleteConversationUtil) commonUtil2.getInstance(DeleteConversationUtil.class)).n3();
                    }
                }, "im_sdk_delete_conv_opt", ImSdkDeleteConversationOptAB.LIZIZ(commonUtil.imSdkContext));
                return null;
            }
        };
    }

    public static int o3(List list) {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final boolean g3(Integer num) {
        LogEliminator logEliminator = getIMClient().getLogEliminator();
        if (logEliminator != null && logEliminator.eliminateLog(num)) {
            return true;
        }
        return false;
    }

    public final String p3(Object obj) {
        try {
            return GsonUtil.getGson().toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.ut.com22", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            loge("toJson", th);
            return "";
        }
    }

    public final boolean q3(int i) {
        if (!isStrangerSyncOptimization()) {
            return false;
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        StrangerMsgPullReasonConfig strangerMsgPullReasonConfig = new StrangerMsgPullReasonConfig(false, CollectionsKt__CollectionsKt.arrayListOf(0, 3, 4));
        aBSettingsManager.getClass();
        if (!((StrangerMsgPullReasonConfig) ABSettingsManager.LIZLLL(context, "im_stranger_pull_param_opt", strangerMsgPullReasonConfig, false)).LIZIZ(i)) {
            return false;
        }
        return true;
    }

    public final boolean getBoolean(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gboo", "java/lang/Exception", ProfileManager.VERSION);
            loge("CommonUtil", e);
            return z;
        }
    }

    public final int getInt(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gint3", "java/lang/Exception", ProfileManager.VERSION);
            loge("CommonUtil", e);
            return i;
        }
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long getLong(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "glon", "java/lang/Exception", ProfileManager.VERSION);
            loge("CommonUtil", e);
            return j;
        }
    }

    public final float j3(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return f;
        }
        try {
            return Float.parseFloat(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gfl", "java/lang/Exception", ProfileManager.VERSION);
            loge("CommonUtil", e);
            return f;
        }
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final String LLLLIIL(Collection<?> collection, String str) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator<?> it = collection.iterator();
            int i = 0;
            while (it.hasNext()) {
                sb.append(it.next());
                if (i < collection.size() - 1) {
                    sb.append(str);
                }
                i++;
            }
            return sb.toString();
        }
        return "";
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final String Z1(String str, Collection collection) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (Object obj : collection) {
                sb.append('\'');
                sb.append(obj);
                sb.append('\'');
                if (i < collection.size() - 1) {
                    sb.append(str);
                }
                i++;
            }
            return sb.toString();
        }
        return "";
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long getCursorLongValue(ICursor iCursor, String str) {
        try {
            return getCursorLongValue(iCursor, iCursor.getColumnIndex(str), str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gcurlonva", "java/lang/Exception", ProfileManager.VERSION);
            loge(O.C("getCursorLongValue error, column name: ", str));
            getIMPerfMonitor().U3(str);
            return 0L;
        }
    }

    public final int i3(ICursor iCursor, String str) {
        try {
            return getCursorIntValue(iCursor, iCursor.getColumnIndex(str), str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gcurint3va", "java/lang/Exception", ProfileManager.VERSION);
            loge(O.C("getCursorIntValue error, column name: ", str));
            getIMPerfMonitor().U3(str);
            return 0;
        }
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final int getCursorIntValue(ICursor iCursor, int i, String str) {
        try {
            return iCursor.getInt(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gcurint3va", "java/lang/Exception", ProfileManager.VERSION);
            loge(O.C("getCursorIntValue error, column name: ", str));
            getIMPerfMonitor().U3(str);
            return 0;
        }
    }

    public final void n3(Runnable runnable, String str, boolean z) {
        if (!getSPUtils().E3(str)) {
            if (z) {
                getSPUtils().I4(str, true);
            }
        } else {
            if (z) {
                return;
            }
            runnable.run();
            getSPUtils().I4(str, false);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.ICommonUtil
    public final long getCursorLongValue(ICursor iCursor, int i, String str) {
        try {
            return iCursor.getLong(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.com22", "gcurlonva", "java/lang/Exception", ProfileManager.VERSION);
            loge(O.C("getCursorLongValue error, column name: ", str));
            getIMPerfMonitor().U3(str);
            return 0L;
        }
    }
}
