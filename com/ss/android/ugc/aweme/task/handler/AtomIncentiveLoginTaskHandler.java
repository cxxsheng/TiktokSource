package com.ss.android.ugc.aweme.task.handler;

import X.C02I2;
import X.C0CZ6;
import X.C1103920eix;
import X.C1104750ekI;
import X.C1104770ekK;
import X.C1104870ekU;
import X.C1104890ekW;
import X.C1104920ekZ;
import X.C2004307mQ;
import X.InterfaceC1104850ekS;
import X.InterfaceC1104900ekX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import com.ss.android.ugc.aweme.task.handler.AtomIncentiveLoginTaskHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class AtomIncentiveLoginTaskHandler extends BaseUGBizTaskHandler<C02I2> implements InterfaceC1104850ekS {
    public final String THEME_ID;
    public IAccountUserService.IAccountUserChangeListener mAccountChangeListener;
    public IEventTask mEventTask;
    public boolean mHasAccountLoginIn;
    public boolean mHasLoginSuccess;
    public final Object mLoginLock;

    @Override // com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler
    public void onBizExtraDataUpdate(C02I2 c02i2) {
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler
    public void afterTaskFinished() {
        super.afterTaskFinished();
        IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener = this.mAccountChangeListener;
        if (iAccountUserChangeListener != null) {
            AccountProxyService.userService().removeUserChangeListener(iAccountUserChangeListener);
        }
    }

    public AtomIncentiveLoginTaskHandler() {
        super("incentive_login");
        this.THEME_ID = "themeid";
        this.mLoginLock = new Object();
    }

    public final void tryDoFinishAction() {
        synchronized (this.mLoginLock) {
            if (this.mHasAccountLoginIn && this.mHasLoginSuccess) {
                super.notifyTaskFinish(null);
                IEventTask iEventTask = this.mEventTask;
                if (iEventTask != null) {
                    iEventTask.stop();
                }
                C1104920ekZ mProvideTask = getMProvideTask();
                if (mProvideTask != null) {
                    C1104890ekW.LIZLLL(mProvideTask, "BaseUGBizTaskHandler");
                }
                this.mEventTask = null;
            } else {
                ALog.i(getTAG(), "wait account login success");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler
    public void tryStartTask() throws JSONException {
        String strLJIIIIZZ;
        String strLIZ;
        if (getMProvideTask() != null && isTaskTimeValid()) {
            setFirstStartTaskTime();
            synchronized (getMTaskStateLock()) {
                strLJIIIIZZ = null;
                if (getMTaskState() == getSTATE_IDLE() || getMTaskState() == getSTATE_NONE()) {
                    BaseUGBizTaskHandler.setTaskState$default(this, getSTATE_RUNNING(), false, 2, null);
                }
            }
            C1104920ekZ mProvideTask = getMProvideTask();
            if (mProvideTask != null) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                String str = this.THEME_ID;
                C02I2 mBizExtraData = getMBizExtraData();
                if (mBizExtraData == null || (strLIZ = mBizExtraData.LIZ()) == null) {
                    strLIZ = "";
                }
                map.put(str, strLIZ);
                arrayList.add(new C0CZ6("login_success", map, 0));
                mProvideTask.LJIILIIL(new C1104870ekU("log", new C2004307mQ(arrayList)));
                C1104890ekW.LIZLLL(mProvideTask, "BaseUGBizTaskHandler");
                IEventTask iEventTaskLIZJ = C1104890ekW.LIZJ(mProvideTask, "BaseUGBizTaskHandler", new InterfaceC1104900ekX() { // from class: X.0ekO
                    @Override // X.InterfaceC1104900ekX
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1104900ekX
                    public final boolean LJ() {
                        return true;
                    }

                    @Override // X.InterfaceC1104900ekX
                    public final boolean LIZJ(IEventTask eventTask) {
                        Intrinsics.checkNotNullParameter(eventTask, "eventTask");
                        if (this.LIZ.getMProvideTask() != null && this.LIZ.isTaskTimeValid()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1104900ekX
                    public final boolean LIZLLL(IEventTask eventTask) {
                        Intrinsics.checkNotNullParameter(eventTask, "eventTask");
                        ALog.i(this.LIZ.getTAG(), "did finish");
                        AtomIncentiveLoginTaskHandler atomIncentiveLoginTaskHandler = this.LIZ;
                        synchronized (atomIncentiveLoginTaskHandler.mLoginLock) {
                            atomIncentiveLoginTaskHandler.mHasLoginSuccess = true;
                            atomIncentiveLoginTaskHandler.tryDoFinishAction();
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1104900ekX
                    public final boolean LIZIZ(IEventTask eventTask, String eventName, Map<String, ? extends Object> map2) {
                        String string;
                        Object obj;
                        Intrinsics.checkNotNullParameter(eventTask, "eventTask");
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        if (map2 != null && (obj = map2.get(this.LIZ.THEME_ID)) != null) {
                            string = obj.toString();
                        } else {
                            string = null;
                        }
                        String tag = this.LIZ.getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the theme id is ");
                        sb.append(string);
                        ALog.i(tag, StringBuilderCache.release(sb));
                        return this.LIZ.checkCanUploadTask(string);
                    }
                });
                this.mEventTask = iEventTaskLIZJ;
                iEventTaskLIZJ.start();
            }
            if (this.mAccountChangeListener == null) {
                IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0ekP
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final String getListenerTag() {
                        return "AtomIncentiveLoginTaskHandler";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserInfoUpdate(User user, User newUser) {
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserSwitched(User oldUser, User newUser) {
                        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogin(User user) {
                        ALog.i(this.a.getTAG(), "user login");
                        AtomIncentiveLoginTaskHandler atomIncentiveLoginTaskHandler = this.a;
                        synchronized (atomIncentiveLoginTaskHandler.mLoginLock) {
                            atomIncentiveLoginTaskHandler.mHasAccountLoginIn = true;
                            atomIncentiveLoginTaskHandler.tryDoFinishAction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogout(User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        AtomIncentiveLoginTaskHandler atomIncentiveLoginTaskHandler = this.a;
                        synchronized (atomIncentiveLoginTaskHandler.mLoginLock) {
                            atomIncentiveLoginTaskHandler.mHasAccountLoginIn = false;
                        }
                    }
                };
                AccountProxyService.userService().addUserChangeListener(iAccountUserChangeListener);
                this.mAccountChangeListener = iAccountUserChangeListener;
            }
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start task ");
            C1104920ekZ mProvideTask2 = getMProvideTask();
            if (mProvideTask2 != null) {
                strLJIIIIZZ = mProvideTask2.LJIIIIZZ();
            }
            sb.append(strLJIIIIZZ);
            ALog.i(tag, StringBuilderCache.release(sb));
            return;
        }
        ALog.i(getTAG(), "task is not valid");
    }

    private final boolean isLoginDataValid(C02I2 c02i2) {
        String strLIZ;
        if (c02i2 == null || (strLIZ = c02i2.LIZ()) == null || strLIZ.length() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1104850ekS
    public boolean hasThemeId(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        C02I2 mBizExtraData = getMBizExtraData();
        if (mBizExtraData != null) {
            return Intrinsics.areEqual(mBizExtraData.LIZ(), themeId);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkCanUploadTask(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.getMBizExtraData()
            X.02I2 r0 = (X.C02I2) r0
            if (r0 == 0) goto L12
            java.lang.String r1 = r0.LIZ()
        Lc:
            java.lang.Object r2 = r3.getMTaskStateLock()
            monitor-enter(r2)
            goto L14
        L12:
            r1 = 0
            goto Lc
        L14:
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r0 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE     // Catch: java.lang.Throwable -> L3b
            boolean r0 = r0.isNotNullOrEmpty(r1)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L38
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L38
            int r1 = r3.getMTaskState()     // Catch: java.lang.Throwable -> L3b
            int r0 = r3.getSTATE_RUNNING()     // Catch: java.lang.Throwable -> L3b
            if (r1 == r0) goto L36
            int r1 = r3.getMTaskState()     // Catch: java.lang.Throwable -> L3b
            int r0 = r3.getSTATE_FINISH()     // Catch: java.lang.Throwable -> L3b
            if (r1 != r0) goto L38
        L36:
            r0 = 1
            goto L39
        L38:
            r0 = 0
        L39:
            monitor-exit(r2)
            return r0
        L3b:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.AtomIncentiveLoginTaskHandler.checkCanUploadTask(java.lang.String):boolean");
    }

    @Override // X.InterfaceC1104850ekS
    public C02I2 getLoginPreData(boolean z) {
        String strLIZ;
        C02I2 bizExtraData = getBizExtraData();
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call getLoginPreData once, the theme id is ");
        if (bizExtraData != null) {
            strLIZ = bizExtraData.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        ALog.i(tag, StringBuilderCache.release(sb));
        return bizExtraData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler
    public C02I2 parseBizExtraData(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (C02I2) getMGson().fromJson(str, C02I2.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.ato7", "pabizexd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler
    public void parseParams(C1103920eix params) {
        List<C1104920ekZ> listLJ;
        Object next;
        Intrinsics.checkNotNullParameter(params, "params");
        Object objLJII = params.LJII();
        if (objLJII != null) {
            if (objLJII instanceof List) {
                boolean z = true;
                for (Object obj : (List) objLJII) {
                    if (obj instanceof C1104770ekK) {
                        C1104750ekI c1104750ekILIZJ = ((C1104770ekK) obj).LIZJ();
                        if (c1104750ekILIZJ != null && (listLJ = c1104750ekILIZJ.LJ()) != null) {
                            Iterator<T> it = listLJ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    C1104920ekZ c1104920ekZ = (C1104920ekZ) next;
                                    if (Intrinsics.areEqual(c1104920ekZ.LJIIIIZZ(), "incentive_login") || Intrinsics.areEqual(c1104920ekZ.LJIIIIZZ(), "incentive_login_f") || Intrinsics.areEqual(c1104920ekZ.LJIIIIZZ(), "incentive_login_mole_f")) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1104920ekZ c1104920ekZ2 = (C1104920ekZ) next;
                            if (c1104920ekZ2 != null) {
                                setMProvideTask(c1104920ekZ2);
                                parseBizExtraData();
                                z = false;
                            } else {
                                ALog.i(getTAG(), "find task fail");
                            }
                        }
                    } else {
                        ALog.w(getTAG(), "params type error, not SingleUndertakeBizInitData");
                    }
                }
                if (!z) {
                    return;
                }
            } else {
                ALog.w(getTAG(), "param type error, not a list");
            }
        }
        ALog.i(getTAG(), "current no task to run, and clear all task");
        doParamInvalid();
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler
    public boolean isBizExtraDataUpdate(C02I2 c02i2, C02I2 c02i22) {
        int iLIZIZ;
        int iLIZIZ2;
        if (c02i2 != null) {
            iLIZIZ = c02i2.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        if (c02i22 != null) {
            iLIZIZ2 = c02i22.LIZIZ();
        } else {
            iLIZIZ2 = 0;
        }
        if (iLIZIZ > iLIZIZ2) {
            return false;
        }
        return true;
    }
}
