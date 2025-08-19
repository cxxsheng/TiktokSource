package com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment;

import X.AbstractC1305930jym;
import X.AbstractC1306010jyu;
import X.C1298460jmj;
import X.C1304650jwi;
import X.C1305840jyd;
import X.C1306120jz5;
import X.C1316004yh;
import X.C874400YBv;
import X.C903803Yj;
import X.InterfaceC1306260jzJ;
import X.InterfaceC1403770mWa;
import X.InterfaceC1658006Ul;
import X.InterfaceC305140Bqv;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.ADListenerS712S0100000_28;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.model.DetailHotSpotModel;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.detailfeed.hotspot.feed.TeenHotSpotTextSwitcher;
import com.ss.android.ugc.aweme.teen.detailfeed.hotspot.list.TeenHotSpotListDialog;
import com.ss.android.ugc.aweme.teen.detailfeed.model.HotSpotDetailParams;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenHotSpotVideoNumIndicatorView;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenHotSpotDetailFeedFragment extends AbstractC1306010jyu implements InterfaceC305140Bqv {
    public static final /* synthetic */ int H = 0;
    public LoadMoreFrameLayout A;
    public DmtStatusView B;
    public TeenHotSpot F;
    public String u;
    public boolean v;
    public boolean w;
    public HotSpotDetailParams x;
    public String y;
    public FeedSwipeRefreshLayout z;
    public Map<Integer, View> o = new LinkedHashMap();
    public final Lazy p = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 778));
    public final Lazy q = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 779));
    public final Lazy r = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 780));
    public final Lazy s = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 781));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12953t = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 777));
    public String C = "";
    public final TeenHotSpotDetailFeedPanel D = new TeenHotSpotDetailFeedPanel();
    public boolean E = true;
    public long G = SystemClock.elapsedRealtime();

    @Override // X.AbstractC1306010jyu
    public final String FV() {
        return "hot_spot";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/detailfeed/ui/fragment/TeenHotSpotDetailFeedFragment";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenHotSpotDetailFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC1306010jyu
    public final TeenBaseFeedPanel HV() {
        return this.D;
    }

    @Override // X.InterfaceC1306040jyx
    public final C1304650jwi getFeedVM() {
        return TV();
    }

    @Override // X.InterfaceC1306040jyx
    public final C1305840jyd Dp() {
        return (C1305840jyd) this.s.getValue();
    }

    public final C1306120jz5 RV() {
        return (C1306120jz5) this.p.getValue();
    }

    public final C1304650jwi TV() {
        return (C1304650jwi) this.q.getValue();
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.o).clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(0, this.D);
        return sparseArrayRegisterComponents;
    }

    @Override // X.InterfaceC305140Bqv
    public final List<TeenHotSpot> PK() {
        List<TeenHotSpot> value = RV().a.getValue();
        if (value == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return value;
    }

    public final int SV() {
        return (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 80.0f));
    }

    @Override // X.InterfaceC305140Bqv
    public final TeenHotSpot v2() {
        TeenHotSpot value = RV().b.getValue();
        if (value == null) {
            HotSpotDetailParams hotSpotDetailParams = this.x;
            if (hotSpotDetailParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailParams");
                hotSpotDetailParams = null;
            }
            TeenHotSpot hotSpot = hotSpotDetailParams.getHotSpot();
            Intrinsics.checkNotNull(hotSpot);
            return hotSpot;
        }
        return value;
    }

    public final void VV() {
        if (((LottieAnimationView) _$_findCachedViewById(R.id.ku_)).isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R.id.ku_)).cancelAnimation();
        }
        _$_findCachedViewById(R.id.ku__res_0x7f0a49bf).setVisibility(8);
    }

    public final void WV() {
        VerticalViewPager verticalViewPagerLLIIZ = this.D.LLIIZ();
        if (((LottieAnimationView) _$_findCachedViewById(R.id.irs)).isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R.id.irs)).cancelAnimation();
        }
        verticalViewPagerLLIIZ.scrollTo(0, 0);
        _$_findCachedViewById(R.id.irr).setVisibility(8);
    }

    public final void UV() {
        List<TeenHotSpot> value = RV().a.getValue();
        if (value != null && !value.isEmpty()) {
            final TeenHotSpot teenHotSpot = (TeenHotSpot) CollectionsKt___CollectionsKt.first((List) value);
            DmtStatusView dmtStatusView = this.B;
            DmtStatusView dmtStatusView2 = null;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.showError2();
            _$_findCachedViewById(R.id.yvh).setVisibility(8);
            _$_findCachedViewById(R.id.yu2).setVisibility(8);
            DmtStatusView dmtStatusView3 = this.B;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView2 = dmtStatusView3;
            }
            TimonTransmit.android_view_View_postDelayed(dmtStatusView2, new Runnable() { // from class: X.0jz6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.RV().d.setValue(teenHotSpot);
                }
            }, PageSessionHandleDelay.DEFAULT);
            return;
        }
        RV().g.setValue(-1);
    }

    @Override // X.InterfaceC305140Bqv
    public final void onDialogShow() {
        _$_findCachedViewById(R.id.yvh).setVisibility(0);
        _$_findCachedViewById(R.id.yvh).setAlpha(1.0f);
        ((ImageView) _$_findCachedViewById(R.id.back_btn)).setVisibility(0);
        _$_findCachedViewById(R.id.back_btn).setAlpha(1.0f);
        _$_findCachedViewById(R.id.yvh).animate().alpha(0.0f).setDuration(200L).start();
        _$_findCachedViewById(R.id.back_btn).animate().alpha(0.0f).setDuration(200L).start();
        TeenHotSpotTextSwitcher teenHotSpotTextSwitcher = (TeenHotSpotTextSwitcher) _$_findCachedViewById(R.id.yvf);
        ScheduledFuture<?> scheduledFuture = teenHotSpotTextSwitcher.b;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                scheduledFuture.cancel(true);
            }
            teenHotSpotTextSwitcher.b = null;
        }
    }

    public final List<Aweme> OV() {
        List<TeenHotSpot> value;
        HashMap<String, DetailHotSpotModel> value2;
        List<Aweme> awemeList;
        List<Aweme> awemeList2;
        List<Aweme> awemeList3;
        ArrayList arrayList = new ArrayList();
        TeenHotSpot value3 = RV().d.getValue();
        if (value3 == null || (value = RV().a.getValue()) == null || (value2 = RV().e.getValue()) == null || value.isEmpty()) {
            return arrayList;
        }
        if (value.size() == 1) {
            DetailHotSpotModel detailHotSpotModel = value2.get(((TeenHotSpot) CollectionsKt___CollectionsKt.first((List) value)).getHotId());
            if (detailHotSpotModel != null && (awemeList3 = detailHotSpotModel.getAwemeList()) != null) {
                arrayList.addAll(awemeList3);
            }
            return arrayList;
        }
        int size = value.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (Intrinsics.areEqual(value.get(i).getHotId(), value3.getHotId())) {
                if (i != -1) {
                    int size2 = value.size();
                    int i2 = i;
                    for (int i3 = i; i3 < size2; i3++) {
                        DetailHotSpotModel detailHotSpotModel2 = value2.get(value.get(i3).getHotId());
                        if (detailHotSpotModel2 == null || (awemeList2 = detailHotSpotModel2.getAwemeList()) == null || awemeList2.isEmpty()) {
                            break;
                        }
                        List<Aweme> awemeList4 = detailHotSpotModel2.getAwemeList();
                        if (awemeList4 != null) {
                            arrayList.addAll(awemeList4);
                        }
                        if (detailHotSpotModel2.getHasMore() == 1) {
                            break;
                        }
                        i2 = i3;
                    }
                    if (i2 == value.size() - 1 && i != 0) {
                        for (int i4 = 0; i4 < i; i4++) {
                            DetailHotSpotModel detailHotSpotModel3 = value2.get(value.get(i4).getHotId());
                            if (detailHotSpotModel3 == null || (awemeList = detailHotSpotModel3.getAwemeList()) == null || awemeList.isEmpty()) {
                                break;
                            }
                            List<Aweme> awemeList5 = detailHotSpotModel3.getAwemeList();
                            if (awemeList5 != null) {
                                arrayList.addAll(awemeList5);
                            }
                            if (detailHotSpotModel3.getHasMore() == 1) {
                                break;
                            }
                        }
                    }
                    return arrayList;
                }
            } else {
                i++;
            }
        }
        return arrayList;
    }

    public final void XV() {
        Resources resources;
        List<TeenHotSpot> value = RV().a.getValue();
        String string = null;
        if (value != null && value.size() >= 2) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                TeenHotSpotListDialog teenHotSpotListDialog = new TeenHotSpotListDialog(activity, this, this.E);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(teenHotSpotListDialog, new ADListenerS712S0100000_28(this, 23));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(teenHotSpotListDialog);
            }
            this.E = false;
            VV();
            TeenHotSpot teenHotSpot = this.F;
            if (teenHotSpot != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
                eventMapBuilderNewBuilder.appendParam("trending_topic_name", teenHotSpot.getTitle());
                eventMapBuilderNewBuilder.appendParam("trending_topic_id", teenHotSpot.getHotId());
                Aweme value2 = ((C1305840jyd) this.s.getValue()).d.getValue();
                if (value2 != null) {
                    string = value2.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("group_id", string);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_trending_topic_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment", "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment", "mobHotSpotClickInBottomView", "()V", "0");
                return;
            }
            return;
        }
        Context context = getContext();
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f11888f);
        }
        DmtToast.makeNeutralToast(context, string).show();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String aid;
        Object next;
        Integer numValueOf;
        super.onResume();
        HotSpotDetailParams hotSpotDetailParams = null;
        if (this.u != null && !this.v) {
            List<Aweme> value = TV().a.getValue();
            if (value != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Aweme) next).getAid(), this.u)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
            } else {
                next = null;
            }
            List<Aweme> value2 = TV().a.getValue();
            if (value2 != null) {
                numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) value2, next));
            } else {
                numValueOf = null;
            }
            TV().f3141m.setValue(numValueOf);
            this.v = true;
        }
        if (this.w) {
            XV();
            this.w = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HotSpotDetailParams hotSpotDetailParams2 = this.x;
        if (hotSpotDetailParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            hotSpotDetailParams2 = null;
        }
        linkedHashMap.put("enter_from", hotSpotDetailParams2.getExtraMob().getEnterFrom());
        HotSpotDetailParams hotSpotDetailParams3 = this.x;
        if (hotSpotDetailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
        } else {
            hotSpotDetailParams = hotSpotDetailParams3;
        }
        TeenHotSpot hotSpot = hotSpotDetailParams.getHotSpot();
        if (hotSpot != null) {
            String hotId = hotSpot.getHotId();
            String str = "";
            if (hotId == null) {
                hotId = "";
            }
            linkedHashMap.put("trending_topic_id", hotId);
            String title = hotSpot.getTitle();
            if (title == null) {
                title = "";
            }
            linkedHashMap.put("trending_topic_name", title);
            Aweme value3 = ((C1305840jyd) this.s.getValue()).d.getValue();
            if (value3 != null && (aid = value3.getAid()) != null) {
                str = aid;
            }
            linkedHashMap.put("group_id", str);
        }
        C1298460jmj.LIZ.onEvent("teen_trending_page_show", linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryLoadMore() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment.tryLoadMore():void");
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        this.G = SystemClock.elapsedRealtime();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.o.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.o.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void MV(TeenHotSpot teenHotSpot) {
        TextPaint paint = ((TextView) _$_findCachedViewById(R.id.yvb)).getPaint();
        float f = 20.0f;
        paint.setTextSize(UIUtils.dip2Px(getContext(), 20.0f));
        if (paint.measureText(teenHotSpot.getTitle()) > SV()) {
            f = 18.0f;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) _$_findCachedViewById(R.id.yvb);
        appCompatTextView.setTextSize(2, f);
        appCompatTextView.setText(teenHotSpot.getTitle());
        ((TextView) _$_findCachedViewById(R.id.yvb)).setMaxWidth(SV());
        TextView textView = (TextView) _$_findCachedViewById(R.id.ks3);
        String strLIZ = C874400YBv.LIZ(teenHotSpot.getWatchCount());
        if (strLIZ == null) {
            strLIZ = "0";
        }
        textView.setText(UiExtKt.LJI().getString(R.string.__res_0x7f118897, strLIZ));
    }

    public final void NV(List<TeenHotSpot> list) {
        String hotId;
        _$_findCachedViewById(R.id.yvf).setVisibility(0);
        ArrayList arrayList = new ArrayList();
        if (list.size() == 1) {
            arrayList.add(CollectionsKt___CollectionsKt.first((List) list));
            ((ImageView) _$_findCachedViewById(R.id.yu5)).setVisibility(8);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.yu5)).setVisibility(0);
            TeenHotSpot value = RV().b.getValue();
            if (value == null || (hotId = value.getHotId()) == null) {
                hotId = "";
            }
            for (TeenHotSpot teenHotSpot : list) {
                if (!Intrinsics.areEqual(teenHotSpot.getHotId(), hotId)) {
                    arrayList.add(teenHotSpot);
                }
            }
        }
        ((TeenHotSpotTextSwitcher) _$_findCachedViewById(R.id.yvf)).setHotSearchWords(arrayList);
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment
    public final void handlePagePause(boolean z) {
        super.handlePagePause(z);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.G;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(jElapsedRealtime));
        HotSpotDetailParams hotSpotDetailParams = this.x;
        String str = null;
        if (hotSpotDetailParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            hotSpotDetailParams = null;
        }
        linkedHashMap.put("previous_page", hotSpotDetailParams.getExtraMob().getEnterFrom());
        String str2 = this.y;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterGroupId");
        } else {
            str = str2;
        }
        linkedHashMap.put("from_group_id", str);
        C1298460jmj.LIZ.onEvent("teen_trending_duration", linkedHashMap);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEyeRemindEvent(TeenEyeRemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isShow()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(_$_findCachedViewById(R.id.yvh));
            arrayList.add(_$_findCachedViewById(R.id.back_btn));
            C903803Yj.LIZIZ(arrayList, null).start();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(_$_findCachedViewById(R.id.yvh));
        arrayList2.add(_$_findCachedViewById(R.id.back_btn));
        C903803Yj.LIZ(arrayList2).start();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Aweme> value = TV().a.getValue();
        if (value != null) {
            for (Aweme aweme : value) {
                if (Intrinsics.areEqual(aweme.getAuthorUid(), event.getUid()) && (author = aweme.getAuthor()) != null) {
                    author.setMinorBlockStatus(event.getBlock() ? 1 : 0);
                    author.setMinorSubscribeStatus(event.getSubscribe() ? 1 : 0);
                }
            }
        }
    }

    @Override // X.InterfaceC305140Bqv
    public final void oi(TeenHotSpot hotSpot) {
        String hotId;
        Aweme aweme;
        DetailHotSpotModel detailHotSpotModel;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(hotSpot, "hotSpot");
        String hotId2 = hotSpot.getHotId();
        TeenHotSpot value = RV().b.getValue();
        Aweme aweme2 = null;
        if (value != null) {
            hotId = value.getHotId();
        } else {
            hotId = null;
        }
        if (Intrinsics.areEqual(hotId2, hotId)) {
            return;
        }
        String hotId3 = hotSpot.getHotId();
        HashMap<String, Aweme> value2 = RV().f.getValue();
        if (value2 != null) {
            aweme = value2.get(hotId3);
        } else {
            aweme = null;
        }
        Integer numPV = PV(aweme, hotId3);
        if (numPV != null) {
            this.D.LLIIZ().setCurrentItem(numPV.intValue());
            return;
        }
        HashMap<String, DetailHotSpotModel> value3 = RV().e.getValue();
        if (value3 != null && (detailHotSpotModel = value3.get(hotId3)) != null && (awemeList = detailHotSpotModel.getAwemeList()) != null && !awemeList.isEmpty()) {
            aweme2 = (Aweme) CollectionsKt___CollectionsKt.first((List) awemeList);
        }
        Integer numPV2 = PV(aweme2, hotId3);
        if (numPV2 != null) {
            this.D.LLIIZ().setCurrentItem(numPV2.intValue());
        } else {
            RV().d.setValue(hotSpot);
        }
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        HotSpotDetailParams hotSpotDetailParams;
        String string;
        String string2;
        boolean z;
        String string3;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        HotSpotDetailParams hotSpotDetailParams2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("hot_spot_detail_params");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof HotSpotDetailParams) || (hotSpotDetailParams = (HotSpotDetailParams) serializable) == null) {
            hotSpotDetailParams = new HotSpotDetailParams(null, MobParamsKt.getEMPTY_MOB_PARAMS());
        }
        this.x = hotSpotDetailParams;
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString("from_group_id")) == null) {
            string = "";
        }
        this.y = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("aid");
        } else {
            string2 = null;
        }
        this.u = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z = arguments4.getBoolean("need_open_hotspot_panel");
        } else {
            z = false;
        }
        this.w = z;
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string3 = arguments5.getString("enter_method")) != null) {
            str = string3;
        }
        this.C = str;
        HashMap map = new HashMap();
        HotSpotDetailParams hotSpotDetailParams3 = this.x;
        if (hotSpotDetailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
        } else {
            hotSpotDetailParams2 = hotSpotDetailParams3;
        }
        map.putAll(hotSpotDetailParams2.getExtraMob().getExtraMob());
        if (this.C.length() != 0) {
            map.put("enter_method", this.C);
        }
        TeenHotSpotDetailFeedPanel teenHotSpotDetailFeedPanel = this.D;
        MobParams mobParams = new MobParams("trending_page", map, new HashMap());
        teenHotSpotDetailFeedPanel.getClass();
        teenHotSpotDetailFeedPanel.a = mobParams;
    }

    public final Integer PV(Aweme aweme, String hotId) {
        String hotId2;
        TeenHotSpot teenHotSpot;
        if (aweme != null) {
            if (hotId != null && hotId.length() != 0) {
                TeenHotSpotDetailFeedPanel teenHotSpotDetailFeedPanel = this.D;
                teenHotSpotDetailFeedPanel.getClass();
                Intrinsics.checkNotNullParameter(hotId, "hotId");
                PagerAdapter adapter = teenHotSpotDetailFeedPanel.LLIIZ().getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.detailfeed.hotspot.adapter.TeenHotSpotFeedAdapter");
                AbstractC1305930jym abstractC1305930jym = (AbstractC1305930jym) adapter;
                abstractC1305930jym.getClass();
                ArrayList arrayList = new ArrayList();
                int size = abstractC1305930jym.a.size();
                for (int i = 0; i < size; i++) {
                    if (Intrinsics.areEqual(aweme.getAid(), abstractC1305930jym.a.get(i).getAid())) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        Aweme item = abstractC1305930jym.getItem(iIntValue);
                        if (item != null && (teenHotSpot = item.teenHotSpot) != null) {
                            hotId2 = teenHotSpot.getHotId();
                        } else {
                            hotId2 = null;
                        }
                        if (Intrinsics.areEqual(hotId2, hotId)) {
                            return Integer.valueOf(iIntValue);
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.D.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.z = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.A = (LoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.B = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 4133));
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.back_btn).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = StatusBarUtil.getStatusBarHeight();
        HotSpotDetailParams hotSpotDetailParams = this.x;
        HotSpotDetailParams hotSpotDetailParams2 = null;
        if (hotSpotDetailParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            hotSpotDetailParams = null;
        }
        TeenHotSpot hotSpot = hotSpotDetailParams.getHotSpot();
        if (hotSpot != null) {
            MV(hotSpot);
        }
        DmtStatusView dmtStatusView = this.B;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        Context context = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS65S0100000_28(this, 82));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        Context context2 = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        builder2.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f0840be));
        builder2.title(R.string.__res_0x7f118892);
        builder2.desc(R.string.__res_0x7f118893);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild2, "build(...)");
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView2.setStatus(dmtDefaultStatusBuild2);
        View viewInflate = LayoutInflater.from(dmtStatusView.getContext()).inflate(R.layout.__res_0x7f0d364f, (ViewGroup) null);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        builderCreateDefaultBuilder.setEmptyView(dmtDefaultView2);
        builderCreateDefaultBuilder.LJFF(viewInflate);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        dmtStatusView.setUseScreenHeight((int) UIUtils.dip2Px(dmtStatusView.getContext(), 52.0f));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.z;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setCanTouch(false);
        LoadMoreFrameLayout loadMoreFrameLayout = this.A;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            loadMoreFrameLayout = null;
        }
        loadMoreFrameLayout.setLoadMoreListener(new InterfaceC1658006Ul() { // from class: X.0jz7
            @Override // X.InterfaceC1658006Ul
            public final void onLoadMore() {
                this.LIZ.tryLoadMore();
            }
        });
        vV(new ALambdaS912S0100000_28(this, 453));
        HotSpotDetailParams hotSpotDetailParams3 = this.x;
        if (hotSpotDetailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
            hotSpotDetailParams3 = null;
        }
        TeenHotSpot hotSpot2 = hotSpotDetailParams3.getHotSpot();
        if (hotSpot2 != null) {
            NV(CollectionsKt__CollectionsJVMKt.listOf(hotSpot2));
        }
        ((TeenHotSpotTextSwitcher) _$_findCachedViewById(R.id.yvf)).setLifecycle(getLifecycle());
        ((TeenHotSpotTextSwitcher) _$_findCachedViewById(R.id.yvf)).setSpotChangeListener(new InterfaceC1306260jzJ() { // from class: X.0jz4
            @Override // X.InterfaceC1306260jzJ
            public final void LIZ(TeenHotSpot currentHotSpot) {
                String hotId;
                Intrinsics.checkNotNullParameter(currentHotSpot, "currentHotSpot");
                String hotId2 = currentHotSpot.getHotId();
                TeenHotSpot teenHotSpot = this.LIZ.F;
                String aid = null;
                if (teenHotSpot != null) {
                    hotId = teenHotSpot.getHotId();
                } else {
                    hotId = null;
                }
                if (!Intrinsics.areEqual(hotId2, hotId)) {
                    TeenHotSpotDetailFeedFragment teenHotSpotDetailFeedFragment = this.LIZ;
                    teenHotSpotDetailFeedFragment.F = currentHotSpot;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
                    eventMapBuilderNewBuilder.appendParam("trending_topic_name", currentHotSpot.getTitle());
                    eventMapBuilderNewBuilder.appendParam("trending_topic_id", currentHotSpot.getHotId());
                    Aweme value = ((C1305840jyd) teenHotSpotDetailFeedFragment.s.getValue()).d.getValue();
                    if (value != null) {
                        aid = value.getAid();
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_trending_topic_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment", "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment", "mobHotSpotShowInBottomView", "()V", "0");
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yu2), new ACListenerS40S0100000_2(this, 4132));
        ((TeenHotSpotVideoNumIndicatorView) _$_findCachedViewById(R.id.kvj)).LIZIZ(0, 0);
        HotSpotDetailParams hotSpotDetailParams4 = this.x;
        if (hotSpotDetailParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailParams");
        } else {
            hotSpotDetailParams2 = hotSpotDetailParams4;
        }
        TeenHotSpot hotSpot3 = hotSpotDetailParams2.getHotSpot();
        if (hotSpot3 != null) {
            RV().d.setValue(hotSpot3);
            RV().b.setValue(hotSpot3);
            RV().c.setValue(hotSpot3);
        }
        if (this.u != null) {
            RV();
        }
        RV().a.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 449)));
        RV().e.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 155));
        RV().d.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 154));
        RV().b.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 450)));
        RV().c.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 452)));
        RV().g.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 451)));
        TV().i.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 446)));
        TV().e.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 447)));
        TV().l.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 153));
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.f12953t.getValue();
        if (teenFeedStatusVM != null && (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) != null) {
            cleanModeEvent.observe(getViewLifecycleOwner(), new C1316004yh(new ALambdaS912S0100000_28(this, 448)));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3646, viewGroup, false);
    }
}
