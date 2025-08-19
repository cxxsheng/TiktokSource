package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.AbstractC2274651Dts;
import X.C1381520lwh;
import X.C1387290m60;
import X.C1387490m6K;
import X.C1387700m6f;
import X.C2268221DjV;
import X.C535250KsC;
import X.C535270KsE;
import X.C677030QaI;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import Y.AConsumerS116S0100000_29;
import android.text.TextUtils;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.memories.component.MemoriesPlayerRootComponent;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoriesRequest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesMobService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS45S2000000_29;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesServiceImpl implements IMemoriesService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(401));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(315));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(398));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(317));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(399));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(316));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(402));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(400));

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final String getPastMemoryPromoteUrl() {
        return "https://p3.douyinpic.com/obj/im-resource/1659427136672-ts-6d656d6f726965732e706e67?from=1983113181";
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final boolean topOnLineShowShareMemoryEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final String getCloudAlbumVersion() {
        return "5.0.0";
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesRepoService repoService() {
        return new IMemoriesRepoService() { // from class: X.0KsD
            @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService
            public final IMemoriesRepoService.ITopOnlineFlashback topOnlineFlashback() {
                return C535250KsC.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final ILocalMemoryHelper localMemoryHelper() {
        Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
        return C1387290m60.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesDataService dataService() {
        return (IMemoriesDataService) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesLaunchService launchService() {
        return (IMemoriesLaunchService) this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesMobService mobService() {
        return (IMemoriesMobService) this.LJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesPrivateService privateService() {
        return (IMemoriesPrivateService) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesPublishService publishService() {
        return (IMemoriesPublishService) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final IMemoriesThemeVideoService themeVideoService() {
        return (IMemoriesThemeVideoService) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final boolean hasEnterToday() {
        String str = C535270KsE.LIZ.format(new Date());
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1381520lwh.LIZIZ());
        sb.append("_has_enter_player_toady_%s");
        String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return keva.getBoolean(str2, false);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final String getMemoryVersion(Integer num) {
        int iIntValue;
        Triple<Integer, Integer, Integer> tripleLIZJ = C677030QaI.LIZJ();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return C677030QaI.LIZ(tripleLIZJ, iIntValue, 1);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final void hideTopOnLineMemory(String version) {
        InterfaceC497690JWy accountService;
        User curUser;
        String secUid;
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null && (secUid = curUser.getSecUid()) != null) {
            Keva keva = C535270KsE.LIZIZ;
            Set<String> stringSet = keva.getStringSet(C535250KsC.LIZIZ(), new LinkedHashSet());
            stringSet.add(version);
            keva.storeStringSet(C535250KsC.LIZIZ(), stringSet);
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C535250KsC.LIZJ());
            sb.append("_hidden_time");
            keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
            if (!C1387490m6K.LIZ(secUid, version)) {
                reportPastMemoryAlbums(CollectionsKt__CollectionsJVMKt.listOf(version), 1, new ALambdaS45S2000000_29(secUid, version, 4), AFLambdaS377S0000000_19.get$arr$(401));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isTopOnLineMemoryHidden(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "version"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.length()
            r7 = 1
            r1 = 0
            if (r0 != 0) goto Le
            return r7
        Le:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            if (r0 == 0) goto L8e
            X.0JWy r0 = r0.getAccountService()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L8e
            java.lang.String r3 = r0.getSecUid()
            if (r3 == 0) goto L8e
            kotlin.Lazy r0 = r8.LIZ
            java.lang.Object r2 = r0.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            if (r2 == 0) goto L4e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hide_share_memories_version_"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            java.lang.String r0 = r2.getString(r1, r0)
            if (r0 == 0) goto L4e
            boolean r0 = r0.equals(r9)
            if (r0 != 0) goto L8b
        L4e:
            com.bytedance.keva.Keva r2 = X.C535270KsE.LIZIZ
            java.lang.String r1 = X.C535250KsC.LIZIZ()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Set r6 = r2.getStringSet(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = X.C535250KsC.LIZJ()
            r1.append(r0)
            java.lang.String r0 = "_hidden_time"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4 = 0
            long r2 = r2.getLong(r0, r4)
            boolean r0 = r6.contains(r9)
            if (r0 == 0) goto L8c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L8c
            long r0 = java.lang.System.currentTimeMillis()
            boolean r0 = com.ss.android.ugc.aweme.utils.DateUtils.LJI(r2, r0)
            if (r0 == 0) goto L8c
        L8b:
            return r7
        L8c:
            r7 = 0
            return r7
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesServiceImpl.isTopOnLineMemoryHidden(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final UIGroupLogicComponent<InfiniBusinessRootApi> createRootComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return new MemoriesPlayerRootComponent(parentGroupScene, diContainer);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final void pastMemoryShowRecord(int i, int i2, long j, String str) {
        ((PastMemoriesRequest) this.LIZIZ.getValue()).pastMemoryShowRecord(i, i2, j, str).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(141), 97), new AConsumerS116S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(151), 97));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public final void reportPastMemoryAlbums(List<String> versions, int i, Function0<Unit> function0, Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(versions, "versions");
        if (versions.isEmpty()) {
            if (function0 != null) {
                function0.invoke();
            }
            C1387700m6f.LIZ("report empty pastmemory albums success!");
            return;
        }
        int iLJ = C677030QaI.LJ(versions.get(0));
        if (iLJ != 0) {
            if (function1 != null) {
                function1.invoke(new Throwable("unfortunately, only past_type_today is supported yet"));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try to report pastmemory albums of not supported pasttype: ");
            sb.append(iLJ);
            C1387700m6f.LJ(StringBuilderCache.release(sb));
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(versions, 10));
        for (String str : versions) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            String strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
        }
        if (i == 1) {
            ((PastMemoriesRequest) this.LIZIZ.getValue()).deleteMemoryAlbum((String) arrayList.get(0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS232S0300000_9((Function1) function1, (Function1<? super Throwable, Unit>) arrayList, (List<String>) function0, (Function0<Unit>) 7), 97), new AConsumerS116S0100000_29((Function1) new ALambdaS482S0200000_9(function1, (Function1<? super Throwable, Unit>) arrayList, (List<String>) 41), 97));
            return;
        }
        PastMemoriesRequest pastMemoriesRequest = (PastMemoriesRequest) this.LIZIZ.getValue();
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
        Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
        pastMemoriesRequest.reportLocalMemoryAlbums(strJoin).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS232S0300000_9((Function1) function1, (Function1<? super Throwable, Unit>) function0, (Function0<Unit>) arrayList, (List<String>) 8), 97), new AConsumerS116S0100000_29((Function1) new ALambdaS893S0100000_9((Function1) function1, 230), 97));
    }
}
