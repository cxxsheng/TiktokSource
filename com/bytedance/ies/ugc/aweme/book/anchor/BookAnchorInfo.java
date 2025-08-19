package com.bytedance.ies.ugc.aweme.book.anchor;

import X.C1031790cqc;
import X.C1031890cqm;
import X.C16B6;
import X.C1972707hK;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class BookAnchorInfo extends BaseFeedsAnchor {
    public final String x;
    public final Activity y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        this.z = false;
        super.LJ();
    }

    public final String LJJI() {
        String strOptString;
        JSONObject jSONObject = this.f8671m;
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        String strLIZ = C1972707hK.LIZ.LIZ(logPbBean);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatLogPb(...)");
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String aid;
        String authorUid;
        String id;
        String id2;
        String title;
        AnchorInfo anchorInfo;
        String titleTag;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        if (this.z) {
            C16B6 c16b6 = this.o;
            if (c16b6 != null) {
                qUIModuleBusinessScene = c16b6.LIZ;
            } else {
                qUIModuleBusinessScene = null;
            }
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED) {
                return;
            }
        }
        this.z = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.x);
        eventMapBuilderNewBuilder.appendParam("log_pb", LJJI());
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "book");
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo4 = aweme3.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo3 = aweme4.getAnchorInfo()) == null || (id2 = anchorInfo3.getId()) == null) {
            id2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        Aweme aweme5 = this.l;
        if (aweme5 == null || (anchorInfo2 = aweme5.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo = aweme6.getAnchorInfo()) != null && (titleTag = anchorInfo.getTitleTag()) != null) {
            str = titleTag;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", str);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.anchor.BookAnchorInfo", "com.bytedance.ies.ugc.aweme.book.anchor.BookAnchorInfo", "sendMobShowEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        boolean z;
        AnchorInfo anchorInfo;
        super.onClick(view);
        Activity activity = this.y;
        if (activity == null) {
            return;
        }
        C1031890cqm c1031890cqm = C1031890cqm.LIZIZ;
        Aweme aweme = this.l;
        QUIModuleBusinessScene qUIModuleBusinessScene = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            openUrl = anchorInfo.getOpenUrl();
        } else {
            openUrl = null;
        }
        Aweme aweme2 = this.l;
        String str = this.x;
        C16B6 c16b6 = this.o;
        if (c16b6 != null) {
            qUIModuleBusinessScene = c16b6.LIZ;
        }
        if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED) {
            z = true;
        } else {
            z = false;
        }
        c1031890cqm.openBookDetail(activity, openUrl, aweme2, str, z, new ALambdaS908S0100000_24(this, 6));
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String aid;
        String authorUid;
        String id;
        String id2;
        String title;
        AnchorInfo anchorInfo;
        String titleTag;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.x);
        eventMapBuilderNewBuilder.appendParam("log_pb", LJJI());
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "book");
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo4 = aweme3.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo3 = aweme4.getAnchorInfo()) == null || (id2 = anchorInfo3.getId()) == null) {
            id2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        Aweme aweme5 = this.l;
        if (aweme5 == null || (anchorInfo2 = aweme5.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo = aweme6.getAnchorInfo()) != null && (titleTag = anchorInfo.getTitleTag()) != null) {
            str = titleTag;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", str);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.anchor.BookAnchorInfo", "com.bytedance.ies.ugc.aweme.book.anchor.BookAnchorInfo", "sendMobClickEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookAnchorInfo(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = str;
        this.y = activity;
    }
}
