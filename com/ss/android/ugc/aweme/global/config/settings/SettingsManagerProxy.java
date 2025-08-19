package com.ss.android.ugc.aweme.global.config.settings;

import X.C14YS;
import X.C14YU;
import X.C14YV;
import Y.ARunnableS377S0100000_41;
import com.ss.android.ugc.aweme.lego.utils.LazyInitUtils;
import com.ss.android.ugc.aweme.legoImp.configservice.ApplicationSettingsListenerProviderImpl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes37.dex */
public final class SettingsManagerProxy {
    public final C14YS settingManager;
    public final AtomicInteger settingManagerLock;

    public static SettingsManagerProxy inst() {
        return C14YU.LIZ;
    }

    public void notifySettingsChange() {
        addApplicationWatchers();
        this.settingManager.LIZ();
    }

    public SettingsManagerProxy() {
        this.settingManagerLock = new AtomicInteger(0);
        this.settingManager = new C14YS();
    }

    public void addApplicationWatchers() {
        if (this.settingManagerLock.get() < 2) {
            LazyInitUtils.initValueSafe(this.settingManagerLock, new ARunnableS377S0100000_41(this, 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addApplicationWatchers$0() {
        if (ApplicationSettingsListenerProviderImpl.LIZLLL() != null) {
            List<C14YV> listLIZJ = ApplicationSettingsListenerProviderImpl.LIZLLL().LIZJ();
            if (listLIZJ != null) {
                Iterator<C14YV> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    this.settingManager.LIZIZ(it.next(), false);
                }
            }
            ApplicationSettingsListenerProviderImpl.LIZLLL().LIZ();
        }
    }

    public void removeSettingsWatcher(C14YV c14yv) {
        addApplicationWatchers();
        C14YS c14ys = this.settingManager;
        synchronized (c14ys.LIZ) {
            c14ys.LIZIZ.remove(c14yv);
        }
    }

    public void registerSettingsWatcher(C14YV c14yv, boolean z) {
        this.settingManager.LIZIZ(c14yv, z);
    }
}
