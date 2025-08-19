package com.ss.android.vesdk;

import X.AbstractC1762910vrq;
import X.C1759740vmj;
import X.C1762350vqw;
import X.C1762550vrG;
import X.C1762560vrH;
import X.C1762570vrI;
import X.C1762580vrJ;
import X.C1762610vrM;
import X.C1765120vvP;
import X.C1765520vw3;
import X.InterfaceC1762840vrj;
import X.InterfaceC1763560vst;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ttve.nativePort.TEEffectInterface;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.effect.IEffect;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.gesture.VEGesture;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VEEffect implements IEffect, MessageCenter.Listener {
    public static final String k = VEEffect.class.getSimpleName();
    public static final Map<String, Class> l;
    public final TEEffectInterface a;
    public MessageCenter.Listener b;
    public List<InterfaceC1762840vrj> c;
    public final Map<Integer, Integer[]> d;
    public final Set<Integer> e;
    public final Map<Integer, Pair<VEBaseAlgorithmParam, Integer>> f;
    public Map<Integer, Pair<VEBaseFilterParam, Integer>> g;
    public int[] h;
    public List<InterfaceC1763560vst> i;
    public int j;

    /* loaded from: classes13.dex */
    public enum TEEffectEngineType {
        normal,
        amazing
    }

    public enum TEEffectScene {
        faceInfo,
        skeleton
    }

    public enum TEFlagType {
        faceInfo,
        faceExtFlag,
        detectListenerFlag,
        smartBeautyFlag,
        arSlamBitmap,
        arSlamContent,
        landMarkDetectFlag,
        stickerRequestFlag,
        effectAlgorithmInfo,
        skeletonDetectFlag,
        arSlamLimit
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final void unregBachAlgorithmCallback() {
        this.a.unregBachAlgorithmCallback();
    }

    static {
        HashMap map = new HashMap();
        l = map;
        map.put("filter in time offset", Integer.class);
    }

    public static boolean LIZJ() {
        return VEConfigCenter.getInstance().getValue("ve_enable_recorder_simply_project", false).booleanValue();
    }

    public final void LJFF() {
        this.a.setEffectAlgorithmInfoCallback(null);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", TEFlagType.effectAlgorithmInfo.ordinal());
        tEBundleObtain.setInt("flag", 0);
        this.a.callEffectInterface(tEBundleObtain);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final VEPreloadNodesResult getPreloadNodesResult() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 62);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        VEPreloadNodesResult vEPreloadNodesResult = new VEPreloadNodesResult();
        if (this.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) == 0) {
            tEBundleObtain2.getLong("nodeNum");
            vEPreloadNodesResult.LIZ = tEBundleObtain2.getIntArray("effectIds");
            vEPreloadNodesResult.LIZIZ = tEBundleObtain2.getStringArray("paths");
        }
        return vEPreloadNodesResult;
    }

    public final void LJI() {
        ((CopyOnWriteArrayList) this.c).clear();
        Set<Integer> set = this.e;
        TEEffectScene tEEffectScene = TEEffectScene.faceInfo;
        ((HashSet) set).remove(Integer.valueOf(tEEffectScene.ordinal()));
        Integer[] numArr = (Integer[]) ((HashMap) this.d).get(Integer.valueOf(tEEffectScene.ordinal()));
        for (int i = 0; i < numArr.length; i++) {
            int[] iArr = this.h;
            int iIntValue = numArr[i].intValue();
            int i2 = iArr[iIntValue] - 1;
            iArr[iIntValue] = i2;
            if (i2 == 0) {
                Pair pair = (Pair) ((HashMap) this.f).get(numArr[i]);
                String str = k;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove track algorithm = ");
                sb.append(((VEBaseAlgorithmParam) pair.first).getAlgorithmName());
                C1765120vvP.LIZ(str, StringBuilderCache.release(sb));
                removeTrackAlgorithm(((Integer) pair.second).intValue());
                ((HashMap) this.f).remove(numArr[i]);
            }
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 10);
        tEBundleObtain.setInt("FlagType", TEFlagType.faceInfo.ordinal());
        tEBundleObtain.setInt("flag", 0);
        this.a.callEffectInterface(tEBundleObtain);
        this.a.setFaceInfoCallback(null);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int removeTrackAlgorithm(int i) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 8);
        tEBundleObtain.setInt("AlgorithmIndex", i);
        this.a.callEffectInterface(tEBundleObtain);
        return 0;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final void setARCoreParam(VEARCoreParam vEARCoreParam) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setBool("isEnableARCore", vEARCoreParam.isEnableARCore());
        tEBundleObtain.setInt("effectInterfaceName", 48);
        this.a.callEffectInterface(tEBundleObtain);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final void regBachAlgorithmCallback(List<VEBachAlgorithmCallback> list) {
        this.a.regBachAlgorithmCallback(list);
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 49);
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = list.get(i).LIZ.ordinal();
        }
        tEBundleObtain.setIntArray("CallbackTypes", iArr);
        this.a.callEffectInterface(tEBundleObtain);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int removeTrackFilter(int i) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 2);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("FilterIndex", i);
        return this.a.callEffectInterface(tEBundleObtain);
    }

    public VEEffect(TEEffectInterface tEEffectInterface) {
        HashMap map = new HashMap();
        this.d = map;
        this.e = new HashSet();
        this.f = new HashMap();
        this.j = 0;
        this.a = tEEffectInterface;
        map.put(Integer.valueOf(TEEffectScene.faceInfo.ordinal()), new Integer[]{0, 1, 2});
        map.put(Integer.valueOf(TEEffectScene.skeleton.ordinal()), new Integer[]{0, 3});
        this.h = new int[32];
        int i = 0;
        do {
            this.h[i] = 0;
            i++;
        } while (i < 32);
        MessageCenter.addListener(this);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int cancelPreloadNodes(List<VEPreloadNodeParam> list) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 61);
        tEBundleObtain.setInt("nodeSize", list.size());
        long[] jArr = new long[list.size()];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TEBundle tEBundleLIZ = list.get(i).LIZ();
            jArr[i] = tEBundleLIZ.getHandle();
            arrayList.add(tEBundleLIZ);
        }
        tEBundleObtain.setLongArray("nodesHandle", jArr);
        int iCallEffectInterface = this.a.callEffectInterface(tEBundleObtain);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((TEBundle) arrayList.get(i2)).recycle();
        }
        return iCallEffectInterface;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final VEEffectFilterTime getEffectFilterTime(long j) {
        VEEffectFilterTime vEEffectFilterTime;
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 59);
        tEBundleObtain.setLong("sticker_id", j);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if (this.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2) == 0) {
            vEEffectFilterTime = new VEEffectFilterTime();
            vEEffectFilterTime.LIZ = tEBundleObtain2.getLong("beforeUpdateFilterTime");
            vEEffectFilterTime.LIZIZ = tEBundleObtain2.getLong("updateFilterTime");
            vEEffectFilterTime.LIZJ = tEBundleObtain2.getLong("beforeEffectProcessTime");
            vEEffectFilterTime.LIZLLL = tEBundleObtain2.getLong("effectProcessTime");
            vEEffectFilterTime.LJ = tEBundleObtain2.getLong("recorderDrawTime");
            vEEffectFilterTime.LJFF = tEBundleObtain2.getLong("switchEffectTime");
            vEEffectFilterTime.LIZ();
        } else {
            vEEffectFilterTime = null;
        }
        tEBundleObtain2.recycle();
        return vEEffectFilterTime;
    }

    public final int LJ(VEGesture vEGesture) {
        AbstractC1762910vrq abstractC1762910vrq = vEGesture.LIZ;
        if (abstractC1762910vrq != null) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setInt("processGestureEventType", abstractC1762910vrq.LIZ.ordinal());
            switch (C1762350vqw.LIZ[abstractC1762910vrq.LIZ.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    C1762560vrH c1762560vrH = (C1762560vrH) abstractC1762910vrq;
                    tEBundleObtain.setFloat("x", c1762560vrH.LIZIZ);
                    tEBundleObtain.setFloat("y", c1762560vrH.LIZJ);
                    break;
                case 4:
                case 5:
                    C1762610vrM c1762610vrM = (C1762610vrM) abstractC1762910vrq;
                    tEBundleObtain.setFloat("x", c1762610vrM.LIZIZ);
                    tEBundleObtain.setFloat("y", c1762610vrM.LIZJ);
                    tEBundleObtain.setInt("gestureType", c1762610vrM.LIZLLL.ordinal());
                    break;
                case 6:
                    C1762550vrG c1762550vrG = (C1762550vrG) abstractC1762910vrq;
                    tEBundleObtain.setFloat("x", c1762550vrG.LIZIZ);
                    tEBundleObtain.setFloat("y", c1762550vrG.LIZJ);
                    tEBundleObtain.setFloat("dx", c1762550vrG.LIZLLL);
                    tEBundleObtain.setFloat("dy", c1762550vrG.LJ);
                    tEBundleObtain.setFloat("factor", c1762550vrG.LJFF);
                    break;
                case 7:
                    C1762580vrJ c1762580vrJ = (C1762580vrJ) abstractC1762910vrq;
                    tEBundleObtain.setFloat("scale", c1762580vrJ.LIZIZ);
                    tEBundleObtain.setFloat("factor", c1762580vrJ.LIZJ);
                    break;
                case 8:
                    C1762570vrI c1762570vrI = (C1762570vrI) abstractC1762910vrq;
                    tEBundleObtain.setFloat("rotation", c1762570vrI.LIZIZ);
                    tEBundleObtain.setFloat("factor", c1762570vrI.LIZJ);
                    break;
                default:
                    return -100;
            }
            tEBundleObtain.setInt("effectInterfaceName", 23);
            return this.a.callEffectInterface(tEBundleObtain);
        }
        return -100;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final void enableEffectWithCameraFacing(boolean z, int i) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 23);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setBool("enableEffectWithCameraFacing", z);
        tEBundleObtain.setInt("cameraFacing", i);
        this.a.callEffectInterface(tEBundleObtain);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int updateTrackAlgorithmParam(int i, VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 9);
        tEBundleObtain.setInt("AlgorithmIndex", i);
        TEBundle tEBundleLJFF = C1759740vmj.LJFF(vEBaseAlgorithmParam);
        if (tEBundleLJFF != null) {
            tEBundleObtain.setHandle("AlgorithmParam", tEBundleLJFF.getHandle());
        }
        this.a.callEffectInterface(tEBundleObtain);
        if (tEBundleLJFF != null) {
            tEBundleLJFF.recycle();
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int updateTrackFilterParam(int i, VEBaseFilterParam vEBaseFilterParam) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 4);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("FilterIndex", i);
        TEBundle tEBundleLJI = C1759740vmj.LJI(vEBaseFilterParam);
        if (tEBundleLJI != null) {
            tEBundleObtain.setHandle("FitlerParam", tEBundleLJI.getHandle());
        }
        int iCallEffectInterface = this.a.callEffectInterface(tEBundleObtain);
        if (tEBundleLJI != null) {
            tEBundleLJI.recycle();
        }
        return iCallEffectInterface;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int updatePreloadNodes(List<VEPreloadNodeParam> list, VEPreloadContext vEPreloadContext) {
        vEPreloadContext.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("availableMemory", vEPreloadContext.LIZ);
        tEBundleObtain.setInt("memoryCapacity", vEPreloadContext.LIZIZ);
        tEBundleObtain.setInt("nodesType", vEPreloadContext.LIZJ);
        tEBundleObtain.setInt("effectInterfaceName", 60);
        tEBundleObtain.setInt("nodeSize", list.size());
        long[] jArr = new long[list.size()];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TEBundle tEBundleLIZ = list.get(i).LIZ();
            jArr[i] = tEBundleLIZ.getHandle();
            arrayList.add(tEBundleLIZ);
        }
        tEBundleObtain.setLongArray("nodesHandle", jArr);
        int iCallEffectInterface = this.a.callEffectInterface(tEBundleObtain);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((TEBundle) arrayList.get(i2)).recycle();
        }
        return iCallEffectInterface;
    }

    public final int[] LIZIZ(String str, String str2, boolean z) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 26);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setString("newNodePath", str);
        tEBundleObtain.setString("nodeKey", str2);
        tEBundleObtain.setBool("switchToGLThread", z);
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        this.a.callEffectInterfaceWithResult(tEBundleObtain, tEBundleObtain2);
        int[] intArray = tEBundleObtain2.getIntArray("checkComposerNodeExclusionRet");
        tEBundleObtain2.recycle();
        return intArray;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int updateTrackFilterTime(int i, int i2, int i3) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 3);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("FilterIndex", i);
        tEBundleObtain.setInt("SequenceIn", i2);
        tEBundleObtain.setInt("SequenceOut", i3);
        return this.a.callEffectInterface(tEBundleObtain);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.vesdk.effect.IEffect
    public final <T> int setFilterParam(int i, String str, T t2) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("FilterIndex", i);
        tEBundleObtain.setInt("effectInterfaceName", 6);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        TEBundle tEBundleObtain2 = TEBundle.obtain();
        if ("filter in time offset".equals(str)) {
            tEBundleObtain2.setInt(str, ((Integer) t2).intValue() * 1000);
        }
        tEBundleObtain.setHandle("FitlerParam", tEBundleObtain2.getHandle());
        int iCallEffectInterface = this.a.callEffectInterface(tEBundleObtain);
        tEBundleObtain2.recycle();
        return iCallEffectInterface;
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 17) {
            LIZLLL(i, i2, i3, str);
        }
        MessageCenter.Listener listener = this.b;
        if (listener != null) {
            listener.onMessageReceived(i, i2, i3, str);
        }
        if (i == 58 || i == 72) {
            LIZLLL(i, i2, i3, str);
        }
    }

    public final void LIZ(VEBaseAlgorithmParam vEBaseAlgorithmParam, int i, int i2, int i3) {
        Pair pair = new Pair(vEBaseAlgorithmParam, Integer.valueOf(addTrackAlgorithm(0, 0, vEBaseAlgorithmParam, i, i2)));
        ((HashMap) this.f).put(Integer.valueOf(i3), pair);
        String str = k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add algorithm: ");
        sb.append(vEBaseAlgorithmParam.getAlgorithmName());
        C1765120vvP.LIZ(str, StringBuilderCache.release(sb));
    }

    public final void LIZLLL(int i, int i2, int i3, String str) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 32);
        tEBundleObtain.setInt(MiPushMessage.KEY_MESSAGE_TYPE, i);
        tEBundleObtain.setInt("arg1", i2);
        tEBundleObtain.setInt("arg2", i3);
        tEBundleObtain.setString("arg3", str);
        this.a.callEffectInterface(tEBundleObtain);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final void sendEffectMsg(int i, long j, long j2, byte[] bArr) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 50);
        tEBundleObtain.setInt("MsgID", i);
        tEBundleObtain.setLong("ARG1", j);
        tEBundleObtain.setLong("ARG2", j2);
        tEBundleObtain.setLong("BufSize", bArr.length);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        tEBundleObtain.setByteBuffer("ARG3", byteBufferAllocateDirect);
        this.a.callEffectInterface(tEBundleObtain);
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int addTrackAlgorithm(int i, int i2, VEBaseAlgorithmParam vEBaseAlgorithmParam, int i3, int i4) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 7);
        tEBundleObtain.setInt("TrackType", i);
        tEBundleObtain.setInt("TrackIndex", i2);
        tEBundleObtain.setInt("SequenceIn", i3);
        tEBundleObtain.setInt("SequenceOut", i4);
        tEBundleObtain.setString("AlgorithmName", vEBaseAlgorithmParam.getAlgorithmName());
        tEBundleObtain.setInt("AlgorithmType", vEBaseAlgorithmParam.getAlgorithmType());
        tEBundleObtain.setBool("ForInit", vEBaseAlgorithmParam.getForInit());
        TEBundle tEBundleLJFF = C1759740vmj.LJFF(vEBaseAlgorithmParam);
        if (tEBundleLJFF != null) {
            tEBundleObtain.setHandle("AlgorithmParam", tEBundleLJFF.getHandle());
        }
        int iCallEffectInterface = this.a.callEffectInterface(tEBundleObtain);
        if (tEBundleLJFF != null) {
            tEBundleLJFF.recycle();
        }
        return iCallEffectInterface;
    }

    @Override // com.ss.android.vesdk.effect.IEffect
    public final int addTrackFilter(int i, int i2, VEBaseFilterParam vEBaseFilterParam, int i3, int i4) throws JSONException {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("effectInterfaceName", 1);
        tEBundleObtain.setInt("effectEngineType", TEEffectEngineType.normal.ordinal());
        tEBundleObtain.setInt("TrackIndex", i2);
        tEBundleObtain.setInt("TrackType", i);
        tEBundleObtain.setString("FilterName", vEBaseFilterParam.filterName);
        tEBundleObtain.setInt("SequenceIn", i3);
        tEBundleObtain.setInt("SequenceOut", i4);
        tEBundleObtain.setInt("FilterType", vEBaseFilterParam.filterType);
        tEBundleObtain.setInt("FilterDurType", vEBaseFilterParam.filterDurationType);
        TEBundle tEBundleLJI = C1759740vmj.LJI(vEBaseFilterParam);
        if (tEBundleLJI != null) {
            tEBundleObtain.setHandle("FitlerParam", tEBundleLJI.getHandle());
        }
        Pair<VEBaseFilterParam, Integer> pair = new Pair<>(vEBaseFilterParam, -1);
        Map<Integer, Pair<VEBaseFilterParam, Integer>> map = this.g;
        if (map != null) {
            map.put(Integer.valueOf(vEBaseFilterParam.filterType), pair);
        }
        int iCallEffectInterface = this.a.callEffectInterface(tEBundleObtain);
        if (tEBundleLJI != null) {
            tEBundleLJI.recycle();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("filterType", vEBaseFilterParam.filterType);
            jSONObject.put("filterIndex", iCallEffectInterface);
            jSONObject.put("seqIn", i3);
            jSONObject.put("seqOut", i4);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iCallEffectInterface);
            C1765520vw3.onEvent("vesdk_event_recorder_switch_effect", jSONObject, "business");
            return iCallEffectInterface;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEffect", "addTrackFilter", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iCallEffectInterface;
        }
    }
}
