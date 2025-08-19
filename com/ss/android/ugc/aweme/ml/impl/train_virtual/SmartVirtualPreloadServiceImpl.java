package com.ss.android.ugc.aweme.ml.impl.train_virtual;

import X.C03W1;
import X.C131S;
import X.C131T;
import X.C131V;
import X.C132K;
import X.C19939612tD;
import X.C19940212tJ;
import X.C19948512ue;
import X.C19948712ug;
import X.C19948912ui;
import X.C19951012v3;
import X.C199875132g;
import X.C20010613Bd;
import X.C8336037j;
import X.InterfaceC19936012sd;
import X.InterfaceC19961812wn;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartVirtualPreloadServiceImpl extends SmartVirtualPreloadService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static volatile SmartVirtualPreloadServiceImpl q;
    public boolean a;
    public int b;
    public boolean c;
    public boolean d;
    public long e;
    public SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel f;
    public int g;
    public FeatureCombineTypeConfig h;
    public String i;
    public SmartService j;
    public C131T k;
    public String l;
    public long n;
    public String o;

    /* renamed from: m, reason: collision with root package name */
    public String f11322m = "";
    public final C8336037j[] p = {new C8336037j("enter_homepage_ecom", 1, "enter_homepage_ecom"), new C8336037j("enter_homepage_followtab", 2, "enter_homepage_followtab"), new C8336037j("enter_homepage_fresh", 3, "enter_homepage_fresh"), new C8336037j("enter_homepage_hangout", 4, "enter_homepage_hangout"), new C8336037j("enter_homepage_life", 5, "enter_homepage_life"), new C8336037j("enter_homepage_familiar", 6, "enter_homepage_familiar"), new C8336037j("enter_video_shoot_page", 7, "enter_video_shoot_page"), new C8336037j("enter_homepage_message", 8, "enter_homepage_message"), new C8336037j("enter_personal_homepage", 9, "enter_personal_homepage"), new C8336037j("enter_homepage_square", 10, "enter_homepage_square"), new C8336037j("uninstall_page_click", 11, "uninstall_page_click"), new C8336037j("uninstall_page_show", 12, "uninstall_page_show")};

    public static SmartVirtualPreloadServiceImpl LIZIZ() {
        if (q == null) {
            synchronized (SmartVirtualPreloadServiceImpl.class) {
                if (q == null) {
                    q = new SmartVirtualPreloadServiceImpl();
                }
            }
        }
        return q;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService
    public final void notifyProfilePanelInfo(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService
    public final void preloadRealResult(String str, int i) {
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService
    public final boolean enable() {
        SmartService smartService = this.j;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService
    public final SmartOutputData lastResult() {
        SmartService smartService = this.j;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService, com.ss.android.ugc.aweme.ml.api.ISmartVirtualPreloadService
    public final void checkAndInit() {
        FeatureCombineTypeConfig fTypeCombine;
        InputFeaturesConfig predict;
        if (this.a) {
            return;
        }
        this.a = true;
        if (!C132K.LIZ) {
            C132K.LIZIZ = (SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel) ABManager.getInstance().getValueSafely(false, "virtual_preload_service_ml", 31744, SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.class, null);
            C132K.LIZ = true;
        }
        SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel = C132K.LIZIZ;
        if (smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel == null) {
            return;
        }
        this.f = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel;
        String scene = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.getScene();
        if (scene == null) {
            scene = "virtual_preload_ml";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.j = smartServiceLIZIZ;
        smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.setScene(scene);
        String subScene = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.subScene;
        Intrinsics.checkNotNullExpressionValue(subScene, "subScene");
        this.f11322m = subScene;
        this.n = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.runDelay;
        smartServiceLIZIZ.LJFF(smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.toSmartServiceConfig(scene));
        if (enable()) {
            Object value = SmartVirtualPreloadTrainService.Holder.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SmartVirtualPreloadTrainService) value).setup(smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel);
            OneSmartDataTrackConfig track = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.getTrack();
            if (track == null || (predict = track.getPredict()) == null || (fTypeCombine = predict.getFTypeCombine()) == null) {
                InputFeaturesConfig features = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.getFeatures();
                if (features != null) {
                    fTypeCombine = features.getFTypeCombine();
                } else {
                    fTypeCombine = null;
                }
            }
            this.h = fTypeCombine;
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            iMLCommonService.addCommonEventListener("enter_personal_detail", this);
            iMLCommonService.addCommonEventListener("enter_comment_board", this);
            iMLCommonService.addCommonEventListener("play_first_frame", this);
            for (C8336037j c8336037j : this.p) {
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener(c8336037j.LIZJ, this);
            }
            C131T c131tLIZ = C19951012v3.LIZ(scene);
            if (c131tLIZ != null) {
                this.k = c131tLIZ;
                if (smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.getRealTriggerType() == 200) {
                    smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.setRealTriggerType(103);
                }
                c131tLIZ.LJIIIIZZ(smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel, this);
            }
        }
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Aweme awemeLIZ = C199875132g.LIZ(monitorData.LIZIZ);
        if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
            if (C19948712ug.LIZJ(C19939612tD.LJ(aid), "head", 0.0f) > 0.0f) {
                str = "true";
            } else {
                str = "false";
            }
            jSONObject.put("ss_result", str);
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startSmartPreloadJudge(final com.ss.ugc.clientai.core.api.SmartInputData r12, final X.C132I r13) {
        /*
            r11 = this;
            java.lang.String r0 = "inputs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r0 = r11.g
            r10 = 1
            int r0 = r0 + 1
            r11.g = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = X.C199875132g.LIZ(r12)
            if (r9 != 0) goto L1b
            r13.LIZ()
            return
        L1b:
            X.132J r0 = com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService.Companion
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService.debug
            if (r0 == 0) goto L5f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startSmartPreloadJudge enabled:"
            r1.append(r0)
            boolean r0 = r11.enable()
            r1.append(r0)
            java.lang.String r0 = " aid:"
            r1.append(r0)
            java.lang.String r0 = r9.getAid()
            r1.append(r0)
            r0 = 45
            r1.append(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.getAuthor()
            if (r0 == 0) goto Lc3
            java.lang.String r0 = r0.getNickname()
        L4f:
            r1.append(r0)
            java.lang.String r0 = " runCount:"
            r1.append(r0)
            int r0 = r11.g
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L5f:
            com.ss.android.ugc.aweme.ml.impl.train_virtual.SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel r2 = r11.f
            boolean r0 = r11.enable()
            if (r0 == 0) goto L7a
            if (r2 == 0) goto L7a
            com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r1 = r2.getFilters()
            if (r1 == 0) goto L7e
            X.0vnN r0 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
            r0.getClass()
            boolean r0 = X.C1760140vnN.LIZ(r1)
            if (r0 != 0) goto L7e
        L7a:
            r13.LIZ()
            return
        L7e:
            int r1 = r2.skipCount
            if (r1 <= 0) goto L9a
            int r0 = r11.b
            if (r0 >= r1) goto L9a
            int r0 = r0 + 1
            r11.b = r0
            if (r0 != r1) goto L7a
            boolean r0 = r11.d
            if (r0 != 0) goto L7a
            r11.d = r10
            com.ss.ugc.clientai.core.api.SmartService r0 = r11.j
            if (r0 == 0) goto L7a
            r0.LJIIIZ()
            goto L7a
        L9a:
            boolean r0 = r11.c
            if (r0 != 0) goto L7a
            long r3 = r2.runTimeGap
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb4
            long r1 = java.lang.System.currentTimeMillis()
            long r5 = r11.e
            long r7 = r1 - r5
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 < 0) goto L7a
            r11.e = r1
        Lb4:
            r11.c = r10
            com.ss.ugc.clientai.core.api.SmartService r1 = r11.j
            if (r1 == 0) goto Lc2
            X.132E r0 = new X.132E
            r0.<init>()
            r1.runAsync(r12, r0)
        Lc2:
            return
        Lc3:
            r0 = 0
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.train_virtual.SmartVirtualPreloadServiceImpl.startSmartPreloadJudge(com.ss.ugc.clientai.core.api.SmartInputData, X.132I):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v73, types: [T, java.lang.String] */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(final String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        final boolean z;
        final String scene;
        OneSmartDataTrackConfig track;
        String nickname;
        String scene2;
        OneSmartDataTrackConfig track2;
        User author;
        OneSmartDataTrackConfig track3;
        OneSmartDataTrackConfig track4;
        Map<String, Object> map;
        Object obj;
        Intrinsics.checkNotNullParameter(type, "type");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (c19948512ue != null && (map = c19948512ue.LIZ) != null && (obj = ((ConcurrentHashMap) map).get("aweme")) != null) {
            ?? aid = ((Aweme) obj).getAid();
            if (aid == 0) {
                return;
            } else {
                objectRef.element = aid;
            }
        }
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            if (c19948512ue != null) {
                strLJIIIZ = c19948512ue.LJIIIZ("enterType");
            } else {
                strLJIIIZ = null;
            }
            if (!Intrinsics.areEqual(strLJIIIZ, "homepage_hot")) {
                return;
            }
            String str = this.o;
            if (str != null && Intrinsics.areEqual(objectRef.element, str)) {
                return;
            }
            this.o = (String) objectRef.element;
            String str2 = this.l;
            if (str2 != null) {
                Object value = SmartVirtualPreloadTrainService.Holder.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((SmartVirtualPreloadTrainService) value).collectTrainLabel(str2, ObjectExtKt.toInt(Intrinsics.areEqual(this.l, this.i)));
            }
            this.l = (String) objectRef.element;
            SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel = this.f;
            if (smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel != null && (track4 = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel.getTrack()) != null && track4.getRunTriggerType() == 200) {
                z = true;
            } else {
                z = false;
            }
            SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel2 = this.f;
            if (smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel2 != null && (track3 = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel2.getTrack()) != null) {
                scene = track3.getScene();
            } else {
                scene = null;
            }
            C20010613Bd.LIZJ(this.n, new Runnable() { // from class: X.132F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String nickname2;
                    User author2;
                    Aweme awemeLIZ = C19948912ui.LIZ(objectRef.element);
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLIZ, null);
                    if (z) {
                        Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
                        if (awemeLIZ != null && (author2 = awemeLIZ.getAuthor()) != null) {
                            nickname2 = author2.getNickname();
                        } else {
                            nickname2 = null;
                        }
                        mapImportantMap.put("predict_nick_name", nickname2);
                        SmartDataTrackerService.Companion.getClass();
                        C131S.LIZ.onScenePredictCheckOrRun(scene, smartInputDataLJFF);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("action_predict_track, track predict in feed on event ");
                        sb.append(type);
                        sb.append(", predict_inputData = ");
                        sb.append(smartInputDataLJFF);
                        StringBuilderCache.release(sb);
                    }
                    this.startSmartPreloadJudge(smartInputDataLJFF, new C132I() { // from class: X.132L
                        @Override // X.C132I
                        public final void LIZ() {
                        }
                    });
                }
            });
            SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel3 = this.f;
            if (smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel3 != null && (track = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel3.getTrack()) != null && track.getRealTriggerType() == 200) {
                Aweme awemeLIZ = C19948912ui.LIZ((String) objectRef.element);
                SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLIZ, null);
                Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
                if (awemeLIZ != null && (author = awemeLIZ.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                mapImportantMap.put("predict_nick_name", nickname);
                SmartDataTrackerService.Companion.getClass();
                ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel4 = this.f;
                if (smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel4 != null && (track2 = smartVirtualPreloadExperiment$SmartVirtualPreloadMLModel4.getTrack()) != null) {
                    scene2 = track2.getScene();
                } else {
                    scene2 = null;
                }
                iSmartDataTrackerService.onSceneRealCheckAndReport(scene2, smartInputDataLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action_real_track, track real in feed on event ");
                sb.append(type);
                sb.append(", real_inputData = ");
                sb.append(smartInputDataLJFF);
                StringBuilderCache.release(sb);
            }
        }
        if (Intrinsics.areEqual(type, "enter_personal_detail") && StringsKt__StringsKt.contains$default((CharSequence) this.f11322m, (CharSequence) "profile", false, 2, (Object) null)) {
            T t2 = objectRef.element;
            this.i = (String) t2;
            FeatureCombineTypeConfig featureCombineTypeConfig = this.h;
            if (featureCombineTypeConfig == null) {
                return;
            }
            if (!Intrinsics.areEqual(this.l, t2)) {
                SmartInputData smartInputDataLJFF2 = C199875132g.LJFF(C19948912ui.LIZ((String) objectRef.element), null);
                MLDataCenterService.Companion.getClass();
                C19940212tJ.LIZ.updateCombineTrackInfo("virtual_preload_ml", featureCombineTypeConfig, smartInputDataLJFF2, true);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onEvent type:");
            sb2.append(type);
            sb2.append(" awemeId:");
            sb2.append((String) objectRef.element);
            StringBuilderCache.release(sb2);
        }
        if (Intrinsics.areEqual(type, "enter_comment_board") && StringsKt__StringsKt.contains$default((CharSequence) this.f11322m, (CharSequence) UGCMonitor.EVENT_COMMENT, false, 2, (Object) null)) {
            T t3 = objectRef.element;
            this.i = (String) t3;
            FeatureCombineTypeConfig featureCombineTypeConfig2 = this.h;
            if (featureCombineTypeConfig2 == null) {
                return;
            }
            if (!Intrinsics.areEqual(this.l, t3)) {
                SmartInputData smartInputDataLJFF3 = C199875132g.LJFF(C19948912ui.LIZ((String) objectRef.element), null);
                MLDataCenterService.Companion.getClass();
                C19940212tJ.LIZ.updateCombineTrackInfo("comment_preload_ml", featureCombineTypeConfig2, smartInputDataLJFF3, true);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onEvent type:");
            sb3.append(type);
            sb3.append(" awemeId:");
            sb3.append((String) objectRef.element);
            StringBuilderCache.release(sb3);
        }
    }
}
