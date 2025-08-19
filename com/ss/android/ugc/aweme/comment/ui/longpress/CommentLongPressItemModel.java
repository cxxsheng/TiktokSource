package com.ss.android.ugc.aweme.comment.ui.longpress;

import X.AbstractC1069140dor;
import X.C1046230dDu;
import X.C1053010dOq;
import X.C1053070dOw;
import X.InterfaceC1050680dL5;
import X.InterfaceC1064760dhn;
import X.InterfaceC1081140e8D;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentLongPressPanelItemHideArrowSettings;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class CommentLongPressItemModel extends AbstractC1069140dor implements InterfaceC1064760dhn {
    public final CommentActionParams j;
    public final InterfaceC1050680dL5 k;
    public final DefaultChannelKey l;

    public int LJIILL() {
        return -1;
    }

    public String LJIILLIIL() {
        return null;
    }

    public Drawable LJIIZILJ() {
        return null;
    }

    public boolean LJIJI() {
        return false;
    }

    public boolean LJJI() {
        return true;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.l;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return CommentLongPressItem.class;
    }

    public final boolean LJIJJ() {
        if (this.i == 1) {
            return true;
        }
        return false;
    }

    public int[] LJIJ() {
        return new int[]{-2, -2};
    }

    public final boolean LJIJJLI() {
        if (this.i == 2) {
            return true;
        }
        return false;
    }

    public boolean LJJIFFI() {
        return !((Boolean) CommentLongPressPanelItemHideArrowSettings.LIZ.getValue()).booleanValue();
    }

    public void LJIL(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
    }

    public boolean LJJII(FrameLayout customTail) {
        Intrinsics.checkNotNullParameter(customTail, "customTail");
        return false;
    }

    public void LJJ(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        if (LJIJI()) {
            return;
        }
        DialogFragment dialogFragment = this.j.LIZLLL;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Comment long click panel click: {");
        sb.append((Object) getTitle());
        sb.append('}');
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LJ("CommentLongPressItem", "onClick");
        CommentRoot<?> commentRoot = this.j.LJI;
        String cid = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
            str2 = commentRoot.LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        commentLoggerBuilderLIZIZ.LIZJ(new C1053010dOq("comment_list_action", str, str2, null));
        CommentActionParams commentActionParams = this.j;
        CommentRoot<?> commentRoot2 = commentActionParams.LJI;
        if (commentRoot2 != null) {
            str3 = commentRoot2.LIZ;
            str4 = commentRoot2.LIZIZ;
        } else {
            str3 = null;
            str4 = null;
        }
        String str5 = commentActionParams.LJIIIZ;
        Comment comment = commentActionParams.LJIIIIZZ;
        if (comment != null) {
            cid = comment.getCid();
        }
        commentLoggerBuilderLIZIZ.LIZIZ(new C1046230dDu(str3, str4, str5, cid));
        commentLoggerBuilderLIZIZ.LIZLLL();
    }

    public CommentLongPressItemModel(CommentActionParams params, InterfaceC1050680dL5 interfaceC1050680dL5) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j = params;
        this.k = interfaceC1050680dL5;
        this.l = DefaultChannelKey.f67default;
    }
}
