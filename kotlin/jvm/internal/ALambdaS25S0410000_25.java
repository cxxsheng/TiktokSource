package kotlin.jvm.internal;

import X.C1103920eix;
import X.C1104370ejg;
import X.C1104600ek3;
import X.C1126140fIn;
import X.C1133690fUy;
import X.C1134290fVw;
import X.C1134300fVx;
import X.C1134720fWd;
import com.bytedance.ies.nle.editor_jni.INLEModelChangeListener;
import com.bytedance.ies.nle.editor_jni.INLEResourceDownloadStatusListener;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ALambdaS25S0410000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS25S0410000_25(X.C1134720fWd r3, X.C1134720fWd r4, X.C1134290fVw r5, com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView r6, boolean r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r2 = this;
            r2.$t = r8
            int r8 = 2 - r8
            if (r8 == 0) goto L16
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l3 = r5
            r1.z4 = r6
            r1.l2 = r7
            r0 = 0
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l3 = r5
            r1.z4 = r6
            r1.l0 = r7
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS25S0410000_25.<init>(X.0fWd, X.0fVw, com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView, boolean, kotlin.jvm.functions.Function0, int):void");
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        ((Function0) aLambdaS25S0410000_25.l2).invoke();
        C1133690fUy c1133690fUy = ((C1134720fWd) aLambdaS25S0410000_25.l0).LIZ;
        if ((c1133690fUy == null || c1133690fUy.LJFF() == null) && ((C1134290fVw) aLambdaS25S0410000_25.l1) != null) {
            ((MainPendantView) aLambdaS25S0410000_25.l3).a2((C1134720fWd) aLambdaS25S0410000_25.l0, aLambdaS25S0410000_25.z4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        C1133690fUy c1133690fUy = ((C1134720fWd) aLambdaS25S0410000_25.l0).LIZ;
        if (c1133690fUy != null && c1133690fUy.LJFF() != null) {
            ((MainPendantView) aLambdaS25S0410000_25.l3).a2((C1134720fWd) aLambdaS25S0410000_25.l0, aLambdaS25S0410000_25.z4);
        }
        MainPendantView mainPendantView = (MainPendantView) aLambdaS25S0410000_25.l3;
        C1134290fVw c1134290fVw = (C1134290fVw) aLambdaS25S0410000_25.l1;
        boolean z = aLambdaS25S0410000_25.z4;
        mainPendantView.O2(c1134290fVw, z, new ALambdaS25S0410000_25((Function0) aLambdaS25S0410000_25.l2, (Function0<Unit>) aLambdaS25S0410000_25.l0, (C1134720fWd) c1134290fVw, (C1134290fVw) mainPendantView, (MainPendantView) z, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        C1133690fUy c1133690fUy;
        ((Function0) aLambdaS25S0410000_25.l2).invoke();
        if (((C1134290fVw) aLambdaS25S0410000_25.l1) == null && (c1133690fUy = ((C1134720fWd) aLambdaS25S0410000_25.l0).LIZ) != null && c1133690fUy.LJFF() != null) {
            ((MainPendantView) aLambdaS25S0410000_25.l3).a2((C1134720fWd) aLambdaS25S0410000_25.l0, aLambdaS25S0410000_25.z4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        C1134290fVw c1134290fVwLJFF;
        if (((C1134290fVw) aLambdaS25S0410000_25.l1) != null) {
            ((MainPendantView) aLambdaS25S0410000_25.l3).a2((C1134720fWd) aLambdaS25S0410000_25.l0, aLambdaS25S0410000_25.z4);
        }
        MainPendantView mainPendantView = (MainPendantView) aLambdaS25S0410000_25.l3;
        C1133690fUy c1133690fUy = ((C1134720fWd) aLambdaS25S0410000_25.l0).LIZ;
        if (c1133690fUy != null) {
            c1134290fVwLJFF = c1133690fUy.LJFF();
        } else {
            c1134290fVwLJFF = null;
        }
        boolean z = aLambdaS25S0410000_25.z4;
        mainPendantView.O2(c1134290fVwLJFF, z, new ALambdaS25S0410000_25((Function0) aLambdaS25S0410000_25.l2, (Function0<Unit>) aLambdaS25S0410000_25.l1, (C1134290fVw) aLambdaS25S0410000_25.l0, (C1134720fWd) aLambdaS25S0410000_25.l3, (MainPendantView) z, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        int iIntValue;
        C1134290fVw c1134290fVwLJFF;
        Integer numLIZLLL;
        C1134290fVw c1134290fVwLJFF2;
        Integer numLIZLLL2;
        C1133690fUy c1133690fUy = ((C1134720fWd) aLambdaS25S0410000_25.l0).LIZ;
        int iIntValue2 = 0;
        if (c1133690fUy != null && (c1134290fVwLJFF2 = c1133690fUy.LJFF()) != null && (numLIZLLL2 = c1134290fVwLJFF2.LIZLLL()) != null) {
            iIntValue = numLIZLLL2.intValue();
        } else {
            iIntValue = 0;
        }
        C1134290fVw c1134290fVw = (C1134290fVw) aLambdaS25S0410000_25.l1;
        if (c1134290fVw != null && (numLIZLLL = c1134290fVw.LIZLLL()) != null) {
            iIntValue2 = numLIZLLL.intValue();
        }
        if (iIntValue >= iIntValue2) {
            MainPendantView mainPendantView = (MainPendantView) aLambdaS25S0410000_25.l3;
            C1133690fUy c1133690fUy2 = ((C1134720fWd) aLambdaS25S0410000_25.l0).LIZ;
            if (c1133690fUy2 != null) {
                c1134290fVwLJFF = c1133690fUy2.LJFF();
            } else {
                c1134290fVwLJFF = null;
            }
            boolean z = aLambdaS25S0410000_25.z4;
            mainPendantView.O2(c1134290fVwLJFF, z, new ALambdaS25S0410000_25((C1134720fWd) aLambdaS25S0410000_25.l0, (C1134720fWd) aLambdaS25S0410000_25.l3, (MainPendantView) z, (boolean) aLambdaS25S0410000_25.l1, (C1134290fVw) aLambdaS25S0410000_25.l2, (Function0<Unit>) 4));
        } else {
            MainPendantView mainPendantView2 = (MainPendantView) aLambdaS25S0410000_25.l3;
            C1134290fVw c1134290fVw2 = (C1134290fVw) aLambdaS25S0410000_25.l1;
            boolean z2 = aLambdaS25S0410000_25.z4;
            mainPendantView2.O2(c1134290fVw2, z2, new ALambdaS25S0410000_25(c1134290fVw2, (C1134290fVw) mainPendantView2, (MainPendantView) aLambdaS25S0410000_25.l0, (C1134720fWd) z2, (boolean) aLambdaS25S0410000_25.l2, (Function0<Unit>) 6));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        String strLJ;
        NLEResourceNode nLEResourceNode = (NLEResourceNode) aLambdaS25S0410000_25.l2;
        if (nLEResourceNode != null) {
            NLEResourceNode nLEResourceNode2 = (NLEResourceNode) aLambdaS25S0410000_25.l1;
            if (nLEResourceNode2 == null) {
                strLJ = null;
            } else {
                strLJ = nLEResourceNode2.LJ();
            }
            nLEResourceNode.LJIILJJIL(strLJ);
        }
        List<INLEResourceDownloadStatusListener> list = ((NLEPlayerPublic) aLambdaS25S0410000_25.l3).LJJII;
        NLEResourceNode nLEResourceNode3 = (NLEResourceNode) aLambdaS25S0410000_25.l1;
        boolean z = aLambdaS25S0410000_25.z4;
        for (INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener : list) {
            if (iNLEResourceDownloadStatusListener != null) {
                iNLEResourceDownloadStatusListener.onSuccess(nLEResourceNode3, z);
            }
        }
        if (((NLEPlayerPublic) aLambdaS25S0410000_25.l3).LJJI != null) {
            NLE nle = NLE.LIZ;
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEModelChangeListener normal callback");
            }
            INLEModelChangeListener iNLEModelChangeListener = ((NLEPlayerPublic) aLambdaS25S0410000_25.l3).LJJI;
            if (iNLEModelChangeListener != null) {
                NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS25S0410000_25.l0).LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "nleEditor.model");
                iNLEModelChangeListener.LIZ(nLEModelLJIIIZ);
            }
            ((NLEPlayerPublic) aLambdaS25S0410000_25.l3).LJJIFFI = false;
        } else {
            NLE nle2 = NLE.LIZ;
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_DEBUG, "NLEModelChangeListener save event");
            }
            ((NLEPlayerPublic) aLambdaS25S0410000_25.l3).LJJIFFI = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS25S0410000_25 r8) {
        /*
            java.lang.Object r0 = r8.l1
            X.0fWd r0 = (X.C1134720fWd) r0
            X.0fUy r0 = r0.LIZ
            r2 = 0
            if (r0 == 0) goto La3
            X.0fVw r0 = r0.LJFF()
            if (r0 == 0) goto La3
            X.0fVx r0 = r0.LIZJ()
            if (r0 == 0) goto La3
            java.lang.String r1 = r0.LIZIZ()
        L19:
            com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType r3 = com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType.PERMANENT
            java.lang.String r0 = r3.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r8.l1
            X.0fWd r0 = (X.C1134720fWd) r0
            X.0fUy r0 = r0.LIZ
            if (r0 == 0) goto L79
            X.0fVy r0 = r0.LIZLLL()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r8.l2
            X.0fVw r0 = (X.C1134290fVw) r0
            if (r0 == 0) goto L77
            X.0fVx r0 = r0.LIZJ()
            if (r0 == 0) goto L77
            java.lang.String r1 = r0.LIZIZ()
        L43:
            java.lang.String r0 = r3.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L79
            java.lang.Object r1 = r8.l3
            com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView r1 = (com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView) r1
            java.lang.Object r0 = r8.l1
            X.0fWd r0 = (X.C1134720fWd) r0
            X.0fUy r0 = r0.LIZ
            if (r0 == 0) goto L5d
            X.0fVw r2 = r0.LJFF()
        L5d:
            boolean r6 = r8.z4
            kotlin.jvm.internal.ALambdaS43S0310000_25 r3 = new kotlin.jvm.internal.ALambdaS43S0310000_25
            java.lang.Object r4 = r8.l3
            com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView r4 = (com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView) r4
            java.lang.Object r5 = r8.l1
            X.0fWd r5 = (X.C1134720fWd) r5
            java.lang.Object r7 = r8.l0
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r8 = 2
            r3.<init>(r4, r5, r6, r7, r8)
            r1.O2(r2, r6, r3)
        L74:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L77:
            r1 = r2
            goto L43
        L79:
            java.lang.Object r3 = r8.l3
            com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView r3 = (com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView) r3
            java.lang.Object r2 = r8.l1
            X.0fWd r2 = (X.C1134720fWd) r2
            boolean r1 = r8.z4
            java.lang.Object r0 = r8.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.d2(r2, r1, r0)
            goto L74
        L8b:
            java.lang.Object r1 = r8.l3
            com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView r1 = (com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView) r1
            boolean r3 = r8.z4
            kotlin.jvm.internal.ALambdaS43S0310000_25 r0 = new kotlin.jvm.internal.ALambdaS43S0310000_25
            java.lang.Object r2 = r8.l1
            X.0fWd r2 = (X.C1134720fWd) r2
            java.lang.Object r4 = r8.l0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r5 = 3
            r0.<init>(r1, r2, r3, r4, r5)
            r1.g2(r0, r3)
            goto L74
        La3:
            r1 = r2
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS25S0410000_25.invoke$2(kotlin.jvm.internal.ALambdaS25S0410000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        String strLIZIZ;
        long jIntValue;
        Integer numLIZ;
        MainPendantView mainPendantView = (MainPendantView) aLambdaS25S0410000_25.l3;
        C1134300fVx c1134300fVxLIZJ = ((C1134290fVw) aLambdaS25S0410000_25.l2).LIZJ();
        if (c1134300fVxLIZJ != null) {
            strLIZIZ = c1134300fVxLIZJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ExtendType extendType = ExtendType.PERMANENT;
        mainPendantView.N2(true, Intrinsics.areEqual(strLIZIZ, extendType.getType()));
        if (!Intrinsics.areEqual(((C1134300fVx) aLambdaS25S0410000_25.l0).LIZIZ(), extendType.getType())) {
            ((MainPendantView) aLambdaS25S0410000_25.l3).F2(((C1134300fVx) aLambdaS25S0410000_25.l0).LJFF(), ((C1134300fVx) aLambdaS25S0410000_25.l0).LJ(), aLambdaS25S0410000_25.z4, null);
            if (aLambdaS25S0410000_25.z4) {
                final MainPendantView mainPendantView2 = (MainPendantView) aLambdaS25S0410000_25.l3;
                TransmitHandler transmitHandler = mainPendantView2.w;
                final Function0 function0 = (Function0) aLambdaS25S0410000_25.l1;
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView$realUpdateExtendUI$1$2$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MainPendantView mainPendantView3 = mainPendantView2;
                        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(mainPendantView3, (MainPendantView) function0, (Function0<Unit>) 83);
                        int i = MainPendantView.p1;
                        mainPendantView3.g2(aLambdaS550S0200000_25, true);
                    }
                };
                C1126140fIn c1126140fInLIZJ = ((C1134300fVx) aLambdaS25S0410000_25.l0).LIZJ();
                if (c1126140fInLIZJ != null && (numLIZ = c1126140fInLIZJ.LIZ()) != null) {
                    jIntValue = numLIZ.intValue();
                } else {
                    jIntValue = PageSessionHandleDelay.DEFAULT;
                }
                transmitHandler.postDelayed(runnable, jIntValue);
            } else {
                MainPendantView mainPendantView3 = (MainPendantView) aLambdaS25S0410000_25.l3;
                mainPendantView3.g2(new ALambdaS550S0200000_25(mainPendantView3, (MainPendantView) aLambdaS25S0410000_25.l1, (Function0<Unit>) 84), false);
            }
        } else {
            ((MainPendantView) aLambdaS25S0410000_25.l3).F2(((C1134300fVx) aLambdaS25S0410000_25.l0).LJFF(), ((C1134300fVx) aLambdaS25S0410000_25.l0).LJ(), aLambdaS25S0410000_25.z4, (Function0) aLambdaS25S0410000_25.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0410000_25 aLambdaS25S0410000_25) {
        String strLIZJ;
        Map<Object, Object> mapLIZIZ;
        final String strLIZJ2;
        C1103920eix c1103920eixLJII;
        String strLJI;
        C1103920eix c1103920eixLJII2;
        String strLIZJ3;
        C1103920eix c1103920eixLJII3;
        TaskSubmitter taskSubmitter = (TaskSubmitter) aLambdaS25S0410000_25.l3;
        if (taskSubmitter.LJFF) {
            ALog.d("TaskSubmitter", "is requesting ,return");
        } else {
            taskSubmitter.LJFF = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start submit task,");
            ITask iTask = ((TaskSubmitter) aLambdaS25S0410000_25.l3).LIZIZ;
            String str = null;
            if (iTask == null || (c1103920eixLJII3 = iTask.LJII()) == null || (strLIZJ = c1103920eixLJII3.LIZJ()) == null) {
                strLIZJ = null;
            }
            sb.append(strLIZJ);
            ALog.i("TaskSubmitter", StringBuilderCache.release(sb));
            final HashMap map = new HashMap();
            C1104370ejg c1104370ejg = ((TaskSubmitter) aLambdaS25S0410000_25.l3).LIZ;
            if (c1104370ejg != null) {
                mapLIZIZ = c1104370ejg.LIZIZ();
            } else {
                mapLIZIZ = null;
            }
            TaskSubmitter taskSubmitter2 = (TaskSubmitter) aLambdaS25S0410000_25.l3;
            Map map2 = (Map) aLambdaS25S0410000_25.l1;
            ITask iTask2 = taskSubmitter2.LIZIZ;
            if (iTask2 != null && (c1103920eixLJII2 = iTask2.LJII()) != null && (strLIZJ3 = c1103920eixLJII2.LIZJ()) != null) {
                str = strLIZJ3;
            }
            map.put("token", str);
            ITask iTask3 = taskSubmitter2.LIZIZ;
            if (iTask3 != null && (c1103920eixLJII = iTask3.LJII()) != null && (strLJI = c1103920eixLJII.LJI()) != null) {
                map.put("task_id", strLJI);
            }
            map.put("unique_id", taskSubmitter2.LJ);
            for (Map.Entry entry : map2.entrySet()) {
                map.put(String.valueOf(entry.getKey()), entry.getValue());
            }
            if (mapLIZIZ != null) {
                String json = GsonProtectorUtils.toJson(new Gson(), mapLIZIZ);
                json.toString();
                map.put(MiPushMessage.KEY_EXTRA, json);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("submit extra:");
                sb2.append(json);
                ALog.i("TaskSubmitter", StringBuilderCache.release(sb2));
            }
            C1104370ejg c1104370ejg2 = ((TaskSubmitter) aLambdaS25S0410000_25.l3).LIZ;
            if (c1104370ejg2 == null || (strLIZJ2 = c1104370ejg2.LIZJ()) == null) {
                strLIZJ2 = "/aweme/ug/task/do_action";
            }
            final ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25((TaskSubmitter) aLambdaS25S0410000_25.l3, (TaskSubmitter) aLambdaS25S0410000_25.l2, (Function1<? super C1104600ek3, Unit>) 51);
            final ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25((TaskSubmitter) aLambdaS25S0410000_25.l3, (TaskSubmitter) aLambdaS25S0410000_25.l0, (Function2<? super Integer, ? super String, Unit>) 16);
            if (((TaskSubmitter) aLambdaS25S0410000_25.l3).LIZ == null) {
                if (VideoTaskSystemNewCache.LIZ() && !aLambdaS25S0410000_25.z4) {
                    ALog.d("TaskSubmitter", "use luckdog");
                    final ALambdaS19S1500000_25 aLambdaS19S1500000_25 = new ALambdaS19S1500000_25((TaskSubmitter) aLambdaS25S0410000_25.l3, (TaskSubmitter) map, (HashMap<String, Object>) aLambdaS498S0200000_25, (Function1<? super C1104600ek3, Unit>) aLambdaS601S0200000_25, (Function2<? super Integer, ? super String, Unit>) strLIZJ2, (String) aLambdaS25S0410000_25.l0, (Function2<? super Integer, ? super String, Unit>) 4);
                    final TaskSubmitter taskSubmitter3 = (TaskSubmitter) aLambdaS25S0410000_25.l3;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter$submitTask$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            ALog.i("TaskSubmitter", "on submit retry");
                            TaskSubmitter taskSubmitter4 = taskSubmitter3;
                            HashMap<String, Object> map3 = map;
                            Function1<C1104600ek3, Unit> function1 = aLambdaS498S0200000_25;
                            Function2<Integer, String, Unit> function2 = aLambdaS601S0200000_25;
                            AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(LivePhotoEditExperiments.DEFAULT);
                            Function0<Unit> function02 = aLambdaS19S1500000_25;
                            taskSubmitter4.getClass();
                            TaskSubmitter.LIZJ(map3, function1, function2, aFLambdaS323S0000000_25, function02);
                            return Unit.INSTANCE;
                        }
                    };
                    taskSubmitter3.getClass();
                    TaskSubmitter.LIZJ(map, aLambdaS498S0200000_25, aLambdaS601S0200000_25, function0, aLambdaS19S1500000_25);
                } else {
                    ALog.d("TaskSubmitter", "not use luckdog for normal");
                    TaskSubmitter taskSubmitter4 = (TaskSubmitter) aLambdaS25S0410000_25.l3;
                    ALambdaS19S1500000_25 aLambdaS19S1500000_252 = new ALambdaS19S1500000_25(taskSubmitter4, (TaskSubmitter) map, (HashMap<String, Object>) aLambdaS498S0200000_25, (Function1<? super C1104600ek3, Unit>) aLambdaS601S0200000_25, (Function2<? super Integer, ? super String, Unit>) strLIZJ2, (String) aLambdaS25S0410000_25.l0, (Function2<? super Integer, ? super String, Unit>) 2);
                    TaskSubmitter.ITaskSubmitterApi iTaskSubmitterApi = ((TaskSubmitter) aLambdaS25S0410000_25.l3).LJI;
                    Intrinsics.checkNotNullExpressionValue(iTaskSubmitterApi, "access$getSpi$p(...)");
                    taskSubmitter4.getClass();
                    TaskSubmitter.LIZIZ(map, aLambdaS498S0200000_25, aLambdaS601S0200000_25, aLambdaS19S1500000_252, strLIZJ2, iTaskSubmitterApi);
                }
            } else {
                ALog.d("TaskSubmitter", "not use luckdog for diy");
                final TaskSubmitter taskSubmitter5 = (TaskSubmitter) aLambdaS25S0410000_25.l3;
                final TaskSubmitter.ITaskSubmitterApi iTaskSubmitterApi2 = taskSubmitter5.LJII;
                if (iTaskSubmitterApi2 == null) {
                    iTaskSubmitterApi2 = taskSubmitter5.LJI;
                }
                final Function2 function2 = (Function2) aLambdaS25S0410000_25.l0;
                Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter$submitTask$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ALog.i("TaskSubmitter", "on submit retry");
                        TaskSubmitter taskSubmitter6 = taskSubmitter5;
                        HashMap<String, Object> map3 = map;
                        Function1<C1104600ek3, Unit> function1 = aLambdaS498S0200000_25;
                        Function2<Integer, String, Unit> function22 = aLambdaS601S0200000_25;
                        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(taskSubmitter6, (TaskSubmitter) function2, (Function2<? super Integer, ? super String, Unit>) 52);
                        String str2 = strLIZJ2;
                        TaskSubmitter.ITaskSubmitterApi iTaskSubmitterApi3 = iTaskSubmitterApi2;
                        Intrinsics.checkNotNull(iTaskSubmitterApi3);
                        taskSubmitter6.getClass();
                        TaskSubmitter.LIZIZ(map3, function1, function22, aLambdaS550S0200000_25, str2, iTaskSubmitterApi3);
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNull(iTaskSubmitterApi2);
                TaskSubmitter.LIZIZ(map, aLambdaS498S0200000_25, aLambdaS601S0200000_25, function02, strLIZJ2, iTaskSubmitterApi2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0410000_25(Function0 function0, Function0<Unit> function02, C1134290fVw c1134290fVw, C1134720fWd c1134720fWd, MainPendantView mainPendantView, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = function0;
        this.l1 = function02;
        this.l0 = c1134290fVw;
        this.l3 = c1134720fWd;
        this.z4 = mainPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0410000_25(C1134290fVw c1134290fVw, C1134290fVw c1134290fVw2, MainPendantView mainPendantView, C1134720fWd c1134720fWd, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c1134290fVw;
        this.l3 = c1134290fVw2;
        this.l0 = mainPendantView;
        this.z4 = c1134720fWd;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0410000_25(TaskSubmitter taskSubmitter, TaskSubmitter taskSubmitter2, boolean z, Map<Object, ? extends Object> map, Function1<? super C1104600ek3, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l3 = taskSubmitter;
        this.z4 = taskSubmitter2;
        this.l1 = z;
        this.l2 = map;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0410000_25(C1134720fWd c1134720fWd, C1134720fWd c1134720fWd2, MainPendantView mainPendantView, boolean z, C1134290fVw c1134290fVw, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c1134720fWd;
        this.l3 = c1134720fWd2;
        this.z4 = mainPendantView;
        this.l1 = z;
        this.l2 = c1134290fVw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0410000_25(MainPendantView mainPendantView, MainPendantView mainPendantView2, C1134290fVw c1134290fVw, C1134300fVx c1134300fVx, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = mainPendantView;
        this.l2 = mainPendantView2;
        this.l0 = c1134290fVw;
        this.z4 = c1134300fVx;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0410000_25(Function0 function0, Function0<Unit> function02, C1134720fWd c1134720fWd, C1134290fVw c1134290fVw, MainPendantView mainPendantView, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = function0;
        this.l0 = function02;
        this.l1 = c1134720fWd;
        this.l3 = c1134290fVw;
        this.z4 = mainPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0410000_25(NLEResourceNode nLEResourceNode, NLEResourceNode nLEResourceNode2, NLEPlayerPublic nLEPlayerPublic, NLEEditor nLEEditor, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = nLEResourceNode;
        this.l1 = nLEResourceNode2;
        this.l3 = nLEPlayerPublic;
        this.l0 = nLEEditor;
        this.z4 = z;
    }
}
