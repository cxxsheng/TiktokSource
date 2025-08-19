package com.ss.android.ugc.aweme.privacy.publish;

import X.AnonymousClass0224;
import X.C0TKH;
import X.C1758270vkM;
import X.C19903412nN;
import X.C1FT7;
import X.C1FT8;
import X.C1FT9;
import X.C1FTA;
import X.C1FTC;
import X.C1FTD;
import X.C2032407qx;
import X.C2255511D9u;
import X.C346401Fz;
import X.C388901Wi;
import X.C502010Jfg;
import X.C535410KsS;
import X.C745360T5n;
import X.C748930TJg;
import X.C748950TJi;
import X.InterfaceC748960TJj;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.UserStatusInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PrivacyPermissionPublishCompleteServiceImpl implements InterfaceC748960TJj {
    public static final PrivacyPermissionPublishCompleteServiceImpl LIZ = new PrivacyPermissionPublishCompleteServiceImpl();

    @Override // X.InterfaceC748960TJj
    public final boolean LJJIFFI(C745360T5n consumerInfo, int i, int i2) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return i != i2;
    }

    @Override // X.InterfaceC748960TJj
    public final int LJIIL() {
        return PublishPermissionTypeDowngrade.LIZ();
    }

    @Override // X.InterfaceC748960TJj
    public final PublishCallback getPublishCallback() {
        return new PublishCallback() { // from class: com.ss.android.ugc.aweme.privacy.publish.PrivacyPermissionPublishCompleteServiceImpl.getPublishCallback.1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "privacy_permission_check";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(final EndResult result, PublishModel model) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onFinish(this, result, model);
                CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
                C1FT7 c1ft7 = C1FT8.LIZ;
                final C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.PUBLISH_FINISH, model.getCreationId(), null);
                String creationId = c1ftd.LIZIZ;
                SimpleDateFormat simpleDateFormat = C1FT8.LIZIZ;
                String str = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                C1FT7 c1ft72 = C1FT8.LIZ;
                String strLJ = c1ft72.LJ(creationId);
                final String str2 = "";
                if (strLJ == null) {
                    strLJ = "";
                }
                AwemePermissionMonitor.LIZJ("privacy_publish_finish", MapsKt__MapsKt.mapOf(TuplesKt.to("id", c1ftd.LIZIZ), TuplesKt.to("time", str), TuplesKt.to("routes", strLJ), TuplesKt.to("result", result.toString())));
                final String str3 = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                final String strLJ2 = c1ft72.LJ(creationId);
                if (strLJ2 == null) {
                    strLJ2 = "";
                }
                String strLIZLLL = c1ft72.LIZLLL(creationId);
                if (strLIZLLL != null) {
                    str2 = strLIZLLL;
                }
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                final CopyOnWriteArrayList<C1FTA> copyOnWriteArrayList2 = c1ft72.LIZJ.get(creationId);
                AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor$logFinish$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String strJoinToString$default;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("creationId: ");
                        sb.append(c1ftd.LIZIZ);
                        sb.append(", time: ");
                        sb.append(str3);
                        sb.append(", allRoutes: ");
                        sb.append(strLJ2);
                        sb.append(", result: ");
                        sb.append(result);
                        sb.append(", \n routesForCheck: ");
                        sb.append(str2);
                        sb.append(",\n recentRecords: ");
                        List<C1FTA> list = copyOnWriteArrayList2;
                        if (list != null) {
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS410S0000000_50.get$arr$(81), 31, null);
                        } else {
                            strJoinToString$default = null;
                        }
                        sb.append(strJoinToString$default);
                        ALog.i("privacy_publish_finish", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                });
                c1ft72.LIZ(creationId);
                c1ft72.LJI.remove(creationId);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        };
    }

    @Override // X.InterfaceC748960TJj
    public final String LJIL() {
        if (ABManager.getInstance().getBooleanValue(true, "should_log_permission_change_fallback", 31744, false)) {
            String stackTraceString = Log.getStackTraceString(new Exception());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permissionStackTrack: ");
            sb.append(stackTraceString);
            return StringBuilderCache.release(sb);
        }
        return "permissionStackTrack is null";
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIJJ(Integer num) {
        return PublishStoryPermissionTypeValidList.LIZ(num);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LIZJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (((Boolean) PrivacyMockPermissionSetFailed.LIZ.getValue()).booleanValue()) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
            if (AwemePermissionManager.LIZ.contains(creationId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    @Override // X.InterfaceC748960TJj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r6 = "creationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
            X.0Jfg r5 = new X.0Jfg
            com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag r1 = com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag.DRAFT_INIT
            r0 = 0
            r5.<init>(r1, r8, r0)
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r0 = com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager.LIZ
            X.1FT7 r0 = X.C1FT8.LIZ
            java.lang.String r4 = r5.LIZIZ
            X.C1FT8.LJIIJ(r5)
            X.1FT7 r3 = X.C1FT8.LIZ
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = r3.LJ(r4)
            if (r0 == 0) goto L35
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L37
        L35:
            java.lang.String r0 = ""
        L37:
            r2.append(r0)
            java.lang.String r0 = r5.LIZIZ()
            r2.append(r0)
            java.lang.String r1 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r6)
            java.lang.String r0 = "newRouteWithPermission"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r3.LJ
            r0.put(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.publish.PrivacyPermissionPublishCompleteServiceImpl.LJIILIIL(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final int LJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        Integer num = AwemePermissionManager.LIZJ(consumerInfo, model).LIZ;
        if (num != null) {
            return num.intValue();
        }
        return model.getPrivateType();
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIIIIZZ(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        List<User> list = AwemePermissionManager.LIZJ(consumerInfo, model).LIZLLL;
        if (list == null) {
            return model.getPartSeeUserList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List LJIIIZ(C745360T5n consumerInfo, EditPermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        List<String> list = AwemePermissionManager.LIZJ(consumerInfo, model).LJFF;
        if (list == null) {
            return model.getDontShareUidList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final Integer LJIIZILJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        return AwemePermissionManager.LIZLLL(consumerInfo, model).LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<User> LJIJI(C745360T5n consumerInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        List<User> list = AwemePermissionManager.LIZJ(consumerInfo, model).LIZJ;
        if (list == null) {
            return model.getExcludeUserList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final List<String> LJJIIJ(C745360T5n consumerInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        List<String> list = AwemePermissionManager.LIZLLL(consumerInfo, model).LJ;
        if (list == null) {
            return model.getDontShareUidList();
        }
        return list;
    }

    @Override // X.InterfaceC748960TJj
    public final void LIZIZ(String creationId, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C1FT7 c1ft7 = C1FT8.LIZ;
        C1FT7 c1ft72 = C1FT8.LIZ;
        c1ft72.getClass();
        C1758270vkM c1758270vkM = c1ft72.LJI.get(creationId);
        if (c1758270vkM != null && z) {
            c1ft72.LJI.put(creationId, new C1758270vkM(z, c1758270vkM.LIZJ));
        } else {
            c1ft72.LJI.put(creationId, new C1758270vkM(z, System.currentTimeMillis()));
        }
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJII(C745360T5n consumerInfo, EditPermissionModel editPermissionModel) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        if (editPermissionModel == null) {
            return false;
        }
        C1FT9 c1ft9 = new C1FT9(Integer.valueOf(editPermissionModel.getPrivateType()), null, null, null, null, null, 62);
        List<Integer> list = C0TKH.LIZIZ.get(consumerInfo.LIZIZ.name());
        if (list == null) {
            return false;
        }
        return list.contains(c1ft9.LIZ);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJJ(C1FTD trackInfo, PermissionModel model) {
        int i;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getDontShare()) {
            i = 3;
        } else if (model.getPartSee() == 2) {
            i = 5;
        } else if (model.getPartSee() != 1) {
            return;
        } else {
            i = 4;
        }
        LIZ.LJJI(i, trackInfo, model);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJJII(C1FTD trackInfo, PermissionModel model) {
        boolean z;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        C748950TJi c748950TJi = C748950TJi.LIZIZ;
        int iLJI = c748950TJi.LJI(new C745360T5n(AwemePermissionDependScene.PERMISSION_FLAT_BACK, trackInfo.LIZIZ), model);
        if (iLJI == 3) {
            z = true;
        } else {
            z = false;
        }
        model.setDontShare(z);
        if (iLJI != 4) {
            if (iLJI == 5) {
                c748950TJi.LJJI(1, trackInfo, model);
                model.setPartSee(2);
                return;
            }
            return;
        }
        c748950TJi.LJJI(1, trackInfo, model);
        model.setPartSee(1);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIJZLJL(C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        model.setStoryPermission(null);
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        AwemePermissionMonitor.LIZJ("privacy_reset_story", MapsKt__MapsKt.mapOf(TuplesKt.to("id", trackInfo.LIZIZ), TuplesKt.to(Scene.SCENE_SERVICE, trackInfo.LIZIZ()), TuplesKt.to("time", str)));
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIILL(C745360T5n consumerInfo, List<User> list, List<User> list2) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return C2032407qx.LIZ(list2, list);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LIZ(C1FTD trackInfo, EditPermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJFF(new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ), new C1FT9(null, null, null, null, null, diffExcludeUserList, 31), model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIJ(C1FTD trackInfo, PermissionModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJFF(new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ), new C1FT9(null, null, diffExcludeUserList, null, null, null, 59), model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJI(int i, C1FTD trackInfo, PermissionModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJFF(new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ), new C1FT9(Integer.valueOf(i), null, null, null, null, null, 62), model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIII(C1FTD trackInfo, QuickStoryModel model, List diffExcludeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJI(new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ), new C1FT9(null, null, null, null, diffExcludeUserList, null, 47), model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJJIIZ(C1FTD trackInfo, EditPermissionModel model, List diffPartSeeUserList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJFF(new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ), new C1FT9(null, null, null, diffPartSeeUserList, null, null, 55), model);
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJ(int i, C1FTD trackInfo, QuickStoryModel model) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(model, "model");
        final C502010Jfg c502010Jfg = new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ);
        Integer storyPermission = model.getStoryPermission();
        Integer numValueOf = Integer.valueOf(i);
        if (ABManager.getInstance().getBooleanValue(true, "should_report_story_permission_assignment_track", 31744, true)) {
            final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id", c502010Jfg.LIZIZ), TuplesKt.to("permission_tag", c502010Jfg.LIZIZ()), TuplesKt.to("story_tag", c502010Jfg.LIZ()), TuplesKt.to("origin_permission", String.valueOf(storyPermission)), TuplesKt.to("target_permission", String.valueOf(numValueOf)));
            if (numValueOf != null && numValueOf.intValue() == 0) {
                AwemePermissionMonitor.LIZIZ(new Function3<String, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor$reportStoryPermissionAssignmentTrack$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
                        String compressorStack1 = str;
                        String compressorStack2 = str2;
                        String originStack = str3;
                        Intrinsics.checkNotNullParameter(compressorStack1, "compressorStack1");
                        Intrinsics.checkNotNullParameter(compressorStack2, "compressorStack2");
                        Intrinsics.checkNotNullParameter(originStack, "originStack");
                        Map<String, String> map = mapMutableMapOf;
                        C502010Jfg c502010Jfg2 = c502010Jfg;
                        map.put("stack_trace_1", compressorStack1);
                        map.put("stack_trace_2", compressorStack2);
                        AwemePermissionMonitor.LIZ(c502010Jfg2.LIZIZ, map);
                        AwemePermissionMonitor.LIZJ("story_permission_assignment_track", map);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                AwemePermissionMonitor.LIZJ("story_permission_assignment_track", mapMutableMapOf);
            }
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJI(c502010Jfg, new C1FT9(null, Integer.valueOf(i), null, null, null, null, 61), model);
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIIJJI(EditPermissionModel editPermissionModel, PermissionModel permissionModel, C1FTD trackInfo) {
        C1FT9 c1ft9;
        boolean z;
        int privateType;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        C502010Jfg c502010Jfg = new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ);
        if (editPermissionModel != null) {
            c1ft9 = C1FTC.LIZ(editPermissionModel);
        } else {
            c1ft9 = null;
        }
        if (permissionModel == null) {
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            AwemePermissionMonitor.LJ(c502010Jfg, str, false);
            return true;
        }
        C1FT7 c1ft7 = C1FT8.LIZ;
        if (c1ft9 == null) {
            c1ft9 = new C1FT9(null, null, null, null, null, null, 63);
        }
        C388901Wi c388901WiLIZ = C1FT8.LIZ(c502010Jfg, c1ft9, C1FTC.LIZ(permissionModel), false);
        Integer numLIZIZ = c388901WiLIZ.LIZIZ();
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 2) {
                Integer numLIZ = c388901WiLIZ.LIZ();
                if (numLIZ != null) {
                    privateType = numLIZ.intValue();
                } else {
                    privateType = permissionModel.getPrivateType();
                }
                permissionModel.setPrivateType(privateType);
            } else if (numLIZIZ.intValue() == 1) {
                z = false;
            } else if (numLIZIZ.intValue() == 3) {
                AwemePermissionManager.LIZ.add(c502010Jfg.LIZIZ);
            }
            z = true;
        } else {
            z = true;
        }
        AwemePermissionManager.LIZIZ(AwemePermissionManager.LIZJ, TuplesKt.to(c502010Jfg.LIZIZ, permissionModel));
        C1FT8.LJIIIIZZ(c502010Jfg, C1FTC.LIZ(permissionModel), false, true);
        return z;
    }

    @Override // X.InterfaceC748960TJj
    public final boolean LJIJJLI(QuickStoryModel quickStoryModel, QuickStoryModel quickStoryModel2, C1FTD trackInfo) {
        C1FT9 c1ft9;
        boolean z;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        C502010Jfg c502010Jfg = new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ);
        Integer storyPermission = null;
        if (quickStoryModel != null) {
            c1ft9 = C1FTC.LIZIZ(quickStoryModel);
        } else {
            c1ft9 = null;
        }
        if (quickStoryModel2 != null) {
            storyPermission = quickStoryModel2.getStoryPermission();
        }
        if (storyPermission == null) {
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            AwemePermissionMonitor.LJ(c502010Jfg, str, true);
            return true;
        }
        C1FT7 c1ft7 = C1FT8.LIZ;
        if (c1ft9 == null) {
            c1ft9 = new C1FT9(null, null, null, null, null, null, 63);
        }
        C388901Wi c388901WiLIZ = C1FT8.LIZ(c502010Jfg, c1ft9, C1FTC.LIZIZ(quickStoryModel2), true);
        Integer numLIZIZ = c388901WiLIZ.LIZIZ();
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 2) {
                Integer numLIZ = c388901WiLIZ.LIZ();
                if (numLIZ == null) {
                    numLIZ = quickStoryModel2.getStoryPermission();
                }
                quickStoryModel2.setStoryPermission(numLIZ);
            } else if (numLIZIZ.intValue() == 1) {
                z = false;
            } else if (numLIZIZ.intValue() == 3) {
                AwemePermissionManager.LIZ.add(c502010Jfg.LIZIZ);
            }
            z = true;
        } else {
            z = true;
        }
        AwemePermissionManager.LIZIZ(AwemePermissionManager.LIZIZ, TuplesKt.to(c502010Jfg.LIZIZ, quickStoryModel2));
        C1FT8.LJIIIIZZ(c502010Jfg, C1FTC.LIZIZ(quickStoryModel2), true, true);
        return z;
    }

    @Override // X.InterfaceC748960TJj
    public final void LIZLLL(C1FTD trackInfo, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        C1FT7 c1ft7 = C1FT8.LIZ;
        AwemePermissionMonitor.LJFF(trackInfo, num, num2, C1FT8.LJFF(trackInfo.LIZIZ), str);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJFF(C1FTD trackInfo, Integer num, Integer num2, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        C502010Jfg c502010Jfg = new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ);
        C1FT7 c1ft7 = C1FT8.LIZ;
        String routesRecord = C1FT8.LJFF(trackInfo.LIZIZ);
        Intrinsics.checkNotNullParameter(routesRecord, "routesRecord");
        if (str == null) {
            str = "";
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("id", c502010Jfg.LIZIZ);
        pairArr[1] = TuplesKt.to("permission_tag", c502010Jfg.LIZIZ());
        pairArr[2] = TuplesKt.to("story_tag", c502010Jfg.LIZ());
        pairArr[3] = TuplesKt.to("story_permission", String.valueOf(num));
        pairArr[4] = TuplesKt.to("permission_type", String.valueOf(num2));
        pairArr[5] = TuplesKt.to("router_records", routesRecord);
        if (PublishPrivacyParamsOpt.LIZ("")) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[6] = TuplesKt.to("hit_exp", str2);
        pairArr[7] = TuplesKt.to("shoot_way", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AwemePermissionMonitor.LIZ(c502010Jfg.LIZIZ, mapMutableMapOf);
        AwemePermissionMonitor.LIZIZ(new ALambdaS1032S0100000_50(mapMutableMapOf, (Map<String, String>) 10));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("权限diffstory_permission_diff_track");
        sb.append(c502010Jfg.LIZIZ());
        sb.append(c502010Jfg.LIZ());
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJIIJ(QuickStoryModel quickStoryModel, EditPermissionModel editPermissionModel, String str, String creationId) {
        int iLJIIL;
        Intrinsics.checkNotNullParameter(quickStoryModel, "quickStoryModel");
        Intrinsics.checkNotNullParameter(editPermissionModel, "editPermissionModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.STORY_CONVERT_FROM_DRAFT_DOWNGRADE, creationId, C535410KsS.LIZIZ());
        if (PublishPrivacyParamsOpt.LIZ(str) && quickStoryModel.getStoryPermission() != null) {
            int privateType = editPermissionModel.getPrivateType();
            Integer storyPermission = quickStoryModel.getStoryPermission();
            if (storyPermission == null || privateType != storyPermission.intValue()) {
                Integer storyPermission2 = quickStoryModel.getStoryPermission();
                if (storyPermission2 != null) {
                    iLJIIL = storyPermission2.intValue();
                } else {
                    iLJIIL = C748950TJi.LIZIZ.LJIIL();
                }
                C748930TJg.LJIIJ(iLJIIL, c1ftd, editPermissionModel);
            }
            if (!C346401Fz.LIZ(editPermissionModel.getDontShareUidList(), quickStoryModel.getDontShareUidList())) {
                editPermissionModel.setDontShareUidList(quickStoryModel.getDontShareUidList());
                return;
            }
            return;
        }
        if (PublishPrivacyParamsOpt.LIZ(str) || quickStoryModel.getStoryPermission() != null || !C748950TJi.LIZIZ.LJIJJ(Integer.valueOf(editPermissionModel.getPrivateType()))) {
            return;
        }
        C748930TJg.LJIIJJI(editPermissionModel.getPrivateType(), c1ftd, quickStoryModel);
        if (C346401Fz.LIZ(editPermissionModel.getDontShareUidList(), quickStoryModel.getDontShareUidList())) {
            return;
        }
        quickStoryModel.setDontShareUidList(editPermissionModel.getDontShareUidList());
    }

    @Override // com.ss.android.ugc.aweme.photo.publish.IPrivacyPermissionPublishBaseService
    public final void LJIILJJIL(int i, C1FTD trackInfo, PermissionModel originModel, List diffExcludeUserList, List diffPartSeeUserList, List diffDontShareUidList) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(diffExcludeUserList, "diffExcludeUserList");
        Intrinsics.checkNotNullParameter(diffPartSeeUserList, "diffPartSeeUserList");
        Intrinsics.checkNotNullParameter(diffDontShareUidList, "diffDontShareUidList");
        Intrinsics.checkNotNullParameter(originModel, "originModel");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
        AwemePermissionManager.LJFF(new C502010Jfg(trackInfo.LIZ, trackInfo.LIZIZ, trackInfo.LIZJ), new C1FT9(Integer.valueOf(i), null, diffExcludeUserList, diffPartSeeUserList, null, diffDontShareUidList, 18), originModel);
    }

    @Override // X.InterfaceC748960TJj
    public final void LJIILLIIL(C745360T5n consumerInfo, LinkedHashMap fieldMap, QuickStoryModel quickStoryModel, EditPermissionModel permissionModel, boolean z, String str) {
        Pair pair;
        Integer num;
        List<String> list;
        Map<String, String> map;
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        Intrinsics.checkNotNullParameter(quickStoryModel, "quickStoryModel");
        Intrinsics.checkNotNullParameter(permissionModel, "permissionModel");
        if (!PublishPrivacyParamsOpt.LIZ(str)) {
            if (z) {
                pair = TuplesKt.to(AwemePermissionManager.LIZLLL(consumerInfo, quickStoryModel), Boolean.TRUE);
            } else {
                pair = TuplesKt.to(AwemePermissionManager.LIZJ(consumerInfo, permissionModel), Boolean.FALSE);
            }
        } else {
            if (z) {
                Integer numLJFF = C748930TJg.LJFF(consumerInfo, quickStoryModel);
                int iLJ = C748930TJg.LJ(consumerInfo, permissionModel);
                if (numLJFF != null && numLJFF.intValue() == iLJ) {
                    String[] strArr = PublishStoryPermissionTypeValidList.LIZ;
                    if (!PublishStoryPermissionTypeValidList.LIZ(Integer.valueOf(C748930TJg.LJ(consumerInfo, permissionModel)))) {
                        int iLIZ = PublishPermissionTypeDowngrade.LIZ();
                        C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.PUBLISH_CREATE_AWEME_DOWNGRADE, consumerInfo.LIZ, C535410KsS.LIZ("publish_create_aweme_downgrade"));
                        Integer numValueOf = Integer.valueOf(C748930TJg.LJ(consumerInfo, permissionModel));
                        Integer numValueOf2 = Integer.valueOf(iLIZ);
                        C1FT7 c1ft7 = C1FT8.LIZ;
                        AwemePermissionMonitor.LJFF(c1ftd, numValueOf, numValueOf2, C1FT8.LJFF(consumerInfo.LIZ), str);
                        C748930TJg.LJIIJJI(iLIZ, c1ftd, quickStoryModel);
                        C748930TJg.LJIIJ(iLIZ, c1ftd, permissionModel);
                    }
                } else {
                    C1FT7 c1ft72 = C1FT8.LIZ;
                    String strLJFF = C1FT8.LJFF(consumerInfo.LIZ);
                    C1FTD c1ftd2 = new C1FTD(AwemePermissionModifierTag.PUBLISH_CREATE_AWEME_DOWNGRADE_DIFF, consumerInfo.LIZ, C535410KsS.LIZ("publish_create_aweme_downgrade_when_diff"));
                    C748950TJi.LIZIZ.LJFF(c1ftd2, C748930TJg.LJFF(consumerInfo, quickStoryModel), Integer.valueOf(C748930TJg.LJ(consumerInfo, permissionModel)), str);
                    String[] strArr2 = PublishStoryPermissionTypeValidList.LIZ;
                    if (!PublishStoryPermissionTypeValidList.LIZ(C748930TJg.LJFF(consumerInfo, quickStoryModel))) {
                        int iLIZ2 = PublishPermissionTypeDowngrade.LIZ();
                        AwemePermissionMonitor.LJFF(c1ftd2, C748930TJg.LJFF(consumerInfo, quickStoryModel), Integer.valueOf(iLIZ2), strLJFF, str);
                        C748930TJg.LJIIJJI(iLIZ2, c1ftd2, quickStoryModel);
                    }
                    pair = TuplesKt.to(AwemePermissionManager.LIZLLL(consumerInfo, quickStoryModel), Boolean.TRUE);
                }
            } else {
                String[] strArr3 = PublishPostPermissionTypeValidList.LIZ;
                Integer numValueOf3 = Integer.valueOf(C748930TJg.LJ(consumerInfo, permissionModel));
                if (numValueOf3 == null || !ArraysKt___ArraysKt.contains((String[]) PublishPostPermissionTypeValidList.LIZIZ.getValue(), numValueOf3.toString())) {
                    Lazy lazy = PublishPermissionTypeDowngrade.LIZIZ;
                    int iLIZ3 = ((C19903412nN) lazy.getValue()).LIZ();
                    C1FTD c1ftd3 = new C1FTD(AwemePermissionModifierTag.PUBLISH_CREATE_AWEME_DOWNGRADE, consumerInfo.LIZ, null);
                    Integer numValueOf4 = Integer.valueOf(C748930TJg.LJ(consumerInfo, permissionModel));
                    Integer numValueOf5 = Integer.valueOf(iLIZ3);
                    C1FT7 c1ft73 = C1FT8.LIZ;
                    AwemePermissionMonitor.LJFF(c1ftd3, numValueOf4, numValueOf5, C1FT8.LJFF(consumerInfo.LIZ), str);
                    C748930TJg.LJIIJ(((C19903412nN) lazy.getValue()).LIZ(), c1ftd3, permissionModel);
                }
            }
            pair = TuplesKt.to(AwemePermissionManager.LIZJ(consumerInfo, permissionModel), Boolean.FALSE);
        }
        C1FT9 c1ft9 = (C1FT9) pair.getFirst();
        if (((Boolean) pair.getSecond()).booleanValue()) {
            num = c1ft9.LIZIZ;
        } else {
            num = c1ft9.LIZ;
        }
        List<User> list2 = c1ft9.LIZJ;
        List<User> list3 = c1ft9.LIZLLL;
        if (((Boolean) pair.getSecond()).booleanValue()) {
            list = c1ft9.LJ;
        } else {
            list = c1ft9.LJFF;
        }
        Map<Integer, Map<String, String>> map2 = C0TKH.LIZ.get(consumerInfo.LIZIZ.name());
        if (num != null && map2 != null && (map = map2.get(num)) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                int iHashCode = key.hashCode();
                if (iHashCode != -671864212) {
                    if (iHashCode != 389726821) {
                        if (iHashCode == 1843226215 && key.equals("user_status_info")) {
                            int iIntValue = num.intValue();
                            Gson gsonCreate = new GsonBuilder().create();
                            UserStatusInfo userStatusInfo = new UserStatusInfo(0, null);
                            if (iIntValue != 146) {
                                switch (iIntValue) {
                                    case 161:
                                    case 162:
                                        userStatusInfo.setUserStatus(C2255511D9u.LIZIZ.LIZIZ());
                                        break;
                                    case 163:
                                        userStatusInfo.setUserStatus(iIntValue);
                                        break;
                                    case 164:
                                        userStatusInfo.setUserStatus(iIntValue);
                                        if (list != null && !list.isEmpty()) {
                                            userStatusInfo.setUserList(AnonymousClass0224.LIZ(list, AFLambdaS410S0000000_50.get$arr$(82)));
                                            break;
                                        }
                                        break;
                                }
                            } else {
                                userStatusInfo.setUserStatus(iIntValue);
                                if (list != null && !list.isEmpty()) {
                                    userStatusInfo.setUserList(AnonymousClass0224.LIZ(list, AFLambdaS410S0000000_50.get$arr$(82)));
                                }
                            }
                            String json = GsonProtectorUtils.toJson(gsonCreate, userStatusInfo);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            fieldMap.put(key, json);
                        } else {
                            fieldMap.put(key, value);
                        }
                    } else if (key.equals("part_see_uid_list")) {
                        if (list3 != null && (strLIZ = AnonymousClass0224.LIZ(list3, new ALambdaS60S1000000_9(value, 16))) != null) {
                            fieldMap.put(key, strLIZ);
                        }
                    } else {
                        fieldMap.put(key, value);
                    }
                } else if (key.equals("dont_share_list")) {
                    if (list2 != null && (strLIZ2 = AnonymousClass0224.LIZ(list2, new ALambdaS55S1000000_4(value, 9))) != null) {
                        fieldMap.put(key, strLIZ2);
                    }
                } else {
                    fieldMap.put(key, value);
                }
            }
        }
    }
}
