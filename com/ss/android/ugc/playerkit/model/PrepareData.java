package com.ss.android.ugc.playerkit.model;

import X.C0HGA;
import X.C1125350fHW;
import X.C13O3;
import X.C1ISL;
import X.InterfaceC1777920wG3;
import X.InterfaceC20045313Om;
import X.InterfaceC20065613Wh;
import X.InterfaceC20089313cG;
import X.InterfaceC20093213ct;
import X.InterfaceC20099213dr;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnPlayerPreparedListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.List;
import java.util.Objects;

/* loaded from: classes36.dex */
public class PrepareData {
    public static final C1125350fHW LLIIIILZ = new InterfaceC20089313cG() { // from class: X.0fHW
        @Override // X.InterfaceC20089313cG
        public final String getFirstFrameKey() {
            return null;
        }

        @Override // X.InterfaceC20089313cG
        public final String getPrepareKey() {
            return null;
        }

        @Override // X.InterfaceC20089313cG
        public final /* synthetic */ boolean isConfigEquals(InterfaceC20089313cG interfaceC20089313cG) {
            return C20084313bS.LIZ(this, interfaceC20089313cG);
        }

        @Override // X.InterfaceC20089313cG
        public final boolean isLoop() {
            return true;
        }

        @Override // X.InterfaceC20089313cG
        public final boolean isPlayLoop() {
            return true;
        }
    };
    public InterfaceC20099213dr LIZ;
    public OnPreRenderListener LIZIZ;
    public OnPlayerPreparedListener LIZJ;
    public InterfaceC20093213ct LIZLLL;
    public InterfaceC1777920wG3<Boolean> LJ;
    public Context LJFF;
    public String LJI;
    public boolean LJII;
    public InterfaceC20089313cG LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public MetaInfo LJIIZILJ;
    public boolean LJIJ;
    public Surface LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public InterfaceC1777920wG3<Integer> LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public List<SimBitRate> LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public C13O3 LJJIIJZLJL;
    public boolean LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;
    public boolean LJJJ;
    public boolean LJJJI;
    public boolean LJJJIL;
    public Bundle LJJJJ;
    public Bundle LJJJJI;
    public long LJJJJIZL;
    public boolean LJJJJJ;
    public boolean LJJJJJL;
    public boolean LJJJJL;
    public boolean LJJJJLI;
    public DashPlayInfo LJJJJLL;
    public int LJJJJZ;
    public int LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public int LJJJZ;
    public boolean LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public float LJJLIIIJ;
    public boolean LJJLIIIJILLIZJL;
    public int LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public int LJJLIIIJL;
    public boolean LJJLIIIJLJLI;
    public Float LJJLIIIJLLLLLLLZ;
    public int LJJLIIJ;
    public boolean LJJLIL;
    public boolean LJJLJ;
    public Long LJJLJLI;
    public C1ISL LJJLL;
    public InterfaceC20065613Wh LJJZ;
    public List<Surface> LJJZZI;
    public boolean LJJZZIII;
    public boolean LJL;
    public boolean LJLI;
    public boolean LJLIIIL;
    public boolean LJLIIL;
    public int LJLIL;
    public int LJLILLLLZI;
    public int LJLJI;
    public int LJLJJI;
    public int LJLJJL;
    public boolean LJLJJLL;
    public boolean LJLJL;
    public int LJLJLJ;
    public int LJLJLLL;
    public int LJLL;
    public boolean LJLLI;
    public boolean LJLLILLLL;
    public int LJLLJ;
    public int LJLLL;
    public int LJLLLL;
    public boolean LJLLLLLL;
    public String LJLZ;
    public Long LJZ;
    public String LJZI;
    public SimPlayOption LJZL;
    public String LL;
    public boolean LLD;
    public int LLF;
    public boolean LLFF;
    public boolean LLFFF;
    public boolean LLFII;
    public List<String> LLFZ;
    public String LLI;
    public long LLIFFJFJJ;
    public boolean LLII;
    public InterfaceC20045313Om<Long, Long> LLIIII;

    public final String LIZIZ() {
        return this.LL;
    }

    public final boolean LJ() {
        return this.LLD;
    }

