package com.ss.android.ugc.aweme.projectscreen_api.multi_device.search;

import X.C0XNL;
import X.C1D7C;
import X.C305500BrV;
import X.C305520BrX;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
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
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiCastScanExperiment;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class MultiDeviceSearchView extends FrameLayout {
    public View a;
    public final boolean b;
    public final TextView c;
    public final DoubleColorBallAnimationView d;
    public final ImageView e;
    public final View f;
    public final RecyclerView g;
    public final C305520BrX h;
    public final TextView i;
    public final TextView j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f11926m;
    public final View n;
    public final View o;
    public final View p;

    public final View getContentView() {
        return this.a;
    }

    private final int getLayout() {
        if (this.b) {
            return R.layout.__res_0x7f0d2634;
        }
        return R.layout.__res_0x7f0d2633;
    }

    public final boolean LIZ() {
        if (this.b) {
            Lazy lazy = MultiCastScanExperiment.LIZ;
            if (((Boolean) MultiCastScanExperiment.LIZLLL.getValue()).booleanValue()) {
                return true;
            }
        }
        if (!this.b) {
            Lazy lazy2 = MultiCastScanExperiment.LIZ;
            if (((Boolean) MultiCastScanExperiment.LIZJ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ() {
        ImageView imageView = this.e;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 562));
        }
        View view = this.f11926m;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3601));
        }
        View view2 = this.n;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3602));
        }
        View view3 = this.p;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS43S0100000_6(this, 563));
        }
    }

    public final void LIZLLL() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.d;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.d;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.stopAnimate();
        }
        C305520BrX c305520BrX = this.h;
        c305520BrX.getClass();
        try {
            if ((!((ArrayList) c305520BrX.b).isEmpty()) && ((C305500BrV) CollectionsKt___CollectionsKt.last((List) c305520BrX.b)).LIZIZ == 0) {
                List<C305500BrV> list = c305520BrX.b;
                ((ArrayList) list).remove(CollectionsKt__CollectionsKt.getLastIndex(list));
                c305520BrX.notifyItemRemoved(CollectionsKt__CollectionsKt.getLastIndex(c305520BrX.b));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.sea.mul47", "delloa", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText("已找到设备");
        }
    }

    public final void LJ() {
        View view;
        LIZLLL();
        TextView textView = this.c;
        if (textView != null) {
            textView.setText("未找到设备");
        }
        TextView textView2 = this.j;
        if (textView2 != null) {
            textView2.setText("请按照以下操作尝试");
        }
        if (LIZ() && (view = this.p) != null) {
            view.setVisibility(0);
        }
        TextView textView3 = this.i;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        View view2 = this.k;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.l;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        requestLayout();
    }

    public final void LIZJ() {
        RecyclerView recyclerView = this.g;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.d;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(8);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.d;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.stopAnimate();
            }
            C305520BrX c305520BrX = this.h;
            if (c305520BrX.getItemViewType(c305520BrX.getItemCount() - 1) != 2) {
                C305520BrX c305520BrX2 = this.h;
                C305500BrV c305500BrV = new C305500BrV("loading", 0, (String) null, 12);
                c305520BrX2.getClass();
                try {
                    int size = ((ArrayList) c305520BrX2.b).size();
                    ((ArrayList) c305520BrX2.b).add(c305500BrV);
                    c305520BrX2.notifyItemInserted(size);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.sea.mul47", "ad", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } else {
            DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.d;
            if (doubleColorBallAnimationView3 != null) {
                doubleColorBallAnimationView3.setVisibility(0);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView4 = this.d;
            if (doubleColorBallAnimationView4 != null) {
                doubleColorBallAnimationView4.startAnimate();
            }
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText("正在寻找设备...");
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void setContentView(View view) {
        this.a = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.mul10.sea.mul95", "com_ss_android_ugc_aweme_projectscreen_api_multi_device_search_MultiDeviceSearchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(int i, List<C305500BrV> list, boolean z) {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        Integer intOrNull2;
        View view;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJ();
                    return;
                }
                return;
            }
            LIZLLL();
            TextView textView = this.c;
            if (textView != null) {
                textView.setText("已找到设备");
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.d;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(8);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.d;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.stopAnimate();
            }
            TextView textView2 = this.j;
            if (textView2 != null) {
                textView2.setText("没找到想要的设备，请重新尝试");
            }
            TextView textView3 = this.j;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (LIZ() && (view = this.p) != null) {
                view.setVisibility(0);
            }
            View view2 = this.k;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.l;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            if (list != null) {
                if (z) {
                    this.h.getClass();
                    for (C305500BrV c305500BrV : list) {
                        if (c305500BrV.LIZIZ == 2) {
                            String str = c305500BrV.LIZJ;
                            if (str == null) {
                                str = "";
                            }
                            if (str.length() != 0) {
                                try {
                                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
                                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) "32.6.0", new String[]{"."}, false, 0, 6, (Object) null);
                                    int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= iMax) {
                                            break;
                                        }
                                        if (i2 < listSplit$default.size() && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(i2))) != null) {
                                            iIntValue = intOrNull2.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (i2 < listSplit$default2.size() && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default2.get(i2))) != null) {
                                            iIntValue2 = intOrNull.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue < iIntValue2) {
                                            c305500BrV.LIZIZ = 5;
                                            break;
                                        } else if (iIntValue <= iIntValue2) {
                                            i2++;
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.ut.VersionUtils", "com13ve", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                C305520BrX c305520BrX = this.h;
                c305520BrX.getClass();
                ((ArrayList) c305520BrX.b).clear();
                ((ArrayList) c305520BrX.b).addAll(list);
                c305520BrX.notifyDataSetChanged();
                RecyclerView recyclerView = this.g;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                TextView textView4 = this.i;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                requestLayout();
                return;
            }
            LJ();
            return;
        }
        TextView textView5 = this.c;
        if (textView5 != null) {
            textView5.setText("正在寻找设备...");
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.d;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView4 = this.d;
        if (doubleColorBallAnimationView4 == null) {
            return;
        }
        doubleColorBallAnimationView4.startAnimate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceSearchView(Context context, AttributeSet attributeSet, int i, ScreenMode screenMode, boolean z) {
        boolean z2;
        TextView textView;
        ImageView imageView;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView;
        TextView textView2;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        TextView textView5;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        if (screenMode == ScreenMode.LANDSCAPE) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        C305520BrX c305520BrX = new C305520BrX(z2);
        this.h = c305520BrX;
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayout(), this, true);
            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                textView = null;
            } else {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
            }
            this.c = textView;
            View view = this.a;
            if (view != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkv);
            } else {
                imageView = null;
            }
            this.e = imageView;
            View view2 = this.a;
            if (view2 != null) {
                doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rn0);
            } else {
                doubleColorBallAnimationView = null;
            }
            this.d = doubleColorBallAnimationView;
            View view3 = this.a;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.kct);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view4 = this.a;
            if (view4 != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.f0__res_0x7f0a2afb);
            } else {
                recyclerView = null;
            }
            this.g = recyclerView;
            View view5 = this.a;
            if (view5 != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.kc4);
            } else {
                textView2 = null;
            }
            this.i = textView2;
            View view6 = this.a;
            if (view6 != null) {
                textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.hor);
            } else {
                textView3 = null;
            }
            this.j = textView3;
            if (recyclerView != null) {
                recyclerView.setNestedScrollingEnabled(false);
                recyclerView.setAdapter(c305520BrX);
            }
            View view7 = this.a;
            if (view7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.kcw);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.kdh);
            }
            this.f11926m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                textView4 = null;
            } else {
                textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.kev);
            }
            View view8 = this.a;
            if (view8 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.kcv);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.kcq);
            }
            this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View view9 = this.a;
            if (view9 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.s9s);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
            }
            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.kev);
            } else {
                textView5 = null;
            }
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceSearchView.1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        return false;
                    }
                });
            }
            View view10 = this.a;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = view10 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.wus) : null;
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            if (!LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
            }
            if (z) {
                if (textView2 != null) {
                    textView2.setText(getResources().getString(R.string.__res_0x7f113886));
                }
                if (C1D7C.LJ()) {
                    if (textView4 != null) {
                        textView4.setText(getResources().getString(R.string.__res_0x7f113839));
                    }
                    if (textView5 != null) {
                        textView5.setText(getResources().getString(R.string.__res_0x7f113839));
                    }
                } else if (C1D7C.LJFF()) {
                    if (textView4 != null) {
                        textView4.setText(getResources().getString(R.string.__res_0x7f11383a));
                    }
                    if (textView5 != null) {
                        textView5.setText(getResources().getString(R.string.__res_0x7f11383a));
                    }
                } else if (C1D7C.LIZLLL()) {
                    if (textView4 != null) {
                        textView4.setText(getResources().getString(R.string.__res_0x7f113838));
                    }
                    if (textView5 != null) {
                        textView5.setText(getResources().getString(R.string.__res_0x7f113838));
                    }
                } else {
                    if (textView4 != null) {
                        textView4.setText(getResources().getString(R.string.__res_0x7f113837));
                    }
                    if (textView5 != null) {
                        textView5.setText(getResources().getString(R.string.__res_0x7f113837));
                    }
                }
            } else if (C1D7C.LJ()) {
                if (textView4 != null) {
                    textView4.setText(getResources().getString(R.string.__res_0x7f113835));
                }
                if (textView5 != null) {
                    textView5.setText(getResources().getString(R.string.__res_0x7f113835));
                }
            } else if (C1D7C.LJFF()) {
                if (textView4 != null) {
                    textView4.setText(getResources().getString(R.string.__res_0x7f113836));
                }
                if (textView5 != null) {
                    textView5.setText(getResources().getString(R.string.__res_0x7f113836));
                }
            } else if (C1D7C.LIZLLL()) {
                if (textView4 != null) {
                    textView4.setText(getResources().getString(R.string.__res_0x7f113834));
                }
                if (textView5 != null) {
                    textView5.setText(getResources().getString(R.string.__res_0x7f113834));
                }
            }
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
            LIZJ();
            LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.sea.mul95", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
