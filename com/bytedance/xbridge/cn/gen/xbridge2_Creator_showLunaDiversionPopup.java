package com.bytedance.xbridge.cn.gen;

import X.AbstractC2196461Ar3;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class xbridge2_Creator_showLunaDiversionPopup {
    public static IDLXBridgeMethod create() {
        return new AbstractC2196461Ar3() { // from class: X.1Aqd
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String str;
                final InterfaceC2196231Aqg params = (InterfaceC2196231Aqg) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String str2 = null;
                CollectDiversion collectDiversion = null;
                final C12X8 c12x8 = new C12X8(params.getZlinkId(), params.getGdLabel(), str2, str2, 28);
                HashMap map = new HashMap();
                Iterator<Map.Entry<String, Object>> it = params.getEtParams().entrySet().iterator();
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, Object> next = it.next();
                    String key = next.getKey();
                    Object value = next.getValue();
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    map.put(key, value);
                }
                final int iIntValue = params.getHitStrategy().intValue();
                C2196961Arr c2196961Arr = GuideUseLunaDialogScene.Companion;
                String value2 = params.getScene();
                c2196961Arr.getClass();
                Intrinsics.checkNotNullParameter(value2, "value");
                GuideUseLunaDialogScene guideUseLunaDialogScene = new GuideUseLunaDialogScene(value2);
                Function2<Boolean, C2196101AqT, Unit> function2 = new Function2<Boolean, C2196101AqT, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.bridge.ShowLunaDiversionPopupMethod$handle$navigateAction$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[PHI: r8
                      0x006f: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String) binds: [B:34:0x009e, B:20:0x0065, B:22:0x0069, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[PHI: r8 r9
                      0x0077: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:26:0x0075, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
                      0x0077: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String) binds: [B:26:0x0075, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x009b A[PHI: r8 r9
                      0x009b: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:26:0x0075, B:28:0x0079] A[DONT_GENERATE, DONT_INLINE]
                      0x009b: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:26:0x0075, B:28:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r27, X.C2196101AqT r28) {
                        /*
                            r26 = this;
                            r3 = r28
                            r0 = r27
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r24 = r0.booleanValue()
                            X.1AqT r3 = (X.C2196101AqT) r3
                            r4 = r26
                            if (r3 == 0) goto L14
                            java.lang.String r2 = r3.LIZ
                            if (r2 != 0) goto L1a
                        L14:
                            X.1Aqg r0 = r2
                            java.lang.String r2 = r0.getLunaSid()
                        L1a:
                            java.util.HashMap r5 = new java.util.HashMap
                            r5.<init>()
                            java.lang.String r1 = "guide_version"
                            java.lang.String r0 = "400"
                            r5.put(r1, r0)
                            java.util.HashMap r23 = X.C2196091AqS.LIZ(r5, r3)
                            com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils r17 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LIZ
                            X.12X8 r1 = r3
                            int r0 = r4
                            java.lang.Integer r20 = java.lang.Integer.valueOf(r0)
                            r12 = 0
                            X.1Aqg r0 = r2
                            java.lang.String r6 = r0.getLunaSid()
                            X.1Aqg r0 = r2
                            java.util.Map r5 = r0.getEtParams()
                            java.lang.String r0 = "group_id"
                            java.lang.Object r7 = r5.get(r0)
                            boolean r0 = r7 instanceof java.lang.String
                            if (r0 == 0) goto L4f
                            java.lang.String r7 = (java.lang.String) r7
                            if (r7 != 0) goto L51
                        L4f:
                            java.lang.String r7 = ""
                        L51:
                            X.1Aqg r0 = r2
                            java.lang.String r11 = r0.getLunaSid()
                            if (r3 == 0) goto L9d
                            X.1Asn r0 = r3.LJFF
                            if (r0 == 0) goto L9d
                            com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData r0 = r0.LJIJJ
                            if (r0 == 0) goto L9d
                            java.lang.String r8 = r0.a
                        L63:
                            X.1Asn r0 = r3.LJFF
                            if (r0 == 0) goto L6f
                            X.1Aqq r0 = r0.LJIILJJIL
                            if (r0 == 0) goto L6f
                            java.lang.String r9 = r0.LJ
                            if (r9 != 0) goto L77
                        L6f:
                            X.1Aqg r0 = r2
                            java.lang.String r9 = r0.getScene()
                            if (r3 == 0) goto L9b
                        L77:
                            X.1Asn r0 = r3.LJFF
                            if (r0 == 0) goto L9b
                            int r0 = r0.LJIILIIL
                        L7d:
                            X.1Aqv r5 = new X.1Aqv
                            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
                            r16 = 960(0x3c0, float:1.345E-42)
                            r13 = r12
                            r14 = r12
                            r15 = r12
                            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                            r21 = r12
                            r22 = r5
                            r25 = r12
                            r18 = r2
                            r19 = r1
                            r17.LJIIL(r18, r19, r20, r21, r22, r23, r24, r25)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L9b:
                            r0 = 0
                            goto L7d
                        L9d:
                            r8 = r12
                            if (r3 == 0) goto L6f
                            goto L63
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.ShowLunaDiversionPopupMethod$handle$navigateAction$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                };
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no foreground activity", null, 4, null);
                    return;
                }
                String songTitle = params.getSongTitle();
                String author = params.getAuthor();
                String lunaSid = params.getLunaSid();
                NetMediaType netMediaType = NetMediaType.TRACK;
                boolean z = false;
                C2197541Asn c2197541AsnLIZ = GuideUseLunaUtils.LIZ(guideUseLunaDialogScene, new C2196331Aqq(songTitle, author, lunaSid, netMediaType.getServerValue(), guideUseLunaDialogScene.getValue(), collectDiversion, (String) (null == true ? 1 : 0), z, z, (String) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), 4064), null, new C2196351Aqs((String) CollectionsKt___CollectionsKt.firstOrNull((List) params.getMediumCoverUrls()), null, false, null, null, 2044), C2196891Ark.LIZ(new ALambdaS928S0100000_44(function2, (Function2<? super Boolean, ? super C2196101AqT, Unit>) 88)), new View.OnClickListener() { // from class: X.04gD
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1201404gD.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1201404gD viewOnClickListenerC1201404gD, View view) {
                        String simpleName;
                        viewOnClickListenerC1201404gD.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1201404gD.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.ShowLunaDiversionPopupMethod$handle$configV2$2", "com_ss_android_ugc_aweme_dsp_bridge_ShowLunaDiversionPopupMethod$handle$configV2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, new ALambdaS930S0100000_46(callback, (CompletionBlock<InterfaceC2196611ArI>) 229), null, new C2196311Aqo(new C2196321Aqp(null, null, null, params.getLunaSid(), null, params.getLunaSid(), null, null, DirectToLunaType.POPUP.toString(), null, null, null, 7895), null, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, map, 1022), c12x8, new ALambdaS981S0100000_44(function2, (Function2<? super C21330518Su, ? super Boolean, Unit>) 29), false, 2048);
                DspHelper.LJIIJ().LIZJ(topActivity, c2197541AsnLIZ, guideUseLunaDialogScene, new ALambdaS571S0200000_46(function2, (Function2<? super Boolean, ? super C2196101AqT, Unit>) callback, (CompletionBlock<InterfaceC2196611ArI>) 35));
                if (GuideUseLunaUtils.LJJIFFI()) {
                    return;
                }
                String lunaSid2 = params.getLunaSid();
                int i = c2197541AsnLIZ.LJIILIIL;
                String str3 = c2197541AsnLIZ.LJIJJ.a;
                if (lunaSid2 != null) {
                    str = lunaSid2;
                }
                MusicLoggerUtil.LJJLIL("", "", "", "", "", str, "", netMediaType.getServerValue(), "", "", "", 0, null, null, "400", guideUseLunaDialogScene, i, str3, map, null, 524288);
            }
        };
    }
}