    public final C13O3 LIZJ() {
        C13O3 c13o3;
        InterfaceC20093213ct interfaceC20093213ct;
        if (this.LJJIIJZLJL == null && (interfaceC20093213ct = this.LIZLLL) != null) {
            this.LJJIIJZLJL = interfaceC20093213ct.LIZ(this.LJZL.LJII, this.LLFF);
        }
        if (Config.getInstance().isDynamicBitrateEnable() && (c13o3 = this.LJJIIJZLJL) != null) {
            this.LJIIJ = c13o3.LIZJ;
        }
        C13O3 c13o32 = this.LJJIIJZLJL;
        if (c13o32 != null) {
            this.LJJI = c13o32.LJ;
            this.LJJIFFI = c13o32.LJFF;
        }
        return c13o32;
    }

    public final boolean LIZLLL() {
        if (this.LJ == null) {
            return false;
        }
        if (PlayerSettingCenter.getEnableVideoUrlHookOpt().booleanValue()) {
            C13O3 c13o3LIZJ = LIZJ();
            if (c13o3LIZJ == null) {
                return false;
            }
            Object obj = c13o3LIZJ.LIZ;
            if ((obj instanceof String) && ((String) obj).startsWith("/")) {
                return true;
            }
        }
        return this.LJ.get().booleanValue();
    }

