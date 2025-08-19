package com.ss.android.ugc.aweme.following.group;

import X.C01OU;
import X.C08P0;
import X.C0XLT;
import X.C0XLU;
import X.C0XLZ;
import X.C0XMG;
import X.C0XMQ;
import X.C0XMT;
import X.C112Y;
import X.C1308904xY;
import X.C1363380lTR;
import X.C1489270okU;
import X.C19460310y6;
import X.C2191608bX;
import X.C2258008mF;
import X.C851320XLb;
import X.C851370XLg;
import X.InterfaceC10914048n;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import Y.AObjectS158S0100000_20;
import Y.ATListenerS626S0100000_20;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.following.group.FollowGroupSelectFragment;
import com.ss.android.ugc.aweme.following.group.view.IndexView;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupSelectViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS1006S0100000_20;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowGroupSelectFragment extends AmeBaseFragment {
    public Map<Integer, View> c = new LinkedHashMap();
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final C112Y l;

    /* renamed from: m, reason: collision with root package name */
    public String f10216m;
    public DmtStatusView.Builder n;
    public DmtStatusView.Builder o;
    public DmtStatusView.Builder p;
    public C0XMG q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/group/FollowGroupSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowGroupSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final C0XLU uV() {
        return (C0XLU) this.h.getValue();
    }

    public final FollowingGroupSelectViewModel vV() {
        return (FollowingGroupSelectViewModel) this.r.getValue();
    }

    public final C0XLT wV() {
        return (C0XLT) this.j.getValue();
    }

    public FollowGroupSelectFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 408));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 410));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 302));
        this.l = new C112Y();
        this.f10216m = "";
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 409));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        Intent intent;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        View viewLIZ = null;
        if (activity != null && (intent4 = activity.getIntent()) != null) {
            stringExtra = intent4.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        this.d = stringExtra;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent3 = activity2.getIntent()) != null) {
            stringExtra2 = intent3.getStringExtra("previous_page");
        } else {
            stringExtra2 = null;
        }
        this.e = stringExtra2;
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (intent2 = activity3.getIntent()) != null) {
            stringExtra3 = intent2.getStringExtra("follow_group_name");
        } else {
            stringExtra3 = null;
        }
        this.g = stringExtra3;
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (intent = activity4.getIntent()) != null) {
            stringExtra4 = intent.getStringExtra("follow_group_type");
        } else {
            stringExtra4 = null;
        }
        this.f = stringExtra4;
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getActivity(), new ACListenerS40S0100000_2(this, 2213));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF(" ");
        builder.desc(R.string.__res_0x7f116f20);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        this.o = builderCreateDefaultBuilder;
        Context context = getContext();
        if (context != null) {
            viewLIZ = C2191608bX.LIZ(context);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder2.setEmptyView(viewLIZ);
        this.n = builderCreateDefaultBuilder2;
        DmtStatusView.Builder builderCreateDefaultBuilder3 = DmtStatusView.Builder.createDefaultBuilder(getContext());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.LJFF(" ");
        builder2.desc(R.string.__res_0x7f116eee);
        builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS57S0100000_20(this, 112));
        builderCreateDefaultBuilder3.setErrorViewStatus(builder2.build());
        this.p = builderCreateDefaultBuilder3;
        Function4<Integer, Integer, IMUser, String, Unit> function4 = new Function4<Integer, Integer, IMUser, String, Unit>() { // from class: com.ss.android.ugc.aweme.following.group.FollowGroupSelectFragment$initData$listener$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, IMUser iMUser, String str) throws Throwable {
                String str2;
                int iIntValue = num.intValue();
                final int iIntValue2 = num2.intValue();
                final IMUser imUser = iMUser;
                String secondInfo = str;
                Intrinsics.checkNotNullParameter(imUser, "imUser");
                Intrinsics.checkNotNullParameter(secondInfo, "secondInfo");
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        str2 = "";
                    } else {
                        final FollowingGroupSelectViewModel followingGroupSelectViewModelVV = this.this$0.vV();
                        followingGroupSelectViewModelVV.getClass();
                        FollowingGroupApi.LIZ.getClass();
                        Single.fromObservable(C1489270okU.LIZ().batchOperateUserToFollowingGroup(imUser.getSecUid(), followingGroupSelectViewModelVV.l, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C01OU>() { // from class: X.0XLJ
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                followingGroupSelectViewModelVV.b.setValue(new C0XLY(e));
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(C01OU t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                                followingGroupSelectViewModelVV.b.setValue(new C0XLX(new C0XLP(new C0XLI(imUser, iIntValue2, 0L, 4), null, false, false, 14)));
                            }
                        });
                        str2 = "remove_member";
                    }
                } else {
                    final FollowingGroupSelectViewModel followingGroupSelectViewModelVV2 = this.this$0.vV();
                    followingGroupSelectViewModelVV2.getClass();
                    if (!Intrinsics.areEqual(followingGroupSelectViewModelVV2.f.getValue(), C0XLZ.LIZ)) {
                        FollowingGroupApi.LIZ.getClass();
                        Single.fromObservable(C1489270okU.LIZ().batchOperateUserToFollowingGroup(imUser.getSecUid(), followingGroupSelectViewModelVV2.l, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C01OU>() { // from class: X.0XLK
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                followingGroupSelectViewModelVV2.f.setValue(new C0XLY(e));
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(C01OU c01ou) {
                                C01OU t2 = c01ou;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                NextLiveData<AbstractC851310XLa> nextLiveData = followingGroupSelectViewModelVV2.f;
                                C0XLI c0xli = new C0XLI(imUser, iIntValue2, 0L, 4);
                                List<String> listLIZ = t2.LIZ();
                                if (listLIZ == null) {
                                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                                }
                                nextLiveData.setValue(new C0XLX(new C0XLP(c0xli, listLIZ, false, false, 12)));
                            }
                        });
                    }
                    str2 = "add_member";
                }
                Map<Integer, String> map = C19460310y6.LIZ;
                FollowGroupSelectFragment followGroupSelectFragment = this.this$0;
                C19460310y6.LJIIL(followGroupSelectFragment.d, followGroupSelectFragment.e, str2, followGroupSelectFragment.g, followGroupSelectFragment.f, imUser.getUid(), secondInfo, this.this$0.vV().o);
                return Unit.INSTANCE;
            }
        };
        C0XLU c0xluUV = uV();
        c0xluUV.setShowFooter(false);
        c0xluUV.y = function4;
        C0XLT c0xltWV = wV();
        c0xltWV.setShowFooter(false);
        c0xltWV.y = function4;
        ((C08P0) this.k.getValue()).b = new ALambdaS1006S0100000_20(this, 1);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        recyclerView.setAdapter(uV());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        final Context context2 = recyclerView.getContext();
        recyclerView.addOnScrollListener(new C1363380lTR(context2) { // from class: X.0XLS
            @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                if (iFindFirstVisibleItemPosition >= 0) {
                    IndexView indexView = (IndexView) this.b._$_findCachedViewById(R.id.lqd);
                    if (indexView != null) {
                        indexView.setRecycleViewPos(iFindFirstVisibleItemPosition);
                    }
                } else {
                    IndexView indexView2 = (IndexView) this.b._$_findCachedViewById(R.id.lqd);
                    if (indexView2 != null) {
                        indexView2.setCurrentIndex(-1);
                    }
                }
                if (((TextView) this.b._$_findCachedViewById(R.id.et_search_kw)).isCursorVisible()) {
                    ((TextView) this.b._$_findCachedViewById(R.id.et_search_kw)).setCursorVisible(false);
                    this.b._$_findCachedViewById(R.id.et_search_kw).clearFocus();
                    C1220130hkO.LIZJ(this.b.getActivity(), this.b._$_findCachedViewById(R.id.et_search_kw));
                }
            }
        });
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.zsw);
        recyclerView2.setAdapter((RecyclerView.Adapter) this.k.getValue());
        recyclerView2.setLayoutManager(new WrapLinearLayoutManager(recyclerView2.getContext()));
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapLinearLayoutManager");
        ((LinearLayoutManager) layoutManager).setOrientation(0);
        IndexView indexView = (IndexView) _$_findCachedViewById(R.id.lqd);
        if (indexView != null) {
            indexView.setOnLetterTouchListener(new InterfaceC10914048n() { // from class: X.0XLR
                @Override // X.InterfaceC10914048n
                public final void LIZ(int i) {
                    int iIntValue;
                    RecyclerView.LayoutManager layoutManager2;
                    IndexView indexView2 = (IndexView) this.LIZ._$_findCachedViewById(R.id.lqd);
                    if (indexView2 != null) {
                        iIntValue = 0;
                        for (int i2 = 0; i2 < ((ArrayList) indexView2.d).size() && i2 < i; i2++) {
                            iIntValue += ((Integer) ((ArrayList) indexView2.d).get(i2)).intValue();
                        }
                    } else {
                        iIntValue = 0;
                    }
                    RecyclerView recyclerView3 = (RecyclerView) this.LIZ._$_findCachedViewById(R.id.spn);
                    RecyclerView.LayoutManager layoutManager3 = null;
                    if (recyclerView3 != null) {
                        layoutManager2 = recyclerView3.getLayoutManager();
                    } else {
                        layoutManager2 = null;
                    }
                    if (layoutManager2 instanceof LinearLayoutManager) {
                        RecyclerView recyclerView4 = (RecyclerView) this.LIZ._$_findCachedViewById(R.id.spn);
                        if (recyclerView4 != null) {
                            layoutManager3 = recyclerView4.getLayoutManager();
                        }
                        Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager3).scrollToPositionWithOffset(iIntValue, 0);
                    }
                }
            });
        }
        IndexView indexView2 = (IndexView) _$_findCachedViewById(R.id.lqd);
        if (indexView2 != null) {
            indexView2.setIndexLetterTv((TextView) _$_findCachedViewById(R.id.lqa));
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(this.o);
        C0XMT c0xmt = new C0XMT();
        this.q = new C0XMG(uV(), c0xmt, new C851320XLb(), new C851370XLg(c0xmt), new C0XMQ(uV(), c0xmt));
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.spn);
        C0XMG c0xmg = this.q;
        Intrinsics.checkNotNull(c0xmg);
        recyclerView3.addItemDecoration(c0xmg);
        uV().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0XMB
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                C0XMG c0xmg2 = this.LIZ.q;
                if (c0xmg2 != null) {
                    c0xmg2.e.invalidate();
                    c0xmg2.g.clear();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.btn_clear), new ACListenerS40S0100000_2(this, 2214));
        TextView textView = (TextView) _$_findCachedViewById(R.id.et_search_kw);
        if (textView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ATListenerS626S0100000_20(this, 10));
            textView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05ch
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    if (i == 3) {
                        ((TextView) this.a._$_findCachedViewById(R.id.et_search_kw)).setCursorVisible(false);
                        this.a._$_findCachedViewById(R.id.et_search_kw).clearFocus();
                        C1220130hkO.LIZJ(this.a.getActivity(), this.a._$_findCachedViewById(R.id.et_search_kw));
                    }
                    return false;
                }
            });
            textView.addTextChangedListener(new TextWatcher() { // from class: X.0XLQ
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    if (editable != null) {
                        string = editable.toString();
                    } else {
                        string = null;
                    }
                    if (string != null && string.length() != 0) {
                        FollowGroupSelectFragment followGroupSelectFragment = this.a;
                        followGroupSelectFragment.f10216m = string;
                        ((DmtStatusView) followGroupSelectFragment._$_findCachedViewById(R.id.uje)).reset();
                        C0XLT c0xltWV2 = followGroupSelectFragment.wV();
                        String searchKeyWord = followGroupSelectFragment.f10216m;
                        c0xltWV2.getClass();
                        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
                        c0xltWV2.A = searchKeyWord;
                        followGroupSelectFragment.vV().al1(2);
                        Observable.create(new AOSubscribeS769S0100000_20(followGroupSelectFragment, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(followGroupSelectFragment, 175), 27), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(140), 27));
                        return;
                    }
                    this.a.vV().al1(0);
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (!TextUtils.isEmpty(s) && this.a._$_findCachedViewById(R.id.btn_clear).getVisibility() == 8) {
                        ((ImageView) this.a._$_findCachedViewById(R.id.btn_clear)).setVisibility(0);
                    } else {
                        if (!TextUtils.isEmpty(s) || this.a._$_findCachedViewById(R.id.btn_clear).getVisibility() != 0) {
                            return;
                        }
                        ((ImageView) this.a._$_findCachedViewById(R.id.btn_clear)).setVisibility(8);
                    }
                }
            });
        }
        vV().e.observe(this, new AObjectS158S0100000_20(this, 43));
        vV().c.observe(this, new AObjectS158S0100000_20(this, 44));
        vV().d.observe(this, new AObjectS158S0100000_20(this, 45));
        vV().refresh();
        vV().a.observe(this, new AObjectS158S0100000_20(this, 46));
        vV().f.observe(this, new AObjectS158S0100000_20(this, 47));
        vV().b.observe(this, new C1308904xY(new ALambdaS904S0100000_20(this, 174)));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a87, viewGroup, false);
    }
}
