package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C376460Eif;
import X.C378150ElO;
import X.C381700Er7;
import X.InterfaceC378010ElA;
import X.InterfaceC378950Emg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$2", f = "SocialContactMemoryCacheUpdater.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC378950Emg<?> $it;
    public final /* synthetic */ InterfaceC378010ElA $provider;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$2(InterfaceC378950Emg<?> interfaceC378950Emg, InterfaceC378010ElA interfaceC378010ElA, Continuation<? super SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$2> continuation) {
        super(2, continuation);
        this.$it = interfaceC378950Emg;
        this.$provider = interfaceC378010ElA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$1$2(this.$it, this.$provider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCollect;
        ApiTable apiTable;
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
            String strLIZLLL = this.$it.LIZLLL();
            final InterfaceC378010ElA interfaceC378010ElA = this.$provider;
            final InterfaceC378950Emg<?> interfaceC378950Emg = this.$it;
            this.label = 1;
            UCTable.Companion.getClass();
            UCTable uCTableLIZIZ = C376460Eif.LIZIZ(strLIZLLL);
            if (uCTableLIZIZ == null || (apiTable = uCTableLIZIZ.getApiTable()) == null || (objCollect = C381700Er7.LIZIZ.LIZ(apiTable, new C378150ElO()).collect(new FlowCollector() { // from class: X.0Ely
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean z;
                    Pair pair;
                    IMUser iMUserLIZLLL;
                    String str;
                    C378450Els c378450Els = (C378450Els) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTableChange updateCache, oldArch:");
                    sb.append(interfaceC378950Emg.LIZLLL());
                    sb.append(' ');
                    StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
                    SocialContactDataServiceImpl socialContactDataServiceImpl = SocialContactDataServiceImpl.LIZ;
                    String enterFrom = c378450Els.LIZJ;
                    socialContactDataServiceImpl.getClass();
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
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
                            IMUser iMUserLIZLLL2 = interfaceC378010ElA2.LIZLLL((String) it.next());
                            if (iMUserLIZLLL2 != null) {
                                interfaceC378950Emg2.LIZJ().LIZ(iMUserLIZLLL2);
                                sb4.append(iMUserLIZLLL2.getUid());
                                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            sb4.append(")");
                        }
                        sb2.append((CharSequence) sb4);
                    }
                    if (!c378450Els.LIZLLL.isEmpty()) {
                        StringBuilder sb5 = new StringBuilder("update, (");
                        Collection collection = c378450Els.LIZLLL;
                        InterfaceC378010ElA interfaceC378010ElA3 = interfaceC378010ElA;
                        InterfaceC378950Emg<?> interfaceC378950Emg3 = interfaceC378950Emg;
                        for (Object obj3 : collection) {
                            Lazy lazy3 = SocialContactMemoryCacheUpdater.LIZ;
                            String str2 = "";
                            if (obj3 instanceof MateIdlModel) {
                                String uid = ((MateIdlModel) obj3).getUid();
                                if (uid == null) {
                                    uid = "";
                                }
                                pair = TuplesKt.to(uid, obj3);
                            } else if (obj3 instanceof C380410Ep2) {
                                C380410Ep2 c380410Ep2 = (C380410Ep2) obj3;
                                String str3 = c380410Ep2.LIZLLL;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                pair = TuplesKt.to(str3, C379860Eo9.LJII(c380410Ep2));
                            } else if (obj3 instanceof PrivacyIdlModel) {
                                pair = TuplesKt.to(((BaseIdlModel) obj3).getPrimaryKey(), new C380480Ep9(true));
                            } else if (obj3 instanceof C380420Ep3) {
                                pair = TuplesKt.to(((C380420Ep3) obj3).LIZLLL, new C380480Ep9(true));
                            } else if (obj3 instanceof C380380Eoz) {
                                pair = TuplesKt.to(((C380380Eoz) obj3).getPrimaryKey(), new C380480Ep9(true));
                            } else if (obj3 instanceof C380440Ep5) {
                                pair = TuplesKt.to(((C380440Ep5) obj3).LIZLLL, new C380480Ep9(true));
                            } else if (obj3 instanceof C380430Ep4) {
                                pair = TuplesKt.to(((C380430Ep4) obj3).LIZLLL, new C380480Ep9(true));
                            } else {
                                pair = null;
                                iMUserLIZLLL = interfaceC378010ElA3.LIZLLL(str2);
                                if (iMUserLIZLLL == null && pair != null) {
                                    interfaceC378950Emg3.LIZJ().LIZIZ(pair.getSecond(), iMUserLIZLLL);
                                    sb5.append((String) pair.getFirst());
                                    sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                            }
                            if (pair != null && (str = (String) pair.getFirst()) != null) {
                                str2 = str;
                            }
                            iMUserLIZLLL = interfaceC378010ElA3.LIZLLL(str2);
                            if (iMUserLIZLLL == null) {
                            }
                        }
                        sb2.append((CharSequence) sb5);
                    }
                    Lazy lazy4 = SocialContactMemoryCacheUpdater.LIZ;
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    SocialContactMemoryCacheUpdater.LIZ(string2);
                    return Unit.INSTANCE;
                }
            }, this)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
