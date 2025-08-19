package com.ss.android.ugc.aweme.sandbox.impl;

import X.C12Z4;
import X.C15M0;
import X.C1831060xdl;
import X.C21569919Mw;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class OpenPlatformDevelopModeService implements IOpenPlatformDevelopModeService {
    public static volatile OpenPlatformDevelopModeService LIZ;

    public static OpenPlatformDevelopModeService LIZIZ() {
        if (LIZ == null) {
            synchronized (OpenPlatformDevelopModeService.class) {
                if (LIZ == null) {
                    LIZ = new OpenPlatformDevelopModeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean hasDevelopModeFileMark() {
        C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        Application application = ApplicationHolder.getApplication();
        c21569919MwLJ.getClass();
        return C21569919Mw.LJII(application);
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDevelopMode() {
        C21569919Mw.LJ().getClass();
        return C21569919Mw.LJIIIZ();
    }

    public static IOpenPlatformDevelopModeService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenPlatformDevelopModeService.class, false);
        if (serviceFromMap != null) {
            return (IOpenPlatformDevelopModeService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final Interceptor getSandboxInterceptor() {
        C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        Application application = ApplicationHolder.getApplication();
        c21569919MwLJ.getClass();
        return new C12Z4(c21569919MwLJ, application);
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDevelopModeBindUser() {
        if (C21569919Mw.LJ().LIZLLL.get(C21569919Mw.LJI()) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final List<String> getBindDevelopAppListCache() {
        List<DevelopApp> listLIZJ = C21569919Mw.LJ().LIZJ();
        if (listLIZJ.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DevelopApp> it = listLIZJ.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAppId());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean shouldDevelopModeEntranceVisible() {
        C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        Application application = ApplicationHolder.getApplication();
        c21569919MwLJ.getClass();
        boolean zLJIIIIZZ = C21569919Mw.LJIIIIZZ(application);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("should develop mode entrance visible:");
        sb.append(zLJIIIIZZ);
        ALog.i("OpenPlatformDevelopModeService", StringBuilderCache.release(sb));
        return zLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDebugMpInDevelopMode(String str) {
        if (str == null || !isDevelopMode() || !isDebugBindMiniApp(str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isSandboxMpInDevelopMode(String str) {
        if (str == null || !isDevelopMode() || !isSandboxBindMiniApp(str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isSandboxBindMiniApp(String str) {
        C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        c21569919MwLJ.getClass();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ArrayList arrayList = (ArrayList) c21569919MwLJ.LIZLLL();
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((DevelopApp) it.next()).getAppId(), str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean isDebugBindMiniApp(String str) {
        List<DevelopApp> arrayList;
        C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        c21569919MwLJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C1831060xdl c1831060xdl = c21569919MwLJ.LIZLLL.get(C21569919Mw.LJI());
            if (c1831060xdl != null) {
                arrayList = c1831060xdl.LIZ();
            } else {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.isEmpty()) {
                Iterator<DevelopApp> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().getAppId(), str)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final void tryInitDevelopMode(List<String> list) {
        ALog.i("OpenPlatformDevelopModeService", "try init develop mode");
        final C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        Application application = ApplicationHolder.getApplication();
        synchronized (c21569919MwLJ) {
            boolean zLJII = C21569919Mw.LJII(application);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check develop file mark before add intercept: ");
            sb.append(zLJII);
            ALog.i("DevelopManager", StringBuilderCache.release(sb));
            if (zLJII) {
                c21569919MwLJ.LIZIZ = list;
                c21569919MwLJ.LJIILJJIL(application);
            }
            if (C21569919Mw.LJIIIIZZ(application)) {
                AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.19Mt
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final String getListenerTag() {
                        return "DevelopManager";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final void onAccountResult(int i, boolean z, int i2, User user) {
                        if (z) {
                            if (i != 3 && i != 5) {
                                if (i == 1 || i == 2) {
                                    ALog.i("DevelopManager", "login, try verify develop user");
                                    C21569919Mw c21569919Mw = c21569919MwLJ;
                                    c21569919Mw.getClass();
                                    c21569919Mw.LJIILIIL("login", new C21569519Ms());
                                    return;
                                }
                                return;
                            }
                            ALog.i("DevelopManager", "logout, clear develop mode");
                        }
                    }
                });
                final boolean zLJIIIZ = C21569919Mw.LJIIIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do init, isDevelopMode = ");
                sb2.append(zLJIIIZ);
                ALog.i("DevelopManager", StringBuilderCache.release(sb2));
                c21569919MwLJ.LJIILIIL("develop mode init", new C15M0() { // from class: X.19Mx
                    @Override // X.C15M0
                    public final void onFail(int i, String str) throws JSONException {
                        c21569919MwLJ.LIZJ = true;
                        if (zLJIIIZ) {
                            C19L3.LIZ(!((ArrayList) c21569919MwLJ.LIZLLL()).isEmpty());
                        }
                    }

                    @Override // X.C15M0
                    public final void LIZ(List<DevelopApp> list2, boolean z) throws JSONException {
                        c21569919MwLJ.LIZJ = true;
                        if (z) {
                            C21569919Mw c21569919Mw = c21569919MwLJ;
                            Application application2 = ApplicationHolder.getApplication();
                            c21569919Mw.getClass();
                            BdpAppKVUtil.getInstance().getProcessSafeSp(application2, C21569919Mw.LJFF()).edit().putBoolean("restartAfterBindingSandbox", true).apply();
                        }
                        if (zLJIIIZ) {
                            C19L3.LIZ(z);
                        }
                    }
                });
            } else {
                c21569919MwLJ.LIZJ = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final void getLatestBindDevelopAppList(final Function1<? super List<String>, Unit> function1, final Function2<? super Integer, ? super String, Unit> function2) {
        C21569919Mw.LJ().LJIILIIL("get latest app list", new C15M0() { // from class: X.0xdk
            @Override // X.C15M0
            public final void onFail(int i, String str) {
                function2.invoke(Integer.valueOf(i), str);
            }

            @Override // X.C15M0
            public final void LIZ(List<DevelopApp> list, boolean z) {
                if (list.isEmpty()) {
                    function1.invoke(null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<DevelopApp> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getAppId());
                }
                function1.invoke(arrayList);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService
    public final boolean exitDevelopMode(String str, String str2, boolean z) {
        C21569919Mw.LJ().LIZIZ(ApplicationHolder.getApplication(), z);
        return true;
    }
}
