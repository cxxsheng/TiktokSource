package com.ss.android.ugc.aweme.base.module.player.widget.function;

import X.C0Y5K;
import X.C0YYD;
import X.C1181120gjT;
import X.C850710XIs;
import X.C861410Xk0;
import X.C863530XnQ;
import X.C867250XtQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIaaIapMusicTimeFixSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoMusicTimeModule extends SearchBaseUIModule {
    public static final /* synthetic */ int i = 0;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i2) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoMusicTimeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchVideoMusicTimePresenter();
    }

    public SearchVideoMusicTimeModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        String anchorMessage;
        boolean z;
        SearchCardParams searchCardParams;
        SearchCardParams searchCardParams2 = null;
        aweme = null;
        Aweme aweme2 = null;
        if (GeneralSearchVideoPlayerNative.LIZIZ()) {
            Pair pairLIZ = C863530XnQ.LIZ(qModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[visibility] ");
            sb.append((String) pairLIZ.getSecond());
            sb.append(' ');
            if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null) {
                aweme2 = searchCardParams.f8617m;
            }
            sb.append(C0YYD.LIZ(aweme2));
            C1181120gjT.LIZ("SearchVideoMusicTimeMod", StringBuilderCache.release(sb));
            return ((Number) pairLIZ.getFirst()).intValue();
        }
        if (qModel instanceof SearchCardParams) {
            searchCardParams2 = (SearchCardParams) qModel;
        }
        if (searchCardParams2 == null || (aweme = searchCardParams2.f8617m) == null) {
            return 8;
        }
        if (SearchIaaIapMusicTimeFixSettings.LIZ() && C867250XtQ.LIZIZ(aweme)) {
            return 8;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo == null || (anchorMessage = anchorInfo.getAnchorMessage()) == null) {
            anchorMessage = "";
        }
        if (anchorMessage.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (C861410Xk0.LIZ(aweme) && (!SearchIterationCodeSettings.LIZIZ("fix_xigua_componentization_ui_abnormal")))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SearchVideoMusicTimeModule entryVisibility: GONE， desc: ");
            sb2.append(aweme.getDesc());
            Log.i("search_video_bottom_bar_above", StringBuilderCache.release(sb2));
            return 8;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SearchVideoMusicTimeModule entryVisibility: Visible， desc: ");
        sb3.append(aweme.getDesc());
        Log.i("search_video_bottom_bar_above", StringBuilderCache.release(sb3));
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Set set;
        boolean z;
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set2 = null;
        if (data.getStatus() == null) {
            set = null;
        } else {
            AwemeStatus status = data.getStatus();
            Intrinsics.checkNotNull(status);
            set = (Set) dirtyFields.get(status);
        }
        if (data.getSearchExtraStruct() != null) {
            SearchExtraStruct searchExtraStruct = data.getSearchExtraStruct();
            Intrinsics.checkNotNull(searchExtraStruct);
            set2 = (Set) dirtyFields.get(searchExtraStruct);
        }
        boolean z2 = true;
        if (set2 != null && (set2.contains("searchShopStruct") || set2.contains("viewControlStruct"))) {
            z = true;
        } else {
            z = false;
        }
        if (set == null || !set.contains("anchor_info")) {
            z2 = false;
        }
        if (z || z2) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d310c);
        ViewGroup.LayoutParams layoutParams2 = viewLJIIZILJ.getLayoutParams();
        if (!(layoutParams2 instanceof RelativeLayout.LayoutParams) || (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new RelativeLayout.LayoutParams(viewLJIIZILJ.getLayoutParams());
        }
        layoutParams.addRule(2, R.id.rd2);
        layoutParams.addRule(8, R.id.oe4);
        layoutParams.bottomMargin = (int) C850710XIs.LIZIZ(10);
        layoutParams.leftMargin = (int) C850710XIs.LIZIZ(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
        return viewLJIIZILJ;
    }
}
