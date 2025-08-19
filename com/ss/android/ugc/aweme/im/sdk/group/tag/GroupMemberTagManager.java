package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1723450uqC;
import X.C1749290vVs;
import X.C1749330vVw;
import X.C1749500vWD;
import X.C1749540vWH;
import X.C1750190vXK;
import X.C568800MCl;
import X.InterfaceC375780EhZ;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes29.dex */
public final class GroupMemberTagManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(644));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(647));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(646));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(645));

    public static ConcurrentHashMap LJ() {
        return (ConcurrentHashMap) LIZLLL.getValue();
    }

    public static void LIZ(GroupMemberTagRequestParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1749500vWD c1749500vWD = new C1749500vWD();
        c1749500vWD.LIZIZ = params;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new GetGroupMemberTagEngine$start$1(new C1749540vWH(c1749500vWD), null), 3, null);
    }

    public static LocalGroupMemberTagInfo LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Lazy lazy = LIZ;
        LocalGroupMemberTagInfo localGroupMemberTagInfo = (LocalGroupMemberTagInfo) ((ConcurrentHashMap) lazy.getValue()).get(conversationId);
        if (localGroupMemberTagInfo == null) {
            IMKevaConfig.Companion.getClass();
            localGroupMemberTagInfo = C1750190vXK.LIZ().getLocalGroupMemberTagInfo(conversationId);
            if (localGroupMemberTagInfo != null) {
                ((ConcurrentHashMap) lazy.getValue()).put(conversationId, localGroupMemberTagInfo);
            }
        }
        return localGroupMemberTagInfo;
    }

    public static Object LIZIZ(GroupMemberTagRequestParams groupMemberTagRequestParams, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C1749500vWD c1749500vWD = new C1749500vWD();
        groupMemberTagRequestParams.LJIIIZ = new InterfaceC375780EhZ() { // from class: X.0EhY
            @Override // X.InterfaceC375780EhZ
            public final void LIZ(C375840Ehf result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Continuation<C375840Ehf> continuation2 = safeContinuation;
                Result.m1866constructorimpl(result);
                continuation2.resumeWith(result);
            }
        };
        c1749500vWD.LIZIZ = groupMemberTagRequestParams;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new GetGroupMemberTagEngine$start$1(new C1749540vWH(c1749500vWD), null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static TagItem LIZJ(String conversationId, String str) {
        Map<String, TagItem> tagItemMap;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (str == null && (str = ConversationExtKt.LJJIJIL(conversationLJII, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT)).getChoose()) == null) {
            str = "";
        }
        LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL = LIZLLL(conversationId);
        if (localGroupMemberTagInfoLIZLLL != null && (tagItemMap = localGroupMemberTagInfoLIZLLL.getTagItemMap()) != null) {
            return tagItemMap.get(str);
        }
        return null;
    }

    public static void LJFF(String conversationId, String source) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProfileMemberTagNetGet, conversationId:");
        sb.append(conversationId);
        sb.append(", source:");
        sb.append(source);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1749290vVs c1749290vVs = new C1749290vVs();
        c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.NET);
        c1749290vVs.LIZ(conversationId);
        long jLIZLLL = C568800MCl.LIZLLL();
        String strLIZJ = C568800MCl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getSecUid(...)");
        List<C1749330vVw> list = CollectionsKt__CollectionsJVMKt.listOf(new C1749330vVw(jLIZLLL, strLIZJ));
        Intrinsics.checkNotNullParameter(list, "list");
        c1749290vVs.LIZ.LJFF = list;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onProfileMemberTagAuthChange_");
        sb2.append(source);
        String s = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(s, "s");
        GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
        groupMemberTagRequestParams.LJI = s;
        groupMemberTagRequestParams.LJII = true;
        c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
        GroupMemberTagRequestParams groupMemberTagRequestParams2 = c1749290vVs.LIZ;
        groupMemberTagRequestParams2.LJIIJJI = true;
        LIZ(groupMemberTagRequestParams2);
    }
}
