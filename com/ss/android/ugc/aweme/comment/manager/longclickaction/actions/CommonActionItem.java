package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions;

import X.C1053000dOp;
import X.C1061630dck;
import X.InterfaceC1050660dL3;
import X.InterfaceC1050680dL5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelCustomParam;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelScene;
import com.ss.android.ugc.aweme.comment.param.CustomItem;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommonActionItem extends CommentLongPressItemModel {

    /* renamed from: m, reason: collision with root package name */
    public final C1061630dck f8997m;
    public final CommentActionParams n;

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "common";
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final String LJIILLIIL() {
        CommentLongPanelScene scene;
        String commonId;
        String iconUrl;
        CustomItem customItem;
        CustomItem customItem2;
        CustomItem customItem3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentLongPanel#ActionItem: scene = ");
        CommentLongPanelCustomParam commentLongPanelCustomParam = this.n.LJIJI;
        if (commentLongPanelCustomParam != null) {
            scene = commentLongPanelCustomParam.getScene();
        } else {
            scene = null;
        }
        sb.append(scene);
        sb.append(", enter_from = ");
        sb.append(this.n.LJIIIZ);
        sb.append(", commonId = ");
        C1061630dck c1061630dck = this.f8997m;
        if (c1061630dck != null && (customItem3 = c1061630dck.LIZIZ) != null) {
            commonId = customItem3.getCommonId();
        } else {
            commonId = null;
        }
        sb.append(commonId);
        sb.append(", icon_url = ");
        C1061630dck c1061630dck2 = this.f8997m;
        if (c1061630dck2 != null && (customItem2 = c1061630dck2.LIZIZ) != null) {
            iconUrl = customItem2.getIconUrl();
        } else {
            iconUrl = null;
        }
        sb.append(iconUrl);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1061630dck c1061630dck3 = this.f8997m;
        if (c1061630dck3 == null || (customItem = c1061630dck3.LIZIZ) == null) {
            return null;
        }
        return customItem.getIconUrl();
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        CommentLongPanelScene scene;
        String commonId;
        CustomItem customItem;
        String content;
        CustomItem customItem2;
        CustomItem customItem3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentLongPanel#ActionItem: scene = ");
        CommentLongPanelCustomParam commentLongPanelCustomParam = this.n.LJIJI;
        String content2 = null;
        if (commentLongPanelCustomParam != null) {
            scene = commentLongPanelCustomParam.getScene();
        } else {
            scene = null;
        }
        sb.append(scene);
        sb.append(", enter_from = ");
        sb.append(this.n.LJIIIZ);
        sb.append(", commonId = ");
        C1061630dck c1061630dck = this.f8997m;
        if (c1061630dck != null && (customItem3 = c1061630dck.LIZIZ) != null) {
            commonId = customItem3.getCommonId();
        } else {
            commonId = null;
        }
        sb.append(commonId);
        sb.append(", title = ");
        C1061630dck c1061630dck2 = this.f8997m;
        if (c1061630dck2 != null && (customItem2 = c1061630dck2.LIZIZ) != null) {
            content2 = customItem2.getContent();
        }
        sb.append(content2);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1061630dck c1061630dck3 = this.f8997m;
        if (c1061630dck3 == null || (customItem = c1061630dck3.LIZIZ) == null || (content = customItem.getContent()) == null) {
            return "";
        }
        return content;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        String strLIZ;
        String commonId;
        CustomItem customItem;
        super.LJJ(i);
        InterfaceC1050680dL5 interfaceC1050680dL5 = this.k;
        if (interfaceC1050680dL5 != null) {
            C1061630dck c1061630dck = this.f8997m;
            if (c1061630dck == null || (strLIZ = c1061630dck.LIZ()) == null) {
                strLIZ = "common";
            }
            C1061630dck c1061630dck2 = this.f8997m;
            if (c1061630dck2 != null && (customItem = c1061630dck2.LIZIZ) != null) {
                commonId = customItem.getCommonId();
            } else {
                commonId = null;
            }
            InterfaceC1050660dL3 interfaceC1050660dL3LIZIZ = interfaceC1050680dL5.LIZIZ(strLIZ, commonId);
            if (interfaceC1050660dL3LIZIZ != null) {
                interfaceC1050660dL3LIZIZ.LIZ(i, this.n);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonActionItem(C1061630dck c1061630dck, CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.f8997m = c1061630dck;
        this.n = actionParams;
    }
}
