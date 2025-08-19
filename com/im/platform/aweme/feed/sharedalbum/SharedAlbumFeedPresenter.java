package com.im.platform.aweme.feed.sharedalbum;

import X.C0FF8;
import X.C0LVK;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C556930Lm4;
import X.C817760Vvn;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.text.DateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS35S2100000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharedAlbumFeedPresenter implements QIPresenter {
    public final IDetailFeedContext<FeedParam> a;
    public final Lazy b;
    public boolean c;
    public View d;
    public DuxTextView e;
    public C0LVK f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        this.c = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.c;
    }

    public SharedAlbumFeedPresenter(IDetailFeedContext<FeedParam> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(31));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        DetailAwemeQModel detailAwemeQModel;
        Aweme aweme;
        C556930Lm4 c556930Lm4;
        String newCreateTimeDescriptionForSessionListVXStyle;
        String strLJFF;
        Intrinsics.checkNotNullParameter(view, "view");
        String conversationId = null;
        if (!(qModel instanceof DetailAwemeQModel) || (detailAwemeQModel = (DetailAwemeQModel) qModel) == null || (aweme = detailAwemeQModel.getAweme()) == null || (c556930Lm4 = (C556930Lm4) aweme.getOtherParam("KEY_SHARED_ALBUM_MEDIA")) == null) {
            return;
        }
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1nu_res_0x7f0ab3ed);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mj7);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1nw_res_0x7f0ab3ef);
        if (textView != null) {
            if (C1838840xqJ.LIZIZ.LIZ().LJIIIIZZ(Long.valueOf(c556930Lm4.LIZIZ()))) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113cda);
            } else {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1141f6);
            }
            textView.setText(strLJFF);
        }
        if (!C1838840xqJ.LIZIZ.LIZ().LJIIIIZZ(Long.valueOf(c556930Lm4.LIZIZ()))) {
            DuxTextView duxTextView = this.e;
            if (duxTextView != null) {
                duxTextView.setText(((DateFormat) this.b.getValue()).format(new Date(c556930Lm4.LIZJ() * 1000)));
            }
        } else {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(c556930Lm4.LIZIZ()));
            if (conversationLJI != null) {
                conversationId = conversationLJI.getConversationId();
            }
            if (c556930Lm4.LIZJ() <= 0) {
                newCreateTimeDescriptionForSessionListVXStyle = "";
            } else {
                newCreateTimeDescriptionForSessionListVXStyle = TimeUtils.getNewCreateTimeDescriptionForSessionListVXStyle(this.a.getActivity(), c556930Lm4.LIZJ() * 1000);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(newCreateTimeDescriptionForSessionListVXStyle);
            sb.append(" · ");
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f114020));
            String strRelease = StringBuilderCache.release(sb);
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(c556930Lm4.LIZLLL());
            c0ff8.LIZ.LJ = "setDateTvText";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS35S2100000_13(conversationId, this, strRelease, 0));
        }
        View view2 = this.d;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS486S0200000_13(this, c556930Lm4, 19));
        }
        this.c = true;
    }
}
