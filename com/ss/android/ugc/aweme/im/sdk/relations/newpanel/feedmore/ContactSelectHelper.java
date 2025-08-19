package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore;

import X.C0FEA;
import X.C0FQE;
import X.C0MIE;
import X.C0MPB;
import X.C0MPD;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1838240xpL;
import X.C1838280xpP;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839570xrU;
import X.C1839590xrW;
import X.C1839930xs4;
import X.C1840210xsW;
import X.C1840390xso;
import X.C1840470xsw;
import X.C1849540y7Z;
import X.C1857240yJz;
import X.C559770Lqe;
import X.C970390bFa;
import X.InterfaceC1838950xqU;
import X.InterfaceC1840010xsC;
import X.InterfaceC1848890y6W;
import X.InterfaceC383400Etr;
import Y.AComparatorS797S0100000_13;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImPickerFeedMoreAbExp;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForNormalShare$enterParams$2$doSearch$2;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.AFLambdaS475S0000000_13;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS93S0210000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ContactSelectHelper {
    public static final ContactSelectHelper LIZ = new ContactSelectHelper();
    public static final RelationFilterParams LIZIZ;

    public static boolean LIZ() {
        return C0FQE.LIZIZ().getOnlyCreateServiceGroup();
    }

    static {
        RelationFilterParams relationFilterParams = new RelationFilterParams(2, false, 2);
        relationFilterParams.LJI = true;
        relationFilterParams.LJIIZILJ = true;
        relationFilterParams.LJFF = true;
        relationFilterParams.LJIIIIZZ = true;
        relationFilterParams.LJJIIJ = true;
        relationFilterParams.LJIJI = true;
        LIZIZ = relationFilterParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static List LJI(List list) {
        boolean booleanValue;
        boolean zContains;
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(list, "<this>");
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_share_list_search_filter_not_friend", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ims25", "gena", "java/lang/Exception", ProfileManager.VERSION);
            booleanValue = true;
        }
        if (!booleanValue) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMUser iMUser = ((C1857240yJz) obj).LJI;
            if (iMUser != null && iMUser.getFollowStatus() != 2) {
                List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS365S0000000_12.get$arr$(437));
                if (listLIZIZ != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    Iterator it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(String.valueOf(C1754620veT.LJ(((Conversation) it.next()).getConversationId())));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                zContains = CollectionsKt___CollectionsKt.contains(EmptyList, iMUser.getUid());
            } else {
                zContains = true;
            }
            if (zContains) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Pair LJII(String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        List listLJ = C1849540y7Z.LJ(keyword, true, z, true, 8);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1857240yJz c1857240yJz = (C1857240yJz) next;
            IMUser iMUser = c1857240yJz.LJI;
            if (iMUser == null || iMUser.getFollowStatus() < 1) {
                if (!z) {
                    C0MIE c0mie = new C0MIE();
                    IMUser iMUser2 = c1857240yJz.LJI;
                    Intrinsics.checkNotNull(iMUser2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
                    if (c0mie.LIZ(iMUser2)) {
                    }
                }
            }
            arrayList.add(next);
        }
        return new Pair(listLJ, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.text.SpannableStringBuilder] */
    public static List LJIIIZ(String keyword, List list) {
        String conversationId;
        Conversation conversationLJIILL;
        int i;
        String conversationId2;
        Boolean boolValueOf;
        List<C1857240yJz> listLJ = list;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ(keyword);
        ArrayList arrayList = new ArrayList();
        Iterator it = listLIZ.iterator();
        while (true) {
            String conversationId3 = null;
            if (!it.hasNext()) {
                break;
            }
            Conversation conversationLJIILL2 = C1723450uqC.LIZ().LJIILL(((ConversationCoreInfo) it.next()).getConversationId(), false);
            if (conversationLJIILL2 != null && conversationLJIILL2.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationLJIILL2.getConversationId())) {
                IMConversation iMConversationLLLF = ConversationExtKt.LLLF(conversationLJIILL2);
                if (iMConversationLLLF != null) {
                    arrayList.add(iMConversationLLLF);
                }
            } else {
                IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("keyword=");
                sb.append(keyword);
                sb.append(" found group ");
                if (conversationLJIILL2 != null) {
                    conversationId2 = conversationLJIILL2.getConversationId();
                } else {
                    conversationId2 = null;
                }
                sb.append(conversationId2);
                sb.append(" is member=");
                if (conversationLJIILL2 != null) {
                    boolValueOf = Boolean.valueOf(conversationLJIILL2.isMember());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", is banned=");
                InterfaceC1848890y6W interfaceC1848890y6WLIZJ = C1838840xqJ.LIZIZ.LIZJ();
                if (conversationLJIILL2 != null) {
                    conversationId3 = conversationLJIILL2.getConversationId();
                }
                sb.append(interfaceC1848890y6WLIZJ.LJIIL(conversationId3));
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
        }
        if (listLJ == null) {
            listLJ = C1849540y7Z.LJ(keyword, true, false, false, 28);
        }
        C0MPD c0mpdLIZ = C0MPB.LIZ();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listLJ.iterator();
        while (it2.hasNext()) {
            String str = ((C1857240yJz) it2.next()).LJ;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        List<Member> listLIZIZ = c0mpdLIZ.LIZIZ(arrayList2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10)), 16));
        for (C1857240yJz c1857240yJz : listLJ) {
            Pair pair = TuplesKt.to(c1857240yJz.LJ, Integer.valueOf(c1857240yJz.LJFF));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        HashSet hashSet = new HashSet(arrayList.size());
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((IMConversation) it3.next()).getConversationId());
        }
        hashSet.addAll(arrayList3);
        IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_PANEL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xxxx wyh search groupListByName size ");
        sb2.append(arrayList.size());
        sb2.append(", membersByParticipant size ");
        sb2.append(listLIZIZ.size());
        sb2.append(' ');
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        for (Member member : listLIZIZ) {
            if (!hashSet.contains(member.getConversationId()) && (conversationLJIILL = C1723450uqC.LIZ().LJIILL(member.getConversationId(), false)) != null && !conversationLJIILL.isConsultChat() && conversationLJIILL.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationLJIILL.getConversationId())) {
                hashSet.add(member.getConversationId());
                IMConversation iMConversationLLLF2 = ConversationExtKt.LLLF(conversationLJIILL);
                iMConversationLLLF2.putExtra("search_hint_uid", Long.valueOf(member.getUid()));
                Integer num = (Integer) linkedHashMap.get(String.valueOf(member.getUid()));
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                i = -1;
                            } else {
                                i = 1;
                            }
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 5;
                    }
                    iMConversationLLLF2.putExtra("search_hint_type", Integer.valueOf(i));
                }
                mutableList.add(iMConversationLLLF2);
            }
        }
        Set<C559770Lqe> setLJIIJ = SearchUtils.LJIIJ(keyword, "share", AFLambdaS475S0000000_13.get$arr$(8), AFLambdaS426S0000000_13.get$arr$(40));
        if (setLJIIJ != null) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLJIIJ, 10));
            for (C559770Lqe c559770Lqe : setLJIIJ) {
                Conversation conversation = c559770Lqe.LIZ;
                if (conversation != null && conversation.getConversationId() != null) {
                    if (conversation != null) {
                        conversationId = conversation.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(hashSet, conversationId)) {
                        continue;
                    } else {
                        IMConversation iMConversationLLLF3 = ConversationExtKt.LLLF(conversation);
                        Iterator it4 = c559770Lqe.LIZJ.iterator();
                        if (it4.hasNext()) {
                            Object next = it4.next();
                            while (it4.hasNext()) {
                                String str2 = (String) it4.next();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append((String) next);
                                sb3.append(' ');
                                sb3.append(str2);
                                next = StringBuilderCache.release(sb3);
                            }
                            String str3 = (String) next;
                            LinkedHashSet<androidx.core.util.Pair<IMUser, Integer>> linkedHashSet = c559770Lqe.LIZIZ;
                            if (linkedHashSet != null) {
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
                                Iterator<androidx.core.util.Pair<IMUser, Integer>> it5 = linkedHashSet.iterator();
                                while (it5.hasNext()) {
                                    androidx.core.util.Pair<IMUser, Integer> next2 = it5.next();
                                    IMUser user = next2.first;
                                    Integer num2 = next2.second;
                                    Intrinsics.checkNotNull(user);
                                    Intrinsics.checkNotNullParameter(user, "user");
                                    arrayList5.add(SearchUtils.LJIIIIZZ(SearchUtils.LJII(num2, user), 0, str3, UserPublishActiveness.INVALID_VALUE, 0, 96));
                                }
                                Iterator it6 = arrayList5.iterator();
                                if (it6.hasNext()) {
                                    ?? next3 = it6.next();
                                    while (it6.hasNext()) {
                                        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) it6.next();
                                        next3 = (SpannableStringBuilder) next3;
                                        if (!StringsKt__StringsKt.isBlank(spannableStringBuilder)) {
                                            next3.append(", ").append((CharSequence) spannableStringBuilder);
                                        }
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) next3;
                                    if (spannableStringBuilder2 != null) {
                                        iMConversationLLLF3.setSpannableStringBuilder(new SpannableStringBuilder(C0FEA.LIZ(R.string.__res_0x7f1148f9)).append((CharSequence) spannableStringBuilder2));
                                    }
                                } else {
                                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                                }
                            }
                            mutableList.add(iMConversationLLLF3);
                        } else {
                            throw new UnsupportedOperationException("Empty collection can't be reduced.");
                        }
                    }
                }
                arrayList4.add(Unit.INSTANCE);
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS797S0100000_13(AFLambdaS449S0000000_36.get$arr$(41), 1));
        return mutableList;
    }

    public static void LJFF(final Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, Map map, final ChatEnterParams chatEnterParams) {
        Object obj;
        IMContactSelectDataConfig iMContactSelectDataConfigLJI;
        Bundle extras;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            C1840210xsW.LIZ((Activity) context);
            return;
        }
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        Object obj2 = null;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            obj = extras.get("function_type");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            obj2 = obj;
        }
        if (Intrinsics.areEqual(obj2, "group")) {
            C970390bFa.LIZ(sharePackage.getIdentifier());
        }
        C1839930xs4.LJIILIIL(sharePackage, true);
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        C1839930xs4.LJIIL(builder2, true, new ALambdaS867S0100000_36(builder2, 714));
        builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqz
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 7)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((ContactSelectHelper$enterChooseContactForNormalShare$enterParams$2$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForNormalShare$enterParams$2$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 29)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForNormalShare$enterParams$2$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 78), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForNormalShare$enterParams$2$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 78));
            }
        };
        builder.LIZ.LJI = builder2.build();
        C1839930xs4.LJIIJ(builder, context);
        C1839930xs4.LJIIJJI(builder, true, new ALambdaS561S0200000_36(builder, chatEnterParams, 144));
        LIZ.getClass();
        final boolean z = !LIZ();
        C1840470xsw.LIZ(builder, context, false, AFLambdaS394S0000000_36.get$arr$(135), new Function2<List<EnterRelationEntrance>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForNormalShare$enterParams$3$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<EnterRelationEntrance> list, Boolean bool) {
                List<EnterRelationEntrance> list2 = list;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(list2, "list");
                if (z) {
                    InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
                    C1838280xpP c1838280xpP = new C1838280xpP();
                    c1838280xpP.LJIILIIL = ABTestSelectPanelUIRefactor.LIZ();
                    list2.add(C1838960xqV.LIZIZ(interfaceC1838950xqUCreate, c1838280xpP.LIZ(), null, chatEnterParams, zBooleanValue, null, 16));
                }
                return Unit.INSTANCE;
            }
        }, null, new ALambdaS93S0210000_36(builder, z, chatEnterParams, 7), 18);
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.showType(ShowType.SHORT);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("more_share");
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            iMContactSelectDataConfigLJI = ShareConfigRepo.LIZLLL(LIZIZ, false, false, false, null, null, null, false, false, false, false, 4094);
        } else {
            iMContactSelectDataConfigLJI = ShareConfigRepo.LJI(LIZIZ, false, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        }
        builder3.contactListConfig(iMContactSelectDataConfigLJI);
        C1839930xs4.LJII(builder3, true, true);
        C1839930xs4.LIZIZ(builder3, true);
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xrz
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
            public void onPanelEvent(PanelEvent panelEvent) {
                ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void onShow(BottomSheetDialog bottomSheetDialog) {
                ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZ(DmtStatusView statusView) {
                Intrinsics.checkNotNullParameter(statusView, "statusView");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LJ(PanelEvent panelEvent) {
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                C1839930xs4.LJFF(panelEvent, true);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                return C1839930xs4.LJI(context, panelEventBeforeInterceptor, false, 12);
            }
        });
        builder.LIZIZ(builder3.build());
        IContactSelectFragmentDismissListener iContactSelectFragmentDismissListener = new IContactSelectFragmentDismissListener() { // from class: X.0xrw
            @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
            public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                EventBusWrapper.post(new C1839840xrv());
            }
        };
        ContactParams contactParams = builder.LIZ;
        contactParams.LJIILIIL = iContactSelectFragmentDismissListener;
        contactParams.LJIIZILJ = sharePackage;
        contactParams.LJIJ = iImShareCallback;
        builder.LIZ.LJIIJJI = new HashMap<>(map);
        ContactParams contactParamsBuild = builder.build();
        int i = ContactSelectFragment.L1;
        C1840390xso.LIZ((FragmentActivity) context, contactParamsBuild);
    }

    public static void LIZIZ(final Context context, Map mobExtra, String createSource, int i, List roomUidList, List invitingUidList) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Intrinsics.checkNotNullParameter(createSource, "createSource");
        Intrinsics.checkNotNullParameter(roomUidList, "roomUidList");
        Intrinsics.checkNotNullParameter(invitingUidList, "invitingUidList");
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            C1840210xsW.LIZ((Activity) context);
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = (String) mobExtra.get("a:voip_room_id");
        if (str == null) {
            str = "0";
        }
        ArrayList arrayList = new ArrayList(roomUidList);
        arrayList.addAll(invitingUidList);
        IMContactSelectDataConfig iMContactSelectDataConfigLIZJ = BaseShareConfigRepo.LIZ.LIZJ(arrayList, null);
        int size = roomUidList.size();
        ContactParams.Builder builder = new ContactParams.Builder();
        builder.LIZ.LJIIIIZZ = new EntranceParams(CollectionsKt__CollectionsJVMKt.listOf(new F2fCreateGroupEntrance(null, null, false, null)), null, false, 6, null);
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.searchHeightType(SearchHeightType.SHORT);
        builder.LIZ.LJI = builder2.build();
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.chooseMode(C1839590xrW.LIZIZ);
        ALambdaS584S0200000_8 aLambdaS584S0200000_8 = new ALambdaS584S0200000_8(roomUidList, (List<String>) invitingUidList, (List<String>) 27);
        builder3.getClass();
        builder3.LJIILL = aLambdaS584S0200000_8;
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmH
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
            public void onPanelEvent(PanelEvent panelEvent) {
                ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void onShow(BottomSheetDialog bottomSheetDialog) {
                ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZ(DmtStatusView statusView) {
                Intrinsics.checkNotNullParameter(statusView, "statusView");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LJ(PanelEvent panelEvent) {
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                List<IMContact> list;
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list = panelEventBeforeInterceptor.LJFF) == null || list.size() < 10) {
                    return false;
                }
                DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                return true;
            }
        });
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.contactListConfig(iMContactSelectDataConfigLIZJ);
        builder3.LJIIIZ = size;
        builder.LIZIZ(builder3.build());
        HashMap<String, String> map = new HashMap<>();
        map.putAll(mobExtra);
        builder.LIZ.LJIIJJI = map;
        C1839420xrF c1839420xrF = new C1839420xrF();
        C1838280xpP c1838280xpPLIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
        c1838280xpPLIZ.LJ = string;
        c1838280xpPLIZ.LIZ = createSource;
        c1838280xpPLIZ.LIZIZ(Integer.valueOf(i));
        c1838280xpPLIZ.LJII = mobExtra;
        c1838280xpPLIZ.LJI = mobExtra;
        c1838280xpPLIZ.LJIIIIZZ = str;
        c1839420xrF.LIZIZ(c1838280xpPLIZ.LIZ(), null);
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        c1839420xrF.LJIIJ = true;
        c1839420xrF.LJIIJJI = chatEnterParams;
        C1839430xrG mainBtnParams = c1839420xrF.LIZ();
        Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
        builder.LIZ.LJIILL = mainBtnParams;
        builder.LIZ.LIZ = new C1839570xrU(null, null, false, false, false, true, false, 223);
        ContactParams contactParamsBuild = builder.build();
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            int i2 = ContactSelectFragment.L1;
            C1840390xso.LIZ(fragmentActivity, contactParamsBuild);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final android.content.Context r24, java.util.Map r25, long r26, java.lang.String r28, java.lang.String r29, int r30, final java.lang.String r31, kotlin.Pair r32, final java.util.List r33, final java.util.List r34) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper.LJ(android.content.Context, java.util.Map, long, java.lang.String, java.lang.String, int, java.lang.String, kotlin.Pair, java.util.List, java.util.List):void");
    }

    public final void LIZJ(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, String str, String str2, Callback<RelationPanelData> callback, String str3, ShowType showType, ChooseMode chooseMode, boolean z, boolean z2, List<String> list, EnterRelationParams.GroupTypeFilter groupTypeFilter, LinkedHashSet<IMContact> linkedHashSet, boolean z3, boolean z4, ChatEnterParams chatEnterParams, boolean z5, InterfaceC1840010xsC interfaceC1840010xsC, boolean z6, boolean z7) {
        FragmentActivity fragmentActivity;
        Object obj;
        Bundle extras;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseMode, "chooseMode");
        Context baseContext = context;
        while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof FragmentActivity)) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        }
        Object obj2 = null;
        if ((baseContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) baseContext) != null) {
            if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
                C1840210xsW.LIZ(fragmentActivity);
                return;
            }
            if (((Boolean) ImPickerFeedMoreAbExp.LIZ.getValue()).booleanValue()) {
                if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                    obj = extras.get("function_type");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    obj2 = obj;
                }
                if (Intrinsics.areEqual(obj2, "group")) {
                    C970390bFa.LIZ(sharePackage.getIdentifier());
                }
                C1839930xs4.LJIILIIL(sharePackage, !z7);
                new ShareFeedMorePickerLauncher(context, sharePackage, iImShareCallback, str, str2, callback, str3, z, z2, list, groupTypeFilter, linkedHashSet, z3, z4, chatEnterParams, z5, interfaceC1840010xsC, z6, z7).LJIIIIZZ(context);
                return;
            }
            ContactParams contactParamsLJIIIIZZ = LJIIIIZZ(this, context, sharePackage, iImShareCallback, str, str2, callback, str3, showType, chooseMode, z, z2, list, groupTypeFilter, linkedHashSet, z3, z4, chatEnterParams, z5, interfaceC1840010xsC, z6, z7, null, true, 2097152);
            int i = ContactSelectFragment.L1;
            C1840390xso.LIZ(fragmentActivity, contactParamsLJIIIIZZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.model.ContactParams LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper r41, final android.content.Context r42, com.ss.android.ugc.aweme.sharer.ui.SharePackage r43, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback r44, java.lang.String r45, java.lang.String r46, com.ss.android.ugc.aweme.im.service.callbacks.Callback r47, java.lang.String r48, com.ss.android.ugc.aweme.im.service.model.ShowType r49, com.ss.android.ugc.aweme.im.service.model.ChooseMode r50, boolean r51, boolean r52, java.util.List r53, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter r54, java.util.LinkedHashSet r55, boolean r56, boolean r57, com.ss.android.ugc.aweme.im.service.model.ChatEnterParams r58, boolean r59, X.InterfaceC1840010xsC r60, boolean r61, boolean r62, X.C1839810xrs r63, boolean r64, int r65) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper.LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper, android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.im.service.callbacks.Callback, java.lang.String, com.ss.android.ugc.aweme.im.service.model.ShowType, com.ss.android.ugc.aweme.im.service.model.ChooseMode, boolean, boolean, java.util.List, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams$GroupTypeFilter, java.util.LinkedHashSet, boolean, boolean, com.ss.android.ugc.aweme.im.service.model.ChatEnterParams, boolean, X.0xsC, boolean, boolean, X.0xrs, boolean, int):com.ss.android.ugc.aweme.im.service.model.ContactParams");
    }
}