    public PrepareData() {
        this.LJIIIIZZ = LLIIIILZ;
        this.LJIJJ = -1;
        this.LJIJJLI = 1;
        this.LJJJJL = true;
        this.LJJL = true;
        this.LJJLIIIJ = 1.0f;
        this.LJJLIIIJLLLLLLLZ = Float.valueOf(0.0f);
        this.LJJLIIJ = -1;
        this.LJJLIL = false;
        this.LJJLJLI = 0L;
        this.LJJZZI = null;
        this.LJJZZIII = false;
        this.LJL = false;
        this.LJLI = false;
        this.LJLIIL = false;
        this.LJLIL = 15;
        this.LJLJI = -1;
        this.LJLJJL = -1;
        this.LJLJJLL = false;
        this.LJLJL = false;
        this.LJLJLJ = 0;
        this.LJLJLLL = 0;
        this.LJLL = 0;
        this.LJLLI = true;
        this.LJLLILLLL = true;
        this.LJLLJ = -1;
        this.LJLLL = -1;
        this.LJLLLL = -1;
        this.LJLLLLLL = false;
        this.LJLZ = "";
        this.LJZ = -1L;
        this.LJZI = "";
        this.LJZL = new SimPlayOption("PrepareData_DEF");
        this.LLF = 0;
        this.LLFF = false;
        this.LLFFF = false;
        this.LLFII = false;
        this.LLI = "";
        this.LLIFFJFJJ = -1L;
        this.LLII = false;
        this.LLIIII = new InterfaceC20045313Om() { // from class: X.13d7
            @Override // X.InterfaceC20045313Om
            public final Object apply(Object obj) {
                return obj;
            }
        };
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrepareData{urlSupplier=");
        sb.append(this.LIZLLL);
        sb.append(", cacheSupplier=");
        sb.append(this.LJ);
        sb.append(", context=");
        sb.append(this.LJFF);
        sb.append(", id='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", isRenderReady=");
        sb.append(this.LJII);
        sb.append(", config=");
        sb.append(this.LJIIIIZZ);
        sb.append(", vr=");
        sb.append(this.LJIIIZ);
        sb.append(", codecType=");
        sb.append(this.LJIIJ);
        sb.append(", renderType=");
        sb.append(this.LJIILJJIL);
        sb.append(", decoderType=");
        sb.append(this.LJIILL);
        sb.append(", enableAlog=");
        sb.append(this.LJIILLIIL);
        sb.append(", prepareOnly=");
        sb.append(this.LJIJ);
        sb.append(", surface=");
        sb.append(this.LJIJI);
        sb.append(", framesWait=");
        sb.append(this.LJIJJLI);
        sb.append(", prepareQualitySupplier=");
        sb.append(this.LJIL);
        sb.append(", uri='");
        sb.append(this.LJJ);
        sb.append('\'');
        sb.append(", cacheKey='");
        sb.append(this.LJJI);
        sb.append('\'');
        sb.append(", checksum='");
        sb.append(this.LJJIFFI);
        sb.append('\'');
        sb.append(", isCurPlayer=");
        sb.append(this.LJJIII);
        sb.append(", isPrepareCallback=");
        sb.append(this.LJJIIJ);
        sb.append(", processUrlData=");
        sb.append(this.LJJIIJZLJL);
        sb.append(", isAsyncInit=");
        sb.append(this.LJJIIZ);
        sb.append(", initialStartTimeMs=");
        sb.append(this.LJJIIZI);
        sb.append(", isUseTextureRenderer=");
        sb.append(this.LJJIJIIJIL);
        sb.append(", needSetCookieToken=");
        sb.append(this.LJJIJIL);
        sb.append(", dashHijackRetry=");
        sb.append(this.LJJIJL);
        sb.append(", forceNotReuseEngine=");
        sb.append(this.LJJJI);
        sb.append(", fixPrepareSeqTmp=");
        sb.append(this.LJJJJJ);
        sb.append(", preloadSocketReuse=");
        sb.append(this.LJJJJJL);
        sb.append(", dashPlayInfo=");
        sb.append(this.LJJJJLL);
        sb.append(", tag='");
        sb.append(this.LJJJLIIL);
        sb.append('\'');
        sb.append(", subTag='");
        sb.append(this.LJJJLL);
        sb.append('\'');
        sb.append(", networkSpeed=");
        sb.append(this.LJJJZ);
        sb.append(", isLoop=");
        sb.append(this.LJJL);
        sb.append(", dk='");
        sb.append(this.LJJLI);
        sb.append('\'');
        sb.append(", decryptionKey='");
        sb.append(this.LJJLIIIIJ);
        sb.append('\'');
        sb.append(", speed=");
        sb.append(this.LJJLIIIJ);
        sb.append(", isEnableBufferThresholdControl=");
        sb.append(this.LJJLIIIJILLIZJL);
        sb.append(", bufferThresholdControlDangerThreshold=");
        sb.append(this.LJJLIIIJJI);
        sb.append(", bufferThresholdControlSecureThreshold=");
        sb.append(this.LJJLIIIJJIZ);
        sb.append(", duration=");
        sb.append(this.LJJLIIIJL);
        sb.append(", volumeLoudnessTarget=");
        sb.append(this.LJJLIIIJLLLLLLLZ);
        sb.append(", meta=");
        sb.append(this.LJIIZILJ);
        sb.append(", disableRenderAudio=");
        sb.append(this.LJJLJ);
        sb.append(", processAudioAddr=");
        sb.append(this.LJJLJLI);
        sb.append(", extraSurface=");
        sb.append(this.LJJZZI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        Boolean bool = Boolean.FALSE;
        return Objects.hash(this.LJFF, this.LJI, Boolean.valueOf(this.LJII), this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Integer.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL), this.LJIIZILJ, Boolean.valueOf(this.LJIJ), this.LJIJI, Integer.valueOf(this.LJIJJ), Integer.valueOf(this.LJIJJLI), this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII, Boolean.valueOf(this.LJJIII), Boolean.valueOf(this.LJJIIJ), Boolean.valueOf(this.LJJIIZ), Integer.valueOf(this.LJJIIZI), Integer.valueOf(this.LJJIJ), Integer.valueOf(this.LJJIJIIJI), Boolean.valueOf(this.LJJIJIIJIL), Boolean.valueOf(this.LJJIJIL), Boolean.valueOf(this.LJJIJL), Boolean.valueOf(this.LJJIJLIJ), Boolean.valueOf(this.LJJIL), Boolean.valueOf(this.LJJIZ), Boolean.valueOf(this.LJJJ), Boolean.valueOf(this.LJJJI), Boolean.valueOf(this.LJJJIL), this.LJJJJ, this.LJJJJI, Long.valueOf(this.LJJJJIZL), Boolean.valueOf(this.LJJJJJ), Boolean.valueOf(this.LJJJJJL), bool, Boolean.valueOf(this.LJJJJL), Boolean.valueOf(this.LJJJJLI), this.LJJJJLL, Integer.valueOf(this.LJJJJZ), Integer.valueOf(this.LJJJJZI), this.LJJJLIIL, this.LJJJLL, Integer.valueOf(this.LJJJZ), Boolean.valueOf(this.LJJL), this.LJJLI, this.LJJLIIIIJ, Float.valueOf(this.LJJLIIIJ), Boolean.valueOf(this.LJJLIIIJILLIZJL), Integer.valueOf(this.LJJLIIIJJI), Integer.valueOf(this.LJJLIIIJJIZ), Integer.valueOf(this.LJJLIIIJL), Boolean.valueOf(this.LJJLIIIJLJLI), this.LJJLIIIJLLLLLLLZ, Integer.valueOf(this.LJJLIIJ), Boolean.valueOf(this.LJJLIL), bool, Boolean.valueOf(this.LJJLJ), this.LJJLJLI, this.LJJLL, this.LJJZZI, Boolean.valueOf(this.LJJZZIII), Boolean.valueOf(this.LJL), Boolean.valueOf(this.LJLI), Boolean.valueOf(this.LJLIIIL), Boolean.valueOf(this.LJLIIL), Integer.valueOf(this.LJLIL), Integer.valueOf(this.LJLJJI), Integer.valueOf(this.LJLJJL), Boolean.valueOf(this.LJLJJLL), Boolean.valueOf(this.LJLJL), Integer.valueOf(this.LJLJLJ), Integer.valueOf(this.LJLJLLL), 0, Boolean.valueOf(this.LJLLI), Boolean.valueOf(this.LJLLILLLL), Integer.valueOf(this.LJLLJ), Integer.valueOf(this.LJLLL), Integer.valueOf(this.LJLLLL), Boolean.valueOf(this.LJLLLLLL), this.LJLZ, this.LJZ, this.LJZI, this.LJZL, this.LL, Boolean.valueOf(this.LLD), Integer.valueOf(this.LLF), Boolean.valueOf(this.LLFF), Boolean.valueOf(this.LLII), this.LLIIII);
    }

    public PrepareData(final String str) {
        this.LJIIIIZZ = LLIIIILZ;
        this.LJIJJ = -1;
        this.LJIJJLI = 1;
        this.LJJJJL = true;
        this.LJJL = true;
        this.LJJLIIIJ = 1.0f;
        this.LJJLIIIJLLLLLLLZ = Float.valueOf(0.0f);
        this.LJJLIIJ = -1;
        this.LJJLIL = false;
        this.LJJLJLI = 0L;
        this.LJJZZI = null;
        this.LJJZZIII = false;
        this.LJL = false;
        this.LJLI = false;
        this.LJLIIL = false;
        this.LJLIL = 15;
        this.LJLJI = -1;
        this.LJLJJL = -1;
        this.LJLJJLL = false;
        this.LJLJL = false;
        this.LJLJLJ = 0;
        this.LJLJLLL = 0;
        this.LJLL = 0;
        this.LJLLI = true;
        this.LJLLILLLL = true;
        this.LJLLJ = -1;
        this.LJLLL = -1;
        this.LJLLLL = -1;
        this.LJLLLLLL = false;
        this.LJLZ = "";
        this.LJZ = -1L;
        this.LJZI = "";
        this.LJZL = new SimPlayOption("PrepareData_DEF");
        this.LLF = 0;
        this.LLFF = false;
        this.LLFFF = false;
        this.LLFII = false;
        this.LLI = "";
        this.LLIFFJFJJ = -1L;
        this.LLII = false;
        this.LLIIII = new InterfaceC20045313Om() { // from class: X.13d7
            @Override // X.InterfaceC20045313Om
            public final Object apply(Object obj) {
                return obj;
            }
        };
        this.LJJIII = true;
        if (PlayerSettingCenter.INSTANCE.getEnableRawUrlIdFix() && !TextUtils.isEmpty(str)) {
            String strLIZ = C0HGA.LIZ(str);
            this.LJI = strLIZ;
            this.LJJ = strLIZ;
        }
        this.LIZLLL = new InterfaceC20093213ct() { // from class: X.13PC
            public final /* synthetic */ int LIZIZ = 0;

            @Override // X.InterfaceC20093213ct
            public final C13O3 LIZIZ(C13O3 c13o3) {
                return c13o3;
            }

            @Override // X.InterfaceC20093213ct
            public final C13O3 LIZ(Object obj, boolean z) {
                C13O3 c13o3 = new C13O3();
                c13o3.LIZ = str;
                c13o3.LIZJ = this.LIZIZ;
                c13o3.LJ = this.LIZJ.LJI;
                return c13o3;
            }
        };
        this.LJJJLL = "raw_url";
    }

    public final boolean LJFF(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PrepareData prepareData = (PrepareData) obj;
        if (this.LJII == prepareData.LJII && this.LJIIIZ == prepareData.LJIIIZ) {
            if ((this.LJIIJ == prepareData.LJIIJ || PlayerSettingCenter.isSamePrepareDataWithoutSelectedInfo().booleanValue()) && this.LJIIJJI == prepareData.LJIIJJI && this.LJIIL == prepareData.LJIIL && this.LJIILIIL == prepareData.LJIILIIL && this.LJIILJJIL == prepareData.LJIILJJIL && this.LJIILL == prepareData.LJIILL && this.LJIILLIIL == prepareData.LJIILLIIL && this.LJIJ == prepareData.LJIJ && this.LJIJJ == prepareData.LJIJJ && this.LJIJJLI == prepareData.LJIJJLI && this.LJJIII == prepareData.LJJIII && this.LJJIIJ == prepareData.LJJIIJ && this.LJJIIZ == prepareData.LJJIIZ && this.LJJIIZI == prepareData.LJJIIZI && this.LJJIJ == prepareData.LJJIJ && this.LJJIJIIJI == prepareData.LJJIJIIJI && this.LJJIJIIJIL == prepareData.LJJIJIIJIL && this.LJJIJIL == prepareData.LJJIJIL && this.LJJIJL == prepareData.LJJIJL && this.LJJIJLIJ == prepareData.LJJIJLIJ && this.LJJIL == prepareData.LJJIL && this.LJJIZ == prepareData.LJJIZ && this.LJJJ == prepareData.LJJJ && this.LJJJI == prepareData.LJJJI && this.LJJJIL == prepareData.LJJJIL && this.LJJJJIZL == prepareData.LJJJJIZL && this.LJJJJJ == prepareData.LJJJJJ && this.LJJJJJL == prepareData.LJJJJJL && this.LJJJJL == prepareData.LJJJJL && this.LJJJJLI == prepareData.LJJJJLI && this.LJJJJZ == prepareData.LJJJJZ && this.LJJJJZI == prepareData.LJJJJZI && this.LJJJZ == prepareData.LJJJZ && this.LJJL == prepareData.LJJL && Float.compare(prepareData.LJJLIIIJ, this.LJJLIIIJ) == 0 && this.LJJLIIIJILLIZJL == prepareData.LJJLIIIJILLIZJL && this.LJJLIIIJJI == prepareData.LJJLIIIJJI && this.LJJLIIIJJIZ == prepareData.LJJLIIIJJIZ && this.LJJLIIIJL == prepareData.LJJLIIIJL && this.LJJLIIIJLJLI == prepareData.LJJLIIIJLJLI && this.LJJLIIJ == prepareData.LJJLIIJ && this.LJJLIL == prepareData.LJJLIL && this.LJJLJ == prepareData.LJJLJ && this.LJJZZIII == prepareData.LJJZZIII && this.LJL == prepareData.LJL && this.LJLI == prepareData.LJLI && this.LJLIIIL == prepareData.LJLIIIL && this.LJLIIL == prepareData.LJLIIL && this.LJLIL == prepareData.LJLIL && this.LJLJJI == prepareData.LJLJJI && this.LJLJJL == prepareData.LJLJJL && this.LJLJJLL == prepareData.LJLJJLL && this.LJLJL == prepareData.LJLJL && this.LJLJLJ == prepareData.LJLJLJ && this.LJLJLLL == prepareData.LJLJLLL && this.LJLLI == prepareData.LJLLI && this.LJLLILLLL == prepareData.LJLLILLLL && this.LJLLJ == prepareData.LJLLJ && this.LJLLL == prepareData.LJLLL && this.LJLLLL == prepareData.LJLLLL && this.LJLLLLLL == prepareData.LJLLLLLL && this.LLD == prepareData.LLD) {
                if ((this.LLF == prepareData.LLF || PlayerSettingCenter.isSamePrepareDataWithoutMocInfo().booleanValue()) && this.LLFF == prepareData.LLFF && this.LLII == prepareData.LLII && Objects.equals(this.LJFF, prepareData.LJFF) && Objects.equals(this.LJI, prepareData.LJI)) {
                    InterfaceC20089313cG interfaceC20089313cG = this.LJIIIIZZ;
                    InterfaceC20089313cG interfaceC20089313cG2 = prepareData.LJIIIIZZ;
                    if ((interfaceC20089313cG == interfaceC20089313cG2 || (interfaceC20089313cG != null && interfaceC20089313cG.isConfigEquals(interfaceC20089313cG2))) && Objects.equals(this.LJIIZILJ, prepareData.LJIIZILJ) && Objects.equals(this.LJIJI, prepareData.LJIJI) && Objects.equals(this.LJJ, prepareData.LJJ)) {
                        if (Objects.equals(this.LJJI, prepareData.LJJI) || PlayerSettingCenter.isSamePrepareDataWithoutSelectedInfo().booleanValue()) {
                            if ((Objects.equals(this.LJJIFFI, prepareData.LJJIFFI) || PlayerSettingCenter.isSamePrepareDataWithoutSelectedInfo().booleanValue()) && Objects.equals(this.LJJII, prepareData.LJJII) && LIZ(this.LJJJJ, prepareData.LJJJJ) && LIZ(this.LJJJJI, prepareData.LJJJJI) && Objects.equals(this.LJJJJLL, prepareData.LJJJJLL)) {
                                if (Objects.equals(this.LJJJLIIL, prepareData.LJJJLIIL) || PlayerSettingCenter.isSamePrepareDataWithoutMocInfo().booleanValue()) {
                                    if ((Objects.equals(this.LJJJLL, prepareData.LJJJLL) || PlayerSettingCenter.isSamePrepareDataWithoutMocInfo().booleanValue()) && Objects.equals(this.LJJLI, prepareData.LJJLI) && Objects.equals(this.LJJLIIIIJ, prepareData.LJJLIIIIJ) && Objects.equals(this.LJJLIIIJLLLLLLLZ, prepareData.LJJLIIIJLLLLLLLZ) && Objects.equals(this.LJJLJLI, prepareData.LJJLJLI) && Objects.equals(this.LJJLL, prepareData.LJJLL) && Objects.equals(this.LJJZZI, prepareData.LJJZZI)) {
                                        if ((Objects.equals(this.LJLZ, prepareData.LJLZ) || PlayerSettingCenter.isSamePrepareDataWithoutMocInfo().booleanValue()) && Objects.equals(this.LJZ, prepareData.LJZ) && Objects.equals(this.LJZI, prepareData.LJZI) && this.LJZL.equals(prepareData.LJZL) && Objects.equals(this.LL, prepareData.LL) && Objects.equals(this.LLIIII, prepareData.LLIIII)) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null || bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                if (!LIZ((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (!Objects.equals(obj, obj2)) {
                return false;
            }
        }
        return true;
    }

    public PrepareData(InterfaceC20093213ct interfaceC20093213ct, InterfaceC1777920wG3 interfaceC1777920wG3, Context context, String str, boolean z, InterfaceC20089313cG interfaceC20089313cG, boolean z2, int i, int i2, InterfaceC1777920wG3 interfaceC1777920wG32, String str2, boolean z3, boolean z4, int i3) {
        this.LJIIIIZZ = LLIIIILZ;
        this.LJIJJ = -1;
        this.LJIJJLI = 1;
        this.LJJJJL = true;
        this.LJJL = true;
        this.LJJLIIIJ = 1.0f;
        this.LJJLIIIJLLLLLLLZ = Float.valueOf(0.0f);
        this.LJJLIIJ = -1;
        this.LJJLIL = false;
        this.LJJLJLI = 0L;
        this.LJJZZI = null;
        this.LJJZZIII = false;
        this.LJL = false;
        this.LJLI = false;
        this.LJLIIL = false;
        this.LJLIL = 15;
        this.LJLJI = -1;
        this.LJLJJL = -1;
        this.LJLJJLL = false;
        this.LJLJL = false;
        this.LJLJLJ = 0;
        this.LJLJLLL = 0;
        this.LJLL = 0;
        this.LJLLI = true;
        this.LJLLILLLL = true;
        this.LJLLJ = -1;
        this.LJLLL = -1;
        this.LJLLLL = -1;
        this.LJLLLLLL = false;
        this.LJLZ = "";
        this.LJZ = -1L;
        this.LJZI = "";
        this.LJZL = new SimPlayOption("PrepareData_DEF");
        this.LLF = 0;
        this.LLFF = false;
        this.LLFFF = false;
        this.LLFII = false;
        this.LLI = "";
        this.LLIFFJFJJ = -1L;
        this.LLII = false;
        this.LLIIII = new InterfaceC20045313Om() { // from class: X.13d7
            @Override // X.InterfaceC20045313Om
            public final Object apply(Object obj) {
                return obj;
            }
        };
        this.LIZLLL = interfaceC20093213ct;
        this.LJ = interfaceC1777920wG3;
        this.LJFF = context;
        this.LJI = str;
        this.LJII = z;
        this.LJIIIIZZ = interfaceC20089313cG;
        this.LJIIIZ = z2;
        this.LJIIJ = i;
        this.LJIILJJIL = i2;
        this.LJIL = interfaceC1777920wG32;
        this.LJJ = str2;
        this.LJJIII = true;
        this.LJJIIJ = z3;
        this.LJJIIZ = z4;
        this.LJIILL = i3;
    }
}
