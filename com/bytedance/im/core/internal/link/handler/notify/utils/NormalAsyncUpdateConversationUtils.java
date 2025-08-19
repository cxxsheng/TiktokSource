package com.bytedance.im.core.internal.link.handler.notify.utils;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.utils.NormalAsyncUpdateConversationUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.RealAsyncUpdateConvParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.RecentLinkRangeManager;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes37.dex */
public class NormalAsyncUpdateConversationUtils extends AsyncUpdateConversationUtils {
    public NormalAsyncUpdateConversationUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.utils.AsyncUpdateConversationUtils
    public final void o3(final RealAsyncUpdateConvParams realAsyncUpdateConvParams) {
        final Conversation conversation;
        logd("NewMsgNotifyHandler.realAsyncUpdateConversation");
        ProcessNotifyResult processNotifyResult = realAsyncUpdateConvParams.LIZJ;
        if (processNotifyResult != null && (conversation = processNotifyResult.LJIIIIZZ) != null) {
            conversation.getConversationId();
            i3("NewMsgNotifyHandlerMultiInstanceExt_realAsyncUpdateConversation", new ITaskRunnable() { // from class: X.14lJ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean z;
                    NormalAsyncUpdateConversationUtils normalAsyncUpdateConversationUtils = this.a;
                    Conversation conversation2 = conversation;
                    RealAsyncUpdateConvParams realAsyncUpdateConvParams2 = realAsyncUpdateConvParams;
                    normalAsyncUpdateConversationUtils.getClass();
                    boolean z2 = realAsyncUpdateConvParams2.LJFF;
                    Map<String, Long> map = realAsyncUpdateConvParams2.LJII;
                    int i = realAsyncUpdateConvParams2.LJ;
                    boolean z3 = realAsyncUpdateConvParams2.LJI;
                    boolean z4 = true;
                    boolean z5 = false;
                    if (i == 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ISQLiteDatabase iSQLiteDatabaseG3 = null;
                    try {
                        try {
                            normalAsyncUpdateConversationUtils.logd("NewMsgNotifyHandler.realAsyncUpdateConversation--startTransaction");
                            iSQLiteDatabaseG3 = normalAsyncUpdateConversationUtils.getTransactionDelegate().g3("NewMsgNotifyHandler.saveMsgAndConvToDb");
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            if (!normalAsyncUpdateConversationUtils.getIMConversationDaoDelegate().updateConversationWhenRecvMsg(conversation2, z2, z, z3) || !normalAsyncUpdateConversationUtils.getIMConversationUnreadCountDaoDelegate().LJJJJIZL(conversation2)) {
                                z4 = false;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("NewMsgNotifyHandler.realAsyncUpdateConversation--updateConversation: ");
                            sb.append(z4);
                            normalAsyncUpdateConversationUtils.logd(StringBuilderCache.release(sb));
                            if (map != null) {
                                map.put("updateConversationWhenRecvMsg", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("NewMsgNotifyHandler.realAsyncUpdateConversation--endTransaction2: ");
                            sb2.append(z4);
                            normalAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb2));
                            normalAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", z4);
                            z5 = z4;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.nor26", "wrcon3tdb", "java/lang/Exception", ProfileManager.VERSION);
                            normalAsyncUpdateConversationUtils.loge("NewMsgNotifyHandler.realAsyncUpdateConversation", e);
                            IMMonitor.LIZLLL(normalAsyncUpdateConversationUtils.imSdkContext, e);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("NewMsgNotifyHandler.realAsyncUpdateConversation--endTransaction2: ");
                            sb3.append(false);
                            normalAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb3));
                            normalAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", false);
                        }
                        return Boolean.valueOf(z5);
                    } catch (Throwable th) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("NewMsgNotifyHandler.realAsyncUpdateConversation--endTransaction2: ");
                        sb4.append(false);
                        normalAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb4));
                        normalAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", false);
                        throw th;
                    }
                }
            }, new ITaskCallback() { // from class: X.14lS
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    NormalAsyncUpdateConversationUtils normalAsyncUpdateConversationUtils = this.a;
                    Conversation conversation2 = conversation;
                    RealAsyncUpdateConvParams realAsyncUpdateConvParams2 = realAsyncUpdateConvParams;
                    normalAsyncUpdateConversationUtils.getClass();
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NewMsgNotifyHandler.realAsyncUpdateConversation--updateConversation: ");
                    sb.append(zBooleanValue);
                    normalAsyncUpdateConversationUtils.logd(StringBuilderCache.release(sb));
                    int i = realAsyncUpdateConvParams2.LIZIZ;
                    int i2 = realAsyncUpdateConvParams2.LJ;
                    NewMessageNotify newMessageNotify = realAsyncUpdateConvParams2.LIZ;
                    ProcessNotifyResult processNotifyResult2 = realAsyncUpdateConvParams2.LIZJ;
                    Map<String, Long> map = realAsyncUpdateConvParams2.LJII;
                    if (!zBooleanValue) {
                        if (normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().k3()) {
                            int iI3 = normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().i3(newMessageNotify.previous_conversation_version);
                            if (iI3 != -1) {
                                normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().n3(iI3, newMessageNotify.conversation_version.longValue(), newMessageNotify.previous_conversation_version.longValue());
                                normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().j3();
                                normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().o3(i);
                            }
                        } else {
                            normalAsyncUpdateConversationUtils.getSPUtils().M4(i, newMessageNotify.previous_conversation_version.longValue());
                        }
                    } else {
                        RecentLinkRangeManager recentLinkRangeManager = normalAsyncUpdateConversationUtils.getRecentLinkRangeManager();
                        if (normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().k3()) {
                            int iI32 = normalAsyncUpdateConversationUtils.getRecentLinkRangeManager().i3(newMessageNotify.previous_conversation_version);
                            TempVersionRangeManager.ProcessingVersion processingVersionI3 = ((TempVersionRangeManager.TempVersionRange) normalAsyncUpdateConversationUtils.getTempVersionRangeManager().a.getValue()).i3(newMessageNotify.conversation_version);
                            if (iI32 != -1) {
                                recentLinkRangeManager.l3(iI32, newMessageNotify.conversation_version.longValue());
                            } else if (processingVersionI3 != null) {
                                recentLinkRangeManager.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
                            }
                            recentLinkRangeManager.j3();
                            recentLinkRangeManager.o3(i);
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(processNotifyResult2.LJII);
                        normalAsyncUpdateConversationUtils.getLeakMsgRepairManager().LJIIZILJ(processNotifyResult2.LJIIIIZZ.getConversationId(), arrayList);
                    }
                    normalAsyncUpdateConversationUtils.j3(conversation2, i2, map);
                }
            });
        }
    }
}
