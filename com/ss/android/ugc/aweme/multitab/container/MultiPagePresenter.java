package com.ss.android.ugc.aweme.multitab.container;

import X.C08SF;
import X.C1173604bj;
import X.C1334330kia;
import X.C1745406ll;
import X.C516101sy;
import X.C517401tB;
import X.C556701zW;
import X.InterfaceC1302690jtY;
import X.InterfaceC1334320kiZ;
import X.InterfaceC515701su;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.multitab.entity.MultiTabRouterParams;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MultiPagePresenter extends QFragmentPresenter implements InterfaceC515701su, ByteXGenericLifecycleObserver {
    public final InterfaceC1334320kiZ a;
    public MultiTabRouterParams b;
    public C08SF c;
    public C1745406ll d;
    public C1334330kia e;
    public final long f;
    public final List<InterfaceC1302690jtY> g;
    public boolean h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC515701su
    public final void exit() {
        C08SF c08sf = this.c;
        if (c08sf != null) {
            c08sf.LLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.h = false;
    }

    @Override // X.InterfaceC515701su
    public final void h(int i) {
        C08SF c08sf = this.c;
        if (c08sf != null) {
            c08sf.h(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPagePresenter(InterfaceC1334320kiZ multiPageView) {
        super(multiPageView.qS());
        Intrinsics.checkNotNullParameter(multiPageView, "multiPageView");
        this.a = multiPageView;
        this.f = System.currentTimeMillis();
        this.g = new ArrayList();
    }

    @Override // X.InterfaceC515701su
    public final boolean D2(C1334330kia tabRenderView) {
        Intrinsics.checkNotNullParameter(tabRenderView, "tabRenderView");
        int iIndexOf = ((ArrayList) this.g).indexOf(tabRenderView);
        if (iIndexOf >= 0 && iIndexOf == this.a.LJJIJIIJIL()) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> LLJJL(Map<String, ? extends Object> map) {
        Map<? extends String, Object> urlQueryParams;
        String strCT;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C08SF c08sf = this.c;
        if (c08sf != null && (strCT = c08sf.cT()) != null) {
            linkedHashMap.put("lmt_container_id", strCT);
        }
        linkedHashMap.put("lmt_open_time", Long.valueOf(this.f));
        MultiTabRouterParams multiTabRouterParams = this.b;
        if (multiTabRouterParams != null && (urlQueryParams = multiTabRouterParams.getUrlQueryParams()) != null) {
            linkedHashMap.put("lmt_query_items", urlQueryParams);
        }
        if (map != null) {
            linkedHashMap.put("lmt_biz_data", map);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC515701su
    public final boolean C2(C516101sy tabAnchorInfo) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tabAnchorInfo, "tabAnchorInfo");
        String str = tabAnchorInfo.LIZ;
        if (str != null && str.length() != 0) {
            Iterator it = ((ArrayList) this.g).iterator();
            iIntValue = 0;
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(((InterfaceC1302690jtY) it.next()).getDynamicViewTag(), str)) {
                    iIntValue++;
                } else if (iIntValue >= 0) {
                    this.a.WL(iIntValue);
                    return true;
                }
            }
        } else {
            Integer num = tabAnchorInfo.LIZIZ;
            if (num != null) {
                iIntValue = num.intValue();
                if (iIntValue >= 0 && iIntValue < ((ArrayList) this.g).size()) {
                    this.a.WL(iIntValue);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    @Override // X.InterfaceC515701su
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A2(X.C515901sw r16) {
        /*
            r15 = this;
            java.lang.String r0 = "tabInfo"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r15.h
            if (r0 == 0) goto Lc
            return
        Lc:
            r8 = 1
            r15.h = r8
            java.util.List r7 = r1.LIZ()
            java.util.List<X.0jtY> r0 = r15.g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            X.0kia r6 = r15.e
            int r5 = r7.size()
            r4 = 0
            r3 = -1
            r2 = 0
        L23:
            if (r2 >= r5) goto Le1
            java.lang.Object r9 = r7.get(r2)
            X.01tB r9 = (X.C517401tB) r9
            if (r3 >= 0) goto L5a
            if (r6 == 0) goto L5a
            com.ss.android.ugc.aweme.multitab.entity.MultiTabRouterParams r0 = r15.b
            r10 = 0
            if (r0 == 0) goto L4a
            java.lang.String r1 = r0.getAnchorTag()
            if (r1 == 0) goto L4a
            int r0 = r1.length()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r9.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
        L4a:
            android.net.Uri r14 = r6.getTabUri()
            java.lang.String r0 = r9.LIZJ()
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L8e
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L8e
            goto La1
        L5a:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r15.getQContext()
            android.content.Context r10 = r0.context()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0kia r1 = new X.0kia
            r1.<init>(r10)
            java.util.Map r0 = r9.LIZ()
            java.util.Map r0 = r15.LLJJL(r0)
            r1.LJJ(r9, r0, r15)
            java.lang.Integer r0 = r9.LIZIZ()
            if (r0 == 0) goto L86
            int r0 = r0.intValue()
            if (r0 != r8) goto L86
            r1.LJI()
        L86:
            java.util.List<X.0jtY> r0 = r15.g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto Ldd
        L8e:
            r13 = move-exception
            java.lang.String r12 = "c.s.a.u.aw.mul.con.mul126"
            java.lang.String r11 = "issceq"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r13, r12, r11, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r13)
            kotlin.Result.m1866constructorimpl(r1)
        La1:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto La8
            r10 = r1
        La8:
            android.net.Uri r10 = (android.net.Uri) r10
            if (r10 == 0) goto L5a
            java.lang.String r1 = r14.getHost()
            java.lang.String r0 = r10.getHost()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            java.lang.String r1 = r14.getPath()
            java.lang.String r0 = r10.getPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            java.lang.String r0 = r9.LIZLLL()
            if (r0 == 0) goto Ld2
            if (r6 == 0) goto Ld2
            r6.d = r0
        Ld2:
            java.util.List<X.0jtY> r0 = r15.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r6)
            r3 = r2
        Ldd:
            int r2 = r2 + 1
            goto L23
        Le1:
            X.0kiZ r2 = r15.a
            java.util.List<X.0jtY> r1 = r15.g
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r3)
            r2.pD(r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.multitab.container.MultiPagePresenter.A2(X.01sw):void");
    }

    public final void LLJL(Throwable th) {
        C1745406ll c1745406ll;
        C556701zW.LIZ("initError", MapsKt__MapsKt.mapOf(TuplesKt.to("errorStackTrace", Log.getStackTraceString(th)), TuplesKt.to("errorMsg", th.getMessage())));
        ALog.e("lmtPresenter", "receive error msg", th);
        ArrayList arrayList = new ArrayList();
        C1745406ll c1745406ll2 = this.d;
        if (c1745406ll2 == null) {
            Context context = getQContext().context();
            Intrinsics.checkNotNullParameter(context, "context");
            DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
            duxVacantView.setTitle("网络错误");
            duxVacantView.setBackgroundColor(-1);
            duxVacantView.setDesc("请检查网络连接后重试");
            duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            duxVacantView.setStatusImage(ResUtilKt.getDrawable(R.drawable.__res_0x7f0840bf));
            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
            duxVacantView.disableAutoFitImageSize();
            DuxButton btnView = duxVacantView.getBtnView();
            btnView.setText("刷新");
            ViewExtensionFunctionsKt.setMargin(btnView, 0, DuxUnitExtensionKt.dp2px(40), 0, 0);
            ViewGroup.LayoutParams layoutParams = btnView.getLayoutParams();
            layoutParams.width = DuxUnitExtensionKt.dp2px(165);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, layoutParams);
            duxVacantView.setOnGuideBtnClickListener(new View.OnClickListener() { // from class: X.04h8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1207104h8.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1207104h8 viewOnClickListenerC1207104h8, View view) {
                    String simpleName;
                    viewOnClickListenerC1207104h8.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1207104h8.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mul.con.MultiPagePresenter$getErrorView$duxVacantView$1$1", "com_ss_android_ugc_aweme_multitab_container_MultiPagePresenter$getErrorView$duxVacantView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            c1745406ll2 = new C1745406ll(getQContext().context());
            c1745406ll2.getView();
            if ((c1745406ll2 instanceof ViewGroup) && (c1745406ll = c1745406ll2) != null) {
                c1745406ll.addView(duxVacantView);
            }
            this.d = c1745406ll2;
        }
        arrayList.add(c1745406ll2);
        this.a.pD(0, -1, arrayList);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MultiTabRouterParams multiTabRouterParams = this.b;
        if (multiTabRouterParams == null) {
            LLJL(new IllegalStateException("routeParamsNull!"));
            return;
        }
        String anchorUrl = multiTabRouterParams.getAnchorUrl();
        if (anchorUrl != null && anchorUrl.length() != 0) {
            C1334330kia c1334330kia = this.e;
            if (c1334330kia != null) {
                c1334330kia.destroy();
            }
            this.e = null;
            Context context = getQContext().context();
            Intrinsics.checkNotNullParameter(context, "context");
            C1334330kia c1334330kia2 = new C1334330kia(context);
            c1334330kia2.LJJ(new C517401tB(multiTabRouterParams.getAnchorTag(), null, multiTabRouterParams.getAnchorUrl(), 1), LLJJL(null), this);
            c1334330kia2.LJI();
            ((ArrayList) this.g).add(c1334330kia2);
            this.a.ff(c1334330kia2);
            this.e = c1334330kia2;
            this.a.Qw().observe(getQContext().lifecycleOwner(), new C1173604bj(new ALambdaS912S0100000_28(this, 257)));
            this.a.lH().observe(getQContext().lifecycleOwner(), new C1173604bj(new ALambdaS912S0100000_28(this, 258)));
            return;
        }
        LLJL(new IllegalStateException("anchorUrl is nullOrEmpty"));
    }

    @Override // X.InterfaceC515701su
    public final void z2(int i, Function2<? super Boolean, ? super String, Unit> endCallBackOnce) {
        Intrinsics.checkNotNullParameter(endCallBackOnce, "endCallBackOnce");
        C08SF c08sf = this.c;
        if (c08sf != null) {
            c08sf.z2(i, endCallBackOnce);
        }
    }
}
