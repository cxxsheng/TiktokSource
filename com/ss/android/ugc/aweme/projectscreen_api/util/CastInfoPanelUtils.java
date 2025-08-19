package com.ss.android.ugc.aweme.projectscreen_api.util;

import X.C1388905Oy;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastInfoPanelUtils;
import com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel.SideInfoPanel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class CastInfoPanelUtils {
    public static AppCompatDialogFragment LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InfoImageStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InfoImageStyle[] $VALUES;
        public static final InfoImageStyle INSETTOP;
        public static final InfoImageStyle UNINSETTOP;
        public final int value;

        public static EnumEntries<InfoImageStyle> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static InfoImageStyle[] values() {
            return (InfoImageStyle[]) $VALUES.clone();
        }

        static {
            InfoImageStyle infoImageStyle = new InfoImageStyle("INSETTOP", 0, 1);
            INSETTOP = infoImageStyle;
            InfoImageStyle infoImageStyle2 = new InfoImageStyle("UNINSETTOP", 1, 2);
            UNINSETTOP = infoImageStyle2;
            InfoImageStyle[] infoImageStyleArr = {infoImageStyle, infoImageStyle2};
            $VALUES = infoImageStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(infoImageStyleArr);
        }

        public static InfoImageStyle valueOf(String str) {
            return (InfoImageStyle) Enum.valueOf(InfoImageStyle.class, str);
        }

        public InfoImageStyle(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZIZ() {
        try {
            AppCompatDialogFragment appCompatDialogFragment = LIZ;
            if (appCompatDialogFragment != null) {
                appCompatDialogFragment.dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.uti.cas10", "disipan", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static SideInfoPanel LIZJ(int i, Drawable drawable, FragmentActivity fragmentActivity, String str, String str2, Map map, Pair pair) {
        final DuxInfoPanelView duxInfoPanelViewLIZ = LIZ(i, drawable, fragmentActivity, str, str2, map, pair);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(duxInfoPanelViewLIZ.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05e0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                DuxInfoPanelView duxInfoPanelView = duxInfoPanelViewLIZ;
                duxInfoPanelView.setPadding(0, duxInfoPanelView.getPaddingWithContentCenter(), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(duxInfoPanelViewLIZ.getViewTreeObserver(), this);
            }
        });
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new View.OnClickListener() { // from class: X.04oY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1253104oY.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1253104oY viewOnClickListenerC1253104oY, View view) {
                String simpleName;
                viewOnClickListenerC1253104oY.getClass();
                CastInfoPanelUtils.LIZIZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1253104oY.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.uti.CastInfoPanelUtils$showInfoPanelForRight$1", "com_ss_android_ugc_aweme_projectscreen_api_util_CastInfoPanelUtils$showInfoPanelForRight$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1388905Oy c1388905Oy = new C1388905Oy(0);
        c1388905Oy.LIZIZ = duxInfoPanelViewLIZ;
        c1388905Oy.LIZ = basicPanelDefaultHeader;
        c1388905Oy.LIZJ = true;
        SideInfoPanel sideInfoPanel = new SideInfoPanel();
        sideInfoPanel.setPanelConfig(c1388905Oy);
        sideInfoPanel.setFloatHeader(c1388905Oy.LIZJ);
        sideInfoPanel.setPanelHeader(c1388905Oy.LIZ);
        return sideInfoPanel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DuxInfoPanelView LIZ(int i, Drawable drawable, FragmentActivity fragmentActivity, String str, String str2, Map map, Pair pair) {
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView;
        if ((!map.isEmpty()) && map.size() == 1) {
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(fragmentActivity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnText((CharSequence) CollectionsKt___CollectionsKt.first(map.keySet()));
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS40S0100000_2(map, 3603));
            duxInfoPanelDoubleBtnActionView = duxInfoPanelSingleBtnActionView;
        } else {
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView2 = new DuxInfoPanelDoubleBtnActionView(fragmentActivity, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            duxInfoPanelDoubleBtnActionView2.configLeftBtn((CharSequence) CollectionsKt___CollectionsKt.first(map.keySet()), new ACListenerS40S0100000_2(map, 3604));
            duxInfoPanelDoubleBtnActionView2.configRightBtn((CharSequence) CollectionsKt___CollectionsKt.last(map.keySet()), new ACListenerS40S0100000_2(map, 3605));
            duxInfoPanelDoubleBtnActionView = duxInfoPanelDoubleBtnActionView2;
        }
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivity, 0);
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        duxInfoPanelView.setTitle(str);
        duxInfoPanelView.setDesc(str2);
        if (i == InfoImageStyle.INSETTOP.getValue()) {
            duxInfoPanelView.getTopBannerView().setImageDrawable(drawable);
        } else if (i == InfoImageStyle.UNINSETTOP.getValue()) {
            duxInfoPanelView.getTopImgView().setImageDrawable(drawable);
        }
        duxInfoPanelView.H1(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        duxInfoPanelView.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return duxInfoPanelView;
    }
}
