package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C816670Vu2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedSocialPostTimeModule extends FeedBasicModeModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialPostTimeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C816670Vu2() { // from class: X.0Vtw
            @Override // X.C816670Vu2
            public final String LJJJJLI(Aweme aweme) {
                long timeInMillis = Calendar.getInstance().getTimeInMillis() - (aweme.getCreateTime() * 1000);
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && timeInMillis <= 600000) {
                    String string = getQContext().context().getString(R.string.just_now);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String strLJJJJLI = super.LJJJJLI(aweme);
                Intrinsics.checkNotNullExpressionValue(strLJJJJLI, "getPostTimeDesc(...)");
                return strLJJJJLI;
            }
        };
    }

    public FeedSocialPostTimeModule(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d3565);
        Intrinsics.checkNotNull(view);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zg_res_0x7f0abc0f);
        textView.setTextSize(12.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        Intrinsics.checkNotNullExpressionValue(view, "also(...)");
        return view;
    }
}
