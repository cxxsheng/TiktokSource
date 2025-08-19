package com.ss.android.ugc.aweme.im.sdk.module.session.rips.dbmigrate;

import X.C01G4;
import X.C1866550yZ0;
import X.C1866930yZc;
import X.C20433614qh;
import com.bytedance.im.core.client.callback.OnImDbMigrateListener;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DBMigrateLogic extends BasicRipsLogic<C1866550yZ0> implements OnImDbMigrateListener {
    public IIMSdkDBHelper mDbHelper;

    @Override // com.bytedance.im.core.client.callback.OnImDbMigrateListener
    public void onMigrateStart() {
        postState(AFLambdaS394S0000000_36.get$arr$(101));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        if (C01G4.LIZ(1)) {
            C1866930yZc.LIZ().getClass();
            IIMSdkDBHelper iIMSdkDBHelperLJIIJJI = C20433614qh.LJIIJJI();
            this.mDbHelper = iIMSdkDBHelperLJIIJJI;
            if (iIMSdkDBHelperLJIIJJI != null) {
                iIMSdkDBHelperLJIIJJI.registerImDbMigrateListener(this);
                return;
            }
            return;
        }
        C1866930yZc.LIZ().getClass();
        C20433614qh.LJIIJJI().registerImDbMigrateListener(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        if (C01G4.LIZ(1)) {
            IIMSdkDBHelper iIMSdkDBHelper = this.mDbHelper;
            if (iIMSdkDBHelper != null) {
                iIMSdkDBHelper.unRegisterImDbMigrateListener(this);
            }
            this.mDbHelper = null;
            return;
        }
        C1866930yZc.LIZ().getClass();
        C20433614qh.LJIIJJI().unRegisterImDbMigrateListener(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        C1866930yZc.LIZ().getClass();
        if (C20433614qh.LJIIJJI().isDbMigrating()) {
            setState(AFLambdaS394S0000000_36.get$arr$(102));
        } else {
            setState(AFLambdaS394S0000000_36.get$arr$(103));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBMigrateLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.bytedance.im.core.client.callback.OnImDbMigrateListener
    public void onMigrateEnd(boolean z) {
        postState(AFLambdaS394S0000000_36.get$arr$(100));
    }
}
