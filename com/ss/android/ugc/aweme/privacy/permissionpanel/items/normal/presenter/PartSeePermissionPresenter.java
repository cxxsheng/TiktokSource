package com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter;

import X.C1300700jqL;
import X.C1DA9;
import X.C1DAI;
import X.C1DAJ;
import X.C1DAP;
import X.C1DAR;
import X.C2255821DAz;
import X.C510980Ju9;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.exp.PrivacyUserSelectListOptDowngrade;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.LastSelectInfo;
import com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.CommonVisiblePermissionItemPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.PartSeePermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.PartSeePermissionViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PartSeePermissionPresenter extends CommonVisiblePermissionItemPresenter {
    public final C1DAP LJII;

    @Override // X.C1DAW
    public final C1DAJ LJIIIIZZ() {
        return this.LJII;
    }

    @Override // X.C1DAW, X.C0WTE
    public final void onCreate() {
        PartSeePermissionViewModel partSeePermissionViewModelLJII = LJII();
        if (partSeePermissionViewModelLJII != null) {
            partSeePermissionViewModelLJII.Yk1();
        }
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
        PartSeePermissionViewModel partSeePermissionViewModelLJII = LJII();
        if (partSeePermissionViewModelLJII == null || (mutableLiveData = partSeePermissionViewModelLJII.c) == null || (arrayList = (List) mutableLiveData.getValue()) == null) {
            arrayList = new ArrayList();
        }
        return new C2255821DAz(permissionPanelParams, c1dar, this, value, arrayList, 64);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (r2.intValue() == r1) goto L17;
     */
    @Override // X.C1DAW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r3 = this;
            super.LJIIJJI()
            com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.PartSeePermissionViewModel r0 = r3.LJII()
            if (r0 == 0) goto L3b
            androidx.lifecycle.MutableLiveData r0 = r0.c
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
        L13:
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto L37
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L3d
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L3d
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.PART_SEE
            int r1 = r0.getValue()
            if (r2 == 0) goto L3d
            int r0 = r2.intValue()
            if (r0 != r1) goto L3d
        L37:
            r3.LJIIL()
            return
        L3b:
            r0 = 0
            goto L13
        L3d:
            X.0jqL r1 = r3.LJI()
            if (r1 == 0) goto L4e
            X.1DAR r0 = r3.LIZIZ
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = r0.LIZIZ
            int r0 = r0.getValue()
            r1.Yk1(r0)
        L4e:
            r3.LIZLLL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.PartSeePermissionPresenter.LJIIJJI():void");
    }

    public final void LJIIL() {
        List list;
        boolean z;
        String awemeId;
        Observable<LastSelectInfo> element;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        FragmentManager childFragmentManager;
        List mutableList;
        MutableLiveData mutableLiveData;
        List list2;
        MutableLiveData mutableLiveData2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PartSeePermissionViewModel partSeePermissionViewModelLJII = LJII();
        FragmentManager supportFragmentManager = null;
        if (partSeePermissionViewModelLJII != null && (mutableLiveData2 = partSeePermissionViewModelLJII.c) != null) {
            list = (List) mutableLiveData2.getValue();
        } else {
            list = null;
        }
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            PartSeePermissionViewModel partSeePermissionViewModelLJII2 = LJII();
            if (partSeePermissionViewModelLJII2 != null && (mutableLiveData = partSeePermissionViewModelLJII2.c) != null && (list2 = (List) mutableLiveData.getValue()) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            } else {
                mutableList = null;
            }
            element = Observable.just(new LastSelectInfo(mutableList));
            z2 = true;
        } else {
            if (this.LIZ.isConsumerScene() && this.LIZ.getInitPermission() == PermissionItemType.PART_SEE.getValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                awemeId = this.LIZ.getAwemeId();
                z2 = true;
            } else {
                awemeId = "0";
            }
            element = CommonPanelApiManager.LIZJ(awemeId).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 359), 26)).doOnError(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 360), 77)).doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(linkedHashMap, (Map<String, String>) 361), 77));
        }
        LifecycleOwner outerLifecycleOwner = this.LIZ.getOuterLifecycleOwner();
        if ((outerLifecycleOwner instanceof Fragment) && (fragment = (Fragment) outerLifecycleOwner) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            supportFragmentManager = childFragmentManager;
        } else {
            LifecycleOwner outerLifecycleOwner2 = this.LIZ.getOuterLifecycleOwner();
            if ((outerLifecycleOwner2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) outerLifecycleOwner2) != null) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            }
        }
        C1DA9 c1da9 = UserSelectDialog.Companion;
        CommonPanelParams.Builder builder = new CommonPanelParams.Builder(new UserSelectCallBack() { // from class: X.1DB1
            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onDismiss() {
                UserSelectCallBack.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack
            public final void onUserSelect(List<User> list3) {
                MutableLiveData<Integer> mutableLiveData3;
                PartSeePermissionViewModel partSeePermissionViewModelLJII3;
                PartSeePermissionPresenter partSeePermissionPresenter = this.LIZ;
                partSeePermissionPresenter.getClass();
                if (C410370FwG.LIZ(list3)) {
                    boolean zIsDowngrade = PrivacyUserSelectListOptDowngrade.isDowngrade();
                    if (!zIsDowngrade && (partSeePermissionViewModelLJII3 = partSeePermissionPresenter.LJII()) != null) {
                        partSeePermissionViewModelLJII3.Zk1(null);
                    }
                    C1300700jqL c1300700jqLLJI = partSeePermissionPresenter.LJI();
                    if (c1300700jqLLJI != null && (mutableLiveData3 = c1300700jqLLJI.a) != null) {
                        Integer value = mutableLiveData3.getValue();
                        int value2 = PermissionItemType.PART_SEE.getValue();
                        if (value != null && value.intValue() == value2) {
                            C1300700jqL c1300700jqLLJI2 = partSeePermissionPresenter.LJI();
                            if (c1300700jqLLJI2 != null) {
                                c1300700jqLLJI2.Yk1(PermissionItemType.PRIVATE.getValue());
                            }
                            partSeePermissionPresenter.LIZLLL();
                            return;
                        }
                    }
                    if (!zIsDowngrade) {
                        return;
                    }
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "取消设置部分可见").show();
                    Function0<Unit> function0 = partSeePermissionPresenter.LIZ.getPanelContext().LIZ;
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
                C1300700jqL c1300700jqLLJI3 = partSeePermissionPresenter.LJI();
                if (c1300700jqLLJI3 != null) {
                    c1300700jqLLJI3.Yk1(partSeePermissionPresenter.LIZIZ.LIZIZ.getValue());
                }
                PartSeePermissionViewModel partSeePermissionViewModelLJII4 = partSeePermissionPresenter.LJII();
                if (partSeePermissionViewModelLJII4 != null) {
                    partSeePermissionViewModelLJII4.Zk1(list3);
                }
                partSeePermissionPresenter.LIZLLL();
            }
        });
        builder.setTitle("部分可见");
        builder.setAwemeId(this.LIZ.getAwemeId());
        builder.setNeedFilterBlackList(true);
        builder.setNeedFilterNotSeeMe(true);
        Intrinsics.checkNotNullExpressionValue(element, "element");
        builder.setLastSelectData(element);
        builder.setAutoSelectLastUser(z2);
        builder.setEnterFrom(this.LIZ.getScene().getValue());
        CommonPanelParams commonPanelParamsBuild = builder.build();
        c1da9.getClass();
        C1DA9.LIZ(supportFragmentManager, commonPanelParamsBuild);
    }

    @Override // X.C1DAW
    public final void LJIIJ(LifecycleOwner owner) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        PartSeePermissionViewModel partSeePermissionViewModelLJII = LJII();
        if (partSeePermissionViewModelLJII != null && (mutableLiveData = partSeePermissionViewModelLJII.f) != null) {
            mutableLiveData.observe(owner, new C510980Ju9(new ALambdaS932S0100000_48(this, 358)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DAI, X.1DAP] */
    public PartSeePermissionPresenter(C1DAR permissionItemParams, PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        ?? r2 = new C1DAI(permissionItemParams, params) { // from class: X.1DAP
            public final Lazy LJIIJ;

            @Override // X.C1DAI
            public final boolean LJIIIIZZ() {
                return !TextUtils.isEmpty(LJIIJ());
            }

            @Override // X.C1DAI
            public final boolean LJIIIZ() {
                AutoRTLImageView autoRTLImageView;
                if (!TextUtils.isEmpty(LJIIJ()) || ((autoRTLImageView = this.LJIIIIZZ) != null && autoRTLImageView.getVisibility() == 0)) {
                    return false;
                }
                return true;
            }

            @Override // X.C1DAI
            public final String LJFF() {
                StringBuilder sb = new StringBuilder();
                String strLIZ = AnonymousClass1165.LIZ("part_see");
                if (strLIZ != null && strLIZ.length() != 0) {
                    sb.append(strLIZ);
                } else {
                    sb.append(LIZJ(R.string.__res_0x7f116c2e));
                }
                if (LJIIIIZZ()) {
                    sb.append(" · ");
                    sb.append(LJIIJ());
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1DAI
            public final int LJI() {
                MutableLiveData mutableLiveData;
                Integer num;
                PartSeePermissionViewModel partSeePermissionViewModel = (PartSeePermissionViewModel) this.LJIIJ.getValue();
                if (partSeePermissionViewModel != null && (mutableLiveData = partSeePermissionViewModel.f) != null && (num = (Integer) mutableLiveData.getValue()) != null && num.intValue() > 0) {
                    return num.intValue();
                }
                return this.LIZ.getPartSeeUserList().size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final String LJIIJ() {
                int iIntValue;
                Object value;
                MutableLiveData mutableLiveData;
                MutableLiveData mutableLiveData2;
                Integer num;
                PartSeePermissionViewModel partSeePermissionViewModel = (PartSeePermissionViewModel) this.LJIIJ.getValue();
                if (partSeePermissionViewModel != null && (mutableLiveData2 = partSeePermissionViewModel.f) != null && (num = (Integer) mutableLiveData2.getValue()) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    PartSeePermissionViewModel partSeePermissionViewModel2 = (PartSeePermissionViewModel) this.LJIIJ.getValue();
                    if (partSeePermissionViewModel2 != null && (mutableLiveData = partSeePermissionViewModel2.f) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    sb.append(value);
                    sb.append(" 人");
                    return StringBuilderCache.release(sb);
                }
                if (!this.LIZ.getPartSeeUserList().isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZ.getPartSeeUserList().size());
                    sb2.append(" 人");
                    return StringBuilderCache.release(sb2);
                }
                return "";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(permissionItemParams, params);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                this.LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS573S0200000_48(this, params, 78));
            }
        };
        r2.LJIIIZ = new ALambdaS932S0100000_48(this, 362);
        this.LJII = r2;
    }
}
