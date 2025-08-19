package com.bytedance.ies.ugc.aweme.photos.service.convert;

import X.C787602vf;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class ConvertMonitorDetailComponentFactory implements IDetailComponentFactory {
    public static ConvertMonitorDetailComponentFactory LIZLLL() {
        return new ConvertMonitorDetailComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("video_trans_pic");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return Intrinsics.areEqual(feedParam.getEventType(), "video_trans_pic");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(final DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0LyL
            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailFailed(Exception exc) throws JSONException {
                LIZ(false, null, exc, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailSuccess(Aweme aweme) throws JSONException {
                if (aweme == null) {
                    LIZ(false, aweme, null, "custom_aweme_null");
                    return;
                }
                FilterDetail filterDetail = aweme.filterDetail;
                if (filterDetail != null) {
                    LIZ(false, aweme, null, filterDetail.filterReason);
                    return;
                }
                if (C21629219e3.LIZ(getDetailFeedContext().LJJIL().getFrom()) && aweme.isForwardAweme() && aweme.getForwardItem() == null) {
                    LIZ(false, aweme, null, "custom_forward_deleted");
                    return;
                }
                AwemeStatus status = aweme.getStatus();
                if (status != null && status.isDelete()) {
                    LIZ(false, aweme, null, "custom_status_deleted");
                } else {
                    LIZ(true, aweme, null, null);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(boolean r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.Throwable r11, java.lang.String r12) throws org.json.JSONException {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r8.getDetailFeedContext()
                    androidx.fragment.app.FragmentActivity r5 = r0.getActivity()
                    com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r8.getDetailFeedContext()
                    com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
                    java.lang.String r1 = r0.getEventType()
                    java.lang.String r0 = "video_trans_pic"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lbb
                    r4 = r9 ^ 1
                    r3 = 0
                    if (r11 != 0) goto Lf0
                    r1 = 0
                    r0 = r3
                L23:
                    if (r5 == 0) goto L33
                    android.os.Bundle r5 = X.C21588219Tx.LJIIJ(r5)
                    if (r5 == 0) goto L33
                    java.lang.String r2 = "extra_video_jump_photo_twin_aid"
                    java.lang.String r7 = r5.getString(r2)
                    if (r7 != 0) goto Ldb
                L33:
                    if (r10 == 0) goto Lda
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r10.convertAweme
                    if (r2 == 0) goto Lda
                    java.lang.String r7 = r2.getAid()
                L3d:
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>()
                    java.lang.String r6 = "status"
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
                    kotlin.Pair r2 = kotlin.TuplesKt.to(r6, r2)
                    java.lang.Object r6 = r2.getFirst()
                    java.lang.Object r2 = r2.getSecond()
                    r5.put(r6, r2)
                    if (r10 != 0) goto Lbc
                    r6 = r3
                L5a:
                    java.lang.String r2 = "play_type"
                    kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r6)
                    java.lang.Object r6 = r2.getFirst()
                    java.lang.Object r2 = r2.getSecond()
                    r5.put(r6, r2)
                    if (r9 != 0) goto L82
                    java.lang.String r2 = "error_code"
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r1)
                    java.lang.Object r2 = r1.getFirst()
                    java.lang.Object r1 = r1.getSecond()
                    r5.put(r2, r1)
                L82:
                    java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                    r6.<init>()
                    java.lang.String r1 = "twin_id"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r7)
                    java.lang.Object r2 = r1.getFirst()
                    java.lang.Object r1 = r1.getSecond()
                    r6.put(r2, r1)
                    if (r9 != 0) goto Lae
                    if (r12 != 0) goto L9d
                    r12 = r0
                L9d:
                    java.lang.String r0 = "error_desc"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r12)
                    java.lang.Object r1 = r0.getFirst()
                    java.lang.Object r0 = r0.getSecond()
                    r6.put(r1, r0)
                Lae:
                    org.json.JSONObject r2 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJJIII(r5)
                    org.json.JSONObject r1 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJJIII(r6)
                    java.lang.String r0 = "convert_play_error_rate"
                    com.bytedance.apm.ApmAgent.monitorStatusAndEvent(r0, r4, r2, r3, r1)
                Lbb:
                    return
                Lbc:
                    boolean r2 = X.C21629519e6.LJJLIIJ(r10)
                    if (r2 == 0) goto Lc5
                    java.lang.String r6 = "video"
                    goto L5a
                Lc5:
                    boolean r2 = X.C21629519e6.LJJJIL(r10)
                    if (r2 == 0) goto Ld7
                    boolean r2 = com.ss.android.ugc.aweme.util.AwemeUtilKt.isFromNotes(r10)
                    if (r2 == 0) goto Ld4
                    java.lang.String r6 = "note"
                    goto L5a
                Ld4:
                    java.lang.String r6 = "pic"
                    goto L5a
                Ld7:
                    java.lang.String r6 = ""
                    goto L5a
                Lda:
                    r7 = r3
                Ldb:
                    if (r10 != 0) goto L3d
                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r2 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                    if (r2 == 0) goto Led
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.getAwemeById(r7)
                    if (r2 == 0) goto Led
                    com.ss.android.ugc.aweme.feed.model.Aweme r10 = r2.convertAweme
                    goto L3d
                Led:
                    r10 = r3
                    goto L3d
                Lf0:
                    kotlin.Pair r2 = X.C564550LyM.LIZ(r11)
                    java.lang.Object r0 = r2.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r1 = r0.intValue()
                    java.lang.Object r0 = r2.getSecond()
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C564540LyL.LIZ(boolean, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Throwable, java.lang.String):void");
            }
        };
    }
}
