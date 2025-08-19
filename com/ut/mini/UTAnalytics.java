package com.ut.mini;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.a.a.a;
import com.alibaba.a.b.b;
import com.alibaba.a.b.c;
import com.alibaba.a.b.d.i;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ut.mini.base.UTMIVariables;
import com.ut.mini.core.appstatus.UTMCAppStatusRegHelper;
import com.ut.mini.core.sign.IUTRequestAuthentication;
import com.ut.mini.core.sign.UTBaseRequestAuthentication;
import com.ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import com.ut.mini.internal.UTTeamWork;
import com.ut.mini.sdkevents.UTMI1010_2001Event;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class UTAnalytics {
    public static UTAnalytics a;
    public boolean M;
    public boolean N;

    /* renamed from: a, reason: collision with other field name */
    public UTTracker f93a;
    public Map<String, UTTracker> w = new HashMap();
    public Map<String, UTTracker> x = new HashMap();

    public UTAnalytics() {
        UTMI1010_2001Event uTMI1010_2001Event = new UTMI1010_2001Event();
        UTMCAppStatusRegHelper.registerAppStatusCallbacks(uTMI1010_2001Event);
        UTMIVariables.getInstance().setUTMI1010_2001EventInstance(uTMI1010_2001Event);
    }

    public static synchronized UTAnalytics getInstance() {
        if (a == null) {
            a = new UTAnalytics();
        }
        return a;
    }

    public synchronized UTTracker getDefaultTracker() {
        if (this.f93a == null) {
            this.f93a = new UTTracker();
        }
        if (this.f93a == null) {
            i.a("getDefaultTracker error", "Fatal Error,must call setRequestAuthentication method first.");
        }
        return this.f93a;
    }

    public synchronized UTTracker getTracker(String str) {
        if (TextUtils.isEmpty(str)) {
            i.a("getTracker", "TrackId is null.");
            return null;
        }
        if (this.w.containsKey(str)) {
            return this.w.get(str);
        }
        UTTracker uTTracker = new UTTracker();
        uTTracker.q(str);
        this.w.put(str, uTTracker);
        return uTTracker;
    }

    public synchronized UTTracker getTrackerByAppkey(String str) {
        if (TextUtils.isEmpty(str)) {
            i.a("getTracker", "TrackId is null.");
            return null;
        }
        if (this.x.containsKey(str)) {
            return this.x.get(str);
        }
        UTTracker uTTracker = new UTTracker();
        uTTracker.r(str);
        this.x.put(str, uTTracker);
        return uTTracker;
    }

    public void setAppApplicationInstance(Application application) {
        b.a().a(application);
        a.a(application);
    }

    public void setAppApplicationInstance(Application application, IUTApplication iUTApplication) {
        try {
            if (this.M) {
                return;
            }
            if (application == null || iUTApplication == null || application.getApplicationContext() == null) {
                throw new IllegalArgumentException("application and callback must not be null");
            }
            getInstance().setContext(application.getApplicationContext());
            getInstance().setAppApplicationInstance(application);
            if (iUTApplication.isUTLogEnable()) {
                getInstance().turnOnDebug();
            }
            getInstance().setChannel(iUTApplication.getUTChannel());
            getInstance().setAppVersion(iUTApplication.getUTAppVersion());
            getInstance().setRequestAuthentication(iUTApplication.getUTRequestAuthInstance());
            this.N = true;
            this.M = true;
        } catch (Throwable th) {
            try {
                i.a((String) null, th);
            } catch (Throwable unused) {
            }
        }
    }

    public void setAppApplicationInstance4sdk(Application application, IUTApplication iUTApplication) {
        try {
            if (this.N) {
                return;
            }
            if (application == null || iUTApplication == null || application.getApplicationContext() == null) {
                throw new IllegalArgumentException("application and callback must not be null");
            }
            getInstance().setContext(application.getApplicationContext());
            getInstance().setAppApplicationInstance(application);
            if (iUTApplication.isUTLogEnable()) {
                getInstance().turnOnDebug();
            }
            getInstance().setChannel(iUTApplication.getUTChannel());
            getInstance().setAppVersion(iUTApplication.getUTAppVersion());
            getInstance().setRequestAuthentication(iUTApplication.getUTRequestAuthInstance());
            this.N = true;
        } catch (Throwable th) {
            try {
                i.a((String) null, th);
            } catch (Throwable unused) {
            }
        }
    }

    public void setAppVersion(String str) {
        b.a().a(str);
    }

    public void setChannel(String str) {
        a.a(str);
    }

    public void setContext(Context context) {
        b.a().a(context);
        if (context != null) {
            UTTeamWork.getInstance().initialized();
        }
    }

    public void setRequestAuthentication(IUTRequestAuthentication iUTRequestAuthentication) {
        if (iUTRequestAuthentication == null) {
            i.a("setRequestAuthentication", "Fatal Error,pRequestAuth must not be null.");
        }
        if (!(iUTRequestAuthentication instanceof UTBaseRequestAuthentication)) {
            a.a(true, iUTRequestAuthentication.getAppkey(), null, ((UTSecuritySDKRequestAuthentication) iUTRequestAuthentication).getAuthCode());
            return;
        }
        String appkey = iUTRequestAuthentication.getAppkey();
        UTBaseRequestAuthentication uTBaseRequestAuthentication = (UTBaseRequestAuthentication) iUTRequestAuthentication;
        a.a(false, appkey, uTBaseRequestAuthentication.getAppSecret(), uTBaseRequestAuthentication.isEncode() ? ProfileManager.VERSION : "0");
    }

    public void turnOffAutoPageTrack() {
        UTPageHitHelper.getInstance().turnOffAutoPageTrack();
    }

    public void turnOnDebug() {
        b.a().c();
    }

    public void updateSessionProperties(Map<String, String> map) {
        Map<String, String> mapD = c.a().d();
        HashMap map2 = new HashMap();
        if (mapD != null) {
            map2.putAll(mapD);
        }
        map2.putAll(map);
        c.a().a(map2);
    }

    public void updateUserAccount(String str, String str2) {
        b.a().a(str, str2);
    }

    public void userRegister(String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            str2 = "userRegister";
            str3 = "Fatal Error,usernick can not be null or empty!";
        } else {
            UTTracker defaultTracker = getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(new UTOriginalCustomHitBuilder("UT", 1006, str, null, null, null).build());
                return;
            } else {
                str2 = "Record userRegister event error";
                str3 = "Fatal Error,must call setRequestAuthentication method first.";
            }
        }
        i.a(str2, str3);
    }
}
