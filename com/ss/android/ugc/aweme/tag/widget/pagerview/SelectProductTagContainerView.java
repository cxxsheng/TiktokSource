package com.ss.android.ugc.aweme.tag.widget.pagerview;

import X.C0T0M;
import X.C0XNL;
import X.C1220130hkO;
import X.C1385200m2d;
import X.C1396590mL0;
import X.C1396610mL2;
import X.C1G48;
import X.C2318551FiU;
import X.C2330521G4h;
import X.InterfaceC742690Sy0;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS36S0100000_50;
import Y.ATListenerS654S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectProductTagContainerView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.Collection;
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
public final class SelectProductTagContainerView extends FrameLayout implements View.OnClickListener, C1G48 {
    public final TagStickerController a;
    public Map<Integer, View> b;
    public String c;
    public C1396590mL0 d;
    public String e;
    public final Lazy f;
    public boolean g;

    public final Runnable getSearchRunnable() {
        return (Runnable) this.f.getValue();
    }

    public final void LIZJ() {
        LIZ(R.id.rou).setVisibility(8);
        LIZ(R.id.vmz).setVisibility(8);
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
        LIZ(R.id.vmz).setVisibility(0);
    }

    public final void LJIIIIZZ() {
        boolean z;
        LIZ(R.id.rou).setVisibility(0);
        if (this.c.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LIZ(R.id.vmz).setVisibility(0);
        } else {
            LIZ(R.id.vmz).setVisibility(8);
        }
        ((DmtStatusView) LIZ(R.id.y0f)).reset();
    }

    public final void LJIIJ() {
        if (LIZ(R.id.xi6).isShown()) {
            ((ImageView) LIZ(R.id.btn_clear)).setVisibility(0);
            LIZ(R.id.swp).setVisibility(0);
        }
    }

    @Override // X.C1G48
    public final boolean LJJJZ() {
        C2318551FiU c2318551FiU;
        if (this.c.length() == 0) {
            C1396590mL0 c1396590mL0 = this.d;
            List<C1396610mL2> listLIZ = null;
            if (c1396590mL0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396590mL0 = null;
            }
            Collection collection = c1396590mL0.f3277m;
            TagStickerController tagStickerController = this.a;
            String strLJIJ = tagStickerController.LJIJ();
            if (!TextUtils.isEmpty(strLJIJ) && (c2318551FiU = tagStickerController.z.get(strLJIJ)) != null) {
                listLIZ = c2318551FiU.LIZ();
            }
            if (!Intrinsics.areEqual(collection, listLIZ)) {
                return true;
            }
        }
        return this.g;
    }

    public final void LJFF() {
        boolean z;
        C2318551FiU c2318551FiU;
        if (this.c.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJ();
            TagStickerController tagStickerController = this.a;
            String strLJIJ = tagStickerController.LJIJ();
            if (!TextUtils.isEmpty(strLJIJ) && (c2318551FiU = tagStickerController.z.get(strLJIJ)) != null) {
                LJI(this, c2318551FiU);
                return;
            }
            TagStickerController tagStickerController2 = this.a;
            C2330521G4h c2330521G4h = new C2330521G4h(this);
            tagStickerController2.getClass();
            InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = tagStickerController2.w;
            if (interfaceC742690Sy0 == null) {
                return;
            }
            interfaceC742690Sy0.Hq("", "recommend", c2330521G4h);
            return;
        }
        LJIIJ();
        LIZ(R.id.vmz).setVisibility(8);
        final String keyword = this.c;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TagStickerController tagStickerController3 = this.a;
        C0T0M<C2318551FiU> c0t0m = new C0T0M<C2318551FiU>() { // from class: X.1G4c
            @Override // X.C0T0M
            public final void onSuccess(C2318551FiU c2318551FiU2) {
                boolean z2;
                C2318551FiU resp = c2318551FiU2;
                Intrinsics.checkNotNullParameter(resp, "resp");
                C1396590mL0 c1396590mL0 = this.LIZ.d;
                C1396590mL0 c1396590mL02 = null;
                if (c1396590mL0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1396590mL0 = null;
                }
                c1396590mL0.setData(resp.LIZ());
                C1396590mL0 c1396590mL03 = this.LIZ.d;
                if (c1396590mL03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1396590mL03 = null;
                }
                c1396590mL03.setShowFooter(true);
                C1396590mL0 c1396590mL04 = this.LIZ.d;
                if (c1396590mL04 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c1396590mL02 = c1396590mL04;
                }
                c1396590mL02.LLLLJI();
                this.LIZ.LJIIIZ(resp);
                VideoPublishEditModel videoPublishEditModel = this.LIZ.a.f12886t;
                String str = keyword;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                List<C1396610mL2> listLIZ = resp.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                C1G4J.LJIILIIL("goods", str, jCurrentTimeMillis2, !z2, videoPublishEditModel, this.LIZ.a.LJIJI(), this.LIZ.a.LJIJ());
            }

            @Override // X.C0T0M
            public final void onFailed(int i, String statusMsg) {
                Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
                this.LIZ.LIZJ();
                this.LIZ.LJII(i);
                ((DmtStatusView) this.LIZ.LIZ(R.id.y0f)).showError();
            }
        };
        tagStickerController3.getClass();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy02 = tagStickerController3.w;
        if (interfaceC742690Sy02 == null) {
            return;
        }
        interfaceC742690Sy02.Hq(keyword, "search", c0t0m);
    }

