package com.bytedance.im.core.stranger.handler.mi;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.stranger.StrangerListModel$requestMore$1;
import com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetRecentStrangerHandlerMultiInstanceExt extends MultiInstanceBaseObject {
    public long a;
    public boolean b;
    public boolean c;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void i3() {
        DbTaskParams dbTaskParams = new DbTaskParams("GetRecentStrangerHandlerMultiInstanceExt_trimStranger", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt$trimStranger$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long jMayTrimStranger;
                GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt = this.a;
                if (!getRecentStrangerHandlerMultiInstanceExt.c && !getRecentStrangerHandlerMultiInstanceExt.b) {
                    List<IStrangerListModel> list = getRecentStrangerHandlerMultiInstanceExt.getStrangerManager().a;
                    if (list != null && ((ArrayList) list).size() > 0) {
                        this.a.loge("trimStranger blocked by list model alive");
                    } else {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt2 = this.a;
                        if (jUptimeMillis - getRecentStrangerHandlerMultiInstanceExt2.a < 180000) {
                            getRecentStrangerHandlerMultiInstanceExt2.loge("trimStranger blocked by time");
                        } else {
                            getRecentStrangerHandlerMultiInstanceExt2.a = jUptimeMillis;
                            ISQLiteDatabase iSQLiteDatabaseG3 = null;
                            try {
                                if (getRecentStrangerHandlerMultiInstanceExt2.getIMDBManager().o3()) {
                                    jMayTrimStranger = ((Number) this.a.getSplitConvDBProxy().u3("trimStranger", new ALambdaS872S0100000_41(this.a, 97))).longValue();
                                } else {
                                    iSQLiteDatabaseG3 = this.a.getTransactionDelegate().g3("trimStranger");
                                    jMayTrimStranger = this.a.getIMConversationDaoDelegate().mayTrimStranger();
                                }
                                this.a.getTransactionDelegate().h3(iSQLiteDatabaseG3, "trimStranger", true);
                            } catch (Throwable th) {
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.str3.ha.mi.GetRecentStrangerHandlerMultiInstanceExt$trimStranger$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                                    this.a.loge("trimStranger", th);
                                    IMMonitor.LIZLLL(this.a.imSdkContext, th);
                                    this.a.getTransactionDelegate().h3(null, "trimStranger", false);
                                    jMayTrimStranger = -1;
                                } catch (Throwable th2) {
                                    this.a.getTransactionDelegate().h3(null, "trimStranger", false);
                                    throw th2;
                                }
                            }
                            long jN3 = this.a.getSPUtils().N3();
                            this.a.logi("update, loadMoreVersion:" + jN3 + ", trimVersion:" + jMayTrimStranger);
                            if (jN3 < jMayTrimStranger) {
                                this.a.getSPUtils().R4(jMayTrimStranger);
                            }
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trimStranger blocked by loading now:");
                    sb.append(this.a.c);
                    sb.append(", ");
                    sb.append(this.a.b);
                    getRecentStrangerHandlerMultiInstanceExt.loge(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
        dbTaskParams.LJI = this.imSdkContext.getIIMUtilService().getExecutorFactory().LLLLLLLLL();
        executeDB(dbTaskParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRecentStrangerHandlerMultiInstanceExt(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void g3(final Long l, final StrangerListModel$requestMore$1 strangerListModel$requestMore$1) {
        final int i = 0;
        callInReceiveThread("GetRecentStrangerHandlerMultiInstanceExt_loadMore", new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt$loadMore$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long jN3;
                GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt = this.a;
                if (getRecentStrangerHandlerMultiInstanceExt.b) {
                    getRecentStrangerHandlerMultiInstanceExt.loge("loadMore blocked by loading now");
                    final IPageRequestListener<List<Conversation>> iPageRequestListener = strangerListModel$requestMore$1;
                    ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt$loadMore$1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IPageRequestListener<List<Conversation>> iPageRequestListener2 = iPageRequestListener;
                            if (iPageRequestListener2 != null) {
                                IMError iMError = IMError.LIZIZ().LIZ;
                                iMError.LIZIZ = 10000;
                                iPageRequestListener2.onFailure(iMError);
                            }
                        }
                    });
                } else {
                    Long l2 = l;
                    if (l2 != null) {
                        jN3 = l2.longValue();
                    } else {
                        jN3 = getRecentStrangerHandlerMultiInstanceExt.getSPUtils().N3();
                    }
                    if (jN3 <= 0) {
                        GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt2 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadMore blocked by invalid loadMoreVersion:");
                        sb.append(jN3);
                        sb.append(", startVersion:");
                        sb.append(l);
                        getRecentStrangerHandlerMultiInstanceExt2.loge(StringBuilderCache.release(sb));
                        final IPageRequestListener<List<Conversation>> iPageRequestListener2 = strangerListModel$requestMore$1;
                        ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt$loadMore$1.2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IPageRequestListener<List<Conversation>> iPageRequestListener3 = iPageRequestListener2;
                                if (iPageRequestListener3 != null) {
                                    iPageRequestListener3.onResult(new ArrayList(), 0L, false);
                                }
                            }
                        });
                    } else {
                        this.a.b = true;
                        GetRecentStrangerHandler getRecentStrangerHandler = new GetRecentStrangerHandler(this.a.imSdkContext, strangerListModel$requestMore$1, "load_more", i, GetRecentStrangerHandler.LoadMode.LOAD_MORE);
                        getRecentStrangerHandler.h = 0L;
                        getRecentStrangerHandler.G3(jN3, 0L);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void h3(final int i, final String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        callInReceiveThread("GetRecentStrangerHandlerMultiInstanceExt_refresh", new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt$refresh$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt = this.a;
                if (getRecentStrangerHandlerMultiInstanceExt.c) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refresh blocked by loading now, source:");
                    sb.append(source);
                    getRecentStrangerHandlerMultiInstanceExt.loge(StringBuilderCache.release(sb));
                } else {
                    getRecentStrangerHandlerMultiInstanceExt.c = true;
                    GetRecentStrangerHandler getRecentStrangerHandler = new GetRecentStrangerHandler(this.a.imSdkContext, null, source, i, GetRecentStrangerHandler.LoadMode.REFRESH);
                    long jO3 = this.a.getSPUtils().O3();
                    getRecentStrangerHandler.h = jO3;
                    getRecentStrangerHandler.G3(Long.MAX_VALUE, jO3);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
