package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C086M;
import X.C0RK7;
import X.C2318591FiY;
import X.C368470EPy;
import X.C432620Gr3;
import X.C434160GtX;
import X.C434170GtY;
import X.C434180GtZ;
import X.C676810QZw;
import X.InterfaceC757120TgB;
import X.InterfaceC757740ThB;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mv.CutSameMobForOffline;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS108S1300000_9;
import kotlin.jvm.internal.ALambdaS163S0101000_18;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.ALambdaS34S1101000_18;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CutSameTemplateLogicPresenter {
    public boolean LIZ;
    public SingleLogicPresenter LIZIZ;
    public String LIZJ;
    public boolean LIZLLL = true;
    public Bundle LJ = new Bundle();

    public final void LIZJ(ShortVideoContext shortVideoContext) {
        EditReportModel editReportModel;
        Serializable serializable = this.LJ.getSerializable("EXTRA_PUBLISH_COMMERCE_MODEL");
        if (serializable != null && (serializable instanceof CommerceModel)) {
            shortVideoContext.L0 = (CommerceModel) serializable;
        }
        int i = this.LJ.getInt("activity_video_type");
        if (i > 0) {
            shortVideoContext.X4 = i;
        }
        String string = this.LJ.getString("activity_extra_json");
        if (string != null && !TextUtils.isEmpty(string) && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            editReportModel.setActivityExtraJson(string);
        }
    }

    public static void LJI(ShortVideoContext shortVideoContext, MicroAppModel microAppModel) {
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMobForMicroApp(shortVideoContext.F, shortVideoContext.getEditReportModel().getEnterFrom(), shortVideoContext.getEditReportModel().getShootWay(), microAppModel, "start_tool");
    }

    public final ShortVideoContext LIZ(String str, String str2) {
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        if (str2 == null || str2.length() == 0) {
            str2 = UUID.randomUUID().toString();
        }
        shortVideoContext.LJJJJZI(str2);
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setShootWay(this.LIZJ);
        editReportModel.setContentType(UGCMonitor.TYPE_VIDEO);
        editReportModel.setContentSource("shoot");
        if (this.LJ.containsKey("extra_publish_no_landing")) {
            editReportModel.setPublishNoLanding(this.LJ.getBoolean("extra_publish_no_landing"));
            if (editReportModel.getPublishNoLanding()) {
                editReportModel.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(this.LJ.getString("extra_publish_no_landing_schema")));
            }
        }
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        shortVideoContext.f12357Y = editReportModel;
        cameraComponentModel.I = shortVideoContext.F;
        shortVideoContext.m6 = str;
        return shortVideoContext;
    }

    public final void LIZLLL(Activity activity, String templateId, Function2<? super TemplateResponseItem, ? super Integer, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        C368470EPy c368470EPy = new C368470EPy(Long.parseLong(templateId), 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c368470EPy);
        int i = this.LJ.getInt("template_source");
        if (i <= 0) {
            i = 0;
        }
        C432620Gr3.LIZ(arrayList, i, false, new ALambdaS893S0100000_9(onFinish, (Function2<? super Aweme, ? super String, Unit>) 1018), new ALambdaS886S0100000_2(onFinish, (Function2<? super String, Object, Unit>) 410));
    }

    public final void LJ(Activity activity, String str, String str2, C434160GtX c434160GtX) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            c434160GtX.onError(-1001, "");
        } else {
            if (TextUtils.isEmpty(str)) {
                c434160GtX.onError(-1002, "");
                return;
            }
            Intrinsics.checkNotNull(str);
            LIZLLL(activity, str, new ALambdaS108S1300000_9(c434160GtX, this, str2, activity, 2));
            CutSameMobForOffline.LIZ(new ALambdaS185S1100000_9(this, str, 19));
        }
    }

    public final void LJFF(final Activity activity, String str, final ArrayList arrayList, final String str2, final C434180GtZ c434180GtZ) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCutSameToEditActivity[] templateId:");
        sb.append(str);
        sb.append(", pathList size :");
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ToolsLogUtil.i(c0rk7, "CutSameTemplateLogicPre", StringBuilderCache.release(sb));
        if (activity.isFinishing()) {
            c434180GtZ.onError(-1001, "");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            c434180GtZ.onError(-1002, "");
        } else {
            if (C676810QZw.LIZ(arrayList)) {
                c434180GtZ.onError(-1003, "");
                return;
            }
            Intrinsics.checkNotNull(str);
            LIZLLL(activity, str, new Function2<TemplateResponseItem, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* renamed from: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements InterfaceC757740ThB {
                    public ArrayList<TextItem> LIZ;
                    public final /* synthetic */ InterfaceC757120TgB LIZIZ;
                    public final /* synthetic */ CutSameTemplateLogicPresenter LIZJ;
                    public final /* synthetic */ String LIZLLL;
                    public final /* synthetic */ TemplateResponseItem LJ;
                    public final /* synthetic */ Activity LJFF;
                    public final /* synthetic */ ArrayList<MediaItem> LJI;

                    @Override // X.InterfaceC757740ThB
                    public final void LIZIZ(ArrayList arrayList) {
                        this.LIZ = arrayList;
                    }

                    @Override // X.InterfaceC757740ThB
                    public final void onProgress(int i) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS163S0101000_18(this.LIZIZ, i, 8));
                    }

                    @Override // X.InterfaceC757740ThB
                    public final void LIZ(final CutResultData cutResultData) {
                        final CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter = this.LIZJ;
                        final InterfaceC757120TgB interfaceC757120TgB = this.LIZIZ;
                        final String str = this.LIZLLL;
                        final TemplateResponseItem templateResponseItem = this.LJ;
                        final Activity activity = this.LJFF;
                        final ArrayList<MediaItem> arrayList = this.LJI;
                        ThreadExtensionKt.LIZLLL(0L, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0014: INVOKE 
                              (0 long)
                              (wrap:kotlin.jvm.functions.Function0<kotlin.Unit>:0x000f: CONSTRUCTOR 
                              (r3v0 'cutSameTemplateLogicPresenter' com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter A[DONT_INLINE])
                              (r11v0 'cutResultData' com.ss.android.ugc.cut_ui.CutResultData A[DONT_INLINE])
                              (r5v0 'interfaceC757120TgB' X.0TgB A[DONT_INLINE])
                              (r6v0 'str' java.lang.String A[DONT_INLINE])
                              (r7v0 'templateResponseItem' com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem A[DONT_INLINE])
                              (r8v0 'activity' android.app.Activity A[DONT_INLINE])
                              (r9v0 'arrayList' java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem> A[DONT_INLINE])
                              (r10v0 'this' com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                             A[MD:(com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter, com.ss.android.ugc.cut_ui.CutResultData, X.0TgB, java.lang.String, com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem, android.app.Activity, java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem>, com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1):void (m), WRAPPED] (LINE:16973839) call: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1$onSuccess$1.<init>(com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter, com.ss.android.ugc.cut_ui.CutResultData, X.0TgB, java.lang.String, com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem, android.app.Activity, java.util.ArrayList, com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1):void type: CONSTRUCTOR)
                             STATIC call: com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZLLL(long, kotlin.jvm.functions.Function0):void A[MD:(long, kotlin.jvm.functions.Function0<kotlin.Unit>):void (m)] (LINE:16973844) in method: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1.1.LIZ(com.ss.android.ugc.cut_ui.CutResultData):void, file: classes11.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1$onSuccess$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 15 more
                            */
                        /*
                            this = this;
                            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1$onSuccess$1 r2 = new com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1$1$onSuccess$1
                            com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter r3 = r10.LIZJ
                            X.0TgB r5 = r10.LIZIZ
                            java.lang.String r6 = r10.LIZLLL
                            com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem r7 = r10.LJ
                            android.app.Activity r8 = r10.LJFF
                            java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem> r9 = r10.LJI
                            r4 = r11
                            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                            r0 = 0
                            com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZLLL(r0, r2)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1.AnonymousClass1.LIZ(com.ss.android.ugc.cut_ui.CutResultData):void");
                    }

                    @Override // X.InterfaceC757740ThB
                    public final void onError(int i, String str) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS34S1101000_18(this.LIZIZ, i, str, 1));
                    }

                    public AnonymousClass1(InterfaceC757120TgB interfaceC757120TgB, CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter, String str, TemplateResponseItem templateResponseItem, Activity activity, ArrayList<MediaItem> arrayList) {
                        this.LIZIZ = interfaceC757120TgB;
                        this.LIZJ = cutSameTemplateLogicPresenter;
                        this.LIZLLL = str;
                        this.LJ = templateResponseItem;
                        this.LJFF = activity;
                        this.LJI = arrayList;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem r13, java.lang.Integer r14) {
                    /*
                        Method dump skipped, instructions count: 256
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
            CutSameMobForOffline.LIZ(new ALambdaS185S1100000_9(this, str, 20));
        }
    }

    public final void LIZIZ(final Activity activity, final String str, final int i, int i2, final String str2, final String str3, final Function1<? super Intent, Unit> function1, final Function1<? super Integer, Unit> function12) {
        String str4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            function12.invoke(-1001);
            return;
        }
        if (str != null && str.length() != 0) {
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C368470EPy(Long.parseLong(str), 1));
            if (C434170GtY.LIZ()) {
                str4 = "79.0.0";
            } else {
                str4 = "40.0.0";
            }
            C432620Gr3.LIZIZ(arrayListArrayListOf, i2, false, str4, new Function1<C086M, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$getCutSameIntent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:67:0x0219  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x0220  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0222  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C086M r24) {
                    /*
                        Method dump skipped, instructions count: 583
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$getCutSameIntent$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$getCutSameIntent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function1<Integer, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(-1004);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        function12.invoke(-1002);
    }
}
