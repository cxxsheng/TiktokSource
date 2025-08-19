package com.ss.android.ugc.aweme.lvideo.theater.entry_guide;

import X.AbstractC547470LSk;
import X.C561410LtI;
import X.C815870Vsk;
import X.InterfaceC853900XUz;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideContentType;
import com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc;
import com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc$loadLocalCachedGuidInfo$1;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class LVTEntryGuideBloc implements InterfaceC853900XUz {
    public static final LVTEntryGuideBloc LIZ = new LVTEntryGuideBloc();
    public static final Keva LIZIZ;
    public static final MutableSharedFlow<AbstractC547470LSk> LIZJ;
    public static final Map<String, Long> LIZLLL;
    public static final Map<String, Long> LJ;
    public static C815870Vsk LJFF;
    public static final MutableSharedFlow<C815870Vsk> LJI;

    @Override // X.InterfaceC853900XUz
    public final C815870Vsk LIZ() {
        return LJFF;
    }

    @Override // X.InterfaceC853900XUz
    public final MutableSharedFlow LIZJ() {
        return LJI;
    }

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guideInfoCache_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastShowAt_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_shownContentIdListKey_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static boolean LJI() {
        C561410LtI c561410LtILIZJ = DateUtils.LIZJ();
        long jLJII = DateUtils.LJII(c561410LtILIZJ.LIZ);
        long jLJII2 = DateUtils.LJII(c561410LtILIZJ.LIZIZ);
        long j = LIZIZ.getLong(LJ(), 0L);
        if (jLJII <= j && j <= jLJII2) {
            return true;
        }
        return false;
    }

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("LVTEntryGuideRepo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        MutableSharedFlow<AbstractC547470LSk> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        LIZJ = mutableSharedFlowMutableSharedFlow$default;
        LIZLLL = new LinkedHashMap();
        LJ = new LinkedHashMap();
        LJI = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.0LtA
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LVTEntryGuideBloc";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                LVTEntryGuideBloc lVTEntryGuideBloc = LVTEntryGuideBloc.LIZ;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LVTEntryGuideBloc$loadLocalCachedGuidInfo$1(null), 3, null);
            }
        };
        FlowKt.launchIn(FlowKt.onEach(mutableSharedFlowMutableSharedFlow$default, new AnonymousClass1(null)), CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()));
        AccountProxyService.get().addLoginOrLogoutListener(iLoginOrLogoutListener);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LVTEntryGuideBloc$loadLocalCachedGuidInfo$1(null), 3, null);
    }

    public static void LJII(C815870Vsk c815870Vsk) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LVTEntryGuideBloc$onNewGuideInfo$1(c815870Vsk, null), 3, null);
    }

    @Override // X.InterfaceC853900XUz
    public final void LIZIZ(AbstractC547470LSk action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LVTEntryGuideBloc$addAction$1(action, null), 3, null);
    }

    public static void LJIIIIZZ(C815870Vsk c815870Vsk) {
        String strLIZIZ;
        if (c815870Vsk.LJ() == GuideContentType.LIVE) {
            return;
        }
        if (c815870Vsk.LJ() != GuideContentType.LONG_VIDEO) {
            strLIZIZ = c815870Vsk.LIZJ();
        } else {
            strLIZIZ = c815870Vsk.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
        }
        Keva keva = LIZIZ;
        String string = keva.getString(LJFF(), "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            keva.storeString(LJFF(), strLIZIZ);
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        if (mutableList.contains(strLIZIZ)) {
            return;
        }
        mutableList.add(strLIZIZ);
        if (mutableList.size() > 50) {
            mutableList = mutableList.subList((mutableList.size() - 50) - 1, mutableList.size());
        }
        keva.storeString(LJFF(), CollectionsKt___CollectionsKt.joinToString$default(mutableList, null, null, null, 0, null, null, 63, null));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc$1", f = "LVTEntryGuideBloc.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC547470LSk, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AbstractC547470LSk abstractC547470LSk, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(abstractC547470LSk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 520
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
