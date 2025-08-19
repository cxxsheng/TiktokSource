package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.C1838980xqX;
import X.C1840170xsS;
import X.C1840460xsv;
import X.C1840530xt2;
import X.C1840770xtQ;
import X.C1846690y2y;
import X.InterfaceC1082500eAP;
import X.InterfaceC1838970xqW;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelComponentRefactorV2Exp;
import com.ss.android.ugc.aweme.im.share.api.abtest.SharePanelComponentScene;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecentShareListEntrance extends EnterRelationEntrance {
    public LinkedHashSet<IMContact> defaultSelectedSet;
    public final C1840770xtQ recentShareParams;
    public View rootview;

    public final LinkedHashSet<IMContact> getDefaultSelectedSet() {
        return this.defaultSelectedSet;
    }

    public final C1840770xtQ getRecentShareParams() {
        return this.recentShareParams;
    }

    public final View getRootview() {
        return this.rootview;
    }

    public RecentShareListEntrance() {
        this(null, null, null);
    }

    public final void setDefaultSelectedSet(LinkedHashSet<IMContact> linkedHashSet) {
        this.defaultSelectedSet = linkedHashSet;
    }

    public final void setRootview(View view) {
        this.rootview = view;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        C1840170xsS pageData;
        ContactParams contactParams;
        SharePackage sharePackage;
        ContactSelectFragment contactSelectFragment;
        ContactSelectListViewModel contactSelectListViewModel;
        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare;
        ContactSelectListViewModel contactSelectListViewModel2;
        final ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare2;
        ContactSelectFragment contactSelectFragment2;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData2 = null;
        if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null && (sharePackage = contactParams.LJIIZILJ) != null) {
            Lazy lazy = IMSharePanelComponentRefactorV2Exp.LIZ;
            if (IMSharePanelComponentRefactorV2Exp.LIZ(SharePanelComponentScene.SELECT_CONTACT_PANEL.getSecne())) {
                C1840170xsS pageData2 = interfaceC1838970xqW.getPageData();
                if (pageData2 != null) {
                    contactSelectListViewModel2 = pageData2.LIZ.Q;
                } else {
                    contactSelectListViewModel2 = null;
                }
                if (contactSelectListViewModel2 instanceof ContactSelectListViewModelWithRecentShare) {
                    contactSelectListViewModelWithRecentShare2 = (ContactSelectListViewModelWithRecentShare) contactSelectListViewModel2;
                } else {
                    contactSelectListViewModelWithRecentShare2 = null;
                }
                C1838980xqX pageInfo = interfaceC1838970xqW.getPageInfo();
                if (pageInfo != null) {
                    contactSelectFragment2 = pageInfo.LIZ;
                } else {
                    contactSelectFragment2 = null;
                }
                C1840530xt2 c1840530xt2 = new C1840530xt2(context, contactSelectFragment2, sharePackage, new ALambdaS867S0100000_36(interfaceC1838970xqW, 719), this.recentShareParams, new InterfaceC1082500eAP() { // from class: X.0xsu
                    @Override // X.InterfaceC1082500eAP
                    public final void LIZ(List<? extends IMContact> list) {
                        MutableLiveData<Integer> mutableLiveData3;
                        MutableLiveData<Integer> mutableLiveData4;
                        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare3;
                        MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData5;
                        if (list != null && !list.isEmpty()) {
                            LinkedHashSet<IMContact> defaultSelectedSet = this.getDefaultSelectedSet();
                            if (defaultSelectedSet != null && (contactSelectListViewModelWithRecentShare3 = contactSelectListViewModelWithRecentShare2) != null && (mutableLiveData5 = contactSelectListViewModelWithRecentShare3.E) != null) {
                                mutableLiveData5.setValue(TuplesKt.to("select_default", CollectionsKt___CollectionsKt.toMutableList((Collection) defaultSelectedSet)));
                            }
                            ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare4 = contactSelectListViewModelWithRecentShare2;
                            if (contactSelectListViewModelWithRecentShare4 != null && (mutableLiveData4 = contactSelectListViewModelWithRecentShare4.C) != null) {
                                mutableLiveData4.setValue(1);
                                return;
                            }
                            return;
                        }
                        View rootview = this.getRootview();
                        if (rootview != null) {
                            rootview.setVisibility(8);
                        }
                        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare5 = contactSelectListViewModelWithRecentShare2;
                        if (contactSelectListViewModelWithRecentShare5 == null || (mutableLiveData3 = contactSelectListViewModelWithRecentShare5.C) == null) {
                            return;
                        }
                        mutableLiveData3.setValue(2);
                    }

                    @Override // X.InterfaceC1082500eAP
                    public final void onContactSelect(IMContact iMContact, boolean z) {
                        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare3;
                        if (iMContact != null && (contactSelectListViewModelWithRecentShare3 = contactSelectListViewModelWithRecentShare2) != null) {
                            contactSelectListViewModelWithRecentShare3.Bl1(iMContact, z);
                        }
                    }
                });
                C1846690y2y c1846690y2y = C1846690y2y.LIZIZ;
                if (contactSelectListViewModelWithRecentShare2 != null) {
                    mutableLiveData = contactSelectListViewModelWithRecentShare2.o;
                    mutableLiveData2 = contactSelectListViewModelWithRecentShare2.E;
                } else {
                    mutableLiveData = null;
                }
                View viewLJ = c1846690y2y.LJ(mutableLiveData, mutableLiveData2, c1840530xt2);
                this.rootview = viewLJ;
                return viewLJ;
            }
            C1838980xqX pageInfo2 = interfaceC1838970xqW.getPageInfo();
            if (pageInfo2 != null) {
                contactSelectFragment = pageInfo2.LIZ;
            } else {
                contactSelectFragment = null;
            }
            C1840530xt2 c1840530xt22 = new C1840530xt2(context, contactSelectFragment, sharePackage, new ALambdaS867S0100000_36(interfaceC1838970xqW, 718), this.recentShareParams);
            C1840170xsS pageData3 = interfaceC1838970xqW.getPageData();
            if (pageData3 != null) {
                contactSelectListViewModel = pageData3.LIZ.Q;
            } else {
                contactSelectListViewModel = null;
            }
            if (contactSelectListViewModel instanceof ContactSelectListViewModelWithRecentShare) {
                contactSelectListViewModelWithRecentShare = (ContactSelectListViewModelWithRecentShare) contactSelectListViewModel;
            } else {
                contactSelectListViewModelWithRecentShare = null;
            }
            View view = new C1840460xsv(c1840530xt22, contactSelectListViewModelWithRecentShare, this.defaultSelectedSet, null, null, null).j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                return view;
            }
        }
        return null;
    }

    public RecentShareListEntrance(C1840770xtQ c1840770xtQ, LinkedHashSet<IMContact> linkedHashSet, Map<String, String> map) {
        super(map, null);
        this.recentShareParams = c1840770xtQ;
        this.defaultSelectedSet = linkedHashSet;
    }
}
