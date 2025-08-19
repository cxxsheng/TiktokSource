package com.ss.android.ugc.aweme.cmtmanager.ab;

import X.C1046950dF4;
import X.C1046960dF5;
import X.C1047910dGc;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_manager_select_items")
/* loaded from: classes18.dex */
public final class CmtManagerSelectConfig {

    @Group(isDefault = true, value = "对照组：线上")
    public static final C1047910dGc LIZ;
    public static final Lazy LIZIZ;

    public static void LIZ() {
        C1046950dF4 c1046950dF4;
        boolean z;
        C1046960dF5[] c1046960dF5ArrLIZ = ((C1047910dGc) LIZIZ.getValue()).LIZ();
        if (c1046960dF5ArrLIZ != null) {
            for (C1046960dF5 c1046960dF5 : c1046960dF5ArrLIZ) {
                List<C1046950dF4> listLIZIZ = c1046960dF5.LIZIZ();
                if (listLIZIZ != null) {
                    int size = listLIZIZ.size();
                    for (int i = 0; i < size; i++) {
                        List<C1046950dF4> listLIZIZ2 = c1046960dF5.LIZIZ();
                        if (listLIZIZ2 != null && (c1046950dF4 = listLIZIZ2.get(i)) != null) {
                            if (i == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1046950dF4.LIZJ = z;
                        }
                    }
                }
            }
        }
    }

    static {
        C1047910dGc c1047910dGc = new C1047910dGc(new C1046960dF5[0]);
        C1046960dF5 c1046960dF5 = new C1046960dF5("", "", new ArrayList());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c1046960dF5.LIZLLL(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a03));
        c1046960dF5.LJFF("comment_mgt_people");
        c1046960dF5.LJ(CollectionsKt__CollectionsKt.mutableListOf(new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a04), "all_relation", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a05), "fans", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f110a06), "friend", false, 0, "", "")));
        C1046960dF5 c1046960dF52 = new C1046960dF5("", "", new ArrayList());
        c1046960dF52.LIZLLL(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1109e4));
        c1046960dF52.LJFF("comment_mgt_char");
        c1046960dF52.LJ(CollectionsKt__CollectionsKt.mutableListOf(new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1109e5), "all_comments", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1109f8), "not_replied", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1109f9), "question", false, 0, "", ""), new C1046950dF4(appContextManager.getApplicationContext().getString(R.string.__res_0x7f1109ed), "long", false, 0, "", "")));
        c1047910dGc.LIZIZ(new C1046960dF5[]{c1046960dF5, c1046960dF52});
        LIZ = c1047910dGc;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(59));
    }
}
