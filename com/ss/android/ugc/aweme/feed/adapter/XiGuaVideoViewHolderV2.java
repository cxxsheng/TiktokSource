package com.ss.android.ugc.aweme.feed.adapter;

import X.C0YRM;
import X.C1972707hK;
import X.C1994307ko;
import X.C562730LvQ;
import android.content.Context;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class XiGuaVideoViewHolderV2 extends VideoViewHolder {
    public Aweme k4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.k4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiGuaVideoViewHolderV2(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        this.k4 = aweme;
        if (Intrinsics.areEqual("chat", this.eventType) && aweme != null && aweme.isForwardAweme() && Intrinsics.areEqual(this.U.LJ().getOperatorClzName(), "ExtDetailChatOperator")) {
            aweme = aweme.getForwardItem();
        }
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String requestId;
        String aid;
        String aid2;
        String xiguaAuthorUid;
        String str;
        String schema;
        super.onViewHolderSelected(i);
        LogPbBean logPbBean = new LogPbBean();
        Aweme aweme = this.mAweme;
        String str2 = "";
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = "";
        }
        logPbBean.setImprId(requestId);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventType);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "trending");
        Aweme aweme2 = this.mAweme;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xigua_anchor_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.XiGuaVideoViewHolderV2", "com.ss.android.ugc.aweme.feed.adapter.XiGuaVideoViewHolderV2", "onViewHolderSelected", "(I)V", "0");
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c562730LvQ.getClass();
        String searchKeyword = C562730LvQ.LIZ(context).getSearchKeyword();
        Aweme aweme3 = this.mAweme;
        if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
            aid2 = "";
        }
        String str3 = this.eventType;
        Aweme aweme4 = this.mAweme;
        String authorUid = null;
        if (aweme4 != null) {
            xiguaAuthorUid = aweme4.getXiguaAuthorUid();
        } else {
            xiguaAuthorUid = null;
        }
        Aweme aweme5 = this.mAweme;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        }
        HashMap map = new HashMap();
        map.put("group_id", aid2);
        if (searchKeyword == null) {
            str = "";
        } else {
            str = searchKeyword;
        }
        map.put("keyword", str);
        if (xiguaAuthorUid == null) {
            xiguaAuthorUid = "";
        }
        map.put("to_user_id", xiguaAuthorUid);
        if (authorUid == null) {
            authorUid = "";
        }
        map.put("aweme_author_id", authorUid);
        if (str3 == null) {
            str3 = "";
        }
        map.put("microapp_enter_from", str3);
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.host(SchemaInfo.Host.MICROAPP);
        builder.appId("tt2bdc5d61b4f69b9e");
        builder.startPageAndQuery("pages/detail/index", map);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
            str2 = schema;
        }
        Aweme aweme6 = this.mAweme;
        if (aweme6 != null) {
            C0YRM.LJFF(aweme6, this.N, str2, searchKeyword, this.eventType);
        }
    }
}
