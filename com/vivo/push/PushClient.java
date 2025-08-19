package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class PushClient extends a implements com.vivo.push.d.a {
    public static volatile PushClient sPushClient;
    public Context mContext;
    public boolean mIsInitSdk;
    public boolean mIsSdkInited = true;
    public com.vivo.push.d.a mSyncProfileInfo;

    private boolean isSdkInited() {
        return this.mIsSdkInited;
    }

    private boolean checkAgreePrivacyStatementAndInitSdk() {
        if (!com.vivo.push.restructure.a.a().e().l().isAgreePrivacyStatement()) {
            return false;
        }
        inidSdk(this.mContext);
        return true;
    }

    public void checkManifest() throws VivoPushException {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return;
        }
        m.a().b();
    }

    public String getAlias() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return null;
        }
        return m.a().i();
    }

    public List<String> getTopics() {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            return new ArrayList();
        }
        if (!isSdkInited()) {
            return new ArrayList();
        }
        m.a();
        return m.c();
    }

    public String getVersion() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return null;
        }
        return "504";
    }

    public boolean isSupport() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return false;
        }
        return m.a().d();
    }

    public int isSupportNewControlStrategies() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return -1;
        }
        return com.vivo.push.restructure.a.a().g().a();
    }

    public int isSupportSyncProfileInfo() {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return -1;
        }
        return com.vivo.push.restructure.a.a().g().b();
    }

    private void initialize() throws VivoPushException {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            return;
        }
        checkManifest();
        m mVarA = m.a();
        com.vivo.push.b.f fVar = new com.vivo.push.b.f();
        com.vivo.push.restructure.a.a();
        fVar.d();
        mVarA.a(fVar);
        com.vivo.push.util.t.d("PushClientManager", "startWork");
        if (!this.mIsSdkInited) {
            this.mIsSdkInited = true;
        }
    }

    private void checkParam(String str) {
        if (str != null) {
        } else {
            throw new IllegalArgumentException("PushManager String param should not be ".concat(String.valueOf(str)));
        }
    }

    private String getAppId(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return com.vivo.push.restructure.a.a().e().a();
    }

    private String getAppKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return com.vivo.push.restructure.a.a().e().c();
    }

    public static synchronized PushClient getInstance(Context context) {
        if (sPushClient == null) {
            sPushClient = new PushClient(context.getApplicationContext());
        }
        return sPushClient;
    }

    private void inidSdk(Context context) {
        synchronized (this) {
            if (!this.mIsInitSdk) {
                m.a().a(context);
                this.mIsInitSdk = true;
            }
        }
    }

    public void initialize(PushConfig pushConfig) throws VivoPushException {
        if (pushConfig != null) {
            com.vivo.push.restructure.a.a().e().a(pushConfig);
            initialize();
            return;
        }
        throw new VivoPushException("initialize error config is null");
    }

    public boolean isPushSupport(int i) {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return false;
        }
        return com.vivo.push.restructure.a.a().g().a(i);
    }

    @Override // com.vivo.push.a
    public void querySubscribeState(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk() && iPushActionListener != null) {
            iPushActionListener.onStateChanged(104);
        }
        if (!isSdkInited() && iPushActionListener != null) {
            iPushActionListener.onStateChanged(8011);
        }
        super.querySubscribeState(iPushActionListener);
    }

    public void setSystemModel(boolean z) {
        if (!checkAgreePrivacyStatementAndInitSdk() || !isSdkInited()) {
            return;
        }
        m.a().a(z);
    }

    public PushClient(Context context) {
        this.mContext = ContextDelegate.getContext(context);
        com.vivo.push.restructure.a.a().a(context);
        m.a().a(context);
        this.mSyncProfileInfo = new com.vivo.push.d.d();
    }

    @Override // com.vivo.push.d.a
    public void deleteAllProfileId(IPushRequestCallback<Integer> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            com.vivo.push.d.a aVar = this.mSyncProfileInfo;
            if (aVar != null) {
                aVar.deleteAllProfileId(iPushRequestCallback);
            }
        }
    }

    public void deleteRegid(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(8011);
                    return;
                }
                return;
            }
            super.deleteRegid(iPushActionListener, getAppId(""), getAppKey(""));
        }
    }

    @Override // com.vivo.push.a
    public void getRegId(IPushQueryActionListener iPushQueryActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushQueryActionListener != null) {
                iPushQueryActionListener.onFail(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushQueryActionListener != null) {
                    iPushQueryActionListener.onFail(8011);
                    return;
                }
                return;
            }
            super.getRegId(iPushQueryActionListener);
        }
    }

    @Override // com.vivo.push.d.a
    public void queryProfileIds(IPushRequestCallback<List<String>> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            com.vivo.push.d.a aVar = this.mSyncProfileInfo;
            if (aVar != null) {
                aVar.queryProfileIds(iPushRequestCallback);
            }
        }
    }

    public void turnOffPush(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(8011);
                    return;
                }
                return;
            }
            m.a().c(iPushActionListener, getAppId(""), getAppKey(""));
        }
    }

    public void turnOnPush(IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else {
            if (!isSdkInited()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(8011);
                    return;
                }
                return;
            }
            m.a().a(iPushActionListener, getAppId(""), getAppKey(""));
        }
    }

    @Override // com.vivo.push.d.a
    public void addProfileId(String str, IPushRequestCallback<Integer> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            com.vivo.push.d.a aVar = this.mSyncProfileInfo;
            if (aVar != null) {
                aVar.addProfileId(str, iPushRequestCallback);
            }
        }
    }

    public void bindAlias(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            checkParam(str);
            m.a().a(str, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    public void delTopic(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            ArrayList<String> arrayList = new ArrayList<>(1);
            arrayList.add(str);
            m.a().b(arrayList, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    @Override // com.vivo.push.d.a
    public void deleteProfileId(String str, IPushRequestCallback<Integer> iPushRequestCallback) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(104);
            }
        } else if (!isSdkInited()) {
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8011);
            }
        } else {
            com.vivo.push.d.a aVar = this.mSyncProfileInfo;
            if (aVar != null) {
                aVar.deleteProfileId(str, iPushRequestCallback);
            }
        }
    }

    public void setTopic(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            ArrayList<String> arrayList = new ArrayList<>(1);
            arrayList.add(str);
            m.a().a(arrayList, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }

    public void unBindAlias(String str, IPushActionListener iPushActionListener) {
        if (!checkAgreePrivacyStatementAndInitSdk()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(104);
            }
        } else if (!isSdkInited()) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(8011);
            }
        } else {
            checkParam(str);
            m.a().b(str, getAppId(""), getAppKey(""), iPushActionListener);
        }
    }
}
