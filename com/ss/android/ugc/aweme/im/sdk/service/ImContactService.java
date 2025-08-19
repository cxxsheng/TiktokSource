package com.ss.android.ugc.aweme.im.sdk.service;

import X.C0FF8;
import X.C0FPL;
import X.C0FQE;
import X.C0FQF;
import X.C0FRT;
import X.C0FS5;
import X.C0K4F;
import X.C0MOW;
import X.C1065050diG;
import X.C1082710eAk;
import X.C112N;
import X.C1723440uqB;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748520vUd;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1820390xMY;
import X.C1836540xmb;
import X.C1837650xoO;
import X.C1847850y4q;
import X.C1847860y4r;
import X.C1847910y4w;
import X.C1847980y53;
import X.C1848000y55;
import X.C1848800y6N;
import X.C1849540y7Z;
import X.C1849560y7b;
import X.C1849610y7g;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C1866710yZG;
import X.C194974119t;
import X.C194978119x;
import X.C20610515e8;
import X.C23641098a;
import X.C381270EqQ;
import X.C397360FbH;
import X.C398590FdG;
import X.C522410KUa;
import X.C568800MCl;
import X.InterfaceC1845390y0s;
import Y.ACallableS392S0100000_4;
import Y.AContinuationS316S0200000_36;
import Y.AObjectS126S0000000_34;
import android.content.Context;
import android.os.Looper;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.api.exp.ImSharePanelDataOpt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImSharePanelShowOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUpdateImUserForEnterProfileSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.RealCircleUserPrioritySettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.relations.core.CommonListUserChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact;
import com.ss.android.ugc.aweme.im.sdk.service.ImContactService;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.invite.multiselect.MultiSelectPanelModel$searchCallback$1;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ImContactService implements IImContactService {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJJZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJLIIIJILLIZJL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final IMContactAdaptDataLayer LJ() {
        return IMContactAdaptDataLayer.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final Set<String> LJIJJ() {
        return TopKFriendsManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJ() {
        boolean z = C1848000y55.LIZ;
        return C1848000y55.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LIZJ() {
        UserActivePrivacyHintDialogFragment.Companion.getClass();
        return C1847980y53.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJI() {
        IMContactAdaptDataLayer.LIZ.getClass();
        return IMContactAdaptDataLayer.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List LJJIJIL() {
        C1849610y7g.LIZ.getClass();
        return C1849610y7g.LIZ(3);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJJ() {
        return C1754050vdY.LJ().LIZ.getString("hotsoon_relation_notice", "");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJJJLI() {
        if (C1723440uqB.LIZ && C568800MCl.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public void onBlockUserSuccessEvent() {
        EventBusWrapper.post(new Object() { // from class: X.0y4t
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJIJ() {
        if (ImUpdateImUserForEnterProfileSetting.LIZ() && RipsChatRoomFragment.q.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJIL() {
        if ((((Number) ABImSharePanelShowOpt.LIZ.getValue()).intValue() & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJLIIIJL() {
        if (C1754050vdY.LJ().LJJIJIIJIL() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<Long> LIZ() {
        ArrayList arrayList;
        List listReversed;
        C1849610y7g.LIZ.getClass();
        ArrayList arrayList2 = null;
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isPersonalRecommendOn()) {
            ArrayList arrayList3 = (ArrayList) RealCircleUserPrioritySettings.LIZIZ.getValue();
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Iterator it = arrayList3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                List listLIZ = C1849610y7g.LIZ(iIntValue);
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    List listLIZ2 = C1849610y7g.LIZ(iIntValue);
                    Intrinsics.checkNotNull(listLIZ2);
                    ?? arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                    Iterator it2 = listLIZ2.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(String.valueOf(((Number) it2.next()).longValue()));
                    }
                    objectRef.element = arrayList4;
                }
            }
            Collection collection = (Collection) objectRef.element;
            if (collection != null && !collection.isEmpty()) {
                C397360FbH.LJFF().getClass();
                List listLJ = C397360FbH.LJ("UserCircleRelationManager-getUserPriorityCircleList");
                if (listLJ != null) {
                    arrayList = new ArrayList();
                    for (Object obj : listLJ) {
                        IMUser iMUser = (IMUser) obj;
                        if (!Intrinsics.areEqual(iMUser.getSecUid(), C0FQE.LIZIZ().getSecUid())) {
                            T t2 = objectRef.element;
                            Intrinsics.checkNotNull(t2);
                            if (CollectionsKt___CollectionsKt.contains((Iterable) t2, iMUser.getUid())) {
                                arrayList.add(obj);
                            }
                        }
                    }
                } else {
                    arrayList = null;
                }
                if ((arrayList instanceof ArrayList) && arrayList != null && !arrayList.isEmpty()) {
                    Set setLIZIZ = TopKFriendsManager.LIZIZ();
                    if (setLIZIZ != null && (listReversed = CollectionsKt___CollectionsKt.reversed(setLIZIZ)) != null) {
                        for (Object obj2 : listReversed) {
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object next = it3.next();
                                    if (Intrinsics.areEqual(((IMContact) next).getSecUid(), obj2)) {
                                        if (next != null) {
                                            arrayList.remove(next);
                                            arrayList.add(0, next);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (arrayList != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(Long.valueOf(C522410KUa.LJ(((IMUser) it4.next()).getUid())));
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJIIJ(char c) {
        return C194978119x.LJI(c);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJJJ(char c) {
        return C194978119x.LJIIIZ(c);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<IMUser> LJJJJL(String str) {
        return C1849540y7Z.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJJJLL(IMContact iMContact) {
        return C1748520vUd.LIZLLL(iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJLIIIJ(boolean z) {
        UserActiveStatusManager.LJJIJIIJIL(z, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJLIIIJJI(String str) {
        return SearchUtils.LIZ.LIZIZ(str, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final int LJJIII(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return C1847910y4w.LIZ(source);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJIJIIJI(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return C1748520vUd.LJII(contact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJJJJ(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return C1748520vUd.LIZ(contact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJLI(boolean z) {
        boolean z2 = C1723440uqB.LIZ;
        C1754050vdY.LJ().LIZ.storeBoolean("enable_typing_by_privacy", z);
        C1723440uqB.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final IMUser convert(User user) {
        if (user == null) {
            return null;
        }
        return IMUser.Companion.fromUser(user);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String convertChineseToPinyin(String str) {
        String strLJ = C194978119x.LJ(str);
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String convertChineseToPinyinInitial(String str) {
        String strLJFF = C194978119x.LJFF(str);
        if (strLJFF == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean isDialogCoverInF2fPage(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return C1754270vdu.LIZIZ().LJLJI(fragment);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void loadRecentContact(IImContactService.ILoadCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJIJL(25, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LIZLLL(boolean z) {
        C1848000y55.LIZ = z;
        C1754050vdY.LJ().LIZ.storeBoolean("vitual_avatar_in_top_windows", z);
        EventBusWrapper.post(new Object() { // from class: X.0y4u
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<IMUser> LJJLIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C397360FbH.LJFF().getClass();
        List<IMUser> listLJ = C397360FbH.LJ(source);
        Intrinsics.checkNotNullExpressionValue(listLJ, "getAllFriends(...)");
        return listLJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final CommonListUserChatViewModel LJIIIIZZ(DialogFragment dialogFragment) {
        if (dialogFragment != null && dialogFragment.getActivity() != null) {
            FragmentActivity activity = dialogFragment.getActivity();
            Intrinsics.checkNotNull(activity);
            if (activity.getApplication() != null && !dialogFragment.isDetached()) {
                return (CommonListUserChatViewModel) ViewModelProviders.of(dialogFragment).get(CommonListUserChatViewModel.class);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJIIJJI(C1065050diG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        relationFilterParams.LIZJ = true;
        relationFilterParams.LJIJJ = false;
        relationFilterParams.LJJIIZ = C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
        SimpleRecommendIMContact.LIZIZ("ImContactService-loadRecentContact", relationFilterParams, callback, 25, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<IMUser> LJIILIIL(String source) {
        List<IMUser> listLJIJ;
        Intrinsics.checkNotNullParameter(source, "source");
        C397360FbH.LJFF().getClass();
        IMContactAdaptDataLayer.LIZ.getClass();
        if (IMContactAdaptDataLayer.LJIIJ()) {
            C0FS5 c0fs5 = C0FS5.LIZ;
            List listLIZIZ = C381270EqQ.LIZIZ();
            c0fs5.getClass();
            listLJIJ = C0FS5.LIZJ(source, listLIZIZ, null);
        } else {
            C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
            String strLJIIJJI = C194974119t.LJIIJJI();
            c194974119tLJIILLIIL.getClass();
            listLJIJ = C194974119t.LJIJ(strLJIIJJI, source, null);
        }
        Intrinsics.checkNotNullExpressionValue(listLJIJ, "getAllFollowIMUsers(...)");
        return listLJIJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final int LJIILJJIL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ImSharePanelDataOpt.LIZ()) {
            return C0FQE.LIZIZ().getFollowingCount();
        }
        C194974119t.LJIILLIIL().getClass();
        return C194974119t.LJIIL(source, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List LJIJI(List uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        IMContactAdaptDataLayer.LIZ.getClass();
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
            String strLJIIJJI = C194974119t.LJIIJJI();
            c194974119tLJIILLIIL.getClass();
            List listLJIJ = C194974119t.LJIJ(strLJIIJJI, "SearchIMUserManager-getFollowIMUsersByUid", uidList);
            Intrinsics.checkNotNullExpressionValue(listLJIJ, "queryBySortWeightAndUids(...)");
            return listLJIJ;
        }
        C0FS5 c0fs5 = C0FS5.LIZ;
        List listLIZIZ = C381270EqQ.LIZIZ();
        c0fs5.getClass();
        return CollectionsKt___CollectionsKt.toMutableList((Collection) C0FS5.LIZJ("SearchIMUserManager-getFollowIMUsersByUid", listLIZIZ, uidList));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJIJ(final IMUser iMUser) {
        IMLog.i("imService", "update im user");
        if (iMUser == null) {
            CrashlyticsWrapper.log("IMService.updateSimpleUser user = null");
            return;
        }
        if (iMUser.isBlock()) {
            iMUser.setFollowStatus(0);
        }
        final String strLIZ = C0FQE.LIZ();
        Worker.postWorker(new Runnable() { // from class: X.0y4p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (iMUser.getAvatarThumb() == null) {
                    try {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                        c0ff8.LIZ.LJ = "ImContactService-updateIMUser";
                        c0ff8.LIZ.LIZ = iMUser.getUid();
                        String secUid = iMUser.getSecUid();
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZIZ = secUid;
                        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                        if (iMUserLJJ != null) {
                            IMUser iMUser2 = iMUser;
                            ImContactService imContactService = this;
                            String str = strLIZ;
                            IMContactAdaptDataLayer.LIZ.getClass();
                            if (!IMContactAdaptDataLayer.LJIIJ()) {
                                iMUserLJJ.setFollowStatus(iMUser2.getFollowStatus());
                                imContactService.getClass();
                                ImContactService.LJJLIL(iMUserLJJ, false);
                                IMUserRepository.LJJJJIZL("IMService", str, "", null, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJ));
                                return;
                            }
                            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                                C0FF8 c0ff82 = new C0FF8();
                                c0ff82.LIZIZ(UserRequestParam.Scene.NET);
                                c0ff82.LIZ.LJ = "ImContactService-updateIMUser";
                                c0ff82.LIZ.LIZ = iMUser2.getUid();
                                String secUid2 = iMUser2.getSecUid();
                                UserRequestParam userRequestParam2 = c0ff82.LIZ;
                                userRequestParam2.LIZIZ = secUid2;
                                userRequestParam2.LJFF = true;
                                IMUser iMUserLJJ2 = IMUserRepository.LJJ(userRequestParam2);
                                if (iMUserLJJ2 != null) {
                                    iMUserLJJ2.setFollowStatus(iMUser2.getFollowStatus());
                                    imContactService.getClass();
                                    ImContactService.LJJLIL(iMUserLJJ2, true);
                                    IMUserRepository.LJJJJIZL("IMService", str, "", null, CollectionsKt__CollectionsKt.mutableListOf(iMUserLJJ2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ImContactService$updateIMUser$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 12);
                        return;
                    } catch (ExecutionException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.se.ImContactService$updateIMUser$1", "ru", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                        C559630LqQ.LJI(e2, false, false, 12);
                        return;
                    }
                }
                ImContactService imContactService2 = this;
                IMUser iMUser3 = iMUser;
                String str2 = strLIZ;
                IMContactAdaptDataLayer.LIZ.getClass();
                if (!IMContactAdaptDataLayer.LJIIJ()) {
                    imContactService2.getClass();
                    ImContactService.LJJLIL(iMUser3, false);
                    IMUserRepository.LJJJJIZL("IMService", str2, "", null, CollectionsKt__CollectionsKt.mutableListOf(iMUser3));
                } else if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                    imContactService2.getClass();
                    ImContactService.LJJLIL(iMUser3, true);
                    IMUserRepository.LJJJJIZL("IMService", str2, "", null, CollectionsKt__CollectionsKt.mutableListOf(iMUser3));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJIJIIJIL(String str) {
        String secUid;
        if (str == null) {
            return "";
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = str;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ImContactService-queryIMUser";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        if (iMUserLJIILJJIL == null || (secUid = iMUserLJIILJJIL.getSecUid()) == null) {
            return "";
        }
        return secUid;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJIL(IMContact iMContact) {
        String uid;
        if (iMContact instanceof IMConversation) {
            return ((IMConversation) iMContact).getConversationId();
        }
        if ((iMContact instanceof IMUser) && (uid = ((IMUser) iMContact).getUid()) != null) {
            return C1754620veT.LIZIZ(Long.parseLong(uid));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJJI(C0FPL callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        RelationFilterParams relationFilterParams = new RelationFilterParams(0, true);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        relationFilterParams.LJIILIIL = CollectionsKt__CollectionsKt.mutableListOf(strLIZ);
        SimpleRecommendIMContact.LIZIZ("ECGoodsShareEntranceService", relationFilterParams, callback, 25, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJLIIIJLJLI(C20610515e8 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        RelationFilterParams relationFilterParams = new RelationFilterParams(0, false);
        relationFilterParams.LJI = true;
        relationFilterParams.LIZJ = true;
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        relationFilterParams.LJIILIIL = CollectionsKt__CollectionsKt.mutableListOf(strLIZ);
        SimpleRecommendIMContact.LIZIZ("shareToolbarReverse", relationFilterParams, callback, 25, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<IMUser> LJJIIJZLJL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C397360FbH.LJFF().getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(new AObjectS126S0000000_34(2)));
        int size = arrayList2.size();
        ArrayList arrayListSubList = arrayList2;
        if (size > 10) {
            arrayListSubList = arrayList2.subList(0, 10);
        }
        Iterator it = arrayListSubList.iterator();
        while (it.hasNext()) {
            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI((Conversation) it.next(), source);
            if (iMUserLJIJJLI != null) {
                iMUserLJIJJLI.setType(1);
                arrayList.add(iMUserLJIJJLI);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJIL(User user) {
        IMContactAdaptDataLayer.LIZ.getClass();
        boolean zLJIIIIZZ = IMContactAdaptDataLayer.LJIIIIZZ();
        if (!IMContactAdaptDataLayer.LJIIJ() || zLJIIIIZZ) {
            if (ImUpdateImUserForEnterProfileSetting.LIZ() && RipsChatRoomFragment.q.size() > 0) {
                LJJIJ(IMUser.Companion.fromUser(user));
            } else {
                if (user.getFollowStatus() != 1 && user.getFollowStatus() != 2) {
                    return;
                }
                LJJJLL(IMUser.Companion.fromUser(user));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJLL(IMUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        IMContactAdaptDataLayer.LIZ.getClass();
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            ImTask.callInBackground("ImContactService_updateIMUserFollowStatus", new ACallableS392S0100000_4(user, 19)).continueWith(new AContinuationS316S0200000_36(user, this, 8), Task.UI_THREAD_EXECUTOR);
            return;
        }
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(user));
        IMUserWriteParam param = C1847850y4q.LIZ();
        Intrinsics.checkNotNullParameter(param, "param");
        c23641098a.LIZIZ = param;
        c23641098a.LIZJ = "ImContactService_updateIMUserFollowStatus";
        c23641098a.LIZLLL = C0FQE.LIZ();
        C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
        iMUserRepository.getClass();
        IMUserRepository.LJJJJI(c1849560y7bLIZ);
        if (!IMContactAdaptDataLayer.LJIIIIZZ()) {
            return;
        }
        ImTask.callInBackground("ImContactService_updateIMUserFollowStatus", new ACallableS392S0100000_4(user, 18)).continueWith(new AContinuationS316S0200000_36(user, this, 7), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final C1847860y4r LJJLIIIIJ(final MultiSelectPanelModel$searchCallback$1 multiSelectPanelModel$searchCallback$1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationMemberListViewModel-memberListType=");
        sb.append(24);
        String strRelease = StringBuilderCache.release(sb);
        RelationFilterParams relationFilterParams = new RelationFilterParams(0, false, 3);
        relationFilterParams.LJIILL = 24;
        relationFilterParams.LJI = true;
        relationFilterParams.LIZIZ = true;
        relationFilterParams.LJIILIIL = CollectionsKt__CollectionsKt.mutableListOf(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        SortWeightRelationModel sortWeightRelationModel = new SortWeightRelationModel(strRelease, relationFilterParams);
        sortWeightRelationModel.k = new InterfaceC1845390y0s() { // from class: X.0FZs
            @Override // X.InterfaceC1845390y0s
            public final void D2(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                IImContactService.ILoadCallback iLoadCallback = multiSelectPanelModel$searchCallback$1;
                if (iLoadCallback != null) {
                    iLoadCallback.onLoadError(t2);
                }
            }

            @Override // X.InterfaceC1845390y0s
            public final void LLI(String keyword, List list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                IImContactService.ILoadCallback iLoadCallback = multiSelectPanelModel$searchCallback$1;
                if (iLoadCallback != null) {
                    iLoadCallback.onLoadSuccess(list);
                }
            }
        };
        C1847860y4r c1847860y4r = new C1847860y4r();
        c1847860y4r.LIZ = sortWeightRelationModel;
        sortWeightRelationModel.LJII();
        return c1847860y4r;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJII(IMUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        IMContactAdaptDataLayer.LIZ.getClass();
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            ImTask.callInBackground("ImContactService_updateIMUserFollowStatus", new ACallableS392S0100000_4(user, 17)).continueWith(new AContinuationS316S0200000_36(user, this, 6), Task.UI_THREAD_EXECUTOR);
            return;
        }
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(user));
        c23641098a.LIZIZ = new IMUserWriteParam("block_change", CollectionsKt__CollectionsKt.listOf((Object[]) new IMUserColumnsV2[]{IMUserColumnsV2.BLOCK, IMUserColumnsV2.FOLLOW_STATUS}), "request");
        c23641098a.LIZJ = "ImContactService_updateIMUserBlock";
        c23641098a.LIZLLL = C0FQE.LIZ();
        C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
        iMUserRepository.getClass();
        IMUserRepository.LJJJJI(c1849560y7bLIZ);
        if (!IMContactAdaptDataLayer.LJIIIIZZ()) {
            return;
        }
        ImTask.callInBackground("ImContactService_updateIMUserBlock", new ACallableS392S0100000_4(user, 16)).continueWith(new AContinuationS316S0200000_36(user, this, 5), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJIILLIIL(IMUser iMUser) {
        IMLog.i("imService", "update im user remark name");
        if (iMUser == null) {
            CrashlyticsWrapper.log("IMService.updateSimpleUser user = null");
            return;
        }
        IMContactAdaptDataLayer.LIZ.getClass();
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            ImTask.callInBackground("ImContactService_updateIMUserRemarkName", new ACallableS392S0100000_4(iMUser, 21)).continueWith(new AContinuationS316S0200000_36(iMUser, this, 10), Task.UI_THREAD_EXECUTOR);
            return;
        }
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        c23641098a.LIZIZ = new IMUserWriteParam("remark_name_change", CollectionsKt__CollectionsJVMKt.listOf(IMUserColumnsV2.REMARK_NAME), "request");
        c23641098a.LIZJ = "ImContactService_updateIMUserRemarkName";
        c23641098a.LIZLLL = C0FQE.LIZ();
        C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
        iMUserRepository.getClass();
        IMUserRepository.LJJJJI(c1849560y7bLIZ);
        if (!IMContactAdaptDataLayer.LJIIIIZZ()) {
            return;
        }
        ImTask.callInBackground("ImContactService_updateIMUserRemarkName", new ACallableS392S0100000_4(iMUser, 20)).continueWith(new AContinuationS316S0200000_36(iMUser, this, 9), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJIILL(SharePackage sharePackage, Set<IMContact> shownContactItems) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(shownContactItems, "shownContactItems");
        C1848800y6N.LJLJLJ(sharePackage, "long_press", shownContactItems, null, false, false, null, 120);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<IMUser> LJJIFFI(List<? extends IMUser> data, String keyword) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C397360FbH.LJFF().getClass();
        List<IMUser> listLJI = C397360FbH.LJI(keyword, data, false, true, false);
        Intrinsics.checkNotNullExpressionValue(listLJI, "searchFollowIMUser(...)");
        return listLJI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJIIIZ(String uid, AvatarImageView view) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(view, "view");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = uid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "relation_circle_create_group";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS908S0100000_24(view, 517));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List LJIIL(String from, List secUidList) {
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        Intrinsics.checkNotNullParameter(from, "from");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        c0ff8.LIZ.LJ = "ImContactService-queryIMUserList";
        List<String> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(secUidList);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZLLL = listFilterNotNull;
        return CollectionsKt___CollectionsKt.toMutableList((Collection) IMUserRepository.LJIJ(userRequestParam));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJIJL(int i, IImContactService.ILoadCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        relationFilterParams.LJIJJ = false;
        relationFilterParams.LJJIIZ = C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
        relationFilterParams.LJJIFFI = true;
        SimpleRecommendIMContact.LIZIZ("ImContactService-loadRecentContact", relationFilterParams, callback, i, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJJJJL(String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZ.LJ = "existUser";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        if (IMUserRepository.LJJIFFI(c0ff8.LIZ) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJIJLIJ(C1082710eAk params, C1836540xmb callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = params.LIZJ;
        relationFilterParams.LJIJJ = params.LIZIZ;
        relationFilterParams.LIZJ = params.LJFF;
        relationFilterParams.LJJI = params.LJI;
        relationFilterParams.LJJIIZ = C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
        relationFilterParams.LJJIFFI = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load loadRedPacketContact, start load contact list, source=");
        sb.append(params.LIZLLL);
        IMLog.i(StringBuilderCache.release(sb));
        C0FQF c0fqf = new C0FQF("loadRedPacketContact", params.LIZLLL);
        c0fqf.LIZ();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImContactService$loadRedPacketContact$1(relationFilterParams, params, c0fqf, callback, null), 2, null);
    }

    public static void LJJLIL(IMUser iMUser, boolean z) {
        boolean zIsAiDoubleMain;
        String aiDoubleAscriptionSecUid;
        String aiDoubleSecUid;
        IMUser.BotExtraInfo botExtraInfo;
        if (iMUser == null) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = iMUser.getUid();
        c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
        c0ff8.LIZ.LJ = "IMService-updateContactName";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJFF = z;
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
        if (iMUserLJJIFFI != null) {
            iMUser.setContactName(iMUserLJJIFFI.getContactName());
            iMUser.setImActiveLevel(iMUserLJJIFFI.getImActiveLevel());
        }
        String aiAliasNickName = null;
        if (iMUser.getBotExtraInfo() == null) {
            if (iMUserLJJIFFI != null) {
                botExtraInfo = iMUserLJJIFFI.getBotExtraInfo();
            } else {
                botExtraInfo = null;
            }
            iMUser.setBotExtraInfo(botExtraInfo);
        }
        ImGroupSupportAiSetting imGroupSupportAiSetting = ImGroupSupportAiSetting.INSTANCE;
        if (imGroupSupportAiSetting.isEnable() && iMUser.getAiDoubleSecUid() == null) {
            if (iMUserLJJIFFI != null) {
                aiDoubleSecUid = iMUserLJJIFFI.getAiDoubleSecUid();
            } else {
                aiDoubleSecUid = null;
            }
            iMUser.setAiDoubleSecUid(aiDoubleSecUid);
        }
        if (imGroupSupportAiSetting.isEnable() && iMUser.getAiDoubleAscriptionSecUid() == null) {
            if (iMUserLJJIFFI != null) {
                aiDoubleAscriptionSecUid = iMUserLJJIFFI.getAiDoubleAscriptionSecUid();
            } else {
                aiDoubleAscriptionSecUid = null;
            }
            iMUser.setAiDoubleAscriptionSecUid(aiDoubleAscriptionSecUid);
        }
        if (imGroupSupportAiSetting.isEnable() && iMUser.getAiAliasNickName() == null) {
            if (iMUserLJJIFFI != null) {
                aiAliasNickName = iMUserLJJIFFI.getAiAliasNickName();
            }
            iMUser.setAiAliasNickName(aiAliasNickName);
        }
        int socialRelationSubType = 0;
        if (imGroupSupportAiSetting.isEnable() && !iMUser.isAiDoubleMain()) {
            if (iMUserLJJIFFI != null) {
                zIsAiDoubleMain = iMUserLJJIFFI.isAiDoubleMain();
            } else {
                zIsAiDoubleMain = false;
            }
            iMUser.setAiDoubleMain(zIsAiDoubleMain);
        }
        if (ImAbNewReportV3Experiment.LIZ() && iMUser.getSocialRelationSubType() == -1) {
            if (iMUserLJJIFFI != null) {
                socialRelationSubType = iMUserLJJIFFI.getSocialRelationSubType();
            }
            iMUser.setSocialRelationSubType(socialRelationSubType);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJZ(C1082710eAk params, IImContactService.ILoadCallback callback) {
        List<String> list;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, params.LJ);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = params.LIZJ;
        relationFilterParams.LJIJJ = params.LIZIZ;
        relationFilterParams.LIZJ = params.LJFF;
        ArrayList arrayList = new ArrayList();
        if (params.LJI) {
            arrayList.add(C0FQE.LIZ());
        }
        List<String> list2 = params.LJII;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        relationFilterParams.LJIILIIL = arrayList;
        relationFilterParams.LJJIJL = params.LJIIJ;
        relationFilterParams.LJJIIZ = C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
        Aweme aweme = params.LJIIIIZZ;
        relationFilterParams.LJJIJ = aweme;
        relationFilterParams.LJJIJIIJI = params.LJIIIZ;
        String str = null;
        if (aweme != null) {
            list = aweme.shareRankSecUidList;
        } else {
            list = null;
        }
        relationFilterParams.LJJIJIIJIL = list;
        if (AbImShareCandidateReduceExp.LIZ().LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Aweme aweme2 = params.LJIIIIZZ;
            if (aweme2 != null) {
                str = aweme2.triangleShareListRankMap;
            }
            for (Map.Entry entry : C0K4F.LIZ(str).entrySet()) {
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(String.valueOf(entry.getValue()));
                if (floatOrNull != null) {
                    linkedHashMap.put(entry.getKey(), Float.valueOf(floatOrNull.floatValue()));
                }
            }
            relationFilterParams.LJJIJIL = MapsKt__MapsKt.toMap(CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap), new Comparator() { // from class: X.02BL
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((Number) ((Pair) t3).getSecond()).floatValue()), Float.valueOf(((Number) ((Pair) t2).getSecond()).floatValue()));
                }
            }));
        }
        relationFilterParams.LJJIFFI = true;
        String str2 = params.LIZLLL;
        int i = params.LIZ;
        if (i <= 0) {
            i = 25;
        }
        SimpleRecommendIMContact.LIZIZ(str2, relationFilterParams, callback, i, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String LJJJLIIL(String str, String str2, boolean z) {
        if (str2 == null) {
            str2 = "#";
        }
        String strLIZLLL = C194978119x.LIZLLL(str, str2, z);
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List LIZIZ(String str, List data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        C397360FbH.LJFF().getClass();
        List listLJI = C397360FbH.LJI(str, data, false, false, z);
        Intrinsics.checkNotNullExpressionValue(listLJI, "searchFollowIMUser(...)");
        return listLJI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJII(FragmentManager fragmentManager, String enterFrom, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        UserActivePrivacyHintDialogFragment.Companion.getClass();
        C1847980y53.LJ(fragmentManager, enterFrom, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJIIZI(FragmentManager fragmentManager, String enterFrom, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1754270vdu.LIZIZ().LLIIJLIL(fragmentManager, enterFrom, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final List<IMUser> searchFollowIMUser(List<? extends IMUser> data, String str, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        C397360FbH.LJFF().getClass();
        List<IMUser> listLJI = C397360FbH.LJI(str, data, false, z, false);
        Intrinsics.checkNotNullExpressionValue(listLJI, "searchFollowIMUser(...)");
        return listLJI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJI(String str, String secUid, C1837650xoO callback) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = secUid;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ImContactService-queryIMUser";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS918S0100000_34(callback, 859));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJI(DmtTextView dmtTextView, IMContact iMContact, String keyWord) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (dmtTextView == null) {
            return;
        }
        String str = "";
        if (iMContact == null) {
            dmtTextView.setText("");
            return;
        }
        IMUser iMUserLIZJ = C397360FbH.LIZJ(iMContact, "SearchShareMemberListViewHolder-bind");
        if (iMUserLIZJ != null) {
            C398590FdG.LJII(dmtTextView, iMUserLIZJ, keyWord, true, false, null, Boolean.FALSE, null);
            return;
        }
        if (iMContact instanceof IMConversation) {
            String conversationName = ((IMConversation) iMContact).getConversationName();
            String strLJ = C194978119x.LJ(conversationName);
            Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLJ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strLJFF = C194978119x.LJFF(conversationName);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = strLJFF.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String strLIZIZ = C194978119x.LIZIZ(conversationName, lowerCase, lowerCase2, keyWord);
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                strLIZIZ = "";
            }
            if (conversationName != null && conversationName.length() != 0) {
                str = conversationName;
            }
            C398590FdG.LJFF(dmtTextView, str, strLIZIZ, 0, true);
            return;
        }
        dmtTextView.setText(iMContact.getDisplayName());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final String convertPinyinToChinese(String str, String str2, String str3, String str4) {
        String strLIZIZ = C194978119x.LIZIZ(str, str2, str3, str4);
        if (strLIZIZ == null) {
            if (str4 == null) {
                return "";
            }
            return str4;
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final boolean LJJLIIIJJIZ(String str, String strPinyin, String keyWord, String keyWordPinyin) {
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(strPinyin, "strPinyin");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(keyWordPinyin, "keyWordPinyin");
        C397360FbH.LJFF().getClass();
        return C397360FbH.LIZIZ(str, strPinyin, keyWord, keyWordPinyin);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final IMUser getUser(String str, String str2, String source, boolean z) {
        UserRequestParam.Scene scene;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C568800MCl.LJFF()) {
            return null;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZ.LJ = source;
        if (z) {
            scene = UserRequestParam.Scene.CACHE_DB_NET;
        } else {
            scene = UserRequestParam.Scene.CACHE_DB;
        }
        c0ff8.LIZIZ(scene);
        return IMUserRepository.LJJ(c0ff8.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJJJZI(String str, String str2, String source, boolean z, Function1<? super IMUser, Unit> callback) {
        UserRequestParam.Scene scene;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            scene = UserRequestParam.Scene.CACHE_DB_NET;
        } else {
            scene = UserRequestParam.Scene.CACHE_DB;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZ.LJ = source;
        c0ff8.LIZIZ(scene);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJFF(int i, IMContact iMContact, Aweme aweme, boolean z, String str, String enterMethod, String str2) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LJLJJLL(i, iMContact, aweme, z, str, enterMethod, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJIIZILJ(String str, String str2, String followStatus, boolean z, String str3, Context context, C1820390xMY callback) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJIIZ(str, str2, followStatus, z, true, false, str3, context, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJIJJLI(int i, IMContact iMContact, Aweme aweme, boolean z, String str, String enterMethod, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJLJL(Integer.valueOf(i), iMContact, aweme, z, str, enterMethod, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0MOV] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    public final void LJJIIZ(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4, final Context context, final C0MOW callback) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new C1854550yFe();
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        HashMap map = new HashMap();
        if (boolValueOf.booleanValue()) {
            map.put("enter_from", "co_play");
        } else if (boolValueOf2.booleanValue()) {
            map.put("enter_from", "chat_room");
        } else {
            map.put("enter_from", "game_room");
        }
        map.put("to_user_id", str);
        if ("0".equals(str3)) {
            map.put("follow_type", "single");
        } else {
            map.put("follow_type", "mutual");
        }
        map.put("relation_tag", str3);
        if (boolValueOf.booleanValue()) {
            map.put("watch_type", "call_co_play");
        }
        if (str4 != null) {
            map.put("enter_method", str4);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeMain().M0(C1740710vI2.LJ(), map);
        C1866710yZG.LJFF("follow", map);
        platformAbility.getRelation().LJJLIIIIJ();
        platformAbility.getRelation().LJIL();
        platformAbility.getRelation().LJJIIJ();
        int i3 = 71;
        if (Intrinsics.areEqual("co_watch_interest_match", (Object) null)) {
            i = 71;
        } else {
            i = 0;
        }
        if (z) {
            platformAbility.getRelation().LJJLIIIJL();
            platformAbility.getRelation().LJJLIIIJL();
            platformAbility.getRelation().LJJZZI();
            i2 = 71002;
            i = 71;
        } else {
            i3 = -1;
            i2 = 0;
        }
        platformAbility.getFollowRelation().LIZJ(str, str2, i, i3, i2, z3, new C112N() { // from class: X.0MOV
            @Override // X.C112N
            public final void onFollowSuccess(FollowStatus followStatus) {
                callback.onFollowSuccess(followStatus);
            }

            @Override // X.C112N
            public final void onFollowFailed(Exception exc) throws JSONException {
                String string = context.getString(R.string.__res_0x7f113eeb);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                if (!platformAbility2.getNetwork().LJIIJJI(context)) {
                    string = context.getString(R.string.__res_0x7f11ba1f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                if (platformAbility2.getLegacy().LJJJJI(exc) instanceof ApiServerException) {
                    platformAbility2.getLegacy().LJJIIJZLJL(context, exc, R.string.__res_0x7f114be8);
                } else {
                    C1745020vOz.LJIIIIZZ(context, string, 0, 12);
                }
                if (exc != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("service", "follow_failed");
                        jSONObject.put("error", exc.toString());
                        MonitorUtils.monitorCommonLog("im_event", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ImContactService$followUser$1", "onFollowFailed", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }
}
