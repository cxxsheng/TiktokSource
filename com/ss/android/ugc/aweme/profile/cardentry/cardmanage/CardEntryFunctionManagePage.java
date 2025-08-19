package com.ss.android.ugc.aweme.profile.cardentry.cardmanage;

import X.AbstractC19412610qP;
import X.C108Q;
import X.C1162604Zx;
import X.C19408810pn;
import X.C19409310ps;
import X.C19409510pu;
import X.C19410610q5;
import X.C19411610qF;
import X.C19412910qS;
import X.C19413210qV;
import X.C19413510qY;
import X.C19415610qt;
import X.C19417210r9;
import X.C2187501Acb;
import X.C511250Jua;
import X.InterfaceC19410810q7;
import X.InterfaceC19411510qE;
import X.InterfaceC19414010qd;
import X.InterfaceC19416410r1;
import X.InterfaceC19417010r7;
import X.RunnableC19416910r6;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Page;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryFunctionManagePage;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.NoticeType;
import com.ss.android.ugc.aweme.profile.flavor.DefaultAccountFlavorService;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS26S1101000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS614S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class CardEntryFunctionManagePage extends Fragment implements InterfaceC19410810q7, InterfaceC19417010r7, C108Q {
    public boolean A;
    public String B;
    public String C;
    public C1162604Zx d;
    public CardEntryManagerV2 f;
    public C19417210r9 g;
    public C19413210qV h;
    public Runnable l;

    /* renamed from: m, reason: collision with root package name */
    public C19415610qt f11794m;
    public PandaEventViewModel.PageVisibleChangedEvent n;
    public InterfaceC19416410r1 o;
    public InterfaceC19416410r1 p;

    /* renamed from: t, reason: collision with root package name */
    public long f11795t;
    public boolean u;
    public boolean w;
    public String x;
    public boolean y;
    public PopupToast z;
    public Map<Integer, View> c = new LinkedHashMap();
    public final ItemTouchHelper e = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0BRE
        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean isItemViewSwipeEnabled() {
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean isLongPressDragEnabled() {
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            C0BRD c0brd;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(target, "target");
            Object adapter = recyclerView.getAdapter();
            if ((adapter instanceof C0BRD) && (c0brd = (C0BRD) adapter) != null) {
                c0brd.LLFII(viewHolder.getAdapterPosition(), target.getAdapterPosition());
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            int i2;
            float fMin;
            float fMin2;
            C19417210r9 c19417210r9;
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if ((adapter instanceof C19417210r9) && (c19417210r9 = (C19417210r9) adapter) != null) {
                i2 = c19417210r9.f;
            } else {
                i2 = -1;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
            int i3 = iArr[1];
            rect.top = i3;
            rect.bottom = (i3 + recyclerView.getMeasuredHeight()) - recyclerView.getPaddingBottom();
            int i4 = iArr[0];
            rect.left = i4;
            rect.right = (i4 + recyclerView.getMeasuredWidth()) - recyclerView.getPaddingEnd();
            viewHolder.itemView.setTranslationX(0.0f);
            viewHolder.itemView.setTranslationY(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolder.itemView, iArr2);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                viewHolderFindViewHolderForAdapterPosition.itemView.setTranslationX(0.0f);
                viewHolderFindViewHolderForAdapterPosition.itemView.setTranslationY(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolderFindViewHolderForAdapterPosition.itemView, iArr3);
                rect.bottom = iArr3[1];
            }
            int i5 = iArr2[1];
            rect2.top = i5;
            rect2.bottom = i5 + viewHolder.itemView.getMeasuredHeight();
            int i6 = iArr2[0];
            rect2.left = i6;
            rect2.right = i6 + viewHolder.itemView.getMeasuredWidth();
            if (rect2.top + f2 < rect.top) {
                fMin = (float) Math.max(f2, r1 - r7);
            } else {
                fMin = f2;
            }
            if (rect2.bottom + f2 > rect.bottom) {
                fMin = (float) Math.min(f2, r1 - r7);
            }
            if (rect2.left + f < rect.left) {
                fMin2 = (float) Math.max(f, r1 - r7);
            } else {
                fMin2 = f;
            }
            if (rect2.right + f > rect.right) {
                fMin2 = (float) Math.min(f, r1 - r4);
            }
            super.onChildDraw(c, recyclerView, viewHolder, fMin2, fMin, i, z);
        }
    });
    public final IProfileCardEntryView.CardAppearance j = new IProfileCardEntryView.CardAppearance(IProfileCardEntryView.CardAppearance.CardShowingPage.MY_PROFILE, IProfileCardEntryView.CardAppearance.CardShowingArea.SERVICE, IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_ICON, IProfileCardEntryView.CardAppearance.CurrentPage.ALL_FUNCTION);
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public boolean q = true;
    public boolean r = true;
    public final C19411610qF s = new InterfaceC19411510qE() { // from class: X.10qF
        @Override // X.InterfaceC19411510qE
        public final boolean LIZIZ(String bubbleText, IProfileCardEntryView anchorView, Runnable runnable) {
            MutableLiveData<Boolean> mutableLiveData;
            Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            C1162604Zx c1162604Zx = this.LIZ.d;
            if (c1162604Zx != null && (mutableLiveData = c1162604Zx.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                return false;
            }
            CardEntryFunctionManagePage cardEntryFunctionManagePage = this.LIZ;
            if (!cardEntryFunctionManagePage.q || !cardEntryFunctionManagePage.getUserVisibleHint()) {
                return false;
            }
            CardEntryFunctionManagePage cardEntryFunctionManagePage2 = this.LIZ;
            cardEntryFunctionManagePage2.q = false;
            cardEntryFunctionManagePage2.r = false;
            C19415610qt c19415610qt = cardEntryFunctionManagePage2.f11794m;
            if (c19415610qt == null) {
                return false;
            }
            return c19415610qt.LIZIZ(bubbleText, anchorView, runnable, null, null, 500L);
        }

        @Override // X.InterfaceC19411510qE
        public final boolean LIZ(String bubbleText, IProfileCardEntryView anchorView, boolean z, long j, Runnable runnable) {
            Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            return LIZIZ(bubbleText, anchorView, runnable);
        }
    };
    public final C19408810pn v = new InterfaceC19414010qd() { // from class: X.10pn
        @Override // X.InterfaceC19414010qd
        public final void LIZ(NoticeType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            CardEntryFunctionManagePage cardEntryFunctionManagePage = this.LIZ;
            cardEntryFunctionManagePage.q = false;
            if (type != NoticeType.ICON) {
                cardEntryFunctionManagePage.r = false;
            }
        }

        @Override // X.InterfaceC19414010qd
        public final boolean LIZIZ(NoticeType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            int i = C19408710pm.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return this.LIZ.r;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (this.LIZ.r && System.currentTimeMillis() - this.LIZ.f11795t < 2000) {
                        return true;
                    }
                    return false;
                }
                return this.LIZ.q;
            }
            return this.LIZ.q;
        }
    };

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        CardEntryManagerV2 cardEntryManagerV2 = this.f;
        if (cardEntryManagerV2 != null) {
            cardEntryManagerV2.LIZIZ();
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (getUserVisibleHint()) {
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = PandaEventViewModel.PageVisibleChangedEvent.hide_by_page;
            this.n = pageVisibleChangedEvent;
            if (pageVisibleChangedEvent != null) {
                vV(pageVisibleChangedEvent);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (getUserVisibleHint()) {
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = PandaEventViewModel.PageVisibleChangedEvent.show_by_page;
            this.n = pageVisibleChangedEvent;
            if (pageVisibleChangedEvent != null) {
                vV(pageVisibleChangedEvent);
            }
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void Kq() throws JSONException {
        Context context = getContext();
        if (context != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "数量已达上限，请先移除再添加", null, null, 0, false, null, false, 252, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "my_function");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("function_edit_pop", jSONObject, "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryManageUtils", "mobFunctionEditPop", "(Ljava/lang/String;)V", "0");
    }

    public final int wV() {
        float fLIZ = C19412910qS.LIZ();
        if (fLIZ != 1.0f) {
            if (fLIZ == 1.15f) {
                return 77;
            }
            if (fLIZ == 1.3f) {
                return 87;
            }
            return 67;
        }
        return 67;
    }

    @Override // X.InterfaceC19410810q7
    public final void tJ(boolean z) {
        this.w = z;
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
        this.y = false;
        PopupToast popupToast = this.z;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.n = PandaEventViewModel.PageVisibleChangedEvent.show_by_swip;
        } else {
            this.n = PandaEventViewModel.PageVisibleChangedEvent.hide_by_swip;
        }
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = this.n;
        if (pageVisibleChangedEvent != null) {
            vV(pageVisibleChangedEvent);
        }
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

    public final void uV(Runnable runnable) {
        CardEntryManagerV2 cardEntryManagerV2 = this.f;
        if (cardEntryManagerV2 != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            cardEntryManagerV2.LJIIJJI(curUser);
        }
        C1162604Zx c1162604Zx = this.d;
        if (c1162604Zx != null) {
            c1162604Zx.a.setValue(Boolean.FALSE);
        }
        runnable.run();
        this.w = false;
    }

    public final void xV(Runnable runnable) {
        List<Integer> listLLLLIL;
        this.y = true;
        this.l = runnable;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.z = C19412910qS.LJI(contextRequireContext);
        UserPresenter userPresenter = (UserPresenter) this.k.getValue();
        C19417210r9 c19417210r9 = this.g;
        if (c19417210r9 != null) {
            listLLLLIL = c19417210r9.LLLLIL();
        } else {
            listLLLLIL = null;
        }
        userPresenter.updateSelfDisplayCardEntries(C19412910qS.LIZIZ(listLLLLIL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vV(PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent) {
        C19415610qt c19415610qt;
        int iAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        IntRange intRange;
        InterfaceC19416410r1 interfaceC19416410r1;
        IntRange intRange2;
        InterfaceC19416410r1 interfaceC19416410r12;
        CardEntryManagerV2 cardEntryManagerV2 = this.f;
        int iAreEqual2 = 0;
        iAreEqual2 = 0;
        if (cardEntryManagerV2 != null) {
            cardEntryManagerV2.LIZLLL(Event.PAGE_VISIBLE_CHANGE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_visible", Boolean.valueOf(pageVisibleChangedEvent.isVisible())), TuplesKt.to("change_type", Integer.valueOf(pageVisibleChangedEvent.pageChangeBySwipOrPage))));
        }
        C19417210r9 c19417210r9 = this.g;
        if (c19417210r9 != null && (intRange2 = c19417210r9.h) != null && (interfaceC19416410r12 = this.o) != null) {
            interfaceC19416410r12.LIZ(intRange2.getFirst(), intRange2.getLast());
        }
        C19417210r9 c19417210r92 = this.g;
        if (c19417210r92 != null && (intRange = c19417210r92.i) != null && (interfaceC19416410r1 = this.p) != null) {
            interfaceC19416410r1.LIZ(intRange.getFirst(), intRange.getLast());
        }
        if (pageVisibleChangedEvent == PandaEventViewModel.PageVisibleChangedEvent.show_by_page) {
            this.f11795t = System.currentTimeMillis();
        }
        C19417210r9 c19417210r93 = this.g;
        if (pageVisibleChangedEvent.isVisible() && c19417210r93 != null && !this.A) {
            this.A = true;
            List<Integer> listLLLLIL = c19417210r93.LLLLIL();
            String str = this.x;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String strLIZIZ = C19412910qS.LIZIZ(c19417210r93.LLLLIL());
            int size = ((ArrayList) listLLLLIL).size();
            C1162604Zx c1162604Zx = this.d;
            if (c1162604Zx != null && (mutableLiveData2 = c1162604Zx.a) != null) {
                iAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            C19412910qS.LIZLLL(size, iAreEqual, "my_function", str, "show", strLIZIZ);
            List<Pair<Integer, View>> list = c19417210r93.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) ((Pair) it.next()).getFirst()).intValue()));
            }
            String str3 = this.x;
            if (str3 != null) {
                str2 = str3;
            }
            String strLIZIZ2 = C19412910qS.LIZIZ(arrayList);
            int size2 = arrayList.size();
            C1162604Zx c1162604Zx2 = this.d;
            if (c1162604Zx2 != null && (mutableLiveData = c1162604Zx2.a) != null) {
                iAreEqual2 = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            }
            C19412910qS.LIZLLL(size2, iAreEqual2, "my_function", str2, "hide", strLIZIZ2);
        }
        if (!pageVisibleChangedEvent.isVisible() && (c19415610qt = this.f11794m) != null) {
            c19415610qt.LIZ();
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void Sx(C19409310ps visibleChangeListener, Scene scene) {
        Intrinsics.checkNotNullParameter(visibleChangeListener, "visibleChangeListener");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == Scene.ALL_FUNCTION_LAYOUT_DISPLAY) {
            this.o = visibleChangeListener;
        }
        if (scene == Scene.ALL_FUNCTION_LAYOUT_NOT_DISPLAY) {
            this.p = visibleChangeListener;
        }
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Runnable runnable = this.l;
        if (runnable != null) {
            runnable.run();
        }
        if (exc == null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f1170f7), null, null, 0, false, null, false, 252, null);
            return;
        }
        if (exc instanceof ApiServerException) {
            if (!TwiceVerifyManager.LIZIZ().LIZ(activity, exc, new SingleObserver<String>() { // from class: X.05ee
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    FragmentActivity fragmentActivity = activity;
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11774b), null, null, 0, false, null, false, 252, null);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(String t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    FragmentActivity fragmentActivity = activity;
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f1170e7), null, null, 0, false, null, false, 252, null);
                }
            })) {
                ApiServerException apiServerException = (ApiServerException) exc;
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg != null && errorMsg.length() != 0) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, apiServerException.getErrorMsg(), null, null, 0, false, null, false, 252, null);
                    return;
                } else {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f1170f7), null, null, 0, false, null, false, 252, null);
                    return;
                }
            }
            return;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f1170f7), null, null, 0, false, null, false, 252, null);
    }

    @Override // X.InterfaceC19417010r7
    public final void pF(RunnableC19416910r6 completeRunnable, String enterMethod) {
        C1162604Zx c1162604Zx;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(completeRunnable, "completeRunnable");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (Intrinsics.areEqual(enterMethod, "back_press") && (c1162604Zx = this.d) != null && (mutableLiveData = c1162604Zx.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        if (this.y) {
            this.l = completeRunnable;
            return;
        }
        if (this.w) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
                duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11772f, new ALambdaS614S0200000_38(this, completeRunnable, 4));
                duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f112572, new ALambdaS588S0200000_12(this, completeRunnable, 24));
                duxAlertDialogBuilder.title(R.string.__res_0x7f117069);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                return;
            }
            return;
        }
        uV(completeRunnable);
    }

    @Override // X.InterfaceC19410810q7
    public final void UI(Scene scene, List views) {
        C19417210r9 c19417210r9;
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == Scene.ALL_FUNCTION_LAYOUT_DISPLAY) {
            C19417210r9 c19417210r92 = this.g;
            if (c19417210r92 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : views) {
                    if (((Pair) obj).getSecond() instanceof AbstractC19412610qP) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Object first = pair.getFirst();
                    Object second = pair.getSecond();
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.cardentry.BaseCardEntryView");
                    arrayList2.add(TuplesKt.to(first, second));
                }
                ((ArrayList) c19417210r92.a).clear();
                ((ArrayList) c19417210r92.a).addAll(arrayList2);
                c19417210r92.LLLLJI(arrayList2, c19417210r92.b, c19417210r92.c);
                return;
            }
            return;
        }
        if (scene == Scene.ALL_FUNCTION_LAYOUT_NOT_DISPLAY && (c19417210r9 = this.g) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : views) {
                if (((Pair) obj2).getSecond() instanceof AbstractC19412610qP) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                Object first2 = pair2.getFirst();
                Object second2 = pair2.getSecond();
                Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.cardentry.BaseCardEntryView");
                arrayList4.add(TuplesKt.to(first2, second2));
            }
            ((ArrayList) c19417210r9.b).clear();
            ((ArrayList) c19417210r9.b).addAll(arrayList4);
            c19417210r9.LLLLJI(c19417210r9.a, arrayList4, c19417210r9.c);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        boolean z;
        String string2;
        MutableLiveData<Boolean> mutableLiveData;
        C1162604Zx c1162604Zx;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (C1162604Zx) ViewModelProviders.of(this).get(C1162604Zx.class);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_method")) == null) {
            string = "";
        }
        this.x = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("editable");
        } else {
            z = false;
        }
        this.u = z;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("entrance_type")) == null) {
            string2 = "";
        }
        this.B = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string3 = arguments4.getString("entrance_sub_type")) != null) {
            str = string3;
        }
        this.C = str;
        if (this.u && (c1162604Zx = this.d) != null) {
            c1162604Zx.a.setValue(Boolean.TRUE);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.f11794m = new C19415610qt(fragmentActivityRequireActivity);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.manage_btn);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ViewExtensionsKt.LJIIIIZZ(view_$_findCachedViewById);
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        DefaultAccountFlavorService.LIZ().isCurrentAppCallOnAdapted();
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            ViewExtensionsKt.LJII(view_$_findCachedViewById);
            callResult2.value = r1;
        }
        callScope.getCallResult();
        ViewExtensionFunctionsKt.onDebounceClick(500L, view_$_findCachedViewById, new ALambdaS922S0100000_38(this, 643));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.f9h);
        recyclerView.setItemAnimator(new C2187501Acb());
        ALambdaS511S0200000_38 aLambdaS511S0200000_38 = new ALambdaS511S0200000_38(recyclerView, this, 105);
        C19413510qY c19413510qY = new C19413510qY();
        aLambdaS511S0200000_38.invoke(c19413510qY);
        C19417210r9 c19417210r9 = new C19417210r9(c19413510qY);
        this.g = c19417210r9;
        recyclerView.setAdapter(c19417210r9);
        _$_findCachedViewById(R.id.jo__res_0x7f0a4232).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10qM
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v9, types: [X.10qV, androidx.recyclerview.widget.RecyclerView$ItemDecoration] */
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                View view3;
                int i9;
                int iRoundToInt;
                int i10;
                final C19413110qU c19413110qU;
                int marginEnd;
                int marginEnd2;
                if (i3 - i == 0) {
                    return;
                }
                if (i != i5 || i3 != i7) {
                    final CardEntryFunctionManagePage cardEntryFunctionManagePage = this.a;
                    int iWV = cardEntryFunctionManagePage.wV();
                    View view_$_findCachedViewById2 = cardEntryFunctionManagePage._$_findCachedViewById(R.id.f9h);
                    Object parent = view_$_findCachedViewById2.getParent();
                    if (parent instanceof View) {
                        view3 = (View) parent;
                    } else {
                        view3 = null;
                    }
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iWV, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (view3 != null) {
                        int width = view3.getWidth();
                        ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById2.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginEnd = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams);
                        } else {
                            marginEnd = 0;
                        }
                        int i11 = width - marginEnd;
                        ViewGroup.LayoutParams layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginEnd2 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
                        } else {
                            marginEnd2 = 0;
                        }
                        i9 = i11 - marginEnd2;
                    } else {
                        i9 = 0;
                    }
                    if (i9 <= iRoundToInt2) {
                        c19413110qU = new C19413110qU(0, 4, 0);
                    } else {
                        float f = 6;
                        int iRoundToInt3 = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i9) / (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt2);
                        float f2 = 47;
                        int iCeil = (int) Math.ceil(((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i9) * 1.0d) / (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt2));
                        int iMax = Math.max(iRoundToInt3, 1);
                        if (iCeil > iRoundToInt3) {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            i10 = (i9 - (iRoundToInt2 * iMax)) - ((iMax - 1) * iRoundToInt);
                        } else {
                            iRoundToInt = 0;
                            i10 = 0;
                        }
                        c19413110qU = new C19413110qU(iRoundToInt, iMax, i10);
                    }
                    cardEntryFunctionManagePage._$_findCachedViewById(R.id.f9h).setPadding(0, 0, c19413110qU.LIZJ, 0);
                    RecyclerView recyclerView2 = (RecyclerView) cardEntryFunctionManagePage._$_findCachedViewById(R.id.f9h);
                    GridLayoutManager gridLayoutManager = new GridLayoutManager(cardEntryFunctionManagePage.getContext(), c19413110qU.LIZIZ);
                    gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10qX
                        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                        public final int getSpanSize(int i12) {
                            C19417210r9 c19417210r92 = cardEntryFunctionManagePage.g;
                            if ((c19417210r92 instanceof InterfaceC19416810r5) && c19417210r92 != null) {
                                return c19417210r92.LJJZZIII(i12, c19413110qU.LIZIZ);
                            }
                            return 1;
                        }
                    });
                    recyclerView2.setLayoutManager(gridLayoutManager);
                    C19417210r9 c19417210r92 = cardEntryFunctionManagePage.g;
                    if (c19417210r92 != null) {
                        C19413210qV c19413210qV = cardEntryFunctionManagePage.h;
                        if (c19413210qV != null) {
                            ((RecyclerView) cardEntryFunctionManagePage._$_findCachedViewById(R.id.f9h)).removeItemDecoration(c19413210qV);
                        }
                        ?? r12 = new RecyclerView.ItemDecoration(c19417210r92, iWV, c19413110qU) { // from class: X.10qV
                            public final InterfaceC19416210qz a;
                            public final int b;
                            public final C19413110qU c;

                            {
                                Intrinsics.checkNotNullParameter(c19417210r92, "itemColumnGetter");
                                Intrinsics.checkNotNullParameter(c19413110qU, "layoutInfo");
                                this.a = c19417210r92;
                                this.b = iWV;
                                this.c = c19413110qU;
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent2, RecyclerView.State state) {
                                int iRoundToInt4;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view4, "view");
                                Intrinsics.checkNotNullParameter(parent2, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                super.getItemOffsets(outRect, view4, parent2, state);
                                C19413110qU c19413110qU2 = this.c;
                                int i12 = c19413110qU2.LIZIZ;
                                if (c19413110qU2.LIZ == 0) {
                                    iRoundToInt4 = parent2.getMeasuredWidth();
                                } else {
                                    iRoundToInt4 = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * i12) + ((i12 - 1) * this.c.LIZ);
                                }
                                int iLJJLIIIJ = this.a.LJJLIIIJ(parent2.getChildAdapterPosition(view4));
                                if (iLJJLIIIJ == -1) {
                                    return;
                                }
                                int iRoundToInt5 = (iRoundToInt4 - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * i12)) / (i12 - 1);
                                outRect.left = (iLJJLIIIJ * iRoundToInt5) / i12;
                                outRect.right = iRoundToInt5 - (((iLJJLIIIJ + 1) * iRoundToInt5) / i12);
                            }
                        };
                        cardEntryFunctionManagePage.h = r12;
                        ((RecyclerView) cardEntryFunctionManagePage._$_findCachedViewById(R.id.f9h)).addItemDecoration(r12);
                    }
                }
            }
        });
        C1162604Zx c1162604Zx2 = this.d;
        if (c1162604Zx2 != null && (mutableLiveData = c1162604Zx2.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C511250Jua(new ALambdaS922S0100000_38(this, 644)));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            CardEntryManagerV2 cardEntryManagerV2 = new CardEntryManagerV2(Page.ALL_FUNCTION);
            Intrinsics.checkNotNull(curUser);
            cardEntryManagerV2.LJIIIZ(curUser, activity, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("param_current_page", "my_function"), TuplesKt.to("entrance_type", this.B), TuplesKt.to("entrance_sub_type", this.C)));
            cardEntryManagerV2.LIZ(this, Scene.ALL_FUNCTION_LAYOUT_DISPLAY);
            cardEntryManagerV2.LIZ(this, Scene.ALL_FUNCTION_LAYOUT_NOT_DISPLAY);
            this.f = cardEntryManagerV2;
        }
        ((UserPresenter) this.k.getValue()).bindView(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a9f, viewGroup, false);
    }

    @Override // X.InterfaceC19410810q7
    public final IProfileCardEntryView Ht(String cardId, Scene scene, int i) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ALambdaS26S1101000_38 aLambdaS26S1101000_38 = new ALambdaS26S1101000_38(this, i, cardId, 1);
        C19410610q5 c19410610q5 = new C19410610q5();
        aLambdaS26S1101000_38.invoke(c19410610q5);
        C19409510pu c19409510pu = new C19409510pu(c19410610q5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c19409510pu, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, wV(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2));
        return c19409510pu;
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        ExpandCardInfo expandCardInfo;
        CardEntriesInfoV3 functionInfo;
        List<Integer> listLLLLIL;
        Drawable drawable;
        C1162604Zx c1162604Zx = this.d;
        if (c1162604Zx != null) {
            c1162604Zx.a.setValue(Boolean.FALSE);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (drawable = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f082b8f)) != null) {
            DrawableCompat.wrap(drawable);
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060096));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, getString(R.string.__res_0x7f11776e), drawable, null, 0, false, null, false, 248, null);
        }
        this.w = false;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (expandCardInfo = curUser.cardEntriesInfoV3) != null && (functionInfo = expandCardInfo.getFunctionInfo()) != null) {
            C19417210r9 c19417210r9 = this.g;
            if (c19417210r9 != null) {
                listLLLLIL = c19417210r9.LLLLIL();
            } else {
                listLLLLIL = null;
            }
            functionInfo.setDisplayCardIdList(listLLLLIL);
        }
        Runnable runnable = this.l;
        if (runnable != null) {
            runnable.run();
        } else {
            CardEntryManagerV2 cardEntryManagerV2 = this.f;
            if (cardEntryManagerV2 != null) {
                Intrinsics.checkNotNull(curUser);
                cardEntryManagerV2.LJIIJJI(curUser);
            }
        }
        AccountProxyService.userService().updateCurUser(curUser, "card_entry_function_edit");
    }
}
