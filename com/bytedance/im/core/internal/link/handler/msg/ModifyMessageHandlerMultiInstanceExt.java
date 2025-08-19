package com.bytedance.im.core.internal.link.handler.msg;

import android.util.Pair;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ModifyMessageHandlerMultiInstanceExt extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifyMessageHandlerMultiInstanceExt(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final ArrayList<Message> g3(final String str, String str2, String svrId) {
        String asString;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(svrId, "svrId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ref_");
        sb.append(svrId);
        final String strRelease = StringBuilderCache.release(sb);
        ArrayList<Message> arrayList = new ArrayList<>();
        List<Pair> list = (List) queryKvDBSync("ModifyMessage.updateRefInfo", DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable(str, strRelease) { // from class: com.bytedance.im.core.internal.link.handler.msg.ModifyMessageHandlerMultiInstanceExt$updateRefInfo$data$1
            public final /* synthetic */ String b;

            {
                this.b = strRelease;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.getIMMsgKvDaoDelegate().L2(this.b);
            }
        });
        JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str2, JsonObject.class);
        if (jsonObject != null && (jsonElement = jsonObject.get("text")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = "";
        }
        for (Pair pair : list) {
            final String str3 = (String) pair.first;
            ReferenceInfo referenceInfo = (ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), (String) pair.second, ReferenceInfo.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(GsonUtil.getGson(), referenceInfo.hint, JsonObject.class);
            jsonObject2.addProperty("is_edit", Boolean.TRUE);
            jsonObject2.addProperty(MiPushMessage.KEY_CONTENT, asString);
            ReferenceInfo.Builder builderNewBuilder = referenceInfo.newBuilder();
            builderNewBuilder.hint(jsonObject2.toString());
            ReferenceInfo referenceInfoBuild = builderNewBuilder.build();
            final String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), referenceInfoBuild);
            writeKvDB("ModifyMessage.updateRefInfo", DbExePriority.NORMAL, new ITaskRunnable(str, str3, strRelease, json) { // from class: com.bytedance.im.core.internal.link.handler.msg.ModifyMessageHandlerMultiInstanceExt$updateRefInfo$1
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ String d;

                {
                    this.b = str3;
                    this.c = strRelease;
                    this.d = json;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(this.a.getIMMsgKvDaoDelegate().Z2(this.b, this.c, this.d));
                }
            });
            Message messageLLLII = getIMMsgDaoDelegate().LLLII(str, str3);
            if (messageLLLII != null) {
                messageLLLII.setRefMsg(referenceInfoBuild);
                arrayList.add(messageLLLII);
            }
        }
        return arrayList;
    }
}
