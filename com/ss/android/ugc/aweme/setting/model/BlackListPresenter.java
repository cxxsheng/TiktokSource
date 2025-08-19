package com.ss.android.ugc.aweme.setting.model;

import X.C2396831IlS;
import X.C821330W3s;
import X.InterfaceC1046440dEF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class BlackListPresenter extends BaseListPresenter<BlackListModel> {
    public final String LJJJJZI() {
        T t2 = this.mModel;
        if (t2 != 0) {
            int iLJIILIIL = ((BlackListModel) t2).LJIILIIL();
            if (iLJIILIIL != 0) {
                if (iLJIILIIL != 1) {
                    if (iLJIILIIL == 2) {
                        return "not_see_it_list";
                    }
                    return null;
                }
                return "block_it_see_me_list";
            }
            return "block_list";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String str;
        final HashMap map = new HashMap();
        T t2 = this.mModel;
        if (t2 != 0 && t2.getData() != null && ((BaseResponse) this.mModel.getData()).extra != null) {
            map.put("log_id", ((BaseResponse) this.mModel.getData()).extra.logid);
        }
        T t3 = this.mModel;
        if (t3 != 0 && t3.getData() != null) {
            List<User> list = ((BlackList) this.mModel.getData()).blockList;
            if (list != null && !list.isEmpty()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("is_empty_list", str);
        }
        PrivacyPermissionService.LIZIZ.LJJIFFI(C821330W3s.LIZ(1, "awe_privacy_user_block_result", LJJJJZI(), new Function1() { // from class: X.1DBy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((C821320W3r) obj).LJI = map;
                return null;
            }
        }));
        T t4 = this.mModel;
        if (t4 != 0 && t4.getData() != null) {
            K k = this.mView;
            if (k instanceof InterfaceC1046440dEF) {
                ((InterfaceC1046440dEF) k).o0(((BlackList) this.mModel.getData()).hotsoonHasMore, ((BlackList) this.mModel.getData()).hotsoonText, ((BlackList) this.mModel.getData()).hasMore);
            }
            if (((BlackList) this.mModel.getData()).blockList != null) {
                C2396831IlS.LIZIZ.LIZLLL(((BlackListModel) this.mModel).LJIILIIL(), ((BlackList) this.mModel.getData()).blockList);
            }
        }
        super.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        final HashMap map = new HashMap();
        T t2 = this.mModel;
        if (t2 != 0 && t2.getData() != null && ((BaseResponse) this.mModel.getData()).extra != null) {
            map.put("log_id", PrivacyPermissionService.LIZIZ.LJJI(exc));
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        final int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        final String strLJJIJ = privacyPermissionService.LJJIJ(exc);
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_user_block_result", LJJJJZI(), new Function1() { // from class: X.1DBx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = iLJJIIZI;
                String str = strLJJIJ;
                Map<String, String> map2 = map;
                C821320W3r c821320W3r = (C821320W3r) obj;
                c821320W3r.LJ = i;
                c821320W3r.LJFF = str;
                c821320W3r.LJI = map2;
                return null;
            }
        }));
        super.onFailed(exc);
    }
}
