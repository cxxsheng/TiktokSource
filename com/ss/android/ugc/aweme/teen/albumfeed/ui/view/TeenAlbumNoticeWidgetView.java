package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.AbstractC1309630k4k;
import X.C09BC;
import X.C1304650jwi;
import X.C1305920jyl;
import X.C1318760kJT;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenAlbumNoticeWidgetView extends AbstractC1309630k4k implements Observer<C09BC> {
    public final Lazy j;
    public final int k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12898m;
    public View n;
    public DmtTextView o;

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenAlbumNoticeWidgetView(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 687));
        this.k = 5000;
        this.l = PageSessionHandleDelay.DEFAULT;
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        if (view instanceof FrameLayout) {
            this.n = view;
            this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2x);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2y);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("on_page_unselected", this, false);
        c1318760kJT.al1("on_page_selected", this, false);
        c1318760kJT.al1("on_resume_from_recorded", this, false);
        c1318760kJT.al1("on_play_progress_change", this, false);
    }

    public final void LJIILIIL(final Function0<Unit> function0) {
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null && dmtTextView.getVisibility() == 8) {
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            final DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 == null) {
                return;
            }
            dmtTextView2.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0k3O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    dmtTextView2.setVisibility(8);
                    View view = this.n;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            }).start();
        }
    }

    public final void LJIILJJIL(final String str) {
        final DmtTextView dmtTextView;
        DmtTextView dmtTextView2 = this.o;
        if ((dmtTextView2 != null && dmtTextView2.getVisibility() == 0) || (dmtTextView = this.o) == null) {
            return;
        }
        dmtTextView.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: X.0k3N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                dmtTextView.setText(str);
                dmtTextView.setVisibility(0);
                View view = this.n;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        }).start();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Video video;
        TeenAlbumInfo teenAlbumInfo;
        boolean zIsEpisodePanelShowing;
        boolean zIsFlashMobPanelShowing;
        IAlbumPanelBehavior iAlbumPanelBehavior;
        IAlbumPanelBehavior iAlbumPanelBehavior2;
        MutableLiveData<List<Aweme>> mutableLiveData;
        List<Aweme> value;
        Aweme aweme;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            switch (str.hashCode()) {
                case -1121670825:
                    if (!str.equals("on_play_progress_change")) {
                        return;
                    }
                    Object obj2 = c09bc.LIZIZ;
                    TeenAlbumInfo teenAlbumInfo2 = null;
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    Long l = (Long) obj2;
                    if (l == null) {
                        return;
                    }
                    long jLongValue = l.longValue();
                    Aweme aweme2 = this.d;
                    if (aweme2 == null || (video = aweme2.getVideo()) == null) {
                        return;
                    }
                    int duration = video.getDuration();
                    if (jLongValue == 0) {
                        this.f12898m = false;
                    }
                    if (duration - jLongValue > this.k) {
                        return;
                    }
                    Aweme aweme3 = this.d;
                    if (aweme3 != null) {
                        teenAlbumInfo = aweme3.teenAlbumInfo;
                    } else {
                        teenAlbumInfo = null;
                    }
                    final int iLIZ = C1305920jyl.LIZ(teenAlbumInfo);
                    C1304650jwi c1304650jwi = (C1304650jwi) this.j.getValue();
                    if (c1304650jwi != null && (mutableLiveData = c1304650jwi.a) != null && (value = mutableLiveData.getValue()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) value)) != null) {
                        teenAlbumInfo2 = aweme.teenAlbumInfo;
                    }
                    final int iLIZ2 = C1305920jyl.LIZ(teenAlbumInfo2);
                    ActivityResultCaller activityResultCaller = this.e;
                    if ((activityResultCaller instanceof IAlbumPanelBehavior) && (iAlbumPanelBehavior2 = (IAlbumPanelBehavior) activityResultCaller) != null) {
                        zIsEpisodePanelShowing = iAlbumPanelBehavior2.isEpisodePanelShowing();
                    } else {
                        zIsEpisodePanelShowing = false;
                    }
                    ActivityResultCaller activityResultCaller2 = this.e;
                    if ((activityResultCaller2 instanceof IAlbumPanelBehavior) && (iAlbumPanelBehavior = (IAlbumPanelBehavior) activityResultCaller2) != null) {
                        zIsFlashMobPanelShowing = iAlbumPanelBehavior.isFlashMobPanelShowing();
                    } else {
                        zIsFlashMobPanelShowing = false;
                    }
                    if (zIsEpisodePanelShowing || zIsFlashMobPanelShowing || this.f12898m) {
                        return;
                    }
                    this.f12898m = true;
                    LJIILIIL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumNoticeWidgetView$onPlayProgressChange$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            if (iLIZ == iLIZ2) {
                                TeenAlbumNoticeWidgetView teenAlbumNoticeWidgetView = this;
                                String string = teenAlbumNoticeWidgetView.b.getString(R.string.__res_0x7f118859);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                teenAlbumNoticeWidgetView.LJIILJJIL(string);
                            } else {
                                TeenAlbumNoticeWidgetView teenAlbumNoticeWidgetView2 = this;
                                String string2 = teenAlbumNoticeWidgetView2.b.getString(R.string.__res_0x7f1188c2);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                teenAlbumNoticeWidgetView2.LJIILJJIL(string2);
                            }
                            final TeenAlbumNoticeWidgetView teenAlbumNoticeWidgetView3 = this;
                            View view = teenAlbumNoticeWidgetView3.n;
                            if (view != null) {
                                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0k3P
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        teenAlbumNoticeWidgetView3.LJIILIIL(null);
                                    }
                                }, teenAlbumNoticeWidgetView3.l);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                case 350216171:
                    if (!str.equals("on_page_selected")) {
                        return;
                    }
                    break;
                case 1219151731:
                    if (!str.equals("on_resume_from_recorded")) {
                        return;
                    }
                    String string = this.b.getString(R.string.__res_0x7f1188a9);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    LJIILJJIL(string);
                    View view = this.n;
                    if (view == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0k3Q
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIILIIL(null);
                        }
                    }, this.l);
                    return;
                case 1628582276:
                    if (!str.equals("on_page_unselected")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            View view2 = this.n;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            DmtTextView dmtTextView = this.o;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 != null) {
                dmtTextView2.setAlpha(0.0f);
            }
            this.f12898m = false;
        }
    }
}
