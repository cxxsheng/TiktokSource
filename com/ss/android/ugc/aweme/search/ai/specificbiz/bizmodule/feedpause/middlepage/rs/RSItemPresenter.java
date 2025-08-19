package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs;

import X.C1008303qA;
import X.C1008403qB;
import X.C1111104Gc;
import X.C1201420hGD;
import X.C897670Z3i;
import Y.ACListenerS63S0100000_26;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingWordsShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiViewUtils;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RSItemPresenter extends QPresenter {
    public final C1008403qB a;
    public final C1008303qA b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public final AiRSViewModel T() {
        return (AiRSViewModel) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str;
        String str2;
        String str3;
        C1201420hGD c1201420hGD;
        FeedPauseFeedInfo feedPauseFeedInfo;
        C1201420hGD c1201420hGD2;
        C1201420hGD c1201420hGD3;
        C1201420hGD c1201420hGD4;
        FeedPauseFeedInfo feedPauseFeedInfo2;
        SoftReference softReference;
        Bitmap bitmap;
        ImageView imageView;
        UrlModel urlModelLIZIZ;
        List<String> urlList;
        String str4;
        C1201420hGD c1201420hGD5;
        FeedPauseFeedInfo feedPauseFeedInfo3;
        int i;
        View view = getView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            String strLIZ = null;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                C1008303qA c1008303qA = this.b;
                if (c1008303qA != null) {
                    i = c1008303qA.LIZ;
                } else {
                    i = 0;
                }
                marginLayoutParams.bottomMargin = i;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            TextView textView = (TextView) this.e.getValue();
            if (textView != null) {
                SearchAiViewUtils.LIZJ(textView);
            }
            TextView textView2 = (TextView) this.e.getValue();
            if (textView2 != null) {
                textView2.setText(this.a.LIZ());
            }
            if (this.a.LIZIZ()) {
                ImageView imageView2 = (ImageView) this.f.getValue();
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                View view2 = (View) this.f.getValue();
                if (view2 != null) {
                    C1111104Gc.LIZ(30, 30, view2);
                }
                AiRSViewModel aiRSViewModelT = T();
                if (aiRSViewModelT != null && (((urlModelLIZIZ = aiRSViewModelT.c) != null || ((c1201420hGD5 = aiRSViewModelT.b) != null && (feedPauseFeedInfo3 = c1201420hGD5.LJ) != null && (urlModelLIZIZ = feedPauseFeedInfo3.LIZIZ()) != null)) && (urlList = urlModelLIZIZ.getUrlList()) != null && (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null)) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str4);
                    lightenImageRequestBuilderLoad.intoImageView((ImageView) this.f.getValue());
                    lightenImageRequestBuilderLoad.callerId("SearchAiRS");
                    lightenImageRequestBuilderLoad.display();
                } else {
                    AiRSViewModel aiRSViewModelT2 = T();
                    if (aiRSViewModelT2 != null && (c1201420hGD4 = aiRSViewModelT2.b) != null && (feedPauseFeedInfo2 = c1201420hGD4.LJ) != null && (softReference = (SoftReference) feedPauseFeedInfo2.LJII.getValue()) != null && (bitmap = (Bitmap) softReference.get()) != null && (imageView = (ImageView) this.f.getValue()) != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS63S0100000_26(this, 49));
            SearchAiTrendingWordsShowEvent searchAiTrendingWordsShowEvent = new SearchAiTrendingWordsShowEvent();
            AiRSViewModel aiRSViewModelT3 = T();
            if (aiRSViewModelT3 != null && (c1201420hGD3 = aiRSViewModelT3.b) != null) {
                str = c1201420hGD3.LIZIZ;
            } else {
                str = null;
            }
            searchAiTrendingWordsShowEvent.LJJIJIIJI(str);
            AiRSViewModel aiRSViewModelT4 = T();
            if (aiRSViewModelT4 != null && (c1201420hGD2 = aiRSViewModelT4.b) != null) {
                str2 = c1201420hGD2.LIZJ;
            } else {
                str2 = null;
            }
            searchAiTrendingWordsShowEvent.LJJJLL(str2);
            AiRSViewModel aiRSViewModelT5 = T();
            if (aiRSViewModelT5 != null && (c1201420hGD = aiRSViewModelT5.b) != null && (feedPauseFeedInfo = c1201420hGD.LJ) != null) {
                strLIZ = feedPauseFeedInfo.LIZ();
            }
            searchAiTrendingWordsShowEvent.LJJIJIIJIL(strLIZ);
            if (this.a.LIZIZ()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            searchAiTrendingWordsShowEvent.LJJI("has_pic", str3);
            searchAiTrendingWordsShowEvent.LJJI("search_position", "feed_pause_middle_page");
            Intrinsics.checkNotNull(searchAiTrendingWordsShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent");
            searchAiTrendingWordsShowEvent.LJJI("words_content", this.a.LIZ());
            searchAiTrendingWordsShowEvent.LJJI("words_position", String.valueOf(this.c));
            searchAiTrendingWordsShowEvent.LJJI("words_source", "ai_video_recom");
            Intrinsics.checkNotNull(searchAiTrendingWordsShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent");
            searchAiTrendingWordsShowEvent.LJJIIZ(C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c941629"));
            searchAiTrendingWordsShowEvent.post();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public RSItemPresenter(C1008403qB data, C1008303qA c1008303qA, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = c1008303qA;
        this.c = i;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 389));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 388));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 387));
    }
}
