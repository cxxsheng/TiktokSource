package com.ss.android.ugc.aweme.dsp.guide.collect;

import X.C1919020zvd;
import X.C2196101AqT;
import X.C2196111AqU;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196331Aqq;
import X.C2196421Aqz;
import X.C2196761ArX;
import X.C2196891Ark;
import X.C2197541Asn;
import X.C2197561Asp;
import X.C2197571Asq;
import X.ViewOnClickListenerC1202104gK;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerExportService;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS121S0400000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicDiversionBannerExportService implements IMusicDiversionBannerExportService {
    public static volatile MusicDiversionBannerExportService LIZ;

    public static MusicDiversionBannerExportService LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicDiversionBannerExportService.class) {
                if (LIZ == null) {
                    LIZ = new MusicDiversionBannerExportService();
                }
            }
        }
        return LIZ;
    }

    public static void LIZJ(GuideUseLunaScene guideUseLunaScene, C2196111AqU c2196111AqU, C2196101AqT c2196101AqT, HashMap map, boolean z) {
        String str;
        String str2;
        C2197541Asn c2197541Asn;
        C2197541Asn c2197541Asn2;
        C2196331Aqq c2196331Aqq;
        C2197541Asn c2197541Asn3;
        DiversionDialogTechData diversionDialogTechData;
        if (c2196111AqU != null) {
            Integer numValueOf = null;
            if (c2196101AqT != null && (c2197541Asn3 = c2196101AqT.LJFF) != null && (diversionDialogTechData = c2197541Asn3.LJIJJ) != null) {
                str = diversionDialogTechData.a;
            } else {
                str = null;
            }
            c2196111AqU.LIZLLL = str;
            if (c2196101AqT != null && (c2197541Asn2 = c2196101AqT.LJFF) != null && (c2196331Aqq = c2197541Asn2.LJIILJJIL) != null) {
                str2 = c2196331Aqq.LJ;
            } else {
                str2 = null;
            }
            c2196111AqU.LJ = str2;
            if (c2196101AqT != null && (c2197541Asn = c2196101AqT.LJFF) != null) {
                numValueOf = Integer.valueOf(c2197541Asn.LJIILIIL);
            }
            c2196111AqU.LJFF = numValueOf;
        }
        GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
        c2196111AqU.LIZ(GuideUseLunaUtils.LIZIZ);
        guideUseLunaUtils.LJIIJ(guideUseLunaScene, c2196111AqU, map, z, AFLambdaS356S0000000_4.get$arr$(248));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[PHI: r2
      0x0067: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String), (r2v6 java.lang.String) binds: [B:23:0x0064, B:10:0x0011, B:12:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[PHI: r1 r2
      0x006b: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:26:0x0068, B:15:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:26:0x0068, B:15:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r20, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r21, X.C2196101AqT r22, java.util.HashMap r23, boolean r24) {
        /*
            r6 = 0
            r3 = r22
            if (r3 == 0) goto L63
            X.1Asn r0 = r3.LJFF
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData r0 = r0.LJIJJ
            if (r0 == 0) goto L63
            java.lang.String r2 = r0.a
        Lf:
            X.1Asn r0 = r3.LJFF
            if (r0 == 0) goto L67
            X.1Aqq r0 = r0.LJIILJJIL
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.LJ
        L19:
            X.1Asn r0 = r3.LJFF
            if (r0 == 0) goto L6b
            int r0 = r0.LJIILIIL
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
        L23:
            X.1Aqv r4 = new X.1Aqv
            java.lang.String r10 = ""
            r5 = 0
            r19 = 960(0x3c0, float:1.345E-42)
            r7 = r20
            r8 = r4
            r9 = r7
            r11 = r2
            r12 = r1
            r14 = r7
            r15 = r6
            r16 = r6
            r17 = r6
            r18 = r6
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r23
            java.util.HashMap r11 = X.C2196091AqS.LIZ(r0, r3)
            X.11Hw r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LIZIZ
            r4.LIZ(r0)
            if (r3 == 0) goto L4c
            java.lang.Integer r5 = r3.LIZLLL
            java.lang.Long r6 = r3.LJ
        L4c:
            r0 = 249(0xf9, float:3.49E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r14 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r14 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r14
            com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils r2 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LIZ
            r8 = 0
            r15 = r24
            r3 = r21
            r9 = r8
            r10 = r8
            r12 = r8
            r13 = r8
            r2.LJFF(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        L63:
            r2 = r6
            if (r3 == 0) goto L67
            goto Lf
        L67:
            r1 = r6
            if (r3 == 0) goto L6b
            goto L19
        L6b:
            r13 = r6
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionBannerExportService.LIZLLL(java.lang.String, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, X.1AqT, java.util.HashMap, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerExportService
    public final void LIZ(Context context, String str, String page, String toUserId, Long l, String str2, String str3, boolean z, CollectDiversion collectDiversion, GuideUseLunaDialogScene dialogScene, final GuideUseLunaScene scene, String guideVersion, View.OnClickListener leftBtnClick, View.OnClickListener rightBtnClick, View.OnClickListener closeClick, Function1 function1) {
        String str4;
        Long lValueOf;
        String str5;
        Object obj;
        Object objValueOf;
        String str6;
        String str7;
        String str8 = str2;
        String str9 = str3;
        Long l2 = l;
        String str10 = str;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(dialogScene, "dialogScene");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(guideVersion, "guideVersion");
        Intrinsics.checkNotNullParameter(leftBtnClick, "leftBtnClick");
        Intrinsics.checkNotNullParameter(rightBtnClick, "rightBtnClick");
        Intrinsics.checkNotNullParameter(closeClick, "closeClick");
        if (context != null) {
            User curUser = AccountService.LIZLLL().userService().getCurUser();
            boolean zAreEqual = Intrinsics.areEqual(curUser.getUid(), toUserId);
            Object objValueOf2 = "";
            if (zAreEqual) {
                str8 = "3";
            } else if (str8 == null) {
                str8 = "";
            }
            String str11 = ProfileManager.VERSION;
            if (zAreEqual) {
                if (curUser.getVerificationType() != 2) {
                    str9 = "0";
                } else {
                    str9 = ProfileManager.VERSION;
                }
            } else if (str9 == null) {
                str9 = "";
            }
            if (Intrinsics.areEqual(guideVersion, "700")) {
                str4 = "list";
            } else if (Intrinsics.areEqual(guideVersion, "800")) {
                str4 = "tab";
            } else {
                str4 = null;
            }
            if (collectDiversion != null) {
                lValueOf = Long.valueOf(collectDiversion.getDiversionCount());
            } else {
                lValueOf = null;
            }
            final C2196111AqU c2196111AqU = new C2196111AqU(l2, lValueOf, str4);
            GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
            final HashMap map = null;
            C2196331Aqq c2196331Aqq = new C2196331Aqq((String) null, (String) null, (String) null, NetMediaType.TRACK.getServerValue(), dialogScene.getValue(), collectDiversion, (String) null, z, false, (String) null, (String) null, 3911);
            C2196761ArX c2196761ArXLIZ = C2196891Ark.LIZ(new ALambdaS121S0400000_46(this, (MusicDiversionBannerExportService) scene, (GuideUseLunaScene) c2196111AqU, (C2196111AqU) null, (HashMap<String, String>) 1));
            ViewOnClickListenerC1202104gK viewOnClickListenerC1202104gK = new View.OnClickListener() { // from class: X.04gK
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1202104gK.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1202104gK viewOnClickListenerC1202104gK2, View view) {
                    String simpleName;
                    viewOnClickListenerC1202104gK2.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1202104gK2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.gu.col.MusicDiversionBannerExportService$onCollectMusicDiversionViewClick$1$dialogConfig$2", "com_ss_android_ugc_aweme_dsp_guide_collect_MusicDiversionBannerExportService$onCollectMusicDiversionViewClick$1$dialogConfig$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 99);
            Long lValueOf2 = null;
            DirectToLunaType directToLunaType = DirectToLunaType.POPUP;
            C2196321Aqp c2196321Aqp = new C2196321Aqp(str10, null, page, null, null, null, null, null, directToLunaType.getValue(), null, guideVersion, null, IMPicInlineSdkPayload.DEFAULT);
            C2196421Aqz c2196421Aqz = new C2196421Aqz(toUserId, str9, str8, 24);
            if (collectDiversion != null) {
                lValueOf2 = Long.valueOf(collectDiversion.getDiversionCount());
            }
            C2197541Asn c2197541AsnLIZ = GuideUseLunaUtils.LIZ(dialogScene, c2196331Aqq, null, null, c2196761ArXLIZ, viewOnClickListenerC1202104gK, aLambdaS885S0100000_1, scene, new C2196311Aqo(c2196321Aqp, c2196421Aqz, null, null, new C1919020zvd(l2, lValueOf2), null, null, null, 2028), null, new Function2<Boolean, C2196101AqT, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.guide.collect.MusicDiversionBannerExportService$onCollectMusicDiversionViewClick$1$dialogConfig$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, C2196101AqT c2196101AqT) {
                    String str12;
                    boolean zBooleanValue = bool.booleanValue();
                    C2196101AqT c2196101AqT2 = c2196101AqT;
                    if (c2196101AqT2 != null && (str12 = c2196101AqT2.LIZ) != null && str12.length() != 0) {
                        MusicDiversionBannerExportService musicDiversionBannerExportService = this.this$0;
                        GuideUseLunaScene guideUseLunaScene = scene;
                        HashMap<String, String> map2 = map;
                        musicDiversionBannerExportService.getClass();
                        MusicDiversionBannerExportService.LIZLLL(str12, guideUseLunaScene, c2196101AqT2, map2, zBooleanValue);
                    } else {
                        MusicDiversionBannerExportService musicDiversionBannerExportService2 = this.this$0;
                        GuideUseLunaScene guideUseLunaScene2 = scene;
                        C2196111AqU c2196111AqU2 = c2196111AqU;
                        HashMap<String, String> map3 = map;
                        musicDiversionBannerExportService2.getClass();
                        MusicDiversionBannerExportService.LIZJ(guideUseLunaScene2, c2196111AqU2, c2196101AqT2, map3, zBooleanValue);
                    }
                    return Unit.INSTANCE;
                }
            }, false, 2560);
            C2197571Asq c2197571Asq = C2197571Asq.LIZ;
            ALambdaS163S0400000_46 aLambdaS163S0400000_46 = new ALambdaS163S0400000_46(this, (MusicDiversionBannerExportService) scene, (GuideUseLunaScene) c2196111AqU, (C2196111AqU) null, (HashMap<String, String>) 3);
            c2197571Asq.getClass();
            if (C2197571Asq.LIZ(context, c2197541AsnLIZ, dialogScene, aLambdaS163S0400000_46)) {
                if (str10 == null) {
                    str5 = "";
                } else {
                    str5 = str10;
                }
                int i = c2197541AsnLIZ.LJIILIIL;
                String str12 = c2197541AsnLIZ.LJIJJ.a;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                eventMapBuilderNewBuilder.appendParam("page", page);
                eventMapBuilderNewBuilder.appendParam("to_user_id", toUserId);
                eventMapBuilderNewBuilder.appendParam("is_musician", str9);
                eventMapBuilderNewBuilder.appendParam("relation_tag", str8);
                if (l2 == null) {
                    obj = "";
                } else {
                    obj = l2;
                }
                eventMapBuilderNewBuilder.appendParam("collect_music_num", obj);
                if (collectDiversion == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Long.valueOf(collectDiversion.getDiversionCount());
                }
                eventMapBuilderNewBuilder.appendParam("luna_music_num", objValueOf);
                eventMapBuilderNewBuilder.appendParam("direct_type", directToLunaType.getValue());
                if (GuideUseLunaUtils.LJIL(false)) {
                    str6 = "full_version";
                } else {
                    str6 = "download";
                }
                eventMapBuilderNewBuilder.appendParam("banner_type", str6);
                eventMapBuilderNewBuilder.appendParam("guide_version", guideVersion);
                eventMapBuilderNewBuilder.appendParam("pop_style", i);
                eventMapBuilderNewBuilder.appendParam("active_pop_status", C2197561Asp.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("pop_scene", dialogScene.getValue());
                if (str12 == null) {
                    str12 = "";
                }
                eventMapBuilderNewBuilder.appendParam("process_id", str12);
                if (!GuideUseLunaUtils.LJIL(false)) {
                    str7 = "0";
                } else {
                    str7 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_install_luna", str7);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                MusicLoggerUtil.LIZIZ(eventMapBuilderNewBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logCollectLunaGuideDialogShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/CollectDiversion;Lcom/ss/android/ugc/aweme/settings/GuideUseLunaDialogScene;ILjava/lang/String;Ljava/util/HashMap;)V", "0");
                guideUseLunaUtils.LJJ();
            }
            if (str10 == null) {
                str10 = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", str10);
            eventMapBuilderNewBuilder2.appendParam("page", page);
            eventMapBuilderNewBuilder2.appendParam("guide_version", guideVersion);
            eventMapBuilderNewBuilder2.appendParam("to_user_id", toUserId);
            eventMapBuilderNewBuilder2.appendParam("is_musician", str9);
            eventMapBuilderNewBuilder2.appendParam("relation_tag", str8);
            Object obj2 = l2;
            if (l2 == null) {
                obj2 = "";
            }
            eventMapBuilderNewBuilder2.appendParam("collect_music_num", obj2);
            if (collectDiversion != null) {
                objValueOf2 = Long.valueOf(collectDiversion.getDiversionCount());
            }
            eventMapBuilderNewBuilder2.appendParam("luna_music_num", objValueOf2);
            eventMapBuilderNewBuilder2.appendParam("active_pop_status", C2197561Asp.LIZIZ());
            if (!GuideUseLunaUtils.LJIL(false)) {
                str11 = "0";
            }
            eventMapBuilderNewBuilder2.appendParam("is_install_luna", str11);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
            MusicLoggerUtil.LIZIZ(eventMapBuilderNewBuilder2);
            eventMapBuilderNewBuilder2.appendParam("is_enter_mini", "0");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_to_luna_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logCollectionToLunaClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/CollectDiversion;Lcom/ss/android/ugc/aweme/settings/GuideUseLunaDialogScene;)V", "0");
        }
    }
}
