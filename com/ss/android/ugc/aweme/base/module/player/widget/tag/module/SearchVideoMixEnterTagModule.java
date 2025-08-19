package com.ss.android.ugc.aweme.base.module.player.widget.tag.module;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.ugc.aweme.DcmInfo;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoMixEnterTagModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoMixEnterTagModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.BOTTOM_BAR_SUB_MODULE;
    }

    public SearchVideoMixEnterTagModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.BOTTOM_BAR_MIX_ENTER.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new SearchBasePresenter() { // from class: X.0Xnq
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Z() {
                String dcm;
                String str;
                Aweme aweme;
                String aid;
                ItemMobParam itemMobParamLIZJ;
                Aweme aweme2;
                DcmInfo dcmInfo;
                Aweme aweme3;
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null && (aweme3 = searchCardParams.f8617m) != null && aweme3.isBrief) {
                    return;
                }
                final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("btm", "a1128.b9768.c58056.d427597");
                SearchCardParams searchCardParams2 = this.h;
                String str2 = "";
                if (searchCardParams2 == null || (aweme2 = searchCardParams2.f8617m) == null || (dcmInfo = aweme2.getDcmInfo()) == null || (dcm = dcmInfo.getDcm()) == null) {
                    dcm = "";
                }
                eventMapBuilderNewBuilder.appendParam("dcm", dcm);
                eventMapBuilderNewBuilder.appendParam("icon_type", "compilation");
                SearchCardParams searchCardParams3 = this.h;
                if (searchCardParams3 == null || (itemMobParamLIZJ = searchCardParams3.LIZJ()) == null || (str = itemMobParamLIZJ.LJIIL) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("search_id", str);
                SearchCardParams searchCardParams4 = this.h;
                if (searchCardParams4 != null && (aweme = searchCardParams4.f8617m) != null && (aid = aweme.getAid()) != null) {
                    str2 = aid;
                }
                eventMapBuilderNewBuilder.appendParam("search_result_id", str2);
                Task.call(new Callable() { // from class: X.01cE
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoMixEnterTagPresenter", "com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoMixEnterTagPresenter$mobMixEnterTagShow$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getBackgroundExecutor());
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Drawable drawable = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f082d1f);
                if (drawable != null) {
                    DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f0601b1));
                } else {
                    drawable = null;
                }
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nhf)).setImageDrawable(drawable);
                if (SearchBottomBarStyleAB.LIZLLL() || SearchBottomBarStyleAB.LJ()) {
                    model.T = "mix_enter";
                }
            }
        });
        return qGroupPresenterExt;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0028  */
    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIFFI(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            r7 = this;
            boolean r2 = r8 instanceof com.ss.android.ugc.aweme.base.SearchCardParams
            r1 = 0
            if (r2 == 0) goto L28
            r0 = r8
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = (com.ss.android.ugc.aweme.base.SearchCardParams) r0
            if (r0 == 0) goto Lc
            r0.T = r1
        Lc:
            if (r2 == 0) goto L28
            r0 = r8
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = (com.ss.android.ugc.aweme.base.SearchCardParams) r0
        L11:
            r6 = 8
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.f8617m
            if (r5 == 0) goto L7f
            if (r2 == 0) goto L1e
            r1 = r8
            com.ss.android.ugc.aweme.base.SearchCardParams r1 = (com.ss.android.ugc.aweme.base.SearchCardParams) r1
        L1e:
            r4 = 1
            if (r1 == 0) goto L2a
            boolean r0 = r1.LIZIZ()
            if (r0 != r4) goto L2a
            return r6
        L28:
            r0 = r1
            goto L11
        L2a:
            boolean r0 = X.C21629519e6.LJJJIL(r5)
            if (r0 == 0) goto L31
            return r6
        L31:
            boolean r0 = X.C21629519e6.LJJLIIIJLLLLLLLZ(r5)
            if (r0 == 0) goto L38
            return r6
        L38:
            boolean r3 = X.C1699130uCy.LJJII(r5, r4)
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r5.getMixInfo()
            if (r0 == 0) goto L66
            int r1 = r0.mixType
            r0 = 5
            if (r1 != r0) goto L66
        L47:
            java.lang.String r2 = "search_video_bottom_bar"
            if (r3 == 0) goto L68
            if (r4 != 0) goto L68
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SearchVideoMixEnterTagModule entryVisibility: Visible， desc: "
            r1.append(r0)
            java.lang.String r0 = r5.getDesc()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r2, r0)
            r6 = 0
            return r6
        L66:
            r4 = 0
            goto L47
        L68:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SearchVideoMixEnterTagModule entryVisibility: GONE， desc: "
            r1.append(r0)
            java.lang.String r0 = r5.getDesc()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r2, r0)
        L7f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.widget.tag.module.SearchVideoMixEnterTagModule.LJJIFFI(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f36);
    }
}
