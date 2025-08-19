package com.ss.android.ugc.aweme.profile.cardentry.cardmanage;

import X.AbstractC19412610qP;
import X.C108Q;
import X.C10IR;
import X.C10RI;
import X.C192333106e;
import X.C19409310ps;
import X.C19412910qS;
import X.C19413610qZ;
import X.C19417310rA;
import X.C2187501Acb;
import X.C511260Jub;
import X.InterfaceC19410810q7;
import X.InterfaceC19416410r1;
import X.InterfaceC19417010r7;
import X.RunnableC19416910r6;
import Y.ASListenerS26S0100000_38;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.services.IFansManagerService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryControlTip;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryControlTipHelper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Page;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.preview.ProfilePreviewPage$initCardEntries$lm$1;
import com.ss.android.ugc.aweme.profile.flavor.DefaultAccountFlavorService;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.CardEntryControlsTipsInfo;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseDefaultImpl;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS614S0200000_38;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class CardEntryServiceManagePage extends Fragment implements InterfaceC19410810q7, InterfaceC19417010r7, C108Q {
    public C10IR d;
    public CardEntryManagerV2 f;
    public C19417310rA g;
    public C19417310rA h;
    public Runnable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11796m;
    public PandaEventViewModel.PageVisibleChangedEvent n;
    public boolean o;
    public boolean p;
    public InterfaceC19416410r1 q;
    public InterfaceC19416410r1 r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11797t;
    public PopupToast u;
    public boolean v;
    public String w;
    public String x;
    public RecyclerView y;
    public CardEntryControlTipHelper z;
    public Map<Integer, View> c = new LinkedHashMap();
    public final ItemTouchHelper e = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0BRC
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
            return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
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

        /* JADX WARN: Removed duplicated region for block: B:22:0x00b0  */
        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onChildDraw(android.graphics.Canvas r18, androidx.recyclerview.widget.RecyclerView r19, androidx.recyclerview.widget.RecyclerView.ViewHolder r20, float r21, float r22, int r23, boolean r24) {
            /*
                r17 = this;
                java.lang.String r0 = "c"
                r10 = r18
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "recyclerView"
                r11 = r19
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.lang.String r0 = "viewHolder"
                r12 = r20
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                r1 = 2
                int[] r0 = new int[r1]
                int[] r2 = new int[r1]
                android.graphics.Rect r6 = new android.graphics.Rect
                r6.<init>()
                android.graphics.Rect r7 = new android.graphics.Rect
                r7.<init>()
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r11, r0)
                r4 = 0
                r1 = r0[r4]
                r6.left = r1
                int r0 = r11.getMeasuredWidth()
                int r1 = r1 + r0
                int r0 = r11.getPaddingEnd()
                int r1 = r1 - r0
                r6.right = r1
                android.view.View r0 = r12.itemView
                r1 = 0
                r0.setTranslationX(r1)
                android.view.View r0 = r12.itemView
                r0.setTranslationY(r1)
                android.view.View r0 = r12.itemView
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r2)
                r1 = r2[r4]
                r7.left = r1
                android.view.View r0 = r12.itemView
                int r0 = r0.getMeasuredWidth()
                int r1 = r1 + r0
                r7.right = r1
                r8 = -1
                boolean r0 = r11.canScrollHorizontally(r8)
                r5 = r21
                if (r0 != 0) goto Lb0
                int r0 = r12.getAdapterPosition()
                if (r0 != 0) goto Lb0
                int r9 = r7.left
                float r2 = (float) r9
                float r2 = r2 + r5
                int r1 = r6.left
                float r0 = (float) r1
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 >= 0) goto Lb0
                double r2 = (double) r5
                int r1 = r1 - r9
                double r0 = (double) r1
                double r0 = java.lang.Math.max(r2, r0)
                float r13 = (float) r0
            L77:
                r2 = 1
                boolean r1 = r11.canScrollHorizontally(r2)
                androidx.recyclerview.widget.RecyclerView$Adapter r0 = r11.getAdapter()
                if (r0 == 0) goto L86
                int r4 = r0.getItemCount()
            L86:
                int r4 = r4 - r2
                if (r1 != 0) goto La4
                if (r4 == r8) goto La4
                int r0 = r12.getAdapterPosition()
                if (r0 != r4) goto La4
                int r4 = r7.right
                float r2 = (float) r4
                float r2 = r2 + r5
                int r1 = r6.right
                float r0 = (float) r1
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 <= 0) goto La4
                double r2 = (double) r5
                int r1 = r1 - r4
                double r0 = (double) r1
                double r0 = java.lang.Math.min(r2, r0)
                float r13 = (float) r0
            La4:
                r16 = r24
                r15 = r23
                r14 = r22
                r9 = r17
                super.onChildDraw(r10, r11, r12, r13, r14, r15, r16)
                return
            Lb0:
                r13 = r5
                goto L77
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0BRC.onChildDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder, float, float, int, boolean):void");
        }
    });
    public final IProfileCardEntryView.CardAppearance j = new IProfileCardEntryView.CardAppearance(IProfileCardEntryView.CardAppearance.CardShowingPage.MY_PROFILE, IProfileCardEntryView.CardAppearance.CardShowingArea.SERVICE, IProfileCardEntryView.CardAppearance.CardShowingStyle.LEGACY, IProfileCardEntryView.CardAppearance.CurrentPage.ALL_SERVICE);
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(512));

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
                wV(pageVisibleChangedEvent);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.o) {
            this.p = true;
        }
        if (getUserVisibleHint()) {
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = PandaEventViewModel.PageVisibleChangedEvent.show_by_page;
            this.n = pageVisibleChangedEvent;
            if (pageVisibleChangedEvent != null) {
                wV(pageVisibleChangedEvent);
            }
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void Kq() {
        Context context = getContext();
        if (context != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("最多支持添加");
            sb.append(4);
            sb.append((char) 20010);
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, StringBuilderCache.release(sb), null, null, 0, false, null, false, 252, null);
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void tJ(boolean z) {
        this.f11796m = z;
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
        this.f11797t = false;
        PopupToast popupToast = this.u;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
    }

    public final void vV(boolean z) {
        C19417310rA c19417310rA;
        if (!z && ((c19417310rA = this.h) == null || c19417310rA.getItemCount() == 0)) {
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.sa4));
        } else {
            ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.sa4));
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
        C10IR c10ir = this.d;
        if (c10ir != null) {
            c10ir.a.setValue(Boolean.FALSE);
        }
        runnable.run();
        this.f11796m = false;
    }

    public final void xV(Runnable runnable) {
        List<Integer> listLLLLIL;
        this.l = runnable;
        this.f11797t = true;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.u = C19412910qS.LJI(contextRequireContext);
        UserPresenter userPresenter = (UserPresenter) this.k.getValue();
        C19417310rA c19417310rA = this.g;
        List<Integer> listLLLLIL2 = null;
        if (c19417310rA != null) {
            listLLLLIL = c19417310rA.LLLLIL();
        } else {
            listLLLLIL = null;
        }
        String strLIZIZ = C19412910qS.LIZIZ(listLLLLIL);
        C19417310rA c19417310rA2 = this.h;
        if (c19417310rA2 != null) {
            listLLLLIL2 = c19417310rA2.LLLLIL();
        }
        userPresenter.updateOtherDisplayCardEntries(strLIZIZ, C19412910qS.LIZIZ(listLLLLIL2));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        LinearLayoutManager linearLayoutManager2;
        super.setUserVisibleHint(z);
        if (!this.o) {
            if (z) {
                this.p = true;
                this.n = PandaEventViewModel.PageVisibleChangedEvent.show_by_swip;
            }
            this.n = PandaEventViewModel.PageVisibleChangedEvent.hide_by_swip;
        } else if (z) {
            this.n = PandaEventViewModel.PageVisibleChangedEvent.show_by_swip;
        } else {
            this.n = PandaEventViewModel.PageVisibleChangedEvent.hide_by_swip;
        }
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = this.n;
        if (pageVisibleChangedEvent != null) {
            wV(pageVisibleChangedEvent);
        }
        InterfaceC19416410r1 interfaceC19416410r1 = this.q;
        if (interfaceC19416410r1 != null) {
            RecyclerView recyclerView = this.y;
            RecyclerView.LayoutManager layoutManager2 = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            int iFindLastVisibleItemPosition = -1;
            if (linearLayoutManager != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            RecyclerView recyclerView2 = this.y;
            if (recyclerView2 != null) {
                layoutManager2 = recyclerView2.getLayoutManager();
            }
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            }
            interfaceC19416410r1.LIZ(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wV(PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent) {
        CardEntryControlTipHelper cardEntryControlTipHelper;
        CardEntryControlsTipsInfo cardEntryControlsTipsInfo;
        int iAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        if (!this.p) {
            return;
        }
        CardEntryManagerV2 cardEntryManagerV2 = this.f;
        int iAreEqual2 = 0;
        iAreEqual2 = 0;
        if (cardEntryManagerV2 != null) {
            cardEntryManagerV2.LIZLLL(Event.PAGE_VISIBLE_CHANGE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_visible", Boolean.valueOf(pageVisibleChangedEvent.isVisible())), TuplesKt.to("change_type", Integer.valueOf(pageVisibleChangedEvent.pageChangeBySwipOrPage))));
        }
        C19417310rA c19417310rA = this.g;
        C19417310rA c19417310rA2 = this.h;
        String str = "";
        if (pageVisibleChangedEvent.isVisible() && c19417310rA != null && c19417310rA2 != null && !this.v) {
            this.v = true;
            List<Integer> listLLLLIL = c19417310rA.LLLLIL();
            String str2 = this.s;
            if (str2 == null) {
                str2 = "";
            }
            String strLIZIZ = C19412910qS.LIZIZ(listLLLLIL);
            int size = ((ArrayList) listLLLLIL).size();
            C10IR c10ir = this.d;
            if (c10ir != null && (mutableLiveData2 = c10ir.a) != null) {
                iAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            C19412910qS.LIZLLL(size, iAreEqual, "my_service", str2, "show", strLIZIZ);
            List<Integer> listLLLLIL2 = c19417310rA2.LLLLIL();
            String str3 = this.s;
            if (str3 == null) {
                str3 = "";
            }
            String strLIZIZ2 = C19412910qS.LIZIZ(listLLLLIL2);
            int size2 = ((ArrayList) listLLLLIL2).size();
            C10IR c10ir2 = this.d;
            if (c10ir2 != null && (mutableLiveData = c10ir2.a) != null) {
                iAreEqual2 = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            }
            C19412910qS.LIZLLL(size2, iAreEqual2, "my_service", str3, "hide", strLIZIZ2);
        }
        if (pageVisibleChangedEvent.isVisible() && (cardEntryControlTipHelper = this.z) != null && (cardEntryControlsTipsInfo = cardEntryControlTipHelper.LIZIZ.getCardEntryControlsTipsInfo()) != null) {
            String uid = cardEntryControlTipHelper.LIZIZ.getUid();
            if (uid != null) {
                str = uid;
            }
            CardEntryControlTipHelper.LIZ(cardEntryControlsTipsInfo, str, "show");
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void Sx(C19409310ps visibleChangeListener, Scene scene) {
        Intrinsics.checkNotNullParameter(visibleChangeListener, "visibleChangeListener");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == Scene.ALL_SERVICE_LAYOUT_DISPLAY) {
            this.q = visibleChangeListener;
        }
        if (scene == Scene.ALL_SERVICE_LAYOUT_NOT_DISPLAY) {
            this.r = visibleChangeListener;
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
            if (!TwiceVerifyManager.LIZIZ().LIZ(activity, exc, new SingleObserver<String>() { // from class: X.05ef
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
        C10IR c10ir;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(completeRunnable, "completeRunnable");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (Intrinsics.areEqual(enterMethod, "back_press") && (c10ir = this.d) != null && (mutableLiveData = c10ir.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        if (this.f11797t) {
            this.l = completeRunnable;
            return;
        }
        if (this.f11796m) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
                duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11772f, new ALambdaS614S0200000_38(this, completeRunnable, 5));
                duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f112572, new ALambdaS588S0200000_12(this, completeRunnable, 25));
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
        C19417310rA c19417310rA;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        List<CardEntry> defaultOrderCards;
        CardEntriesInfoV3 serviceInfo;
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(scene, "scene");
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
        if (scene == Scene.ALL_SERVICE_LAYOUT_DISPLAY) {
            C19417310rA c19417310rA2 = this.g;
            if (c19417310rA2 != null) {
                c19417310rA2.LLLLLIL(arrayList2);
            }
            ExpandCardInfo expandCardInfo = AccountProxyService.userService().getCurUser().cardEntriesInfoV3;
            if (expandCardInfo != null && (serviceInfo = expandCardInfo.getServiceInfo()) != null) {
                defaultOrderCards = serviceInfo.getDefaultOrderCards();
            } else {
                defaultOrderCards = null;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(views, 10));
            Iterator it2 = views.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Integer.valueOf(((Number) ((Pair) it2.next()).getFirst()).intValue()));
            }
            List<CardEntry> data = C10RI.LIZJ(defaultOrderCards, arrayList3);
            C10IR c10ir = this.d;
            if (c10ir != null) {
                Intrinsics.checkNotNullParameter(data, "data");
                c10ir.b.setValue(data);
            }
        } else if (scene == Scene.ALL_SERVICE_LAYOUT_NOT_DISPLAY && (c19417310rA = this.h) != null) {
            c19417310rA.LLLLLIL(arrayList2);
        }
        C10IR c10ir2 = this.d;
        if (c10ir2 != null && (mutableLiveData = c10ir2.a) != null && (value = mutableLiveData.getValue()) != null) {
            vV(value.booleanValue());
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlin.Unit] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        boolean z;
        RecyclerView recyclerView;
        MutableLiveData<Boolean> mutableLiveData;
        C10IR c10ir;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (C10IR) ViewModelProviders.of(this).get(C10IR.class);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_method")) == null) {
            string = "";
        }
        this.s = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("entrance_type")) == null) {
            string2 = "";
        }
        this.w = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("entrance_sub_type")) != null) {
            str = string3;
        }
        this.x = str;
        CardEntryControlTip cardEntryControlTip = (CardEntryControlTip) _$_findCachedViewById(R.id.uv8);
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        CardEntryControlTipHelper cardEntryControlTipHelper = new CardEntryControlTipHelper(cardEntryControlTip, curUser);
        this.z = cardEntryControlTipHelper;
        cardEntryControlTipHelper.LIZIZ();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.uho, new Fragment() { // from class: X.10IP
            public Map<Integer, View> c = new LinkedHashMap();
            public C10IR d;

            @Override // androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                this.c.clear();
            }

            public final View _$_findCachedViewById(int i) {
                if (this.c == null) {
                    this.c = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    View view2 = getView();
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i)) != null) {
                        this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v3, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.profile.cardentry.cardmanage.preview.ProfilePreviewPage$initCardEntries$lm$1] */
            @Override // androidx.fragment.app.Fragment
            public final void onViewCreated(View view2, Bundle bundle2) {
                C10IR c10ir2;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                UrlModel cover;
                String string4;
                CharSequence charSequenceLIZ;
                String string5;
                String string6;
                String followerCountStr;
                boolean z2;
                Spannable spannableLIZIZ;
                String string7;
                boolean z3;
                Drawable drawableLJIIJJI;
                Drawable drawableLJIIJJI2;
                MutableLiveData<C0BRV> mutableLiveData2;
                MutableLiveData<List<CardEntry>> mutableLiveData3;
                Video video;
                Intrinsics.checkNotNullParameter(view2, "view");
                super.onViewCreated(view2, bundle2);
                Fragment parentFragment = getParentFragment();
                if (parentFragment != null) {
                    c10ir2 = (C10IR) ViewModelProviders.of(parentFragment).get(C10IR.class);
                } else {
                    c10ir2 = null;
                }
                this.d = c10ir2;
                User curUser2 = AccountProxyService.userService().getCurUser();
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.hte);
                if (ProfileDarkBgExp.LIZJ) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060004);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary);
                }
                view_$_findCachedViewById.setBackground(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                Intrinsics.checkNotNull(curUser2);
                UrlModel urlModelLIZIZ = C0W3D.LIZIZ(curUser2);
                boolean z4 = true;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                ((SmartAvatarBorderView) _$_findCachedViewById(R.id.an7)).setBorderWidth(1);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZIZ));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
                lightenImageRequestBuilderLoad.resize(iRoundToInt, iRoundToInt);
                lightenImageRequestBuilderLoad.callerId("ProfilePreviewPage");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.into((ISmartImageView) _$_findCachedViewById(R.id.an7));
                lightenImageRequestBuilderLoad.display();
                Aweme awemeLJIIJ = C10RI.LJIIJ(curUser2);
                if (awemeLJIIJ == null || (video = awemeLJIIJ.getVideo()) == null || (cover = video.getCover()) == null) {
                    List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(curUser2);
                    if (listLIZIZ != null) {
                        cover = (UrlModel) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0);
                    } else {
                        cover = null;
                    }
                }
                _$_findCachedViewById(R.id.fb__res_0x7f0a270d).setBackground(new C19285910Qk(C19297110Us.LIZLLL(0, curUser2), 0.0f));
                ColorDrawable colorDrawable = new ColorDrawable(C19297110Us.LIZ());
                LayoutParamExtensionsKt.LIZLLL(_$_findCachedViewById(R.id.fb_), (int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 9.0f) / 16));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(cover));
                lightenImageRequestBuilderLoad2.LJIIZILJ = colorDrawable;
                lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad2.LIZJ();
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.LIZLLL(C10K4.LIZ(700));
                lightenImageRequestBuilderLoad2.into((ISmartImageView) _$_findCachedViewById(R.id.fb_));
                lightenImageRequestBuilderLoad2.display();
                ((TextView) _$_findCachedViewById(R.id.osw)).setText(UserNameUtils.LIZIZ(curUser2, "profile"));
                String strLIZLLL = C10W6.LIZLLL(curUser2);
                if (TextUtils.isEmpty(strLIZLLL)) {
                    ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.gce));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        string4 = activity.getString(R.string.__res_0x7f113a77);
                    } else {
                        string4 = null;
                    }
                    sb.append(string4);
                    sb.append(strLIZLLL);
                    ((TextView) _$_findCachedViewById(R.id.gce)).setText(StringBuilderCache.release(sb));
                    float f = 12;
                    Drawable drawableLIZLLL = PandaViewUtils.LIZLLL(getActivity(), R.drawable.__res_0x7f08506b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060097), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    TextView textView = (TextView) _$_findCachedViewById(R.id.gce);
                    if (textView != null) {
                        textView.setCompoundDrawables(null, null, drawableLIZLLL, null);
                    }
                }
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.or__res_0x7f0a62a5);
                String totalFavoritedStr = curUser2.getTotalFavoritedStr();
                if (totalFavoritedStr != null && totalFavoritedStr.length() != 0) {
                    C10IS.LIZ.getClass();
                    charSequenceLIZ = C10IS.LIZIZ(totalFavoritedStr);
                } else {
                    C10IS c10is = C10IS.LIZ;
                    long totalFavorited = curUser2.getTotalFavorited();
                    c10is.getClass();
                    charSequenceLIZ = C10IS.LIZ(totalFavorited);
                }
                textView2.setText(charSequenceLIZ);
                TextView textView3 = (TextView) _$_findCachedViewById(R.id.osc);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    string5 = activity2.getString(R.string.__res_0x7f1131d3);
                } else {
                    string5 = null;
                }
                textView3.setText(string5);
                TextView textView4 = (TextView) _$_findCachedViewById(R.id.jc7);
                C10IS c10is2 = C10IS.LIZ;
                long followingCount = curUser2.getFollowingCount();
                c10is2.getClass();
                textView4.setText(C10IS.LIZ(followingCount));
                TextView textView5 = (TextView) _$_findCachedViewById(R.id.jel);
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    string6 = activity3.getString(R.string.__res_0x7f1132b1);
                } else {
                    string6 = null;
                }
                textView5.setText(string6);
                TextView textView6 = (TextView) _$_findCachedViewById(R.id.je7);
                if (C192241102q.LIZJ(curUser2)) {
                    followerCountStr = curUser2.getFansCountStr();
                } else {
                    followerCountStr = curUser2.getFollowerCountStr();
                }
                if (followerCountStr != null && followerCountStr.length() != 0) {
                    spannableLIZIZ = C10IS.LIZIZ(followerCountStr);
                } else {
                    int iLJIIIZ = C10RI.LJIIIZ(curUser2);
                    IFansManagerService iFansManagerServiceLJJIFFI = C19471010zp.LIZIZ.LJJIFFI();
                    long j = iLJIIIZ;
                    String uid = curUser2.getUid();
                    if (!LargeFontModeService.LIZ().inFeatureListExperimentGroups() && !C10HS.LIZ()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    spannableLIZIZ = C10IS.LIZIZ(iFansManagerServiceLJJIFFI.getDisplayFansCount(j, uid, z2));
                }
                textView6.setText(spannableLIZIZ);
                TextView textView7 = (TextView) _$_findCachedViewById(R.id.je8);
                FragmentActivity activity4 = getActivity();
                if (activity4 != null) {
                    string7 = activity4.getString(R.string.__res_0x7f1132a4);
                } else {
                    string7 = null;
                }
                textView7.setText(string7);
                String signature = curUser2.getSignature();
                if (signature != null && signature.length() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.ybv));
                } else {
                    ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.ybv));
                    ((ProfileSignatureView) _$_findCachedViewById(R.id.ybv)).LJJIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    ProfileSignatureView profileSignatureView = (ProfileSignatureView) _$_findCachedViewById(R.id.ybv);
                    String signature2 = curUser2.getSignature();
                    List<TextExtraStruct> signatureExtraList = curUser2.getSignatureExtraList();
                    if (signatureExtraList == null) {
                        signatureExtraList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    profileSignatureView.LJJIIJZLJL(signature2, signatureExtraList);
                }
                final C192331106c c192331106c = new C192331106c();
                ((RecyclerView) _$_findCachedViewById(R.id.c4q)).setAdapter(c192331106c);
                ?? r8 = new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.profile.cardentry.cardmanage.preview.ProfilePreviewPage$initCardEntries$lm$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager
                    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
                        float f2 = CameraPositionSearchWaitTime.DEFAULT;
                        extraLayoutSpace[0] = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        extraLayoutSpace[1] = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                };
                ((RecyclerView) _$_findCachedViewById(R.id.c4q)).setLayoutManager(r8);
                ((RecyclerView) _$_findCachedViewById(R.id.c4q)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ta
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view3, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view3);
                        if (childAdapterPosition == 0) {
                            outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        if (childAdapterPosition == c192331106c.getItemCount() - 1) {
                            outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                });
                C10IR c10ir3 = this.d;
                if (c10ir3 != null && (mutableLiveData3 = c10ir3.b) != null) {
                    mutableLiveData3.observe(getViewLifecycleOwner(), new C864503Jg(new ALambdaS922S0100000_38(c192331106c, 649)));
                }
                C10IR c10ir4 = this.d;
                if (c10ir4 != null && (mutableLiveData2 = c10ir4.c) != null) {
                    mutableLiveData2.observe(getViewLifecycleOwner(), new C864503Jg(new ALambdaS890S0100000_6((ProfilePreviewPage$initCardEntries$lm$1) r8, 701)));
                }
                Drawable drawable = ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f085019);
                if (drawable != null) {
                    float f2 = 11;
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ((AppCompatTextView) _$_findCachedViewById(R.id.uvy)).setCompoundDrawables(drawable, null, null, null);
                if (!C192374107t.LIZLLL(curUser2) && ((!SettingsManager.getInstance().getBooleanValue("blocked_by_biz_account_opt", true) || !curUser2.isBusinessAccount()) && (!ProfileEnterpriseDefaultImpl.LJFF().LJ(curUser2, "Employee") || !SettingsManager.getInstance().getBooleanValue("is_enable_employee_chat_button", false)))) {
                    z4 = false;
                }
                if (z4) {
                    ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.uvz));
                } else {
                    ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.uvz));
                }
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.uvv);
                Lazy lazy = PandaViewUtils.LIZ;
                view_$_findCachedViewById2.setBackground(PandaViewUtils.LJIIJJI(3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060156)));
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.uvz);
                if (TiktokSkinHelper.isNightMode()) {
                    drawableLJIIJJI = PandaViewUtils.LJIIJJI(3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                } else {
                    drawableLJIIJJI = PandaViewUtils.LJIIJJI(3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0f161823"));
                }
                view_$_findCachedViewById3.setBackground(drawableLJIIJJI);
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.uvt);
                if (TiktokSkinHelper.isNightMode()) {
                    drawableLJIIJJI2 = PandaViewUtils.LJIIJJI(3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                } else {
                    drawableLJIIJJI2 = PandaViewUtils.LJIIJJI(3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0f161823"));
                }
                view_$_findCachedViewById4.setBackground(drawableLJIIJJI2);
            }

            @Override // androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2abb, viewGroup, false);
            }
        });
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z = arguments4.getBoolean("editable");
        } else {
            z = false;
        }
        this.o = z;
        if (z && (c10ir = this.d) != null) {
            c10ir.a.setValue(Boolean.TRUE);
        }
        C10IR c10ir2 = this.d;
        if (c10ir2 != null && (mutableLiveData = c10ir2.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C511260Jub(new ALambdaS922S0100000_38(this, 648)));
        }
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
        ViewExtensionFunctionsKt.onDebounceClick(500L, view_$_findCachedViewById, new ALambdaS922S0100000_38(this, 646));
        View view2 = getView();
        if (view2 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f9i);
        } else {
            recyclerView = null;
        }
        this.y = recyclerView;
        ((RecyclerView) _$_findCachedViewById(R.id.f9i)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.f9i)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rg
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view3, parent, state);
                if (parent.getChildAdapterPosition(view3) > 0) {
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.f9i)).setItemAnimator(new C2187501Acb());
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.f9i);
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 645);
        C19413610qZ c19413610qZ = new C19413610qZ();
        aLambdaS922S0100000_38.invoke(c19413610qZ);
        C19417310rA c19417310rA = new C19417310rA(c19413610qZ);
        this.g = c19417310rA;
        recyclerView2.setAdapter(c19417310rA);
        ((RecyclerView) _$_findCachedViewById(R.id.f9i)).addOnScrollListener(new ASListenerS26S0100000_38(this, 11));
        ((RecyclerView) _$_findCachedViewById(R.id.sap)).addOnScrollListener(new ASListenerS26S0100000_38(this, 12));
        ((RecyclerView) _$_findCachedViewById(R.id.sap)).setItemAnimator(new C2187501Acb());
        ((RecyclerView) _$_findCachedViewById(R.id.sap)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.sap)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rh
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view3, parent, state);
                if (parent.getChildAdapterPosition(view3) > 0) {
                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        });
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.sap);
        ALambdaS922S0100000_38 aLambdaS922S0100000_382 = new ALambdaS922S0100000_38(this, 647);
        C19413610qZ c19413610qZ2 = new C19413610qZ();
        aLambdaS922S0100000_382.invoke(c19413610qZ2);
        C19417310rA c19417310rA2 = new C19417310rA(c19413610qZ2);
        this.h = c19417310rA2;
        recyclerView3.setAdapter(c19417310rA2);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            User curUser2 = AccountProxyService.userService().getCurUser();
            CardEntryManagerV2 cardEntryManagerV2 = new CardEntryManagerV2(Page.ALL_SERVICE);
            Intrinsics.checkNotNull(curUser2);
            cardEntryManagerV2.LJIIIZ(curUser2, activity, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("param_current_page", "my_service"), TuplesKt.to("entrance_type", this.w), TuplesKt.to("entrance_sub_type", this.x)));
            cardEntryManagerV2.LIZ(this, Scene.ALL_SERVICE_LAYOUT_DISPLAY);
            cardEntryManagerV2.LIZ(this, Scene.ALL_SERVICE_LAYOUT_NOT_DISPLAY);
            this.f = cardEntryManagerV2;
        }
        ((UserPresenter) this.k.getValue()).bindView(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aa0, viewGroup, false);
    }

    @Override // X.InterfaceC19410810q7
    public final IProfileCardEntryView Ht(String cardId, Scene scene, int i) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new C192333106e(i, fragmentActivityRequireActivity, this.j, cardId);
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        ExpandCardInfo expandCardInfo;
        CardEntriesInfoV3 serviceInfo;
        List<Integer> listLLLLIL;
        Drawable drawable;
        C10IR c10ir = this.d;
        if (c10ir != null) {
            c10ir.a.setValue(Boolean.FALSE);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (drawable = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f082b8f)) != null) {
            DrawableCompat.wrap(drawable);
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060096));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, getString(R.string.__res_0x7f11776e), drawable, null, 0, false, null, false, 248, null);
        }
        this.f11796m = false;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (expandCardInfo = curUser.cardEntriesInfoV3) != null && (serviceInfo = expandCardInfo.getServiceInfo()) != null) {
            C19417310rA c19417310rA = this.g;
            if (c19417310rA != null) {
                listLLLLIL = c19417310rA.LLLLIL();
            } else {
                listLLLLIL = null;
            }
            serviceInfo.setDisplayCardIdList(listLLLLIL);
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
        AccountProxyService.userService().updateCurUser(curUser, "card_entry_service_edit");
    }
}
