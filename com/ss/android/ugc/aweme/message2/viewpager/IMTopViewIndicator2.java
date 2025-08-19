package com.ss.android.ugc.aweme.message2.viewpager;

import X.C0XNL;
import X.C1750190vXK;
import X.C1861990yRe;
import X.C1862000yRf;
import X.C1862040yRj;
import X.C1862450ySO;
import X.C1863900yUj;
import X.C1863920yUl;
import X.C776380UQv;
import X.InterfaceC778660UZp;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.os.Looper;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessagesNewTabName;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class IMTopViewIndicator2 extends FrameLayout {
    public final LinearLayout a;
    public final HorizontalScrollView b;
    public final Map<Integer, Pair<Integer, C1863900yUj>> c;
    public Function2<? super Integer, ? super C1863900yUj, Unit> d;
    public ViewPager2 e;
    public InterfaceC778660UZp f;
    public final View g;
    public final Map<Integer, Integer> h;
    public int i;
    public int j;
    public final C1863920yUl k;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes11.vie4.IMTopViewIndicator2", "com_ss_android_ugc_aweme_message2_viewpager_IMTopViewIndicator2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHighLightText(int i) {
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            LJ(i, (Pair) ((Map.Entry) it.next()).getValue());
        }
    }

    private final void setTab(boolean z) {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.a;
        if (linearLayout2 != null) {
            linearLayout2.setClipChildren(false);
        }
        if (z) {
            IMViewExtKt.LJIIIZ(this.a, ScreenUtils.getScreenWidth2(getContext()));
        } else {
            IMViewExtKt.LJIIIZ(this.a, -2);
        }
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((Pair) entry.getValue()).getSecond(), new ACListenerS18S0200000_4(this, entry, 264));
            LinearLayout linearLayout3 = this.a;
            if (linearLayout3 != null) {
                linearLayout3.addView((View) ((Pair) entry.getValue()).getSecond());
            }
        }
    }

    public final void LIZLLL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnreadCountUpdate from: ");
        sb.append(from);
        IMLog.LJII(StringBuilderCache.release(sb));
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2$onUnreadCountUpdate$1
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x0173  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 377
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2$onUnreadCountUpdate$1.invoke():java.lang.Object");
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Util_callInMainThread");
        transmitHandler.post(new Runnable() { // from class: X.0JbF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public final String LIZIZ(int i) {
        InterfaceC778660UZp interfaceC778660UZp = this.f;
        if (interfaceC778660UZp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            interfaceC778660UZp = null;
        }
        List<C776380UQv> allPagesSource = interfaceC778660UZp.getAllPagesSource();
        if (i < allPagesSource.size() && i >= 0) {
            int i2 = allPagesSource.get(i).LIZ;
            if (i2 != 100) {
                if (i2 != 101) {
                    if (i2 != 115) {
                        switch (i2) {
                            case 110:
                                String strLIZJ = IMMessagesNewTabName.LIZ().LIZJ();
                                if (strLIZJ != null) {
                                    return strLIZJ;
                                }
                                return "待跟进";
                            case 111:
                                String strLIZIZ = IMMessagesNewTabName.LIZ().LIZIZ();
                                if (strLIZIZ != null) {
                                    return strLIZIZ;
                                }
                                return "已留资";
                            case 112:
                                String strLJI = IMMessagesNewTabName.LIZ().LJI();
                                if (strLJI != null) {
                                    return strLJI;
                                }
                                return "未读";
                            case 113:
                                String strLIZ = IMMessagesNewTabName.LIZ().LIZ();
                                if (strLIZ != null) {
                                    return strLIZ;
                                }
                                return "全部";
                        }
                    }
                    String strLJ = IMMessagesNewTabName.LIZ().LJ();
                    if (strLJ != null) {
                        return strLJ;
                    }
                    return "无效消息";
                }
                String strLJFF = IMMessagesNewTabName.LIZ().LJFF();
                if (strLJFF != null) {
                    return strLJFF;
                }
                return "服务";
            }
            String strLIZLLL = IMMessagesNewTabName.LIZ().LIZLLL();
            if (strLIZLLL != null) {
                return strLIZLLL;
            }
            return "聊天";
        }
        return "";
    }

    public final void LIZJ(MultiTabPagerApi provider) {
        boolean z;
        boolean z2;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f = provider;
        Integer numValueOf = null;
        List<C776380UQv> allPagesSource = provider.getAllPagesSource();
        for (Object obj : allPagesSource) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initLanding, tag = ");
            sb.append(obj);
            IMLog.LJII(StringBuilderCache.release(sb));
        }
        C1862450ySO.LIZ();
        LJFF(allPagesSource);
        this.i = 0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("landing pos = ");
        sb2.append(this.i);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        if (allPagesSource.size() == 4) {
            z = true;
        } else {
            z = false;
            numValueOf = Integer.valueOf((int) ((ScreenUtils.getScreenWidth2(getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 4.5d));
        }
        int size = allPagesSource.size();
        for (int i = 0; i < size; i++) {
            int i2 = allPagesSource.get(i).LIZ;
            String strLIZIZ = LIZIZ(i);
            Integer num = (Integer) ((LinkedHashMap) this.h).get(Integer.valueOf(i2));
            if (num != null && (iIntValue2 = num.intValue()) > 0) {
                C1862040yRj.LIZIZ(i2, iIntValue2, 1);
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (this.i == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            Integer num2 = (Integer) ((LinkedHashMap) this.h).get(Integer.valueOf(i2));
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            this.c.put(Integer.valueOf(allPagesSource.get(i).LIZ), new Pair<>(Integer.valueOf(i), new C1863900yUj(context, strLIZIZ, z2, iIntValue, 1, numValueOf)));
        }
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("createFragment, create tab, tag = ");
            sb3.append(((Number) entry.getKey()).intValue());
            sb3.append(", pos = ");
            sb3.append(((Number) ((Pair) entry.getValue()).getFirst()).intValue());
            IMLog.LJII(StringBuilderCache.release(sb3));
        }
        setTab(z);
    }

    public final void LJFF(List list) {
        String str;
        int iLIZJ;
        int iIntValue;
        ((LinkedHashMap) this.h).clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i = ((C776380UQv) it.next()).LIZ;
            if (i != 101) {
                switch (i) {
                    case 110:
                        Map<Integer, Integer> map = this.h;
                        C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("6-高意向");
                        c1861990yReLJFF.getClass();
                        map.put(110, Integer.valueOf((int) C1861990yRe.LJ(listListOf)));
                        break;
                    case 111:
                        Map<Integer, Integer> map2 = this.h;
                        C1861990yRe c1861990yReLJFF2 = C1861990yRe.LJFF();
                        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("6-已留资");
                        c1861990yReLJFF2.getClass();
                        map2.put(111, Integer.valueOf((int) C1861990yRe.LJ(listListOf2)));
                        break;
                    case 112:
                        C1861990yRe c1861990yReLJFF3 = C1861990yRe.LJFF();
                        IMKevaConfig.Companion.getClass();
                        if (C1750190vXK.LIZ().getMsgTabInfoListContainsRubbishTab()) {
                            str = "6-无效消息";
                        } else {
                            str = null;
                        }
                        c1861990yReLJFF3.getClass();
                        if (PlatformAbility.LIZIZ.getAwemeNotice().isMsgTabDowngradeExpOpen()) {
                            iLIZJ = 0;
                            for (Map.Entry entry : ((Map) C1862000yRf.LJI().getFirst()).entrySet()) {
                                if (PlatformAbility.LIZIZ.getAwemeNotice().LJJIJIIJIL(((Number) entry.getKey()).intValue())) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = ((Number) entry.getValue()).intValue();
                                }
                                iLIZJ += iIntValue;
                            }
                        } else {
                            iLIZJ = c1861990yReLJFF3.LIZJ(str);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("count=");
                        sb.append(iLIZJ);
                        IMLog.e("GhostUnRead", StringBuilderCache.release(sb));
                        this.h.put(112, Integer.valueOf(iLIZJ));
                        break;
                    case 113:
                        this.h.put(113, 0);
                        break;
                }
            } else {
                this.h.put(101, Integer.valueOf(C1861990yRe.LJFF().LIZLLL()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("server unread count > ");
                sb2.append(((LinkedHashMap) this.h).get(101));
                IMLog.LJII(StringBuilderCache.release(sb2));
            }
        }
        EnterpriseModeManager.LIZJ();
        for (Map.Entry entry2 : ((LinkedHashMap) this.h).entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateUnreadCount, tag = ");
            sb3.append(((Number) entry2.getKey()).intValue());
            sb3.append(", unread = ");
            sb3.append(((Number) entry2.getValue()).intValue());
            IMLog.LJII(StringBuilderCache.release(sb3));
        }
    }

    public static void LJ(int i, Pair pair) {
        if (i == ((Number) pair.getFirst()).intValue()) {
            C1863900yUj c1863900yUj = (C1863900yUj) pair.getSecond();
            if (c1863900yUj != null) {
                DmtTextView dmtTextView = c1863900yUj.b;
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1863900yUj.getContext(), R.color.TextPrimary));
                }
                c1863900yUj.LIZ();
                c1863900yUj.h = true;
                c1863900yUj.LIZJ();
                return;
            }
            return;
        }
        C1863900yUj c1863900yUj2 = (C1863900yUj) pair.getSecond();
        if (c1863900yUj2 == null) {
            return;
        }
        DmtTextView dmtTextView2 = c1863900yUj2.b;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1863900yUj2.getContext(), R.color.__res_0x7f060198));
        }
        DuxImageView duxImageView = c1863900yUj2.f;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        c1863900yUj2.LIZIZ();
        c1863900yUj2.h = false;
        c1863900yUj2.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yUl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IMTopViewIndicator2(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "attributeSet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>(r6, r7)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.c = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.h = r0
            r4 = -1
            r5.i = r4
            X.0yUl r0 = new X.0yUl
            r0.<init>()
            r5.k = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1 = 2131565723(0x7f0d1c9b, float:1.8756968E38)
            r0 = 1
            android.view.View r3 = X.C2234501CQz.LIZIZ(r6, r1, r5, r0, r4)
            boolean r0 = com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager.LIZJ()
            r2 = 0
            if (r0 == 0) goto L60
            if (r3 == 0) goto L88
            r0 = 2131406688(0x7f0aaf60, float:1.8434406E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r1 == 0) goto L51
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L4c
            r0.width = r4
        L4c:
            if (r1 == 0) goto L51
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
        L51:
            if (r3 == 0) goto L88
            r0 = 2131406687(0x7f0aaf5f, float:1.8434404E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r1 == 0) goto L60
            r0 = 0
            r1.setVisibility(r0)
        L60:
            if (r3 == 0) goto L88
            r0 = 2131406765(0x7f0aafad, float:1.8434562E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
        L6b:
            r5.a = r0
            if (r3 == 0) goto L86
            r0 = 2131404927(0x7f0aa87f, float:1.8430835E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.HorizontalScrollView r0 = (android.widget.HorizontalScrollView) r0
        L78:
            r5.b = r0
            if (r3 == 0) goto L83
            r0 = 2131404902(0x7f0aa866, float:1.8430784E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L83:
            r5.g = r2
            return
        L86:
            r0 = r2
            goto L78
        L88:
            r0 = r2
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void LIZ(float f, int i, int i2) {
        View view;
        int width;
        View view2;
        Map<Integer, Pair<Integer, C1863900yUj>> map = this.c;
        InterfaceC778660UZp interfaceC778660UZp = this.f;
        View view3 = null;
        if (interfaceC778660UZp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            interfaceC778660UZp = null;
        }
        Pair pair = (Pair) ((LinkedHashMap) map).get(Integer.valueOf(interfaceC778660UZp.getTag(i)));
        if (pair != null) {
            view = (View) pair.getSecond();
        } else {
            view = null;
        }
        Map<Integer, Pair<Integer, C1863900yUj>> map2 = this.c;
        InterfaceC778660UZp interfaceC778660UZp2 = this.f;
        if (interfaceC778660UZp2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            interfaceC778660UZp2 = null;
        }
        Pair pair2 = (Pair) ((LinkedHashMap) map2).get(Integer.valueOf(interfaceC778660UZp2.getTag(i2)));
        if (pair2 != null) {
            view3 = (View) pair2.getSecond();
        }
        if (view != null && view3 != null && (width = (view3.getWidth() + view.getWidth()) / 2) != 0) {
            View view4 = this.g;
            if (view4 != null && view4.getWidth() == 0) {
                return;
            }
            View view5 = this.g;
            if (view5 != null) {
                view5.setTranslationX((width * f) + view.getLeft() + ((view.getWidth() - view5.getWidth()) / 2));
            }
            View view6 = this.g;
            if ((view6 != null && view6.getVisibility() == 0) || (view2 = this.g) == null) {
                return;
            }
            view2.setVisibility(0);
        }
    }
}
