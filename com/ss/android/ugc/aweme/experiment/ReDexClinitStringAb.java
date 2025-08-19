package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;

@ABKey(ReDexClinitStringAb.REPO)
/* loaded from: classes.dex */
public final class ReDexClinitStringAb {

    @Group("intern-string&clinit-1")
    public static final int CLINIT_1 = 4;

    @Group("intern-string&clinit-2")
    public static final int CLINIT_2 = 3;

    @Group("intern-string&clinit-5")
    public static final int CLINIT_5 = 2;

    @Group("intern-string&clinit-all")
    public static final int CLINIT_ALL = 5;

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLE = 0;
    public static final ReDexClinitStringAb INSTANCE = new ReDexClinitStringAb();
    public static final String KEY = "abTest";

    @Group("intern-string")
    public static final int ONLY_STR = 1;
    public static final String REPO = "redex_clinit_string_ab";
    public static volatile int abTest;

    public final void initValue() {
        if (ProcessUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            abTest = Keva.getRepo(REPO).getInt(KEY, 0);
        }
    }

    public final void update() {
        Keva.getRepo(REPO).storeInt(KEY, ABManager.getInstance().getIntValue(true, REPO, 31744, 0));
    }
}
