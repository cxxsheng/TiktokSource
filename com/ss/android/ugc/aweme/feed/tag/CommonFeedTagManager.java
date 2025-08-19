package com.ss.android.ugc.aweme.feed.tag;

import X.C03UT;
import X.C1025120cfr;
import X.C1050920dLT;
import X.C14F3;
import X.C14FQ;
import X.C14FR;
import X.C14FT;
import X.C14FU;
import X.C2253651D2q;
import X.C812502zg;
import X.C840503Aa;
import X.InterfaceC687070QqU;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.tag.component.CommonTagComponentFactory;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.ALambdaS616S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CommonFeedTagManager implements C14FQ {
    public final C14FU LIZ;
    public final Lazy LIZIZ;

    @Override // X.C14FQ
    public final VideoItemParams LIZIZ() {
        return ((FeedKtAsyncPresenter) this.LIZ).k;
    }

    @Override // X.C14FQ
    public final C14FT LIZ() {
        return (C14FT) this.LIZIZ.getValue();
    }

    @Override // X.C14FQ
    public final TagLayout LIZJ() {
        return ((C2253651D2q) this.LIZ).LJJJJZ();
    }

    public final Context LJ() {
        return ((QAsyncPresenter) this.LIZ).a.context();
    }

    public final void LJI() {
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.14FS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TagLayout tagLayoutLJJJJZ = ((C2253651D2q) this.a.LIZ).LJJJJZ();
                if (tagLayoutLJJJJZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tagLayoutLJJJJZ);
                }
            }
        });
    }

    public final void LJII() {
        ((C2253651D2q) this.LIZ).setModuleVisibility(8);
    }

    public final void LJIIJJI() {
        Aweme aweme;
        String eventType;
        VideoItemParams videoItemParams = ((FeedKtAsyncPresenter) this.LIZ).k;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            numValueOf = Integer.valueOf(videoItemParams3.getPageType());
        }
        C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
        if (c14f3LIZIZ != null) {
            c14f3LIZIZ.LIZ(new ALambdaS977S0100000_40(this, 18));
        }
    }

    public final void LJIIL() {
        Aweme aweme;
        String eventType;
        VideoItemParams videoItemParams = ((FeedKtAsyncPresenter) this.LIZ).k;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            numValueOf = Integer.valueOf(videoItemParams3.getPageType());
        }
        C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
        if (c14f3LIZIZ != null) {
            c14f3LIZIZ.LIZ(new ALambdaS977S0100000_40(this, 19));
        }
    }

    public final void LIZLLL() {
        Aweme aweme;
        String eventType;
        LJI();
        VideoItemParams videoItemParams = ((FeedKtAsyncPresenter) this.LIZ).k;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            numValueOf = Integer.valueOf(videoItemParams3.getPageType());
        }
        C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
        if (c14f3LIZIZ != null) {
            c14f3LIZIZ.LIZ(new ALambdaS977S0100000_40(this, 15));
        }
    }

    public final long LJFF() {
        Aweme aweme;
        String eventType;
        VideoItemParams videoItemParams = ((FeedKtAsyncPresenter) this.LIZ).k;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            numValueOf = Integer.valueOf(videoItemParams3.getPageType());
        }
        C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
        if (c14f3LIZIZ != null) {
            return ((Number) c14f3LIZIZ.LIZ(AFLambdaS454S0000000_40.get$arr$(5))).longValue();
        }
        return Long.MAX_VALUE;
    }

    public CommonFeedTagManager(C14FU delegateContext) {
        Intrinsics.checkNotNullParameter(delegateContext, "delegateContext");
        this.LIZ = delegateContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 146));
    }

    public final boolean LJIILJJIL(final TemplateTagView templateTagView) {
        final TagLayout tagLayoutLJJJJZ = ((C2253651D2q) this.LIZ).LJJJJZ();
        if (tagLayoutLJJJJZ != null) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0tW2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    tagLayoutLJJJJZ.addView(templateTagView);
                    tagLayoutLJJJJZ.getLayoutParams().height = -2;
                    tagLayoutLJJJJZ.getLayoutParams().width = -2;
                    tagLayoutLJJJJZ.setVisibility(0);
                }
            });
            return true;
        }
        return false;
    }

    public final void LJIILIIL(final String str) {
        Aweme aweme;
        String eventType;
        VideoItemParams videoItemParams = ((FeedKtAsyncPresenter) this.LIZ).k;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            numValueOf = Integer.valueOf(videoItemParams3.getPageType());
        }
        C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
        if (c14f3LIZIZ != null) {
            c14f3LIZIZ.LIZ(new Function2<C14FR, LabelCandidate, Unit>() { // from class: com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager$onShowRecommendGuideTag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C14FR c14fr, LabelCandidate labelCandidate) {
                    C14FR invoke = c14fr;
                    LabelCandidate it = labelCandidate;
                    Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                    Intrinsics.checkNotNullParameter(it, "it");
                    invoke.LJIIIIZZ(this.this$0, str);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LJIIIIZZ(VideoItemParams videoItemParams) {
        Aweme aweme;
        String eventType;
        Integer numValueOf;
        C1025120cfr c1025120cfr;
        EventBusWrapper.register(this);
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        C03UT c03ut = null;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams4 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams4 != null) {
            numValueOf = Integer.valueOf(videoItemParams4.getPageType());
        } else {
            numValueOf = null;
        }
        List<String> list = C812502zg.b;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        C812502zg c812502zgLIZ = C840503Aa.LIZ(c1025120cfr);
        if (c812502zgLIZ != null) {
            C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
            if (c14f3LIZIZ != null) {
                c03ut = (C03UT) c14f3LIZIZ.LIZ(new ALambdaS977S0100000_40(aweme, 16));
            }
            c812502zgLIZ.a = c03ut;
        }
    }

    public final void LJIIJ(C1050920dLT blockChangedModel) {
        Aweme aweme;
        String eventType;
        Intrinsics.checkNotNullParameter(blockChangedModel, "blockChangedModel");
        VideoItemParams videoItemParams = ((FeedKtAsyncPresenter) this.LIZ).k;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
        if (videoItemParams3 != null) {
            numValueOf = Integer.valueOf(videoItemParams3.getPageType());
        }
        C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
        if (c14f3LIZIZ != null) {
            c14f3LIZIZ.LIZ(new ALambdaS616S0200000_40(this, blockChangedModel, 1));
        }
    }

    public final void LJIIIZ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        Object objCreateFailure;
        Aweme aweme;
        String eventType;
        Integer numValueOf;
        EventBusWrapper.unregister(this);
        TagLayout tagLayoutLJJJJZ = ((C2253651D2q) this.LIZ).LJJJJZ();
        if (tagLayoutLJJJJZ != null) {
            if (tagLayoutLJJJJZ.getChildCount() < 1) {
                return;
            }
            try {
                objCreateFailure = ViewGroupKt.get(tagLayoutLJJJJZ, 0);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.tag.com227", "oasunbi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            KeyEvent.Callback callback = (View) objCreateFailure;
            if (callback instanceof InterfaceC687070QqU) {
                ((InterfaceC687070QqU) callback).release(null);
            }
            VideoItemParams videoItemParams2 = ((FeedKtAsyncPresenter) this.LIZ).k;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            VideoItemParams videoItemParams3 = ((FeedKtAsyncPresenter) this.LIZ).k;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams4 = ((FeedKtAsyncPresenter) this.LIZ).k;
            if (videoItemParams4 != null) {
                numValueOf = Integer.valueOf(videoItemParams4.getPageType());
            } else {
                numValueOf = null;
            }
            C14F3 c14f3LIZIZ = CommonTagComponentFactory.LIZIZ(aweme, numValueOf, eventType);
            if (c14f3LIZIZ != null) {
                c14f3LIZIZ.LIZ(new ALambdaS977S0100000_40(this, 17));
            }
        }
        List<String> list = C812502zg.b;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        C812502zg c812502zgLIZ = C840503Aa.LIZ(c1025120cfr);
        if (c812502zgLIZ != null) {
            c812502zgLIZ.a = null;
        }
    }
}
