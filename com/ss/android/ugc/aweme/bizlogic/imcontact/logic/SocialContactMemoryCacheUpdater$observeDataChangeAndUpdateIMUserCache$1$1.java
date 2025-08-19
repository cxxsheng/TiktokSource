package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C376760Ej9;
import X.C377720Ekh;
import X.C378150ElO;
import X.InterfaceC377530EkO;
import X.InterfaceC378010ElA;
import X.InterfaceC378950Emg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$1", f = "SocialContactMemoryCacheUpdater.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC378950Emg<?> $it;
    public final /* synthetic */ C376760Ej9 $newArchConfig;
    public final /* synthetic */ InterfaceC378010ElA $provider;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$1(C376760Ej9 c376760Ej9, InterfaceC378010ElA interfaceC378010ElA, InterfaceC378950Emg<?> interfaceC378950Emg, Continuation<? super SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$1> continuation) {
        super(2, continuation);
        this.$newArchConfig = c376760Ej9;
        this.$provider = interfaceC378010ElA;
        this.$it = interfaceC378950Emg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$1(this.$newArchConfig, this.$provider, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = SocialContactMemoryCacheUpdater.LIZ;
            Class<? extends InterfaceC377530EkO> cls = this.$newArchConfig.LIZIZ;
            final InterfaceC378010ElA interfaceC378010ElA = this.$provider;
            final InterfaceC378950Emg<?> interfaceC378950Emg = this.$it;
            this.label = 1;
            Object objCollect = C377720Ekh.LIZIZ.LIZIZ(cls).LIZJ(new C378150ElO()).collect(new FlowCollector() { // from class: X.0Elu
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean z;
                    LocalizeUserEntity localizeUserEntity;
                    LocalizeFollowEntity localizeFollowEntity;
                    C378450Els c378450Els = (C378450Els) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTableChange updateCache, newArch:");
                    sb.append(interfaceC378950Emg.LIZLLL());
                    sb.append(' ');
                    StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
                    SocialContactDataServiceImpl socialContactDataServiceImpl = SocialContactDataServiceImpl.LIZ;
                    String enterFrom = c378450Els.LIZJ;
                    socialContactDataServiceImpl.getClass();
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    int i2 = 0;
                    if (!Intrinsics.areEqual(enterFrom, "im_get_net") && !Intrinsics.areEqual(enterFrom, "im_write")) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        sb2.append(", fromIm, skip");
                        Lazy lazy2 = SocialContactMemoryCacheUpdater.LIZ;
                        String string = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SocialContactMemoryCacheUpdater.LIZ(string);
                        return Unit.INSTANCE;
                    }
                    String strLIZLLL = interfaceC378950Emg.LIZLLL();
                    if (c378450Els.LIZIZ == LocalizeDataNetScene.FullSync && ((List) SocialContactMemoryCacheUpdater.LIZ.getValue()).contains(strLIZLLL)) {
                        sb2.append(", from full sync, skip");
                        String string2 = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        SocialContactMemoryCacheUpdater.LIZ(string2);
                        return Unit.INSTANCE;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("  from ");
                    sb3.append(c378450Els.LIZJ);
                    sb3.append(", ");
                    sb2.append(StringBuilderCache.release(sb3));
                    if (!c378450Els.LJ.isEmpty()) {
                        StringBuilder sb4 = new StringBuilder("reset, (");
                        List<String> list = c378450Els.LJ;
                        InterfaceC378010ElA interfaceC378010ElA2 = interfaceC378010ElA;
                        InterfaceC378950Emg<?> interfaceC378950Emg2 = interfaceC378950Emg;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            IMUser iMUserLIZLLL = interfaceC378010ElA2.LIZLLL((String) it.next());
                            if (iMUserLIZLLL != null) {
                                interfaceC378950Emg2.LIZJ().LIZ(iMUserLIZLLL);
                                sb4.append(iMUserLIZLLL.getUid());
                                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            sb4.append(")");
                        }
                        sb2.append((CharSequence) sb4);
                    }
                    if (true ^ c378450Els.LIZLLL.isEmpty()) {
                        StringBuilder sb5 = new StringBuilder("update, (");
                        Collection<InterfaceC377530EkO> collection = c378450Els.LIZLLL;
                        InterfaceC378010ElA interfaceC378010ElA3 = interfaceC378010ElA;
                        InterfaceC378950Emg<?> interfaceC378950Emg3 = interfaceC378950Emg;
                        for (InterfaceC377530EkO interfaceC377530EkO : collection) {
                            IMUser iMUserLIZLLL2 = interfaceC378010ElA3.LIZLLL(interfaceC377530EkO.getPrimaryKey());
                            if (iMUserLIZLLL2 != null) {
                                interfaceC378950Emg3.LIZJ().LIZIZ(interfaceC377530EkO, iMUserLIZLLL2);
                                sb5.append(iMUserLIZLLL2.getUid());
                                String uri = null;
                                if (Intrinsics.areEqual(strLIZLLL, "follow")) {
                                    if (i2 < 10 && (interfaceC377530EkO instanceof LocalizeFollowEntity) && (localizeFollowEntity = (LocalizeFollowEntity) interfaceC377530EkO) != null) {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(" follow:");
                                        sb6.append(localizeFollowEntity.getFollowStatus());
                                        sb5.append(StringBuilderCache.release(sb6));
                                        Boxing.boxInt(i2);
                                        i2++;
                                    }
                                } else if (Intrinsics.areEqual(strLIZLLL, "user") && (interfaceC377530EkO instanceof LocalizeUserEntity) && (localizeUserEntity = (LocalizeUserEntity) interfaceC377530EkO) != null) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(" avatar:");
                                    UrlModel avatarThumb = localizeUserEntity.getAvatarThumb();
                                    if (avatarThumb != null) {
                                        uri = avatarThumb.getUri();
                                    }
                                    sb7.append(uri);
                                    sb5.append(StringBuilderCache.release(sb7));
                                }
                                sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        sb2.append((CharSequence) sb5);
                    } else {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(',');
                        sb8.append(strLIZLLL);
                        sb8.append(" fullSync, skip");
                        sb2.append(StringBuilderCache.release(sb8));
                    }
                    Lazy lazy3 = SocialContactMemoryCacheUpdater.LIZ;
                    String string3 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    SocialContactMemoryCacheUpdater.LIZ(string3);
                    return Unit.INSTANCE;
                }
            }, this);
            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
