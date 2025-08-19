package com.ss.android.ugc.aweme.profile.model;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes22.dex */
public class LocationViewModel extends ViewModel {
    public LiveData<RegionLevel> locationTree;

    public final LiveData Yk1(FragmentActivity fragmentActivity) {
        if (this.locationTree == null) {
            try {
                Zk1(fragmentActivity);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.loc69", "gloc1tre", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LiveData<RegionLevel> liveData = this.locationTree;
                if (liveData != null) {
                    liveData.setValue(new RegionLevel());
                } else {
                    this.locationTree = new MutableLiveData();
                }
            }
        }
        return this.locationTree;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0khx] */
    public final void Zk1(FragmentActivity fragmentActivity) throws IOException {
        ?? r9 = new Object() { // from class: X.0khx
            public String LIZ;

            public final void LIZ(RegionLevel regionLevel, BufferedReader bufferedReader, int i) {
                while (true) {
                    String line = this.LIZ;
                    this.LIZ = null;
                    if (line == null && (line = bufferedReader.readLine()) == null) {
                        return;
                    }
                    char[] charArray = line.toCharArray();
                    int length = charArray.length;
                    int i2 = 0;
                    for (int i3 = 0; i3 < length && charArray[i3] == ' '; i3++) {
                        i2++;
                    }
                    int i4 = i2 / 2;
                    int i5 = i + 1;
                    if (i5 == i4) {
                        String[] strArrSplit = line.trim().split("#");
                        RegionLevel regionLevel2 = new RegionLevel(strArrSplit[0], strArrSplit[1]);
                        regionLevel.add(regionLevel2);
                        LIZ(regionLevel2, bufferedReader, i5);
                    } else if (i == i4) {
                        this.LIZ = line;
                        return;
                    } else if (i > i4) {
                        this.LIZ = line;
                        return;
                    }
                }
            }
        };
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.locationTree = mutableLiveData;
        InputStream inputStreamOpen = fragmentActivity.getAssets().open("regiontree_in_order");
        RegionLevel regionLevel = new RegionLevel();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
        try {
            try {
                r9.LIZ(regionLevel, bufferedReader, -1);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.reg4", "pa", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                bufferedReader.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.uti.reg4", "pa", "java/io/IOException", ProfileManager.VERSION);
            }
            mutableLiveData.setValue(regionLevel);
        } catch (Throwable th) {
            try {
                bufferedReader.close();
                throw th;
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.uti.reg4", "pa", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }
}
