package com.ss.android.ugc.aweme.story.fusion.quick.posttime;

import X.C21620319cc;
import X.C21629519e6;
import X.C816560Vtr;
import X.C816620Vtx;
import X.C816660Vu1;
import X.C816670Vu2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.experiment.StoryMomentPostTimeShowConditionOptSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule;
import com.ss.android.ugc.aweme.feed.settings.UseDetailTimePagesSetting;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class StoryMomentPostTimeModule extends FeedPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "post_root";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentPostTimeModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 1;
    }

    public StoryMomentPostTimeModule() {
        super(R.id._4hy_res_0x7f0ac5e9);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C816670Vu2() { // from class: X.0Vtv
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

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        boolean zLJIJI;
        boolean z = qModel instanceof VideoItemParams;
        Aweme aweme = null;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        UseDetailTimePagesSetting useDetailTimePagesSetting = UseDetailTimePagesSetting.LIZ;
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        useDetailTimePagesSetting.getClass();
        if (UseDetailTimePagesSetting.LIZ(eventType) || Intrinsics.areEqual("homepage_pad_kids", videoItemParams.getEventType())) {
            return 8;
        }
        if (z) {
            videoItemParams2 = (VideoItemParams) qModel;
        } else {
            videoItemParams2 = null;
        }
        if (((Boolean) StoryMomentPostTimeShowConditionOptSettings.LIZ.getValue()).booleanValue()) {
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            }
            zLJIJI = C21629519e6.LJJJZ(aweme);
        } else {
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            }
            zLJIJI = C21629519e6.LJIJI(aweme);
        }
        if (!zLJIJI) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        final int i;
        C816560Vtr c816560VtrLJIIIIZZ;
        final C816620Vtx c816620Vtx;
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d090a);
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C816660Vu1 c816660Vu1LJIILLIIL = c21620319cc.LIZJ().LJIILLIIL();
        if (c816660Vu1LJIILLIIL != null) {
            i = c816660Vu1LJIILLIIL.LIZ;
        } else {
            i = 0;
        }
        if (i > 0) {
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zg_res_0x7f0abc0f);
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.07xa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    textView.setTextSize(1, i);
                }
            });
        } else if (FeedMainModuleLargeFontAdaption.LIZ() && (c816560VtrLJIIIIZZ = c21620319cc.dataService().LJIIIIZZ()) != null && (c816620Vtx = c816560VtrLJIIIIZZ.LIZIZ) != null) {
            final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zg_res_0x7f0abc0f);
            TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.0Vtu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    textView2.setTextSize(1, c816620Vtx.LIZ);
                    TextView textView3 = textView2;
                    Intrinsics.checkNotNull(textView3);
                    LayoutParamsExtKt.LIZIZ(textView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c816620Vtx.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(view, "apply(...)");
        return view;
    }
}
