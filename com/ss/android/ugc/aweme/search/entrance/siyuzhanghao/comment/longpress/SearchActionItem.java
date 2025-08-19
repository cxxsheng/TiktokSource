package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress;

import X.C1053070dOw;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchActionItem extends CommentLongPressItemModel {
    public static final ICommentLongPressItemDelegate n;

    /* renamed from: m, reason: collision with root package name */
    public final CommentActionParams f12112m;

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "search";
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJJIII();
        ICommentLongPressItemDelegate iCommentLongPressItemDelegate = n;
        if (iCommentLongPressItemDelegate != null) {
            return iCommentLongPressItemDelegate.LJFF(this.f12112m);
        }
        return null;
    }

    public final void LJJIII() {
        this.f12112m.LJIJJLI = LJIJJ();
        this.f12112m.LJIL = LJIJJLI();
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        StringBuilder sbLIZJ;
        LJJIII();
        ICommentLongPressItemDelegate iCommentLongPressItemDelegate = n;
        if (iCommentLongPressItemDelegate == null || (sbLIZJ = iCommentLongPressItemDelegate.LIZJ(this.f12112m)) == null) {
            return new StringBuilder();
        }
        return sbLIZJ;
    }

    static {
        Object next;
        ICommentLongPressItemDelegate.LIZ.getClass();
        Set services = ServiceManager.get().getServices(ICommentLongPressItemDelegate.class);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                ((ICommentLongPressItemDelegate) next).getTag();
                if (Intrinsics.areEqual("search", "search")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        n = (ICommentLongPressItemDelegate) next;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        boolean zLIZIZ;
        LJJIII();
        ICommentLongPressItemDelegate iCommentLongPressItemDelegate = n;
        if (iCommentLongPressItemDelegate != null) {
            zLIZIZ = iCommentLongPressItemDelegate.LIZIZ(this.f12112m);
        } else {
            zLIZIZ = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Comment search item shouldShow: {");
        sb.append(zLIZIZ);
        sb.append('}');
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LJ("CommentLongPressItem", "shouldShow");
        commentLoggerBuilderLIZIZ.LIZLLL();
        return zLIZIZ;
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
        LJJIII();
        ICommentLongPressItemDelegate iCommentLongPressItemDelegate = n;
        if (iCommentLongPressItemDelegate != null) {
            iCommentLongPressItemDelegate.LJ(this.f12112m);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJIL(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        LJJIII();
        ICommentLongPressItemDelegate iCommentLongPressItemDelegate = n;
        if (iCommentLongPressItemDelegate != null) {
            iCommentLongPressItemDelegate.LJI(textView, this.f12112m);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        super.LJJ(i);
        LJJIII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Comment search item onclick: {");
        sb.append(i);
        sb.append('}');
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LJ("CommentLongPressItem", "onClick");
        commentLoggerBuilderLIZIZ.LIZLLL();
        ICommentLongPressItemDelegate iCommentLongPressItemDelegate = n;
        if (iCommentLongPressItemDelegate != null) {
            iCommentLongPressItemDelegate.LIZ(this.f12112m);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.f12112m = actionParams;
    }
}
