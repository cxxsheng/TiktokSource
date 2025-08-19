package com.ss.android.ugc.playerkit.model;

import X.C1757460vj3;
import X.C20063513Vm;
import X.C20063713Vo;
import X.C20100113e0;
import X.C20100613e5;
import X.C20100713e6;
import X.InterfaceC20063813Vp;
import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* loaded from: classes36.dex */
public class PlayerConfig {
    public Context LIZ;
    public Type LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public SparseIntArray LJFF;
    public SparseArray LJI;
    public C20100713e6 LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public InterfaceC20063813Vp LJIIJJI;
    public C20063713Vo LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public INetClient LJIJJ;
    public ISensitiveSceneTransmitter LJIJJLI;
    public boolean LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public boolean LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public int LJJIZ;
    public int LJJJ;
    public int LJJJI;
    public boolean LJJJIL;
    public int LJJJJ;
    public int LJJJJI;
    public BufferConfig LJJJJIZL;
    public boolean LJJJJJ;
    public boolean LJJJJJL;
    public int LJJJJL;
    public int LJJJJLI;
    public List<C1757460vj3> LJJJJLL;
    public List<C1757460vj3> LJJJJZ;

    public enum Type {
        Ijk,
        IjkHardware,
        TT,
        EXO,
        TT_IJK_ENGINE,
        TT_HARDWARE,
        LIVE,
        TT_CONFIG_OPT
    }

    public final List<C1757460vj3> LIZJ() {
        return this.LJJJJZ;
    }

    public final Type LIZLLL() {
        return this.LIZIZ;
    }

    public int getAbrCacheTime() {
        return this.LJIIZILJ;
    }

    public BufferConfig getBufferConfig() {
        return this.LJJJJIZL;
    }

    public int getConsecutiveFailedCount() {
        return this.LJJJJI;
    }

    public Context getContext() {
        return this.LIZ;
    }

    public SparseIntArray getOptions() {
        return this.LJFF;
    }

    public int getRetryHEVCMax() {
        return this.LJJJJ;
    }

    public boolean isEnableBufferConfig() {
        return this.LJJJJJ;
    }

    public boolean isEnableBufferControl() {
        return this.LJJJJJL;
    }

    public boolean isEnableSurfaceLifeCycleNotification() {
        return this.LJJIJIL;
    }

    public boolean isEnabledSWByteVC1() {
        return this.LJJJIL;
    }

    public boolean isIgnoreReleaseErrorState() {
        return this.LJJIJLIJ;
    }

    public static PlayerConfig LIZIZ() {
        return new PlayerConfig();
    }

    public final void LJJIJLIJ() {
        this.LJIIIIZZ |= 2;
    }

    public final void LJJIL() {
        this.LJIIIIZZ |= 1;
    }

    public PlayerConfig() {
        this.LJIILIIL = true;
        this.LJIILJJIL = 1;
        this.LJIILLIIL = true;
        this.LJJIJ = 30;
        this.LJJIJIIJI = 576;
        this.LJJIJIIJIL = 1024;
        this.LJJIJL = true;
        this.LJJJJ = 2;
    }

    public static class BufferConfig {
        public final int LIZ;
        public final int LIZIZ;
        public final Queue<Long> LIZJ;
        public int mExpType;
        public int mInteractionBlockDurationNonPreloaded;
        public int mInteractionBlockDurationPreloaded;
        public int mNetBlockDurationInitial;
        public int mNetBlockDurationMax;
        public float mNetBlockIncFactor;

        public BufferConfig() {
            this.mInteractionBlockDurationPreloaded = CameraPositionSearchWaitTime.DEFAULT;
            this.mInteractionBlockDurationNonPreloaded = 1000;
            this.mNetBlockDurationMax = 5000;
            this.mNetBlockIncFactor = 9.0f;
            this.mNetBlockDurationInitial = CameraPositionSearchWaitTime.DEFAULT;
            this.LIZ = 100;
            this.LIZIZ = 10;
            this.LIZJ = new LinkedList();
        }

