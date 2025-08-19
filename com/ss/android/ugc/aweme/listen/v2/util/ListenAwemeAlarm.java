package com.ss.android.ugc.aweme.listen.v2.util;

import X.C1678810tgC;
import X.C20202213uT;
import X.C509830JsI;
import X.CountDownTimerC20201813uP;
import X.InterfaceC20194413tD;
import X.InterfaceC20201713uO;
import X.InterfaceC2235051CTc;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeAlarmOptExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import com.ss.android.ugc.aweme.listen.v2.widget.HorizontalSlideView;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemeAlarm implements InterfaceC2235051CTc, InterfaceC20194413tD {
    public static DuxBasicPanel LIZIZ;
    public static HorizontalSlideView LIZJ;
    public static long LIZLLL;
    public static CountDownTimerC20201813uP LJ;
    public static Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> LJI;
    public static boolean LJII;
    public static final MutableLiveData<Boolean> LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final ListenAwemeAlarm LIZ = new ListenAwemeAlarm();
    public static final ArrayList<InterfaceC20201713uO> LJFF = new ArrayList<>();

    @Override // X.InterfaceC20194413tD
    public final void LJ() {
    }

    @Override // X.InterfaceC2235051CTc
    public final void LIZIZ() {
        LJIIJ();
    }

    public static void LJIIJ() {
        LIZLLL = 0L;
        QmiHandler.removeCallbacks2((Handler) LJIIIZ.getValue(), (Runnable) LJIIJ.getValue());
        LJIIIZ(false);
    }

    static {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        LJIIIIZZ = mutableLiveData;
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(435));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(627));
        mutableLiveData.observeForever(new C509830JsI(AFLambdaS398S0000000_40.get$arr$(80)));
    }

    @Override // X.InterfaceC2235051CTc
    public final void LIZLLL(float f) {
        LJIIJJI((int) f, 0);
    }

    public static String LJFF(int i) {
        if (i == 0) {
            return "00";
        }
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.13uP, android.os.CountDownTimer, java.lang.Object] */
    public static void LJII(final long j) {
        LJIIIZ(false);
        ?? r0 = new CountDownTimer(j) { // from class: X.13uP
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                Dialog dialog;
                HorizontalSlideView horizontalSlideView;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
                    ListenAwemeAlarm.LJIIJJI(0, 0);
                    DuxBasicPanel duxBasicPanel = ListenAwemeAlarm.LIZIZ;
                    if (duxBasicPanel != null && (dialog = duxBasicPanel.getDialog()) != null && dialog.isShowing() && (horizontalSlideView = ListenAwemeAlarm.LIZJ) != null) {
                        horizontalSlideView.setScale(0.0f);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                Dialog dialog;
                HorizontalSlideView horizontalSlideView;
                long j3 = 1000;
                long j4 = (j2 + (j3 - (j2 % j3))) / j3;
                long j5 = 60;
                long j6 = j4 / j5;
                long j7 = j4 % j5;
                ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
                ListenAwemeAlarm.LJIIJJI((int) j6, (int) j7);
                DuxBasicPanel duxBasicPanel = ListenAwemeAlarm.LIZIZ;
                if (duxBasicPanel != null) {
                    duxBasicPanel.getPanelHeader();
                }
                DuxBasicPanel duxBasicPanel2 = ListenAwemeAlarm.LIZIZ;
                if (duxBasicPanel2 != null && (dialog = duxBasicPanel2.getDialog()) != null && dialog.isShowing()) {
                    if (j7 == 0) {
                        HorizontalSlideView horizontalSlideView2 = ListenAwemeAlarm.LIZJ;
                        if (horizontalSlideView2 != null) {
                            horizontalSlideView2.setScale(j6);
                            return;
                        }
                        return;
                    }
                    HorizontalSlideView horizontalSlideView3 = ListenAwemeAlarm.LIZJ;
                    if ((horizontalSlideView3 != null && ((int) horizontalSlideView3.getScale()) == ((int) (j6 + 1))) || (horizontalSlideView = ListenAwemeAlarm.LIZJ) == null) {
                        return;
                    }
                    horizontalSlideView.setScale(j6 + 1);
                }
            }
        };
        LJ = r0;
        CallbackContextCarrier.captureAndSet(r0);
        r0.start();
    }

    public static void LJIIIZ(boolean z) {
        Dialog dialog;
        HorizontalSlideView horizontalSlideView;
        CountDownTimerC20201813uP countDownTimerC20201813uP = LJ;
        if (countDownTimerC20201813uP != null) {
            countDownTimerC20201813uP.cancel();
        }
        LJ = null;
        if (z) {
            LJIIJJI(0, 0);
            DuxBasicPanel duxBasicPanel = LIZIZ;
            if (duxBasicPanel != null && (dialog = duxBasicPanel.getDialog()) != null && dialog.isShowing() && (horizontalSlideView = LIZJ) != null) {
                horizontalSlideView.setScale(0.0f);
            }
        }
    }

    @Override // X.InterfaceC2235051CTc
    public final void LIZJ(float f) {
        if (f == 0.0f) {
            HorizontalSlideView horizontalSlideView = LIZJ;
            if (horizontalSlideView != null) {
                horizontalSlideView.setScale(0.0f);
            }
            MutableLiveData<Boolean> mutableLiveData = LJIIIIZZ;
            mutableLiveData.setValue(Boolean.FALSE);
            Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> function3 = LJI;
            if (function3 != null) {
                function3.invoke(Integer.valueOf((int) f), Boolean.valueOf(LJII), Boolean.valueOf(Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)));
                return;
            }
            return;
        }
        LJIIIIZZ(((int) f) * 60 * 1000, false);
    }

    public static void LJIIIIZZ(long j, boolean z) {
        if (!z) {
            LJIIIIZZ.setValue(Boolean.FALSE);
        } else {
            LJIIIIZZ.setValue(Boolean.TRUE);
        }
        Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> function3 = LJI;
        if (function3 != null) {
            function3.invoke(Integer.valueOf((int) (j / 60000)), Boolean.valueOf(LJII), Boolean.valueOf(Intrinsics.areEqual(LJIIIIZZ.getValue(), Boolean.TRUE)));
        }
        LIZLLL = System.currentTimeMillis() + j;
        ((Handler) LJIIIZ.getValue()).postDelayed((Runnable) LJIIJ.getValue(), j);
        LJII(j);
    }

    public static void LJIIJJI(int i, int i2) {
        Dialog dialog;
        BasicPanelHeader panelHeader;
        Context context;
        DuxBasicPanel duxBasicPanel = LIZIZ;
        if (duxBasicPanel != null && (dialog = duxBasicPanel.getDialog()) != null && dialog.isShowing()) {
            DuxBasicPanel duxBasicPanel2 = LIZIZ;
            if (duxBasicPanel2 != null && (panelHeader = duxBasicPanel2.getPanelHeader()) != null) {
                if (!(panelHeader instanceof BasicPanelDefaultHeader)) {
                    panelHeader = null;
                }
                BasicPanelDefaultHeader basicPanelDefaultHeader = (BasicPanelDefaultHeader) panelHeader;
                if (basicPanelDefaultHeader != null) {
                    if (i == 0 && i2 == 0) {
                        String strLIZIZ = ExtKt.LIZIZ(R.string.__res_0x7f115100);
                        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, strLIZIZ, null, Boolean.TRUE, 2, null);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(basicPanelDefaultHeader.LJIILIIL, R.id.tv_title);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(strLIZIZ);
                        }
                    } else {
                        DuxBasicPanel duxBasicPanel3 = LIZIZ;
                        if (duxBasicPanel3 != null && (context = duxBasicPanel3.getContext()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(LJFF(i));
                            sb.append(':');
                            sb.append(LJFF(i2));
                            String string = context.getString(R.string.__res_0x7f1150ff, StringBuilderCache.release(sb));
                            Intrinsics.checkNotNull(string);
                            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, string, null, Boolean.TRUE, 2, null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(basicPanelDefaultHeader.LJIILIIL, R.id.tv_title);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(i);
                                sb2.append(" 分");
                                sb2.append(i2);
                                sb2.append(" 秒后自动停止播放");
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(StringBuilderCache.release(sb2));
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        Iterator<InterfaceC20201713uO> it = LJFF.iterator();
        while (it.hasNext()) {
            it.next().B(i, i2);
        }
    }

    @Override // X.InterfaceC20194413tD
    public final void LIZ(Aweme aweme, EntranceParam entranceParam, C1678810tgC status) {
        Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
        Intrinsics.checkNotNullParameter(status, "status");
        LJIIJ();
        LJIIIIZZ.postValue(Boolean.FALSE);
    }

    public static void LJI(FragmentActivity activity, final ListenAwemeNewPlayer listenAwemeNewPlayer, Function3 startCallback) {
        BasicPanelHeader panelHeader;
        View viewLIZLLL;
        BasicPanelHeader panelHeader2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startCallback, "startCallback");
        BasicPanelHeader basicPanelHeader = null;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d21aa, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        HorizontalSlideView horizontalSlideView = (HorizontalSlideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.afu);
        C20202213uT c20202213uT = new C20202213uT(0.0f, 90.0f, 0.0f, 1.0f, CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(30.0f), Float.valueOf(60.0f), Float.valueOf(90.0f)}), true, (ListenAwemeAlarm$initPanelContent$1$config$1) new Function1<Float, String>() { // from class: com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm$initPanelContent$1$config$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Float f) {
                float fFloatValue = f.floatValue();
                if (fFloatValue == 0.0f) {
                    return "关";
                }
                return String.valueOf((int) fFloatValue);
            }
        });
        horizontalSlideView.getClass();
        horizontalSlideView.r = c20202213uT;
        horizontalSlideView.f = ((int) ((c20202213uT.LIZIZ - c20202213uT.LIZ) / c20202213uT.LIZLLL)) + 1;
        horizontalSlideView.s = c20202213uT.LIZJ;
        horizontalSlideView.setOnSlideListener(LIZ);
        horizontalSlideView.setStateDescriptionProvider((ListenAwemeAlarm$initPanelContent$1$1) new Function1<Float, String>() { // from class: com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm$initPanelContent$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Float f) {
                int iFloatValue = (int) f.floatValue();
                if (iFloatValue > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iFloatValue);
                    sb.append("分钟后停止播放");
                    return StringBuilderCache.release(sb);
                }
                return "无倒计时";
            }
        });
        LIZJ = horizontalSlideView;
        if (((Boolean) ListenAwemeAlarmOptExperiment.LIZ.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p___res_0x7f0a6c3b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(viewInflate, 3027));
            }
            DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhq);
            if (duxCheckBox != null) {
                duxCheckBox.setChecked(Intrinsics.areEqual(LJIIIIZZ.getValue(), Boolean.TRUE));
                duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.13uQ
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z) {
                        int iIntValue;
                        long j;
                        C20140813kZ c20140813kZ;
                        Aweme aweme;
                        PlayProgressStruct playProgressStruct;
                        C20140813kZ c20140813kZ2;
                        Aweme aweme2;
                        Integer num;
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        if (z) {
                            ListenAwemeNewPlayer listenAwemeNewPlayer2 = listenAwemeNewPlayer;
                            if (listenAwemeNewPlayer2 != null && (c20140813kZ2 = listenAwemeNewPlayer2.LJIILJJIL) != null && (aweme2 = c20140813kZ2.getAweme()) != null && (num = aweme2.duration) != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            long j2 = iIntValue;
                            ListenAwemeNewPlayer listenAwemeNewPlayer3 = listenAwemeNewPlayer;
                            if (listenAwemeNewPlayer3 != null && (c20140813kZ = listenAwemeNewPlayer3.LJIILJJIL) != null && (aweme = c20140813kZ.getAweme()) != null && (playProgressStruct = aweme.playProgress) != null) {
                                j = playProgressStruct.playProgress;
                            } else {
                                j = 0;
                            }
                            long j3 = j2 - j;
                            if (j3 > 0) {
                                ListenAwemeAlarm listenAwemeAlarm = ListenAwemeAlarm.LIZ;
                                ListenAwemeAlarm.LJIIJ();
                                ListenAwemeAlarm.LJIIIIZZ(j3, true);
                            }
                        }
                    }
                });
                ListenAwemeCommonExtKt.LJ(duxCheckBox, null, null, null);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ig_res_0x7f0ab960);
            if (textView != null) {
                ListenAwemeCommonExtKt.LJI(textView, null, null);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.afw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.afv);
            if (duxSwitch != null) {
                duxSwitch.setChecked(LJII);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.13uS
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        ListenAwemeAlarm.LJII = z;
                    }
                });
            }
        }
        DuxBasicPanel duxBasicPanel = LIZIZ;
        if (duxBasicPanel != null && (panelHeader2 = duxBasicPanel.getPanelHeader()) != null) {
            if (panelHeader2 instanceof BasicPanelDefaultHeader) {
                basicPanelHeader = panelHeader2;
            }
            BasicPanelDefaultHeader basicPanelDefaultHeader = (BasicPanelDefaultHeader) basicPanelHeader;
            if (basicPanelDefaultHeader != null) {
                BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, ExtKt.LIZIZ(R.string.__res_0x7f115100), null, Boolean.TRUE, 2, null);
            }
        }
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.LJIIJJI = new DialogInterface.OnDismissListener() { // from class: X.13uR
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ListenAwemeAlarm.LIZIZ = null;
                ListenAwemeAlarm.LIZJ = null;
            }
        };
        builder.content(viewInflate);
        builder.LJIILL = true;
        DuxBasicPanel duxBasicPanelLIZIZ = ListenAwemePanelKt.LIZIZ(builder, activity, ExtKt.LIZIZ(R.string.__res_0x7f115100));
        LIZIZ = duxBasicPanelLIZIZ;
        duxBasicPanelLIZIZ.show(activity.getSupportFragmentManager(), "ListenAwemeAlarm");
        DuxBasicPanel duxBasicPanel2 = LIZIZ;
        if (duxBasicPanel2 != null && (panelHeader = duxBasicPanel2.getPanelHeader()) != null && (viewLIZLLL = panelHeader.LIZLLL()) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f060121);
            viewLIZLLL.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            viewInflate.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        LJI = startCallback;
    }
}
