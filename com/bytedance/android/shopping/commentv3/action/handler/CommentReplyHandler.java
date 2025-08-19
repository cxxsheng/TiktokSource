package com.bytedance.android.shopping.commentv3.action.handler;

import X.AbstractC20562515Rk;
import X.C15SU;
import X.C20562215Rh;
import X.C20563315Rs;
import X.C20563415Rt;
import X.C621002Np;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import com.bytedance.android.shopping.commentv3.action.handler.SliceUpdateHandler;
import com.bytedance.android.shopping.commentv3.utils.CommentReplyHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentReplyHandler extends AbstractC20562515Rk<C15SU> {
    public final String LJFF = ActionType.COMMENT_REPLY.getType();

    @Override // X.AbstractC20562515Rk
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC20562515Rk
    public final void LJ(C20562215Rh handleActionParams) {
        Object obj;
        Map map;
        boolean z;
        Long replyCid;
        List<String> highlightReplyCid;
        Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
        Map<?, ?> mapLIZ = C20563315Rs.LIZ(handleActionParams.LIZ);
        Boolean boolValueOf = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("params");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BaseActionHandler");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params invalid, ");
            if (map != null) {
                boolValueOf = Boolean.valueOf(map.isEmpty());
            }
            sb.append(boolValueOf);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            return;
        }
        long jLIZJ = C621002Np.LIZJ(0L, "comment_id", map);
        long jLIZJ2 = C621002Np.LIZJ(0L, "product_id", map);
        if (jLIZJ > 0 && jLIZJ2 > 0) {
            boolean zAreEqual = Intrinsics.areEqual(C621002Np.LJ(map, "isAuthor", null), ProfileManager.VERSION);
            long jLIZJ3 = C621002Np.LIZJ(0L, "reply_count", map);
            boolean zAreEqual2 = Intrinsics.areEqual(C621002Np.LJ(map, "can_reply", null), ProfileManager.VERSION);
            boolean zAreEqual3 = Intrinsics.areEqual(C621002Np.LJ(map, "from_exposure", null), ProfileManager.VERSION);
            String strLJ = C621002Np.LJ(map, "user_name", null);
            String str = "";
            if (strLJ == null) {
                strLJ = "";
            }
            String strLJ2 = C621002Np.LJ(map, "slice_id", null);
            if (strLJ2 != null) {
                str = strLJ2;
            }
            if (zAreEqual3) {
                CommentParams commentParams = LIZLLL().LIZ;
                if (commentParams != null) {
                    replyCid = commentParams.getReplyCid();
                } else {
                    replyCid = null;
                }
                CommentParams commentParams2 = LIZLLL().LIZ;
                if (commentParams2 != null) {
                    highlightReplyCid = commentParams2.getHighlightReplyCid();
                } else {
                    highlightReplyCid = null;
                }
                if (replyCid != null && replyCid.longValue() > 0 && highlightReplyCid != null && !highlightReplyCid.isEmpty()) {
                    LJI(replyCid.longValue(), jLIZJ2, zAreEqual, jLIZJ3, zAreEqual2, handleActionParams, strLJ, str, highlightReplyCid);
                    CommentParams commentParams3 = LIZLLL().LIZ;
                    if (commentParams3 != null) {
                        commentParams3.setReplyCid(null);
                    }
                    CommentParams commentParams4 = LIZLLL().LIZ;
                    if (commentParams4 != null) {
                        commentParams4.setHighlightReplyCid(null);
                        return;
                    }
                    return;
                }
                return;
            }
            LJI(jLIZJ, jLIZJ2, zAreEqual, jLIZJ3, zAreEqual2, handleActionParams, strLJ, str, null);
            return;
        }
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("BaseActionHandler");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("commentId or productId invalid, commentId: ");
        sb2.append(jLIZJ);
        sb2.append(", productId: ");
        sb2.append(jLIZJ2);
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
    }

    public final void LJI(final long j, long j2, boolean z, long j3, boolean z2, final C20562215Rh c20562215Rh, String str, final String str2, List<String> list) {
        CommentReplyHelper.LIZ(LIZJ(), j, j2, z, j3, list, z2, new Function1<Long, Unit>() { // from class: com.bytedance.android.shopping.commentv3.action.handler.CommentReplyHandler$showCommentReplyPanel$replyCountObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                Map inComingData = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("reply_count", Long.valueOf(l.longValue())));
                String sliceId = str2;
                long j4 = j;
                Intrinsics.checkNotNullParameter(sliceId, "sliceId");
                Intrinsics.checkNotNullParameter(inComingData, "inComingData");
                SlcCommonAction slcCommonActionLIZ = C20563415Rt.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new IAction[]{SliceUpdateHandler.Companion.LIZ(str2, inComingData), new SlcCommonAction(ActionType.CACHE_UPDATE.getType(), MapsKt__MapsKt.mapOf(TuplesKt.to("slice_id", sliceId), TuplesKt.to("incoming_data", inComingData), TuplesKt.to("comment_id", Long.valueOf(j4)), TuplesKt.to("notify_observer", Boolean.FALSE)))}));
                if (slcCommonActionLIZ != null) {
                    this.LIZ().LIZ(C20562215Rh.LIZ(c20562215Rh, slcCommonActionLIZ));
                }
                return Unit.INSTANCE;
            }
        }, str);
    }
}
