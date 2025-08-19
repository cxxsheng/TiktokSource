package com.bytedance.im.core.internal.link.handler.notify.utils;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.utils.RealAsyncUpdateConvParams;
import com.bytedance.im.core.internal.link.handler.notify.utils.ThreadDbWriteAsyncUpdateConversationUtils;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.ThreadVersionRangeManager;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.search.split.FtsMsgUpdateHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ThreadDbWriteAsyncUpdateConversationUtils extends AsyncUpdateConversationUtils {
    public ThreadDbWriteAsyncUpdateConversationUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.utils.AsyncUpdateConversationUtils
    public final void o3(final RealAsyncUpdateConvParams realAsyncUpdateConvParams) {
        final Conversation conversation;
        logd("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg");
        ProcessNotifyResult processNotifyResult = realAsyncUpdateConvParams.LIZJ;
        SaveMsgResult saveMsgResult = realAsyncUpdateConvParams.LIZLLL;
        if (processNotifyResult != null && (conversation = processNotifyResult.LJIIIIZZ) != null && saveMsgResult != null && saveMsgResult.message != null) {
            conversation.getConversationId();
            getWriteMsgCacheManager().g3(saveMsgResult.message);
            i3("NewMsgNotifyHandlerMultiInstanceExt_realAsyncUpdateConversationAndSaveMsg", new ITaskRunnable() { // from class: X.14lI
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.im.core.internal.link.handler.notify.utils.RealAsyncUpdateConvParams] */
                /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Boolean, java.lang.Object] */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ISQLiteDatabase iSQLiteDatabaseG3;
                    boolean zP3;
                    boolean z;
                    boolean z2;
                    final ThreadDbWriteAsyncUpdateConversationUtils threadDbWriteAsyncUpdateConversationUtils = this.a;
                    ?? r1 = realAsyncUpdateConvParams;
                    threadDbWriteAsyncUpdateConversationUtils.getClass();
                    final SaveMsgResult saveMsgResult2 = r1.LIZLLL;
                    Message message = saveMsgResult2.message;
                    final Conversation conversation2 = r1.LIZJ.LJIIIIZZ;
                    final String conversationId = conversation2.getConversationId();
                    int i = r1.LJ;
                    final boolean z3 = r1.LJFF;
                    final boolean z4 = r1.LJI;
                    Map<String, Long> map = r1.LJII;
                    boolean zO3 = threadDbWriteAsyncUpdateConversationUtils.getIMDBManager().o3();
                    try {
                        threadDbWriteAsyncUpdateConversationUtils.logd("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg--startTransaction");
                        iSQLiteDatabaseG3 = threadDbWriteAsyncUpdateConversationUtils.getTransactionDelegate().g3("NewMsgNotifyHandler.saveMsgAndConvToDb");
                        try {
                            if (zO3) {
                                ?? r12 = (Boolean) threadDbWriteAsyncUpdateConversationUtils.getIMMessageDBProxy().v3(conversationId, "NewMsgNotifyHandler.saveMsgAndConvToDb", new Function0() { // from class: X.14my
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(threadDbWriteAsyncUpdateConversationUtils.p3(conversationId, saveMsgResult2));
                                    }
                                });
                                zP3 = Boolean.TRUE.equals(r12);
                                z = r12;
                            } else {
                                zP3 = threadDbWriteAsyncUpdateConversationUtils.p3(conversationId, saveMsgResult2);
                                z = r1;
                            }
                            try {
                                if (zP3) {
                                    try {
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        if (i == 7) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zO3) {
                                            boolean z5 = zP3;
                                            final boolean z6 = z2;
                                            zP3 = ((Boolean) threadDbWriteAsyncUpdateConversationUtils.getSplitConvDBProxy().u3("updateThreadWhenRecvMsg", new Function0() { // from class: X.14lj
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    ThreadDbWriteAsyncUpdateConversationUtils threadDbWriteAsyncUpdateConversationUtils2 = threadDbWriteAsyncUpdateConversationUtils;
                                                    return Boolean.valueOf(threadDbWriteAsyncUpdateConversationUtils2.getIMConversationDaoDelegate().updateConversationWhenRecvMsg(conversation2, z3, z6, z4));
                                                }
                                            })).booleanValue();
                                        } else {
                                            zP3 = threadDbWriteAsyncUpdateConversationUtils.getIMConversationDaoDelegate().updateConversationWhenRecvMsg(conversation2, z3, z2, z4);
                                        }
                                        try {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg--updateConversation: ");
                                            sb.append(zP3);
                                            threadDbWriteAsyncUpdateConversationUtils.logd(StringBuilderCache.release(sb));
                                            if (map != null) {
                                                map.put("updateConversationWhenRecvMsg", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                                            }
                                            threadDbWriteAsyncUpdateConversationUtils.j3(conversation2, i, map);
                                        } catch (Throwable th) {
                                            th = th;
                                            try {
                                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.not2.ut.thr13", "wrmsandcon8tdb", "java/lang/Throwable", ProfileManager.VERSION);
                                                threadDbWriteAsyncUpdateConversationUtils.loge("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg", th);
                                                IMMonitor.LIZLLL(threadDbWriteAsyncUpdateConversationUtils.imSdkContext, th);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg--endTransaction: ");
                                                sb2.append(false);
                                                threadDbWriteAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb2));
                                                threadDbWriteAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", false);
                                                threadDbWriteAsyncUpdateConversationUtils.getWriteMsgCacheManager().i3(message);
                                                zP3 = false;
                                                return Boolean.valueOf(zP3);
                                            } finally {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg--endTransaction: ");
                                                sb3.append(zP3);
                                                threadDbWriteAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb3));
                                                threadDbWriteAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", zP3);
                                                threadDbWriteAsyncUpdateConversationUtils.getWriteMsgCacheManager().i3(message);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z = zP3;
                                        zP3 = z;
                                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.not2.ut.thr13", "wrmsandcon8tdb", "java/lang/Throwable", ProfileManager.VERSION);
                                        threadDbWriteAsyncUpdateConversationUtils.loge("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg", th);
                                        IMMonitor.LIZLLL(threadDbWriteAsyncUpdateConversationUtils.imSdkContext, th);
                                        StringBuilder sb22 = StringBuilderCache.get();
                                        sb22.append("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg--endTransaction: ");
                                        sb22.append(false);
                                        threadDbWriteAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb22));
                                        threadDbWriteAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", false);
                                        threadDbWriteAsyncUpdateConversationUtils.getWriteMsgCacheManager().i3(message);
                                        zP3 = false;
                                        return Boolean.valueOf(zP3);
                                    }
                                } else {
                                    threadDbWriteAsyncUpdateConversationUtils.h3(i, message, saveMsgResult2.LIZ);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            zP3 = false;
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.not2.ut.thr13", "wrmsandcon8tdb", "java/lang/Throwable", ProfileManager.VERSION);
                            threadDbWriteAsyncUpdateConversationUtils.loge("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg", th);
                            IMMonitor.LIZLLL(threadDbWriteAsyncUpdateConversationUtils.imSdkContext, th);
                            StringBuilder sb222 = StringBuilderCache.get();
                            sb222.append("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg--endTransaction: ");
                            sb222.append(false);
                            threadDbWriteAsyncUpdateConversationUtils.logi(StringBuilderCache.release(sb222));
                            threadDbWriteAsyncUpdateConversationUtils.getTransactionDelegate().h3(iSQLiteDatabaseG3, "NewMsgNotifyHandler.saveMsgAndConvToDb", false);
                            threadDbWriteAsyncUpdateConversationUtils.getWriteMsgCacheManager().i3(message);
                            zP3 = false;
                            return Boolean.valueOf(zP3);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        iSQLiteDatabaseG3 = null;
                    }
                    return Boolean.valueOf(zP3);
                }
            }, new ITaskCallback() { // from class: X.14lU
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ThreadDbWriteAsyncUpdateConversationUtils threadDbWriteAsyncUpdateConversationUtils = this.a;
                    Conversation conversation2 = conversation;
                    RealAsyncUpdateConvParams realAsyncUpdateConvParams2 = realAsyncUpdateConvParams;
                    threadDbWriteAsyncUpdateConversationUtils.getClass();
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NewMsgNotifyHandler.realAsyncUpdateConversation--realAsyncUpdateConversationAndSaveMsg: ");
                    sb.append(zBooleanValue);
                    threadDbWriteAsyncUpdateConversationUtils.logd(StringBuilderCache.release(sb));
                    ProcessNotifyResult processNotifyResult2 = realAsyncUpdateConvParams2.LIZJ;
                    if (!processNotifyResult2.LIZIZ && !processNotifyResult2.LIZJ) {
                        int i = realAsyncUpdateConvParams2.LIZIZ;
                        int i2 = realAsyncUpdateConvParams2.LJ;
                        NewMessageNotify newMessageNotify = realAsyncUpdateConvParams2.LIZ;
                        Map<String, Long> map = realAsyncUpdateConvParams2.LJII;
                        if (!zBooleanValue) {
                            ThreadVersionRangeManager threadVersionRangeManager = threadDbWriteAsyncUpdateConversationUtils.getThreadVersionRangeManager();
                            int iI3 = threadVersionRangeManager.i3(newMessageNotify.pre_thread_version);
                            if (iI3 != -1) {
                                threadVersionRangeManager.p3(iI3, newMessageNotify.thread_version.longValue(), newMessageNotify.pre_thread_version.longValue());
                                threadVersionRangeManager.j3();
                                threadVersionRangeManager.q3(i);
                            }
                        } else {
                            ThreadVersionRangeManager threadVersionRangeManager2 = threadDbWriteAsyncUpdateConversationUtils.getThreadVersionRangeManager();
                            int iI32 = threadVersionRangeManager2.i3(newMessageNotify.pre_thread_version);
                            TempVersionRangeManager.ProcessingVersion processingVersionI3 = ((TempVersionRangeManager.TempVersionRange) threadDbWriteAsyncUpdateConversationUtils.getTempVersionRangeManager().d.getValue()).i3(newMessageNotify.thread_version);
                            if (iI32 != -1) {
                                threadVersionRangeManager2.k3(iI32, newMessageNotify.thread_version.longValue());
                            } else if (processingVersionI3 != null) {
                                threadVersionRangeManager2.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
                            }
                            threadVersionRangeManager2.j3();
                            threadVersionRangeManager2.q3(i);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(processNotifyResult2.LJII);
                            threadDbWriteAsyncUpdateConversationUtils.getLeakMsgRepairManager().LJIIZILJ(processNotifyResult2.LJIIIIZZ.getConversationId(), arrayList);
                        }
                        threadDbWriteAsyncUpdateConversationUtils.j3(conversation2, i2, map);
                    }
                }
            });
        }
    }

    public final boolean p3(final String str, SaveMsgResult saveMsgResult) {
        boolean zUpdateMessage;
        final Message message = saveMsgResult.message;
        if (saveMsgResult.LIZ) {
            zUpdateMessage = getIMMsgDaoDelegate().insertMessage(message);
            if (zUpdateMessage) {
                ((FtsMsgUpdateHelper) getInstance(FtsMsgUpdateHelper.class)).h3(message);
            }
        } else {
            zUpdateMessage = getIMMsgDaoDelegate().updateMessage(message, saveMsgResult.LIZLLL, saveMsgResult.LJ);
        }
        final ReferenceInfo referenceInfo = message.getReferenceInfo();
        if (referenceInfo != null) {
            writeKvDB("ThreadDbWriteAsync.updateReference", DbExePriority.NORMAL, new ITaskRunnable(str, message, referenceInfo) { // from class: X.14js
                public final /* synthetic */ Message b;
                public final /* synthetic */ ReferenceInfo c;

                {
                    this.b = message;
                    this.c = referenceInfo;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ThreadDbWriteAsyncUpdateConversationUtils threadDbWriteAsyncUpdateConversationUtils = this.a;
                    Message message2 = this.b;
                    ReferenceInfo referenceInfo2 = this.c;
                    InterfaceC20381214iF iMMsgKvDaoDelegate = threadDbWriteAsyncUpdateConversationUtils.getIMMsgKvDaoDelegate();
                    String uuid = message2.getUuid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ref_");
                    sb.append(referenceInfo2.referenced_message_id);
                    iMMsgKvDaoDelegate.Z2(uuid, StringBuilderCache.release(sb), GsonProtectorUtils.toJson(GsonUtil.getGson(), referenceInfo2));
                    return null;
                }
            });
        }
        return zUpdateMessage;
    }
}
