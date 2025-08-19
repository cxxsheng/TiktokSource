package dmt.av.video.editorfactory;

import X.AbstractC714940RuL;
import X.C014Z;
import X.C0S1H;
import X.C0S6L;
import X.C0SR4;
import X.C1096660eXF;
import X.C1114490f00;
import X.C1369560ldP;
import X.C1765120vvP;
import X.C1G59;
import X.C2200071Aws;
import X.C711970RpY;
import X.C712410RqG;
import X.C712550RqU;
import X.C713010RrE;
import X.C713310Rri;
import X.C714470Rta;
import X.C714480Rtb;
import X.C714510Rte;
import X.C714930RuK;
import X.C714960RuN;
import X.C714970RuO;
import X.C714990RuQ;
import X.C715010RuS;
import X.C715030RuU;
import X.C715160Ruh;
import X.C715170Rui;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C715340Ruz;
import X.HandlerC285110Azi;
import X.InterfaceC2200091Awu;
import X.InterfaceC699930RQu;
import X.InterfaceC712570RqW;
import X.InterfaceC713140RrR;
import X.InterfaceC714950RuM;
import X.InterfaceC715020RuT;
import X.InterfaceC715060RuX;
import X.InterfaceC715100Rub;
import X.InterfaceC715110Ruc;
import X.InterfaceC715120Rud;
import X.InterfaceC715140Ruf;
import X.InterfaceC718980S2b;
import X.InterfaceC730870Sew;
import Y.ACallableS9S1100000_17;
import Y.AContinuationS666S0100000_17;
import android.content.Context;
import android.util.Log;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.CutSameJNI;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.asve.editor.EditorType;
import com.ss.android.ugc.asve.editor.NLEDropFrameParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.NonComposerFilterParams;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.editeffect.timeEffect.UpdateMusicParamAction;
import com.ss.android.ugc.aweme.experiment.EffectSegmentExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.setting.edit.EditDropFrameParamsExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEUserConfig;
import com.ss.android.vesdk.filterparam.VERepeatFilterParam;
import com.ss.android.vesdk.filterparam.VESlowMotionFilterParam;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS0S0020000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS20S1201000_17;
import kotlin.jvm.internal.ALambdaS21S0100001_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public abstract class VEVideoEditor {
    public static final /* synthetic */ int LJJIIZ = 0;
    public final ScheduledExecutorService LIZ;
    public final VideoEditorConfigure LIZIZ;
    public MutableLiveData<Boolean> LIZJ;
    public MutableLiveData<C714970RuO> LIZLLL;
    public MutableLiveData<IAudioEffectParam> LJ;
    public ArrayList<EffectPointModel> LJFF;
    public C2200071Aws LJI;
    public Context LJII;
    public C0S1H LJIIIIZZ;
    public InterfaceC714950RuM LJIIIZ;
    public C714470Rta LJIIJ;
    public InterfaceC718980S2b LJIIJJI;
    public final VEVideoEditor$mFilterDefaultIntensityGetter$1 LJIIL;
    public ExecutorService LJIILIIL;
    public int LJIILJJIL;
    public HandlerC285110Azi LJIILL;
    public final InterfaceC699930RQu LJIILLIIL;
    public SurfaceView LJIIZILJ;
    public LifecycleOwner LJIJ;
    public InterfaceC730870Sew LJIJI;
    public InterfaceC715110Ruc LJIJJ;
    public InterfaceC715100Rub LJIJJLI;
    public InterfaceC715120Rud LJIL;
    public Set<String> LJJ;
    public String LJJI;
    public final int LJJIFFI;
    public C714960RuN LJJII;
    public FilterBean LJJIII;
    public float LJJIIJ;
    public MutableLiveData<C715290Ruu> LJJIIJZLJL;

    public void LJJIJIL(SurfaceView surfaceView) {
    }

    public final InterfaceC718980S2b LJIJ() {
        InterfaceC718980S2b interfaceC718980S2b = this.LJIIJJI;
        if (interfaceC718980S2b != null) {
            return interfaceC718980S2b;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final C0S1H LJIJI() {
        C0S1H c0s1h = this.LJIIIIZZ;
        if (c0s1h != null) {
            return c0s1h;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mVEEditor");
        return null;
    }

    public final int LJIJJLI() {
        if (this.LJIIIIZZ != null) {
            return LJIJI().LJJJJI();
        }
        return 0;
    }

    public final C0S1H LJJ() {
        C0S1H c0s1hLJIJI = LJIJI();
        if (c0s1hLJIJI != null) {
            return c0s1hLJIJI;
        }
        "initVEEditor not called yet".toString();
        throw new IllegalArgumentException("initVEEditor not called yet");
    }

    public final int LJIILLIIL() {
        if (this.LJIIIIZZ == null) {
            return -1;
        }
        InterfaceC699930RQu interfaceC699930RQu = this.LJIILLIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoEditor");
        sb.append("enableComposerFilter: mComposerFilterIndex = ");
        sb.append(this.LJJIFFI);
        interfaceC699930RQu.i(StringBuilderCache.release(sb));
        return this.LJJIFFI;
    }

    public final void LJJIIJ() {
        FilterBean filterBean = this.LJJIII;
        if (filterBean == null || !C1369560ldP.LJ(filterBean)) {
            return;
        }
        LJIILLIIL();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("append composer filter in composer callback, filter resId: ");
        sb.append(filterBean.getResId());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (this.LJJIIJ == -1.0f) {
            C0S6L.LIZLLL(filterBean, LJIJ(), this.LJIIL);
        }
    }

    public final C714960RuN LJIL() {
        C714960RuN c714960RuN = this.LJJII;
        if (c714960RuN == null) {
            C714960RuN c714960RuN2 = new C714960RuN();
            final ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 1413);
            final ALambdaS848S0100000_17 aLambdaS848S0100000_172 = new ALambdaS848S0100000_17(this, 1410);
            final ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 1004);
            final ALambdaS901S0100000_17 aLambdaS901S0100000_172 = new ALambdaS901S0100000_17(this, 1005);
            c714960RuN2.LIZ(new AbstractC714940RuL(aLambdaS848S0100000_17, aLambdaS848S0100000_172, aLambdaS901S0100000_17, aLambdaS901S0100000_172) { // from class: X.0RuJ
                public final Function0<C0S1H> LIZIZ;
                public final Function0<List<EffectPointModel>> LIZJ;
                public final Function1<Integer, Integer> LIZLLL;
                public final Function1<Integer, Integer> LJ;

                @Override // X.AbstractC714940RuL
                public final void LIZIZ(C714970RuO c714970RuO) {
                    List<EffectPointModel> listInvoke = this.LIZJ.invoke();
                    Function0<C0S1H> veEditorProvider = this.LIZIZ;
                    Function1<Integer, Integer> timeEffectPositionProvider = this.LJ;
                    Intrinsics.checkNotNullParameter(veEditorProvider, "veEditorProvider");
                    Intrinsics.checkNotNullParameter(timeEffectPositionProvider, "timeEffectPositionProvider");
                    if (listInvoke != null) {
                        for (EffectPointModel effectPointModel : listInvoke) {
                            if (C714970RuO.LJII(c714970RuO)) {
                                int iLJJJJI = veEditorProvider.invoke().LJJJJI();
                                int endPoint = iLJJJJI - effectPointModel.getEndPoint();
                                int startPoint = iLJJJJI - effectPointModel.getStartPoint();
                                effectPointModel.setStartPoint(endPoint);
                                effectPointModel.setEndPoint(startPoint);
                            } else if (!C714970RuO.LIZJ(c714970RuO) && !C714970RuO.LJFF(c714970RuO) && !C714970RuO.LIZIZ(c714970RuO)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("apply time effect: ");
                                sb.append(c714970RuO);
                                sb.append(" is not supported yet.");
                                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                            }
                        }
                    }
                }

                @Override // X.AbstractC714940RuL
                public final void LIZJ(C714970RuO c714970RuO) {
                    List<EffectPointModel> listInvoke = this.LIZJ.invoke();
                    Function0<C0S1H> veEditorProvider = this.LIZIZ;
                    Function1<Integer, Integer> originalPositionProvider = this.LIZLLL;
                    Intrinsics.checkNotNullParameter(veEditorProvider, "veEditorProvider");
                    Intrinsics.checkNotNullParameter(originalPositionProvider, "originalPositionProvider");
                    if (listInvoke != null) {
                        for (EffectPointModel effectPointModel : listInvoke) {
                            if (C714970RuO.LJII(c714970RuO)) {
                                int iLJJJJI = veEditorProvider.invoke().LJJJJI();
                                int endPoint = iLJJJJI - effectPointModel.getEndPoint();
                                int startPoint = iLJJJJI - effectPointModel.getStartPoint();
                                effectPointModel.setStartPoint(endPoint);
                                effectPointModel.setEndPoint(startPoint);
                            } else if (!C714970RuO.LIZJ(c714970RuO) && !C714970RuO.LJFF(c714970RuO) && !C714970RuO.LIZIZ(c714970RuO)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("remove time effect: ");
                                sb.append(c714970RuO);
                                sb.append(" is not supported yet.");
                                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(aLambdaS848S0100000_17);
                    Intrinsics.checkNotNullParameter(aLambdaS848S0100000_17, "veEditorProvider");
                    Intrinsics.checkNotNullParameter(aLambdaS848S0100000_172, "effectsProvider");
                    Intrinsics.checkNotNullParameter(aLambdaS901S0100000_17, "originalPositionProvider");
                    Intrinsics.checkNotNullParameter(aLambdaS901S0100000_172, "timeEffectPositionProvider");
                    this.LIZIZ = aLambdaS848S0100000_17;
                    this.LIZJ = aLambdaS848S0100000_172;
                    this.LIZLLL = aLambdaS901S0100000_17;
                    this.LJ = aLambdaS901S0100000_172;
                }
            });
            c714960RuN2.LIZ(new UpdateMusicParamAction(aLambdaS848S0100000_17, new ALambdaS848S0100000_17(this, 1411)));
            final ALambdaS848S0100000_17 aLambdaS848S0100000_173 = new ALambdaS848S0100000_17(this, 1412);
            c714960RuN2.LIZ(new AbstractC714940RuL(aLambdaS848S0100000_17, aLambdaS848S0100000_173) { // from class: X.0RtW
                public final Function0<MutableLiveData<IAudioEffectParam>> LIZIZ;

                @Override // X.AbstractC714940RuL
                public final void LIZIZ(C714970RuO c714970RuO) {
                    IAudioEffectParam value;
                    MutableLiveData<IAudioEffectParam> mutableLiveDataInvoke = this.LIZIZ.invoke();
                    if (mutableLiveDataInvoke == null || (value = mutableLiveDataInvoke.getValue()) == null) {
                        return;
                    }
                    int seqIn = value.getSeqIn();
                    int seqOut = value.getSeqOut();
                    int iLIZ = LIZ(c714970RuO, seqIn);
                    int iLIZ2 = LIZ(c714970RuO, seqOut);
                    value.setSeqIn(iLIZ);
                    value.setSeqOut(iLIZ2);
                    mutableLiveDataInvoke.setValue(value);
                }

                @Override // X.AbstractC714940RuL
                public final void LIZJ(C714970RuO c714970RuO) {
                    IAudioEffectParam value;
                    MutableLiveData<IAudioEffectParam> mutableLiveDataInvoke = this.LIZIZ.invoke();
                    if (mutableLiveDataInvoke == null || (value = mutableLiveDataInvoke.getValue()) == null) {
                        return;
                    }
                    int seqIn = value.getSeqIn();
                    int seqOut = value.getSeqOut();
                    int iLIZLLL = LIZLLL(c714970RuO, seqIn);
                    int iLIZLLL2 = LIZLLL(c714970RuO, seqOut);
                    value.setSeqIn(iLIZLLL);
                    value.setSeqOut(iLIZLLL2);
                    mutableLiveDataInvoke.setValue(value);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(aLambdaS848S0100000_17);
                    Intrinsics.checkNotNullParameter(aLambdaS848S0100000_17, "veEditorProvider");
                    Intrinsics.checkNotNullParameter(aLambdaS848S0100000_173, "audioEffectProvider");
                    this.LIZIZ = aLambdaS848S0100000_173;
                }
            });
            this.LJJII = c714960RuN2;
            return c714960RuN2;
        }
        return c714960RuN;
    }

    public NLEEditor LJFF(InterfaceC714950RuM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new NLEEditor();
    }

    public final void LJJI(NLEModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LJIJI().LJJJJL(model);
    }

    public static NLETrack LJIJJ(C712410RqG c712410RqG) {
        NLETrack nLETrackLJIIIIZZ = c712410RqG.LJIIIIZZ(new ALambdaS901S0100000_17(c712410RqG, 1001));
        if (nLETrackLJIIIIZZ != null && NLETrackMV.LJLJJLL(nLETrackLJIIIIZZ) == null) {
            return nLETrackLJIIIIZZ;
        }
        return null;
    }

    public final void LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Task.callInBackground(new ACallableS9S1100000_17(this, path, 2)).continueWith(new AContinuationS666S0100000_17(this, 5));
    }

    public boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C715310Ruw.LIZIZ(this, "veEditor#changeMusic", LJIJI(), new ALambdaS490S0200000_17(this, params, 474));
        return false;
    }

    public void LJIIJJI(VEVolumeChangeOp op) {
        Intrinsics.checkNotNullParameter(op, "op");
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(op, this, 475));
    }

    public final void LJIIL(C714480Rtb op) {
        Intrinsics.checkNotNullParameter(op, "op");
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(this, op, 476));
    }

    public final void LJIILJJIL(FilterBean filterBean) {
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS901S0100000_17(filterBean, 1000));
    }

    public void LJIILL(C714510Rte op) {
        Intrinsics.checkNotNullParameter(op, "op");
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(this, op, 477));
    }

    public final void LJJIJ(Map<Integer, MutableLiveData<String>> callbackData) {
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        C715310Ruw.LIZIZ(this, "setEffectMessageCenterCallback", LJIJI(), new ALambdaS901S0100000_17(callbackData, (Map<Integer, MutableLiveData<String>>) 1002));
    }

    public final void LJJIJIIJIL(C715170Rui param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS901S0100000_17(param, 1003));
    }

    public final void LJJIJL(String effectPath) {
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        if (this.LJIIIIZZ == null) {
            return;
        }
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS68S1000000_17(effectPath, 18));
    }

    public final void LJI(C715160Ruh newOp) {
        Intrinsics.checkNotNullParameter(newOp, "newOp");
        String str = newOp.LIZ;
        if (Intrinsics.areEqual(str, "apply")) {
            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(newOp, this, 473));
        } else {
            if (!Intrinsics.areEqual(str, "clear")) {
                return;
            }
            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS901S0100000_17(this, 999));
        }
    }

    public final float LJIIZILJ(String filterPath) {
        Intrinsics.checkNotNullParameter(filterPath, "filterPath");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        if (this.LJIIIIZZ != null) {
            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS142S1100000_17(floatRef, filterPath, 69));
        }
        return floatRef.element;
    }

    public static EffectPointModel LJ(C713310Rri c713310Rri) {
        EffectPointModel effectPointModel = new EffectPointModel();
        effectPointModel.setType(1);
        effectPointModel.setSelectedColor(c713310Rri.LJIIIIZZ);
        effectPointModel.setResDir(c713310Rri.LJIIJ);
        effectPointModel.setKey(c713310Rri.LJIIJJI);
        effectPointModel.setFromEnd(c713310Rri.LJII);
        effectPointModel.setStartPoint((int) c713310Rri.LIZJ);
        effectPointModel.setUiStartPoint((int) c713310Rri.LJ);
        effectPointModel.setUiEndPoint((int) c713310Rri.LJFF);
        effectPointModel.setName(c713310Rri.LJIIL);
        effectPointModel.setDuration(c713310Rri.LJIILIIL);
        effectPointModel.setCategory(c713310Rri.LJIILJJIL);
        effectPointModel.setExtra(c713310Rri.LJIILL);
        effectPointModel.setAdjustParams(null);
        effectPointModel.setIsNewEngineEffect(c713310Rri.LJIILLIIL);
        return effectPointModel;
    }

    public final void LJIIIIZZ(C715290Ruu op) {
        VEEditor.SEEK_MODE seek_mode;
        int iLLIZLLLIL;
        Intrinsics.checkNotNullParameter(op, "op");
        int i = op.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        return;
                    } else {
                        seek_mode = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
                    }
                } else {
                    seek_mode = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing;
                }
                if (op.LIZJ == null) {
                    iLLIZLLLIL = LJIJI().LJJJJZ((int) op.LIZIZ, seek_mode);
                } else {
                    iLLIZLLLIL = LJIJI().LLIZLLLIL((int) op.LIZIZ, seek_mode, op.LIZJ);
                }
                if (iLLIZLLLIL == 0) {
                    return;
                }
                InterfaceC699930RQu interfaceC699930RQu = this.LJIILLIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Seek failed. ret = ");
                sb.append(iLLIZLLLIL);
                sb.append(" See logs for more details.");
                interfaceC699930RQu.d(StringBuilderCache.release(sb));
                return;
            }
            C2200071Aws c2200071Aws = this.LJI;
            if (c2200071Aws == null) {
                return;
            }
            c2200071Aws.LIZJ(true, false);
            return;
        }
        C2200071Aws c2200071Aws2 = this.LJI;
        if (c2200071Aws2 == null) {
            return;
        }
        if (c2200071Aws2.d) {
            c2200071Aws2.LIZJ(false, false);
        } else {
            c2200071Aws2.LIZ();
        }
    }

    public void LJJIII(boolean z) {
        InterfaceC714950RuM interfaceC714950RuM = this.LJIIIZ;
        LJJIIZI(interfaceC714950RuM);
        LJIJI().LJIIL(true);
        if ((this.LJIIZILJ != null || (interfaceC714950RuM != null && interfaceC714950RuM.getVeAudioEffectParam() != null)) && z) {
            if (this.LIZIZ.LIZLLL) {
                ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = this.LJIILIIL;
                if (executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor == null) {
                    executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                    this.LJIILIIL = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
                    Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "also(...)");
                }
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.submit(new Runnable() { // from class: X.0Rrj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIJI().prepare();
                    }
                });
                return;
            }
            LJIJI().prepare();
        }
    }

    public void LJJIIZI(InterfaceC714950RuM interfaceC714950RuM) {
        boolean z;
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (interfaceC714950RuM != null) {
            boolean z2 = true;
            if (interfaceC714950RuM.getCanvasWidth() > 0 && interfaceC714950RuM.getCanvasHeight() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!interfaceC714950RuM.isCanvasVEEditorType() && !LJIJI().LLIIJLIL()) {
                z2 = false;
            }
            if (this.LJIIZILJ != null && z && !z2) {
                LJIJI().LLIFFJFJJ(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                LJIJI().LLILLL(interfaceC714950RuM.getCanvasWidth(), interfaceC714950RuM.getCanvasHeight());
            }
        }
    }

    public final void LIZJ(C713310Rri op) {
        String str;
        Intrinsics.checkNotNullParameter(op, "op");
        if (this.LJFF == null) {
            this.LJFF = new ArrayList<>();
        }
        ArrayList<EffectPointModel> arrayList = this.LJFF;
        if (arrayList == null) {
            return;
        }
        String[] strArr = op.LIZIZ;
        int i = 0;
        if (strArr == null || strArr.length == 0) {
            str = "";
        } else {
            str = op.LIZIZ[0];
        }
        int i2 = op.LJI;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 5) {
                        if (i2 != 10) {
                            if (i2 != 7) {
                                if (i2 != 8) {
                                    return;
                                }
                            }
                        }
                        Iterator<EffectPointModel> it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next().getUuid(), str)) {
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.get(i).setStartPoint((int) op.LIZJ);
                                    arrayList.get(i).setUiStartPoint((int) op.LJ);
                                    arrayList.get(i).setEndPoint((int) op.LIZLLL);
                                    arrayList.get(i).setUiEndPoint((int) op.LJFF);
                                    return;
                                }
                                return;
                            }
                            i++;
                        }
                        return;
                    }
                    LJJIJLIJ(op, arrayList);
                    return;
                }
                Iterator<EffectPointModel> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next().getUuid(), str)) {
                        if (i >= 0 && i < arrayList.size()) {
                            arrayList.remove(i);
                            return;
                        }
                        return;
                    }
                    i++;
                }
                return;
            }
            if (arrayList.isEmpty()) {
                return;
            }
            EffectPointModel effectPointModel = arrayList.get(arrayList.size() - 1);
            Intrinsics.checkNotNullExpressionValue(effectPointModel, "get(...)");
            EffectPointModel effectPointModel2 = effectPointModel;
            effectPointModel2.setEndPoint((int) op.LIZJ);
            effectPointModel2.setUiEndPoint((int) op.LJFF);
            return;
        }
        String[] strArr2 = op.LIZIZ;
        if (strArr2 != null && strArr2.length != 0) {
            EffectPointModel effectPointModelLJ = LJ(op);
            C715310Ruw.LIZJ(this, "", new ALambdaS542S0200000_17(effectPointModelLJ, op, 140));
            arrayList.add(effectPointModelLJ);
        }
    }

    public final void LIZLLL(C713010RrE c713010RrE) {
        String str;
        String str2;
        if (c713010RrE == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (c713010RrE.LIZ) {
            str = "open";
        } else {
            str = "close";
        }
        sb.append(str);
        sb.append(" auto enhance, type: ");
        sb.append(c713010RrE.LIZIZ);
        sb.append(", use lens hdr model: ");
        sb.append(c713010RrE.LIZLLL);
        StringBuilderCache.release(sb);
        int i = c713010RrE.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                switch (i) {
                    case 20001:
                    case 20002:
                    case 20003:
                    case 20004:
                        if (c713010RrE.LJFF.LIZIZ && c713010RrE.LIZIZ >= 0) {
                            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(c713010RrE, this, 472));
                            break;
                        } else {
                            C1765120vvP.LIZ("VEVideoEditor", "Model acquisition error, not available");
                            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS901S0100000_17(c713010RrE, 998));
                            break;
                        }
                        break;
                    default:
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Draw frame failed，current type = ");
                        sb2.append(c713010RrE.LIZIZ);
                        C1765120vvP.LIZ("HDREnhance", StringBuilderCache.release(sb2));
                        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS901S0100000_17(c713010RrE, 998));
                        break;
                }
                return;
            }
            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS901S0100000_17(c713010RrE, 998));
            return;
        }
        boolean z = c713010RrE.LIZ;
        boolean z2 = c713010RrE.LIZJ;
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS0S0020000_17(z2, z, 1));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("apply light enhance ");
        sb3.append(z);
        if (z2) {
            str2 = "is";
        } else {
            str2 = "is not";
        }
        sb3.append(str2);
        sb3.append(" preview");
        StringBuilderCache.release(sb3);
    }

    public final String LJII(FilterBean filterBean, String str) {
        if (filterBean != null) {
            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS142S1100000_17(this, str, 68));
            return this.LJJI;
        }
        return null;
    }

    public final void LJIIIZ(FilterBean filterBean, boolean z) {
        float fLIZLLL;
        if (filterBean == null) {
            return;
        }
        if (z) {
            fLIZLLL = C0S6L.LIZLLL(filterBean, LJIJ(), this.LJIIL);
            if (fLIZLLL == -1.0f) {
                fLIZLLL = 0.8f;
            }
        } else {
            fLIZLLL = 1.0f;
        }
        LJJIJIIJI(filterBean, z, fLIZLLL);
    }

    public final void LJJIIJZLJL(C713310Rri c713310Rri, ArrayList<EffectPointModel> arrayList) {
        String str;
        int[] iArr = c713310Rri.LIZ;
        if (iArr != null) {
            int length = iArr.length;
        }
        String[] strArr = c713310Rri.LIZIZ;
        if (strArr != null && strArr.length != 0) {
            str = c713310Rri.LIZIZ[0];
        } else {
            str = "";
        }
        LJJIIZ(str, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [dmt.av.video.editorfactory.VEVideoEditor$mFilterDefaultIntensityGetter$1] */
    public VEVideoEditor(VideoEditorConfigure videoEditorConfigure, ScheduledExecutorService scheduledExecutorService) {
        this.LIZ = scheduledExecutorService;
        this.LIZIZ = videoEditorConfigure == null ? new VideoEditorConfigure() : videoEditorConfigure;
        new ArrayList();
        new ArrayList();
        this.LJIIL = new InterfaceC713140RrR() { // from class: dmt.av.video.editorfactory.VEVideoEditor$mFilterDefaultIntensityGetter$1
            @Override // X.InterfaceC713140RrR
            public final float LIZ(FilterBean filterBean) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                Ref.FloatRef floatRef = new Ref.FloatRef();
                float fLIZLLL = C1369560ldP.LIZLLL(filterBean);
                floatRef.element = fLIZLLL;
                if (fLIZLLL == 0.0f) {
                    VEVideoEditor vEVideoEditor = this.LIZ;
                    if (vEVideoEditor.LJIIIIZZ != null) {
                        C715310Ruw.LIZIZ(vEVideoEditor, "", vEVideoEditor.LJIJI(), new ALambdaS490S0200000_17(floatRef, filterBean, 478));
                    }
                }
                return floatRef.element;
            }
        };
        this.LJIILLIIL = CukaieManifest.LJFF();
        this.LJJIFFI = -1;
        this.LJJIIJ = -1.0f;
    }

    public void LJJIFFI(String str, boolean z) {
        LJIJI().LLFII(str);
        LJIJI().LJLJI();
        if (z) {
            C715310Ruw.LIZIZ(this, "", LJIJI(), AFLambdaS373S0000000_17.get$arr$(365));
        }
    }

    public final void LJJIIZ(String str, ArrayList arrayList) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Intrinsics.checkNotNull(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS20S1201000_17(str, (String) arrayList, (ArrayList<EffectPointModel>) i, (int) atomicBoolean, (AtomicBoolean) 2));
            if (atomicBoolean.get()) {
                return;
            }
        }
    }

    public final void LJJIJLIJ(C713310Rri c713310Rri, ArrayList<EffectPointModel> arrayList) {
        EffectPointModel effectPointModel = new EffectPointModel();
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS240S0300000_17(c713310Rri, this, effectPointModel, 262));
        effectPointModel.setType(3);
        effectPointModel.setSelectedColor(c713310Rri.LJIIIIZZ);
        effectPointModel.setResDir(c713310Rri.LJIIJ);
        effectPointModel.setKey(c713310Rri.LJIIJJI);
        effectPointModel.setFromEnd(c713310Rri.LJII);
        effectPointModel.setStartPoint((int) c713310Rri.LIZJ);
        effectPointModel.setEndPoint((int) c713310Rri.LIZLLL);
        effectPointModel.setUiStartPoint((int) c713310Rri.LJ);
        effectPointModel.setUiEndPoint((int) c713310Rri.LJFF);
        effectPointModel.setName(c713310Rri.LJIIL);
        effectPointModel.setCategory(c713310Rri.LJIILJJIL);
        effectPointModel.setExtra(c713310Rri.LJIILL);
        effectPointModel.setAdjustParams(null);
        effectPointModel.setIsNewEngineEffect(c713310Rri.LJIILLIIL);
        arrayList.add(effectPointModel);
    }

    public final void LJJIJIIJI(final FilterBean filterBean, final boolean z, final float f) {
        if (filterBean == null) {
            return;
        }
        if (C1369560ldP.LJ(filterBean)) {
            LJIILLIIL();
            C715310Ruw.LIZIZ(this, "setFilter", LJIJI(), new ALambdaS21S0100001_17(filterBean, f, 5));
            this.LJJIII = filterBean;
            this.LJJIIJ = f;
            return;
        }
        C715310Ruw.LIZIZ(this, "setFilter without composer", LJIJI(), new Function1<C712410RqG, Unit>() { // from class: dmt.av.video.editorfactory.VEVideoEditor$setFilter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                C712410RqG editorPro = c712410RqG;
                Intrinsics.checkNotNullParameter(editorPro, "editorPro");
                if (editorPro.LJ().getColorFilter() != null) {
                    editorPro.LJ().LJJIJIIJI(null);
                }
                NonComposerFilterParams nonComposerFilterParams = new NonComposerFilterParams(NonComposerFilterParams.Type.COLOR_NO_COMPOSER);
                nonComposerFilterParams.LIZIZ = filterBean.getFilterFolder();
                boolean z2 = z;
                if (z2) {
                    nonComposerFilterParams.LIZJ = f;
                } else {
                    nonComposerFilterParams.LIZJ = 1.0f;
                }
                nonComposerFilterParams.LIZLLL = z2;
                filterBean.getResId();
                editorPro.LJI().LJJIII(nonComposerFilterParams);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIILIIL(C714970RuO c714970RuO, C714970RuO c714970RuO2, InterfaceC712570RqW effectManager) {
        boolean z;
        C2200071Aws c2200071Aws;
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        C2200071Aws c2200071Aws2 = this.LJI;
        if (c2200071Aws2 != null) {
            z = c2200071Aws2.d;
            if (!z) {
                c2200071Aws2.LIZJ(true, false);
            }
        } else {
            z = false;
        }
        LJIL().LIZJ(c714970RuO);
        MutableLiveData<Boolean> mutableLiveData = this.LIZJ;
        if (c714970RuO != null) {
            if (C714970RuO.LJII(c714970RuO)) {
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(Boolean.FALSE);
                }
                effectManager.LJJLIIIJLJLI(false);
            } else if (C714970RuO.LIZJ(c714970RuO) || C714970RuO.LJFF(c714970RuO)) {
                effectManager.LJJJI();
            }
        }
        if (C714970RuO.LJII(c714970RuO2)) {
            MutableLiveData<Boolean> mutableLiveData2 = this.LIZJ;
            if (mutableLiveData2 != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            effectManager.LJJLIIIJLJLI(true);
        } else if (C714970RuO.LIZJ(c714970RuO2)) {
            if (c714970RuO2 != null) {
                int i = (int) c714970RuO2.b;
                int iMin = (int) (Math.min(LJIJJLI(), c714970RuO2.c) - c714970RuO2.b);
                new VERepeatFilterParam();
                VEEditor.TIME_MODE.EDITOR_SLOMO_MODE.ordinal();
                C711970RpY c711970RpY = new C711970RpY();
                c711970RpY.LIZLLL = "2";
                c711970RpY.LIZJ = i;
                c711970RpY.LIZIZ = 2;
                c711970RpY.LJ = 3;
                c711970RpY.LJFF = iMin;
                c714970RuO2.e = effectManager.LJJJJLL(c711970RpY);
                MutableLiveData<C714970RuO> mutableLiveData3 = this.LIZLLL;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.setValue(c714970RuO2);
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        } else if (C714970RuO.LJFF(c714970RuO2)) {
            if (c714970RuO2 != null) {
                int i2 = (int) c714970RuO2.b;
                int iMin2 = (int) (Math.min(LJIJJLI(), c714970RuO2.c) - c714970RuO2.b);
                new VESlowMotionFilterParam();
                VEEditor.TIME_MODE.EDITOR_SLOMO_MODE.ordinal();
                C711970RpY c711970RpY2 = new C711970RpY();
                c711970RpY2.LIZLLL = "3";
                c711970RpY2.LIZJ = i2;
                c711970RpY2.LIZIZ = 3;
                c711970RpY2.LJI = iMin2;
                c711970RpY2.LJII = 0.5f;
                c714970RuO2.e = effectManager.LJJJJLL(c711970RpY2);
                MutableLiveData<C714970RuO> mutableLiveData4 = this.LIZLLL;
                if (mutableLiveData4 != null) {
                    mutableLiveData4.setValue(c714970RuO2);
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        LJIL().LIZIZ(c714970RuO2);
        if (!z && (c2200071Aws = this.LJI) != null) {
            c2200071Aws.LIZJ(false, false);
        }
    }

    public int LJJII(Context context, final InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        VEUserConfig vEUserConfig;
        C0S1H aSVEEditor;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJII = context;
        this.LJIIIZ = params;
        this.LJIIZILJ = surfaceView;
        this.LJIJ = lifecycleOwner;
        EditorType editorType = EditorType.NLEEditorType;
        InterfaceC715060RuX interfaceC715060RuX = null;
        if (params.getNeedVEUserConfig()) {
            vEUserConfig = C1096660eXF.LIZ();
        } else {
            vEUserConfig = null;
        }
        this.LIZIZ.getClass();
        if (params.getLoadImageOptimizeByVEUserConfig()) {
            if (vEUserConfig == null) {
                vEUserConfig = new VEUserConfig();
            }
            VEUserConfig.ConfigID configID = VEUserConfig.ConfigID.ConfigID_UseImageAllocator;
            Boolean bool = Boolean.TRUE;
            vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(configID, bool));
            vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_LoadImageOptimize, bool));
        }
        if (params.getLoadMixImageOptimizeByVEUserConfig()) {
            if (vEUserConfig == null) {
                vEUserConfig = new VEUserConfig();
            }
            vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_LoadImageOptimize, Boolean.TRUE));
        }
        C714990RuQ.LIZJ = params.getNeedTemplateExtra();
        InterfaceC715060RuX interfaceC715060RuX2 = C715030RuU.LIZ;
        if (interfaceC715060RuX2 != null) {
            interfaceC715060RuX = interfaceC715060RuX2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        InterfaceC715020RuT interfaceC715020RuT = ((C715010RuS) interfaceC715060RuX).LIZ;
        String workspace = params.getWorkspace();
        long editorHandler = params.getEditorHandler();
        boolean useVEPublic = params.getUseVEPublic();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        C714930RuK c714930RuK = new C714930RuK(editorType, workspace, editorHandler, vEUserConfig, useVEPublic);
        interfaceC715020RuT.getClass();
        C0SR4 c0sr4 = C0SR4.LIZIZ;
        C1G59.LIZJ(c0sr4, "NLE QASNLEEditor1");
        InterfaceC715140Ruf interfaceC715140Ruf = new InterfaceC715140Ruf() { // from class: X.0Ruq
            @Override // X.InterfaceC715140Ruf
            public final void LIZ(C0S1H editor, float f, float f2) {
                Intrinsics.checkNotNullParameter(editor, "editor");
                InterfaceC715270Rus interfaceC715270RusLJJL = editor.LJJL();
                Intrinsics.checkNotNullParameter(interfaceC715270RusLJJL, "<this>");
                if (interfaceC715270RusLJJL instanceof C715260Rur) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL = ((C715260Rur) interfaceC715270RusLJJL).LIZ.invoke().LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (it.hasNext()) {
                        NLETrack next = it.next();
                        NLETrack nLETrack = next;
                        Intrinsics.checkNotNull(nLETrack);
                        if (Intrinsics.areEqual(C712030Rpe.LIZJ(nLETrack), "cutsame")) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        InterfaceC715270Rus interfaceC715270RusLJJL2 = editor.LJJL();
                        Intrinsics.checkNotNullParameter(interfaceC715270RusLJJL2, "<this>");
                        if (interfaceC715270RusLJJL2 instanceof C715260Rur) {
                            NLEModel nLEModelInvoke = ((C715260Rur) interfaceC715270RusLJJL2).LIZ.invoke();
                            CutSameJNI.CutSameConsumer_updateRelativeSizeWhileGlobalCanvasChanged(NLEModel.LJJJJL(nLEModelInvoke), nLEModelInvoke, f, f2);
                            return;
                        } else {
                            "this must be NLEEditor Data Model".toString();
                            throw new IllegalArgumentException("this must be NLEEditor Data Model");
                        }
                    }
                    return;
                }
                "this must be NLEEditor Data Model".toString();
                throw new IllegalArgumentException("this must be NLEEditor Data Model");
            }
        };
        boolean z = true;
        C714990RuQ.LIZ = true;
        NLEDropFrameParams nLEDropFrameParams = (NLEDropFrameParams) EditDropFrameParamsExp.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(nLEDropFrameParams, "<set-?>");
        C714990RuQ.LIZIZ = nLEDropFrameParams;
        C714990RuQ.LIZLLL = ABManager.getInstance().getBooleanValue(true, "edit_nle_enable_get_state_lock", 31744, true);
        C714990RuQ.LJ = C014Z.LIZ();
        C714990RuQ.LJFF = false;
        if (c714930RuK.LIZ != editorType) {
            z = false;
        }
        boolean zBooleanValue = ((Boolean) EffectSegmentExperiment.LIZ.getValue()).booleanValue();
        if (surfaceView == null) {
            if (z) {
                C1G59.LIZJ(c0sr4, "NLE QASNLEEditor1");
                C1G59.LIZJ(c0sr4, "NLE QASNLEEditor Public");
                aSVEEditor = new C1114490f00(c714930RuK.LIZIZ, null, interfaceC715140Ruf, c714930RuK.LIZLLL, true, zBooleanValue);
            } else {
                C1G59.LIZJ(c0sr4, "NLE QVEEditor1");
                if (c714930RuK.LIZLLL != null) {
                    String str = c714930RuK.LIZIZ;
                    VEUserConfig vEUserConfig2 = c714930RuK.LIZLLL;
                    Intrinsics.checkNotNull(vEUserConfig2);
                    aSVEEditor = new ASVEEditor(str, vEUserConfig2);
                } else {
                    aSVEEditor = new ASVEEditor(c714930RuK.LIZIZ);
                }
            }
        } else if (c714930RuK.LIZJ > 0) {
            if (z) {
                C1G59.LIZJ(c0sr4, "NLE QASNLEEditor2");
                C1G59.LIZJ(c0sr4, "NLE QASNLEEditor Public");
                aSVEEditor = new C1114490f00(c714930RuK.LIZIZ, surfaceView, interfaceC715140Ruf, c714930RuK.LIZLLL, true, zBooleanValue);
            } else {
                C1G59.LIZJ(c0sr4, "NLE QVEEditor2");
                String workspace2 = c714930RuK.LIZIZ;
                long j = c714930RuK.LIZJ;
                Intrinsics.checkNotNullParameter(workspace2, "workspace");
                aSVEEditor = new ASVEEditor(new VEEditor(workspace2, surfaceView, j), new C715340Ruz(workspace2, surfaceView));
            }
        } else if (z) {
            C1G59.LIZJ(c0sr4, "NLE QASNLEEditor3");
            C1G59.LIZJ(c0sr4, "NLE QASNLEEditor Public");
            aSVEEditor = new C1114490f00(c714930RuK.LIZIZ, surfaceView, interfaceC715140Ruf, c714930RuK.LIZLLL, true, zBooleanValue);
        } else {
            C1G59.LIZJ(c0sr4, "NLE QVEEditor3");
            if (c714930RuK.LIZLLL != null) {
                String workSpace = c714930RuK.LIZIZ;
                VEUserConfig config = c714930RuK.LIZLLL;
                Intrinsics.checkNotNull(config);
                Intrinsics.checkNotNullParameter(workSpace, "workSpace");
                Intrinsics.checkNotNullParameter(config, "config");
                aSVEEditor = new ASVEEditor(new VEEditor(workSpace, surfaceView, config), new C715340Ruz(workSpace, surfaceView));
            } else {
                aSVEEditor = new ASVEEditor(c714930RuK.LIZIZ, surfaceView);
            }
        }
        this.LJIIIIZZ = aSVEEditor;
        if (this.LJIIZILJ != null) {
            if (params.getEditorHandler() > 0) {
                LJIJI().LLFZ(false);
                LJIJI().LJIJJLI(0);
            }
            C2200071Aws c2200071Aws = new C2200071Aws(this.LJII, this.LJIIZILJ, this.LJIJ, LJIJI(), params.getEnableAutoStart());
            this.LJI = c2200071Aws;
            c2200071Aws.k = new InterfaceC2200091Awu() { // from class: X.0RuR
                @Override // X.InterfaceC2200091Awu
                public final boolean LJIILLIIL() {
                    return false;
                }

                @Override // X.InterfaceC2200091Awu
                public final boolean LJLZ() {
                    return false;
                }

                @Override // X.InterfaceC2200091Awu
                public final boolean LJJZZI() {
                    return params.getInterceptAutoPlay();
                }
            };
            SurfaceView surfaceView2 = this.LJIIZILJ;
            Intrinsics.checkNotNull(surfaceView2);
            LJJIJIL(surfaceView2);
            if (this.LJIJI != null) {
                C0S1H c0s1hLJIJI = LJIJI();
                InterfaceC730870Sew interfaceC730870Sew = this.LJIJI;
                Intrinsics.checkNotNull(interfaceC730870Sew);
                c0s1hLJIJI.LJJIL(interfaceC730870Sew);
            }
        }
        this.LJIILLIIL.d("yarkey mVEEditor create");
        this.LJIILLIIL.d(Log.getStackTraceString(new Throwable()));
        LJIJI().LLIIII();
        if (this.LJIJJ != null) {
            LJIJI().LJJJI(new VECommonCallback() { // from class: X.0RuZ
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j2) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j2);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str2) {
                    if (i == 4116) {
                        InterfaceC715110Ruc interfaceC715110Ruc = this.LIZ.LJIJJ;
                        Intrinsics.checkNotNull(interfaceC715110Ruc);
                        interfaceC715110Ruc.LIZ();
                    }
                }
            });
        }
        final InterfaceC715100Rub interfaceC715100Rub = this.LJIJJLI;
        if (interfaceC715100Rub != null) {
            LJIJI().LJJJI(new VECommonCallback() { // from class: X.0Rua
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j2) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j2);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str2) {
                    InterfaceC715100Rub interfaceC715100Rub2 = interfaceC715100Rub;
                    Intrinsics.checkNotNullParameter(interfaceC715100Rub2, "<this>");
                    if (i == 4122) {
                        interfaceC715100Rub2.LIZIZ(f);
                        return;
                    }
                    if (i == 4162) {
                        interfaceC715100Rub2.LIZ(f);
                    } else if (i == 4163) {
                        interfaceC715100Rub2.LIZLLL((int) f);
                    } else {
                        if (i != 4164) {
                            return;
                        }
                        interfaceC715100Rub2.LIZJ((int) f);
                    }
                }
            });
        }
        final InterfaceC715120Rud interfaceC715120Rud = this.LJIL;
        if (interfaceC715120Rud != null) {
            this.LJJ = new LinkedHashSet();
            LJIJI().LJJJI(new VECommonCallback() { // from class: X.0RuY
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j2) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j2);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str2) {
                    VEVideoEditor vEVideoEditor;
                    Set<String> set;
                    if (i == 4197 && (set = (vEVideoEditor = this.LIZ).LJJ) != null) {
                        InterfaceC715120Rud interfaceC715120Rud2 = interfaceC715120Rud;
                        if (!set.contains(str2)) {
                            set.add(str2);
                            Intrinsics.checkNotNull(vEVideoEditor.LJJ);
                            interfaceC715120Rud2.LIZ(i2, (int) f, r0.size() - 1);
                        }
                    }
                }
            });
        }
        LJIJI().LJIILIIL(params.getFps());
        if (params.getPreviewHeight() > 0 && params.getPreviewWidth() > 0) {
            LJIJI().LLILIL(params.getPreviewWidth(), params.getPreviewHeight());
            return -1;
        }
        return -1;
    }

    public static void LIZ(String trackUuid, double d, double d2, double d3, C712410RqG editorPro) {
        Intrinsics.checkNotNullParameter(trackUuid, "trackUuid");
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        C712550RqU c712550RqU = new C712550RqU(NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER());
        c712550RqU.LJII = Double.valueOf(d3);
        c712550RqU.LJIIIIZZ = Double.valueOf(d2);
        c712550RqU.LJIIIZ = Double.valueOf(d);
        editorPro.LJFF().LJJJJJL(trackUuid, c712550RqU);
    }
}
