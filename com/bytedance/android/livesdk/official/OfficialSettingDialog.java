package com.bytedance.android.livesdk.official;

import X.AbstractC1128204Mr;
import X.AbstractC212611182c;
import X.C0XNL;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1673506aA;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes34.dex */
public class OfficialSettingDialog extends Dialog implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
    public static int WIDTH_DP = 261;
    public SeekBar mAlphaSeekBar;
    public View mBarrageSettingBody;
    public List<Button> mButtons;
    public String mCurQualityName;
    public boolean mIsPortrait;
    public LinearLayout mQualityContainer;
    public Room mRoom;
    public View mRootView;
    public SeekBar mSizeSeekBar;

    public void com_bytedance_android_livesdk_official_OfficialSettingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_official_OfficialSettingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_official_OfficialSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_official_OfficialSettingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    private boolean checkResolutionAvailable() {
        Room room = this.mRoom;
        if (room != null && room.getStreamUrl() != null && this.mRoom.getStreamUrl().getLiveCoreSDKData() != null && this.mRoom.getStreamUrl().getLiveCoreSDKData().getDefaultQuality() != null && !TextUtils.isEmpty(this.mRoom.getStreamUrl().getLiveCoreSDKData().getDefaultQuality().name)) {
            return true;
        }
        return false;
    }

    private void initQualityContainer() {
        Room room = this.mRoom;
        if (room != null && room.getStreamUrl() != null) {
            if (this.mRoom.isMultiPullDataValid()) {
                ArrayList arrayList = new ArrayList(this.mRoom.getStreamUrl().getQualityList());
                Collections.reverse(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) it.next();
                    addQuality(quality.name, R.id._1eh_res_0x7f0ab275, quality);
                    if (this.mButtons.size() >= 5) {
                        break;
                    }
                }
            } else {
                ArrayList arrayList2 = new ArrayList(this.mRoom.getStreamUrl().getQualities());
                Collections.reverse(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    addQuality(str, R.id._1ei_res_0x7f0ab276, str);
                    if (this.mButtons.size() >= 5) {
                        break;
                    }
                }
            }
            Iterator<Button> it3 = this.mButtons.iterator();
            while (it3.hasNext()) {
                int iIndexOf = this.mButtons.indexOf(it3.next());
                View childAt = this.mQualityContainer.getChildAt(iIndexOf);
                if (iIndexOf != this.mButtons.size() - 1 && childAt != null) {
                    UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id.zop), 0);
                }
            }
        }
    }

    private void initView() {
        this.mBarrageSettingBody = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.sg_);
        this.mAlphaSeekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.akw);
        this.mSizeSeekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.ygu);
        this.mQualityContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.shk);
        this.mAlphaSeekBar.setOnSeekBarChangeListener(this);
        this.mSizeSeekBar.setOnSeekBarChangeListener(this);
        this.mSizeSeekBar.setProgress((int) (LivePluginProperties.BARRAGE_SIZE.LIZ().floatValue() * 100.0f));
        this.mAlphaSeekBar.setProgress((int) (LivePluginProperties.BARRAGE_ALPHA.LIZ().floatValue() * 100.0f));
        initQualityContainer();
        Room room = this.mRoom;
        if (room != null && !room.getRoomAuthStatus().isEnableLandscapeChat() && !this.mIsPortrait) {
            this.mBarrageSettingBody.setVisibility(8);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_official_OfficialSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(OfficialSettingDialog officialSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(officialSettingDialog, false);
        }
        officialSettingDialog.com_bytedance_android_livesdk_official_OfficialSettingDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(OfficialSettingDialog officialSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(officialSettingDialog, true);
        }
        officialSettingDialog.com_bytedance_android_livesdk_official_OfficialSettingDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(OfficialSettingDialog officialSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(officialSettingDialog, false);
        }
        officialSettingDialog.com_bytedance_android_livesdk_official_OfficialSettingDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a4a, (ViewGroup) null);
            this.mRootView = viewInflate;
            setContentView(viewInflate);
            if (getWindow() != null) {
                getWindow().setLayout((int) UIUtils.dip2Px(getContext(), WIDTH_DP), -1);
                getWindow().setGravity(8388613);
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
                getWindow().setDimAmount(0.0f);
            }
            initView();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.off4.off33", "oc", "java/lang/Exception", ProfileManager.VERSION);
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StackTraceElement[] stackTrace = e.getStackTrace();
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIILJJIL(stackTrace, 6);
        }
    }

    public void com_bytedance_android_livesdk_official_OfficialSettingDialog__onClick$___twin___(View view) {
        if (view.getId() == R.id.cc_) {
            HashMap map = new HashMap();
            if (view.getTag(R.id._1eh_res_0x7f0ab275) != null) {
                switchQuality((Button) view, ((LiveCoreSDKData.Quality) view.getTag(R.id._1eh_res_0x7f0ab275)).name);
                RxBus.LIZJ().LIZ(new LiveSwitchVideoQualityEvent((String) view.getTag(R.id._1ei_res_0x7f0ab276), (String) view.getTag(R.id._1ek_res_0x7f0ab278), (String) view.getTag(R.id._1ej_res_0x7f0ab277), (LiveCoreSDKData.Quality) view.getTag(R.id._1eh_res_0x7f0ab275)));
                map.put("definition", ((LiveCoreSDKData.Quality) view.getTag(R.id._1eh_res_0x7f0ab275)).name);
            } else {
                switchQuality((Button) view, (String) view.getTag(R.id._1ei_res_0x7f0ab276));
                RxBus.LIZJ().LIZ(new LiveSwitchVideoQualityEvent((String) view.getTag(R.id._1ei_res_0x7f0ab276), (String) view.getTag(R.id._1ek_res_0x7f0ab278), (String) view.getTag(R.id._1ej_res_0x7f0ab277), null));
                map.put("definition", view.getTag(R.id._1ei_res_0x7f0ab276));
            }
            if (checkResolutionAvailable()) {
                map.put("old_definition", this.mRoom.getStreamUrl().getLiveCoreSDKData().getDefaultQuality().name);
            } else {
                map.put("old_definition", "");
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZIZ = "live_detail";
            c274780Aj3.LIZ = "live";
            c274780Aj3.LJFF = "other";
            iLiveLoggerLIZLLL.sendLog("definition_setting", map, Room.class, c274780Aj3);
            dismiss();
        }
    }

    public static void com_bytedance_android_livesdk_official_OfficialSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(OfficialSettingDialog officialSettingDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_official_OfficialSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(officialSettingDialog, view);
        } else {
            OperateMonitor.onClick(view, officialSettingDialog.getClass().getName());
            com_bytedance_android_livesdk_official_OfficialSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(officialSettingDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_official_OfficialSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(OfficialSettingDialog officialSettingDialog, View view) {
        String simpleName;
        officialSettingDialog.com_bytedance_android_livesdk_official_OfficialSettingDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(officialSettingDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.off4.off33", "com_bytedance_android_livesdk_official_OfficialSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void switchQuality(Button button, String str) {
        this.mCurQualityName = str;
        for (Button button2 : this.mButtons) {
            button2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06213a));
            button2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            button2.setTypeface(Typeface.DEFAULT);
        }
        button.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062139));
        button.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
        button.setTypeface(Typeface.DEFAULT_BOLD);
    }

    public OfficialSettingDialog(Context context, Room room, boolean z) {
        super(context, R.style.__res_0x7f120ba2);
        this.mButtons = new ArrayList();
        this.mRoom = room;
        this.mIsPortrait = z;
        if (room.getStreamUrl() == null) {
            return;
        }
        if (room.isMultiPullDataValid()) {
            this.mCurQualityName = room.getStreamUrl().getMultiStreamDefaultQualityName();
        } else {
            this.mCurQualityName = room.getStreamUrl().getDefaultQuality();
        }
    }

    private void addQuality(String str, int i, Object obj) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3fcb, (ViewGroup) null);
        Button button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cc_);
        button.setText(str);
        button.setTag(i, obj);
        button.setTag(R.id._1ek_res_0x7f0ab278, this.mRoom.buildPullUrl(str));
        button.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
        button.setTag(R.id._1ej_res_0x7f0ab277, this.mRoom.getSdkParams(str));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        this.mButtons.add(button);
        LinearLayout linearLayout = this.mQualityContainer;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        }
        if (str.equals(this.mCurQualityName)) {
            switchQuality(button, str);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar.getId() == R.id.akw) {
            PluginProperty<Float> pluginProperty = LivePluginProperties.BARRAGE_ALPHA;
            Float fValueOf = Float.valueOf(i / 100.0f);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, fValueOf);
        } else if (seekBar.getId() == R.id.ygu) {
            PluginProperty<Float> pluginProperty2 = LivePluginProperties.BARRAGE_SIZE;
            Float fValueOf2 = Float.valueOf(i / 100.0f);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, fValueOf2);
        }
        if (z) {
            C1673506aA.LIZ().LIZLLL(ToolbarButton.BARRAGE, new AbstractC1128204Mr() { // from class: X.07Dz
            });
        }
    }
}
