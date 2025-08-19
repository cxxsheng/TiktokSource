package com.bytedance.minigame.merge.appbase.uicomponents.settings;

import X.C0XNL;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener;
import com.bytedance.minigame.merge.appbase.uicomponents.buttons.BdpUISwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class AppCommonPermissionSettingView extends FrameLayout implements CompoundButton.OnCheckedChangeListener, LanguageChangeListener {
    public Map<Integer, Boolean> changeMap;
    public BdpAppContext mAppContext;
    public FrameLayout mAppbrandDotContent;
    public FrameLayout mAppbrandMore;
    public TextView mNoPermissionText;
    public TextView mPermissionText;
    public View mScrollView;
    public View mTitleBarMenuLayout;

    public boolean com_bytedance_minigame_merge_appbase_uicomponents_settings_AppCommonPermissionSettingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_uicomponents_settings_AppCommonPermissionSettingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setExtraPermissionList() {
    }

    private AuthorizationService getPermissionService() {
        return (AuthorizationService) this.mAppContext.getService(AuthorizationService.class);
    }

    private View createDividerView() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, 1));
        linearLayout.setBackgroundResource(R.color.__res_0x7f0613de);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), 15.0f);
        view.setBackgroundResource(R.color.__res_0x7f0604dd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        linearLayout.addView(view);
        return linearLayout;
    }

    private void init() {
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d255a, this);
        this.mScrollView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.no2);
        this.mNoPermissionText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nod);
        this.mPermissionText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.no4);
        String appName = HostAppInfoUtil.getHostInfo().getAppName();
        ArrayList arrayList = new ArrayList();
        AuthorizeManager authorizeManager = getPermissionService().getAuthorizeManager();
        for (BdpPermission bdpPermission : authorizeManager.getUserDefinablePermissionList()) {
            if (authorizeManager.hasRequestedBefore(bdpPermission)) {
                arrayList.add(new PermissionData(bdpPermission.getPermissionId(), bdpPermission.getPermissionName(this.mAppContext.getApplicationContext()), authorizeManager.isGranted(bdpPermission)));
            }
        }
        if (!arrayList.isEmpty()) {
            UIUtils.setViewVisibility(this.mNoPermissionText, 8);
            UIUtils.setViewVisibility(this.mScrollView, 0);
            this.mPermissionText.setText(getContext().getString(R.string.__res_0x7f115c83, appName));
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nmt);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            for (int i = 0; i < arrayList.size(); i++) {
                if (i != 0) {
                    linearLayout.addView(createDividerView());
                }
                linearLayout.addView(createPermissionView(layoutInflaterFrom, linearLayout, (PermissionData) arrayList.get(i)));
            }
            return;
        }
        UIUtils.setViewVisibility(this.mNoPermissionText, 0);
        UIUtils.setViewVisibility(this.mScrollView, 8);
        this.mNoPermissionText.setText(getContext().getString(R.string.__res_0x7f115c81, appName));
    }

    public AppCommonPermissionSettingView(BdpAppContext bdpAppContext) {
        super(bdpAppContext.getApplicationContext());
        this.changeMap = new HashMap();
        this.mAppContext = bdpAppContext;
        init();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.changeMap.put(Integer.valueOf(((Integer) compoundButton.getTag()).intValue()), Boolean.valueOf(z));
    }

    public static boolean com_bytedance_minigame_merge_appbase_uicomponents_settings_AppCommonPermissionSettingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppCommonPermissionSettingView appCommonPermissionSettingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appCommonPermissionSettingView.com_bytedance_minigame_merge_appbase_uicomponents_settings_AppCommonPermissionSettingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appCommonPermissionSettingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.uic1.set1.AppCommonPermissionSettingView", "com_bytedance_minigame_merge_appbase_uicomponents_settings_AppCommonPermissionSettingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static final class PermissionData implements Serializable {
        public boolean isGranted;
        public String name;
        public int permission;

        public PermissionData(int i, String str, boolean z) {
            this.permission = i;
            this.name = str;
            this.isGranted = z;
        }
    }

    private View createPermissionView(LayoutInflater layoutInflater, LinearLayout linearLayout, PermissionData permissionData) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2557, linearLayout, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nn__res_0x7f0a5bbb)).setText(permissionData.name);
        BdpUISwitch bdpUISwitch = (BdpUISwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no3);
        bdpUISwitch.setTag(Integer.valueOf(permissionData.permission));
        bdpUISwitch.setChecked(permissionData.isGranted);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(bdpUISwitch, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
