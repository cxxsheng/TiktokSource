package com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work;

import X.AbstractC1304410jwK;
import X.C1298460jmj;
import X.C1304370jwG;
import X.C1304880jx5;
import X.C1305130jxU;
import X.C1305550jyA;
import X.C19281310Oq;
import X.C874390YBu;
import X.InterfaceC1403770mWa;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0101000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenAwemeDeleteSuccessEvent;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishSuccessEvent;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work.TeenMineWorkAwemeListViewModel;
import com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work.TeenMineWorkViewHolder;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenMineWorkAwemeListFragment extends TeenAwemeListFragment {
    public Map<Integer, View> v;
    public final AObjectS165S0100000_28 w;

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/awemelist/mine/work/TeenMineWorkAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenMineWorkAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void _$_clearFindViewByIdCache() {
        this.v.clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void initAdapter() {
        C874390YBu c874390YBu = new C874390YBu(this) { // from class: X.0k6Y
            public final LifecycleOwner D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                this.D = this;
            }

            @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                TeenMineWorkViewHolder teenMineWorkViewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if ((holder instanceof TeenMineWorkViewHolder) && (teenMineWorkViewHolder = (TeenMineWorkViewHolder) holder) != null) {
                    teenMineWorkViewHolder.i = false;
                }
            }

            @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                TeenMineWorkViewHolder teenMineWorkViewHolder;
                TeenAmeBaseFragment teenAmeBaseFragment;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if ((holder instanceof TeenMineWorkViewHolder) && (teenMineWorkViewHolder = (TeenMineWorkViewHolder) holder) != null) {
                    LifecycleOwner lifecycleOwner = teenMineWorkViewHolder.f;
                    if ((lifecycleOwner instanceof TeenAmeBaseFragment) && (teenAmeBaseFragment = (TeenAmeBaseFragment) lifecycleOwner) != null && teenAmeBaseFragment.d) {
                        teenMineWorkViewHolder.j2();
                    }
                }
            }

            @Override // X.C874390YBu, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36c4, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new TeenMineWorkViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.D);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
            @Override // X.C874390YBu, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
                UrlModel originCover;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (!(holder instanceof TeenMineWorkViewHolder)) {
                    return;
                }
                List<T> mItems = this.mItems;
                Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
                ?? r4 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(mItems, i);
                TeenMineWorkViewHolder teenMineWorkViewHolder = (TeenMineWorkViewHolder) holder;
                if (r4 == 0) {
                    teenMineWorkViewHolder.getClass();
                    return;
                }
                teenMineWorkViewHolder.a = r4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teenMineWorkViewHolder.itemView, new ACListenerS7S0101000_2(i, teenMineWorkViewHolder, 51));
                View itemView = teenMineWorkViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                C2203208dP.LIZ(itemView, C2203208dP.LIZJ(new ALambdaS110S0101000_4((Aweme) r4, i, 12)));
                Object value = teenMineWorkViewHolder.g.getValue();
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(teenMineWorkViewHolder.itemView, R.id.q_2);
                Video video = r4.getVideo();
                String str = null;
                if (video != null) {
                    originCover = video.getOriginCover();
                } else {
                    originCover = null;
                }
                value.getClass();
                C1310760k6Z.LIZ(smartImageView, originCover);
                Object value2 = teenMineWorkViewHolder.g.getValue();
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(teenMineWorkViewHolder.itemView, R.id.q_3);
                value2.getClass();
                Intrinsics.checkNotNullParameter(textView, "textView");
                if (Intrinsics.areEqual(C1309370k4K.LIZ(r4, "MINE_WORK_AWEME_LIST_ITEM_SHOW_DATE"), "TRUE") && (lValueOf = Long.valueOf(r4.getCreateTime())) != null) {
                    lValueOf.longValue();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(lValueOf.longValue()));
                    str = String.format(UiExtKt.LJIILJJIL(R.string.__res_0x7f1189a4), Arrays.copyOf(new Object[]{String.valueOf(calendar.get(2) + 1), String.valueOf(calendar.get(5))}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                UiExtKt.LJJ(textView, str);
            }
        };
        this.l = c874390YBu;
        c874390YBu.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0jxC
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                return 1;
            }
        };
    }

    public TeenMineWorkAwemeListFragment() {
        super(1);
        this.v = new LinkedHashMap();
        this.w = new AObjectS165S0100000_28(this, 206);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void FV() {
        super.FV();
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            UiExtKt.LIZLLL(statusView, AFLambdaS386S0000000_28.get$arr$(187));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        super.onDestroyView();
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.removeObserver(this.w);
        }
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void GV() {
        super.GV();
        DmtStatusView.Builder builder = this.n;
        if (builder != null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d36c5, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hm8), new ACListenerS40S0100000_2(this, 4167));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q_4), new ACListenerS40S0100000_2(this, 4168));
            builder.setEmptyView(viewInflate);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        TeenMineWorkPopoverComponent teenMineWorkPopoverComponent;
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new C1304370jwG());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenBaseFragmentComponent() { // from class: X.0jwI
            public final Lazy b = LLII(TeenMineWorkAwemeListViewModel.class);

            @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, com.ss.android.ugc.aweme.base.api.IBindEventBus
            public final boolean isRegisterEventBus() {
                return true;
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onTeenCreationPublishSuccess(TeenCreationPublishSuccessEvent event) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(event, "event");
                TeenMineWorkAwemeListViewModel teenMineWorkAwemeListViewModel = (TeenMineWorkAwemeListViewModel) this.b.getValue();
                if (teenMineWorkAwemeListViewModel != null && (aweme = event.getAweme()) != null) {
                    List<Aweme> listYk1 = teenMineWorkAwemeListViewModel.Yk1();
                    listYk1.add(0, aweme);
                    TeenMineWorkAwemeListViewModel.dl1(listYk1);
                    teenMineWorkAwemeListViewModel.bl1(new C1305130jxU<>(0, (List) listYk1, (Integer) 0, 8));
                    teenMineWorkAwemeListViewModel.cl1();
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onTeenAwemeDeleteSuccess(TeenAwemeDeleteSuccessEvent event) {
                boolean z;
                Intrinsics.checkNotNullParameter(event, "event");
                TeenMineWorkAwemeListViewModel teenMineWorkAwemeListViewModel = (TeenMineWorkAwemeListViewModel) this.b.getValue();
                if (teenMineWorkAwemeListViewModel != null) {
                    String aid = event.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    List<Aweme> listYk1 = teenMineWorkAwemeListViewModel.Yk1();
                    Iterator<Aweme> it = listYk1.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            String aid2 = it.next().getAid();
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            if (Intrinsics.areEqual(aid2, aid)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        listYk1.remove(numValueOf.intValue());
                    }
                    TeenMineWorkAwemeListViewModel.dl1(listYk1);
                    teenMineWorkAwemeListViewModel.bl1(new C1305130jxU<>(0, listYk1, (Integer) null, 12));
                    teenMineWorkAwemeListViewModel.cl1();
                }
            }
        });
        if (!TeenCreationSettings.INSTANCE.isCreationEnable()) {
            teenMineWorkPopoverComponent = null;
        } else {
            teenMineWorkPopoverComponent = new TeenMineWorkPopoverComponent();
        }
        ModelExtKt.LIZ(sparseArrayRegisterComponents, teenMineWorkPopoverComponent);
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenMineWorkMobComponent());
        return sparseArrayRegisterComponents;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final Integer CV() {
        int iIntValue;
        int height;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI2;
        Integer numCV = super.CV();
        int i2 = 0;
        if (numCV != null) {
            iIntValue = numCV.intValue();
        } else {
            iIntValue = 0;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z4g);
        if (view_$_findCachedViewById != null) {
            height = view_$_findCachedViewById.getHeight();
        } else {
            height = 0;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z4g);
        if (view_$_findCachedViewById2 != null && (marginLayoutParamsLJIIJJI2 = UiExtKt.LJIIJJI(view_$_findCachedViewById2)) != null) {
            i = marginLayoutParamsLJIIJJI2.topMargin;
        } else {
            i = 0;
        }
        int i3 = height + i;
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.z25);
        if (view_$_findCachedViewById3 != null && (marginLayoutParamsLJIIJJI = UiExtKt.LJIIJJI(view_$_findCachedViewById3)) != null) {
            i2 = marginLayoutParamsLJIIJJI.topMargin;
        }
        return Integer.valueOf(iIntValue + i3 + i2);
    }

    public final void NV() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("shoot_way", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("special_show_type", LiveAudienceAvatarConfig.DEFAULT);
        eventMapBuilderNewBuilder.appendParam("shoot_type", LiveAudienceAvatarConfig.DEFAULT);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("shoot", mapBuilder);
        Context context = getContext();
        if (context != null) {
            C1305550jyA.LIZIZ.checkAndJumpToRecord(context, "RecordTab", ProfileManager.VERSION, "personal_work_tab", "personal_work_tab", null, null, null, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    /* renamed from: OV, reason: merged with bridge method [inline-methods] */
    public final void IV(Integer num) {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            C1304880jx5.LIZ(statusView, num);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void HV(Bundle bundle) {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        this.o = (AbstractC1304410jwK) ViewModelProviders.of(this).get(TeenMineWorkAwemeListViewModel.class);
        super.HV(bundle);
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.observeForever(this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final View _$_findCachedViewById(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        if (components != null) {
            ModelExtKt.LJ(components, new ALambdaS501S0200000_28(view, bundle, 94));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d36c6, inflater, viewGroup);
    }
}
