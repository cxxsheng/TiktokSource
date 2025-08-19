package kotlin.jvm.internal;

import X.AbstractC380560EpH;
import X.C0FF8;
import X.C380470Ep8;
import X.C382170Ers;
import X.C387140Ezt;
import X.C970950bGU;
import X.InterfaceC370670EYk;
import X.InterfaceC372210Ebo;
import X.InterfaceC390510FCs;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable;
import com.bytedance.kmp.live.base.RoomBaseContext;
import com.bytedance.kmp.live.room.discovery.DiscoveryContext;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository$loadData$1$1;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository$loadData$2$1;
import com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository;
import com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository$loadData$1$1;
import com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository$loadData$2$1;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberVideoChatViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.usercenter.service.UCFriendServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public class ALambdaS79S0110000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        C387140Ezt c387140Ezt = (C387140Ezt) obj;
        c387140Ezt.getClass();
        c387140Ezt.LIZ.LIZ("enabled", Boolean.valueOf(aLambdaS79S0110000_8.z1));
        c387140Ezt.LIZ.LIZ("interactionSource", (InterfaceC370670EYk) aLambdaS79S0110000_8.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        BuildersKt__Builders_commonKt.launch$default((InactiveMembersRepository) aLambdaS79S0110000_8.l0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InactiveMembersRepository$loadData$1$1((InactiveMembersRepository) aLambdaS79S0110000_8.l0, (GroupMemberTagPageModel) obj, aLambdaS79S0110000_8.z1, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        InactiveMembersRepository inactiveMembersRepository = (InactiveMembersRepository) aLambdaS79S0110000_8.l0;
        BuildersKt__Builders_commonKt.launch$default(inactiveMembersRepository, null, null, new InactiveMembersRepository$loadData$2$1(inactiveMembersRepository, (Throwable) obj, aLambdaS79S0110000_8.z1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        IDanmakuSourceObservable.Observer it = (IDanmakuSourceObservable.Observer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<IDanmakuDataSource.Segment> list = ((DanmakuSource) aLambdaS79S0110000_8.l0).f9834m;
        ArrayList arrayList = new ArrayList();
        Iterator<IDanmakuDataSource.Segment> it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, it2.next().getData());
        }
        it.onDanmakuInvalid(arrayList, aLambdaS79S0110000_8.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        Throwable th = (Throwable) obj;
        ((FansRepository) aLambdaS79S0110000_8.l0).j = false;
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansContactPickerRepository error, ");
        sb.append(th);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        FansRepository fansRepository = (FansRepository) aLambdaS79S0110000_8.l0;
        BuildersKt__Builders_commonKt.launch$default(fansRepository, null, null, new FansRepository$loadData$2$1(fansRepository, th, aLambdaS79S0110000_8.z1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        C382170Ers build = (C382170Ers) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        List<String> ids = (List) aLambdaS79S0110000_8.l0;
        build.getClass();
        Intrinsics.checkNotNullParameter(ids, "ids");
        build.LIZ = ids;
        build.LIZIZ = true;
        build.LIZLLL = aLambdaS79S0110000_8.z1;
        build.LIZJ = "IMUserLabelManager-fetchLabelSync";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        InterfaceC390510FCs<DiscoveryContext> interfaceC390510FCsYk1;
        InterfaceC372210Ebo it = (InterfaceC372210Ebo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS79S0110000_8.z1) {
            MediaTopAreaViewModel mediaTopAreaViewModelInvoke$lambda$0$0 = ALambdaS27S1210000_8.invoke$lambda$0$0((Lazy) aLambdaS79S0110000_8.l0);
            int iLIZ = (int) (it.LIZ() >> 32);
            mediaTopAreaViewModelInvoke$lambda$0$0.getClass();
            C970950bGU c970950bGU = RoomBaseContext.g;
            String strValueOf = String.valueOf(mediaTopAreaViewModelInvoke$lambda$0$0.b);
            c970950bGU.getClass();
            RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(strValueOf);
            if (roomBaseContextLIZ != null && (interfaceC390510FCsYk1 = roomBaseContextLIZ.Yk1()) != null) {
                interfaceC390510FCsYk1.LIZ(new ALambdaS20S0001000_3(iLIZ, 2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        C380470Ep8 c380470Ep8;
        List<AbstractC380560EpH> insertList = (List) obj;
        Intrinsics.checkNotNullParameter(insertList, "insertList");
        if (aLambdaS79S0110000_8.z1) {
            UCFriendServiceImpl uCFriendServiceImpl = UCFriendServiceImpl.LIZ;
            List list = (List) aLambdaS79S0110000_8.l0;
            if (uCFriendServiceImpl.LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateNewInsertAffinityIndex, size=");
                sb.append(insertList.size());
                UCFriendServiceImpl.LJIIL(StringBuilderCache.release(sb));
                for (AbstractC380560EpH abstractC380560EpH : insertList) {
                    int iIndexOf = list.indexOf(abstractC380560EpH.getPrimaryKey());
                    if (iIndexOf >= 0 && (abstractC380560EpH instanceof C380470Ep8) && (c380470Ep8 = (C380470Ep8) abstractC380560EpH) != null) {
                        c380470Ep8.LJFF = iIndexOf;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S0110000_8 aLambdaS79S0110000_8, Object obj) {
        ?? EmptyList;
        String string;
        RecommendFansResponse recommendFansResponse = (RecommendFansResponse) obj;
        ((FansRepository) aLambdaS79S0110000_8.l0).j = false;
        List<RecommendFans> listLJJLIIIJLJLI = recommendFansResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
            for (RecommendFans recommendFans : listLJJLIIIJLJLI) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                c0ff8.LIZ.LJ = "FansRepository-loadData";
                Long lLIZLLL = recommendFans.LIZLLL();
                if (lLIZLLL != null) {
                    string = lLIZLLL.toString();
                } else {
                    string = null;
                }
                c0ff8.LIZ.LIZ = string;
                String strLIZJ = recommendFans.LIZJ();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZIZ = strLIZJ;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                RecommendFans.IMUserWithTag iMUserWithTagLIZIZ = recommendFans.LIZIZ();
                if (iMUserLJJ != null && Integer.valueOf(iMUserLJJ.getFollowStatus()) != null) {
                    iMUserWithTagLIZIZ.setFollowStatus(iMUserLJJ.getFollowStatus());
                }
                EmptyList.add(iMUserWithTagLIZIZ);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((FansRepository) aLambdaS79S0110000_8.l0).i = recommendFansResponse.getHasMore();
        if (EmptyList.isEmpty()) {
            IMLog2.LIZJ(IMModuleTag.CONTACT_PICKER, "FansContactPickerRepository response has more but fans list is empty, reset hasMore to false");
            ((FansRepository) aLambdaS79S0110000_8.l0).i = false;
        }
        ((FansRepository) aLambdaS79S0110000_8.l0).h = recommendFansResponse.getNextCursor();
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansContactPickerRepository response, list size: ");
        sb.append(EmptyList.size());
        sb.append(", cursor: ");
        sb.append(recommendFansResponse.getNextCursor());
        sb.append(", hasMore: ");
        sb.append(recommendFansResponse.getHasMore());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        FansRepository fansRepository = (FansRepository) aLambdaS79S0110000_8.l0;
        BuildersKt__Builders_commonKt.launch$default(fansRepository, null, null, new FansRepository$loadData$1$1(aLambdaS79S0110000_8.z1, fansRepository, EmptyList, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS79S0110000_8 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS79S0110000_8.invoke$7(kotlin.jvm.internal.ALambdaS79S0110000_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0110000_8(DanmakuSource danmakuSource, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = danmakuSource;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0110000_8(List list, List<String> list2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0110000_8(FansRepository fansRepository, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = fansRepository;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0110000_8(InactiveMembersRepository inactiveMembersRepository, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = inactiveMembersRepository;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0110000_8(GroupMemberVideoChatViewModel groupMemberVideoChatViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = groupMemberVideoChatViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0110000_8(boolean z, boolean z2, Lazy<MediaTopAreaViewModel> lazy) {
        super(1);
        this.$t = lazy;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0110000_8(boolean z, InterfaceC370670EYk interfaceC370670EYk, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = interfaceC370670EYk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0110000_8(boolean z, boolean z2, List<String> list) {
        super(1);
        this.$t = list;
        this.z1 = z;
        this.l0 = z2;
    }
}
