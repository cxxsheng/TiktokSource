package com.ss.android.ugc.aweme.base.card;

import X.AbstractC869170XwW;
import X.C09CR;
import X.C861150Xja;
import X.C862230XlK;
import X.C864720XpL;
import X.C864750XpO;
import X.C868440XvL;
import X.C869760XxT;
import X.C869770XxU;
import X.C869900Xxh;
import X.InterfaceC861170Xjc;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC887490Yky;
import X.InterfaceC887930Ylg;
import X.InterfaceC888890YnE;
import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.GsonKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.SearchLifeVideoRootModule;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.TimeSource;

/* loaded from: classes15.dex */
public final class SearchLifeVideoVH extends AbstractC869170XwW implements InterfaceC887450Yku, InterfaceC887490Yky, InterfaceC888890YnE, IPatchSupportedViewHolder {
    public final Lazy c;
    public final QUIManager d;
    public final SearchLifeVideoRootModule e;

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLLLLLLZIL(BaseFlowFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ Boolean hasLynxLoaded() {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPatchDataMerged(int i, DynamicPatch dynamicPatch, Map map) {
        IPatchSupportedViewHolder.CC.$default$onPatchDataMerged(this, i, dynamicPatch, map);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPositionChanged(int i, DynamicPatch dynamicPatch) {
        IPatchSupportedViewHolder.CC.$default$onPositionChanged(this, i, dynamicPatch);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onSSRPatchUpdate(Map map) {
        IPatchSupportedViewHolder.CC.$default$onSSRPatchUpdate(this, map);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void resumePlayAfterPatch() {
        IPatchSupportedViewHolder.CC.$default$resumePlayAfterPatch(this);
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.C0YVT
    public final InterfaceC887930Ylg LLIIIZ() {
        return this.a.r;
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.c.getValue();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.otl));
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        QLiveData<InterfaceC861170Xjc> qLiveData;
        C868440XvL c868440XvL = (C868440XvL) C09CR.LIZ(this.d, C868440XvL.class);
        if (c868440XvL != null && (qLiveData = c868440XvL.b) != null) {
            qLiveData.setValue(null);
        }
    }

    public final void h2(C869760XxT c869760XxT, LinearLayout linearLayout) {
        if (linearLayout != null) {
            ImageView imageViewLIZ = C869770XxU.LIZ(new LinearLayout.LayoutParams(-2, -2), false);
            linearLayout.addView(imageViewLIZ);
            C869760XxT.LJFF(c869760XxT, imageViewLIZ, null, 6);
            c869760XxT.LJIIIZ(new WeakReference<>(linearLayout), new WeakReference<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.kor)), new WeakReference<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.tv_user_name)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLifeVideoVH(FollowFeedLayout itemView, SearchCardParams params) {
        super(itemView, params);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 9));
        QUIManager qUIManager = new QUIManager();
        this.d = qUIManager;
        SearchLifeVideoRootModule searchLifeVideoRootModule = new SearchLifeVideoRootModule(itemView, params);
        this.e = searchLifeVideoRootModule;
        qUIManager.setBindListener(new QIManagerBindListener() { // from class: X.0XwK
            @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
            public final void onBindInnerFinish() {
            }
        });
        long jM3480markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m3480markNowz9LOYto();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(searchLifeVideoRootModule, context, params.a.fragment(), true);
        long jM3485elapsedNowUwyO8pc = TimeSource.Monotonic.ValueTimeMark.m3485elapsedNowUwyO8pc(jM3480markNowz9LOYto);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init time cost : ");
        sb.append(Duration.m3359getInWholeMillisecondsimpl(jM3485elapsedNowUwyO8pc));
        StringBuilderCache.release(sb);
        if (C862230XlK.LIZ()) {
            int i = C864720XpL.LJIJJ;
            C864750XpO.LIZ(itemView);
            params.f8615J = new C864720XpL(itemView);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLILL(int i, BaseFlowFeed data, Map<Object, Set<String>> dirtyFields) {
        QLiveData<Pair<Map<Object, Set<String>>, Aweme>> qLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        System.currentTimeMillis();
        if (GsonKt.INSTANCE.isFieldDirty(dirtyFields, data.getAweme(), AFLambdaS356S0000000_4.get$arr$(180))) {
            this.d.bind(this.e.getClass(), this.a);
            return;
        }
        Set<String> set = dirtyFields.get(data.getAweme());
        Aweme aweme = data.getAweme();
        if (set != null && aweme != null) {
            QUIManager uimanager = this.d;
            Intrinsics.checkNotNullParameter(uimanager, "uimanager");
            C861150Xja c861150Xja = (C861150Xja) C09CR.LIZ(uimanager, C861150Xja.class);
            if (c861150Xja != null && (qLiveData = c861150Xja.a) != null) {
                qLiveData.postValue(new Pair<>(dirtyFields, aweme));
            }
        }
    }
}
