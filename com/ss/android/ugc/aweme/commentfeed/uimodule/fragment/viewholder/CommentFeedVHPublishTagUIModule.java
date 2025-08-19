package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C1035640cwp;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputEditFontScaleExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHPublishTagUIModule;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.ImageChallengeStruct;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedVHPublishTagUIModule extends QUIModule {
    public final CommentFeedFragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHPublishTagUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1035510cwc(this.a) { // from class: X.0cwn
            @Override // X.AbstractC1035870cxC
            public final boolean Y() {
                return true;
            }

            @Override // X.AbstractC1035870cxC
            public final boolean Z() {
                return true;
            }

            @Override // X.AbstractC1035870cxC
            public final Class<? extends QUIModule> U() {
                return CommentFeedVHPublishTagUIModule.class;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                final ImageChallengeStruct imageChallengeStruct;
                FeedCommentConfigStruct feedCommentConfigStruct;
                super.onBind(qModel);
                getQuery().gone();
                if (!C1035640cwp.LIZ(qModel)) {
                    return;
                }
                Aweme aweme = this.f;
                if (aweme != null && (feedCommentConfigStruct = aweme.feedCommentConfig) != null) {
                    imageChallengeStruct = feedCommentConfigStruct.imageChallenge;
                } else {
                    imageChallengeStruct = null;
                }
                View viewViewNullable = getQuery().viewNullable();
                if (viewViewNullable != null) {
                    TimonTransmit.android_view_View_post(viewViewNullable, new Runnable() { // from class: X.0cwo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String string;
                            boolean z;
                            String str;
                            getQuery().visible();
                            Query queryFind = getQuery().find(R.id._21z_res_0x7f0abc73);
                            ImageChallengeStruct imageChallengeStruct2 = imageChallengeStruct;
                            String str2 = null;
                            if (imageChallengeStruct2 == null || (string = imageChallengeStruct2.innerPublishText) == null || !StringUtilsKt.isNonNullOrEmpty(string)) {
                                string = getQContext().context().getString(R.string.__res_0x7f1109a3);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            queryFind.text(string);
                            CommentInputEditFontScaleExp.LIZ((TextView) getQuery().find(R.id._21z_res_0x7f0abc73).viewNullable(), 14.0f);
                            C1035620cwn c1035620cwn = this.a;
                            ImageChallengeStruct imageChallengeStruct3 = imageChallengeStruct;
                            c1035620cwn.getClass();
                            if (imageChallengeStruct3 != null && (str = imageChallengeStruct3.innerText) != null && str.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                c1035620cwn.getQuery().find(R.id.divider).gone();
                                c1035620cwn.getQuery().find(R.id._2i9_res_0x7f0ab97d).gone();
                                return;
                            }
                            c1035620cwn.getQuery().find(R.id.divider).visible();
                            Query queryFind2 = c1035620cwn.getQuery().find(R.id._2i9_res_0x7f0ab97d);
                            queryFind2.visible();
                            if (imageChallengeStruct3 != null) {
                                str2 = imageChallengeStruct3.innerText;
                            }
                            queryFind2.text(str2);
                        }
                    });
                }
                getQuery().clickListener(new ACListenerS37S0200000_24(imageChallengeStruct, this, 27));
            }

            @Override // X.AbstractC1035870cxC
            public final void d0(int i) {
                String str;
                String cid;
                if (getQuery().find(R.id._2i9_res_0x7f0ab97d).isVisible()) {
                    C1035830cx8 c1035830cx8 = this.d;
                    Integer numValueOf = null;
                    if (c1035830cx8 != null) {
                        str = c1035830cx8.LJFF;
                    } else {
                        str = null;
                    }
                    Aweme aweme = this.f;
                    Comment comment = this.g;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
                    eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme));
                    if (comment != null) {
                        cid = comment.getCid();
                    } else {
                        cid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_id", cid);
                    if (comment != null) {
                        numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment));
                    }
                    eventMapBuilderNewBuilder.appendParam("is_cmt_author", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("inflow_pic_challenge_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobImageChallengeInfoTagShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHPublishTagUIModule(CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Integer num = 0;
        num.intValue();
        if (C1035640cwp.LIZ(qModel)) {
            return num.intValue();
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u6c);
        } else {
            viewStub = null;
        }
        Intrinsics.checkNotNull(viewStub, "null cannot be cast to non-null type android.view.ViewStub");
        viewStub.setInflatedId(R.id.u6c);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d0459);
        return viewStub;
    }
}
