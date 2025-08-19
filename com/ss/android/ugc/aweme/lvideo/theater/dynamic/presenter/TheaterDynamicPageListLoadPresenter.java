package com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter;

import X.C09GZ;
import X.C09HI;
import X.C09L5;
import X.C2388209Hh;
import X.C2395809Kf;
import X.C2397509Kw;
import X.C410370FwG;
import Y.AObserverS238S0100000_4;
import Y.ASListenerS1S0100000_4;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.Direction;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterSettingExp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.LvTheaterSettingData;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.layoutmanager.TheaterGridLayoutManager;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.layoutmanager.TheaterLinearLayoutManager;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.theater.TheaterPageConfig;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class TheaterDynamicPageListLoadPresenter extends QFragmentPresenter implements C09GZ, ByteXGenericLifecycleObserver {
    public boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final TransmitHandler f;
    public NestedScrollingRecyclerView g;
    public final Lazy h;

    @Override // X.C09GZ
    public final void Yq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final TheaterDynamicDataVM LLJJL() {
        return (TheaterDynamicDataVM) this.d.getValue();
    }

    public final C2397509Kw LLJL() {
        return (C2397509Kw) this.h.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        NestedScrollingRecyclerView nestedScrollingRecyclerView = this.g;
        if (nestedScrollingRecyclerView != null) {
            TimonTransmit.android_view_View_post(nestedScrollingRecyclerView, new Runnable() { // from class: com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter.onResume.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter = TheaterDynamicPageListLoadPresenter.this;
                    if (!theaterDynamicPageListLoadPresenter.a) {
                        LifecycleOwnerKt.getLifecycleScope(theaterDynamicPageListLoadPresenter.getFragment()).launchWhenResumed(new C02991(TheaterDynamicPageListLoadPresenter.this, null));
                    }
                    TheaterDynamicPageListLoadPresenter.this.a = false;
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter$onResume$1$1", f = "TheaterDynamicPageListLoadPresenter.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter$onResume$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C02991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ TheaterDynamicPageListLoadPresenter this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C02991(TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter, Continuation<? super C02991> continuation) {
                        super(2, continuation);
                        this.this$0 = theaterDynamicPageListLoadPresenter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C02991(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objIl1;
                        Object obj2;
                        Object next;
                        List<Object> list;
                        List<T> list2;
                        List<T> list3;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                                objIl1 = ((Result) obj).m1875unboximpl();
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            TheaterDynamicDataVM theaterDynamicDataVMLLJJL = this.this$0.LLJJL();
                            this.label = 1;
                            objIl1 = theaterDynamicDataVMLLJJL.il1(this);
                            if (objIl1 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (Result.m1873isSuccessimpl(objIl1)) {
                            if (Result.m1872isFailureimpl(objIl1)) {
                                obj2 = null;
                            } else {
                                obj2 = objIl1;
                            }
                            List list4 = (List) obj2;
                            int i2 = -1;
                            if (list4 != null) {
                                Iterator it = list4.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next2 = it.next();
                                    JSONObject jSONObject = ((C09L5) next2).LIZJ;
                                    if (jSONObject != null) {
                                        C2388209Hh.LIZ.getClass();
                                        if (C2388209Hh.LJII(jSONObject)) {
                                            if (next2 != null) {
                                                TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter = this.this$0;
                                                Iterator<C09L5> it2 = theaterDynamicPageListLoadPresenter.LLJJL().f11161m.iterator();
                                                int i3 = 0;
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    }
                                                    JSONObject jSONObject2 = it2.next().LIZJ;
                                                    if (jSONObject2 != null) {
                                                        C2388209Hh.LIZ.getClass();
                                                        if (C2388209Hh.LJII(jSONObject2)) {
                                                            if (i3 > 0 && theaterDynamicPageListLoadPresenter.LLJL().mItems.size() > i3) {
                                                                theaterDynamicPageListLoadPresenter.LLJJL().f11161m.remove(i3);
                                                                theaterDynamicPageListLoadPresenter.LLJJL().f11161m.add(i3, next2);
                                                                theaterDynamicPageListLoadPresenter.LLJL().notifyItemChanged(i3);
                                                            }
                                                        }
                                                    }
                                                    i3++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (Result.m1872isFailureimpl(objIl1)) {
                                objIl1 = null;
                            }
                            List list5 = (List) objIl1;
                            if (list5 != null) {
                                Iterator it3 = list5.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        JSONObject jSONObject3 = ((C09L5) next).LIZJ;
                                        if (jSONObject3 != null) {
                                            C2388209Hh.LIZ.getClass();
                                            if (C2388209Hh.LJIIIIZZ(jSONObject3)) {
                                                break;
                                            }
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                            } else {
                                next = null;
                            }
                            Iterator<C09L5> it4 = this.this$0.LLJJL().f11161m.iterator();
                            int i4 = 0;
                            while (true) {
                                if (it4.hasNext()) {
                                    JSONObject jSONObject4 = it4.next().LIZJ;
                                    if (jSONObject4 != null) {
                                        C2388209Hh.LIZ.getClass();
                                        if (C2388209Hh.LJIIIIZZ(jSONObject4)) {
                                            break;
                                        }
                                    }
                                    i4++;
                                } else {
                                    i4 = -1;
                                    break;
                                }
                            }
                            if (next == null) {
                                if (i4 >= 0 && (list3 = this.this$0.LLJL().mItems) != 0 && list3.size() > i4) {
                                    this.this$0.LLJJL().f11161m.remove(i4);
                                    this.this$0.LLJL().notifyItemRemoved(i4);
                                }
                            } else if (i4 >= 0 && (list2 = this.this$0.LLJL().mItems) != 0 && list2.size() > i4) {
                                this.this$0.LLJJL().f11161m.remove(i4);
                                this.this$0.LLJJL().f11161m.add(i4, next);
                                this.this$0.LLJL().notifyItemChanged(i4);
                            } else {
                                Iterator<C09L5> it5 = this.this$0.LLJJL().f11161m.iterator();
                                int i5 = 0;
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    JSONObject jSONObject5 = it5.next().LIZJ;
                                    if (jSONObject5 != null) {
                                        C2388209Hh.LIZ.getClass();
                                        if (C2388209Hh.LIZLLL(jSONObject5, "block_type") != EntEntityBlockType.KING_KONG.getValue()) {
                                            continue;
                                        } else {
                                            JSONArray jSONArrayLJ = C2388209Hh.LJ(jSONObject5, "item_list");
                                            if (jSONArrayLJ != null) {
                                                list = BtmExtKt.toList(jSONArrayLJ);
                                            } else {
                                                list = null;
                                            }
                                            if (!C410370FwG.LIZ(list)) {
                                                i2 = i5;
                                                break;
                                            }
                                        }
                                    }
                                    i5++;
                                }
                                int i6 = i2 + 1;
                                this.this$0.LLJJL().f11161m.add(i6, next);
                                this.this$0.LLJL().notifyItemInserted(i6);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        getFragment().getLifecycle().removeObserver(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDynamicPageListLoadPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = true;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 532));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 531));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 525));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 524));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TheaterDynamicPageListLoadPresenter_<init>_uiHandler");
        this.f = transmitHandler;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(fragment, this, 82));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        NestedScrollingRecyclerView nestedScrollingRecyclerView;
        String string;
        int i;
        Serializable serializable;
        TheaterPageConfig theaterPageConfig;
        String string2;
        boolean inBottomTab;
        boolean inTopTab;
        int i2;
        ITask.Lifecycle lifecycleLIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View containerView;
        int height;
        int height2;
        View containerView2;
        View containerView3;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) getQuery().find(R.id.sy__res_0x7f0a7cee).viewNullable();
        if (doubleBallSwipeRefreshLayout == null || (nestedScrollingRecyclerView = (NestedScrollingRecyclerView) getQuery().find(R.id.sy5).viewNullable()) == null) {
            return;
        }
        this.g = nestedScrollingRecyclerView;
        nestedScrollingRecyclerView.setAdapter(LLJL());
        final NestedScrollingRecyclerView nestedScrollingRecyclerView2 = this.g;
        if (nestedScrollingRecyclerView2 != null) {
            if (LvTheaterSettingExp.LIZJ() == 1) {
                nestedScrollingRecyclerView2.setLayoutManager(new TheaterLinearLayoutManager(getQContext().context()));
            } else {
                TheaterGridLayoutManager theaterGridLayoutManager = new TheaterGridLayoutManager(UGFileUtilsKt.getContext(), LvTheaterSettingExp.LIZJ());
                theaterGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.09Ke
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i3) {
                        BaseAdapter baseAdapter;
                        int size;
                        BaseAdapter baseAdapter2;
                        List<T> list;
                        C09L5 c09l5;
                        List<T> list2;
                        RecyclerView.Adapter adapter = nestedScrollingRecyclerView2.getAdapter();
                        if (adapter instanceof C2397509Kw) {
                            baseAdapter = (BaseAdapter) adapter;
                        } else {
                            baseAdapter = null;
                        }
                        if (baseAdapter != null && (list2 = baseAdapter.mItems) != 0) {
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        if (size <= i3) {
                            return 0;
                        }
                        RecyclerView.Adapter adapter2 = nestedScrollingRecyclerView2.getAdapter();
                        if ((adapter2 instanceof C2397509Kw) && (baseAdapter2 = (BaseAdapter) adapter2) != null && (list = baseAdapter2.mItems) != 0 && (c09l5 = (C09L5) list.get(i3)) != null) {
                            return c09l5.LJIL;
                        }
                        return LvTheaterSettingExp.LIZJ();
                    }
                });
                nestedScrollingRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.09L6
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        BaseAdapter baseAdapter;
                        int size;
                        BaseAdapter baseAdapter2;
                        List<T> list;
                        C09L5 c09l5;
                        int i3;
                        int dpInt;
                        int dpInt2;
                        int dpInt3;
                        int dpInt4;
                        int dpInt5;
                        int dpInt6;
                        int dpInt7;
                        List<T> list2;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        int childLayoutPosition = parent.getChildLayoutPosition(view);
                        RecyclerView.Adapter adapter = nestedScrollingRecyclerView2.getAdapter();
                        if (adapter instanceof C2397509Kw) {
                            baseAdapter = (BaseAdapter) adapter;
                        } else {
                            baseAdapter = null;
                        }
                        int dpInt8 = 0;
                        if (baseAdapter != null && (list2 = baseAdapter.mItems) != 0) {
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        if (size > childLayoutPosition) {
                            RecyclerView.Adapter adapter2 = nestedScrollingRecyclerView2.getAdapter();
                            if (!(adapter2 instanceof C2397509Kw) || (baseAdapter2 = (BaseAdapter) adapter2) == null || (list = baseAdapter2.mItems) == 0 || (c09l5 = (C09L5) list.get(childLayoutPosition)) == null || (i3 = c09l5.LJJIFFI) < 0) {
                                return;
                            }
                            int i4 = i3 % c09l5.LJJ;
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    Float f = c09l5.LJIIZILJ;
                                    if (f != null) {
                                        dpInt6 = UtilityKotlinExtentionsKt.getDpInt((int) f.floatValue());
                                    } else {
                                        dpInt6 = 0;
                                    }
                                    outRect.left = dpInt6;
                                    Float f2 = c09l5.LJIILLIIL;
                                    if (f2 != null) {
                                        dpInt7 = UtilityKotlinExtentionsKt.getDpInt((int) f2.floatValue());
                                    } else {
                                        dpInt7 = 0;
                                    }
                                    outRect.top = dpInt7;
                                } else {
                                    Float f3 = c09l5.LJIJ;
                                    if (f3 != null) {
                                        dpInt4 = UtilityKotlinExtentionsKt.getDpInt((int) f3.floatValue());
                                    } else {
                                        dpInt4 = 0;
                                    }
                                    outRect.left = dpInt4;
                                    Float f4 = c09l5.LJIILLIIL;
                                    if (f4 != null) {
                                        dpInt5 = UtilityKotlinExtentionsKt.getDpInt((int) f4.floatValue());
                                    } else {
                                        dpInt5 = 0;
                                    }
                                    outRect.top = dpInt5;
                                }
                            } else {
                                Float f5 = c09l5.LJIIZILJ;
                                if (f5 != null) {
                                    dpInt = UtilityKotlinExtentionsKt.getDpInt((int) f5.floatValue());
                                } else {
                                    dpInt = 0;
                                }
                                outRect.left = dpInt;
                                Float f6 = c09l5.LJIJI;
                                if (f6 != null) {
                                    dpInt2 = UtilityKotlinExtentionsKt.getDpInt((int) f6.floatValue());
                                } else {
                                    dpInt2 = 0;
                                }
                                outRect.right = dpInt2;
                                Float f7 = c09l5.LJIILLIIL;
                                if (f7 != null) {
                                    dpInt3 = UtilityKotlinExtentionsKt.getDpInt((int) f7.floatValue());
                                } else {
                                    dpInt3 = 0;
                                }
                                outRect.top = dpInt3;
                            }
                            int i5 = c09l5.LJJIFFI;
                            int i6 = c09l5.LJJ;
                            if (i5 <= i6) {
                                Float f8 = c09l5.LJIJJ;
                                if (f8 != null) {
                                    dpInt8 = UtilityKotlinExtentionsKt.getDpInt((int) f8.floatValue());
                                }
                                outRect.top = dpInt8;
                                return;
                            }
                            if (i5 > i6 * (c09l5.LJJI / i6)) {
                                Float f9 = c09l5.LJIJJLI;
                                if (f9 != null) {
                                    dpInt8 = UtilityKotlinExtentionsKt.getDpInt((int) f9.floatValue());
                                }
                                outRect.bottom = dpInt8;
                            }
                        }
                    }
                });
                nestedScrollingRecyclerView2.setLayoutManager(theaterGridLayoutManager);
            }
        }
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        LvTheaterSettingData lvTheaterSettingData = LvTheaterSettingExp.LIZ;
        marginLayoutParams2.setMargins(LvTheaterSettingExp.LIZIZ(Direction.LEFT), LvTheaterSettingExp.LIZIZ(Direction.TOP), LvTheaterSettingExp.LIZIZ(Direction.RIGHT), LvTheaterSettingExp.LIZIZ(Direction.BOTTOM));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), marginLayoutParams2);
        getView().requestLayout();
        Bundle arguments = getFragment().getArguments();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (arguments != null) {
            string = arguments.getString("cms_id");
        } else {
            string = null;
        }
        int height3 = 0;
        if (arguments != null) {
            i = arguments.getInt("spring_task");
            serializable = arguments.getSerializable("theater_page_config");
        } else {
            i = 0;
            serializable = null;
        }
        if (serializable instanceof TheaterPageConfig) {
            theaterPageConfig = (TheaterPageConfig) serializable;
        } else {
            theaterPageConfig = null;
        }
        if (arguments == null || (string2 = arguments.getString("enter_from")) == null) {
            string2 = "";
        }
        if (theaterPageConfig != null) {
            inBottomTab = theaterPageConfig.getInBottomTab();
            inTopTab = theaterPageConfig.getInTopTab();
        } else {
            inBottomTab = false;
            inTopTab = false;
        }
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        ITask iTask = (ITask) CollectionsKt___CollectionsKt.firstOrNull((List) TaskServiceImpl.LJJII().LIZIZ("video_hall_task"));
        ITask.Lifecycle lifecycle = ITask.Lifecycle.ACTIVE;
        if (iTask != null) {
            lifecycleLIZ = iTask.LIZ();
        } else {
            lifecycleLIZ = null;
        }
        if (lifecycle == lifecycleLIZ) {
            i2 = 1;
        }
        NestedScrollingRecyclerView nestedScrollingRecyclerView3 = this.g;
        if (nestedScrollingRecyclerView3 != null) {
            nestedScrollingRecyclerView3.addOnScrollListener(new ASListenerS1S0100000_4(this, 1));
        }
        ((C09HI) this.b.getValue()).j = i2;
        TheaterDynamicDataVM theaterDynamicDataVMLLJJL = LLJJL();
        String str = ((C09HI) this.b.getValue()).h;
        theaterDynamicDataVMLLJJL.d = string2;
        theaterDynamicDataVMLLJJL.a = string;
        theaterDynamicDataVMLLJJL.b = i2;
        theaterDynamicDataVMLLJJL.c = str;
        doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter.onBind.2
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                TheaterDynamicPageListLoadPresenter.this.LLJJL().cl1(new ALambdaS835S0100000_4(TheaterDynamicPageListLoadPresenter.this, 528), new ALambdaS835S0100000_4(TheaterDynamicPageListLoadPresenter.this, 529), false);
            }
        });
        ViewGroup.LayoutParams layoutParams2 = doubleBallSwipeRefreshLayout.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            if (inTopTab) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && (containerView3 = topTabAbility.getContainerView()) != null) {
                    height = containerView3.getHeight();
                } else {
                    height = 0;
                }
                marginLayoutParams.topMargin = height;
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null && (containerView2 = bottomTabAbility.getContainerView()) != null) {
                    height2 = containerView2.getHeight();
                } else {
                    height2 = 0;
                }
                marginLayoutParams.bottomMargin = height2;
            }
            if (inBottomTab) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null && (containerView = bottomTabAbility2.getContainerView()) != null) {
                    height3 = containerView.getHeight();
                }
                marginLayoutParams.bottomMargin = height3;
            }
            marginLayoutParams3 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleBallSwipeRefreshLayout, marginLayoutParams3);
        LLJJL().h.observe(getQContext().lifecycleOwner(), new C2395809Kf(new ALambdaS477S0200000_4(this, doubleBallSwipeRefreshLayout, 87)));
        LLJJL().i.observe(getQContext().lifecycleOwner(), new C2395809Kf(new ALambdaS888S0100000_4(this, 552)));
        ((TheaterPageVM) this.c.getValue()).e.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 87));
        getFragment().getLifecycle().addObserver(this);
        LLJJL().cl1(new ALambdaS835S0100000_4(this, 530), AFLambdaS300S0000000_4.get$arr$(729), true);
    }
}
