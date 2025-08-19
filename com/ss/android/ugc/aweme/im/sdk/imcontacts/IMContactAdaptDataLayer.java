package com.ss.android.ugc.aweme.im.sdk.imcontacts;

import X.C378810EmS;
import X.C380880Epn;
import X.C380910Epq;
import X.C380920Epr;
import X.C380940Ept;
import X.C381010Eq0;
import X.C381020Eq1;
import X.C381600Eqx;
import X.C568800MCl;
import X.InterfaceC378900Emb;
import X.InterfaceC380930Eps;
import X.InterfaceC380980Epx;
import android.os.SystemClock;
import com.aweme.im.platform.host.business.relation.contacts.IMContactBridgeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.monitor.MobReadIMUserParam;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.contact.model.FollowContactReadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactMigrateUCExperiments;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class IMContactAdaptDataLayer {
    public static final IMContactAdaptDataLayer LIZ = new IMContactAdaptDataLayer();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(229));
    public static Function1<? super C378810EmS, ? extends List<? extends IMUser>> LIZJ = AFLambdaS360S0000000_8.get$arr$(224);
    public static InterfaceC380980Epx LIZLLL;

    public static InterfaceC380930Eps LIZLLL() {
        PlatformAbility.LIZIZ.getRelation().LJJL();
        return IMContactBridgeService.LIZ;
    }

    public static CoroutineScope LJ() {
        return (CoroutineScope) LIZIZ.getValue();
    }

    public static boolean LJIIIZ() {
        LIZLLL();
        if (IMContactMigrateUCExperiments.LIZ()) {
            return true;
        }
        return false;
    }

    public final InterfaceC378900Emb LIZIZ() {
        PlatformAbility.LIZIZ.getRelation().LJJL();
        return C381600Eqx.LIZ;
    }

    public static boolean LJIIIIZZ() {
        if (LJIIJ() && !((C380940Ept) IMContactMigrateUCExperimentsV2.LIZIZ.getValue()).LIZLLL()) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ() {
        if (((C380940Ept) IMContactMigrateUCExperimentsV2.LIZIZ.getValue()).LIZ() && LJIIIZ()) {
            return true;
        }
        return false;
    }

    public static C380880Epn LJFF() {
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            C380880Epn<Integer> c380880EpnLJII = iMContactBridgeService.LJII();
            IMContactAdaptDataLayer iMContactAdaptDataLayer = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTotalUserCount, ");
            sb.append(C380880Epn.LIZ(c380880EpnLJII));
            String strRelease = StringBuilderCache.release(sb);
            iMContactAdaptDataLayer.getClass();
            C381010Eq0.LIZ(strRelease);
            return c380880EpnLJII;
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public static C380880Epn LJII() {
        final String str = "FTSContactDao-tryBuildFtsIndexIfNeedInner";
        LIZLLL();
        final IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            IMContactAdaptDataLayer iMContactAdaptDataLayer = LIZ;
            final int i = CameraPositionSearchWaitTime.DEFAULT;
            Function0<C380880Epn<List<? extends IMUser>>> function0 = new Function0<C380880Epn<List<? extends IMUser>>>() { // from class: com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer$getUserListNeedFtsIndex$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C380880Epn<List<? extends IMUser>> invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getUserListNeedFtsIndex, limit:");
                    sb.append(i);
                    sb.append(", source:");
                    sb.append(str);
                    sb.append(',');
                    StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
                    C380880Epn<List<String>> c380880EpnLIZIZ = iMContactBridgeService.LIZIZ(i, str);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getId:");
                    sb3.append(C380880Epn.LIZ(c380880EpnLIZIZ));
                    sb2.append(StringBuilderCache.release(sb3));
                    if (c380880EpnLIZIZ.LIZIZ()) {
                        List<String> listEmptyList = c380880EpnLIZIZ.LIZ;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        IMContactAdaptDataLayer iMContactAdaptDataLayer2 = IMContactAdaptDataLayer.LIZ;
                        InterfaceC380930Eps interfaceC380930Eps = iMContactBridgeService;
                        C380910Epq c380910EpqLIZ = C380920Epr.LIZ(listEmptyList, null, "getUserListNeedFtsIndex", CollectionsKt__CollectionsKt.emptyList());
                        iMContactAdaptDataLayer2.getClass();
                        C380880Epn c380880EpnLIZJ = interfaceC380930Eps.LIZ(c380910EpqLIZ).LIZJ(AFLambdaS360S0000000_8.get$arr$(222));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getUser:");
                        sb4.append(C380880Epn.LIZ(c380880EpnLIZJ));
                        sb2.append(StringBuilderCache.release(sb4));
                        String string = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        C381010Eq0.LIZ(string);
                        return c380880EpnLIZJ;
                    }
                    sb2.append("getId failed");
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    C381010Eq0.LIZ(string2);
                    Exception runtimeException = c380880EpnLIZIZ.LIZIZ;
                    if (runtimeException == null) {
                        runtimeException = new RuntimeException("failed");
                    }
                    return C381020Eq1.LIZ(runtimeException);
                }
            };
            iMContactAdaptDataLayer.getClass();
            return LJIILL("FTSContactDao-tryBuildFtsIndexIfNeedInner", "condition", function0);
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public static C380880Epn LJIILIIL() {
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            IMContactAdaptDataLayer iMContactAdaptDataLayer = LIZ;
            ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(iMContactBridgeService, 288);
            iMContactAdaptDataLayer.getClass();
            return LJIILL("queryUidAndSecUidsWithBizAccount", "condition_query_id", aLambdaS839S0100000_8);
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public static C380880Epn LJI(List followConditionList) {
        Intrinsics.checkNotNullParameter(followConditionList, "followConditionList");
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            C380880Epn<Integer> c380880EpnLJIIIIZZ = iMContactBridgeService.LJIIIIZZ(followConditionList);
            IMContactAdaptDataLayer iMContactAdaptDataLayer = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUserCount, ");
            sb.append(C380880Epn.LIZ(c380880EpnLJIIIIZZ));
            String strRelease = StringBuilderCache.release(sb);
            iMContactAdaptDataLayer.getClass();
            C381010Eq0.LIZ(strRelease);
            return c380880EpnLJIIIIZZ;
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public static C380880Epn LJIIJJI(FollowContactReadParam readParam) {
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            return LJIILL(readParam.LIZ, "condition", new ALambdaS533S0200000_8(iMContactBridgeService, readParam, 46));
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public static C380880Epn LJIILJJIL(List relationSubTypeList) {
        Intrinsics.checkNotNullParameter(relationSubTypeList, "relationSubTypeList");
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            IMContactAdaptDataLayer iMContactAdaptDataLayer = LIZ;
            ALambdaS533S0200000_8 aLambdaS533S0200000_8 = new ALambdaS533S0200000_8((InterfaceC380930Eps) iMContactBridgeService, (InterfaceC380930Eps) relationSubTypeList, (List<Integer>) 47);
            iMContactAdaptDataLayer.getClass();
            return LJIILL("queryUidAndSecUidsWithSocialRelationSubType", "condition_query_id", aLambdaS533S0200000_8);
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C380880Epn c380880EpnLJIIL = LJIIL(C380920Epr.LIZ(CollectionsKt__CollectionsJVMKt.listOf(uid), null, "afterProfileUserUpdate", CollectionsKt__CollectionsKt.emptyList()));
        AFLambdaS360S0000000_8 block = AFLambdaS360S0000000_8.get$arr$(221);
        Intrinsics.checkNotNullParameter(block, "block");
        if (c380880EpnLJIIL.LIZIZ()) {
            block.invoke(c380880EpnLJIIL.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C380880Epn LJIIL(C380910Epq param) {
        int size;
        Intrinsics.checkNotNullParameter(param, "param");
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C380880Epn<K> c380880EpnLIZJ = iMContactBridgeService.LIZ(param).LIZJ(AFLambdaS360S0000000_8.get$arr$(222));
            int size2 = param.LIZ.size();
            List list = (List) c380880EpnLIZJ.LIZ;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            MobReadIMUserParam mobReadIMUserParam = new MobReadIMUserParam(size2, size, param.LIZIZ, c380880EpnLIZJ.LIZIZ(), "db", "id", SystemClock.elapsedRealtime() - jElapsedRealtime);
            String str = param.LIZJ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            mobReadIMUserParam.LJII = str;
            mobReadIMUserParam.LIZ();
            return c380880EpnLIZJ;
        }
        return C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    public static void LJIIZILJ(List uidList) {
        String strRelease;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        LIZLLL();
        IMContactBridgeService iMContactBridgeService = IMContactBridgeService.LIZ;
        if (LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateUserFtsIndex ");
            ArrayList arrayList = (ArrayList) uidList;
            if (arrayList.size() <= 2) {
                strRelease = CollectionsKt___CollectionsKt.joinToString$default(uidList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(219), 31, null);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("count:");
                sb2.append(arrayList.size());
                sb2.append(", ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(uidList, 5), null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(220), 31, null));
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            C381010Eq0.LIZ(StringBuilderCache.release(sb));
            iMContactBridgeService.LJIILJJIL(uidList);
            return;
        }
        C381020Eq1.LIZ(new RuntimeException("not enable"));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C378740EmL r6, kotlin.coroutines.Continuation<? super X.C380880Epn<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser>>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer$fetchFromNetCore$1
            if (r0 == 0) goto L78
            r4 = r7
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer$fetchFromNetCore$1 r4 = (com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer$fetchFromNetCore$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L78
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L4d
            if (r0 != r2) goto L8e
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            X.0Epn r1 = (X.C380880Epn) r1
            r0.getClass()
            r0 = 222(0xde, float:3.11E-43)
            kotlin.jvm.internal.AFLambdaS360S0000000_8 r0 = kotlin.jvm.internal.AFLambdaS360S0000000_8.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS360S0000000_8 r0 = (kotlin.jvm.internal.AFLambdaS360S0000000_8) r0
            X.0Epn r1 = r1.LIZJ(r0)
            boolean r0 = r1.LIZIZ()
            if (r0 == 0) goto L7e
            V r0 = r1.LIZ
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L45
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L45:
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactWriteAction.LIZ(r0)
            X.0Epn r0 = X.C381020Eq1.LIZIZ(r0)
            return r0
        L4d:
            kotlin.ResultKt.throwOnFailure(r1)
            LIZLLL()
            com.aweme.im.platform.host.business.relation.contacts.IMContactBridgeService r1 = com.aweme.im.platform.host.business.relation.contacts.IMContactBridgeService.LIZ
            boolean r0 = LJIIIZ()
            if (r0 == 0) goto L96
            X.0EmT r0 = r6.LJI
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L6b
            r0 = 223(0xdf, float:3.12E-43)
            kotlin.jvm.internal.AFLambdaS360S0000000_8 r0 = kotlin.jvm.internal.AFLambdaS360S0000000_8.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS360S0000000_8 r0 = (kotlin.jvm.internal.AFLambdaS360S0000000_8) r0
            r6.LJIIIIZZ = r0
        L6b:
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZ
            r4.L$0 = r0
            r4.label = r2
            java.lang.Object r1 = r1.LJFF(r6, r4)
            if (r1 != r3) goto L24
            return r3
        L78:
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer$fetchFromNetCore$1 r4 = new com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer$fetchFromNetCore$1
            r4.<init>(r5, r7)
            goto L12
        L7e:
            java.lang.Exception r1 = r1.LIZIZ
            if (r1 != 0) goto L89
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "failed"
            r1.<init>(r0)
        L89:
            X.0Epn r0 = X.C381020Eq1.LIZ(r1)
            return r0
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L96:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "not enable"
            r1.<init>(r0)
            X.0Epn r0 = X.C381020Eq1.LIZ(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZJ(X.0EmL, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static C380880Epn LJIILL(String str, String str2, Function0 function0) {
        int size;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C380880Epn c380880Epn = (C380880Epn) function0.invoke();
        List list = (List) c380880Epn.LIZ;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        MobReadIMUserParam mobReadIMUserParam = new MobReadIMUserParam(0, size, false, c380880Epn.LIZIZ(), "db", str2, SystemClock.elapsedRealtime() - jElapsedRealtime);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        mobReadIMUserParam.LJII = str;
        mobReadIMUserParam.LIZ();
        return c380880Epn;
    }

    public static void LJIILLIIL(IMUserWriteParam param, String str, List items) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(items, "items");
        LIZLLL();
        if (LJIIIZ()) {
            if (C568800MCl.LJFF()) {
                LIZ.getClass();
                BuildersKt__Builders_commonKt.launch$default(LJ(), null, null, new IMContactAdaptDataLayer$updateData$1$1(param, str, items, null), 3, null);
            } else {
                IMContactWriteAction.LIZIZ(param, str, items);
            }
        }
    }
}
