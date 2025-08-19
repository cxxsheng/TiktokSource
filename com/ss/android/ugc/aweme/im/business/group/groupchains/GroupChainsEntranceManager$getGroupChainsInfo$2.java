package com.ss.android.ugc.aweme.im.business.group.groupchains;

import X.C0FF8;
import X.C1724000ur5;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.group.groupchains.GroupChainsEntranceManager$getGroupChainsInfo$2", f = "GroupChainsEntranceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class GroupChainsEntranceManager$getGroupChainsInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    public final /* synthetic */ C1724000ur5 $data;
    public final /* synthetic */ String $secUid;
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChainsEntranceManager$getGroupChainsInfo$2(String str, String str2, C1724000ur5 c1724000ur5, Continuation<? super GroupChainsEntranceManager$getGroupChainsInfo$2> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.$secUid = str2;
        this.$data = c1724000ur5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupChainsEntranceManager$getGroupChainsInfo$2(this.$uid, this.$secUid, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        List<String> urlList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0FF8 c0ff8 = new C0FF8();
            String str2 = this.$uid;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str2;
            userRequestParam.LIZIZ = this.$secUid;
            c0ff8.LIZ.LJ = "getGroupChainsInfo";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ != null) {
                this.$data.LIZLLL(iMUserLJJ.getNickName());
                C1724000ur5 c1724000ur5 = this.$data;
                UrlModel displayAvatar = iMUserLJJ.getDisplayAvatar();
                if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                c1724000ur5.LIZJ(str);
            }
            return FormatExtensionKtKt.toJSONObject(this.$data);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
