package com.ss.android.vesdk.algorithm;

import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes30.dex */
public class VEBachQRCodeParam extends VEBachAlgorithmParam {
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public final VE_SCAN_CODE_BEHAVIOR LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final boolean LJIIZILJ;
    public String LJIJ;

    /* loaded from: classes13.dex */
    public enum VE_SCAN_CODE_BEHAVIOR {
        ETEScanCodeOnce,
        ETEScanCodeContinue
    }

    /* loaded from: classes9.dex */
    public enum VE_SCAN_MODE {
        CAMERA,
        PICTURE
    }

    /* loaded from: classes9.dex */
    public static final class Builder {
        public final VEBachQRCodeParam LIZ = new VEBachQRCodeParam(0);

        public VEBachQRCodeParam build() {
            this.LIZ.LIZ();
            return this.LIZ;
        }

        public Builder setScanMode(VE_SCAN_MODE ve_scan_mode) {
            this.LIZ.LJI = ve_scan_mode.ordinal();
            return this;
        }

        public Builder setCodeType(int i) {
            this.LIZ.LJII = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCodeType:");
            sb.append(i);
            C1765120vvP.LIZ("VEBachQRCodeParam", StringBuilderCache.release(sb));
            return this;
        }
    }

    public VEBachQRCodeParam() {
        this.LJI = VE_SCAN_MODE.CAMERA.ordinal();
        this.LJII = 3;
        this.LJIIIIZZ = false;
        this.LJIIIZ = 3;
        this.LJIIJ = true;
        this.LJIIJJI = VE_SCAN_CODE_BEHAVIOR.ETEScanCodeOnce;
        this.LJIIL = true;
        this.LJIILIIL = false;
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = true;
        this.LJIJ = null;
        setAlgorithmName("enigma");
        LIZ();
        setAlgorithmType(11);
    }

    @Override // com.ss.android.vesdk.algorithm.VEBachAlgorithmParam, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        int i;
        TEBundle bundle = super.getBundle();
        bundle.setInt("FrameNum", this.LJIIIZ);
        if (VEConfigCenter.getInstance().getValue("ve_enable_hms_qr_scan", false).booleanValue()) {
            i = 2;
        } else {
            i = this.LJII;
        }
        bundle.setLong("CodeType", i);
        bundle.setInt("scanBehavior", this.LJIIJJI.ordinal());
        bundle.setString("algorithmConfigJson", this.LJIILJJIL);
        bundle.setString("guidePicAlgorithm", this.LJIILL);
        bundle.setString("algorithmName", this.LJIILLIIL);
        bundle.setBool("algorithmNameEnable", this.LJIIZILJ);
        return bundle;
    }

    public final void LIZ() {
        String strRelease;
        if (this.LJIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("                        \"model_name\":\"");
            sb.append(this.LJIJ);
            sb.append("\"");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{   \"version\": \"1.0\",   \"mode\":    2,   \"name\":    \"AlgorithmGraph_ecRgUcf7dhb9dzco8d9bfb5dccWd\",   \"size\":    {      \"width\":   0,      \"height\":  0   },   \"nodes\":   [{         \"name\":    \"blit_0\",         \"type\":    \"blit\",         \"config\":  {            \"keyMaps\": {               \"intParam\":    {               },               \"floatParam\":  {               },               \"stringParam\": {               },               \"pathParam\":   {               }            }         }      }, {         \"name\":    \"enigma\",         \"type\":    \"enigma\",         \"config\":  {            \"keyMaps\": {               \"intParam\":    {                  \"enigma_scan_mode\": ");
        sb2.append(this.LJI);
        sb2.append(",                  \"enigma_run_mode\": ");
        sb2.append(this.LJIIIIZZ ? 1 : 0);
        sb2.append(",                  \"enigma_enhance_camera\": ");
        sb2.append(this.LJIIJ ? 1 : 0);
        sb2.append(",                  \"enigma_auto_zoom_in\": ");
        sb2.append(this.LJIIL ? 1 : 0);
        sb2.append(",                  \"enigma_decode_multiple\": ");
        sb2.append(this.LJIILIIL ? 1 : 0);
        sb2.append(",                  \"enigma_code_type\": ");
        sb2.append(this.LJII);
        sb2.append(",                  \"enigma_enable_rf\": 1,                  \"enigma_call_type\": 0               },               \"floatParam\":  {               },               \"stringParam\": {");
        sb2.append(strRelease);
        sb2.append("               }            }         }      }],   \"links\":   [{      \"fromNode\":    \"blit_0\",      \"fromIndex\":   0,      \"toNode\":  \"enigma\",      \"toIndex\": 0   }]}");
        this.algorithmConfig = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("config json:\n");
        sb3.append(this.algorithmConfig);
        C1765120vvP.LIZ("VEBachQRCodeParam", StringBuilderCache.release(sb3));
    }

    public /* synthetic */ VEBachQRCodeParam(int i) {
        this();
    }
}