        public BufferConfig(C20100613e5 c20100613e5) {
            this.mInteractionBlockDurationPreloaded = CameraPositionSearchWaitTime.DEFAULT;
            this.mInteractionBlockDurationNonPreloaded = 1000;
            this.mNetBlockDurationMax = 5000;
            this.mNetBlockIncFactor = 9.0f;
            this.mNetBlockDurationInitial = CameraPositionSearchWaitTime.DEFAULT;
            this.LIZ = 100;
            this.LIZIZ = 10;
            this.LIZJ = new LinkedList();
            this.mInteractionBlockDurationPreloaded = c20100613e5.LIZ;
            this.mInteractionBlockDurationNonPreloaded = c20100613e5.LIZIZ;
            this.mNetBlockDurationMax = c20100613e5.LIZJ;
            this.mNetBlockIncFactor = c20100613e5.LIZLLL;
            this.mNetBlockDurationInitial = c20100613e5.LJ;
            this.mExpType = c20100613e5.LJFF;
            this.LIZ = c20100613e5.LJI;
            this.LIZJ = c20100613e5.LJII;
            this.LIZIZ = c20100613e5.LJIIIIZZ;
        }
    }

    public final void LIZ(Context context) {
        this.LIZ = context;
    }

    public final void LJ(SparseArray sparseArray) {
        this.LJI = sparseArray;
    }

    public final void LJFF(SparseIntArray sparseIntArray) {
        this.LJFF = sparseIntArray;
    }

    public final void LJI(int i) {
        this.LJIIZILJ = i;
    }

    public final void LJII(int i) {
        this.LJJJI = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LJJJ = i;
    }

    public final void LJIIIZ(BufferConfig bufferConfig) {
        this.LJJJJIZL = bufferConfig;
    }

    public final void LJIIJ(int i) {
        this.LJJJJLI = i;
    }

    public final void LJIIJJI(int i) {
        this.LJJJJL = i;
    }

    public final void LJIIL(int i) {
        this.LJJIIZI = i;
    }

    public final void LJIILIIL(C20100713e6 c20100713e6) {
        this.LJII = c20100713e6;
    }

    public final void LJIILJJIL(List<C1757460vj3> list) {
        this.LJJJJLL = list;
    }

    public final void LJIILL(List<C1757460vj3> list) {
        this.LJJJJZ = list;
    }

    public final void LJIILLIIL(boolean z) {
        this.LJIL = z;
    }

    public final void LJIIZILJ(boolean z) {
        this.LJJJJJ = z;
    }

    public final void LJIJ(boolean z) {
        this.LJJJJJL = z;
    }

    public final void LJIJI(int i) {
        this.LJJIII = i;
    }

    public final void LJIJJ(int i) {
        this.LJIILL = i;
    }

    public final void LJIJJLI(int i) {
        this.LJIILJJIL = i;
    }

    public final void LJIL(boolean z) {
        this.LJJIJIL = z;
    }

    public final void LJJ(boolean z) {
        this.LJIILLIIL = z;
    }

    public final void LJJI(int i) {
        this.LJJIFFI = i;
    }

    public final void LJJIFFI(boolean z) {
        this.LJJIIJZLJL = z;
    }

    public final void LJJII(C20063513Vm c20063513Vm) {
        this.LJIJJ = c20063513Vm;
    }

    public final void LJJIII(boolean z) {
        this.LJJIJLIJ = z;
    }

    public final void LJJIIJ(boolean z) {
        this.LJJIL = z;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJJIJ = i;
    }

    public final void LJJIIZ(int i) {
        this.LJIJ = i;
    }

    public final void LJJIIZI(boolean z) {
        this.LJJIJL = z;
    }

    public final void LJJIJ(ISensitiveSceneTransmitter iSensitiveSceneTransmitter) {
        this.LJIJJLI = iSensitiveSceneTransmitter;
    }

    public final void LJJIJIIJI(int i) {
        this.LJJIIJ = i;
    }

    public final void LJJIJIIJIL(int i) {
        this.LJJIJIIJIL = i;
    }

    public final void LJJIJIL(int i) {
        this.LJJIJIIJI = i;
    }

