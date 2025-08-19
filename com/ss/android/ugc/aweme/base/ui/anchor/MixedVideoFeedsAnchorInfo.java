package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1031790cqc;
import X.C135L;
import X.C1972707hK;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.metrics.ShootEvent;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class MixedVideoFeedsAnchorInfo extends BaseFeedsAnchor {
    public final Activity x;
    public final String y;
    public String z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String authorUid;
        String id;
        String aid;
        AnchorInfo anchorInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "sound_sync");
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(new LogPbBean()));
        Aweme aweme3 = this.l;
        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo", "mobAnchorShowRealImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        AnchorInfo anchorInfo;
        String openUrl;
        Uri uri;
        super.onClick(view);
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.z = string;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null && (uri = Uri.parse(openUrl)) != null && StringsKt__StringsJVMKt.equals("studio", uri.getHost(), true) && StringsKt__StringsJVMKt.equals("/upload", uri.getPath(), true)) {
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay("upload_anchor");
            builder.creationId(this.z);
            Activity activity = this.x;
            if (activity != null) {
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(activity);
                asyncServiceAsyncSpi.execute(new ALambdaS251S0300000_28(activity, aweme, builder, 2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String authorUid;
        String id;
        String aid;
        String aid2;
        String aid3;
        String aid4;
        AnchorInfo anchorInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "sound_sync");
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(new LogPbBean()));
        Aweme aweme3 = this.l;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
        ShootEvent shootEvent = new ShootEvent();
        shootEvent.LJJIJIIJI = this.y;
        shootEvent.LJIJJ = "upload_anchor";
        Aweme aweme4 = this.l;
        if (aweme4 == null || (aid2 = aweme4.getAid()) == null) {
            aid2 = "";
        }
        shootEvent.LJJI = aid2;
        shootEvent.LJJIIJZLJL = this.z;
        shootEvent.LJJII = "upload";
        shootEvent.LJJIFFI = UGCMonitor.TYPE_VIDEO;
        shootEvent.post();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("shoot_way", "upload_anchor");
        Aweme aweme5 = this.l;
        if (aweme5 != null && (aid4 = aweme5.getAid()) != null) {
            str = aid4;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", str);
        eventMapBuilderNewBuilder2.appendParam("creation_id", this.z);
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.y);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder2, this.o);
        SmartHARService.Companion.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (iSmartHARService.enable()) {
            Aweme aweme6 = this.l;
            if (aweme6 == null || (aid3 = aweme6.getAid()) == null) {
                aid3 = "tools";
            }
            iSmartHARService.triggerSmartHarPredict(aid3);
            eventMapBuilderNewBuilder2.appendParam("har_record", String.valueOf(iSmartHARService.getLastStatus()));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_upload_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MixedVideoFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixedVideoFeedsAnchorInfo(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = "";
    }
}
