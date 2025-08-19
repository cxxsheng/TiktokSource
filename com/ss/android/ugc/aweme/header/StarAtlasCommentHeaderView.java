package com.ss.android.ugc.aweme.header;

import X.C19L0;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class StarAtlasCommentHeaderView extends AbsCommentHeaderView {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f20;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.STAR_ATLAS;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        AwemeStarAtlas starAtlasInfo;
        StarAtlasLink starAtlasLink;
        if (LJIIL() && (starAtlasInfo = LIZLLL().getStarAtlasInfo()) != null && (starAtlasLink = starAtlasInfo.getStarAtlasLink()) != null) {
            LJIJJ(0);
            TextView textView = (TextView) this.k.getValue();
            String title = starAtlasLink.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = (TextView) this.l.getValue();
            String subTitle = starAtlasLink.getSubTitle();
            if (subTitle != null) {
                str = subTitle;
            }
            textView2.setText(str);
            ((GenericDraweeHierarchy) ((DraweeView) this.j.getValue()).getHierarchy()).setFailureImage(R.color.__res_0x7f0601c7);
            UrlModel avatarIcon = starAtlasLink.getAvatarIcon();
            if (avatarIcon != null && !CollectionUtils.isEmpty(avatarIcon.getUrlList())) {
                FrescoHelper.LJIIJJI(avatarIcon, (RemoteImageView) this.j.getValue());
            } else {
                ((SimpleDraweeView) this.j.getValue()).setImageResource(R.drawable.__res_0x7f0808b9);
            }
            LJ().LJI(starAtlasLink, LIZLLL(), "show", LJII());
            if (this.a instanceof FragmentActivity) {
                CommentService.LIZ.getClass();
                if (CommentServiceImpl.LLLL().LJJII((FragmentActivity) this.a)) {
                    ((TextView) this.k.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.a).getResources(), R.color.TextPrimary));
                    ((TextView) this.l.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.a).getResources(), R.color.__res_0x7f060198));
                } else {
                    if (!CommentServiceImpl.LLLL().LJJIJIL((FragmentActivity) this.a)) {
                        return;
                    }
                    ((TextView) this.k.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.a).getResources(), R.color.__res_0x7f060095));
                    ((TextView) this.l.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.a).getResources(), R.color.__res_0x7f060097));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        StarAtlasLink starAtlasLink;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!LJIIL()) {
            return false;
        }
        C19L0 c19l0LJ = LJ();
        AwemeStarAtlas starAtlasInfo = LIZLLL().getStarAtlasInfo();
        StarAtlasLink starAtlasLink2 = null;
        if (starAtlasInfo != null) {
            starAtlasLink = starAtlasInfo.getStarAtlasLink();
        } else {
            starAtlasLink = null;
        }
        Aweme awemeLIZLLL = LIZLLL();
        String strLJII = LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        c19l0LJ.LJI(starAtlasLink, awemeLIZLLL, "click", strLJII);
        if (LJ().LJFF(LIZLLL())) {
            LJ().LJJIJIIJI(this.a, LIZLLL());
        }
        C19L0 c19l0LJ2 = LJ();
        Context context = this.a;
        AwemeStarAtlas starAtlasInfo2 = LIZLLL().getStarAtlasInfo();
        if (starAtlasInfo2 != null) {
            starAtlasLink2 = starAtlasInfo2.getStarAtlasLink();
        }
        c19l0LJ2.LJII(context, starAtlasLink2, LIZLLL());
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarAtlasCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 573));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 574));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 572));
    }
}
