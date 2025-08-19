package com.bytedance.common.model;

import X.C0HAY;
import X.InterfaceC448870HcA;
import X.InterfaceC448890HcC;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.common.push.interfaze.AbProvider;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.push.interfaze.IPushCommonEventSender;
import com.ss.android.message.util.ToolUtils;

/* loaded from: classes3.dex */
public class PushCommonConfiguration {
    public AbProvider mAbProvider;
    public int mAid;
    public String mAppName;
    public Application mApplication;
    public String mChannel;
    public ClientDisplayFeature mClientDisplayFeature;
    public boolean mEnableAlog;
    public boolean mEnableLazy;
    public boolean mEnableRealTimeReportEvent;
    public InterfaceC448890HcC mExtraParams;
    public String mHost;
    public InterfaceC448870HcA mI18nCommonParams;
    public IPushCommonConfiguration mIPushCommonConfiguration = new IPushCommonConfiguration() { // from class: com.bytedance.common.model.PushCommonConfiguration.1
        @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
        public boolean hasAgreedForPrivacyDialog() {
            return !TextUtils.isEmpty(ToolUtils.LJIIL(C0HAY.LIZ));
        }
    };
    public IPushCommonEventSender mIPushCommonEventSender;
    public boolean mIsBoe;
    public boolean mIsDebugMode;
    public boolean mIsLaunchFromIcon;
    public boolean mIsThroughMsgEncrypt;
    public String mProcess;
    public String mSelfAid;
    public int mUpdateVersionCode;
    public int mVersionCode;
    public String mVersionName;
}
