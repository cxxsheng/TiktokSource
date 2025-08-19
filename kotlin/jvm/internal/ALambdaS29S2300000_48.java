package kotlin.jvm.internal;

import X.C1857120yJn;
import X.C19460310y6;
import X.C19464310yk;
import X.C2249761Cup;
import android.content.Context;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS29S2300000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS29S2300000_48 r3) {
        /*
            java.lang.String r1 = r3.s0
            java.lang.Object r0 = r3.l3
            X.1Cup r0 = (X.C2249761Cup) r0
            r2 = 0
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.LIZLLL
        Lb:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L33
            java.lang.String r1 = r3.s1
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI) r0
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r0.iconView
            if (r0 == 0) goto L1f
            java.lang.Object r2 = r0.getTag()
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L33
            java.lang.Object r1 = r3.l4
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI) r1
            java.lang.Object r0 = r3.l2
            java.io.File r0 = (java.io.File) r0
            r1.loadCover(r0)
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            java.lang.Object r1 = r3.l4
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI) r1
            java.lang.String r0 = "checkPicValidAndSet url md5 error"
            r1.loadDefaultIcon(r0)
            goto L30
        L3d:
            r0 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS29S2300000_48.invoke$1(kotlin.jvm.internal.ALambdaS29S2300000_48):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS29S2300000_48 r3) {
        /*
            java.lang.String r1 = r3.s0
            java.lang.Object r0 = r3.l3
            X.1Cup r0 = (X.C2249761Cup) r0
            r2 = 0
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.LIZLLL
        Lb:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L33
            java.lang.String r1 = r3.s1
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder) r0
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r0.N4
            if (r0 == 0) goto L1f
            java.lang.Object r2 = r0.getTag()
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L33
            java.lang.Object r1 = r3.l4
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder) r1
            java.lang.Object r0 = r3.l2
            java.io.File r0 = (java.io.File) r0
            r1.r4(r0)
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            java.lang.Object r1 = r3.l4
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder r1 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder) r1
            java.lang.String r0 = "checkPicValidAndSet url md5 error"
            r1.s4(r0)
            goto L30
        L3d:
            r0 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS29S2300000_48.invoke$2(kotlin.jvm.internal.ALambdaS29S2300000_48):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S2300000_48 aLambdaS29S2300000_48) {
        int i;
        String labelClickUrl = ((UserInfoFollowLabel) aLambdaS29S2300000_48.l2).getLabelClickUrl();
        if (labelClickUrl != null && labelClickUrl.length() > 0) {
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJIIZILJ(C1857120yJn.LIZ(((UserInfoFollowLabel) aLambdaS29S2300000_48.l2).getLabelType()), ((User) aLambdaS29S2300000_48.l3).getUid(), aLambdaS29S2300000_48.s1);
            Context context = ((MultiIconLabelCellBlock) aLambdaS29S2300000_48.l4).LIZ.getContext();
            UrlBuilder urlBuilder = new UrlBuilder(((UserInfoFollowLabel) aLambdaS29S2300000_48.l2).getLabelClickUrl());
            C19464310yk c19464310yk = (C19464310yk) ((MultiIconLabelCellBlock) aLambdaS29S2300000_48.l4).LIZIZ;
            if (c19464310yk != null && c19464310yk.LIZ) {
                i = 1;
            } else {
                i = 2;
            }
            urlBuilder.addParam("role", i);
            MultiIconLabelCellBlock multiIconLabelCellBlock = (MultiIconLabelCellBlock) aLambdaS29S2300000_48.l4;
            String str = aLambdaS29S2300000_48.s1;
            String str2 = aLambdaS29S2300000_48.s0;
            C19464310yk c19464310yk2 = (C19464310yk) multiIconLabelCellBlock.LIZIZ;
            if (c19464310yk2 == null || !c19464310yk2.LIZ) {
                urlBuilder.addParam("ironfan_action", "close");
                urlBuilder.addParam("enter_from", str);
                urlBuilder.addParam("uid", str2);
            }
            SmartRouter.buildRoute(context, urlBuilder.build()).open();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2300000_48(UserInfoFollowLabel userInfoFollowLabel, User user, String str, MultiIconLabelCellBlock multiIconLabelCellBlock, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = userInfoFollowLabel;
        this.l3 = user;
        this.s1 = str;
        this.l4 = multiIconLabelCellBlock;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2300000_48(String str, C2249761Cup c2249761Cup, String str2, TextWebLinkCardCellUI textWebLinkCardCellUI, File file, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = c2249761Cup;
        this.s1 = str2;
        this.l4 = textWebLinkCardCellUI;
        this.l2 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2300000_48(String str, C2249761Cup c2249761Cup, String str2, TextWebLinkCardViewHolder textWebLinkCardViewHolder, File file, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = c2249761Cup;
        this.s1 = str2;
        this.l4 = textWebLinkCardViewHolder;
        this.l2 = file;
    }
}
