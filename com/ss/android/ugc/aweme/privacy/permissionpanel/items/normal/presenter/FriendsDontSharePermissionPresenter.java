package com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter;

import X.C1300700jqL;
import X.C19362310iI;
import X.C1DAI;
import X.C1DAJ;
import X.C1DAN;
import X.C1DAR;
import X.C2255821DAz;
import X.C23652098l;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FriendsDailyAfterPublishDontSharePanelSubtitle;
import com.ss.android.ugc.aweme.experiment.FriendsDailyAfterPublishPermissionDialogDontShareCellContent;
import com.ss.android.ugc.aweme.privacy.model.DataSourceType;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.model.SortSource;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.CommonVisiblePermissionItemPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.story.data.MateDowngradeDataSource;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FriendsDontSharePermissionPresenter extends CommonVisiblePermissionItemPresenter {
    public final C1DAN LJII;

    @Override // X.C1DAW
    public final C1DAJ LJIIIIZZ() {
        return this.LJII;
    }

    @Override // X.C1DAW, X.C0WTE
    public final void onCreate() {
        DontSharePermissionViewModel dontSharePermissionViewModelLJ = LJ();
        if (dontSharePermissionViewModelLJ != null) {
            dontSharePermissionViewModelLJ.Yk1();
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
        ArrayList arrayList2 = new ArrayList();
        DontSharePermissionViewModel dontSharePermissionViewModelLJ = LJ();
        if (dontSharePermissionViewModelLJ == null || (mutableLiveData = dontSharePermissionViewModelLJ.e) == null || (arrayList = (List) mutableLiveData.getValue()) == null) {
            arrayList = new ArrayList();
        }
        return new C2255821DAz(permissionPanelParams, c1dar, this, null, value, arrayList2, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r2.intValue() == r1) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    @Override // X.C1DAW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r3 = this;
            super.LJIIJJI()
            com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel r0 = r3.LJ()
            if (r0 == 0) goto L5a
            androidx.lifecycle.MutableLiveData r0 = r0.e
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
        L13:
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto L37
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L3b
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L3b
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.FRIEND_AND_DONT_SHARE
            int r1 = r0.getValue()
            if (r2 == 0) goto L3b
            int r0 = r2.intValue()
            if (r0 != r1) goto L3b
        L37:
            r3.LJIIL()
            return
        L3b:
            X.0jqL r0 = r3.LJI()
            if (r0 == 0) goto L5c
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L5c
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE_AND_DONT_SHARE
            int r1 = r0.getValue()
            if (r2 == 0) goto L5c
            int r0 = r2.intValue()
            if (r0 != r1) goto L5c
            goto L37
        L5a:
            r0 = 0
            goto L13
        L5c:
            r3.LIZLLL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter.LJIIJJI():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL() {
        String str;
        String str2;
        boolean z;
        List listListOf;
        List list;
        MutableLiveData mutableLiveData;
        SortSource sortSource = new SortSource() { // from class: com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter$getSortSource$1
            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SelectType defaultSelectUser() {
                return SortSource.SelectType.SELECT;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SortType getSortType() {
                return SortSource.SortType.TOP;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object getSortUser(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r6) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter r4 = r5.LIZ
                    X.0jqL r0 = r4.LJI()
                    if (r0 == 0) goto L6a
                    androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
                    if (r0 == 0) goto L6a
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.FRIEND_AND_DONT_SHARE
                    int r1 = r0.getValue()
                    if (r2 == 0) goto L6a
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L6a
                    r0 = 1
                L21:
                    r3 = 0
                    if (r0 != 0) goto L42
                    X.0jqL r0 = r4.LJI()
                    if (r0 == 0) goto L6c
                    androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
                    if (r0 == 0) goto L6c
                    java.lang.Object r2 = r0.getValue()
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType r0 = com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType.MATE_AND_DONT_SHARE
                    int r1 = r0.getValue()
                    if (r2 == 0) goto L6c
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L6c
                L42:
                    com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel r0 = r4.LJ()
                    if (r0 == 0) goto L68
                    androidx.lifecycle.MutableLiveData r0 = r0.e
                    if (r0 == 0) goto L68
                    java.lang.Object r0 = r0.getValue()
                    java.util.List r0 = (java.util.List) r0
                L52:
                    boolean r0 = X.C410370FwG.LIZ(r0)
                    if (r0 == 0) goto L6c
                    kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                    com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter$getSortSource$1$getSortUser$2 r1 = new com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter$getSortSource$1$getSortUser$2
                    com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter r0 = r5.LIZ
                    r1.<init>(r0, r3)
                    java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
                    return r0
                L68:
                    r0 = r3
                    goto L52
                L6a:
                    r0 = 0
                    goto L21
                L6c:
                    com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter r0 = r5.LIZ
                    com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel r0 = r0.LJ()
                    if (r0 == 0) goto L7e
                    androidx.lifecycle.MutableLiveData r0 = r0.e
                    if (r0 == 0) goto L7e
                    java.lang.Object r0 = r0.getValue()
                    if (r0 != 0) goto L82
                L7e:
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                L82:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter$getSortSource$1.getSortUser(kotlin.coroutines.Continuation):java.lang.Object");
            }
        };
        SortSource sortSource2 = new SortSource() { // from class: X.1DB9
            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SelectType defaultSelectUser() {
                return SortSource.SelectType.UNSET;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final SortSource.SortType getSortType() {
                return SortSource.SortType.TOP;
            }

            @Override // com.ss.android.ugc.aweme.privacy.model.SortSource
            public final Object getSortUser(Continuation<? super List<String>> continuation) {
                List<String> list2;
                DontSharePermissionViewModel dontSharePermissionViewModelLJ = this.LIZ.LJ();
                if (dontSharePermissionViewModelLJ == null || (list2 = dontSharePermissionViewModelLJ.b) == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return list2;
            }
        };
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (c19362310iI.LJIIIIZZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enterFrom", this.LIZ.getExtraMobMap().get(Scene.SCENE_SERVICE));
            Object obj = this.LIZ.getExtraMobMap().get("isFriendsDailyNewEntrance");
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            eventMapBuilderNewBuilder.appendParam("isFriendsDailyNewEntrance", obj);
            Object obj2 = this.LIZ.getExtraMobMap().get("pitayaAwemeId");
            if (obj2 == null) {
                obj2 = "no_aid";
            }
            eventMapBuilderNewBuilder.appendParam("aid", obj2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("afd_select_user_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter", "com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.FriendsDontSharePermissionPresenter", "mobUserListShow", "()V", "0");
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        FragmentManager fragmentManager = this.LIZ.getFragmentManager();
        if (!this.LIZ.isStory() && !this.LIZ.getFromSocialCamera()) {
            str = "不给谁看";
        } else {
            str = "设置谁不可见";
        }
        if (!this.LIZ.isStory() && !this.LIZ.getFromSocialCamera()) {
            str2 = (String) FriendsDailyAfterPublishDontSharePanelSubtitle.LIZ.getValue();
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = "选中的互相关注用户不可见";
        }
        if ((this.LIZ.isStory() || this.LIZ.getFromSocialCamera()) && !c19362310iI.LJIIIIZZ() && this.LIZ.getInitPermission() == PermissionItemType.MATE_AND_DONT_SHARE.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DontSharePermissionViewModel dontSharePermissionViewModelLJ = LJ();
            if (dontSharePermissionViewModelLJ != null && (mutableLiveData = dontSharePermissionViewModelLJ.e) != null) {
                list = (List) mutableLiveData.getValue();
            } else {
                list = null;
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new MateDowngradeDataSource(list));
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(privacyPermissionService.LJJJJLL(DataSourceType.FriendsWithoutCanNotSeeMe));
        }
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new SortSource[]{sortSource2, sortSource});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj3 = this.LIZ.getExtraMobMap().get("isPublish");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str3 = "false";
        if (obj3 == null) {
            obj3 = "false";
        }
        linkedHashMap.put("isPublish", obj3);
        Object obj4 = this.LIZ.getExtraMobMap().get("isNewStory");
        if ((obj4 instanceof String) && obj4 != 0) {
            str3 = obj4;
        }
        linkedHashMap.put("isStory", str3);
        Object obj5 = this.LIZ.getExtraMobMap().get(Scene.SCENE_SERVICE);
        if (!(obj5 instanceof String) || obj5 == null) {
            obj5 = "";
        }
        linkedHashMap.put("enterFrom", obj5);
        privacyPermissionService.LJJIL(fragmentManager, new PermissionDialogConfig(str, str2, new ALambdaS1030S0100000_48(this, 28), listListOf, listListOf2, linkedHashMap, this.LIZ.getScene().getValue()));
    }

    @Override // X.C1DAW
    public final void LJIIJ(LifecycleOwner owner) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        DontSharePermissionViewModel dontSharePermissionViewModelLJ = LJ();
        if (dontSharePermissionViewModelLJ != null && (mutableLiveData = dontSharePermissionViewModelLJ.e) != null) {
            mutableLiveData.observe(owner, new C23652098l(new ALambdaS932S0100000_48(this, 354)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DAI, X.1DAN] */
    public FriendsDontSharePermissionPresenter(C1DAR permissionItemParams, PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        ?? r2 = new C1DAI(permissionItemParams, params) { // from class: X.1DAN
            public final Lazy LJIIJ;

            @Override // X.C1DAI
            public final boolean LJIIIIZZ() {
                return !TextUtils.isEmpty(LJIIJ());
            }

            @Override // X.C1DAI
            public final int LJI() {
                MutableLiveData mutableLiveData;
                List list;
                DontSharePermissionViewModel dontSharePermissionViewModel = (DontSharePermissionViewModel) this.LJIIJ.getValue();
                if (dontSharePermissionViewModel != null && (mutableLiveData = dontSharePermissionViewModel.e) != null && (list = (List) mutableLiveData.getValue()) != null) {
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
                if (LJI() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LJI());
                    sb.append(" 人");
                    return StringBuilderCache.release(sb);
                }
                return "";
            }

            @Override // X.C1DAI
            public final String LJFF() {
                StringBuilder sb = new StringBuilder();
                String strLJIIJ = LJIIJ();
                String strLIZ = AnonymousClass1165.LIZ("dont_share");
                Lazy lazy = FriendsDailyAfterPublishPermissionDialogDontShareCellContent.LIZ;
                if (StringExtKt.isNotNullOrEmpty((String) lazy.getValue())) {
                    sb.append((String) lazy.getValue());
                } else if (strLIZ != null && strLIZ.length() != 0) {
                    sb.append(strLIZ);
                } else {
                    sb.append(LIZJ(R.string.__res_0x7f116be3));
                }
                if (!TextUtils.isEmpty(strLJIIJ)) {
                    sb.append(" · ");
                    sb.append(strLJIIJ);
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
                this.LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS573S0200000_48(this, params, 76));
            }
        };
        r2.LJIIIZ = new ALambdaS932S0100000_48(this, 355);
        this.LJII = r2;
    }
}
