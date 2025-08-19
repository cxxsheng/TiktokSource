package com.ss.android.ugc.aweme.header;

import X.C1041280d5v;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.ugc.aweme.NovelCommentBarInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class NovelBookCommentHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int o = 0;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10337m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f22;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.NOVEL_BOOK;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() throws JSONException {
        super.LJIJ();
        ALog.i("NovelBookCommentHeaderView", "aLog, reOpen");
        NovelCommentBarInfo novelCommentBarInfo = LIZLLL().novelCommentBarInfo;
        if (novelCommentBarInfo != null) {
            LJJ(novelCommentBarInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() throws JSONException {
        CommentColorMode commentColorModeYk1;
        String str;
        CommentColorViewModel commentColorViewModelLIZIZ;
        ALog.i("NovelBookCommentHeaderView", "aLog, displayView");
        NovelCommentBarInfo novelCommentBarInfo = LIZLLL().novelCommentBarInfo;
        if (novelCommentBarInfo == null) {
            return;
        }
        LJJ(novelCommentBarInfo);
        if (LJFF().getVisibility() != 0) {
            LJFF().setVisibility(0);
        }
        Context context = this.a;
        if (!(context instanceof FragmentActivity) || (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context)) == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        if (commentColorModeYk1 == CommentColorMode.MODE_DARK) {
            str = novelCommentBarInfo.darkIcon;
        } else {
            str = novelCommentBarInfo.icon;
        }
        if (str != null && str.length() > 0) {
            Object value = this.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SimpleDraweeView) value).setImageURI(str);
        }
        Object value2 = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((TextView) value2).setText(novelCommentBarInfo.tag);
        Object value3 = this.f10337m.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((TextView) value3).setText(novelCommentBarInfo.title);
        Object value4 = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((TextView) value4).setText(novelCommentBarInfo.desc);
        Object value5 = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((TextView) value5).setTextColor(CommentColorUtil.LIZ(this.a, R.color.TextPrimary, commentColorModeYk1));
        Object value6 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ((View) value6).setBackgroundColor(CommentColorUtil.LIZ(this.a, R.color.__res_0x7f0600f2, commentColorModeYk1));
        Object value7 = this.f10337m.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        ((TextView) value7).setTextColor(CommentColorUtil.LIZ(this.a, R.color.TextPrimary, commentColorModeYk1));
        Object value8 = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
        ((TextView) value8).setTextColor(CommentColorUtil.LIZ(this.a, R.color.__res_0x7f060198, commentColorModeYk1));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.ss.ugc.aweme.NovelCommentBarInfo r12) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = r12.extra
            r3 = 0
            if (r0 == 0) goto Le
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L10
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L10
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L10
            goto L23
        Le:
            r0 = r3
            goto L3c
        L10:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.he.nov2"
            java.lang.String r2 = "rheavse"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r1)
        L23:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L2a
            r1 = r3
        L2a:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            if (r1 == 0) goto Le
            java.lang.String r0 = "track_info"
            org.json.JSONObject r1 = r1.optJSONObject(r0)
            if (r1 == 0) goto Le
            java.lang.String r0 = "track_params"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
        L3c:
            java.lang.String r2 = "trans_app"
            if (r0 == 0) goto L44
            java.lang.String r3 = r0.optString(r2)
        L44:
            java.lang.String r4 = "comment_header_novel_bar_show"
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r11.LJI()
            r5.put(r1, r0)
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r11.LJIIIZ()
            java.lang.String r1 = r0.getGroupId()
            java.lang.String r0 = "group_id"
            r5.put(r0, r1)
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r11.LJIIIZ()
            java.lang.String r1 = r0.getAuthorUid()
            java.lang.String r0 = "author_id"
            r5.put(r0, r1)
            java.lang.String r1 = "is_novel"
            r0 = 1
            r5.put(r1, r0)
            java.lang.String r1 = "book_id"
            java.lang.String r0 = r12.bookId
            r5.put(r1, r0)
            r5.put(r2, r3)
            java.lang.String r6 = "com.ss.android.ugc.aweme.header.NovelBookCommentHeaderView"
            java.lang.String r7 = "com.ss.android.ugc.aweme.header.NovelBookCommentHeaderView"
            java.lang.String r8 = "reportHeaderViewShowEvent"
            java.lang.String r9 = "(Lcom/ss/ugc/aweme/NovelCommentBarInfo;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.NovelBookCommentHeaderView.LJJ(com.ss.ugc.aweme.NovelCommentBarInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(android.view.View r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.NovelBookCommentHeaderView.LJIILL(android.view.View):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelBookCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 241));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 244));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 245));
        this.f10337m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 243));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 242));
    }
}
