package com.bytedance.im.core.search.split;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FtsSplitSearchGroupDao extends FtsSplitBaseDao {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsSplitSearchGroupDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean delete(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            return g3().delete("fts_group_index_table", "rowid=?", new String[]{conversationId});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.sea.spl15.FtsSplitSearchGroupDao", "del", "java/lang/Exception", ProfileManager.VERSION);
            loge("deleteGroupFts", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return false;
        }
    }

    public final void h3(List<? extends ConversationCoreInfo> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        if (!getSearchUtils().g3()) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            g3().u3("insertOrUpdateGroupListFTS", new ALambdaS315S0300000_41((List) infos, (List<? extends ConversationCoreInfo>) contentValues, (ContentValues) this, (FtsSplitSearchGroupDao) 8));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchGroupDao", "insoru", "java/lang/Throwable", ProfileManager.VERSION);
            loge("insertOrUpdateGroupListFTS", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
        }
        getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "insertOrUpdateGroupListFTS", null);
    }
}
