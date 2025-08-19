package com.bytedance.im.core.internal.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class CheckConvReportUtils extends MultiInstanceBaseObject {
    public final int a;
    public final int b;
    public boolean c;
    public int d;
    public final List<JSONObject> e;
    public final SimpleDateFormat f;

    public final void g3(Conversation conversation) throws JSONException {
        if (this.c) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (conversation != null) {
            long updatedTime = conversation.getUpdatedTime();
            String str = this.f.format(new Date(updatedTime));
            long deleteTime = conversation.getDeleteTime();
            String str2 = "0";
            if (deleteTime > 0) {
                str2 = this.f.format(new Date(deleteTime));
            }
            try {
                jSONObject.put("conv_id", conversation.getConversationId());
                jSONObject.put("conv_id_short", conversation.getConversationShortId());
                jSONObject.put("conv_type", conversation.getConversationType());
                jSONObject.put("update_time", updatedTime);
                jSONObject.put("updateTimeStr", str);
                jSONObject.put("is_delete", conversation.getDeleted());
                jSONObject.put("delete_time", deleteTime);
                jSONObject.put("delete_time_str", str2);
                jSONObject.put("inbox_type", conversation.getInboxType());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.che12", "acon3", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorLeakedConvList() json error: ");
                sb.append(e);
                logi(StringBuilderCache.release(sb));
            }
        }
        synchronized (this) {
            ((ArrayList) this.e).add(jSONObject);
            int i = this.d + 1;
            this.d = i;
            if (i >= this.b) {
                this.c = true;
                getIMPerfMonitor().v3(this.a, this.e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckConvReportUtils(IMSdkContext context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.e = new ArrayList();
        this.f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.b = Math.min(10, i);
    }
}
