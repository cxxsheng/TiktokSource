package com.ss.android.ugc.aweme.comment.param;

import X.C0LOI;
import X.C1052170dNU;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes18.dex */
public final class CommentListPanelConfig implements Serializable {
    public static final C0LOI Companion = new Object() { // from class: X.0LOI
    };
    public static final long serialVersionUID = -663240110280094381L;
    public final CommentInputConfig commentInputConfig = null;
    public final boolean isCanAvatarClick;
    public final boolean isCanItemClick;
    public boolean isCanItemLongClick;
    public final boolean isCanShowExternalBar;
    public final boolean isForceShowTitle;
    public final boolean isHasBottomInputBar;
    public final boolean isHasItemBury;
    public final boolean isHasItemDigg;
    public final boolean isHasItemReplyButton;
    public final String scene;
    public final boolean showCommentCount;

    public static /* synthetic */ void getShowCommentCount$annotations() {
    }

    public final CommentInputConfig getCommentInputConfig() {
        return this.commentInputConfig;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getShowCommentCount() {
        return this.showCommentCount;
    }

    public final boolean isCanAvatarClick() {
        return this.isCanAvatarClick;
    }

    public final boolean isCanItemClick() {
        return this.isCanItemClick;
    }

    public final boolean isCanItemLongClick() {
        return this.isCanItemLongClick;
    }

    public final boolean isCanShowExternalBar() {
        return this.isCanShowExternalBar;
    }

    public final boolean isForceShowTitle() {
        return this.isForceShowTitle;
    }

    public final boolean isHasBottomInputBar() {
        return this.isHasBottomInputBar;
    }

    public final boolean isHasItemBury() {
        return this.isHasItemBury;
    }

    public final boolean isHasItemDigg() {
        return this.isHasItemDigg;
    }

    public final boolean isHasItemReplyButton() {
        return this.isHasItemReplyButton;
    }

    @JvmStatic
    public static final C1052170dNU newBuilder() {
        Companion.getClass();
        return new C1052170dNU();
    }

    public final void setCanItemLongClick(boolean z) {
        this.isCanItemLongClick = z;
    }

    public CommentListPanelConfig(C1052170dNU c1052170dNU, DefaultConstructorMarker defaultConstructorMarker) {
        this.scene = c1052170dNU.LIZ;
        this.isHasItemDigg = c1052170dNU.LIZIZ;
        this.isHasItemBury = c1052170dNU.LIZJ;
        this.isHasItemReplyButton = c1052170dNU.LIZLLL;
        this.isCanItemClick = c1052170dNU.LJ;
        this.isCanAvatarClick = c1052170dNU.LJFF;
        this.isCanItemLongClick = c1052170dNU.LJI;
        this.isHasBottomInputBar = c1052170dNU.LJII;
        this.isCanShowExternalBar = c1052170dNU.LJIIIIZZ;
        this.showCommentCount = c1052170dNU.LJIIIZ;
        this.isForceShowTitle = c1052170dNU.LJIIJ;
    }
}
