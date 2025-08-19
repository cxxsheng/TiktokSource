package com.bytedance.im.core.model;

import X.InterfaceC559720LqZ;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FTSSearchModel extends MultiInstanceBaseObject implements InterfaceC559720LqZ {
    public volatile boolean a;
    public volatile boolean b;

    public final void h3() {
        long millis = TimeUnit.SECONDS.toMillis(5L);
        final int i = 1000;
        DbTaskParams dbTaskParams = new DbTaskParams("tryBuildFtsIndexIfNeedDelayV2", DbType.SPLIT_FTS, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.model.FTSSearchModel$tryBuildFtsIndexIfNeedDelayV2Inner$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                if (!this.a.a) {
                    FTSSearchModel fTSSearchModel = this.a;
                    int i2 = i;
                    synchronized (fTSSearchModel) {
                        if (!fTSSearchModel.a) {
                            fTSSearchModel.a = true;
                            fTSSearchModel.g3(i2, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
        dbTaskParams.LJIIJJI = millis;
        dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
        executeDB(dbTaskParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTSSearchModel(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC559720LqZ
    public final List<ConversationCoreInfo> x1(String str) {
        return getFTSSearchGroupDaoDelegate().LLL(str);
    }

    @Override // X.InterfaceC559720LqZ
    public final void LLLLLZIL(final String str) {
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    final int i = 1000;
                    executeWrite("syncBuildFtsIndexIfNeedV2", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.model.FTSSearchModel$syncBuildFtsIndexIfNeedV2$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            this.a.g3(i, str);
                            return Unit.INSTANCE;
                        }
                    });
                    this.a = true;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3(final int r21, final java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.FTSSearchModel.g3(int, java.lang.String):void");
    }

    @Override // X.InterfaceC559720LqZ
    public final List LJJJJZI(int i, String str, List list) {
        return getFTSSearchMsgBizDaoDelegate().LJJJJZI(i, str, list);
    }

    public final void i3(int i, List list, Map map) {
        long rowId;
        Long l = (Long) map.get(Integer.valueOf(i));
        if (l != null) {
            long jLongValue = l.longValue();
            Message message = (Message) CollectionsKt___CollectionsKt.lastOrNull(list);
            if (message != null) {
                rowId = message.getRowId();
            } else {
                rowId = -1;
            }
            long jT3 = getSPUtils().t3(i);
            long jMin = Math.min(jLongValue, Math.max(jT3, rowId));
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putLong(sPUtils.u3(i), Long.valueOf(jMin));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update fts cursor db:");
            sb.append(i);
            sb.append(" real: ");
            sb.append(jMin);
            sb.append(" msg:");
            sb.append(rowId);
            sb.append(" sp:");
            sb.append(jT3);
            sb.append(" db:");
            sb.append(jLongValue);
            logi(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC559720LqZ
    public final List LJFF(int i, long j, String str, String str2, List list) {
        return getFTSSearchMsgBizDaoDelegate().LJFF(i, j, str, str2, list);
    }
}
