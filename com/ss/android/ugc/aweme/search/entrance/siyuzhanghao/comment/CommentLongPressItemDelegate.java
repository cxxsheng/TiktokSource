package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment;

import X.C03ET;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1052790dOU;
import X.C1060920dbb;
import X.C1060930dbc;
import X.C2078707yQ;
import X.C2078807yR;
import X.C2401111IsM;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPressItemDelegate implements ICommentLongPressItemDelegate {
    public static volatile CommentLongPressItemDelegate LIZIZ;

    public static CommentLongPressItemDelegate LJII() {
        if (LIZIZ == null) {
            synchronized (CommentLongPressItemDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentLongPressItemDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    public final void getTag() {
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    public final Drawable LJFF(CommentActionParams actionParams) {
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        if (actionParams.LJIJJLI) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082d8e, R.color.TextReverse, actionParams.LJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C1060910dba r10) {
        /*
            r9 = this;
            java.lang.String r0 = "params"
            r4 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.fragment.app.FragmentActivity r0 = r4.LIZ
            X.07yR r7 = X.C2078707yQ.LIZ(r0)
            X.0dbb r0 = r7.b
            r3 = 0
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r4.LIZIZ
            java.lang.String r1 = r0.getCid()
            if (r1 != 0) goto L1b
            java.lang.String r1 = ""
        L1b:
            X.0dbb r0 = r7.b
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.LIZ
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getCid()
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3f
        L2d:
            X.0dbb r2 = new X.0dbb
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r4.LIZIZ
            r2.<init>(r0)
            X.0dbb r1 = r7.b
            if (r1 == 0) goto L3b
            r0 = 1
            r1.LIZJ = r0
        L3b:
            r7.b = r2
            r7.a = r3
        L3f:
            X.0dbb r6 = r7.b
            if (r6 != 0) goto L46
            return
        L44:
            r0 = r3
            goto L27
        L46:
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService$Companion r1 = com.ss.android.ugc.aweme.framework.services.dyext.AsyncService.Companion
            java.lang.Class<com.ss.android.ugc.aweme.search.ISearchService> r0 = com.ss.android.ugc.aweme.search.ISearchService.class
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r0 = r1.from(r0)
            kotlin.jvm.internal.ALambdaS102S0400000_24 r3 = new kotlin.jvm.internal.ALambdaS102S0400000_24
            r8 = 12
            r5 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r0.execute(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate.LIZLLL(X.0dba):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.android.ugc.aweme.comment.CommentActionParams r9) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate.LIZIZ(com.ss.android.ugc.aweme.comment.CommentActionParams):boolean");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    public final StringBuilder LIZJ(CommentActionParams actionParams) {
        String strLIZLLL;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        C2078807yR c2078807yRLIZ = C2078707yQ.LIZ(actionParams.LJFF);
        if (actionParams.LJIJJLI) {
            return new StringBuilder(C1044620dBJ.LJJJJZ(R.string.__res_0x7f1179be));
        }
        String str = "";
        if (actionParams.LJIL) {
            StringBuilder sb = new StringBuilder(C1044620dBJ.LJJJJZ(R.string.__res_0x7f1179be));
            C1060920dbb c1060920dbb = c2078807yRLIZ.b;
            if (c1060920dbb == null || !c1060920dbb.LIZ()) {
                return sb;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 65306);
            C1060920dbb c1060920dbb2 = c2078807yRLIZ.b;
            if (c1060920dbb2 != null && (strLIZLLL2 = c1060920dbb2.LIZLLL()) != null) {
                str = strLIZLLL2;
            }
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(sb);
            return sb;
        }
        StringBuilder sb3 = new StringBuilder(C1044620dBJ.LJJJJZ(R.string.__res_0x7f1178ad));
        C1060920dbb c1060920dbb3 = c2078807yRLIZ.b;
        if (c1060920dbb3 == null || !c1060920dbb3.LIZ()) {
            return sb3;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append((char) 65306);
        C1060920dbb c1060920dbb4 = c2078807yRLIZ.b;
        if (c1060920dbb4 != null && (strLIZLLL = c1060920dbb4.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        sb4.append(str);
        sb3.append(StringBuilderCache.release(sb4));
        Intrinsics.checkNotNull(sb3);
        return sb3;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    public final void LJ(CommentActionParams actionParams) {
        Integer numValueOf;
        String str;
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        C1060920dbb c1060920dbb = C2078707yQ.LIZ(actionParams.LJFF).b;
        if (c1060920dbb != null) {
            if (c1060920dbb.LIZ()) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("words_source", "comment_panel");
                C1060930dbc c1060930dbc = c1060920dbb.LIZIZ;
                String cid = null;
                if (c1060930dbc != null) {
                    numValueOf = Integer.valueOf(c1060930dbc.LIZJ);
                } else {
                    numValueOf = null;
                }
                eventMapBuilder.appendParam("words_position", numValueOf);
                eventMapBuilder.appendParam("words_content", c1060920dbb.LIZLLL());
                Comment comment = actionParams.LJIIIIZZ;
                if (comment != null) {
                    cid = comment.getCid();
                }
                eventMapBuilder.appendParam("comment_id", cid);
                eventMapBuilder.appendParam("enter_from", actionParams.LJIIIZ);
                CommentRoot<?> commentRoot = actionParams.LJI;
                if (commentRoot == null || (str = commentRoot.LIZ) == null) {
                    str = "";
                }
                eventMapBuilder.appendParam("enter_group_id", str);
                eventMapBuilder.appendParam("group_id", c1060920dbb.LIZIZ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "onShow", "(Lcom/ss/android/ugc/aweme/comment/CommentActionParams;)V", "0");
            }
            if (c1060920dbb.LIZIZ != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("query_type", c1060920dbb.LIZJ());
                eventMapBuilderNewBuilder.appendParam("enter_from", actionParams.LJIIIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_search_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate", "onShow", "(Lcom/ss/android/ugc/aweme/comment/CommentActionParams;)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b0  */
    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams r20) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate.LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate
    public final void LJI(TextView textView, CommentActionParams actionParams) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        C2078707yQ.LIZ(actionParams.LJFF).a = mutableLiveData;
        mutableLiveData.observe(actionParams.LJFF, new C03ET(new ALambdaS247S0300000_24(textView, this, actionParams, 51)));
    }

    public static void LJIIIIZZ(Comment comment, String str, String str2, String str3, CommentActionParams commentActionParams) {
        String strRelease;
        String cid;
        String aid;
        Aweme awemeLIZIZ;
        String str4;
        String str5 = "";
        if (TextUtils.isEmpty(str)) {
            if (C1044620dBJ.LJJIJ(comment)) {
                str = (String) C1052790dOU.LIZJ(comment).getFirst();
            } else if (comment == null || (str = comment.getText()) == null) {
                str = "";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//search?keyword=");
        sb.append(Uri.encode(str));
        sb.append("&search_from=comment_search");
        String strRelease2 = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease2);
            sb2.append("&comment_search_penetrate=");
            sb2.append(Uri.encode(str3));
            strRelease2 = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        if (TextUtils.equals(commentActionParams.LJIIIZ, "others_homepage")) {
            strRelease = "&enter_from=others_homepage_comment";
        } else if (TextUtils.equals(commentActionParams.LJIIIZ, "homepage_fresh")) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("&enter_from=");
            sb4.append(C2401111IsM.LIZIZ.LJJIIJZLJL());
            strRelease = StringBuilderCache.release(sb4);
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("&enter_from=");
            sb5.append(commentActionParams.LJIIIZ);
            strRelease = StringBuilderCache.release(sb5);
        }
        sb3.append(strRelease);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(commentActionParams.LJFF, StringBuilderCache.release(sb3));
        if (comment == null || (cid = comment.getCid()) == null) {
            cid = "";
        }
        smartRouteBuildRoute.withParam("enter_comment_id", cid);
        smartRouteBuildRoute.withParam("comment_word_query_id", str2);
        CommentRoot<?> commentRoot = commentActionParams.LJI;
        if (commentRoot != null && (str4 = commentRoot.LIZ) != null) {
            str5 = str4;
        }
        smartRouteBuildRoute.withParam("group_id", str5);
        smartRouteBuildRoute.withParam("show_loading_when_load_plugin", 1);
        smartRouteBuildRoute.withParam("is_entity", "0");
        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
        CommentRoot<?> commentRoot2 = commentActionParams.LJI;
        if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        smartRouteBuildRoute.withParam("aweme_id", aid);
        smartRouteBuildRoute.open();
    }
}
