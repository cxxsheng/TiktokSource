package com.bytedance.ott.sourceui.api.plugin.view;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.HostThemeMode;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener;
import com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class DYFeedCastPluginLoadingView extends AbsCastSourcePluginLoadingView implements ICastPluginSearchView {
    public DYFeedCastPluginLoadingView$controllerLoadedListener$1 controllerLoadedListener;
    public WeakReference<ICastPluginSearchDialog> dialogWR;
    public boolean hasLoggedPageShow;
    public long loadPluginTimestamp;
    public final ScreenMode screenMode;
    public TextView tvLoadFailed;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HostThemeMode.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[HostThemeMode.LIGHT_MODE.ordinal()] = 1;
            iArr[HostThemeMode.DARK_MODE.ordinal()] = 2;
        }
    }

    private final int getBtnBackground(boolean z, boolean z2) {
        return (z || z2) ? R.drawable.__res_0x7f085c71 : R.drawable.__res_0x7f085c72;
    }

    public boolean com_bytedance_ott_sourceui_api_plugin_view_DYFeedCastPluginLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ott_sourceui_api_plugin_view_DYFeedCastPluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView
    public int getLayout() {
        if (this.screenMode == ScreenMode.PORTRAIT) {
            return R.layout.__res_0x7f0d357b;
        }
        return R.layout.__res_0x7f0d357c;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws JSONException {
        super.onDetachedFromWindow();
        if (CastSourceUIManager.INSTANCE.getCastingDevice() == null) {
            CastSourceUIApiAppLogEvent.INSTANCE.exit();
        }
    }

    public final void showSearchView() {
        WeakReference<ICastPluginSearchDialog> weakReference;
        ICastPluginSearchDialog iCastPluginSearchDialog;
        View castSearchView;
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if ((config == null || config.getPluginLoadingTest() != 2) && this.screenMode == ScreenMode.PORTRAIT && (weakReference = this.dialogWR) != null && (iCastPluginSearchDialog = weakReference.get()) != null) {
            ICastPluginLoader controller = getController();
            if (controller != null) {
                castSearchView = controller.getCastSearchView(getContext(), getDepend());
            } else {
                castSearchView = null;
            }
            iCastPluginSearchDialog.changeView(castSearchView);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        if (this.screenMode == ScreenMode.PORTRAIT) {
            setOnBackClick(new ALambdaS879S0100000_48(this, 34));
            setOnRetryClick(new ALambdaS879S0100000_48(this, 35));
            ICastPluginLoader controller = getController();
            boolean z = false;
            if (controller == null) {
                updateViewStatus(2);
            } else {
                if (controller.hasLoadedController()) {
                    showSearchView();
                    return;
                }
                controller.setPluginLoadListener(this.controllerLoadedListener);
                this.loadPluginTimestamp = SystemClock.uptimeMillis();
                ICastPluginLoader controller2 = getController();
                if (controller2 != null) {
                    ICastPluginLoader.DefaultImpls.loadPlugin$default(controller2, false, 1, null);
                }
            }
            if (!this.hasLoggedPageShow) {
                this.hasLoggedPageShow = true;
                CastSourceUIApiAppLogEvent castSourceUIApiAppLogEvent = CastSourceUIApiAppLogEvent.INSTANCE;
                ICastSourceUIDepend depend = getDepend();
                if (this.screenMode == ScreenMode.LANDSCAPE) {
                    z = true;
                }
                castSourceUIApiAppLogEvent.sendPluginPageShow(depend, z);
            }
        }
    }

    public final void updateBackground() {
        HostThemeMode themeMode;
        String str;
        int i;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HostThemeMode themeMode2 = null;
        boolean z2 = true;
        if (this.screenMode == ScreenMode.LANDSCAPE) {
            str = "#D9000000";
        } else {
            ICastSourceUIDepend depend = getDepend();
            if (depend != null) {
                themeMode = depend.getThemeMode();
            } else {
                themeMode = null;
            }
            str = "#FFFFFF";
            if (themeMode != null && (i = WhenMappings.$EnumSwitchMapping$0[themeMode.ordinal()]) != 1 && i == 2) {
                str = "#161823";
            }
        }
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            View contentView = getContentView();
            if (contentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.mtc)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.v.DYFeedCastPluginLoadingView", "updateBackground", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.screenMode == ScreenMode.LANDSCAPE) {
            z = true;
        } else {
            z = false;
        }
        ICastSourceUIDepend depend2 = getDepend();
        if (depend2 != null) {
            themeMode2 = depend2.getThemeMode();
        }
        if (themeMode2 != HostThemeMode.DARK_MODE) {
            z2 = false;
        }
        Integer contentColor = getContentColor(z, z2);
        Integer contentColor40 = getContentColor40(z, z2);
        if (contentColor != null) {
            int iIntValue = contentColor.intValue();
            TextView retryTv = getRetryTv();
            if (retryTv != null) {
                retryTv.setTextColor(iIntValue);
            }
        }
        if (contentColor40 != null) {
            contentColor40.intValue();
            TextView textView = this.tvLoadFailed;
            if (textView != null) {
                textView.setTextColor(contentColor40.intValue());
            }
        }
        TextView retryTv2 = getRetryTv();
        if (retryTv2 != null) {
            retryTv2.setBackgroundResource(getBtnBackground(z, z2));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.ICastPluginSearchView
    public void setDialog(ICastPluginSearchDialog iCastPluginSearchDialog) {
        if (iCastPluginSearchDialog != null) {
            this.dialogWR = new WeakReference<>(iCastPluginSearchDialog);
        }
    }

    private final Integer safeParseColor(String str) {
        try {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.v.DYFeedCastPluginLoadingView", "safpacol", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    private final Integer getContentColor(boolean z, boolean z2) {
        if (!z && !z2) {
            return safeParseColor("#161823");
        }
        return safeParseColor("#FFFFFF");
    }

    private final Integer getContentColor40(boolean z, boolean z2) {
        if (!z && !z2) {
            return safeParseColor("#66161823");
        }
        return safeParseColor("#66FFFFFF");
    }

    public static boolean com_bytedance_ott_sourceui_api_plugin_view_DYFeedCastPluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DYFeedCastPluginLoadingView dYFeedCastPluginLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dYFeedCastPluginLoadingView.com_bytedance_ott_sourceui_api_plugin_view_DYFeedCastPluginLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dYFeedCastPluginLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.DYFeedCastPluginLoadingView", "com_bytedance_ott_sourceui_api_plugin_view_DYFeedCastPluginLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ott.sourceui.api.plugin.view.DYFeedCastPluginLoadingView$controllerLoadedListener$1] */
    public DYFeedCastPluginLoadingView(Context context, AttributeSet attributeSet, int i, ICastPluginLoader iCastPluginLoader, final ICastSourceUIDepend iCastSourceUIDepend, ScreenMode screenMode) {
        super(context, attributeSet, i, iCastSourceUIDepend, iCastPluginLoader);
        this.screenMode = screenMode;
        this.controllerLoadedListener = new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.plugin.view.DYFeedCastPluginLoadingView$controllerLoadedListener$1
            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onSuccess() throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(iCastSourceUIDepend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, true, 0, null, "cast");
                this.this$0.showSearchView();
            }

            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onFailed(int i2, String str) throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(iCastSourceUIDepend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, false, i2, str, "cast");
                this.this$0.updateViewStatus(2);
            }
        };
        this.tvLoadFailed = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._2mo_res_0x7f0aba0b);
        updateBackground();
    }
}
