package com.ss.android.ugc.aweme.album.ui.fragment;

import X.C0H3Z;
import X.C0QMP;
import X.C0QXV;
import X.C3079011e;
import X.C507510JoY;
import X.C526060KdN;
import Y.ACallableS413S0100000_26;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumPerfMonitor;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.PerformanceTestWriteLogExperiment;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ChooseAllFragment extends AVMediaChooseBaseFragment {
    public C0QXV A;

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final int FV() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final boolean SV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/ChooseAllFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChooseAllFragment";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final C0QXV JV() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (PerformanceTestWriteLogExperiment.enabled()) {
            GifImageSpanUtilsKt.tryCatch(new ALambdaS847S0100000_16(this, 219), AFLambdaS353S0000000_1.get$arr$(280));
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void CV() {
        ChooseMediaViewModel chooseMediaViewModelXV;
        MutableLiveData<C526060KdN> mutableLiveData;
        MutableLiveData<C526060KdN> mutableLiveData2;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(65));
        ChooseMediaViewModel chooseMediaViewModelXV2 = xV();
        if (chooseMediaViewModelXV2 != null && (mutableLiveData2 = chooseMediaViewModelXV2.k) != null) {
            mutableLiveData2.observe(this, new C507510JoY(new ALambdaS900S0100000_16(this, 164)));
        }
        AvAlbumModel avAlbumModelWV = wV();
        if (avAlbumModelWV != null) {
            Lazy lazy = AlbumExtensionKt.LIZ;
            if (avAlbumModelWV.x && (chooseMediaViewModelXV = xV()) != null && (mutableLiveData = chooseMediaViewModelXV.n) != null) {
                mutableLiveData.observe(this, new C507510JoY(new ALambdaS900S0100000_16(this, 165)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C3079011e.LIZ()) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b964116", (String) null);
            Task.callInBackground(new ACallableS413S0100000_26(this, 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment
    public final void MV(List<MyMediaModel> list, boolean z) {
        AVPerformance.a.step(new AlbumPerfMonitor(wV()), "ChooseAllFragment#refreshDataList");
        super.MV(list, z);
        CreativeMonitorExperiment.LJII("tool_performance_fetch_album_assets", new ALambdaS489S0200000_16(this, (ChooseAllFragment) list, (List<MyMediaModel>) 38));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H3Z] */
    @Override // com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment, X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (PerformanceTestWriteLogExperiment.enabled()) {
            Context context = getContext();
            final ALambdaS953S0100000_16 aLambdaS953S0100000_16 = new ALambdaS953S0100000_16(this, 12);
            if (context != null) {
                C0QMP.LIZ = new BroadcastReceiver(aLambdaS953S0100000_16) { // from class: X.0H3Z
                    public final Function2<Boolean, String, Unit> LIZ;
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(aLambdaS953S0100000_16, "onSelect");
                        this.LIZ = aLambdaS953S0100000_16;
                    }

                    public final void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (intent != null) {
                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                            } else {
                                return;
                            }
                        } else if (intent == null) {
                            return;
                        }
                        boolean booleanExtra = intent.getBooleanExtra("is_single", false);
                        String stringExtra = intent.getStringExtra("file_name");
                        if (stringExtra != null && stringExtra.length() != 0) {
                            this.LIZ.invoke(Boolean.valueOf(booleanExtra), stringExtra);
                        }
                    }
                };
                if (Build.VERSION.SDK_INT >= 34) {
                    C0H3Z c0h3z = C0QMP.LIZ;
                    Intrinsics.checkNotNull(c0h3z);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c0h3z, new IntentFilter("dy_album_media_select"), 2);
                } else {
                    C0H3Z c0h3z2 = C0QMP.LIZ;
                    Intrinsics.checkNotNull(c0h3z2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c0h3z2, new IntentFilter("dy_album_media_select"));
                }
            }
        }
    }
}
