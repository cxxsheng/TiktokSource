package com.ss.android.ugc.aweme.tag.widget.pagerview;

import X.AbstractC1367260lZh;
import X.C0T0M;
import X.C0XNL;
import X.C1220130hkO;
import X.C1385200m2d;
import X.C1396660mL7;
import X.C1G48;
import X.C1G4I;
import X.C2318551FiU;
import X.C743150Syk;
import X.InterfaceC1327640kXn;
import X.InterfaceC1367050lZM;
import X.InterfaceC742690Sy0;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS36S0100000_50;
import Y.ATListenerS654S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectUserTagContainerView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class SelectUserTagContainerView extends FrameLayout implements View.OnClickListener, InterfaceC1367050lZM, C1G48 {
    public final TagStickerController a;
    public final C743150Syk b;
    public Map<Integer, View> c;
    public AbstractC1367260lZh<C1396660mL7> d;
    public String e;
    public String f;
    public View g;
    public final Lazy h;
    public boolean i;

    @Override // X.C1G48
    public final boolean LJJJZ() {
        return this.i;
    }

    public final void LIZJ() {
        LIZ(R.id.rou).setVisibility(8);
    }

    public final Runnable getSearchRunnable() {
        return (Runnable) this.h.getValue();
    }

    public final void LIZLLL() {
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            C1220130hkO.LIZJ((Activity) context, LIZ(R.id.zzc));
            LIZ(R.id.zzc).clearFocus();
        }
    }

    public final void LJ() {
        ((ImageView) LIZ(R.id.btn_clear)).setVisibility(8);
        LIZ(R.id.swp).setVisibility(8);
    }

    public final void LJFF() {
        if (this.f.length() == 0) {
            LJ();
            LJI(false);
        } else {
            LJIIIIZZ();
            LJII(this.f, false);
        }
    }

    @Override // X.C1G48
    public final void LJIILLIIL() {
        LIZJ();
        ((DmtStatusView) LIZ(R.id.y0f)).showLoading();
        LJI(false);
        this.i = false;
    }

    public final void LJIIIIZZ() {
        if (LIZ(R.id.xi6).isShown()) {
            ((ImageView) LIZ(R.id.btn_clear)).setVisibility(0);
            if (this.b.LIZIZ) {
                LIZ(R.id.swp).setVisibility(8);
            } else {
                LIZ(R.id.swp).setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC1367050lZM
    public final void loadMore() {
        AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh = this.d;
        if (abstractC1367260lZh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            abstractC1367260lZh = null;
        }
        abstractC1367260lZh.showLoadMoreLoading();
        Editable text = ((AppCompatEditText) LIZ(R.id.zzc)).getText();
        if (text != null && text.length() == 0) {
            LJI(true);
        } else {
            LJII(String.valueOf(((AppCompatEditText) LIZ(R.id.zzc)).getText()), true);
        }
    }

    public void setLazyMode(boolean z) {
        this.i = z;
    }

    public final void LJI(final boolean z) {
        TagStickerController tagStickerController = this.a;
        C0T0M<C1385200m2d> c0t0m = new C0T0M<C1385200m2d>() { // from class: X.1G4e
            @Override // X.C0T0M
            public final void onSuccess(C1385200m2d c1385200m2d) {
                boolean z2;
                C1385200m2d tagListData = c1385200m2d;
                Intrinsics.checkNotNullParameter(tagListData, "tagListData");
                AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh = null;
                if (z) {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh2 = this.d;
                    if (abstractC1367260lZh2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        abstractC1367260lZh2 = null;
                    }
                    abstractC1367260lZh2.addData(tagListData.LIZ);
                } else {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh3 = this.d;
                    if (abstractC1367260lZh3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        abstractC1367260lZh3 = null;
                    }
                    abstractC1367260lZh3.setData(tagListData.LIZ);
                }
                SelectUserTagContainerView selectUserTagContainerView = this;
                AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh4 = selectUserTagContainerView.d;
                if (abstractC1367260lZh4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    abstractC1367260lZh4 = null;
                }
                List<C1396660mL7> data = abstractC1367260lZh4.getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                if (data.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    selectUserTagContainerView.LIZJ();
                    ((DmtStatusView) selectUserTagContainerView.LIZ(R.id.y0f)).showEmpty();
                } else {
                    selectUserTagContainerView.LIZ(R.id.rou).setVisibility(0);
                    ((DmtStatusView) selectUserTagContainerView.LIZ(R.id.y0f)).reset();
                }
                if (tagListData.LIZIZ) {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh5 = this.d;
                    if (abstractC1367260lZh5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        abstractC1367260lZh = abstractC1367260lZh5;
                    }
                    abstractC1367260lZh.resetLoadMoreState();
                    return;
                }
                AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh6 = this.d;
                if (abstractC1367260lZh6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    abstractC1367260lZh = abstractC1367260lZh6;
                }
                abstractC1367260lZh.LLLLJI();
            }

            @Override // X.C0T0M
            public final void onFailed(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (C765500Tth.LJFF()) {
                    if (z) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116154, this.getContext());
                        AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh = this.d;
                        if (abstractC1367260lZh == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            abstractC1367260lZh = null;
                        }
                        abstractC1367260lZh.LLLLJI();
                        return;
                    }
                    this.LIZJ();
                    ((DmtStatusView) this.LIZ(R.id.y0f)).showError();
                    this.setupErrorView(errorMsg);
                    return;
                }
                this.LIZJ();
                ((DmtStatusView) this.LIZ(R.id.y0f)).showError();
                this.setupErrorView(errorMsg);
            }
        };
        tagStickerController.getClass();
        InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = tagStickerController.w;
        if (interfaceC742690Sy0 != null) {
            interfaceC742690Sy0.td1(z, c0t0m);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, SelectUserTagContainerView.class.getName());
            LIZIZ(this, view);
        }
    }

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pag9.SelectUserTagContainerView", "com_ss_android_ugc_aweme_tag_widget_pagerview_SelectUserTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupErrorView(String str) {
        boolean z;
        TextView textView;
        TextView textView2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view = this.g;
            if (view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)) != null) {
                textView2.setText("加载失败");
                return;
            }
            return;
        }
        View view2 = this.g;
        if (view2 == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_title)) == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1G4Y] */
    public final void LJII(final String keyword, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TagStickerController tagStickerController = this.a;
        ?? r2 = new C0T0M<C1385200m2d>() { // from class: X.1G4Y
            @Override // X.C0T0M
            public final void onSuccess(C1385200m2d c1385200m2d) {
                C1385200m2d tagListData = c1385200m2d;
                Intrinsics.checkNotNullParameter(tagListData, "tagListData");
                SelectUserTagContainerView selectUserTagContainerView = this.LIZ;
                selectUserTagContainerView.LIZ(R.id.rou).setVisibility(0);
                ((DmtStatusView) selectUserTagContainerView.LIZ(R.id.y0f)).reset();
                AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh = this.LIZ.d;
                AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh2 = null;
                if (abstractC1367260lZh == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    abstractC1367260lZh = null;
                }
                abstractC1367260lZh.setShowFooter(true);
                if (z) {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh3 = this.LIZ.d;
                    if (abstractC1367260lZh3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        abstractC1367260lZh3 = null;
                    }
                    abstractC1367260lZh3.addData(tagListData.LIZ);
                } else if (tagListData.LIZ.isEmpty()) {
                    SelectUserTagContainerView selectUserTagContainerView2 = this.LIZ;
                    selectUserTagContainerView2.LIZJ();
                    ((DmtStatusView) selectUserTagContainerView2.LIZ(R.id.y0f)).showEmpty();
                } else {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh4 = this.LIZ.d;
                    if (abstractC1367260lZh4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        abstractC1367260lZh4 = null;
                    }
                    abstractC1367260lZh4.setData(tagListData.LIZ);
                }
                if (tagListData.LIZIZ) {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh5 = this.LIZ.d;
                    if (abstractC1367260lZh5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        abstractC1367260lZh2 = abstractC1367260lZh5;
                    }
                    abstractC1367260lZh2.resetLoadMoreState();
                } else {
                    AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh6 = this.LIZ.d;
                    if (abstractC1367260lZh6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        abstractC1367260lZh2 = abstractC1367260lZh6;
                    }
                    abstractC1367260lZh2.LLLLJI();
                }
                C1G4J.LJIILIIL("user", keyword, System.currentTimeMillis() - jCurrentTimeMillis, true, this.LIZ.a.f12886t, this.LIZ.a.LJIJI(), this.LIZ.a.LJIJ());
            }

            @Override // X.C0T0M
            public final void onFailed(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (C765500Tth.LJFF()) {
                    if (z) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116154, this.LIZ.getContext());
                        AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh = this.LIZ.d;
                        if (abstractC1367260lZh == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            abstractC1367260lZh = null;
                        }
                        abstractC1367260lZh.LLLLJI();
                        return;
                    }
                    this.LIZ.LIZJ();
                    ((DmtStatusView) this.LIZ.LIZ(R.id.y0f)).showError();
                    this.LIZ.setupErrorView(errorMsg);
                    return;
                }
                this.LIZ.LIZJ();
                ((DmtStatusView) this.LIZ.LIZ(R.id.y0f)).showError();
                this.LIZ.setupErrorView(errorMsg);
                C1G4J.LJIILIIL("user", keyword, System.currentTimeMillis() - jCurrentTimeMillis, false, this.LIZ.a.f12886t, this.LIZ.a.LJIJI(), this.LIZ.a.LJIJ());
            }
        };
        tagStickerController.getClass();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = tagStickerController.w;
        if (interfaceC742690Sy0 != null) {
            interfaceC742690Sy0.m11(keyword, z, r2);
        }
    }

    public static void LIZIZ(SelectUserTagContainerView selectUserTagContainerView, View view) {
        Integer numValueOf;
        selectUserTagContainerView.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.zzc) {
            selectUserTagContainerView.LJIIIIZZ();
        } else if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.swp) {
                selectUserTagContainerView.LIZ(R.id.swp).setVisibility(8);
                selectUserTagContainerView.LIZ(R.id.zzc).clearFocus();
                ((TextView) selectUserTagContainerView.LIZ(R.id.zzc)).setText("");
                selectUserTagContainerView.LJ();
                selectUserTagContainerView.LIZLLL();
            } else if (numValueOf.intValue() == R.id.btn_clear) {
                ((TextView) selectUserTagContainerView.LIZ(R.id.zzc)).setText("");
                selectUserTagContainerView.LJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(selectUserTagContainerView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pag9.SelectUserTagContainerView", "com_ss_android_ugc_aweme_tag_widget_pagerview_SelectUserTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectUserTagContainerView(Context context, TagStickerController mTagStickerController, C743150Syk config) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTagStickerController, "mTagStickerController");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = mTagStickerController;
        this.b = config;
        this.c = new LinkedHashMap();
        this.e = "";
        this.f = "";
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 324));
        this.i = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35d3, this);
        this.d = config.LIZ.LIZLLL(new ALambdaS881S0100000_50(this, 322), new ALambdaS934S0100000_50(this, 242), new ALambdaS934S0100000_50(this, 243));
        RecyclerView recyclerView = (RecyclerView) LIZ(R.id.rou);
        AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh = this.d;
        if (abstractC1367260lZh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            abstractC1367260lZh = null;
        }
        recyclerView.setAdapter(abstractC1367260lZh);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        ((RecyclerView) LIZ(R.id.rou)).setLayoutManager(linearLayoutManager);
        ((RecyclerView) LIZ(R.id.rou)).addOnScrollListener(new ASListenerS36S0100000_50(this, 4));
        AbstractC1367260lZh<C1396660mL7> abstractC1367260lZh2 = this.d;
        if (abstractC1367260lZh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            abstractC1367260lZh2 = null;
        }
        abstractC1367260lZh2.k = this;
        TextView textView = (TextView) LIZ(R.id.zzc);
        String string = getContext().getString(R.string.__res_0x7f1187ae);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"用户"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setHint(str);
        LIZ(R.id.zzc).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1G4T
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    SelectUserTagContainerView selectUserTagContainerView = this.a;
                    if (selectUserTagContainerView.b.LIZIZ) {
                        selectUserTagContainerView.LIZ(R.id.swp).setVisibility(8);
                    } else {
                        selectUserTagContainerView.LIZ(R.id.swp).setVisibility(0);
                    }
                }
            }
        });
        ((TextView) LIZ(R.id.zzc)).addTextChangedListener(new TextWatcher() { // from class: X.1G4S
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string2;
                SelectUserTagContainerView selectUserTagContainerView = this.a;
                if (editable != null) {
                    string2 = editable.toString();
                } else {
                    string2 = null;
                }
                selectUserTagContainerView.e = string2;
                SelectUserTagContainerView selectUserTagContainerView2 = this.a;
                String str2 = selectUserTagContainerView2.e;
                if (str2 == null) {
                    str2 = "";
                }
                selectUserTagContainerView2.f = str2;
                TimonTransmit.android_view_View_removeCallbacks(selectUserTagContainerView2, selectUserTagContainerView2.getSearchRunnable());
                SelectUserTagContainerView selectUserTagContainerView3 = this.a;
                TimonTransmit.android_view_View_postDelayed(selectUserTagContainerView3, selectUserTagContainerView3.getSearchRunnable(), 100L);
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d034a, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fe6), new ACListenerS40S0100000_2(this, 4096));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hns);
        String string2 = getResources().getString(R.string.__res_0x7f11879b);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"用户"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0316, null, false);
        C1G4I c1g4i = config.LIZ;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        InterfaceC1327640kXn interfaceC1327640kXn = (InterfaceC1327640kXn) LIZ(R.id.y0f);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c1g4i.LIZJ(context2, interfaceC1327640kXn, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS881S0100000_50(this, 323));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.swp), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.btn_clear), this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id.zzc), new ATListenerS654S0100000_50(this, 5));
        ((TextView) LIZ(R.id.zzc)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1G4U
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                if (3 == i) {
                    this.a.LIZLLL();
                    return false;
                }
                return false;
            }
        });
    }
}
