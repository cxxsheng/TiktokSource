package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe;

import X.C05I4;
import X.C0MFH;
import X.C0MYC;
import X.C0MYS;
import X.C0MZ8;
import X.C1748690vUu;
import X.C1848800y6N;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SubscribeCellUI extends AbsCellUI<SubscribeState> {
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final C0MYC contentClickListener = new C0MFH() { // from class: X.0MYC
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            List<Article> articleList;
            long cardId;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            SubscribeContent subscribeContent = this.a.subContent;
            if (subscribeContent != null && (articleList = subscribeContent.getArticleList()) != null && (!articleList.isEmpty())) {
                Article article = articleList.get(0);
                long articleId = article.getArticleId();
                C1726060uuP.LIZIZ(article.getJumpUrl(), "bind_common_click");
                Object tag = view.getTag(134217728);
                if (tag != null) {
                    long msgId = ((Message) tag).getMsgId();
                    SubscribeContent subscribeContent2 = this.a.subContent;
                    if (subscribeContent2 != null) {
                        cardId = subscribeContent2.getCardId();
                    } else {
                        cardId = 0;
                    }
                    C1848800y6N.LLD(msgId, cardId, articleId, "chat_message_card_click");
                }
            }
        }
    };
    public RemoteImageView ivContent;
    public Message message;
    public View rootView;
    public SubscribeContent subContent;
    public RemoteImageView titleIcon;
    public TextView titleName;
    public TextView titleTime;
    public TextView tvDescription;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.e5k;
    }

    private final void updateContentBg(Message message) {
        if (message == null) {
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        View view = this.rootView;
        if (view != null) {
            view.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        TextView textView = this.titleName;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
        }
        TextView textView2 = this.titleTime;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        List<Article> articleList;
        long cardId;
        long articleId;
        Intrinsics.checkNotNullParameter(message, "message");
        SubscribeContent subscribeContent = this.subContent;
        Article article = null;
        if (subscribeContent != null) {
            articleList = subscribeContent.getArticleList();
        } else {
            articleList = null;
        }
        if (C1748690vUu.LIZIZ(articleList)) {
            if (articleList != null) {
                article = articleList.get(0);
            }
            long msgId = message.getMsgId();
            SubscribeContent subscribeContent2 = this.subContent;
            if (subscribeContent2 != null) {
                cardId = subscribeContent2.getCardId();
            } else {
                cardId = 0;
            }
            if (article != null) {
                articleId = article.getArticleId();
            } else {
                articleId = 0;
            }
            C1848800y6N.LLD(msgId, cardId, articleId, "chat_message_card_show");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.titleIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.z4u);
        this.titleName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._0pr_res_0x7f0aaddf);
        this.titleTime = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._0q2_res_0x7f0aae12);
        this.ivContent = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.nmx);
        this.tvDescription = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.nmy);
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.root_view);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJ = ZoomUtils.LJ(context, 12.0d);
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        expandContainerWidth(iLJ, ZoomUtils.LJ(context2, 12.0d));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19e0, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final void expandContainerWidth(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View contentView = getMHolderContext().getContentView();
        ViewGroup.LayoutParams layoutParams = null;
        if (contentView != null) {
            layoutParams = contentView.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = -1;
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(contentView, marginLayoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SubscribeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SubscribeState state, int i, List<? extends Object> payloads) {
        List<Article> articleList;
        Article article;
        String title;
        long jLongValue;
        Long receiveTime;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.subContent = state.getContent();
        Message msg = state.getMsg();
        if (msg != null) {
            updateContentBg(msg);
            this.message = msg;
        }
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setTag(50331648, 70);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.avatar_iv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            TextView textView = this.titleTime;
            UrlModel articleImg = null;
            if (textView != null) {
                Context context = textView.getContext();
                SubscribeContent subscribeContent = this.subContent;
                if (subscribeContent != null && (receiveTime = subscribeContent.getReceiveTime()) != null) {
                    jLongValue = receiveTime.longValue();
                } else {
                    jLongValue = 0;
                }
                textView.setText(TimeUtils.getCreateTimeDescription(context, jLongValue));
            }
            SubscribeContent subscribeContent2 = this.subContent;
            if (subscribeContent2 != null) {
                articleList = subscribeContent2.getArticleList();
            } else {
                articleList = null;
            }
            if (C1748690vUu.LIZIZ(articleList)) {
                if (articleList != null) {
                    article = articleList.get(0);
                } else {
                    article = null;
                }
                TextView textView2 = this.tvDescription;
                if (textView2 != null) {
                    if (article != null) {
                        title = article.getTitle();
                    } else {
                        title = null;
                    }
                    textView2.setText(title);
                }
                RemoteImageView remoteImageView = this.ivContent;
                if (article != null) {
                    articleImg = article.getArticleImg();
                }
                ImFrescoHelper.LIZ(remoteImageView, articleImg, "SubscribeViewHolder");
            }
            getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
            getMHolderContext().LIZLLL(this.contentClickListener);
        }
        ImFrescoHelper.LIZ(this.titleIcon, state.getTitleIcon(), "SubscribeCellHolder");
        TextView textView3 = this.titleName;
        if (textView3 != null) {
            textView3.setText(state.getTitleName());
        }
    }
}
