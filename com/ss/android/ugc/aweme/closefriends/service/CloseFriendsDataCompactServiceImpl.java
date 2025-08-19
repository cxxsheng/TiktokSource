package com.ss.android.ugc.aweme.closefriends.service;

import X.C1149160ftv;
import X.C1402460mUT;
import X.C1919730zwm;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.exp.CloseFriendsRelationRefactorSettings;
import com.ss.android.ugc.aweme.closefriends.relation.CommitCFStruct;
import com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsDataCompactServiceImpl implements ICloseFriendsDataCompactService {
    public static volatile CloseFriendsDataCompactServiceImpl LIZ;

    public static CloseFriendsDataCompactServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (CloseFriendsDataCompactServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsDataCompactServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final int LIZ() {
        return CloseFriendsDataService.INSTANCE.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final Observable<Boolean> ensureCacheLoaded() {
        return CloseFriendsDataService.INSTANCE.ensureCacheLoaded();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final int getMyCfCount() {
        return CloseFriendsDataService.INSTANCE.getMyCfCount();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final C1149160ftv LJ() {
        Lazy lazy = CloseFriendsRelationRefactorSettings.LIZ;
        return (C1149160ftv) CloseFriendsRelationRefactorSettings.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final void LIZJ(List<CommitCFStruct> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) items).iterator();
        while (it.hasNext()) {
            CommitCFStruct commitCFStruct = (CommitCFStruct) it.next();
            String uid = commitCFStruct.getUid();
            if (uid != null) {
                if (CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
                    if (commitCFStruct.getCloseFriendType() == 3) {
                        arrayList.add(uid);
                    } else if (commitCFStruct.getCloseFriendType() == 2) {
                        arrayList2.add(uid);
                    }
                } else if (commitCFStruct.getCfStatus() == 1) {
                    arrayList.add(uid);
                } else {
                    arrayList2.add(uid);
                }
            }
        }
        EventBusWrapper.post(new C1402460mUT(arrayList, arrayList2));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final void LIZLLL(User user) {
        if (user == null) {
            return;
        }
        int iLIZIZ = CloseFriendsDataService.INSTANCE.LIZIZ(user.getUid());
        String strLIZ = C1919730zwm.LIZ(user);
        user.setCloseFriendType(iLIZIZ);
        boolean z = true;
        if (iLIZIZ != 1 && iLIZIZ != 3) {
            z = false;
        }
        user.setIsCloseFriend(ObjectExtKt.toInt(z));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUserCfStatusWithGlobalCache, ");
        sb.append(strLIZ);
        sb.append(" -> ");
        sb.append(C1919730zwm.LIZ(user));
        RelationLog.i("cf_relation", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final void LIZIZ(int i, String str, String str2, boolean z) {
        String string = str2;
        if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            if (i == 18) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111060);
            } else if (string == null || string.length() == 0) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11106d);
            }
            Intrinsics.checkNotNull(string);
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), string, null, null, 0, false, null, false, 252, null);
            return;
        }
        if (!z) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113382);
            return;
        }
        if (i == 18) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f113380);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str3 = String.format(string2, Arrays.copyOf(new Object[]{99}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            DuxToast.showText(applicationContext, str3);
            return;
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11337b);
    }
}
