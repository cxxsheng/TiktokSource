package com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter;

import X.C1300600jqB;
import X.C1300700jqL;
import X.C1DA9;
import X.C1DAI;
import X.C1DAJ;
import X.C1DAQ;
import X.C1DAR;
import X.C1DBC;
import X.C2255821DAz;
import X.C510970Ju8;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.LastSelectInfo;
import com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.CommonVisiblePermissionItemPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.ExcludePermissionViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ExcludePermissionPresenter extends CommonVisiblePermissionItemPresenter {
    public final C1DAQ LJII;
    public ExcludePermissionViewModel LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.C1DAW
    public final C1DAJ LJIIIIZZ() {
        return this.LJII;
    }

    @Override // X.C1DAW
    public final C2255821DAz LJFF() {
        Integer value;
        List arrayList;
        MutableLiveData mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        PermissionPanelParams permissionPanelParams = this.LIZ;
        C1DAR c1dar = this.LIZIZ;
        C1300700jqL c1300700jqLLJI = LJI();
        if (c1300700jqLLJI != null && (mutableLiveData2 = c1300700jqLLJI.a) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        ExcludePermissionViewModel excludePermissionViewModel = this.LJIIIIZZ;
        if (excludePermissionViewModel == null || (mutableLiveData = excludePermissionViewModel.b) == null || (arrayList = (List) mutableLiveData.getValue()) == null) {
            arrayList = new ArrayList();
        }
        return new C2255821DAz(permissionPanelParams, c1dar, this, value, arrayList, 64);
    }

    @Override // X.C1DAW, X.C0WTE
    public final void onCreate() {
        ExcludePermissionViewModel excludePermissionViewModel;
        this.LJIIIIZZ = C1300600jqB.LIZ(this.LIZ);
        if ((!this.LIZ.getExcludeUserList().isEmpty()) && this.LIZ.isConsumerScene() && this.LIZ.getInitPermission() == this.LIZIZ.LIZIZ.getValue() && (excludePermissionViewModel = this.LJIIIIZZ) != null) {
            excludePermissionViewModel.getExcludeUser(this.LIZ.getAwemeId());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r2.intValue() == r1) goto L17;
     */
    @Override // X.C1DAW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r4 = this;
            super.LJIIJJI()
            com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.ExcludePermissionViewModel r0 = r4.LJIIIIZZ
            if (r0 == 0) goto L3a
            androidx.lifecycle.MutableLiveData r0 = r0.b
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
        L11:
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto L36
            X.0jqL r0 = r4.LJI()
            r3 = 1
            if (r0 == 0) goto L3c
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.EXCLUDE
            int r1 = r0.getValue()
            if (r2 == 0) goto L3c
            int r0 = r2.intValue()
            if (r0 != r1) goto L3c
        L36:
            r4.LJIILIIL()
            return
        L3a:
            r0 = 0
            goto L11
        L3c:
            X.0jqL r1 = r4.LJI()
            if (r1 == 0) goto L4d
            X.1DAR r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = r0.LIZIZ
            int r0 = r0.getValue()
            r1.Yk1(r0)
        L4d:
            r4.LJIIL(r3)
            r4.LIZLLL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.ExcludePermissionPresenter.LJIIJJI():void");
    }

    public final void LJIILIIL() {
        List list;
        Observable<LastSelectInfo> observableDoOnNext;
        MutableLiveData mutableLiveData;
        List list2;
        MutableLiveData mutableLiveData2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ExcludePermissionViewModel excludePermissionViewModel = this.LJIIIIZZ;
        String awemeId = null;
        mutableList = null;
        mutableList = null;
        List mutableList = null;
        if (excludePermissionViewModel != null && (mutableLiveData2 = excludePermissionViewModel.b) != null) {
            list = (List) mutableLiveData2.getValue();
        } else {
            list = null;
        }
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            ExcludePermissionViewModel excludePermissionViewModel2 = this.LJIIIIZZ;
            if (excludePermissionViewModel2 != null && (mutableLiveData = excludePermissionViewModel2.b) != null && (list2 = (List) mutableLiveData.getValue()) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            }
            observableDoOnNext = Observable.just(new LastSelectInfo(mutableList));
            Intrinsics.checkNotNull(observableDoOnNext);
        } else {
            if (!this.LIZ.isConsumerScene() || this.LIZ.getInitPermission() != PermissionItemType.EXCLUDE.getValue()) {
                z = false;
            }
            if (z) {
                awemeId = this.LIZ.getAwemeId();
            } else {
                this.LJIIIZ = false;
            }
            observableDoOnNext = CommonPanelApiManager.LIZIZ(awemeId).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 351), 25)).doOnError(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, (ExcludePermissionPresenter) linkedHashMap, (Map<String, String>) 94), 76)).doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, (ExcludePermissionPresenter) linkedHashMap, (Map<String, String>) 95), 76));
            Intrinsics.checkNotNull(observableDoOnNext);
        }
        C1DA9 c1da9 = UserSelectDialog.Companion;
        FragmentManager fragmentManager = this.LIZ.getFragmentManager();
        CommonPanelParams.Builder builder = new CommonPanelParams.Builder(new UserSelectCallBack() { // from class: X.1DB2
            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onDismiss() {
                UserSelectCallBack.DefaultImpls.onDismiss(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onUserSelect(java.util.List<com.ss.android.ugc.aweme.profile.model.User> r7) {
                /*
                    r6 = this;
                    if (r7 == 0) goto L4c
                    com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.ExcludePermissionPresenter r3 = r6.LIZ
                    r3.getClass()
                    boolean r0 = X.C410370FwG.LIZ(r7)
                    r5 = 1
                    if (r0 == 0) goto L80
                    X.0jqL r0 = r3.LJI()
                    r4 = 0
                    if (r0 == 0) goto L4d
                    androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
                    if (r0 == 0) goto L4d
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.EXCLUDE
                    int r1 = r0.getValue()
                    if (r2 == 0) goto L4d
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L4d
                L2d:
                    r2 = 0
                    if (r5 == 0) goto L4f
                    X.0jqL r1 = r3.LJI()
                    if (r1 == 0) goto L3f
                    com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.PUBLIC
                    int r0 = r0.getValue()
                    r1.Yk1(r0)
                L3f:
                    com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.ExcludePermissionViewModel r0 = r3.LJIIIIZZ
                    if (r0 == 0) goto L46
                    r0.Yk1(r2)
                L46:
                    r3.LJIIL(r4)
                    r3.LIZLLL()
                L4c:
                    return
                L4d:
                    r5 = 0
                    goto L2d
                L4f:
                    boolean r0 = com.ss.android.ugc.aweme.privacy.exp.PrivacyUserSelectListOptDowngrade.isDowngrade()
                    if (r0 == 0) goto L72
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r2 = r0.getApplicationContext()
                    android.content.Context r0 = r0.getApplicationContext()
                    android.content.res.Resources r1 = r0.getResources()
                    r0 = 2131848151(0x7f116bd7, float:1.93298E38)
                    java.lang.String r0 = r1.getString(r0)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
                    r0.show()
                    return
                L72:
                    com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.ExcludePermissionViewModel r0 = r3.LJIIIIZZ
                    if (r0 == 0) goto L79
                    r0.Yk1(r2)
                L79:
                    r3.LJIIL(r4)
                    r3.LIZLLL()
                    return
                L80:
                    com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.ExcludePermissionViewModel r0 = r3.LJIIIIZZ
                    if (r0 == 0) goto L87
                    r0.Yk1(r7)
                L87:
                    X.0jqL r1 = r3.LJI()
                    if (r1 == 0) goto L96
                    com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.EXCLUDE
                    int r0 = r0.getValue()
                    r1.Yk1(r0)
                L96:
                    r3.LJIIL(r5)
                    r3.LIZLLL()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DB2.onUserSelect(java.util.List):void");
            }
        });
        builder.setTitle("不给谁看");
        builder.setAwemeId(this.LIZ.getAwemeId());
        builder.setMaxSelectSize(100);
        builder.setNeedFilterNotSeeMe(false);
        builder.setNeedFilterBlackList(false);
        builder.setAutoSelectLastUser(this.LJIIIZ);
        builder.setLastSelectData(observableDoOnNext);
        builder.setEnterFrom(this.LIZ.getScene().getValue());
        CommonPanelParams commonPanelParamsBuild = builder.build();
        c1da9.getClass();
        C1DA9.LIZ(fragmentManager, commonPanelParamsBuild);
    }

    @Override // X.C1DAW
    public final void LJIIJ(LifecycleOwner owner) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ExcludePermissionViewModel excludePermissionViewModel = this.LJIIIIZZ;
        if (excludePermissionViewModel != null && (mutableLiveData = excludePermissionViewModel.b) != null) {
            mutableLiveData.observe(owner, new C510970Ju8(new ALambdaS932S0100000_48(this, 352)));
        }
    }

    public final void LJIIL(boolean z) {
        List<User> mutableList;
        ExcludePermissionViewModel excludePermissionViewModel;
        MutableLiveData mutableLiveData;
        List list;
        if (this.LIZ.getNeedStore()) {
            AsyncService.Companion companion = AsyncService.Companion;
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy().LIZJ(z);
            C1DBC privacySettingsKevaProxy = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingsKevaProxy();
            if (z && (excludePermissionViewModel = this.LJIIIIZZ) != null && (mutableLiveData = excludePermissionViewModel.b) != null && (list = (List) mutableLiveData.getValue()) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            privacySettingsKevaProxy.LIZLLL(mutableList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DAI, X.1DAQ] */
    public ExcludePermissionPresenter(final C1DAR permissionItemParams, final PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        ?? r2 = new C1DAI(permissionItemParams, params) { // from class: X.1DAQ
            public final Lazy LJIIJ;

            @Override // X.C1DAI
            public final boolean LJIIIIZZ() {
                return !TextUtils.isEmpty(LJIIJ());
            }

            @Override // X.C1DAI
            public final int LJI() {
                MutableLiveData mutableLiveData;
                List list;
                ExcludePermissionViewModel excludePermissionViewModel = (ExcludePermissionViewModel) this.LJIIJ.getValue();
                if (excludePermissionViewModel != null && (mutableLiveData = excludePermissionViewModel.b) != null && (list = (List) mutableLiveData.getValue()) != null) {
                    return list.size();
                }
                return 0;
            }

            @Override // X.C1DAI
            public final boolean LJIIIZ() {
                AutoRTLImageView autoRTLImageView;
                if (!TextUtils.isEmpty(LJIIJ()) || ((autoRTLImageView = this.LJIIIIZZ) != null && autoRTLImageView.getVisibility() == 0)) {
                    return false;
                }
                return true;
            }

            public final String LJIIJ() {
                int size;
                List list;
                MutableLiveData mutableLiveData;
                MutableLiveData mutableLiveData2;
                List list2;
                ExcludePermissionViewModel excludePermissionViewModel = (ExcludePermissionViewModel) this.LJIIJ.getValue();
                if (excludePermissionViewModel != null && (mutableLiveData2 = excludePermissionViewModel.b) != null && (list2 = (List) mutableLiveData2.getValue()) != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                ExcludePermissionViewModel excludePermissionViewModel2 = (ExcludePermissionViewModel) this.LJIIJ.getValue();
                if (excludePermissionViewModel2 != null && (mutableLiveData = excludePermissionViewModel2.b) != null) {
                    list = (List) mutableLiveData.getValue();
                } else {
                    list = null;
                }
                return C1068980dob.LIZ(size, list).getFirst();
            }

            @Override // X.C1DAI
            public final String LJFF() {
                List list;
                MutableLiveData mutableLiveData;
                MutableLiveData mutableLiveData2;
                List list2;
                StringBuilder sb = new StringBuilder();
                String strLIZ = AnonymousClass1165.LIZ("exclusion");
                int size = 0;
                if (strLIZ != null && strLIZ.length() != 0) {
                    sb.append(strLIZ);
                } else {
                    sb.append(LIZJ(R.string.__res_0x7f116c2c));
                }
                if (!TextUtils.isEmpty(LJIIJ())) {
                    sb.append(" · ");
                    ExcludePermissionViewModel excludePermissionViewModel = (ExcludePermissionViewModel) this.LJIIJ.getValue();
                    if (excludePermissionViewModel != null && (mutableLiveData2 = excludePermissionViewModel.b) != null && (list2 = (List) mutableLiveData2.getValue()) != null) {
                        size = list2.size();
                    }
                    ExcludePermissionViewModel excludePermissionViewModel2 = (ExcludePermissionViewModel) this.LJIIJ.getValue();
                    if (excludePermissionViewModel2 != null && (mutableLiveData = excludePermissionViewModel2.b) != null) {
                        list = (List) mutableLiveData.getValue();
                    } else {
                        list = null;
                    }
                    sb.append(C1068980dob.LIZ(size, list).getSecond());
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(permissionItemParams, params);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                this.LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS573S0200000_48(this, params, 75));
            }
        };
        r2.LJIIIZ = new ALambdaS932S0100000_48(this, 353);
        this.LJII = r2;
        this.LJIIIZ = true;
    }
}
