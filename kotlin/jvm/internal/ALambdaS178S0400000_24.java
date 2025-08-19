package kotlin.jvm.internal;

import X.C1044620dBJ;
import X.C1050820dLJ;
import X.C1050970dLY;
import X.C1058910dYM;
import X.C1078470e3u;
import X.InterfaceC1052380dNp;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.ReportCommentParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class ALambdaS178S0400000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0dUR] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS178S0400000_24 aLambdaS178S0400000_24, Object obj, Object obj2) {
        String str;
        FeedParam feedParam;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BravoComment bravoComment = BravoComment.Companion.get();
        C1078470e3u c1078470e3u = (C1078470e3u) aLambdaS178S0400000_24.l2;
        String enterFrom = null;
        if (c1078470e3u != null) {
            str = c1078470e3u.f;
        } else {
            str = null;
        }
        String aid = ((Aweme) aLambdaS178S0400000_24.l1).getAid();
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        C1058910dYM c1058910dYMLIZIZ = bravoComment.LIZIZ(new BravoConfig("0", aid, str, ((Aweme) aLambdaS178S0400000_24.l1).getAuthor(), (Aweme) aLambdaS178S0400000_24.l1, null, null, 96));
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS178S0400000_24.l0;
        final Comment comment = (Comment) aLambdaS178S0400000_24.l3;
        ?? r3 = new InterfaceC1052380dNp() { // from class: X.0dUR
            @Override // X.InterfaceC1052380dNp
            public final void S6() {
            }

            @Override // X.InterfaceC1052380dNp
            public final void R6(String str3) {
                EventBusWrapper.post(new C1051100dLl(4, new Object[]{comment.getAwemeId(), comment.m814clone()}));
            }
        };
        String aid2 = ((Aweme) aLambdaS178S0400000_24.l1).getAid();
        if (aid2 != null) {
            str2 = aid2;
        }
        C1078470e3u c1078470e3u2 = (C1078470e3u) aLambdaS178S0400000_24.l2;
        if (c1078470e3u2 != null && (feedParam = c1078470e3u2.h) != null) {
            enterFrom = feedParam.getEnterFrom();
        }
        c1058910dYMLIZIZ.LIZ(fragmentActivity, comment, r3, new C1050970dLY(str2, enterFrom, -1));
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS178S0400000_24 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            android.view.View r10 = (android.view.View) r10
            androidx.fragment.app.DialogFragment r11 = (androidx.fragment.app.DialogFragment) r11
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Object r3 = r9.l0
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            java.lang.Object r6 = r9.l1
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            java.lang.Object r4 = r9.l3
            com.ss.android.ugc.aweme.comment.model.Comment r4 = (com.ss.android.ugc.aweme.comment.model.Comment) r4
            java.lang.Object r0 = r9.l2
            X.0e3u r0 = (X.C1078470e3u) r0
            r8 = 0
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.h
            if (r0 == 0) goto L88
            java.lang.String r7 = r0.getEnterFrom()
        L29:
            java.lang.Object r0 = r9.l2
            X.0e3u r0 = (X.C1078470e3u) r0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.h
            if (r0 == 0) goto L37
            java.lang.String r8 = r0.getEnterMethodValue()
        L37:
            if (r3 == 0) goto L73
            if (r6 == 0) goto L73
            int r1 = r6.getAwemeType()
            r0 = 2
            if (r1 != r0) goto L7d
            java.util.List r0 = r6.getImageInfos()
            java.util.List r1 = X.C0G0D.LIZ(r0)
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
            if (r0 != 0) goto L73
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getLabelThumb()
        L5b:
            if (r5 == 0) goto L73
            X.0cxt r2 = new X.0cxt
            r2.<init>()
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L79
            r2.run()
        L73:
            r11.dismiss()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L79:
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r2)
            goto L73
        L7d:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getCover()
            goto L5b
        L88:
            r7 = r8
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS178S0400000_24.invoke$0(kotlin.jvm.internal.ALambdaS178S0400000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS178S0400000_24 aLambdaS178S0400000_24, Object obj, Object obj2) {
        String enterFrom;
        String uid;
        String cid;
        String str;
        String sortTags;
        Integer numValueOf;
        Integer numValueOf2;
        User user;
        FeedParam feedParam;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS178S0400000_24.l0;
        Aweme aweme = (Aweme) aLambdaS178S0400000_24.l1;
        Comment comment = (Comment) aLambdaS178S0400000_24.l3;
        C1078470e3u c1078470e3u = (C1078470e3u) aLambdaS178S0400000_24.l2;
        String parentSortTags = null;
        if (c1078470e3u != null && (feedParam = c1078470e3u.h) != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
            DuxToast.showText(fragmentActivity, R.string.network_unavailable);
        } else {
            CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLIZLLLIL(fragmentActivity, new ReportCommentParam(aweme, comment));
            String aid = aweme.getAid();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (comment != null && comment.getUser() != null) {
                if (comment != null && (user = comment.getUser()) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
            } else {
                uid = "";
            }
            eventMapBuilder.appendParam("author_id", uid);
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            eventMapBuilder.appendParam("object_id", cid);
            eventMapBuilder.appendParam("object_type", UGCMonitor.EVENT_COMMENT);
            eventMapBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilder.appendParam("enter_method", "click_comment_button");
            if (commentRootLIZ != null) {
                str = commentRootLIZ.LIZ;
            } else {
                str = null;
            }
            eventMapBuilder.appendParam("group_id", str);
            eventMapBuilder.appendParam("from_group_id", aid);
            if (comment != null) {
                sortTags = comment.getSortTags();
            } else {
                sortTags = null;
            }
            eventMapBuilder.appendParam("sort_tags", sortTags);
            if (comment != null) {
                numValueOf = Integer.valueOf(comment.getAiCloneComment());
            } else {
                numValueOf = null;
            }
            eventMapBuilder.appendParam("is_ai_comment", numValueOf);
            if (comment != null) {
                numValueOf2 = Integer.valueOf(comment.getReplyAiCloneComment());
            } else {
                numValueOf2 = null;
            }
            eventMapBuilder.appendParam("is_reply_ai_comment", numValueOf2);
            if (comment != null) {
                parentSortTags = comment.getParentSortTags();
            }
            eventMapBuilder.appendParamIfNotNull("parent_sort_tags", parentSortTags);
            if (commentRootLIZ != null) {
                commentRootLIZ.LIZIZ();
            }
            eventMapBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRootLIZ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_report", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentActionPanel", "com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentActionPanel", "sendCommentReportEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;)V", "0");
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0400000_24(C1078470e3u c1078470e3u, Aweme aweme, FragmentActivity fragmentActivity, Comment comment, int i) {
        super(2);
        this.$t = i;
        this.l2 = c1078470e3u;
        this.l1 = aweme;
        this.l0 = fragmentActivity;
        this.l3 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS178S0400000_24(FragmentActivity fragmentActivity, Aweme aweme, Comment comment, C1078470e3u c1078470e3u, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = aweme;
        this.l3 = comment;
        this.l2 = c1078470e3u;
    }
}
