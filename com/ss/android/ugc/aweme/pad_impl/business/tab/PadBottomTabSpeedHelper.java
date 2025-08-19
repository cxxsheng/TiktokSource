package com.ss.android.ugc.aweme.pad_impl.business.tab;

import X.AbstractC1075310dyo;
import X.C0XNL;
import X.C1301204wJ;
import X.C1301304wK;
import X.C1301404wL;
import X.C1656390t62;
import X.C1669500tRB;
import X.C1690690tzM;
import X.C510470JtK;
import X.C840710Wri;
import X.InterfaceC1036180cxh;
import X.InterfaceC1072640duV;
import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabMultiScreenOpt;
import com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS116S0201000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class PadBottomTabSpeedHelper extends AbstractC1075310dyo {
    public static final /* synthetic */ int LJI = 0;
    public View LIZIZ;
    public DuxImageView LIZJ;
    public TextView LIZLLL;
    public DuxPopover LJ;
    public final List<Float> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadBottomTabSpeedHelper(InterfaceC1072640duV tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.LJFF = LongPressPanelSpeedOptimize.LIZ();
    }

    @Override // X.InterfaceC1318950kJm
    public final void update(final int i) {
        View view = this.LIZIZ;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0duU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(i, null);
                }
            }, 300L);
        }
    }

    @Override // X.InterfaceC1318950kJm
    public final void LIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxImageView duxImageView;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        TextView textView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b___res_0x7f0a12f5);
        } else {
            duxImageView = null;
        }
        this.LIZJ = duxImageView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b__);
        }
        this.LIZLLL = textView;
        final FragmentActivity activityP = this.LIZ.getActivityP();
        if (activityP == null) {
            return;
        }
        C1656390t62 c1656390t62 = (C1656390t62) ViewModelProviders.of(activityP).get(C1656390t62.class);
        if (c1656390t62 != null && (nextLiveData = c1656390t62.a) != null) {
            nextLiveData.observe(activityP, new C510470JtK(new ALambdaS908S0100000_24(this, 572)));
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabSpeedHelper$init$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) throws Throwable {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, PadBottomTabSpeedHelper$init$2.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(PadBottomTabSpeedHelper$init$2 padBottomTabSpeedHelper$init$2, View view3) throws Throwable {
                    Float fValueOf;
                    ISimPlayer.IVideoInfoProvider videoInfoProvider;
                    boolean z;
                    String strRelease;
                    padBottomTabSpeedHelper$init$2.getClass();
                    String simpleName = null;
                    int width = 0;
                    if (PadUIManager.LJFF) {
                        PadUIManager.LJFF = false;
                        DuxPopover duxPopover = padBottomTabSpeedHelper$init$2.a.LJ;
                        if (duxPopover != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                        }
                    } else {
                        C1301404wL c1301404wL = new C1301404wL(activityP);
                        List<Float> list = padBottomTabSpeedHelper$init$2.a.LJFF;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            float fFloatValue = ((Number) it.next()).floatValue();
                            if (fFloatValue % 1 == 0.0f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((int) fFloatValue);
                                sb.append('x');
                                strRelease = StringBuilderCache.release(sb);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(fFloatValue * 1.0d);
                                sb2.append('x');
                                strRelease = StringBuilderCache.release(sb2);
                            }
                            arrayList.add(strRelease);
                        }
                        List list2 = CollectionsKt___CollectionsKt.toList(arrayList);
                        List listReversed = CollectionsKt___CollectionsKt.reversed(padBottomTabSpeedHelper$init$2.a.LJFF);
                        List listReversed2 = CollectionsKt___CollectionsKt.reversed(list2);
                        PadBottomTabSpeedHelper padBottomTabSpeedHelper = padBottomTabSpeedHelper$init$2.a;
                        int i = 0;
                        for (Object obj : listReversed2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String str = (String) obj;
                            Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(listReversed, i);
                            C1690690tzM.LIZJ().getClass();
                            ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                            if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                                fValueOf = Float.valueOf(videoInfoProvider.getSpeed());
                            } else {
                                fValueOf = null;
                            }
                            c1301404wL.LIZIZ.add(new C1301204wJ(str, Intrinsics.areEqual(f, fValueOf), new ALambdaS116S0201000_24(listReversed, (List<Float>) i, (int) padBottomTabSpeedHelper, (PadBottomTabSpeedHelper) 3)));
                            i = i2;
                        }
                        C1301304wK c1301304wK = new C1301304wK(c1301404wL.LIZ);
                        c1301304wK.b = c1301404wL.LIZIZ;
                        c1301304wK.setOrientation(1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1301304wK, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                        Iterator<C1301204wJ> it2 = c1301304wK.b.iterator();
                        int i3 = 0;
                        while (it2.hasNext()) {
                            C1301204wJ next = it2.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C1301204wJ c1301204wJ = next;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1301304wK.getContext()), R.layout.__res_0x7f0d207b, c1301304wK, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                            PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS16S0200000_2(c1301204wJ, c1301304wK, 844));
                            popoverMenuLinearLayout.setForceDark(true);
                            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
                            appCompatTextView.setTypeface(null, 1);
                            if (i3 == 0) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
                            } else if (i3 == c1301304wK.b.size() - 1) {
                                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
                            }
                            CharSequence charSequence = c1301204wJ.LIZ;
                            if (charSequence != null) {
                                appCompatTextView.setText(charSequence);
                            }
                            c1301304wK.addView(popoverMenuLinearLayout);
                            if (c1301204wJ.LIZIZ) {
                                popoverMenuLinearLayout.setPressed(true);
                            }
                            i3 = i4;
                        }
                        PadBottomTabSpeedHelper padBottomTabSpeedHelper2 = padBottomTabSpeedHelper$init$2.a;
                        DuxPopover.Builder builder = new DuxPopover.Builder(activityP);
                        builder.setUseDefaultView(false);
                        builder.setNeedArrow(false);
                        builder.setView(c1301304wK);
                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0du9
                            @Override // X.InterfaceC1036180cxh
                            public final void bubbleShow() {
                                Lazy lazy = PadUIManager.LIZ;
                                PadUIManager.LJFF = true;
                            }
                        };
                        builder.getClass();
                        builder.LJIJJLI = interfaceC1036180cxh;
                        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0duA
                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                            public final void bubbleDismiss() {
                                Lazy lazy = PadUIManager.LIZ;
                                PadUIManager.LJFF = false;
                            }
                        });
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                        builder.LJJIIJ = true;
                        padBottomTabSpeedHelper2.LJ = builder.build();
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        View view4 = padBottomTabSpeedHelper$init$2.a.LIZIZ;
                        if (view4 != null) {
                            width = view4.getWidth();
                        }
                        int i5 = iRoundToInt - width;
                        PadBottomTabSpeedHelper padBottomTabSpeedHelper3 = padBottomTabSpeedHelper$init$2.a;
                        DuxPopover duxPopover2 = padBottomTabSpeedHelper3.LJ;
                        if (duxPopover2 != null) {
                            duxPopover2.LJIJ(padBottomTabSpeedHelper3.LIZIZ, 48, 0.0f, -(DuxPopoverLayout.C + i5));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(padBottomTabSpeedHelper$init$2.toString());
                            sb3.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.bu.tab.PadBottomTabSpeedHelper$init$2", "com_ss_android_ugc_aweme_pad_impl_business_tab_PadBottomTabSpeedHelper$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LIZLLL(int i) {
        Float fValueOf;
        String strRelease;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        String strLIZ = null;
        if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
            fValueOf = Float.valueOf(videoInfoProvider.getSpeed());
        } else {
            fValueOf = null;
        }
        if (i == 4) {
            StringBuilder sb = StringBuilderCache.get();
            if (fValueOf != null) {
                strLIZ = C840710Wri.LIZ(fValueOf.floatValue());
            }
            sb.append(strLIZ);
            sb.append('x');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(fValueOf);
            sb2.append("倍速");
            strRelease = StringBuilderCache.release(sb2);
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setText(strRelease);
        }
        if (i == 4) {
            DuxImageView duxImageView = this.LIZJ;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.LIZJ;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setVisibility(0);
    }

    public final void LIZJ(int i, Float f) {
        String strRelease;
        int iLJLLILLLL = this.LIZ.LJLLILLLL();
        if (f == null) {
            if (PadBottomTabMultiScreenOpt.LIZ() && (i == 2 || i == 3)) {
                View view = this.LIZIZ;
                if (view != null && view.getVisibility() == 0) {
                    LIZLLL(iLJLLILLLL);
                    return;
                }
                return;
            }
            Aweme currentAweme = this.LIZ.getCurrentAweme();
            if ((currentAweme != null && currentAweme.isLive()) || !C1669500tRB.LIZJ(this.LIZ.getCurrentAweme(), this.LIZ.getEnterFrom())) {
                View view2 = this.LIZIZ;
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            View view3 = this.LIZIZ;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            LIZLLL(iLJLLILLLL);
            return;
        }
        if (iLJLLILLLL == 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C840710Wri.LIZ(f.floatValue()));
            sb.append('x');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(f);
            sb2.append("倍速");
            strRelease = StringBuilderCache.release(sb2);
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setText(strRelease);
        }
        if (iLJLLILLLL == 4) {
            DuxImageView duxImageView = this.LIZJ;
            if (duxImageView == null) {
                return;
            }
            duxImageView.setVisibility(8);
            return;
        }
        DuxImageView duxImageView2 = this.LIZJ;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setVisibility(0);
    }
}
