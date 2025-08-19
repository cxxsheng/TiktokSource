package com.ss.android.ugc.aweme.dsp.luna.install.page;

import X.C12PU;
import X.C684750Qmk;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS103S0100000_16;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S1200100_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class LunaCustomInstallSuccessFragment extends C12PU {
    public Disposable p;

    @Override // X.C12PU
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1fd4;
    }

    @Override // X.C12PU, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/luna/install/page/LunaCustomInstallSuccessFragment";
    }

    @Override // X.C12PU, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LunaCustomInstallSuccessFragment";
    }

    @Override // X.C12PU
    public final String uV() {
        return "install_success";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = null;
    }

    @Override // X.C12PU
    public final void initView(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        String strLIZJ = C684750Qmk.LIZ().LIZJ();
        TextView textView = this.j;
        if (textView != null) {
            textView.setText(strLIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS53S0100000_16(this, 56));
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("返回");
            sb.append(AppContextManager.INSTANCE.getStringAppName());
            textView2.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS53S0100000_16(this, 57));
        }
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).isGuideOnInstallSuccessOpt()) {
            Disposable disposable = this.p;
            if (disposable != null) {
                disposable.dispose();
            }
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = Math.max(C684750Qmk.LIZ().LJFF(), 0L);
            long jMax = Math.max(C684750Qmk.LIZ().LJ(), 0L);
            TextView textView3 = this.j;
            if (textView3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZJ);
                sb2.append((char) 65288);
                sb2.append(longRef.element);
                sb2.append((char) 65289);
                textView3.setText(StringBuilderCache.release(sb2));
            }
            Observable<Long> observableInterval = Observable.interval(jMax, TimeUnit.SECONDS);
            Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(...)");
            this.p = RxExtKt.io2main(observableInterval).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS6S1200100_16(longRef, jMax, this, strLIZJ, 0), 4), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 236), 4));
        }
    }
}
