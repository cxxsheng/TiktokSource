package com.bytedance.ies.nle.mediapublic.nlesession;

import X.AbstractC2395501IjJ;
import X.C1114500f01;
import X.C2395521IjL;
import X.C767410Twm;
import X.C767510Tww;
import X.InterfaceC2395541IjN;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLESingleEditorMediaSessionPublic;
import com.bytedance.ies.nle.mediapublic.util.NLEMediaSessionArrayDiffUtil;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS137S0201000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.ALambdaS76S0301000_53;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class NLESingleEditorMediaSessionPublic extends INLEMultiEditorMediaSession {
    public final ExecutorType LIZ;
    public final NLEEditor LIZIZ;
    public C1114500f01 LIZJ;
    public C1114500f01 LIZLLL;
    public List<NLEModel> LJ;
    public final Object LJFF;
    public final Lazy LJI;
    public INLEMediaSessionDataSourceAdapter LJII;
    public final C2395521IjL LJIIIIZZ;

    public NLESingleEditorMediaSessionPublic() {
        this(ExecutorType.DEFAULT);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final InterfaceC2395541IjN LIZIZ() {
        return LJIIJJI().LJIIJ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final int LJFF() {
        return LJIIJJI().LJFF();
    }

    public final DefaultNLESingleEditorPlayer LJIIJJI() {
        return (DefaultNLESingleEditorPlayer) this.LJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void destroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEVEPublic: NLESingleEditorMediaSessionPublic destroy");
        }
        INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter = this.LJII;
        if (iNLEMediaSessionDataSourceAdapter != null) {
            iNLEMediaSessionDataSourceAdapter.LIZ = null;
        }
        LJIIJJI().destroy();
        C1114500f01 c1114500f01 = this.LIZLLL;
        if (c1114500f01 != null && (iNLEPlayerLJIIIIZZ = c1114500f01.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
        this.LIZLLL = null;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZ(int i) {
        LJIIJJI().getClass();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJI(boolean z) {
        LJIIJJI().LJI(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJII(boolean z) {
        LJIIJJI().LJII(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZJ(C767410Twm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayerLJIIJJI = LJIIJJI();
        defaultNLESingleEditorPlayerLJIIJJI.getClass();
        defaultNLESingleEditorPlayerLJIIJJI.LIZLLL = listener;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZLLL(INLEMultiEditorPlayer.LoopMode loopMode) {
        Intrinsics.checkNotNullParameter(loopMode, "loopMode");
        DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayerLJIIJJI = LJIIJJI();
        defaultNLESingleEditorPlayerLJIIJJI.getClass();
        defaultNLESingleEditorPlayerLJIIJJI.LJI = loopMode;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession
    public final INLEMediaSession LJIIIZ(int i) {
        if (i == SingleInsSessionType.FUNC_SESSION.getPos()) {
            return this.LIZLLL;
        }
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1IjL] */
    public NLESingleEditorMediaSessionPublic(ExecutorType executorType) {
        Intrinsics.checkNotNullParameter(executorType, "executorType");
        this.LIZ = executorType;
        this.LIZIZ = new NLEEditor();
        this.LJ = new ArrayList();
        this.LJFF = new Object();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 34));
        this.LJIIIIZZ = new NLEEditorListener() { // from class: X.1IjL
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                C1114500f01 c1114500f01;
                int iLJFF = this.LIZ.LJIIJJI().LJFF();
                if (iLJFF >= 0 && iLJFF < ((ArrayList) this.LIZ.LJ).size()) {
                    NLEModel nLEModel = (NLEModel) ((ArrayList) this.LIZ.LJ).get(iLJFF);
                    if (this.LIZ.LIZIZ.LJIIIZ() != null && (c1114500f01 = this.LIZ.LIZJ) != null) {
                        c1114500f01.LJIIIZ(nLEModel);
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.ies.nle.editor_jni.INLEPurePlayer$INLEPurePlayerInfoListener, com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1IjJ, X.1IjM, com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter, com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession
    public final void LJIIJ(INLEMediaSessionDataSourceAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (Intrinsics.areEqual(this.LJII, adapter)) {
            return;
        }
        INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter = this.LJII;
        if (iNLEMediaSessionDataSourceAdapter != null) {
            iNLEMediaSessionDataSourceAdapter.LIZ = null;
        }
        INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver adapterDataSourceObserver = new INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver(this) { // from class: X.1IjI
            public final /* synthetic */ NLESingleEditorMediaSessionPublic LIZ;

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver
            public final void LIZIZ() {
                NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic = this.LIZ;
                INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter2 = nLESingleEditorMediaSessionPublic.LJII;
                if (iNLEMediaSessionDataSourceAdapter2 == null) {
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic: conDataSourceChanged error. should set media session datasource adapter first");
                        return;
                    }
                    return;
                }
                ((ArrayList) nLESingleEditorMediaSessionPublic.LJ).size();
                int iLIZLLL = iNLEMediaSessionDataSourceAdapter2.LIZLLL();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                int i2 = 0;
                while (i2 < iLIZLLL) {
                    int i3 = i2 + 1;
                    NLEModel nLEModelLIZJ = iNLEMediaSessionDataSourceAdapter2.LIZJ(i2);
                    if (nLEModelLIZJ != null) {
                        arrayList.add(nLEModelLIZJ);
                    }
                    i2 = i3;
                }
                List<NLEModel> oldArray = this.LIZ.LJ;
                Intrinsics.checkNotNullParameter(oldArray, "oldArray");
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) oldArray;
                int size = arrayList4.size();
                int i4 = 0;
                while (i4 < size) {
                    int i5 = i4 + 1;
                    Object obj = arrayList4.get(i4);
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            int i7 = i6 + 1;
                            if (Intrinsics.areEqual(arrayList.get(i6), obj)) {
                                arrayList2.add(new C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType.CHANGE, i4, i6));
                                arrayList3.add(Integer.valueOf(i6));
                                break;
                            }
                            i6 = i7;
                        } else {
                            arrayList2.add(new C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType.DELETE, i4, i4));
                            break;
                        }
                    }
                    i4 = i5;
                }
                int size3 = arrayList.size();
                while (i < size3) {
                    int i8 = i + 1;
                    if (!arrayList3.contains(Integer.valueOf(i))) {
                        arrayList2.add(new C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType.ADD, i, i));
                    }
                    i = i8;
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    C2335071GLu c2335071GLu = (C2335071GLu) it.next();
                    NLEMediaSessionArrayDiffUtil.ChangeType changeType = c2335071GLu.LIZ;
                    if (changeType == NLEMediaSessionArrayDiffUtil.ChangeType.DELETE) {
                        if (this.LIZ.LJFF() == c2335071GLu.LIZIZ) {
                            this.LIZ.LJIIJJI().LIZIZ.set(-1);
                        }
                    } else if (changeType == NLEMediaSessionArrayDiffUtil.ChangeType.CHANGE && this.LIZ.LJFF() == c2335071GLu.LIZIZ) {
                        DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayerLJIIJJI = this.LIZ.LJIIJJI();
                        defaultNLESingleEditorPlayerLJIIJJI.LIZIZ.set(c2335071GLu.LIZJ);
                    }
                }
                NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic2 = this.LIZ;
                synchronized (nLESingleEditorMediaSessionPublic2.LJFF) {
                    nLESingleEditorMediaSessionPublic2.LJ = arrayList;
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "this$0");
                this.LIZ = this;
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver
            public final void LIZ(int i, boolean z) {
                INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter2 = this.LIZ.LJII;
                if (iNLEMediaSessionDataSourceAdapter2 == null) {
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic: conDataSourceChanged error. should set media session datasource adapter first");
                        return;
                    }
                    return;
                }
                NLEModel nLEModelLIZJ = iNLEMediaSessionDataSourceAdapter2.LIZJ(i);
                if (nLEModelLIZJ != null) {
                    NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic = this.LIZ;
                    synchronized (nLESingleEditorMediaSessionPublic.LJFF) {
                        ((ArrayList) nLESingleEditorMediaSessionPublic.LJ).set(i, nLEModelLIZJ);
                    }
                    if (z) {
                        nLESingleEditorMediaSessionPublic.LJFF();
                        DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayerLJIIJJI = nLESingleEditorMediaSessionPublic.LJIIJJI();
                        defaultNLESingleEditorPlayerLJIIJJI.LIZIZ.set(i);
                        defaultNLESingleEditorPlayerLJIIJJI.LJIIJJI(defaultNLESingleEditorPlayerLJIIJJI.LIZJ, i, false);
                    }
                }
            }
        };
        this.LJII = adapter;
        adapter.LIZ = adapterDataSourceObserver;
        if (this.LIZJ == null) {
            NLEMediaSessionPublicWrapper nLEMediaSessionPublicWrapper = new NLEMediaSessionPublicWrapper(adapter.LIZ(), adapter.LIZIZ(0));
            this.LIZIZ.addConsumer(this.LJIIIIZZ);
            this.LIZJ = new C1114500f01(nLEMediaSessionPublicWrapper, this.LJIIIIZZ);
        }
        if (this.LIZLLL == null) {
            this.LIZLLL = new C1114500f01(new NLEMediaSessionPublicWrapper(adapter.LIZ(), null), null);
        }
        final INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter2 = this.LJII;
        Intrinsics.checkNotNull(iNLEMediaSessionDataSourceAdapter2);
        final ?? r2 = new AbstractC2395501IjJ(iNLEMediaSessionDataSourceAdapter2) { // from class: X.1IjM
            @Override // X.AbstractC2395501IjJ
            public final NLEEditor LIZJ(int i) {
                return this.LIZLLL.LIZIZ;
            }

            @Override // X.AbstractC2395501IjJ
            public final NLEModel LIZLLL(int i) {
                return this.LIZLLL.LJ.get(i);
            }
        };
        r2.LIZ = adapterDataSourceObserver;
        final DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayerLJIIJJI = LJIIJJI();
        defaultNLESingleEditorPlayerLJIIJJI.getClass();
        defaultNLESingleEditorPlayerLJIIJJI.LIZJ = r2;
        ?? r1 = new INLEPurePlayer.INLEPurePlayerInfoListener(r2) { // from class: com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer$setPlayerInfoListenerToPlayer$1
            public final Function1<Function0<Unit>, Unit> LIZ;
            public final /* synthetic */ INLEMultiEditorDataSourceAdapter LIZJ;

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                INLEPlayer iNLEPlayerLIZ;
                AbstractC2395501IjJ abstractC2395501IjJ = this.LIZIZ.LIZJ;
                if (abstractC2395501IjJ != null && (iNLEPlayerLIZ = abstractC2395501IjJ.LIZ(0)) != null) {
                    this.LIZ.invoke(new ALambdaS578S0200000_53(this.LIZIZ, iNLEPlayerLIZ, 34));
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                INLEPlayer iNLEPlayerLIZ;
                INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
                INLEMediaSession iNLEMediaSessionLJIIIZ;
                INLEMediaRuntime iNLEMediaRuntimeLJI;
                AbstractC2395501IjJ abstractC2395501IjJ = this.LIZIZ.LIZJ;
                if (abstractC2395501IjJ != null && (iNLEPlayerLIZ = abstractC2395501IjJ.LIZ(0)) != null) {
                    DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayer = this.LIZIZ;
                    AbstractC2395501IjJ abstractC2395501IjJ2 = defaultNLESingleEditorPlayer.LIZJ;
                    if (abstractC2395501IjJ2 != null && (iNLEMultiEditorMediaSession = abstractC2395501IjJ2.LIZJ) != null && (iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(0)) != null && (iNLEMediaRuntimeLJI = iNLEMediaSessionLJIIIZ.LJI()) != null) {
                        iNLEMediaRuntimeLJI.LJJJLZIJ();
                    }
                    this.LIZ.invoke(new ALambdaS578S0200000_53(defaultNLESingleEditorPlayer, iNLEPlayerLIZ, 35));
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                INLEPlayer iNLEPlayerLIZ;
                int iLJFF = this.LIZIZ.LJFF();
                AbstractC2395501IjJ abstractC2395501IjJ = this.LIZIZ.LIZJ;
                if (abstractC2395501IjJ != null && (iNLEPlayerLIZ = abstractC2395501IjJ.LIZ(0)) != null) {
                    DefaultNLESingleEditorPlayer defaultNLESingleEditorPlayer = this.LIZIZ;
                    INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = this.LIZJ;
                    synchronized (defaultNLESingleEditorPlayer.LIZIZ) {
                        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                        if (nLELoggerListener != null) {
                            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: single ins onPlayEnd, asyncVECallBack:", Boolean.valueOf(defaultNLESingleEditorPlayer.LJIIIIZZ)));
                        }
                        int i = C767510Tww.LIZ[defaultNLESingleEditorPlayer.LJI.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        this.LIZ.invoke(AFLambdaS323S0000000_25.get$arr$(98));
                                    }
                                } else {
                                    this.LIZ.invoke(new ALambdaS76S0301000_53(defaultNLESingleEditorPlayer, iNLEPlayerLIZ, iNLEMultiEditorDataSourceAdapter, iLJFF, 10));
                                }
                            } else {
                                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                                if (nLELoggerListener2 != null) {
                                    nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: loop single, asyncVECallBack: ", Boolean.valueOf(defaultNLESingleEditorPlayer.LJIIIIZZ)));
                                }
                                ALambdaS137S0201000_53 aLambdaS137S0201000_53 = new ALambdaS137S0201000_53(defaultNLESingleEditorPlayer, iLJFF, iNLEPlayerLIZ, 6);
                                if (defaultNLESingleEditorPlayer.LJIIIIZZ) {
                                    defaultNLESingleEditorPlayer.LJIIJ().LIZ(new ALambdaS881S0100000_50(aLambdaS137S0201000_53, (Function0<Unit>) 99));
                                } else {
                                    aLambdaS137S0201000_53.invoke();
                                }
                            }
                        } else {
                            this.LIZ.invoke(new ALambdaS137S0201000_53(defaultNLESingleEditorPlayer, iLJFF, iNLEPlayerLIZ, 5));
                        }
                    }
                }
            }

            {
                this.LIZJ = r2;
                this.LIZ = new ALambdaS937S0100000_53(this.LIZIZ, 52);
            }
        };
        defaultNLESingleEditorPlayerLJIIJJI.LJ = r1;
        r2.LIZ(0).LLILLIZIL(r1);
        INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver adapterDataSourceObserver2 = r2.LIZ;
        if (adapterDataSourceObserver2 != null) {
            adapterDataSourceObserver2.LIZIZ();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJ(SurfaceView surfaceView, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        LJIIJJI().LJ(surfaceView, surfaceViewFlag, textureView, textureViewFlag);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJIIIIZZ(int i, SurfaceView surfaceView, boolean z, Boolean bool, Function0<Unit> function0, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        LJIIJJI().LJIIIIZZ(i, surfaceView, z, bool, function0, surfaceViewFlag, textureView, textureViewFlag);
    }
}
