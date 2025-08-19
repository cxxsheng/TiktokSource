package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2309008uT;
import X.AbstractC2377509De;
import X.C1048150dH0;
import X.C1068460dnl;
import X.C1068830doM;
import X.C10K4;
import X.C1HGI;
import X.C2177108Yc;
import X.C2227308hI;
import X.C2274808ox;
import X.C2308808uR;
import X.C2308908uS;
import X.InterfaceC1056080dTn;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.searcharticle.detail.utils.CmtInputManagerUtil;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ArticleCommentHeaderPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 646));
    public TextView c;
    public MentionEditText d;
    public SmartAvatarImageView e;

    @Override // X.AbstractC2377409Dd
    public final void V() {
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getQContext().activity(), new AObjectS144S0100000_4(this, 259));
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        long commentCount;
        Aweme aweme;
        AwemeStatistics statistics;
        this.c = (TextView) T(R.id.a4l);
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null && (statistics = aweme.getStatistics()) != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        Y(commentCount);
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) T(R.id.mgm);
        this.e = smartAvatarImageView;
        SmartAvatarImageView smartAvatarImageView2 = null;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        smartAvatarImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f084bb2);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(curUser.getAvatarThumb()));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.resize(DuxUnitExtensionKt.dp2px(36), DuxUnitExtensionKt.dp2px(36));
            lightenImageRequestBuilderLoad.LJJIZ = true;
            SmartAvatarImageView smartAvatarImageView3 = this.e;
            if (smartAvatarImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                smartAvatarImageView3 = null;
            }
            lightenImageRequestBuilderLoad.into(smartAvatarImageView3);
            lightenImageRequestBuilderLoad.display();
        }
        SmartAvatarImageView smartAvatarImageView4 = this.e;
        if (smartAvatarImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        } else {
            smartAvatarImageView2 = smartAvatarImageView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView2, new ACListenerS18S0200000_4(smartAvatarImageView2, this, 319));
        ((C1068460dnl) this.b.getValue()).i.LIZLLL(getFragment(), new C2274808ox(new Function1<SoftReference<InterfaceC1056080dTn>, Unit>() { // from class: com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleCommentHeaderPresenter$initView$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SoftReference<InterfaceC1056080dTn> softReference) {
                SoftReference<InterfaceC1056080dTn> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                ArticleCommentHeaderPresenter articleCommentHeaderPresenter = this.this$0;
                InterfaceC1056080dTn interfaceC1056080dTn = it.get();
                articleCommentHeaderPresenter.getClass();
                ICommentInputManager iCommentInputManagerLIZ = CmtInputManagerUtil.LIZ(articleCommentHeaderPresenter.getQContext(), interfaceC1056080dTn);
                MentionEditText mentionEditText = (MentionEditText) articleCommentHeaderPresenter.T(R.id.hwk);
                mentionEditText.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.TextPrimary));
                mentionEditText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.TextPrimary));
                mentionEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f060198));
                articleCommentHeaderPresenter.d = mentionEditText;
                ImageView imageView = (ImageView) articleCommentHeaderPresenter.T(R.id.iv_image);
                imageView.setImageDrawable(imageView.getContext().getDrawable(R.drawable.__res_0x7f084bb7));
                ImageView imageView2 = (ImageView) articleCommentHeaderPresenter.T(R.id.a56);
                imageView2.setImageDrawable(imageView2.getContext().getDrawable(R.drawable.__res_0x7f084bb5));
                ImageView imageView3 = (ImageView) articleCommentHeaderPresenter.T(R.id.mxm);
                imageView3.setImageDrawable(imageView3.getContext().getDrawable(R.drawable.__res_0x7f084bb6));
                if (iCommentInputManagerLIZ != null) {
                    iCommentInputManagerLIZ.LJIIJ(articleCommentHeaderPresenter.d, "commentInputManager_edit");
                    iCommentInputManagerLIZ.LJIIJ(imageView, "commentInputManager_image");
                    iCommentInputManagerLIZ.LJIIJ(imageView2, "commentInputManager_at");
                    iCommentInputManagerLIZ.LJIIJ(imageView3, "commentInputManager_emoji");
                    iCommentInputManagerLIZ.LJIIJJI("commentInputManager_edit");
                    iCommentInputManagerLIZ.LJIIJJI("commentInputManager_image");
                    iCommentInputManagerLIZ.LJIIJJI("commentInputManager_at");
                    iCommentInputManagerLIZ.LJIIJJI("commentInputManager_emoji");
                }
                MentionEditText mentionEditText2 = articleCommentHeaderPresenter.d;
                if (mentionEditText2 != null) {
                    mentionEditText2.setKeyListener(null);
                    mentionEditText2.setEllipsize(TextUtils.TruncateAt.END);
                }
                return Unit.INSTANCE;
            }
        }));
        ((C1068460dnl) this.b.getValue()).j.LJFF(getFragment(), new C2274808ox(new ALambdaS888S0100000_4(this, 678)));
    }

    public final void X() {
        String enterFrom;
        String aid;
        String aid2;
        Integer numValueOf;
        ArticleDetailParams articleDetailParams;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        ArticleDetailParams articleDetailParams2;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return;
        }
        C2308908uS c2308908uSLIZ = C2308808uR.LIZ(QPresenterKt.getContext(this), curUser.getUid());
        String secUid = curUser.getSecUid();
        String str = "";
        if (secUid == null) {
            secUid = "";
        }
        c2308908uSLIZ.LIZLLL(secUid);
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc == null || (articleDetailParams2 = c2177108Yc.a) == null || (enterFrom = articleDetailParams2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        c2308908uSLIZ.LIZIZ(enterFrom, "enter_from");
        C2177108Yc c2177108Yc2 = this.a;
        Aweme aweme4 = null;
        if (c2177108Yc2 != null && (aweme3 = c2177108Yc2.b) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        c2308908uSLIZ.LIZIZ(aid, "id");
        C2177108Yc c2177108Yc3 = this.a;
        if (c2177108Yc3 != null && (aweme2 = c2177108Yc3.b) != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        c2308908uSLIZ.LIZIZ(aid2, "source_aid");
        C2177108Yc c2177108Yc4 = this.a;
        if (c2177108Yc4 != null && (aweme = c2177108Yc4.b) != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        c2308908uSLIZ.LIZIZ(numValueOf, "extra_aweme_type");
        AbstractC2309008uT.LIZ(c2308908uSLIZ, null, 3);
        C1068830doM c1068830doM = C1068830doM.LIZ;
        C2177108Yc c2177108Yc5 = this.a;
        if (c2177108Yc5 != null) {
            articleDetailParams = c2177108Yc5.a;
        } else {
            articleDetailParams = null;
        }
        String uid = curUser.getUid();
        if (uid != null) {
            str = uid;
        }
        C2177108Yc c2177108Yc6 = this.a;
        if (c2177108Yc6 != null) {
            aweme4 = c2177108Yc6.b;
        }
        c1068830doM.LIZIZ(articleDetailParams, str, aweme4, "click_author_name");
    }

    public final void Y(long j) {
        String string;
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentCountView");
            textView = null;
        }
        if (j <= 0) {
            string = "评论";
        } else {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1154dd, C1HGI.LIZIZ(j));
            Intrinsics.checkNotNull(string);
        }
        textView.setText(string);
    }
}
