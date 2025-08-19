package com.ss.android.ugc.aweme.im.share.sharelist;

import X.C1034450cuu;
import X.C1082370eAC;
import X.C1082380eAD;
import X.C1089980eMT;
import X.C1855800yHf;
import X.C1855950yHu;
import X.C677260Qaf;
import X.InterfaceC1034380cun;
import X.InterfaceC1082490eAO;
import android.animation.AnimatorSet;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMShareIncentiveTaskSettings;
import com.ss.android.ugc.aweme.im.sdk.setting.IMIncentiveShareTaskSettings;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.ContactChangeReason;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeRecentContact;
import com.ss.android.ugc.aweme.im.share.sharelist.viewholder.incentive.IncentiveIconAnimation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMShareContactListComponent implements InterfaceC1082490eAO {
    public final C1082370eAC LIZ;
    public C1034450cuu LIZIZ;
    public IMShareContactsListAdapter LIZJ;
    public RecyclerView LIZLLL;
    public C677260Qaf LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1082490eAO
    public final void onDestroy() {
        if (IMIncentiveShareTaskSettings.LIZ().LIZ()) {
            C1855800yHf.LIZIZ.LIZJ();
        }
        if (((C1855950yHu) IMShareIncentiveTaskSettings.LIZIZ.getValue()).LIZ()) {
            Iterator it = ((ArrayList) IncentiveIconAnimation.LIZLLL).iterator();
            while (it.hasNext()) {
                AnimatorSet animatorSet = ((IncentiveIconAnimation) it.next()).LIZIZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
            }
            ((ArrayList) IncentiveIconAnimation.LIZLLL).clear();
        }
    }

    public final void LIZLLL() {
        IMShareContactsListAdapter iMShareContactsListAdapter;
        List<IMContact> data;
        InterfaceC1034380cun interfaceC1034380cun;
        InterfaceC1034380cun interfaceC1034380cun2;
        InterfaceC1034380cun interfaceC1034380cun3;
        RecyclerView recyclerView = this.LIZLLL;
        if (recyclerView != null && (iMShareContactsListAdapter = this.LIZJ) != null && (data = iMShareContactsListAdapter.getData()) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0 || data.isEmpty() || data.size() <= iFindLastVisibleItemPosition || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                IMContact iMContact = data.get(iFindFirstVisibleItemPosition);
                if ((iMContact instanceof IMUser) || (iMContact instanceof IMConversation)) {
                    if (iMContact instanceof IMConversation) {
                        String conversationId = ((IMConversation) iMContact).getConversationId();
                        if (conversationId != null && (interfaceC1034380cun2 = this.LIZ.LJIIIIZZ) != null) {
                            interfaceC1034380cun2.LJFF(iMContact, conversationId);
                        }
                    } else {
                        String secUid = iMContact.getSecUid();
                        if (secUid != null && (interfaceC1034380cun = this.LIZ.LJIIIIZZ) != null) {
                            interfaceC1034380cun.LJFF(iMContact, secUid);
                        }
                    }
                }
                if ((iMContact instanceof IMShareFakeRecentContact) && (interfaceC1034380cun3 = this.LIZ.LJIIIIZZ) != null) {
                    interfaceC1034380cun3.LJFF(null, IMShareContactType.RECENT.getKey());
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC1082490eAO
    public final void LIZIZ(C1082380eAD params) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(params, "params");
        C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
        C1082370eAC c1082370eAC = this.LIZ;
        if (!IMAbSharePanelVerticalExp.LIZJ(c1082370eAC.LJIIL, c1082370eAC.LJJI) && (recyclerView = this.LIZLLL) != null) {
            recyclerView.setPadding(UExKt.LIZIZ(params.LIZ), UExKt.LIZIZ(params.LIZIZ), UExKt.LIZIZ(params.LIZJ), UExKt.LIZIZ(params.LIZLLL));
        }
    }

    @Override // X.InterfaceC1082490eAO
    public final void LIZJ(C1082380eAD params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C677260Qaf c677260Qaf = this.LJ;
        if (c677260Qaf != null) {
            c677260Qaf.setPadding(UExKt.LIZIZ(params.LIZ), UExKt.LIZIZ(params.LIZIZ), UExKt.LIZIZ(params.LIZJ), UExKt.LIZIZ(params.LIZLLL));
        }
    }

    @Override // X.InterfaceC1082490eAO
    public final void LIZ(List<? extends IMContact> contacts) {
        List mutableList;
        List<IMContact> arrayList;
        List<IMContact> second;
        List<IMContact> second2;
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        C1034450cuu c1034450cuu = this.LIZIZ;
        if (c1034450cuu != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) contacts)) != null) {
            Pair<ContactChangeReason, List<IMContact>> value = c1034450cuu.b.getValue();
            if (value != null && (second2 = value.getSecond()) != null) {
                second2.clear();
            }
            Pair<ContactChangeReason, List<IMContact>> value2 = c1034450cuu.b.getValue();
            if (value2 != null && (second = value2.getSecond()) != null) {
                second.addAll(mutableList);
            }
            MutableLiveData<Pair<ContactChangeReason, List<IMContact>>> mutableLiveData = c1034450cuu.b;
            ContactChangeReason contactChangeReason = ContactChangeReason.UPDATE_CONTACT_PICKER;
            Pair<ContactChangeReason, List<IMContact>> value3 = mutableLiveData.getValue();
            if (value3 == null || (arrayList = value3.getSecond()) == null) {
                arrayList = new ArrayList<>();
            }
            mutableLiveData.postValue(new Pair<>(contactChangeReason, arrayList));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x025b  */
    /* JADX WARN: Type inference failed for: r0v198, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v200, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IMShareContactListComponent(final X.C1082370eAC r24) {
        /*
            Method dump skipped, instructions count: 2029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactListComponent.<init>(X.0eAC):void");
    }
}
