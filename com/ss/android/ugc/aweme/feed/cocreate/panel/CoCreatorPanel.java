package com.ss.android.ugc.aweme.feed.cocreate.panel;

import X.C1994307ko;
import X.C21618719cM;
import X.C21619219cR;
import X.C21619919cY;
import X.C2219761BnX;
import X.C561680Ltj;
import X.C562730LvQ;
import X.C793020Uwz;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.ss.android.ugc.aweme.feed.ChapterCoCreatorCompatPadExp;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateVM;
import com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel;
import com.ss.android.ugc.aweme.feed.cocreate.experiment.JXCocreateTagStyle;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS1028S0100000_44;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes40.dex */
public final class CoCreatorPanel {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final Aweme LIZ;
    public List<C21618719cM> LIZIZ;
    public final LayoutInflater LIZJ;
    public final CoCreateVM LIZLLL;
    public final GetCoCreatorViewModel LJ;
    public BasicPanelDefaultHeader LJFF;
    public final Lazy LJI;
    public DuxAlertDialog LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C21619919cY LJIIJ;
    public Job LJIIJJI;
    public final C793020Uwz LJIIL;
    public final C561680Ltj LJIILIIL;

    static {
        new Companion();
    }

    public static final class Companion {
        public static boolean LIZIZ(VideoItemParams videoItemParams, String str, String str2) {
            FragmentActivity fragmentActivity;
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Activity activityP = videoItemParams.mFeedContext.getActivityP();
            if (activityP instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityP;
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity == null) {
                return false;
            }
            CoCreateActionPresenter coCreateActionPresenter = new CoCreateActionPresenter(videoItemParams, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "co_publish_panel")));
            coCreateActionPresenter.LJII = str;
            coCreateActionPresenter.LJIIIIZZ = str2;
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            if (LIZ(fragmentActivity, aweme, coCreateActionPresenter, true, false) == null) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x016c  */
        /* JADX WARN: Type inference failed for: r2v26, types: [T, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment, androidx.lifecycle.LifecycleOwner, com.bytedance.dux.panel.DuxBasicPanel, com.bytedance.dux.panel.DuxBasicPanelFragment] */
        /* JADX WARN: Type inference failed for: r3v11, types: [T, kotlin.Unit] */
        /* JADX WARN: Type inference failed for: r3v4, types: [X.19cR] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.bytedance.dux.panel.DuxBasicPanel LIZ(final androidx.fragment.app.FragmentActivity r45, final com.ss.android.ugc.aweme.feed.model.Aweme r46, final com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter r47, boolean r48, boolean r49) {
            /*
                Method dump skipped, instructions count: 1424
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel.Companion.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter, boolean, boolean):com.bytedance.dux.panel.DuxBasicPanel");
        }

        public static DuxBasicPanel LIZJ(FragmentActivity fragmentActivity, Aweme aweme, String str, String fromPage, boolean z, Map eventParams, int i) {
            boolean z2;
            if ((i & 8) != 0) {
                fromPage = "";
            }
            if ((i & 64) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i & 128) != 0) {
                z = false;
            }
            if ((i & 256) != 0) {
                eventParams = MapsKt__MapsKt.emptyMap();
            }
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            C1994307ko.b.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity);
            String eventType = feedParamLIZ.getEventType();
            if (eventType == null || eventType.length() == 0) {
                feedParamLIZ.setEventType(str);
            }
            HashMap map = new HashMap();
            map.put("enter_method", "co_publish_panel");
            map.put("from_page", fromPage);
            map.putAll(eventParams);
            CoCreateActionPresenter coCreateActionPresenter = new CoCreateActionPresenter(fragmentActivity, aweme, map, feedParamLIZ, null);
            coCreateActionPresenter.LJII = null;
            coCreateActionPresenter.LJIIIIZZ = null;
            return LIZ(fragmentActivity, aweme, coCreateActionPresenter, z2, z);
        }
    }

    public CoCreatorPanel(final FragmentActivity context, final C21619219cR itemFactory, Aweme aweme, List initData, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemFactory, "itemFactory");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.LIZ = aweme;
        this.LIZIZ = initData;
        this.LIZJ = LayoutInflater.from(context);
        this.LIZLLL = (CoCreateVM) ViewModelProviders.of(context).get(CoCreateVM.class);
        this.LJ = (GetCoCreatorViewModel) ViewModelProviders.of(context).get(GetCoCreatorViewModel.class);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 230));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 297));
        C21619919cY c21619919cY = new C21619919cY(initData, itemFactory, this, z);
        this.LJIIJ = c21619919cY;
        this.LJIIL = new C793020Uwz();
        final C561680Ltj c561680Ltj = new C561680Ltj(context);
        c561680Ltj.setAdapter(c21619919cY);
        c561680Ltj.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel$contentView$1$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CoCreatorPanel coCreatorPanel = this.a;
                coCreatorPanel.LIZLLL.a.removeObserver((Observer) coCreatorPanel.LJIIIZ.getValue());
                Job job = this.a.LJIIJJI;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                C793020Uwz c793020Uwz = this.a.LJIIL;
                c793020Uwz.getClass();
                EventBusWrapper.unregister(c793020Uwz);
                c793020Uwz.LIZ = null;
                c793020Uwz.LIZIZ = null;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CoCreatorPanel coCreatorPanel = this.a;
                coCreatorPanel.LIZLLL.a.observe(context, (Observer) coCreatorPanel.LJIIIZ.getValue());
                CoCreatorPanel coCreatorPanel2 = this.a;
                coCreatorPanel2.LJIIJJI = FlowKt.launchIn(FlowKt.onEach(coCreatorPanel2.LJ.j, new CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1(c561680Ltj, coCreatorPanel2, itemFactory, null)), ViewModelKt.getViewModelScope(this.a.LJ));
                CoCreatorPanel coCreatorPanel3 = this.a;
                C793020Uwz c793020Uwz = coCreatorPanel3.LJIIL;
                ALambdaS1028S0100000_44 aLambdaS1028S0100000_44 = new ALambdaS1028S0100000_44(coCreatorPanel3, 1);
                c793020Uwz.getClass();
                c793020Uwz.LIZ = aLambdaS1028S0100000_44;
            }
        });
        if (((Number) JXCocreateTagStyle.LIZ.getValue()).intValue() > 0) {
            c561680Ltj.a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.19cW
                /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i);
                    CoCreatorPanel coCreatorPanel = this.a;
                    if (!coCreatorPanel.LJIIIIZZ) {
                        List<C21618719cM> list = coCreatorPanel.LIZIZ;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext() && ((C21618719cM) it.next()).LIZ != 4) {
                            }
                        }
                        CoCreatorPanel coCreatorPanel2 = this.a;
                        coCreatorPanel2.LJIIIIZZ = true;
                        if (coCreatorPanel2.LIZ != null) {
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = Unit.INSTANCE;
                            }
                            callScope.getCallResult();
                        }
                        C561680Ltj c561680Ltj2 = c561680Ltj;
                        c561680Ltj2.getClass();
                        c561680Ltj2.a.removeOnScrollListener(this);
                    }
                }
            });
        }
        if (ChapterCoCreatorCompatPadExp.LIZ() && C2219761BnX.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c561680Ltj.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.19ca
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Iterator<C21618719cM> it = this.a.LIZIZ.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (it.next().LIZ == 4) {
                            if (i >= 0) {
                                Map<String, Object> map = this.a.LIZIZ.get(i).LJFF;
                                if (map != null) {
                                    map.put("panel_width", Integer.valueOf(c561680Ltj.getWidth()));
                                }
                                this.a.LJIIJ.notifyItemChanged(i);
                                return;
                            }
                            return;
                        }
                        i++;
                    }
                }
            });
        }
        this.LJIILIIL = c561680Ltj;
    }
}