    @Override // X.C1G48
    public final void LJIILLIIL() {
        C2318551FiU c2318551FiU;
        LIZJ();
        ((DmtStatusView) LIZ(R.id.y0f)).showLoading();
        TagStickerController tagStickerController = this.a;
        String strLJIJ = tagStickerController.LJIJ();
        if (!TextUtils.isEmpty(strLJIJ) && (c2318551FiU = tagStickerController.z.get(strLJIJ)) != null) {
            LJI(this, c2318551FiU);
        } else {
            TagStickerController tagStickerController2 = this.a;
            C2330521G4h c2330521G4h = new C2330521G4h(this);
            tagStickerController2.getClass();
            InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = tagStickerController2.w;
            if (interfaceC742690Sy0 != null) {
                interfaceC742690Sy0.Hq("", "recommend", c2330521G4h);
            }
        }
        this.g = false;
    }

    public void setLazyMode(boolean z) {
        this.g = z;
    }

    public final void LJIIIZ(C2318551FiU c2318551FiU) {
        List<C1396610mL2> listLIZ = c2318551FiU.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            LJIIIIZZ();
        } else {
            LIZJ();
            ((DmtStatusView) LIZ(R.id.y0f)).showEmpty();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, SelectProductTagContainerView.class.getName());
            LIZIZ(this, view);
        }
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pag9.SelectProductTagContainerView", "com_ss_android_ugc_aweme_tag_widget_pagerview_SelectProductTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(int i) {
        DmtStatusView.Builder builderNewBuilder;
        if (i == -11) {
            builderNewBuilder = ((DmtStatusView) LIZ(R.id.y0f)).newBuilder();
            builderNewBuilder.LIZLLL(R.string.__res_0x7f1187ad, new ACListenerS40S0100000_2(this, 4094));
        } else {
            builderNewBuilder = ((DmtStatusView) LIZ(R.id.y0f)).newBuilder();
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4095);
            builderNewBuilder.getClass();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderNewBuilder.LIZ);
            builder.LJFF("加载失败");
            builder.LIZJ("点击重试");
            builder.LIZ(ButtonStyle.BORDER, "点击重试", aCListenerS40S0100000_2);
            builderNewBuilder.setErrorViewStatus(builder.build());
        }
        ((DmtStatusView) LIZ(R.id.y0f)).setBuilder(builderNewBuilder);
        ((DmtStatusView) LIZ(R.id.y0f)).setForceDarkTheme(Boolean.TRUE);
    }

    public final void setupLoadMoreEmptyView(boolean z) {
        C1396590mL0 c1396590mL0 = null;
        if (z) {
            C1396590mL0 c1396590mL02 = this.d;
            if (c1396590mL02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396590mL02 = null;
            }
            Spanned spannedFromHtml = Html.fromHtml("<font color='#FFFFFF'>没有想要的结果？你可</font><font color='#FE2C55'>创建此自定义标记</font>");
            TextView textView = c1396590mL02.f;
            if (textView != null) {
                textView.setText(spannedFromHtml);
            }
            c1396590mL02.e = spannedFromHtml;
            C1396590mL0 c1396590mL03 = this.d;
            if (c1396590mL03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1396590mL0 = c1396590mL03;
            }
            c1396590mL0.LLLLIL(new ACListenerS40S0100000_2(this, 4089));
            return;
        }
        C1396590mL0 c1396590mL04 = this.d;
        if (c1396590mL04 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL04 = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
        TextView textView2 = c1396590mL04.f;
        if (textView2 != null) {
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        C1396590mL0 c1396590mL05 = this.d;
        if (c1396590mL05 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL05 = null;
        }
        TextView textView3 = c1396590mL05.f;
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f11226e);
        }
        c1396590mL05.d = R.string.__res_0x7f11226e;
        C1396590mL0 c1396590mL06 = this.d;
        if (c1396590mL06 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL06 = null;
        }
        c1396590mL06.LLLLIL(null);
    }

    public static final void LJI(SelectProductTagContainerView selectProductTagContainerView, C2318551FiU c2318551FiU) {
        selectProductTagContainerView.LJIIIIZZ();
        C1396590mL0 c1396590mL0 = selectProductTagContainerView.d;
        C1396590mL0 c1396590mL02 = null;
        if (c1396590mL0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL0 = null;
        }
        c1396590mL0.setData(c2318551FiU.LIZ());
        C1396590mL0 c1396590mL03 = selectProductTagContainerView.d;
        if (c1396590mL03 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL03 = null;
        }
        c1396590mL03.notifyDataSetChanged();
        C1396590mL0 c1396590mL04 = selectProductTagContainerView.d;
        if (c1396590mL04 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL04 = null;
        }
        c1396590mL04.setShowFooter(true);
        C1396590mL0 c1396590mL05 = selectProductTagContainerView.d;
        if (c1396590mL05 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c1396590mL02 = c1396590mL05;
        }
        c1396590mL02.LLLLJI();
        selectProductTagContainerView.LJIIIZ(c2318551FiU);
    }

    public static void LIZIZ(SelectProductTagContainerView selectProductTagContainerView, View view) {
        Integer numValueOf;
        selectProductTagContainerView.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.zzc) {
            selectProductTagContainerView.LJIIJ();
        } else if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.swp) {
                selectProductTagContainerView.LIZ(R.id.swp).setVisibility(8);
                selectProductTagContainerView.LIZ(R.id.zzc).clearFocus();
                ((TextView) selectProductTagContainerView.LIZ(R.id.zzc)).setText("");
                selectProductTagContainerView.LJ();
                selectProductTagContainerView.LIZLLL();
            } else if (numValueOf.intValue() == R.id.btn_clear) {
                ((TextView) selectProductTagContainerView.LIZ(R.id.zzc)).setText("");
                selectProductTagContainerView.LJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(selectProductTagContainerView.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pag9.SelectProductTagContainerView", "com_ss_android_ugc_aweme_tag_widget_pagerview_SelectProductTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectProductTagContainerView(Context context, TagStickerController mTagStickerController) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTagStickerController, "mTagStickerController");
        this.a = mTagStickerController;
        this.b = new LinkedHashMap();
        this.c = "";
        this.e = "";
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 321));
        this.g = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35cd, this);
        this.d = new C1396590mL0(new ALambdaS934S0100000_50(this, ReportExperiment.MASK_REPORT), new ALambdaS934S0100000_50(this, 241), new ALambdaS881S0100000_50(this, 320));
        RecyclerView recyclerView = (RecyclerView) LIZ(R.id.rou);
        C1396590mL0 c1396590mL0 = this.d;
        if (c1396590mL0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL0 = null;
        }
        recyclerView.setAdapter(c1396590mL0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        ((RecyclerView) LIZ(R.id.rou)).setLayoutManager(linearLayoutManager);
        ((RecyclerView) LIZ(R.id.rou)).addOnScrollListener(new ASListenerS36S0100000_50(this, 3));
        ((TextView) LIZ(R.id.vmz)).setText(StyleRecommendTextManager.LIZ(8));
        TextView textView = (TextView) LIZ(R.id.zzc);
        String string = getContext().getString(R.string.__res_0x7f1187ae);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"商品"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setHint(str);
        LIZ(R.id.zzc).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1G4z
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    this.a.LIZ(R.id.swp).setVisibility(0);
                }
            }
        });
        ((TextView) LIZ(R.id.zzc)).addTextChangedListener(new TextWatcher() { // from class: X.1G4j
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string2;
                SelectProductTagContainerView selectProductTagContainerView = this.a;
                if (editable != null) {
                    string2 = editable.toString();
                } else {
                    string2 = null;
                }
                selectProductTagContainerView.e = string2;
                SelectProductTagContainerView selectProductTagContainerView2 = this.a;
                String str2 = selectProductTagContainerView2.e;
                if (str2 == null) {
                    str2 = "";
                }
                selectProductTagContainerView2.c = str2;
                TimonTransmit.android_view_View_removeCallbacks(selectProductTagContainerView2, selectProductTagContainerView2.getSearchRunnable());
                SelectProductTagContainerView selectProductTagContainerView3 = this.a;
                TimonTransmit.android_view_View_postDelayed(selectProductTagContainerView3, selectProductTagContainerView3.getSearchRunnable(), 100L);
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d034a, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fe6), new ACListenerS40S0100000_2(this, 4092));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hns);
        String string2 = getResources().getString(R.string.__res_0x7f11879b);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"商品"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        DmtStatusView dmtStatusView = (DmtStatusView) LIZ(R.id.y0f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builderCreateDefaultBuilder.setColorMode(1);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f1187ad, new ACListenerS40S0100000_2(this, 4093));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((DmtStatusView) LIZ(R.id.y0f)).setForceDarkTheme(Boolean.TRUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.vmz), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.swp), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.btn_clear), this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id.zzc), new ATListenerS654S0100000_50(this, 4));
        ((TextView) LIZ(R.id.zzc)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1G4t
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