    public final void LJJIJL(int i) {
        this.LJIJI = i;
    }

    public final void LJJIZ(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJJJ(boolean z) {
        this.LJJII = z;
    }

    public final void LJJJI(int i) {
        this.LJJI = i;
    }

    public final void LJJJIL(boolean z) {
        this.LJIILIIL = z;
    }

    public final void LJJJJ(int i) {
        this.LJJ = i;
    }

    public final void LJJJJI(int i) {
        this.LJJIZ = i;
    }

    public final void LJJJJIZL(Type type) {
        this.LIZIZ = type;
    }

    public PlayerConfig(C20100113e0 c20100113e0) {
        this.LJIILIIL = true;
        this.LJIILJJIL = 1;
        this.LJIILLIIL = true;
        this.LJJIJ = 30;
        this.LJJIJIIJI = 576;
        this.LJJIJIIJIL = 1024;
        this.LJJIJL = true;
        this.LJJJJ = 2;
        this.LIZ = c20100113e0.LIZ;
        this.LIZIZ = c20100113e0.LIZIZ;
        this.LIZJ = c20100113e0.LJIIJ;
        this.LIZLLL = c20100113e0.LJIIJJI;
        this.LJ = c20100113e0.LJIIL;
        this.LJFF = c20100113e0.LJ;
        this.LJI = c20100113e0.LJFF;
        this.LJII = c20100113e0.LJI;
        this.LJIIIIZZ = c20100113e0.LJIILIIL;
        this.LJIIIZ = c20100113e0.LJIILJJIL;
        this.LJIIJ = c20100113e0.LJIILL;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = c20100113e0.LJIILLIIL;
        this.LJIILJJIL = c20100113e0.LJIIZILJ;
        this.LJIILL = c20100113e0.LJIJ;
        this.LJIILLIIL = c20100113e0.LJIJI;
        this.LJIIZILJ = c20100113e0.LJIJJ;
        this.LJIJ = c20100113e0.LJIJJLI;
        this.LJIJI = c20100113e0.LJIL;
        this.LJIJJ = c20100113e0.LIZJ;
        this.LJIJJLI = c20100113e0.LIZLLL;
        this.LJIL = c20100113e0.LJJ;
        this.LJJ = c20100113e0.LJJI;
        this.LJJI = c20100113e0.LJJIFFI;
        this.LJJIFFI = c20100113e0.LJJII;
        this.LJJII = c20100113e0.LJJIII;
        this.LJJIII = c20100113e0.LJJIIJ;
        this.LJJIIJ = c20100113e0.LJJIIJZLJL;
        this.LJJIIJZLJL = c20100113e0.LJJIIZ;
        this.LJJIIZI = c20100113e0.LJJIIZI;
        this.LJJIJ = c20100113e0.LJJIJ;
        this.LJJIJIIJI = c20100113e0.LJJIJIIJI;
        this.LJJIJIIJIL = c20100113e0.LJJIJIIJIL;
        this.LJJIJIL = c20100113e0.LJJIJIL;
        this.LJJIJL = c20100113e0.LJJIJL;
        this.LJJIJLIJ = c20100113e0.LJJIJLIJ;
        this.LJJIL = c20100113e0.LJJIL;
        this.LJJIZ = c20100113e0.LJJIZ;
        this.LJJJ = c20100113e0.LJJJ;
        this.LJJJI = c20100113e0.LJJJI;
        this.LJJJIL = c20100113e0.LJJJIL;
        this.LJJJJ = c20100113e0.LJJJJ;
        this.LJJJJI = c20100113e0.LJJJJI;
        this.LJJJJIZL = c20100113e0.LJII;
        this.LJJJJJ = c20100113e0.LJJJJIZL;
        this.LJJJJJL = c20100113e0.LJJJJJ;
        this.LJJJJL = c20100113e0.LJJJJJL;
        this.LJJJJLI = c20100113e0.LJJJJL;
        this.LJJJJLL = c20100113e0.LJIIIIZZ;
        this.LJJJJZ = c20100113e0.LJIIIZ;
    }
}
