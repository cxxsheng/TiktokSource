package com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel;

import X.C0K4F;
import X.C1724860usT;
import X.C1733480v6N;
import X.C1748700vUv;
import X.C1838810xqG;
import X.C1841960xvL;
import X.C1844000xyd;
import X.C568800MCl;
import X.C619602Nb;
import X.C775720UOh;
import X.InterfaceC1034680cvH;
import X.InterfaceC1845330y0m;
import X.InterfaceC1854380yFN;
import Y.ACallableS129S0200000_36;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareListSortExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes31.dex */
public final class SharePanelViewModel implements InterfaceC1845330y0m, InterfaceC1854380yFN, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int C = 0;
    public final Lazy A;
    public final Lazy B;
    public final String a;
    public SharePackage b;
    public final int c;
    public InterfaceC1034680cvH d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10869m;
    public String n;
    public String o;
    public C1844000xyd p;
    public boolean q;
    public boolean r;
    public List<IMContact> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10870t;
    public boolean u;
    public boolean v;
    public ClickAction w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ClickAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickAction[] $VALUES;
        public static final ClickAction DEFAULT;
        public static final ClickAction SEND;

        public static EnumEntries<ClickAction> getEntries() {
            return $ENTRIES;
        }

        public static ClickAction[] values() {
            return (ClickAction[]) $VALUES.clone();
        }

        static {
            ClickAction clickAction = new ClickAction("DEFAULT", 0);
            DEFAULT = clickAction;
            ClickAction clickAction2 = new ClickAction("SEND", 1);
            SEND = clickAction2;
            ClickAction[] clickActionArr = {clickAction, clickAction2};
            $VALUES = clickActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickActionArr);
        }

        public static ClickAction valueOf(String str) {
            return (ClickAction) Enum.valueOf(ClickAction.class, str);
        }

        public ClickAction(String str, int i) {
        }
    }

    public final List<IMContact> LIZ() {
        return (List) this.e.getValue();
    }

    public final Set<String> LIZIZ() {
        return (Set) this.j.getValue();
    }

    public final Set<IMContact> LIZJ() {
        return (Set) this.f.getValue();
    }

    public final Set<IMContact> LIZLLL() {
        return (Set) this.h.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.d = null;
        this.b = null;
        ((Set) this.k.getValue()).clear();
        EventBus.getDefault().removeStickyEvent(Reflection.getOrCreateKotlinClass(C775720UOh.class));
    }

    public final void LJFF() {
        if (IMShareListSortExp.LIZ() == 2 || IMShareListSortExp.LIZ() == 1) {
            Task.call(new ACallableS129S0200000_36(this, null, 13), ImThreadManager.LJFF());
        }
        SimpleRecommendIMContact.LIZIZ(this.a, (RelationFilterParams) this.y.getValue(), new IImContactService.ILoadCallback() { // from class: X.0xyc
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.LIZ.onLoadError(t2);
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                if (this.LIZ.d == null) {
                    return;
                }
                this.LIZ.CO(list, false);
            }
        }, 25, false);
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    public static Long LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        Intrinsics.checkNotNull(str);
        return UserActiveStatusManager.LJIIJ(str);
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePanelViewModel onUserActiveStatusFetchError: ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZ().clear();
        InterfaceC1034680cvH interfaceC1034680cvH = this.d;
        if (interfaceC1034680cvH != null) {
            interfaceC1034680cvH.onLoadComplete(LIZ());
        }
    }

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePanelViewModel onUserActiveStatusFetched result=");
        sb.append(fetchedResult.LIZ.size());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        Iterator it = ((Set) this.k.getValue()).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    public final void LJII(List<? extends IMContact> list) {
        if (list == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSelectContactList contactList: ");
        sb.append(LIZ().size());
        sb.append(" selectedContactList: ");
        sb.append(list.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (LIZ().contains(obj)) {
                arrayList.add(obj);
            }
        }
        LIZJ().clear();
        LIZJ().addAll(arrayList);
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public SharePanelViewModel(SharePackage sharePackage, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = source;
        this.b = sharePackage;
        this.c = 0;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(269));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(724));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(270));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(725));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(723));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(285));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(429));
        this.u = true;
        this.v = true;
        this.w = ClickAction.DEFAULT;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(268));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 624));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 753));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(286));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(287));
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> contactList, boolean z) {
        SharePackage sharePackage;
        Bundle extras;
        Serializable serializable;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(contactList, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contactList, 10));
        Iterator<T> it = contactList.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getDisplayName());
        }
        SharePackage sharePackage2 = this.b;
        if (sharePackage2 != null) {
            if (sharePackage2.getExtras().getBoolean("isShieldSelf")) {
                contactList = C1748700vUv.LJIIJJI(contactList);
            }
            ShareWebContent.ImExtra imExtra = (ShareWebContent.ImExtra) C0K4F.LIZIZ(ShareWebContent.ImExtra.class, sharePackage2.getExtras().getString("im_extra"));
            if (imExtra != null && imExtra.forbidGroupChat) {
                contactList = C1748700vUv.LJIIJ(contactList);
            }
            String string = sharePackage2.getExtras().getString("aweType");
            if (string != null && Intrinsics.areEqual(string, "2610")) {
                contactList = C1748700vUv.LJIIIZ(contactList);
            }
            String string2 = sharePackage2.getExtras().getString("key_pin_top_group_id");
            if (string2 != null) {
                int size = contactList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    IMContact iMContact = contactList.get(i);
                    if (iMContact instanceof IMConversation) {
                        IMConversation iMConversation = (IMConversation) iMContact;
                        if (iMConversation.isGroupChat() && Intrinsics.areEqual(iMConversation.getConversationId(), string2)) {
                            if (1 <= i && i < contactList.size()) {
                                contactList.add(0, contactList.remove(i));
                            }
                        }
                    }
                    i++;
                }
            }
        }
        if (this.r) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : contactList) {
                if (!C1841960xvL.LIZJ((IMContact) obj)) {
                    arrayList2.add(obj);
                }
            }
            contactList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        C1838810xqG c1838810xqG = C1838810xqG.LIZIZ;
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (!C619602Nb.LIZ(contactList) && C568800MCl.LJ()) {
            C1838810xqG c1838810xqG2 = C1838810xqG.LIZIZ;
            if (!TextUtils.isEmpty(c1838810xqG2.LIZ()) && !TextUtils.isEmpty(c1838810xqG2.LIZIZ())) {
                C1838810xqG.LIZIZ.LJFF(contactList);
            }
        }
        int i2 = this.c;
        if (i2 > 0) {
            contactList = contactList.subList(0, RangesKt___RangesKt.coerceAtMost(i2, contactList.size()));
        }
        LIZ().clear();
        LIZ().addAll(contactList);
        List<IMContact> listLIZ = LIZ();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listLIZ) {
            if (((IMContact) obj2).isDefaultSelected()) {
                arrayList3.add(obj2);
            }
        }
        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        if (mutableList.isEmpty() && (sharePackage = this.b) != null && (extras = sharePackage.getExtras()) != null && (serializable = extras.getSerializable("inroom_share_params")) != null) {
            C1844000xyd c1844000xyd = (C1844000xyd) GsonUtil.LIZ(serializable.toString(), C1844000xyd.class);
            this.p = c1844000xyd;
            String strLIZIZ = null;
            if (c1844000xyd != null) {
                numLIZ = c1844000xyd.LIZ();
            } else {
                numLIZ = null;
            }
            C1844000xyd c1844000xyd2 = this.p;
            if (c1844000xyd2 != null) {
                strLIZIZ = c1844000xyd2.LIZIZ();
            }
            ArrayList arrayList4 = (ArrayList) GsonUtil.LIZ(strLIZIZ, ArrayList.class);
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : listLIZ) {
                    IMContact iMContact2 = (IMContact) obj3;
                    if ((iMContact2 instanceof IMUser) && CollectionsKt___CollectionsKt.contains(arrayList4, ((IMUser) iMContact2).getUid())) {
                        arrayList5.add(obj3);
                    }
                }
                mutableList.addAll(arrayList5);
            } else if (numLIZ != null && numLIZ.intValue() == 1 && !listLIZ.isEmpty()) {
                mutableList.add(listLIZ.get(0));
            }
        }
        InterfaceC1034680cvH interfaceC1034680cvH = this.d;
        if (interfaceC1034680cvH != null) {
            interfaceC1034680cvH.onDefaultContactSelect(mutableList);
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it2 = mutableList.iterator();
        while (it2.hasNext()) {
            arrayList6.add(Boolean.valueOf(LJI((IMContact) it2.next(), true, 0)));
        }
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        List<IMContact> listLIZ2 = LIZ();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (IMContact iMContact3 : listLIZ2) {
            if (iMContact3 instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact3;
                if (iMUser.getFollowStatus() == 2) {
                    UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
                    UserActiveStatusManager.LIZ(linkedHashSet, iMUser);
                }
            }
            if (iMContact3 instanceof IMConversation) {
                String conversationId = ((IMConversation) iMContact3).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                linkedHashSet.add(C1724860usT.LIZ(conversationId));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePanelViewModel fetchUserActiveStatus: ");
        sb.append(listLIZ2.size());
        sb.append(", ");
        sb.append(linkedHashSet.size());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (!linkedHashSet.isEmpty()) {
            UserActiveStatusManager.LJFF(UserActiveFetchScene.SHARE_PULL, linkedHashSet, this, false, false);
        }
        InterfaceC1034680cvH interfaceC1034680cvH2 = this.d;
        if (interfaceC1034680cvH2 != null) {
            interfaceC1034680cvH2.onLoadComplete(LIZ());
        }
    }

    public final boolean LJI(IMContact contact, boolean z, int i) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        InterfaceC1034680cvH interfaceC1034680cvH = this.d;
        if (interfaceC1034680cvH != null) {
            return interfaceC1034680cvH.onContactSelect(contact, z, i);
        }
        return false;
    }
}
