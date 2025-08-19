package com.ss.android.ugc.aweme.privacy.publish;

import X.C1758270vkM;
import X.C1FT7;
import X.C1FT8;
import X.C1FT9;
import X.C1FTC;
import X.C502010Jfg;
import X.C745360T5n;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes47.dex */
public final class AwemePermissionManager {
    public static final CopyOnWriteArrayList<String> LIZ;
    public static final MutableSharedFlow<Pair<String, QuickStoryModel>> LIZIZ;
    public static final MutableSharedFlow<Pair<String, PermissionModel>> LIZJ;
    public static final Lazy LIZLLL;

    static {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("permission_manager_init", new IExternalService.ServiceLoadCallback() { // from class: X.1FTE
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IExternalService.Companion.ensureReady().draftService().getDataWatcher().registerListener(new IDraftDataWatcher.DraftDataCallback() { // from class: X.1FTB
                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
                    public final void onDraftDelete(List<? extends AwemeDraft> draft, boolean z) {
                        Intrinsics.checkNotNullParameter(draft, "draft");
                    }

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
                    public final void onDraftUpdate(AwemeDraft draft) {
                        Intrinsics.checkNotNullParameter(draft, "draft");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
                    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x0199  */
                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onDraftSave(com.ss.android.ugc.aweme.draft.model.AwemeDraft r23) {
                        /*
                            Method dump skipped, instructions count: 412
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1FTB.onDraftSave(com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
                    }
                });
            }
        });
        LIZ = new CopyOnWriteArrayList<>();
        LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        LIZJ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS305S0000000_9.get$arr$(358));
    }

    public static boolean LJ(Integer num) {
        if (num == null || !ArraysKt___ArraysKt.contains(new Integer[]{0, 1, 2, 3, 4, 5, 161, 162, 146, 163, 164}, num)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(MutableSharedFlow mutableSharedFlow, Pair pair) {
        if (mutableSharedFlow.tryEmit(pair)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZLLL.getValue(), null, null, new AwemePermissionManager$doEmit$1(mutableSharedFlow, pair, null), 3, null);
    }

    public static C1FT9 LIZJ(C745360T5n consumerInfo, PermissionModel model) {
        C1FT9 c1ft9LIZ;
        AwemePermissionDependScene awemePermissionDependScene;
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        if (((Boolean) PrivacyFetchPermissionInternal.LIZ.getValue()).booleanValue() && PrivacyFetchPermissionInternal.LIZIZ && ((awemePermissionDependScene = consumerInfo.LIZIZ) == AwemePermissionDependScene.APPEND_NORMAL_CREATE_AWEME_PARAM || awemePermissionDependScene == AwemePermissionDependScene.APPEND_STORY_CREATE_AWEME_PARAM)) {
            C1FT7 c1ft7 = C1FT8.LIZ;
            C1FT8.LIZIZ(consumerInfo.LIZ, C1FTC.LIZ(model), false);
            String creationId = consumerInfo.LIZ;
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            c1ft9LIZ = C1FT8.LIZ.LIZIZ(creationId);
            if (c1ft9LIZ == null) {
                c1ft9LIZ = C1FTC.LIZ(model);
            }
        } else {
            c1ft9LIZ = C1FTC.LIZ(model);
        }
        AwemePermissionDependScene awemePermissionDependScene2 = consumerInfo.LIZIZ;
        if (awemePermissionDependScene2 == AwemePermissionDependScene.APPEND_NORMAL_CREATE_AWEME_PARAM || awemePermissionDependScene2 == AwemePermissionDependScene.APPEND_STORY_CREATE_AWEME_PARAM) {
            C1FT7 c1ft72 = C1FT8.LIZ;
            C1FT8.LIZJ(consumerInfo.LIZ, c1ft9LIZ, false);
        }
        return c1ft9LIZ;
    }

    public static C1FT9 LIZLLL(C745360T5n consumerInfo, QuickStoryModel model) {
        C1FT9 c1ft9LIZIZ;
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        if (((Boolean) PrivacyFetchPermissionInternal.LIZ.getValue()).booleanValue() && PrivacyFetchPermissionInternal.LIZIZ && consumerInfo.LIZIZ == AwemePermissionDependScene.APPEND_STORY_CREATE_AWEME_PARAM) {
            C1FT7 c1ft7 = C1FT8.LIZ;
            C1FT8.LIZIZ(consumerInfo.LIZ, C1FTC.LIZIZ(model), true);
            String creationId = consumerInfo.LIZ;
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            c1ft9LIZIZ = C1FT8.LIZ.LIZIZ(creationId);
            if (c1ft9LIZIZ == null) {
                c1ft9LIZIZ = C1FTC.LIZIZ(model);
            }
        } else {
            c1ft9LIZIZ = C1FTC.LIZIZ(model);
        }
        if (consumerInfo.LIZIZ == AwemePermissionDependScene.APPEND_STORY_CREATE_AWEME_PARAM) {
            C1FT7 c1ft72 = C1FT8.LIZ;
            C1FT8.LIZJ(consumerInfo.LIZ, c1ft9LIZIZ, true);
        }
        return c1ft9LIZIZ;
    }

    public static void LIZ(C502010Jfg c502010Jfg, Integer num, Integer num2) {
        Object obj;
        C1FT7 c1ft7 = C1FT8.LIZ;
        String creationId = c502010Jfg.LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C1FT7 c1ft72 = C1FT8.LIZ;
        c1ft72.getClass();
        C1758270vkM c1758270vkM = c1ft72.LJI.get(creationId);
        if (c1758270vkM != null && c1758270vkM.LIZ) {
            String routesRecord = C1FT8.LJFF(c502010Jfg.LIZIZ);
            Intrinsics.checkNotNullParameter(routesRecord, "routesRecord");
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("id", c502010Jfg.LIZIZ);
            pairArr[1] = TuplesKt.to("permission_tag", c502010Jfg.LIZIZ());
            pairArr[2] = TuplesKt.to("story_tag", c502010Jfg.LIZ());
            pairArr[3] = TuplesKt.to("origin_type", String.valueOf(num));
            pairArr[4] = TuplesKt.to("illegal_type", String.valueOf(num2));
            boolean zLIZJ = c502010Jfg.LIZJ();
            String str = ProfileManager.VERSION;
            if (!zLIZJ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[5] = TuplesKt.to("is_story", obj);
            pairArr[6] = TuplesKt.to("router_records", routesRecord);
            if (!PublishPrivacyParamsOpt.LIZ("")) {
                str = "0";
            }
            pairArr[7] = TuplesKt.to("hit_exp", str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            AwemePermissionMonitor.LIZ(c502010Jfg.LIZIZ, mapMutableMapOf);
            AwemePermissionMonitor.LIZIZ(new ALambdaS1032S0100000_50(mapMutableMapOf, (Map<String, String>) 9));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("非法赋值privacy_illegal_assignment_track");
            sb.append(c502010Jfg.LIZIZ());
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C502010Jfg r8, X.C1FT9 r9, com.ss.ugc.aweme.creative.PermissionModel r10) {
        /*
            java.lang.String r0 = "trackInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "diffPermissionCheckData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r7 = r10.getPrivateType()
            java.lang.Integer r0 = r9.LIZ
            r6 = 1
            r2 = 0
            if (r0 != 0) goto L4f
            r5 = 1
        L1a:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r9.LIZJ
            if (r0 == 0) goto L21
            r10.setExcludeUserList(r0)
        L21:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r9.LIZLLL
            if (r0 == 0) goto L28
            r10.setPartSeeUserList(r0)
        L28:
            java.util.List<java.lang.String> r0 = r9.LJFF
            if (r0 == 0) goto L2f
            r10.setDontShareUidList(r0)
        L2f:
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Pair<java.lang.String, com.ss.ugc.aweme.creative.PermissionModel>> r1 = com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LIZJ
            java.lang.String r0 = r8.LIZIZ
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r10)
            LIZIZ(r1, r0)
            X.1FT7 r0 = X.C1FT8.LIZ
            X.1FT9 r1 = X.C1FTC.LIZ(r10)
            r0 = r5 ^ 1
            X.C1FT8.LJIIIIZZ(r8, r1, r2, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r0 = r9.LIZ
            LIZ(r8, r1, r0)
            return
        L4f:
            r5 = 0
            X.1FT7 r0 = X.C1FT8.LIZ
            X.1FT9 r0 = X.C1FTC.LIZ(r10)
            X.01Wi r4 = X.C1FT8.LIZ(r8, r0, r9, r2)
            java.lang.Integer r3 = r4.LIZIZ()
            if (r3 == 0) goto L9f
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L7e
            java.lang.Integer r0 = r4.LIZ()
            if (r0 != 0) goto L79
            java.lang.Integer r0 = r9.LIZ
            if (r0 != 0) goto L79
            int r0 = r10.getPrivateType()
        L75:
            r10.setPrivateType(r0)
            goto L1a
        L79:
            int r0 = r0.intValue()
            goto L75
        L7e:
            int r0 = r3.intValue()
            if (r0 == r6) goto L1a
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L9f
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r1 = com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LIZ
            java.lang.String r0 = r8.LIZIZ
            r1.add(r0)
            java.lang.Integer r0 = r9.LIZ
            if (r0 == 0) goto L1a
            int r0 = r0.intValue()
            r10.setPrivateType(r0)
            goto L1a
        L9f:
            java.lang.Integer r0 = r9.LIZ
            if (r0 == 0) goto L1a
            int r0 = r0.intValue()
            r10.setPrivateType(r0)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LJFF(X.0Jfg, X.1FT9, com.ss.ugc.aweme.creative.PermissionModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C502010Jfg r7, X.C1FT9 r8, com.ss.ugc.aweme.creative.QuickStoryModel r9) {
        /*
            java.lang.String r0 = "trackInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "diffPermissionCheckData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Integer r3 = r9.getStoryPermission()
            java.lang.Integer r0 = r8.LIZIZ
            r2 = 1
            if (r0 != 0) goto L3c
            r6 = 1
        L19:
            java.util.List<java.lang.String> r0 = r8.LJ
            if (r0 == 0) goto L20
            r9.setDontShareUidList(r0)
        L20:
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Pair<java.lang.String, com.ss.ugc.aweme.creative.QuickStoryModel>> r1 = com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LIZIZ
            java.lang.String r0 = r7.LIZIZ
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r9)
            LIZIZ(r1, r0)
            X.1FT7 r0 = X.C1FT8.LIZ
            X.1FT9 r1 = X.C1FTC.LIZIZ(r9)
            r0 = r6 ^ 1
            X.C1FT8.LJIIIIZZ(r7, r1, r2, r0)
            java.lang.Integer r0 = r8.LIZIZ
            LIZ(r7, r3, r0)
            return
        L3c:
            r6 = 0
            X.1FT7 r0 = X.C1FT8.LIZ
            X.1FT9 r0 = X.C1FTC.LIZIZ(r9)
            X.01Wi r5 = X.C1FT8.LIZ(r7, r0, r8, r2)
            java.lang.Integer r4 = r5.LIZIZ()
            if (r4 == 0) goto L8a
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L66
            java.lang.Integer r0 = r5.LIZ()
            if (r0 != 0) goto L62
            java.lang.Integer r0 = r8.LIZIZ
            if (r0 != 0) goto L62
            java.lang.Integer r0 = r9.getStoryPermission()
        L62:
            r9.setStoryPermission(r0)
            goto L19
        L66:
            int r0 = r4.intValue()
            if (r0 == r2) goto L19
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto L8a
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r1 = com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LIZ
            java.lang.String r0 = r7.LIZIZ
            r1.add(r0)
            java.lang.Integer r0 = r8.LIZIZ
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9.setStoryPermission(r0)
            goto L19
        L8a:
            java.lang.Integer r0 = r8.LIZIZ
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9.setStoryPermission(r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LJI(X.0Jfg, X.1FT9, com.ss.ugc.aweme.creative.QuickStoryModel):void");
    }
}
