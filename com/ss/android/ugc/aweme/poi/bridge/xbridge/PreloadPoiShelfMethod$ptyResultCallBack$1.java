package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C13IS;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PreloadPoiShelfMethod$ptyResultCallBack$1 implements PTYTaskResultCallback {
    public PitayaPoiShelfViewModel pitayaVM;
    public final /* synthetic */ PreloadPoiShelfMethod this$0;

    public final PitayaPoiShelfViewModel getPitayaVM() {
        return this.pitayaVM;
    }

    public final void setPitayaVM(PitayaPoiShelfViewModel pitayaPoiShelfViewModel) {
        this.pitayaVM = pitayaPoiShelfViewModel;
    }

    public PreloadPoiShelfMethod$ptyResultCallBack$1(PreloadPoiShelfMethod preloadPoiShelfMethod) {
        this.this$0 = preloadPoiShelfMethod;
    }

    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject params;
        int i = PreloadPoiShelfMethod.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pitaya返回结果:");
        if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C13IS.LIZ(StringBuilderCache.release(sb));
        PitayaPoiShelfViewModel pitayaPoiShelfViewModel = this.pitayaVM;
        if (pitayaPoiShelfViewModel == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) pitayaPoiShelfViewModel.d.getValue(), null, null, new PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1(pTYTaskData, pitayaPoiShelfViewModel, this.this$0, null), 3, null);
    }
}
